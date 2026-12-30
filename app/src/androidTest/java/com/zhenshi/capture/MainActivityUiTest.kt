package com.zhenshi.capture

import androidx.annotation.StringRes
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.v2.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.onNodeWithContentDescription
import androidx.compose.ui.test.performClick
import androidx.test.ext.junit.runners.AndroidJUnit4
import dagger.hilt.android.testing.HiltAndroidRule
import dagger.hilt.android.testing.HiltAndroidTest
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

/**
 * 主流程仪器化冒烟：导航、Tab 切换、关键控件可见。
 * 需在已连接模拟器/真机上运行 connectedDebugAndroidTest。
 */
@HiltAndroidTest
@RunWith(AndroidJUnit4::class)
class MainActivityUiTest {

    @get:Rule(order = 0)
    val hiltRule = HiltAndroidRule(this)

    @get:Rule(order = 1)
    val composeRule = createAndroidComposeRule<MainActivity>()

    private fun text(@StringRes id: Int) = composeRule.activity.getString(id)

    @Before
    fun setUp() {
        hiltRule.inject()
    }

    @Test
    fun startDestination_isUsbDevices() {
        composeRule.onNodeWithContentDescription(text(R.string.cd_nav_devices)).assertIsDisplayed()
        composeRule.onNodeWithText(text(R.string.usb_refresh)).assertIsDisplayed()
    }

    @Test
    fun bottomNav_switchesToNetworkTab() {
        composeRule.onNodeWithContentDescription(text(R.string.cd_nav_network)).performClick()
        composeRule.onNodeWithText(text(R.string.network_play)).assertIsDisplayed()
    }

    @Test
    fun bottomNav_switchesToPushTab() {
        composeRule.onNodeWithContentDescription(text(R.string.cd_nav_push)).performClick()
        composeRule.onNodeWithText(text(R.string.push_target_add_action)).assertIsDisplayed()
        composeRule.onNodeWithText(text(R.string.push_target_add)).assertIsDisplayed()
    }

    @Test
    fun bottomNav_switchesToSettingsTab() {
        composeRule.onNodeWithContentDescription(text(R.string.cd_nav_settings)).performClick()
        composeRule.onNodeWithText(text(R.string.settings_about)).assertIsDisplayed()
        composeRule.onNodeWithText("camplayer").assertIsDisplayed()
    }

    @Test
    fun bottomNav_returnsToUsbFromNetwork() {
        composeRule.onNodeWithContentDescription(text(R.string.cd_nav_network)).performClick()
        composeRule.onNodeWithText(text(R.string.network_play)).assertIsDisplayed()
        composeRule.onNodeWithContentDescription(text(R.string.cd_nav_devices)).performClick()
        composeRule.onNodeWithText(text(R.string.usb_refresh)).assertIsDisplayed()
    }
}
