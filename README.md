# camplayer

简体中文 | [English](README.en.md)

camplayer 是一款 Android 客户端，支持 USB 采集预览、网络观看和 USB 画面 RTMP 推流。

应用会跟随 Android 系统语言自动切换。中文系统使用简体中文，英文系统使用英文。两种语言下应用名称都为 \x60camplayer\x60。

## 下载

请前往 [GitHub Releases](https://github.com/sivis-joe/camplayer/releases/latest) 下载最新 APK。

当前版本为 [camplayer v1.2.0](https://github.com/sivis-joe/camplayer/releases/tag/v1.2.0)。

APK 支持 Android 7.0 及以上版本。使用 USB 采集还需要手机支持 USB OTG。

## 功能

- USB UVC 摄像头或采集卡低延迟预览
- 采集卡支持 UAC 音频时同步播放声音
- RTMP 和 RTSP 网络观看
- USB 画面 RTMP 推流
- 根据设备能力选择分辨率和帧率
- 保存播放历史和推流地址
- 暗色紧凑界面，自动提供中英文文案

## 使用方法

### USB 预览

通过 USB OTG 连接 UVC 摄像头或采集卡。打开「设备」页面，允许 USB、相机和麦克风权限，然后点击「打开画面」。

需要调整画面时，展开「画面设置」选择分辨率和帧率。设备信息按钮可以查看 USB 的 VID 和 PID。

### 网络观看

打开「网络」页面，输入 \x60rtmp://\x60 或 \x60rtsp://\x60 播放地址，然后点击「开始观看」。

### RTMP 推流

先打开 USB 画面。在播放页打开推流控制，选择已保存的推流地址和画质，然后点击「开始推流」。

推流期间本机预览会暂停，停止推流后恢复。目前不支持将网络源再次推流。

## 要求

- Android 7.0 或更高版本
- USB 采集需要手机支持 USB OTG
- 网络观看需要可访问 RTMP 或 RTSP 地址
- 推流需要可访问 RTMP 推流地址

## 构建

需要 JDK 17、Android SDK Platform 37.0、NDK 28.2.13676358 和 CMake 3.22.1。

Windows 上建议将项目放在只包含英文字符的路径中。

\x60\x60\x60powershell
.\gradlew.bat :app:testDebugUnitTest
.\gradlew.bat :app:assembleDebug
.\gradlew.bat :app:assembleRelease
\x60\x60\x60

默认中文文案位于 \x60app/src/main/res/values/strings.xml\x60。英文文案位于 \x60app/src/main/res/values-en/strings.xml\x60。新增文案时请保持格式参数编号一致。

## 项目说明

本仓库是 [sky22333/camplayer](https://github.com/sky22333/camplayer) 的本地化分支，保留原有采集、播放和推流流程。

## 预览

<div style="display:inline-block">
<img src=".github/demo.jpg" alt="camplayer 预览" width="230">
</div>
