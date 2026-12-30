# 逆向 & 开发 Playbook（v1.2.0 手势功能实战总结）

> 目的：下次给快手（或其他加固/混淆 App）加新功能时，照这个流程走，少踩坑。
> 本次实战 = 给「快手净化」加**双击左右快进快退 ±5 秒 + 横向拖动进度**（快手 14.8.40.50567）。

---

## 0. 一条铁律：先静态确认，再写 Hook

混淆类名/方法名随版本变，**严禁凭感觉写类名**。每一步都要先用 `tools/` 里的脚本在 `ks.apk` 上确认存在：

```bash
# 类是否存在（支持正则，秒级扫全部 31 个 dex）
python3 tools/scan.py ks.apk cls 'WaynePlayer|KwaiMediaPlayer'
# 方法列表（类 → 声明的方法名，一次导出全量索引 33MB，后续 grep 很快）
python3 tools/list_methods.py ks.apk '^Lcom/kwai/video/wayne/player/main/WaynePlayer;$' > /tmp/w.tsv
# 谁调用了某个方法（扫 invoke-* 指令引用的 method id）
python3 tools/findref.py ks.apk all '^Lst8/a;$' '^x8$'
# 类签名/字段
python3 tools/sig.py ks.apk classes9.dex 'Lcom/kwai/video/player/IMediaPlayer;'
```

> 坑：`findref.py` 输出里混淆类前缀很容易看错，例如 `Llfh/r$b;` 是**包 `lfh`** 不是 `llfh`；写 `loadClass` 前必须回 `all_methods.tsv` 精确 grep。

---

## 1. 从 0 到 Hook 的实战路径（本次手势功能）

### 1.1 找播放器（seek 的落点）

1. `list_methods.py` 全量导出 → grep 同时有 `getCurrentPosition`+`getDuration`+`seekTo` 的类；
2. 找到 `com.kwai.video.wayne.player.main.WaynePlayer`（classes9）：`start/pause/stop/seekTo/getCurrentPosition/isPlaying` 都在本类声明，`getDuration/release` 在父类 `_1_AbstractMediaPlayerApiDelegate`；
3. 交叉验证：`QPhotoPlayerKitDataSource`（classes3）持有 `x2.a<IWaynePlayer>`；`kwaiplayerkit.domain.play.PlayModule` 也调 `IWaynePlayer.start/pause/seekTo` → 确认视频（信息流/详情/搜索）走 `IWaynePlayer` 实现类 `WaynePlayer`；内核是 `KwaiMediaPlayer` / `KsMediaPlayerImpl`（兜底）；
4. 读 `WaynePlayer.seekTo()`：`innerState` 不是 Idle/Error/Released/Stopped 就会 `super.seekTo`（Paused 也可 seek）；`pause()` 只在 `{Playing,Prepared,Preparing}` 生效；`start()` 可从 Paused 恢复。

**经验**：`hookAllMethods(cls, name)` 只扫描该类**自己声明**的方法；父类方法（如 `getDuration`）要么 hook 父类（`_1_AbstractMediaPlayerApiDelegate`），要么运行期反射 `p.getClass().getMethod(name)`（public 继承方法能取到）。本次 player 操作全部走反射，省去编译期依赖。

### 1.2 找「双击点赞」入口（v1.2.1 补充：有两套链路！）

1. `scan.py ks.apk str 'double_click|double_tap'` → 只有字符串常量，没有直接引用（日志事件名/资源名），**不要在这条路上死磕**；
2. 换思路：`awk -F'\t' '$4 ~ /onDoubleTap/ {print}' all_methods.tsv | grep 快手包名` → 得到几十个候选（大部分是图片缩放/doodle）；
3. 重点看 `PhotosScaleHelpView$d` 体系的 3 个内部类 + 1 个旧 Presenter：

   | 类 | 说明 |
   |---|---|
   | `com.yxcorp.gifshow.detail.slidev2.presenter.feature.t$e` | slidev2 presenter 的手势内部类 |
   | `xfh.g$h` | KMP Slide 触摸 presenter（单击发 `NASA_DETAIL_PLAY_PAUSE`） |
   | `lfh.r$b` | 另一套 KMP Slide 触摸 presenter |
   | `bif.a` | 旧详情页双击点赞 Presenter（`onDoubleTap(MotionEvent)` → `x8`） |

