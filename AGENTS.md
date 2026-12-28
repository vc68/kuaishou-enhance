# AGENTS.md —— 给接手的 AI / 开发者

你在维护一个 **LSPosed（Xposed）模块「快手净化 / KsEnhance」**：面向快手 `com.smile.gifmaker` 14.8.40（`14.8.40.50567`），同时兼容极速版 `com.kuaishou.nebula`。功能：去广告、屏蔽直播、搜索结果过滤已赞视频、搜索增强（关键词相关性过滤 / 同作者去重 / 命中词优先排序）、运行日志。模块内可逐项开关。

当前状态：**v1.0.0 可用；「搜索过滤已赞」+「关键词相关性过滤」已真机日志验证**（`#Abracadabra`：4 页分别删掉已赞 10 / 6+1 无关 / 6 / 4+3 无关，用户肉眼确认已赞视频消失）。**去广告、屏蔽直播、去重、命中排序、极速版、话题 tab 尚未在真机验证**，按需补测（v1.1.0 新增屏蔽直播，待测）。

## 先读哪些文件

| 需求 | 看这里 |
|---|---|
| 逆向结论（类 / 字段 / 接口 / 搜索参数 / 踩过的坑） | `docs/KUAISHOU_14.8.40_NOTES.md` |
| 构建、安装、看日志、常见坑、回归清单 | `docs/DEV_AND_DEBUG.md` |
| 代码地图 / 怎么加功能 / 适配新版本 | `docs/ITERATION_GUIDE.md` |
| 真实运行日志样例（已验证过滤生效） | `docs/testlogs/2026-12-27-search-filter.log` |
| 关键类反编译节选（SearchResultResponse / SearchItem / QPhoto / 搜索接口 / SearchPage 等） | `research/decompiled/` |
| 纯 Python APK 静态分析脚本（扫类名/字符串/注解/签名/找字符串引用） | `tools/`（说明见 `tools/README.md`） |
| 模块源码 | `src/io/github/ksenhance/`（入口 `hook/HookEntry.java`，核心 `hook/Filter.java`） |

## 核心设计（一句话版）

- Hook `retrofit2.converter.gson.GsonResponseBodyConverter.convert` 拿到解析后的响应；**快手 Retrofit 返回 `t4n.d` 包装，`SearchResultResponse` 在 `t4n.d.a`**，`vzm.j` chunk 看 `mChunkResponse`。
- 搜索响应：原地过滤 `BaseSearchResultResponse.mNormalItems`（主结果，全功能）以及 `mRecoItems` / `mAtmosFeedSearchItems` / `mItems`（仅广告+已赞）。
  - 广告判定 `adReason(SearchItem)`：`mItemType ∈ AD_*`、`mAdFeeds` 非空、`mHasShowAdElement`、`mCommercialAdKBoxType` 非 UNKNOWN 且非 null、`getAdCardType()` 非空、`mPhoto` 的 `QPhoto.getAdvertisement()!=null`。
  - 已赞判定 `QPhoto.isLiked()`（底层 `PhotoMeta.mLiked==1`）。
  - 相关性：`Filter.isRelevant(caption+userName, keyword)`，宽松策略（中文去停用字后 ≥1/3 汉字命中才保留）。
- 关键词来源：hook `gkm.w.f(String path, Map map)` / `g.map` 的 before，读 `map.get("keyword")` / `pcursor`（`pcursor` 空=第一页，重置去重集合）。OkHttp `Request$Builder.build` hook 保留为兜底（实测没抓到搜索请求）。
- 非搜索响应：`filterDeep(root, doAds, doLive)` 递归（限深 5、限 4000 节点，深层每项用 `removeIfBlocked`）删列表里 `QPhoto` 广告（`getAdvertisement()!=null || isAd()`）、`PhotoAdvertisement` / `InStreamAdInfo`，以及直播 `QPhoto`（`isLiveStream()` 即 `mEntity instanceof LiveStreamFeed`，或 `getLivePreviewModel()!=null`）；搜索响应里直播卡片按 `isLiveItem`：`mItemType ∈ {LIVE_STREAM, HOT_LIVE_ITEM, LIVE_RECORD_CARD, TYPE_AD_BRAND_LIVE}` 或 `mPhoto/mLivePhoto/mFeeds[0]` 是直播 `QPhoto`。
- 屏蔽直播开关 key：`block_live`（默认开）；日志 `search filtered ... live=N` / `feed filtered ads=.. live=..`。
- 开关/日志：模块 App `ContentProvider` `content://io.github.ksenhance.config`：`get_config` / `log` / `get_logs` / `clear_logs`，800ms 缓存。

## 常用命令

