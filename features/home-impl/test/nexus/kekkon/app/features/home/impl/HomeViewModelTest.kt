package nexus.kekkon.app.features.home.impl

import app.cash.turbine.test
import kotlin.test.AfterTest
import kotlin.test.BeforeTest
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import nexus.kekkon.app.core.model.ThemeMode
import nexus.kekkon.app.core.model.UserSettings
import nexus.kekkon.app.core.testing.FakeSettingsRepository

@OptIn(ExperimentalCoroutinesApi::class)
class HomeViewModelTest {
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
    fun uiStateReflectsSettingsUpdates() =
        runTest(testDispatcher) {
            val repository = FakeSettingsRepository()
            val viewModel = HomeViewModel(repository)

            viewModel.uiState.test {
                assertEquals(ThemeMode.SYSTEM, awaitItem().themeMode)

                repository.emit(UserSettings(themeMode = ThemeMode.DARK, useDynamicColor = false))
                val updated = awaitItem()
                assertEquals(ThemeMode.DARK, updated.themeMode)
                assertEquals(false, updated.useDynamicColor)

                cancelAndIgnoreRemainingEvents()
            }
        }
}
