# 快手净化（KsEnhance）— LSPosed 模块

面向 **快手 `com.smile.gifmaker` 14.8.40**（`14.8.40.50567`）的 LSPosed 模块，同时兼容快手极速版 `com.kuaishou.nebula`。

功能：

1. **去广告**：过滤信息流 / 搜索结果里的广告视频与广告卡片。
2. **屏蔽直播**：隐藏信息流 / 搜索结果里的直播卡片（正在直播、直播回放卡、热榜直播等）。
3. **搜索过滤已赞**：搜索结果里你已经点赞过的视频自动隐藏（不显示）。
4. **搜索增强**：按搜索词做本地相关性过滤（只剔除明显不相干的结果）、同作者去重（可选）、命中词优先排序（可选）。
5. **日志**：模块内「查看运行日志」或 adb 读取，供 AI/开发者排查。

> 「我 → 喜欢 / 赞过」等列表不会被过滤（只处理搜索结果响应）。

## 产物与目录

```
ks-enhance/
├─ dist/KsEnhance-1.1.0.apk      已签名安装包（debug 签名）
├─ AGENTS.md                     ★ 给 AI / 接手开发者的入口（状态、命令、坑、待办）
├─ src/io/github/ksenhance/      模块源码（UI + Hook）
├─ stubs/                        仅编译用的旧版 Xposed API 桩（不打进 APK）
├─ build.ps1                     Windows 构建脚本（aapt2 + javac + d8 + zipalign + apksigner）
├─ docs/
│  ├─ KUAISHOU_14.8.40_NOTES.md  快手 14.8.40 逆向结论（类/字段/接口/搜索参数/实测修正）
│  ├─ DEV_AND_DEBUG.md           构建、安装、日志、常见坑、回归清单
│  ├─ ITERATION_GUIDE.md         代码地图、加开关示例、适配新版本步骤
│  └─ testlogs/                  真机运行日志样例（过滤生效记录）
├─ research/
│  ├─ README.md                  反编译资料索引 + 如何从设备拉 APK 重新分析
│  └─ decompiled/                关键类反编译节选（SearchResultResponse/SearchItem/QPhoto/搜索接口等）
└─ tools/                        纯 Python APK 分析脚本（scan/annos/sig/findstr/dex…）
```

> 快手 APK 本体不在仓库里（188MB，没必要）。要重新拆包时按 `research/README.md` 从设备拉取。

## 安装 & 启用

1. 安装 `dist/KsEnhance-1.0.0.apk`（adb：`adb -s 192.168.2.107:5555 install -r KsEnhance-1.0.0.apk`）。
2. 打开 **LSPosed 管理器 → 模块 → 快手净化**，打开开关；点进去 **作用域勾选「快手」**（需要极速版再勾快手极速版）。
3. **强行停止快手**后重新打开（LSPosed 只在进程启动时注入模块）。
4. 打开「快手净化」App 可按需调整开关（约 1 秒内生效，不用重启快手）。

## 开关说明

| 开关 | 默认 | 说明 |
|---|---|---|
| 启用模块（总开关） | 开 | 关闭后全部功能不生效 |
| 去广告 | 开 | 移除信息流 / 搜索中的广告视频（`QPhoto.getAdvertisement()!=null`）与广告卡片（`AD_PHOTO`、`TYPE_AD_*`、`mAdFeeds`、`getAdCardType()` 非空等） |
| 屏蔽直播 | 开 | 移除列表里的直播 `QPhoto`（`isLiveStream()` 为真，即 `mEntity instanceof LiveStreamFeed`；或 `getLivePreviewModel()!=null`）以及搜索卡片类型 `LIVE_STREAM` / `HOT_LIVE_ITEM` / `LIVE_RECORD_CARD` / `TYPE_AD_BRAND_LIVE` |
| 搜索过滤已赞 | 开 | 搜索响应 `SearchResultResponse.mNormalItems` 等列表里，`QPhoto.isLiked()` 为真的视频整项移除；聚合卡片只删已赞的那条 |
| 关键词相关性过滤 | 开 | 用搜索词判断视频文案（caption + 作者名）是否明显不相干，明显不相干的隐藏；宽松策略（见下） |
| 同作者去重 | 关 | 同一页/翻页里同一作者只保留第一条视频（换关键词或回到第一页会重置） |
| 命中词优先排序 | 关 | 文案完整包含搜索词的视频排到本页最前（稳定排序） |
| 详细日志 | 关 | 记录搜索请求关键词、每次 `search scan/filtered`、识别到的响应类型（每种类型只记一次） |

相关性判定（`Filter.isRelevant`，宁可放过不误杀）：

- 归一化（小写、去标点空格）后文案包含完整关键词 → 保留；
- 多词关键词任一 token 出现 → 保留；
- 纯英文/数字：长度 ≥4 允许前/后缀 4 字符匹配，否则需完整出现；
- 含中文：关键词去掉停用字后，至少 **1/3 的汉字**出现在文案/作者名里 → 保留，否则判为不相干。

