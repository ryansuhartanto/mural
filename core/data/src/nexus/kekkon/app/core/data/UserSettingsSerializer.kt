package nexus.kekkon.app.core.data

import androidx.datastore.core.CorruptionException
import androidx.datastore.core.okio.OkioSerializer
import kotlinx.serialization.SerializationException
import kotlinx.serialization.json.Json
import nexus.kekkon.app.core.model.UserSettings
import okio.BufferedSink
import okio.BufferedSource

object UserSettingsSerializer : OkioSerializer<UserSettings> {
    private val json = Json {
        ignoreUnknownKeys = true
        encodeDefaults = true
    }

    override val defaultValue: UserSettings = UserSettings()

    override suspend fun readFrom(source: BufferedSource): UserSettings {
        val raw = source.readUtf8()
        if (raw.isBlank()) return defaultValue
        return try {
            json.decodeFromString(UserSettings.serializer(), raw)
        } catch (cause: SerializationException) {
            throw CorruptionException("Unable to read UserSettings", cause)
        }
    }

    override suspend fun writeTo(t: UserSettings, sink: BufferedSink) {
        sink.writeUtf8(json.encodeToString(UserSettings.serializer(), t))
    }
}
