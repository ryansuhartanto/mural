package nexus.kekkon.app.shell

import androidx.compose.ui.test.ExperimentalTestApi
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.v2.runComposeUiTest
import kotlin.test.Test
import nexus.kekkon.app.core.testing.FakeSettingsRepository
import nexus.kekkon.app.features.home.impl.HomeViewModel
import nexus.kekkon.app.features.settings.impl.SettingsViewModel

@OptIn(ExperimentalTestApi::class)
class AppNavigationUiTest {
    @Test
    fun navigatesFromHomeToSettingsAndUpdatesTheme() = runComposeUiTest {
        val repository = FakeSettingsRepository()

        setContent {
            AppRoot(
                settingsRepository = repository,
                createHomeViewModel = { HomeViewModel(repository) },
                createSettingsViewModel = { SettingsViewModel(repository) },
            )
        }

        onNodeWithText("Open Settings").assertIsDisplayed().performClick()
        onNodeWithText("Settings").assertIsDisplayed()
        onNodeWithText("Dark").performClick()
        onNodeWithText("Back").performClick()
        onNodeWithText("Theme mode: DARK").assertIsDisplayed()
    }
}