4. jadx 反编译验证：这些 `onDoubleTap` 都是「遍历 `List<st8.a>` 调 `x8(x, y)`」；
5. `findref.py ks.apk all '^Lst8/a;$' '^x8$'` 反查调用者 → 确认 `t$e / xfh.g$h / lfh.r$b`；`st8.a` 的实现（真正点赞）= `bif.a`、`...nasa.vm.presenter.a1`、`...m0`、`SlideClickTriggerRecommendPresenter$f`。

**关键决策**：`x8(x, y)` 的坐标是**相对视频 ScaleHelpView 的局部坐标**，没法直接判断屏幕左右 → **hook 点选 `onDoubleTap(MotionEvent)`**（有 `getRawX()`）。命中左右区时 `seekTo` 后 `param.setResult(null/Boolean.FALSE)` 跳过原方法 = 不点赞、不触发单击；中间区域直接 `return` 放行 = 原点赞逻辑照常。

### 1.3 触摸事件总入口

1. grep `all_methods.tsv` 里 Activity 的 `dispatchTouchEvent` → `HomeActivity`（classes10）、`PhotoDetailActivity`（classes13）都 `super.dispatchTouchEvent`；
2. `GifshowActivity`（classes24）→ `superDispatchTouchEvent()` → `Activity.dispatchTouchEvent`；
3. 结论：hook `android.app.Activity.dispatchTouchEvent` 能拿到所有页面触摸事件（Dialog 窗口不走 Activity，天然不会误伤评论面板等）。

### 1.4 手势方案（为什么这么设计）

| 方案 | 问题 |
|---|---|
| 自己吞 DOWN/UP 再模拟点击 | 破坏单击/长按/竖向滑动；延迟大 |
| 只吞第二下双击 | 第一下 UP 后快手的 GestureDetector 会 300ms 后触发单击（暂停/继续）→ 视频被暂停 |
| **双击：hook `onDoubleTap` + setResult** | ✅ 无副作用，中间区域天然保留点赞 |
| **拖动：放行 DOWN → 判定横向拖动后再补发 `ACTION_CANCEL` + 吞后续** | ✅ 点击/竖向滑动/长按 2 倍速全部零延迟零影响；CANCEL 复位快手触摸目标（ViewPager/ScaleHelpView 不会残留按下状态） |

补发 CANCEL 的实现要点：用 `ThreadLocal<Boolean> BYPASS` 跳过自己的 `dispatchTouchEvent` hook，再调 `act.dispatchTouchEvent(cancel)`，这样 Activity 的覆写逻辑也能收到 CANCEL（比 `invokeOriginalMethod` 更贴近真实事件流）。

---

## 2. 工具链（Linux 独立，不依赖 Windows）

- `tools/setup_linux_toolchain.sh <dest>` 一键下载 JDK17 / build-tools 35 / android-35 / jadx 到 `<dest>`（默认 `~/.cache/ks-toolchain`），**不需要 root**。
- 手动地址（2026-12 实测可用）：
  - JDK 17: `https://api.adoptium.net/v3/binary/latest/17/ga/linux/x64/jdk/hotspot/normal/eclipse`
  - build-tools 35: `https://dl.google.com/android/repository/build-tools_r35_linux.zip`
  - platform 35: `https://dl.google.com/android/repository/platform-35_r02.zip`（`repository2-3.xml` 可查最新文件名）
  - jadx 1.5.1: `https://github.com/skylot/jadx/releases/download/v1.5.1/jadx-1.5.1.zip`

