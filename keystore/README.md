# keystore/debug.keystore —— 本模块统一使用的 debug 签名密钥

**为什么要入库**：Android 要求同一包名（`io.github.ksenhance`）的所有版本必须用**同一把私钥**签名，
否则无法覆盖安装（`INSTALL_FAILED_UPDATE_INCOMPATIBLE`）。把 keystore 放进仓库后，
任何人 / 任何 AI / 任何机器（Linux `build.sh` 或 Windows `build.ps1`）构建出来的包签名都一致，
可以直接 `adb install -r` 升级，不需要卸载旧版（也不丢模块开关和 LSPosed 启用/作用域配置）。

## 内容

| 项 | 值 |
|---|---|
| 文件 | `keystore/debug.keystore`（PKCS12，Unix 时间戳） |
| keystore 密码 | `android` |
| key 别名 | `androiddebugkey` |
| key 密码 | `android` |
| 证书 | `CN=Android Debug, O=Android, C=US` |
| 证书 SHA-256 | `04:5D:3D:79:8C:B3:D3:85:EC:A4:C6:E4:30:E4:E0:15:5B:00:71:53:9B:6D:3A:AA:1C:7F:34:95:84:4A:A3:2C` |
| 文件 SHA-256 | `9321e39dcd192de1ea81e3a96d8b12025a7f29a611665dbe774d94f709de7627` |

- `build.sh` 默认 `KS_KEYSTORE=$ROOT/keystore/debug.keystore`；`build.ps1` 默认 `$Root\keystore\debug.keystore`。
- 当前线上 `v1.2.0` 安装包（`dist/KsEnhance-1.2.0.apk` / GitHub Release 资产）就是这把钥匙签的。

## 注意

- **不要重新生成/替换这个文件**！一旦换了钥匙，老用户就必须卸载重装（还会丢 LSPosed 配置）。
- 这是 **debug 级别**密钥且密码是公开的 `android`：只用于本地侧载 / LSPosed 模块，仓库也是公开的，任何人都能用它签同名包，
  所以**不要**把它或这套签名方式用于任何要上架 / 有真实价值或敏感数据的 App。仅作本模块的「统一更新签名」用途。
- 若确实需要换签名（例如泄露/轮换）：在 Release 说明里写清楚「需卸载旧版后重装」，并同步更新本文件指纹与 `keystore/debug.keystore`。
