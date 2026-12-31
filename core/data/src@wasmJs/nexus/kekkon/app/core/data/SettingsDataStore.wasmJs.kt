package nexus.kekkon.app.core.data

import androidx.datastore.core.DataStore
import androidx.datastore.core.DataStoreFactory
import androidx.datastore.core.okio.WebLocalStorage
import nexus.kekkon.app.core.model.UserSettings

fun createWebSettingsDataStore(): DataStore<UserSettings> =
    DataStoreFactory.create(
        storage =
            WebLocalStorage(
                serializer = UserSettingsSerializer,
                name = SETTINGS_STORE_NAME,
            )
    )
