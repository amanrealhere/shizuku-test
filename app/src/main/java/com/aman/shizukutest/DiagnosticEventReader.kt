package com.aman.shizukutest

import org.json.JSONArray
import org.json.JSONObject
import java.util.Locale

data class DiagnosticEventUiModel(
    val id: String,
    val timestampMillis: Long,
    val severity: String,
    val category: String,
    val event: String,
    val title: String,
    val description: String,
    val details: List<Pair<String, String>>,
    val rawJson: String
)

data class DiagnosticEventReadResult(
    val events: List<DiagnosticEventUiModel>,
    val error: String,
    val malformedLineCount: Int
)

/**
 * Converts the stored diagnostic event records into readable UI models.
 * It never rewrites or migrates the NDJSON files.
 */
object DiagnosticEventReader {
    @JvmStatic
    fun parse(rawJson: String): DiagnosticEventReadResult {
        return try {
            val root = JSONObject(rawJson)
            if (root.optString("format") != "screenshot-diagnostic-events") {
                throw IllegalArgumentException("Unexpected diagnostic response format")
            }
            if (root.optInt("schemaVersion", -1) != 1) {
                throw IllegalArgumentException("Unsupported diagnostic response schema")
            }
            val storedSchema = root.optInt("eventSchemaVersion", -1)
            val array = root.optJSONArray("events") ?: JSONArray()
            val events = ArrayList<DiagnosticEventUiModel>(array.length())
            for (index in 0 until array.length()) {
                val item = array.optJSONObject(index) ?: continue
                val eventName = item.optString("event", "UNKNOWN")
                val severity = item.optString("severity", "INFO").uppercase(Locale.ROOT)
                val category = item.optString("category", "SYSTEM")
                val timestamp = item.optLong("timestampMillis", 0L)
                val captureId = item.optString("captureId", "")
                val detailsObject = item.optJSONObject("details")
                val details = ArrayList<Pair<String, String>>()
                if (detailsObject != null) {
                    val keys = detailsObject.keys()
                    while (keys.hasNext()) {
                        val key = keys.next()
                        val value = detailsObject.opt(key)
                        details.add(key to when (value) {
                            is JSONObject -> value.toString(2)
                            is JSONArray -> value.toString()
                            null -> "Unavailable"
                            else -> value.toString()
                        })
                    }
                }
                item.optString("appVersionName").takeIf { it.isNotBlank() }?.let {
                    details.add("appVersion" to it)
                }
                item.optString("deviceModel").takeIf { it.isNotBlank() }?.let {
                    details.add("device" to (item.optString("deviceManufacturer") + " " + it).trim())
                }
                item.optInt("androidApiLevel", -1).takeIf { it >= 0 }?.let {
                    details.add("androidApiLevel" to it.toString())
                }
                val summary = describe(eventName, severity, detailsObject)
                val id = "$timestamp:$eventName:$captureId:$index"
                events.add(
                    DiagnosticEventUiModel(
                        id = id,
                        timestampMillis = timestamp,
                        severity = severity,
                        category = category,
                        event = eventName,
                        title = summary.first,
                        description = summary.second,
                        details = details,
                        rawJson = item.optString("__rawLine").ifBlank { item.toString() }
                    )
                )
            }
            val malformedCount = root.optInt("malformedLineCount", 0)
            val warnings = ArrayList<String>()
            root.optString("error", "").takeIf { it.isNotBlank() }?.let(warnings::add)
            if (storedSchema != 6) {
                warnings.add("Stored event schema $storedSchema is not the schema version this reader was written for (6); common fields were still displayed.")
            }
            if (malformedCount > 0) {
                warnings.add("$malformedCount malformed diagnostic line(s) were skipped.")
            }
            DiagnosticEventReadResult(
                events = events.asReversed(),
                error = warnings.joinToString(" "),
                malformedLineCount = malformedCount
            )
        } catch (error: Exception) {
            DiagnosticEventReadResult(
                emptyList(),
                "Could not interpret diagnostic data: ${error.message ?: error.javaClass.simpleName}",
                0
            )
        }
    }

