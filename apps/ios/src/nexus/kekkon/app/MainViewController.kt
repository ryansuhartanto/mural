package nexus.kekkon.app

import androidx.compose.ui.window.ComposeUIViewController
import nexus.kekkon.app.core.data.createIosSettingsDataStore
import nexus.kekkon.app.shell.App
import nexus.kekkon.app.shell.createAppGraph
import platform.UIKit.UIViewController

fun MainViewController(): UIViewController {
    val appGraph = createAppGraph(createIosSettingsDataStore())
    return ComposeUIViewController { App(appGraph) }
}
