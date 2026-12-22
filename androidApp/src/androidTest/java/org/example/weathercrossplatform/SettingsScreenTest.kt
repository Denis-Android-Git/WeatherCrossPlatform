package org.example.weathercrossplatform

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.assertTextEquals
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.junit4.v2.createAndroidComposeRule
import com.example.androidapp.TestActivity
import org.example.weathercrossplatform.presentation.settings_screen.SettingsScreen
import org.example.weathercrossplatform.presentation.settings_screen.SettingsScreenAction
import org.example.weathercrossplatform.presentation.settings_screen.SettingsScreenState
import org.junit.Rule
import org.junit.Test

class SettingsScreenTest {

    @get:Rule
    val composeTestRule = createAndroidComposeRule<TestActivity>()

    @Test
    fun settingsScreen_changesTemperatureUnit_whenAnotherOptionIsSelected() {
        composeTestRule.setContent {
            var state by remember {
                mutableStateOf(
                    SettingsScreenState(
                        isLiquidGlassAvailable = true
                    )
                )
            }

            MaterialTheme {
                SettingsScreen(
                    state = state,
                    onAction = { action ->
                        state = state.reduce(action)
                    },
                    onBackButtonClick = {}
                )
            }
        }

        composeTestRule.onNodeWithText("Settings").assertIsDisplayed()
        composeTestRule.onNodeWithText("Measure units").assertIsDisplayed()
        composeTestRule.onNodeWithText("About application").assertIsDisplayed()
        composeTestRule
            .onNodeWithTag("settings_temperature_value", useUnmergedTree = true)
            .assertTextEquals("°C")

        composeTestRule
            .onNodeWithTag("settings_temperature_dropdown", useUnmergedTree = true)
            .performClick()
        composeTestRule.onNodeWithText("°F").assertIsDisplayed().performClick()

        composeTestRule
            .onNodeWithTag("settings_temperature_value", useUnmergedTree = true)
            .assertTextEquals("°F")
        composeTestRule
            .onNodeWithTag("settings_privacy_policy", useUnmergedTree = true)
            .assertIsDisplayed()
    }

    private fun SettingsScreenState.reduce(action: SettingsScreenAction): SettingsScreenState {
        return when (action) {
            is SettingsScreenAction.SetDropDownTempExpanded -> copy(
                isDropTempExpanded = action.value
            )

            is SettingsScreenAction.SetDropDownWindExpanded -> copy(
                isDropWindExpanded = action.value
            )

            is SettingsScreenAction.SetDropDownPressureExpanded -> copy(
                isDropPressureExpanded = action.value
            )

            is SettingsScreenAction.SetTempUnit -> copy(
                isTempC = action.value,
                isDropTempExpanded = false
            )

            is SettingsScreenAction.SetWindSpeedUnit -> copy(
                isWindKph = action.value,
                isDropWindExpanded = false
            )

            is SettingsScreenAction.SetPressureUnit -> copy(
                isPressureMb = action.value,
                isDropPressureExpanded = false
            )

            is SettingsScreenAction.SetLiquidGlass -> copy(
                isLiquidGlassOn = action.value
            )

            SettingsScreenAction.OpenPrivacyPolicy -> this
        }
    }
}