### 踩过的坑
1. `tar xzf jdk.tar.gz` 会因 utime/权限报错（还可能被安全策略拦）→ 改用 `python3 -c "import tarfile; tarfile.open(...).extractall(...)"`；
2. zip 解压后二进制**丢执行位** → `chmod +x aapt2 zipalign d8 apksigner`（否则 `aapt2 not found`）；
3. build-tools zip 解压目录叫 `android-15`（不是 `35.0.0`），`ls` 确认；
4. jadx 运行需要 `JAVA_HOME`（JRE 就够）；单类反编译：
   ```bash
   export JAVA_HOME=<toolchain>/jdk/jdk-17.0.21.1+2
   <toolchain>/jadx/bin/jadx --show-bad-code -d out --single-class com.kwai.video.player.IMediaPlayer <dexdir>/classes9.dex
   ```
   `--show-bad-code` 很关键：很多混淆方法默认输出 `Method dump skipped`，加它能看到（部分）伪代码；`PatchProxy.apply*`/`PatchProxy.onMethodExit` 是 Robust 热修复样板，直接忽略。
5. 没有 `git` 命令也能分析：下载 `https://github.com/<owner>/<repo>/archive/refs/heads/main.zip`；截图/上传用 Python + GitHub API。
6. `build.sh` 里 `mapfile -t X < <(find ...)` 在部分受限 shell 报 `/dev/fd/63: No such file` → 改成 `X="$(find ... | tr '\n' ' ')"` 后直接用 `$X`。

---

## 3. 构建 & 签名

```bash
T=~/.cache/ks-toolchain
JAVA_HOME=$(ls -d $T/jdk/jdk-17*) \
ANDROID_BUILD_TOOLS=$T/bt/android-15 \
ANDROID_JAR=$T/plat/android-35/android.jar \
./build.sh
# 产物 dist/KsEnhance-1.2.0.apk（versionCode 3）
```

- 签名坑（已彻底解决）：Android 要求同一包名所有版本用**同一把私钥**签名，否则覆盖安装报 `INSTALL_FAILED_UPDATE_INCOMPATIBLE`。
  早期 1.0/1.1 用的是 Windows 本机随机生成的 `%USERPROFILE%\.android\debug.keystore`，而 Linux `build.sh` 首次又生成了另一个 `~/.android/debug.keystore` → 1.1.0→1.2.0 无法覆盖安装（只能卸载重装，且会丢 LSPosed 启用/作用域，需要恢复）。
  **现在统一用仓库内 `keystore/debug.keystore`**（`build.sh` / `build.ps1` 默认路径），任何机器/任何 AI 打出来的包签名一致、可直接 `install -r` 升级。
  铁律：**任何时候都不要重新生成 keystore**；换签名 = 必须卸载重装并在 Release 里写明。公开仓库里放 debug keystore 仅适用于此类本地侧载模块，别用于有价值的 App。
- 装完必须 `am force-stop com.smile.gifmaker` 再开（LSPosed 只在进程启动注入）。

---

## 4. 调试验证（日志驱动）

模块首页开「详细日志」→ 复现 → `content call --uri content://io.github.ksenhance.config --method get_logs`，重点看：

| 日志 | 说明 |
|---|---|
| `hooked player tracker: 3/3 [WaynePlayer KwaiMediaPlayer KsMediaPlayerImpl]` | 播放器跟踪（`0/3` = 类名变了） |
| `hooked Activity lifecycle (top activity tracker)` / `hooked Activity.dispatchTouchEvent (drag seek gesture)` | 触摸 hook |
| `hooked double-tap listeners: 4/4 [...]` | 双击入口挂载数；<4 说明有类没加载/hook 失败（好日志！） |
| `gesture double-tap seek dir=forward from=1234 to=6234 dur=30000 ratio=0.78` | 双击生效 |
| `gesture drag start: pos=... dur=... wasPlaying=true` / `gesture drag end: commit=true target=...` | 拖动生效 |

排障顺序（和搜索过滤一样）：
1. 没有 `module loaded` → 作用域/强停问题；
2. hook 安装日志数量不对 → 类名变了，回第 0 步重新静态找；
3. hook 都在但没 `gesture ...` 日志 → 事件没走到判断点：核对区域阈值（纵向 7%~82%）、`PlayerTracker.active()` 是否非空（是否绑定了前台 Activity）、`getDuration()` 是否 >1000；
4. 手势触发了但画面没动 → `seekTo` 调用的是不是当前真正在播的实例（看 `gesture drag start: pos/dur` 是否合理）。

---

