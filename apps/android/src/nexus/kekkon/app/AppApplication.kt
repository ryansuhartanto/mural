package nexus.kekkon.app

import android.app.Application
import nexus.kekkon.app.core.data.createAndroidSettingsDataStore
import nexus.kekkon.app.shell.AppGraph
import nexus.kekkon.app.shell.createAppGraph

class AppApplication : Application() {
    val appGraph: AppGraph by lazy {
        createAppGraph(createAndroidSettingsDataStore(applicationContext))
    }
}
