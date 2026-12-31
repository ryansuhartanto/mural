package nexus.kekkon.app.features.settings.impl

import app.cash.turbine.test
import kotlin.test.AfterTest
import kotlin.test.BeforeTest
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import nexus.kekkon.app.core.model.ThemeMode
import nexus.kekkon.app.core.testing.FakeSettingsRepository

@OptIn(ExperimentalCoroutinesApi::class)
class SettingsViewModelTest {
    private val testDispatcher = StandardTestDispatcher()

    @BeforeTest
    fun setUp() {
        Dispatchers.setMain(testDispatcher)
    }

    @AfterTest
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun updatesThemeAndDynamicColorInRepository() =
        runTest(testDispatcher) {
            val repository = FakeSettingsRepository()
            val viewModel = SettingsViewModel(repository)

            viewModel.uiState.test {
                val initial = awaitItem()
                assertEquals(ThemeMode.SYSTEM, initial.themeMode)
                assertEquals(true, initial.useDynamicColor)

                viewModel.onThemeModeSelected(ThemeMode.LIGHT)
                advanceUntilIdle()
                assertEquals(ThemeMode.LIGHT, awaitItem().themeMode)

                viewModel.onDynamicColorToggled(false)
                advanceUntilIdle()
                assertEquals(false, awaitItem().useDynamicColor)

                cancelAndIgnoreRemainingEvents()
            }
        }
}