## 5. 真机验证记录

- 2026-12-30 设备 `192.168.2.107:5555`（TB371FC，Android 13，快手 14.8.40.50567）：
  - v1.2.0：拖动可 seek，但双击仍点赞（原因见 §6.1）；拖动浮层不消失/偶发原横滑（§6.2）。
  - v1.2.1：补挂 `bik.b` 适配器后双击左右 ±5 秒、中间点赞均正常（日志 `src=tapAdapter@...a1$a`）。
  - v1.2.2：修状态机与阈值后，9 次拖动全部 `commit=true / resumed=1`、浮层自动消失、无原横滑误触；4 次双击正常。
- 相关类名/方法名是 14.8.40 混淆名，快手册升级需重找（`SeekGesture.DOUBLE_TAP_CLASSES` / `DOUBLE_TAP_ADAPTERS`、`PlayerTracker` 的类名常量都集中在文件顶部）。

---

## 6. 真机验证后的追加经验（v1.2.1 / v1.2.2，2026-12-30）

### 6.1 双击点赞有两套链路，别只挂一套
- 第一版只挂了 4 个 `onDoubleTap(MotionEvent)`（slidev2 / KMP presenter / 旧 `bif.a`），启动日志 `4/4` 全成功，但**信息流双击仍然点赞**。
- 真机定位后补上的第二套链路：`bik.a`（classes17，自定义 GestureDetector 包装）双击 → `bik.b.a(MotionEvent, boolean, int)` 点击适配器（DI 名 `DETAIL_TAP_CLICK_ADAPTER`）→ `x8()` 点赞。适配器实现类：`bif.a$a`、`nasa.a1$a`(真机命中)、`nasa.m0$a`、`SlideClickTriggerRecommendPresenter$g`。
- `findref.py ks.apk all '^Lbik/b;$' '^a$'` 一秒找到调用方；`Lgif/c`（PresenterV2）把 `List<bik.b>` 绑到 `bik.a` 上；`gif.c` 里 `ScaleHelpView id=2131308052` 可对上 `bif.a`。
- 同一次双击会回调多次（`onDoubleTap` + UP 连击分支），用 `ev.getDownTime()` 去重，避免一次双击 seek 两次。
- 教训：**hook 安装成功 ≠ 走的就是这条路**；先加"命中即打日志"，再看真机日志里 `src=` 是哪个入口。

### 6.2 手势状态机的两个坑（v1.2.2 修复）
1. `startDrag()` 里忘了 `sState = STATE_DRAG`：后续 MOVE 仍进 WATCH 分支反复 startDrag，UP 时直接放行 → `finishDrag` 永远不执行 → 浮层不自动隐藏、视频不恢复播放、提前放行的 UP 还可能触发原横滑。**凡是状态机，进入新状态的第一行就赋值，别依赖调用方**。
2. 接管阈值（18dp）比系统 `touchSlop`（~8dp）大：App 的原生横滑（ViewPager/侧滑）在更小的位移就开始了，等我们接管时已晚。接管阈值必须 ≤ `ViewConfiguration.getScaledTouchSlop()`，并且同一条 MOVE 事件我们（`Activity.dispatchTouchEvent` before）先于 App 处理，直接消费并给它补 `ACTION_CANCEL`。

### 6.3 日志基础设施
- `HookLog` 已改成：`Application.onCreate` 之前的日志先缓存，init 后补写进 `hook.log`（否则 `module loaded` / `hooked ...` 只进 logcat 很快被快手冲掉，排查时看不到 hook 安装数量）。
- 关键手势日志（`gesture drag start/end`、`gesture double-tap seek src=...`）改成始终记录，不依赖 debug 开关；失败/异常路径限频记录。

### 6.4 签名与覆盖安装（已落地）
- 统一用仓库 `keystore/debug.keystore` 后，`adb install -r dist/KsEnhance-1.2.1.apk` 从 1.2.0 直接覆盖成功，LSPosed 启用状态/作用域全部保留——**以后再也不用卸载重装**。
- 改版本只改 `AndroidManifest.xml`、`build.sh`、`build.ps1`、`MainActivity` 里的版本字符串即可。
