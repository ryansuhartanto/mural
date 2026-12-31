package nexus.kekkon.app.features.home.impl

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dev.zacsweers.metro.Inject
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import nexus.kekkon.app.core.common.currentPlatformName
import nexus.kekkon.app.core.data.SettingsRepository
import nexus.kekkon.app.core.model.ThemeMode

data class HomeUiState(
    val platformName: String = currentPlatformName,
    val themeMode: ThemeMode = ThemeMode.SYSTEM,
    val useDynamicColor: Boolean = true,
)

@Inject
class HomeViewModel(settingsRepository: SettingsRepository) : ViewModel() {
    val uiState: StateFlow<HomeUiState> =
        settingsRepository.userSettings
            .map { settings ->
                HomeUiState(
                    platformName = currentPlatformName,
                    themeMode = settings.themeMode,
                    useDynamicColor = settings.useDynamicColor,
                )
            }
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(5_000),
                initialValue = HomeUiState(),
            )
}
