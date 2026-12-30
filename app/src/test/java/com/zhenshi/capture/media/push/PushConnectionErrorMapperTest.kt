package com.zhenshi.capture.media.push

import com.zhenshi.capture.R
import org.junit.Assert.assertEquals
import org.junit.Test

class PushConnectionErrorMapperTest {

    private val strings = mapOf(
        R.string.push_error_auth to "推流鉴权失败",
        R.string.push_error_timeout to "推流连接超时",
        R.string.push_error_refused to "推流服务器拒绝连接",
        R.string.push_error_unreachable to "无法访问推流服务器",
        R.string.push_error_connection_lost to "推流连接已断开",
        R.string.push_error_connection_failed to "推流连接失败",
    )

    private fun resolve(raw: String?): String {
        val error = PushConnectionErrorMapper.toUserError(raw)
        return error.message ?: strings.getValue(error.messageRes)
    }

    @Test
    fun keepsChineseMessage() {
        assertEquals(
            "USB 推流打开失败",
            resolve("USB 推流打开失败"),
        )
    }

    @Test
    fun mapsAuthTimeoutRefused() {
        assertEquals(
            "推流鉴权失败",
            resolve("Auth error"),
        )
        assertEquals(
            "推流连接超时",
            resolve("Connection timeout"),
        )
        assertEquals(
            "推流服务器拒绝连接",
            resolve("Connection refused"),
        )
    }

    @Test
    fun mapsUnreachableAndReset() {
        assertEquals(
            "无法访问推流服务器",
            resolve("Network is unreachable"),
        )
        assertEquals(
            "推流连接已断开",
            resolve("Connection reset by peer"),
        )
    }

    @Test
    fun unknownEnglishFallsBackToGeneric() {
        assertEquals(
            "推流连接失败",
            resolve("weird library dump XYZ"),
        )
        assertEquals(
            "推流连接失败",
            resolve(null),
        )
        assertEquals(
            "推流连接失败",
            resolve("  "),
        )
    }
}
