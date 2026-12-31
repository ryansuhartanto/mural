package nexus.kekkon.app.shell

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.lifecycle.viewmodel.navigation3.rememberViewModelStoreNavEntryDecorator
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberSaveableStateHolderNavEntryDecorator
import androidx.navigation3.ui.NavDisplay
import kotlinx.serialization.modules.SerializersModule
import kotlinx.serialization.modules.polymorphic
import nexus.kekkon.app.core.data.SettingsRepository
import nexus.kekkon.app.core.designsystem.AppTheme
import nexus.kekkon.app.core.model.UserSettings
import nexus.kekkon.app.core.navigation.rememberAppNavigator
import nexus.kekkon.app.core.ui.isDarkTheme
import nexus.kekkon.app.features.home.api.HomeRoute
import nexus.kekkon.app.features.home.impl.HomeScreen
import nexus.kekkon.app.features.home.impl.HomeViewModel
import nexus.kekkon.app.features.settings.api.SettingsRoute
import nexus.kekkon.app.features.settings.impl.SettingsScreen
import nexus.kekkon.app.features.settings.impl.SettingsViewModel

val AppNavSerializersModule: SerializersModule = SerializersModule {
    polymorphic(NavKey::class) {
        subclass(HomeRoute::class, HomeRoute.serializer())
        subclass(SettingsRoute::class, SettingsRoute.serializer())
    }
}

@Composable
fun App(graph: AppGraph) {
    AppRoot(
        settingsRepository = graph.settingsRepository,
        createHomeViewModel = graph.homeViewModelProvider,
        createSettingsViewModel = graph.settingsViewModelProvider,
    )
}

@Composable
internal fun AppRoot(
    settingsRepository: SettingsRepository,
    createHomeViewModel: () -> HomeViewModel,
    createSettingsViewModel: () -> SettingsViewModel,
) {
    val userSettings by
        settingsRepository.userSettings.collectAsStateWithLifecycle(initialValue = UserSettings())

    AppTheme(
        darkTheme = userSettings.themeMode.isDarkTheme(),
        useDynamicColor = userSettings.useDynamicColor,
    ) {
        val navigator =
            rememberAppNavigator(
                startRoute = HomeRoute,
                serializersModule = AppNavSerializersModule,
            )

        NavDisplay(
            backStack = navigator.backStack,
            onBack = { navigator.goBack() },
            entryDecorators =
                listOf(
                    rememberSaveableStateHolderNavEntryDecorator(),
                    rememberViewModelStoreNavEntryDecorator(),
                ),
            entryProvider =
                entryProvider {
                    entry<HomeRoute> {
                        val vm = viewModel { createHomeViewModel() }
                        HomeScreen(viewModel = vm, navigator = navigator)
                    }
                    entry<SettingsRoute> {
                        val vm = viewModel { createSettingsViewModel() }
                        SettingsScreen(viewModel = vm, navigator = navigator)
                    }
                },
        )
    }
}
