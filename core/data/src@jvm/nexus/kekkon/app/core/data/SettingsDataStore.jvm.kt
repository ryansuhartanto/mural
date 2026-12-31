package nexus.kekkon.app.core.data

import androidx.datastore.core.DataStore
import androidx.datastore.core.DataStoreFactory
import androidx.datastore.core.okio.OkioStorage
import java.io.File
import nexus.kekkon.app.core.model.UserSettings
import okio.FileSystem
import okio.Path.Companion.toPath

fun createDesktopSettingsDataStore(appDirName: String = "kmp-template"): DataStore<UserSettings> {
    val home = System.getProperty("user.home") ?: "."
    // shortcut: writes to ~/.config on all desktop OSes, resolve OS-specific app data dirs before
    // shipping desktop releases
    val dir = File(home, ".config/$appDirName").apply { mkdirs() }
    val target = File(dir, SETTINGS_STORE_NAME)
    return DataStoreFactory.create(
        storage =
            OkioStorage(
                fileSystem = FileSystem.SYSTEM,
                serializer = UserSettingsSerializer,
                producePath = { target.absolutePath.toPath() },
            )
    )
}
