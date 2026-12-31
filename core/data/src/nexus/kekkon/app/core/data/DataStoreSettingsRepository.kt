package nexus.kekkon.app.core.data

import androidx.datastore.core.DataStore
import dev.zacsweers.metro.ContributesBinding
import dev.zacsweers.metro.Inject
import dev.zacsweers.metro.SingleIn
import kotlinx.coroutines.flow.Flow
import nexus.kekkon.app.core.common.AppScope
import nexus.kekkon.app.core.model.ThemeMode
import nexus.kekkon.app.core.model.UserSettings

const val SETTINGS_STORE_NAME: String = "user_settings.json"

@Inject
@SingleIn(AppScope::class)
@ContributesBinding(AppScope::class)
class DataStoreSettingsRepository(private val dataStore: DataStore<UserSettings>) :
    SettingsRepository {
    override val userSettings: Flow<UserSettings> = dataStore.data

    override suspend fun setThemeMode(themeMode: ThemeMode) {
        dataStore.updateData { current -> current.copy(themeMode = themeMode) }
    }

    override suspend fun setUseDynamicColor(enabled: Boolean) {
        dataStore.updateData { current -> current.copy(useDynamicColor = enabled) }
    }
}
