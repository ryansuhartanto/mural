package nexus.kekkon.app.core.data

import androidx.datastore.core.DataStoreFactory
import androidx.datastore.core.okio.OkioStorage
import app.cash.turbine.test
import java.nio.file.Files
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlinx.coroutines.test.runTest
import nexus.kekkon.app.core.model.ThemeMode
import nexus.kekkon.app.core.model.UserSettings
import okio.FileSystem
import okio.Path.Companion.toPath

class DataStoreSettingsRepositoryTest {
    @Test
    fun persistsThemeModeAndDynamicColorUpdates() = runTest {
        val tempDir = Files.createTempDirectory("settings-datastore-test").toFile()
        try {
            val file = tempDir.resolve(SETTINGS_STORE_NAME)
            val dataStore =
                DataStoreFactory.create(
                    storage =
                        OkioStorage(
                            fileSystem = FileSystem.SYSTEM,
                            serializer = UserSettingsSerializer,
                            producePath = { file.absolutePath.toPath() },
                        ),
                    scope = backgroundScope,
                )
            val repository = DataStoreSettingsRepository(dataStore)

            repository.userSettings.test {
                assertEquals(UserSettings(), awaitItem())

                repository.setThemeMode(ThemeMode.DARK)
                assertEquals(
                    UserSettings(themeMode = ThemeMode.DARK, useDynamicColor = true),
                    awaitItem(),
                )

                repository.setUseDynamicColor(false)
                assertEquals(
                    UserSettings(themeMode = ThemeMode.DARK, useDynamicColor = false),
                    awaitItem(),
                )
                cancelAndIgnoreRemainingEvents()
            }
        } finally {
            tempDir.deleteRecursively()
        }
    }
}
