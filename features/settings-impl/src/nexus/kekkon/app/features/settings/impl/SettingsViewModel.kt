package nexus.kekkon.app.features.settings.impl

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dev.zacsweers.metro.Inject
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import nexus.kekkon.app.core.data.SettingsRepository
import nexus.kekkon.app.core.designsystem.supportsDynamicColor
import nexus.kekkon.app.core.model.ThemeMode

data class SettingsUiState(
    val themeMode: ThemeMode = ThemeMode.SYSTEM,
    val useDynamicColor: Boolean = true,
    val dynamicColorSupported: Boolean = supportsDynamicColor,
)

@Inject
class SettingsViewModel(private val settingsRepository: SettingsRepository) : ViewModel() {
    val uiState: StateFlow<SettingsUiState> =
        settingsRepository.userSettings
            .map { settings ->
                SettingsUiState(
                    themeMode = settings.themeMode,
                    useDynamicColor = settings.useDynamicColor,
                    dynamicColorSupported = supportsDynamicColor,
                )
            }
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(5_000),
                initialValue = SettingsUiState(),
            )

    fun onThemeModeSelected(themeMode: ThemeMode) {
        viewModelScope.launch { settingsRepository.setThemeMode(themeMode) }
    }

    fun onDynamicColorToggled(enabled: Boolean) {
        viewModelScope.launch { settingsRepository.setUseDynamicColor(enabled) }
    }
}
