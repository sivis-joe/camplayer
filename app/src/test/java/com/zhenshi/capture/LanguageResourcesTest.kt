package com.zhenshi.capture

import com.zhenshi.capture.media.MediaOpenException
import com.zhenshi.capture.media.VideoProfile
import com.zhenshi.capture.media.toOpenError
import java.io.File
import java.util.Locale
import javax.xml.parsers.DocumentBuilderFactory
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test
import org.w3c.dom.Element

class LanguageResourcesTest {
    private val chinese = strings("values")
    private val english = strings("values-en")

    @Test
    fun englishCoversAllMessagesAndPreservesFormatArguments() {
        assertEquals("camplayer", chinese["app_name"])
        assertEquals(chinese.keys - "app_name", english.keys)
        val argument = Regex("""%\d+[$][ds]""")
        fun arguments(text: String) = argument.findAll(text).map { it.value }.sorted().toList()
        for ((key, value) in english) {
            assertTrue(key, value.isNotBlank())
            assertFalse(key, value.any { it in '\u4e00'..'\u9fff' })
            assertEquals(key, arguments(chinese.getValue(key)), arguments(value))
        }
    }

    @Test
    fun profileAndNotificationUseTheCurrentLanguage() {
        val profile = VideoProfile(1280, 720, 30)
        fun label(strings: Map<String, String>) =
            profile.label(strings.getValue("usb_profile_fps").format(Locale.ROOT, profile.fps))
        assertEquals("1280×720 · 30 帧/秒", label(chinese))
        assertEquals("1280×720 · 30 fps", label(english))
        for (strings in listOf(chinese, english)) {
            val title = strings.getValue("push_notification_title").format(chinese.getValue("app_name"))
            assertTrue(title, title.startsWith("camplayer "))
        }
    }

    @Test
    fun appErrorsKeepTheirResourceIdUntilDisplayed() {
        val error = MediaOpenException(R.string.usb_access_denied).toOpenError(R.string.usb_open_failed)
        assertEquals(R.string.usb_access_denied, error.messageRes)
        assertNull(error.message)
    }

    private fun strings(folder: String): Map<String, String> {
        val file = File("src/main/res/$folder/strings.xml")
        val doc = DocumentBuilderFactory.newInstance().newDocumentBuilder().parse(file)
        val nodes = doc.getElementsByTagName("string")
        return (0 until nodes.length).associate { index ->
            val element = nodes.item(index) as Element
            element.getAttribute("name") to element.textContent
        }
    }
}
