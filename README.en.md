# camplayer

[简体中文](README.md) | English

camplayer is an Android client for low-latency USB capture preview, network playback, and USB camera RTMP streaming.

The app follows the Android system language automatically. Simplified Chinese is used on Chinese systems and English is used on English systems. The app name is \x60camplayer\x60 in both languages.

## Download

Download the latest APK from [GitHub Releases](https://github.com/sivis-joe/camplayer/releases/latest).

The current release is [camplayer v1.2.0](https://github.com/sivis-joe/camplayer/releases/tag/v1.2.0).

The APK supports Android 7.0 and newer. USB capture also requires USB OTG support.

## Features

- Low-latency preview from a USB UVC camera or capture card
- Audio playback from a UAC capture device when available
- RTMP and RTSP network playback
- USB camera RTMP streaming
- Resolution and frame-rate selection from the device capability list
- Saved playback history and streaming destinations
- Dark, compact interface with automatic Chinese and English localization

## Use the app

### USB preview

Connect a UVC camera or capture card through USB OTG. Open the Devices tab, allow USB, camera, and microphone access, then tap Start preview.

Open Video settings when you need to select a resolution and frame rate. The device info button shows the USB vendor and product IDs.

### Network playback

Open the Network tab, enter an \x60rtmp://\x60 or \x60rtsp://\x60 playback URL, then tap Play.

### RTMP streaming

Start a USB preview first. Open the streaming controls from the player, choose a saved destination and video quality, then tap Start streaming.

The local preview pauses during streaming and resumes when streaming stops. Forwarding a network source is not supported.

## Requirements

- Android 7.0 or newer
- USB OTG support for UVC capture
- A reachable RTMP or RTSP source for network playback
- A reachable RTMP destination for streaming

## Build

Use JDK 17, Android SDK Platform 37.0, NDK 28.2.13676358, and CMake 3.22.1.

Windows builds work best from a path that contains only English characters.

\x60\x60\x60powershell
.\gradlew.bat :app:testDebugUnitTest
.\gradlew.bat :app:assembleDebug
.\gradlew.bat :app:assembleRelease
\x60\x60\x60

The default Chinese strings are in \x60app/src/main/res/values/strings.xml\x60. English strings are in \x60app/src/main/res/values-en/strings.xml\x60. Keep format arguments aligned when adding a string.

## Project status

This repository is a localization-focused fork of [sky22333/camplayer](https://github.com/sky22333/camplayer). The existing capture, playback, and streaming flows are preserved.

## Preview

<div style="display:inline-block">
<img src=".github/demo.jpg" alt="camplayer preview" width="230">
</div>