```bash
# 构建：在 Windows 上（Linux 本机没有 JDK/aapt2；仓库拷到 Windows 后跑）
pwsh -NoProfile -ExecutionPolicy Bypass -File C:\Users\l\ks-enhance\build.ps1
# 产物 dist\KsEnhance-1.1.0.apk

# 安装 + 强停快手（adb 在 Windows：D:\bx\platform-tools\adb.exe；设备 192.168.2.107:5555）
adb connect 192.168.2.107:5555
adb -s 192.168.2.107:5555 install -r dist/KsEnhance-1.0.0.apk
adb -s 192.168.2.107:5555 shell "am force-stop com.smile.gifmaker"

# 读日志（历史以文件为准，logcat 会被快手日志冲掉）
adb -s 192.168.2.107:5555 shell "content call --uri content://io.github.ksenhance.config --method get_logs"
adb -s 192.168.2.107:5555 shell "content call --uri content://io.github.ksenhance.config --method clear_logs"
adb -s 192.168.2.107:5555 shell "logcat -d -s KsEnhance:I | tail -50"
adb -s 192.168.2.107:5555 shell "content call --uri content://io.github.ksenhance.config --method get_config"
```

（Linux Mint 上通过 `ssh win10 '<PowerShell 命令>'` 在 Windows 上执行 adb/pwsh；本机无 git/java/adb。）

## 硬性约束 / 踩过的坑

1. **不要把快手 APK / dex 提交进仓库**（188MB）。需要重新分析时按 `research/README.md` 从设备拉 `base.apk`，用 `tools/` 扫，不要提交。
2. **`t4n.d` 包装**：`GsonResponseBodyConverter.convert` 的返回类型是 `t4n.d`（字段 `a` 才是真正响应）；标准 Retrofit converter 用 `TypeAdapter.read(JsonReader)`，**不会调用 `Gson.fromJson`**，所以 `Gson.fromJson` hook 实测从未命中；搜索过滤必须靠 converter hook + 剥 `t4n.d.a`。
3. **`SearchItem.mCommercialAdKBoxType` 默认值是 `AdKBoxType.UNKNOWN`（非 null）**：不能用“非 null 即广告”，否则整页 20 条全被当广告删光，用户看到“无相关内容”。只有 `AD_CANAL_KBOX` / `AD_TK_KBOX` 才算广告。
4. **改完必须重装 + 强停快手**：LSPosed 只在进程启动注入；重装后 LSPosed 的启用/作用域配置保留，不用重新勾。
5. **Xposed 桩签名**：`XposedBridge.hookAllMethods` 返回 `Set<XC_MethodHook.Unhook>`，写错运行期 `NoSuchMethodError` 全部 hook 静默失效。
6. 调试时先打开模块里的「详细日志」（debug=true），日志会有 `json type=... src=...`、`search request keyword=...`、`search scan ...`、`search filtered ... adReasons={...}`。
7. 过滤是幂等的：同一响应可能被 converter hook 调两次，`Filter` 用 `sLastHandled` 2 秒内同对象去重；去重集合（同作者/同 photoId）在关键词变化或 `pcursor` 为空时清空。
8. `filterDeep` 不要在 `SearchResultResponse` 上直接跑（走搜索分支）；搜索项内的广告/直播用 `adReason` / `isLiveItem` / `stripAdFromItem`，不要混用。

## 待办 / 迭代建议

- **验证去广告**：现有日志 `ads=0` 只是那几页没广告。刷信息流/搜带广告词，确认日志出现 `search filtered ads=N adReasons={...}` 或 `ads removed=N src=converter type=...`；如广告没被去干净，看 `adReasons` 和 `json type=` 找广告所在模型。
- **屏蔽直播（v1.1.0 新增）**：需真机验证信息流/搜索里的直播卡是否被清掉；日志看 `feed filtered ... live=N` / `search filtered ... live=N`。若还有漏网直播，先看它是不是非 `QPhoto` 的独立卡片（`json type=` / `adReasons` 思路排查）。`SearchResultResponse.mEntryLive`（直播入口字段）暂未置空。
- **开屏广告**（`com.kuaishou.commercial.splash` 一整套混淆类）尚未处理，需要真机日志/反编译确认入口后再加。
- **话题 tab / 综合 tab**：`SearchResultResponse` 同模型，理论上已覆盖；如某 tab 无过滤日志，查它的接口是否不是 `SearchResultResponse`（看 `json type=`）。
- **严格相关性模式**：当前 `isRelevant` 宽松防误杀；若要更准可加开关（如 bigram 覆盖率阈值），改 `Filter.isRelevant`。
- **搜索请求 hook 版本适配**：`gkm.w.f/g` 是 14.8.40 混淆名，升级后可能变化；日志 `search request keyword=` 消失即需重新定位（`research/decompiled/search_http_f.java` 里 `t3()` 调 `gkm.w.f(requestPath, map)`；`gkm.x` 是 Retrofit 接口）。
- 去重 / 命中排序 / 极速版 / 同名 tab 过滤等开关默认关或未实测。

## 版本

- v1.0.0（2026-12-27）：首个可用版；修复 `t4n.d` 拆包、关键词来源、`AdKBoxType.UNKNOWN` 误判；真机验证搜索已赞过滤 + 相关性过滤。
- v1.1.0（2026-12-28）：新增「屏蔽直播」（信息流/搜索直播卡片过滤 + 开关 `block_live` + 日志 `live=`）。
