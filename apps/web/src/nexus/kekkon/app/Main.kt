package nexus.kekkon.app

import androidx.compose.ui.ExperimentalComposeUiApi
import androidx.compose.ui.window.ComposeViewport
import nexus.kekkon.app.core.data.createWebSettingsDataStore
import nexus.kekkon.app.shell.App
import nexus.kekkon.app.shell.createAppGraph

@OptIn(ExperimentalComposeUiApi::class)
fun main() {
    val appGraph = createAppGraph(createWebSettingsDataStore())
    ComposeViewport { App(appGraph) }
}
