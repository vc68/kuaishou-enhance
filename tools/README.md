# tools/ —— APK 静态分析脚本（快手 / 抖音通用）

全部是纯 Python 3（只用标准库），不需要装第三方包；在仓库根目录或 `tools/` 下运行均可。
需要目标 App 的 base.apk（从设备拉，见 `research/README.md`；本仓库针对快手 `com.smile.gifmaker` 14.8.40，仓库里**不放** APK）。
示例里 `douyin-33.5.0.apk` 换成快手 `ks.apk` 即可，命令参数通用；`ui.py` 的横屏物理坐标对 192.168.2.107 平板适用。

| 脚本 | 作用 | 示例 |
|---|---|---|
| `extract_dex.py` | 从 APK 解出全部顶层 `classesN.dex` 到目录 | `python tools/extract_dex.py douyin-33.5.0.apk dex` |
| `scan.py` | 秒级扫描所有 DEX 的类名 / 字符串 | `python tools/scan.py douyin-33.5.0.apk cls '^Lcom/ss/android/ugc/aweme/feed/model/Aweme;$'`<br>`python tools/scan.py douyin-33.5.0.apk str 'aweme/v2/search/'` |
| `annos.py` | 扫描方法注解（Retrofit `@GET/@POST` 的 URL） | `python tools/annos.py douyin-33.5.0.apk '^/aweme/v1/challenge/'` |
| `findstr.py` | 找出哪个方法引用了某字符串（const-string 字节码匹配） | `python tools/findstr.py douyin-33.5.0.apk classes13.dex '^/aweme/v1/challenge/aweme/\?$'` |
| `sig.py` | 转储某类的字段 / 方法签名（不依赖 jadx，适合混淆类/大类） | `python tools/sig.py douyin-33.5.0.apk classes9.dex 'LX/0MrA;'` |
| `dex.py` | 完整 DEX 解析器（库 + CLI：`classes` / `methods` / `strings`） | `python tools/dex.py classes douyin-33.5.0.apk Aweme` |
| `axml.py` | 解析二进制 AndroidManifest.xml | `python tools/axml.py some.apk` |
| `dc.sh` | jadx 单类反编译（需装 jadx，设 `JADX=`；先 extract_dex） | `JADX=/path/to/jadx DEXDIR=./dex ./tools/dc.sh classes9.dex 'X.0MrA'` |
| `ui.py` | adb + uiautomator 界面元素转储 / 点击（真机验证） | `SERIAL=192.168.2.107:5555 python tools/ui.py all` |

## 备注

- `scan.py` / `annos.py` 直接读 APK（zip 内按需解压 DEX），不用先 extract。
- `annos.py` 只列带 Retrofit 注解的接口；用 `@Url` 动态拼 URL 的（如 `MusicAwemeApi.queryMusicAwemeList`）要用 `findstr.py` 找字符串使用者或 `dc.sh` 看代码。
- jadx 对个别混淆类会报 `DONT_GENERATE` / `Input class not found`，这时用 `sig.py` 看签名，或直接看 `research/decompiled/` 里已经反编译好的版本。
- `ui.py` 的 `input text` 仅 ASCII；平板横屏坐标是物理像素（2944x1840）。
