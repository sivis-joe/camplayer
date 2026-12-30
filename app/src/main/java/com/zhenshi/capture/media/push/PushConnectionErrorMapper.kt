package com.zhenshi.capture.media.push

import com.zhenshi.capture.R
import com.zhenshi.capture.media.ConnectionState

/** RootEncoder / 网络失败原因 → 可在界面中本地化的错误。 */
object PushConnectionErrorMapper {

    fun toUserError(raw: String?): ConnectionState.Error {
        val reason = raw?.trim().orEmpty()
        if (reason.isEmpty()) return ConnectionState.Error(R.string.push_error_connection_failed)
        if (reason.any { it in '\u4e00'..'\u9fff' }) {
            return ConnectionState.Error(reason, R.string.push_error_connection_failed)
        }

        val lower = reason.lowercase()
        return when {
            "auth" in lower -> ConnectionState.Error(R.string.push_error_auth)
            "timeout" in lower || "timed out" in lower -> ConnectionState.Error(R.string.push_error_timeout)
            "refused" in lower -> ConnectionState.Error(R.string.push_error_refused)
            "unreachable" in lower ||
                "network is unreachable" in lower ||
                "no route" in lower -> ConnectionState.Error(R.string.push_error_unreachable)
            "reset" in lower || "broken pipe" in lower || "closed" in lower ->
                ConnectionState.Error(R.string.push_error_connection_lost)
            else -> ConnectionState.Error(R.string.push_error_connection_failed)
        }
    }
}
