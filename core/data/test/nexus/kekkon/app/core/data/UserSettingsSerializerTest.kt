package nexus.kekkon.app.core.data

import androidx.datastore.core.CorruptionException
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith
import kotlinx.coroutines.test.runTest
import nexus.kekkon.app.core.model.ThemeMode
import nexus.kekkon.app.core.model.UserSettings
import okio.Buffer

class UserSettingsSerializerTest {
    @Test
    fun roundTripsUserSettings() = runTest {
        val original = UserSettings(themeMode = ThemeMode.DARK, useDynamicColor = false)
        val buffer = Buffer()

        UserSettingsSerializer.writeTo(original, buffer)
        val decoded = UserSettingsSerializer.readFrom(buffer)

        assertEquals(original, decoded)
    }

    @Test
    fun blankInputReturnsDefaultValue() = runTest {
        val decoded = UserSettingsSerializer.readFrom(Buffer())

        assertEquals(UserSettingsSerializer.defaultValue, decoded)
    }

    @Test
    fun invalidJsonThrowsCorruptionException() = runTest {
        val buffer = Buffer().writeUtf8("{not-valid-json")

        assertFailsWith<CorruptionException> { UserSettingsSerializer.readFrom(buffer) }
    }
}
