package nexus.kekkon.app.core.data

import kotlinx.coroutines.flow.Flow
import nexus.kekkon.app.core.model.ThemeMode
import nexus.kekkon.app.core.model.UserSettings

interface SettingsRepository {
    val userSettings: Flow<UserSettings>

    suspend fun setThemeMode(themeMode: ThemeMode)

    suspend fun setUseDynamicColor(enabled: Boolean)
}
