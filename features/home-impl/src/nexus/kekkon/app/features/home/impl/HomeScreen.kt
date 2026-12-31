package nexus.kekkon.app.features.home.impl

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import nexus.kekkon.app.core.navigation.AppNavigator
import nexus.kekkon.app.core.ui.SectionCard
import nexus.kekkon.app.features.settings.api.SettingsRoute

@Composable
fun HomeScreen(
    viewModel: HomeViewModel,
    navigator: AppNavigator,
    modifier: Modifier = Modifier,
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    HomeContent(
        uiState = uiState,
        onOpenSettings = { navigator.navigate(SettingsRoute) },
        modifier = modifier,
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeContent(
    uiState: HomeUiState,
    onOpenSettings: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Scaffold(
        modifier = modifier.fillMaxSize(),
        topBar = { TopAppBar(title = { Text("KMP Template") }) },
    ) { innerPadding ->
        Column(
            modifier = Modifier.fillMaxSize().padding(innerPadding).padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            SectionCard(
                title = "Running on ${uiState.platformName}",
                subtitle =
                    "Compose Multiplatform with Kotlin Toolchain, Metro DI, Navigation 3, and DataStore 1.3.",
            ) {
                Text(
                    text = "Theme mode: ${uiState.themeMode.name}",
                    style = MaterialTheme.typography.bodyLarge,
                )
                Text(
                    text =
                        "Dynamic color: ${if (uiState.useDynamicColor) "Enabled" else "Disabled"}",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }

            Button(onClick = onOpenSettings) { Text("Open Settings") }
        }
    }
}
