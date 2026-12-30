package com.zhenshi.capture.util

import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.res.stringResource
import com.zhenshi.capture.R
import com.zhenshi.capture.media.ConnectionState
import com.zhenshi.capture.media.SignalSource
import com.zhenshi.capture.media.SourceKeys
import com.zhenshi.capture.media.VideoProfile

@Composable
fun VideoProfile.displayLabel(): String = label(stringResource(R.string.usb_profile_fps, fps))

@Composable
fun ConnectionState.Error.displayMessage(): String {
    // 外部库可能只返回中文诊断，英文界面此时显示对应的本地化提示。
    val english = LocalConfiguration.current.locales[0].language == "en"
    return message?.takeUnless { english && it.any { c -> c in '\u4e00'..'\u9fff' } }
        ?: stringResource(messageRes)
}

fun SignalSource.displayName(): String = when (this) {
    is SignalSource.UsbDevice -> name
    is SignalSource.RtmpUrl -> url
    is SignalSource.RtspUrl -> url
}

@Composable
private fun formatSignalSourceLabel(source: SignalSource): String = when (source) {
    is SignalSource.UsbDevice -> stringResource(R.string.push_source_usb, source.name)
    is SignalSource.RtmpUrl -> stringResource(R.string.push_source_network, source.url)
    is SignalSource.RtspUrl -> stringResource(R.string.push_source_network, source.url)
}

@Composable
fun formatHistoryLabel(raw: String): String {
    val source = SourceKeys.decode(raw)
    return if (source != null) {
        formatSignalSourceLabel(source)
    } else {
        raw
    }
}
