package nexus.kekkon.app.core.designsystem

import androidx.compose.material3.ColorScheme
import androidx.compose.runtime.Composable

actual val supportsDynamicColor: Boolean = false

@Composable internal actual fun platformDynamicColorScheme(darkTheme: Boolean): ColorScheme? = null
