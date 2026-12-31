package nexus.kekkon.app

import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application
import nexus.kekkon.app.core.data.createDesktopSettingsDataStore
import nexus.kekkon.app.shell.App
import nexus.kekkon.app.shell.createAppGraph

fun main() {
    val appGraph = createAppGraph(createDesktopSettingsDataStore())
    application {
        Window(onCloseRequest = ::exitApplication, title = "KMP Template") { App(appGraph) }
    }
}
