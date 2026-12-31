package nexus.kekkon.app.core.testing

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.update
import nexus.kekkon.app.core.data.SettingsRepository
import nexus.kekkon.app.core.model.ThemeMode
import nexus.kekkon.app.core.model.UserSettings

class FakeSettingsRepository(initial: UserSettings = UserSettings()) : SettingsRepository {
    private val state = MutableStateFlow(initial)

    override val userSettings: Flow<UserSettings> = state

    override suspend fun setThemeMode(themeMode: ThemeMode) {
        state.update { it.copy(themeMode = themeMode) }
    }

    override suspend fun setUseDynamicColor(enabled: Boolean) {
        state.update { it.copy(useDynamicColor = enabled) }
    }

    fun emit(settings: UserSettings) {
        state.value = settings
    }
}