    private fun describe(
        event: String,
        severity: String,
        details: JSONObject?
    ): Pair<String, String> {
        val title = when (event) {
            "USER_SERVICE_BIND_REQUESTED" -> "Connecting to screenshot service"
            "USER_SERVICE_BIND_SUCCEEDED" -> "Screenshot service connected"
            "USER_SERVICE_BIND_FAILED" -> "Screenshot service connection failed"
            "USER_SERVICE_BIND_TIMEOUT" -> "Screenshot service connection timed out"
            "USER_SERVICE_BIND_BLOCKED" -> "Screenshot connection is blocked"
            "USER_SERVICE_CONNECTION_LOST" -> "Screenshot connection was lost"
            "USER_SERVICE_BINDING_INVALIDATED" -> "Screenshot connection was invalidated"
            "SHIZUKU_BINDER_DIED" -> "Shizuku stopped or restarted"
            "CAPTURE_FOREGROUND_RESOLVED" -> "Foreground app identified"
            "CAPTURE_SCREENCAP_STARTED" -> "Screen capture started"
            "CAPTURE_SCREENCAP_HEADER_READ" -> "Raw screen data received"
            "CAPTURE_SCREENCAP_FAILED" -> "Android screen capture failed"
            "CAPTURE_PNG_ENCODING_STARTED" -> "PNG encoding started"
            "CAPTURE_PNG_ENCODING_SUCCEEDED" -> "PNG image encoded"
            "CAPTURE_PNG_ENCODING_FAILED" -> "PNG encoding failed"
            "CAPTURE_FINALIZATION_WARNING" -> "Screenshot finalization warning"
            "CAPTURE_APP_LABEL_LOOKUP_FAILED" -> "App label lookup failed"
            "CAPTURE_APP_LABEL_UNAVAILABLE" -> "App label unavailable"
            "OVERLAY_CAPTURE_BLOCKED" -> "Overlay screenshot blocked"
            "APP_CAPTURE_BLOCKED" -> "Main-screen screenshot blocked"
            "CAPTURE_FOREGROUND_LOOKUP_INCOMPLETE" -> "Foreground app could not be identified"
            "USER_SERVICE_INITIALIZED" -> "Screenshot service initialized"
            else -> humanize(event)
        }
        val message = when (event) {
            "USER_SERVICE_BIND_REQUESTED" -> "The app asked Shizuku to bind the screenshot UserService."
            "USER_SERVICE_BIND_SUCCEEDED" -> "The remote service is ready. Screenshot requests can now use its Binder connection."
            "USER_SERVICE_BIND_FAILED" -> detailText(details, "errorMessage")
                ?: "Shizuku could not establish the screenshot service connection."
            "USER_SERVICE_BIND_TIMEOUT" -> "The manager did not receive a UserService connection callback within the configured timeout."
            "USER_SERVICE_BIND_BLOCKED" -> detailText(details, "reason")
                ?: "The manager did not start binding because a prerequisite was unavailable."
            "USER_SERVICE_CONNECTION_LOST" -> "The Binder connection was lost. The manager will attempt to reconnect when Shizuku is available."
            "SHIZUKU_BINDER_DIED" -> "The Shizuku server Binder died. The app is waiting for Shizuku to become available again."
            "CAPTURE_FOREGROUND_RESOLVED" -> {
                val pkg = detailText(details, "packageName")
                val label = detailText(details, "appLabel")
                if (label != null && pkg != null) "Identified $label ($pkg) as the foreground application."
                else "Identified the application that was in the foreground."
            }
            "CAPTURE_SCREENCAP_HEADER_READ" -> {
                val width = detailText(details, "width")
                val height = detailText(details, "height")
                if (width != null && height != null) "Received raw display pixels at ${width} × ${height}."
                else "Received and checked the raw screencap header."
            }
            "CAPTURE_PNG_ENCODING_SUCCEEDED" -> "The raw RGBA pixel buffer was encoded into a PNG image."
            "CAPTURE_FINALIZATION_WARNING" -> "The PNG was retained, but metadata writing or filename finalization reported a warning."
            "CAPTURE_APP_LABEL_LOOKUP_FAILED" -> detailText(details, "errorMessage")
                ?: "The app process could not resolve the foreground package label."
            "OVERLAY_CAPTURE_BLOCKED", "APP_CAPTURE_BLOCKED" ->
                detailText(details, "message") ?: "The screenshot service was not connected when capture was requested."
            else -> when (severity) {
                "ERROR" -> "An error occurred during ${humanize(event).lowercase(Locale.ROOT)}."
                "WARNING" -> "The app recorded a warning during ${humanize(event).lowercase(Locale.ROOT)}."
                else -> "The app recorded this event during normal operation."
            }
        }
        return title to message
    }

    private fun detailText(details: JSONObject?, key: String): String? {
        if (details == null || !details.has(key) || details.isNull(key)) return null
        return details.optString(key).takeIf { it.isNotBlank() }
    }

    private fun humanize(value: String): String =
        value.lowercase(Locale.ROOT)
            .split('_')
            .filter { it.isNotBlank() }
            .joinToString(" ") { it.replaceFirstChar { char -> char.titlecase(Locale.ROOT) } }
}
