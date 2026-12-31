package nexus.kekkon.app.shell

import androidx.datastore.core.DataStore
import dev.zacsweers.metro.DependencyGraph
import dev.zacsweers.metro.Provides
import dev.zacsweers.metro.createGraphFactory
import nexus.kekkon.app.core.common.AppScope
import nexus.kekkon.app.core.data.SettingsRepository
import nexus.kekkon.app.core.model.UserSettings
import nexus.kekkon.app.features.home.impl.HomeViewModel
import nexus.kekkon.app.features.settings.impl.SettingsViewModel

@DependencyGraph(AppScope::class)
interface AppGraph {
    val settingsRepository: SettingsRepository
    val homeViewModelProvider: () -> HomeViewModel
    val settingsViewModelProvider: () -> SettingsViewModel

    @DependencyGraph.Factory
    fun interface Factory {
        fun create(@Provides settingsDataStore: DataStore<UserSettings>): AppGraph
    }
}

fun createAppGraph(settingsDataStore: DataStore<UserSettings>): AppGraph =
    createGraphFactory<AppGraph.Factory>().create(settingsDataStore)