## 日志与排障

模块内：打开「快手净化」→「查看运行日志」（可刷新 / 清空 / 长按复制）。

adb（历史日志以文件为准，logcat 会被快手日志冲掉）：

```bash
ADB=/path/to/adb; D=192.168.2.107:5555
"$ADB" -s $D shell "logcat -d -s KsEnhance:I | tail -80"
"$ADB" -s $D shell "content call --uri content://io.github.ksenhance.config --method get_config"
"$ADB" -s $D shell "content call --uri content://io.github.ksenhance.config --method get_logs"
"$ADB" -s $D shell "content call --uri content://io.github.ksenhance.config --method clear_logs"
```

日志里会包含：

- `module loaded: pkg=... proc=...`、`application ready: ...`
- `hooked Gson.fromJson(JsonReader, Type)`、`hooked GsonResponseBodyConverter.convert`、`hooked okhttp3.Request$Builder.build`（哪一个安装失败会明确写 `failed`）
- `search request keyword=... pcursor=... path=...`（详细日志）
- `search filtered src=converter ads=.. live=.. liked=.. irrelevant=.. dup=.. normal=A->B kw=... adReasons={...} class=...`（发生过滤时必记）
- `search scan src=converter ads=0 live=0 liked=0 items=N kw=... class=...`（详细日志：每个搜索响应都记）
- `feed filtered ads=N live=M src=converter type=...`（信息流 / 非搜索响应里删掉广告或直播时）
- `json type=xxx src=gson`（详细日志：每种响应类型只记一次，用来确认快手走的解析路径）

如果某个功能不生效，先看日志里有没有 `module loaded` / `hooked ...`：没有就是模块没注入（作用域/强停）；有 `hooked` 但没有 `search scan` 就是搜索没走 Gson 的标准路径或接口变了，把日志发给开发者即可定位。

## 实现原理（一句话版）

- Hook `retrofit2.converter.gson.GsonResponseBodyConverter.convert` 拿到已解析完成的响应对象（快手 Retrofit 实际返回 `t4n.d` 包装，`SearchResultResponse` 在其字段 `a`；`vzm.j` 看 `mChunkResponse`）；另加 `Gson.fromJson(JsonReader, Type)` 兜底。
- 搜索响应 `SearchResultResponse` / chunk 包装 `vzm.j{mChunkResponse}`：过滤 `mNormalItems`、`mAtmosFeedSearchItems`、`mRecoItems`、`mItems` 里的 `SearchItem`。
- 其他响应：`filterDeep` 递归（限深 5、限 4000 节点、跳过系统/三方类）删除列表里 `QPhoto` 广告（`getAdvertisement()!=null` / `isAd()`）、`PhotoAdvertisement` / `InStreamAdInfo`，以及直播 `QPhoto`（`isLiveStream()` / `getLivePreviewModel()!=null`）。搜索响应里直播卡片按 `mItemType ∈ LIVE_*` 或 `mPhoto/mLivePhoto/mFeeds[0]` 是直播 `QPhoto` 判定。
- 搜索关键词通过 hook 快手搜索请求方法 `gkm.w.f(path, map)` / `g.map` 的 `keyword` / `pcursor` 参数获取（OkHttp URL  Hook 保留为兜底），用于相关性判定、去重状态重置、命中排序。
- 开关/日志通道：模块 App `ContentProvider`（`content://io.github.ksenhance.config`）：`get_config` / `log` / `get_logs` / `clear_logs`，800ms 缓存。

## 重新构建

```powershell
# Windows（路径可在 build.ps1 顶部改）
pwsh -NoProfile -ExecutionPolicy Bypass -File build.ps1
# 输出 dist\KsEnhance-1.1.0.apk
```

依赖：JDK 17、Android SDK build-tools 35.0.0、platforms/android-35、`~/.android/debug.keystore`（alias `androiddebugkey`，密码 `android`）。

## 已知限制

- **开屏广告** 未处理（快手开屏广告是一套独立的 `com.kuaishou.commercial.splash` 流程，需要真机日志确认入口后再加）；本版去广告覆盖信息流与搜索结果内的广告视频/广告卡片。
- 搜索过滤发生在响应模型层：若整页结果全被过滤会变成空页，需要上滑加载下一页（不会死循环）。
- 相关性过滤是本地启发式，只剔除明显不相干的结果；若误杀可在模块里关掉，或把日志里的 `kw=` 和被误杀视频文案发给开发者调阈值。
- 只适配快手 14.8.40.x（类名/字段来自该版本静态逆向）；快手升级后若字段改名，日志会出现 `search scan ... items=0` 或不再出现 `search filtered`，需要按新版本重新核对字段。
