# 本项目已废弃归档
新版本地址：https://github.com/gold-huiyun/cloudflared-android-gui

# Cloudflared Android Tunnel App


一个只需粘贴 Token 即可运行 Cloudflare Tunnel 的 Android 应用（含 GitHub Actions 自动构建）。核心思路：用 `GOOS=android` 直接 `go build` 编译 cloudflared，并将其放入 `jniLibs` 作为可执行文件，前台服务调用 `cloudflared tunnel run --token <你的Token>` 即可。

## 一键构建
1. Fork 或上传本仓库到你的 GitHub。
2. 在 **Actions** 里运行 `Build cloudflared Android APK`。
3. 在构建产物（Artifacts）中下载 APK 并安装。

## 使用
- 打开 App，粘贴 **Cloudflare Tunnel Token**，点击“启动”。
- Token 可在 Dashboard 或 API 创建的远程 Tunnel 结果中获取：`cloudflared tunnel run --token <TOKEN>`。

## 参考
- cloudflared 仓库与 Releases（确认源码/版本）：https://github.com/cloudflare/cloudflared
- 通过 API 创建远程托管 Tunnel（可获取 token）：https://developers.cloudflare.com/cloudflare-one/connections/connect-networks/get-started/create-remote-tunnel-api/
- 运行参数（如 `--token`、`--logfile` 等）：https://developers.cloudflare.com/cloudflare-one/connections/connect-networks/configure-tunnels/cloudflared-parameters/run-parameters/
- Android Q+ 执行自带二进制（`jniLibs` + `extractNativeLibs=true`）：https://www.reddit.com/r/androiddev/comments/b2inbu/psa_android_q_blocks_executing_binaries-in-your/
- 前台服务规范（Android Developers）：https://developer.android.com/develop/background-work/services/fgs/launch
