package nexus.kekkon.app.core.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.core.DataStoreFactory
import androidx.datastore.core.okio.OkioStorage
import nexus.kekkon.app.core.model.UserSettings
import okio.FileSystem
import okio.Path.Companion.toPath

fun createAndroidSettingsDataStore(context: Context): DataStore<UserSettings> =
    DataStoreFactory.create(
        storage =
            OkioStorage(
                fileSystem = FileSystem.SYSTEM,
                serializer = UserSettingsSerializer,
                producePath = {
                    context.filesDir.resolve(SETTINGS_STORE_NAME).absolutePath.toPath()
                },
            )
    )
