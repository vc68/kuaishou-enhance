# 构建「快手净化」模块 APK（Windows / PowerShell，不依赖 Gradle）
$ErrorActionPreference = "Stop"
$Root = Split-Path -Parent $MyInvocation.MyCommand.Path
$JDK = "C:\devtools\jdk-17.0.20.1+1"
$BT = "C:\devtools\android-sdk\build-tools\35.0.0"
$AJ = "C:\devtools\android-sdk\platforms\android-35\android.jar"
# 默认用仓库内的 debug keystore：与 Linux build.sh 完全相同的一把钥匙，
# 保证 Windows/Linux/任何 AI 打出来的包签名一致，可以直接覆盖安装（不要重新生成！）
$KS = Join-Path $Root "keystore\debug.keystore"
if (-not (Test-Path $KS)) { $KS = Join-Path $env:USERPROFILE ".android\debug.keystore" }
$JAVAC = "$JDK\bin\javac.exe"
$JAVA = "$JDK\bin\java.exe"
$APK_NAME = "KsEnhance-1.2.2.apk"

Set-Location $Root
Remove-Item -Recurse -Force build, dist -ErrorAction SilentlyContinue
New-Item -ItemType Directory -Force build\stub, build\classes, build\dex, dist | Out-Null

Write-Host "[1/6] compile xposed stubs"
$stubFiles = @(Get-ChildItem stubs -Recurse -Filter *.java | ForEach-Object { $_.FullName })
& $JAVAC -encoding UTF-8 -source 8 -target 8 -Xlint:-options -d build\stub @stubFiles
if ($LASTEXITCODE -ne 0) { throw "stubs compile failed" }

Write-Host "[2/6] compile module"
$srcFiles = @(Get-ChildItem src -Recurse -Filter *.java | ForEach-Object { $_.FullName })
& $JAVAC -encoding UTF-8 -source 8 -target 8 -Xlint:-options -bootclasspath $AJ -cp "$AJ;build\stub" -d build\classes @srcFiles
if ($LASTEXITCODE -ne 0) { throw "module compile failed" }

Write-Host "[3/6] dex (d8)"
$classFiles = @(Get-ChildItem build\classes -Recurse -Filter *.class | ForEach-Object { $_.FullName })
& $JAVA -cp "$BT\lib\d8.jar" com.android.tools.r8.D8 --release --lib $AJ --min-api 28 --output build\dex @classFiles
if ($LASTEXITCODE -ne 0) { throw "d8 failed" }

Write-Host "[4/6] aapt2 link"
& "$BT\aapt2.exe" link -o build\base.apk -I $AJ --manifest AndroidManifest.xml -A assets --min-sdk-version 28 --target-sdk-version 35 --version-code 5 --version-name 1.2.2
if ($LASTEXITCODE -ne 0) { throw "aapt2 link failed" }

Write-Host "[5/6] package dex"
Add-Type -AssemblyName System.IO.Compression.FileSystem
$zip = [System.IO.Compression.ZipFile]::Open("$Root\build\base.apk", 'Update')
[System.IO.Compression.ZipFileExtensions]::CreateEntryFromFile($zip, "$Root\build\dex\classes.dex", 'classes.dex', [System.IO.Compression.CompressionLevel]::Optimal) | Out-Null
$zip.Dispose()
& "$BT\zipalign.exe" -f -p 4 build\base.apk build\aligned.apk
if ($LASTEXITCODE -ne 0) { throw "zipalign failed" }

Write-Host "[6/6] sign"
& $JAVA -jar "$BT\lib\apksigner.jar" sign --ks $KS --ks-pass pass:android --key-pass pass:android --ks-key-alias androiddebugkey --v1-signing-enabled true --v2-signing-enabled true --out "dist\$APK_NAME" build\aligned.apk
if ($LASTEXITCODE -ne 0) { throw "sign failed" }
& $JAVA -jar "$BT\lib\apksigner.jar" verify --print-certs "dist\$APK_NAME" | Select-Object -First 2
Get-Item "dist\$APK_NAME" | Select-Object FullName, Length
Write-Host "BUILD OK: dist\$APK_NAME"
