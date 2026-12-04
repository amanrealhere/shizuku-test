package com.aman.shizukutest

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import org.json.JSONObject

data class MainScreenState(
    val shizukuAvailable: Boolean = false,
    val shizukuPermissionGranted: Boolean = false,
    val overlayPermissionGranted: Boolean = false,
    val overlayEnabled: Boolean = true,
    val directStorageAccess: Boolean = false,
    val userServiceConnected: Boolean = false,
    val userServiceConnectionState: String = "CHECKING",
    val userServiceConnectionMessage: String = "Checking Shizuku availability…",
    val userServiceConnectionError: String = "",
    val captureMessage: String = "Ready to capture",
    val captureInProgress: Boolean = false,
    val compressionLevel: Int = 1,
    val categories: List<CaptureCategoryStore.Category> = emptyList(),
    val activeCategoryId: String = "",
    val reports: List<JSONObject> = emptyList(),
    val reportsLoading: Boolean = false,
    val diagnosticEvents: List<DiagnosticEventUiModel> = emptyList(),
    val diagnosticsRawJson: String = "",
    val diagnosticsError: String = "",
    val diagnosticsLoading: Boolean = false,
    val diagnosticsEnabled: Boolean = true,
    val diagnosticsEnabledLoading: Boolean = false,
    val diagnosticsRawFile: String = "",
    val diagnosticsRawFileLoading: Boolean = false,
    val diagnosticsRawFileError: String = "",
    val folderPickerResult: String? = null,
    val notice: String = ""
)

class MainScreenStateHolder {
    var state by mutableStateOf(MainScreenState())
        private set

    fun setEnvironmentStatus(overlay: Boolean, directStorage: Boolean) {
        state = state.copy(
            overlayPermissionGranted = overlay,
            directStorageAccess = directStorage
        )
    }

    fun setConnectionStatus(shizuku: Boolean, permission: Boolean, connected: Boolean,
                            connectionState: String, message: String, error: String) {
        state = state.copy(
            shizukuAvailable = shizuku,
            shizukuPermissionGranted = permission,
            userServiceConnected = connected,
            userServiceConnectionState = connectionState,
            userServiceConnectionMessage = message,
            userServiceConnectionError = error
        )
    }

    fun setCaptureMessage(message: String, inProgress: Boolean = false) {
        state = state.copy(captureMessage = message, captureInProgress = inProgress)
    }

    fun setOverlayEnabled(enabled: Boolean) {
        state = state.copy(overlayEnabled = enabled)
    }

    fun setCompressionLevel(level: Int) {
        state = state.copy(compressionLevel = level.coerceIn(0, 9))
    }

    fun setCategories(categories: List<CaptureCategoryStore.Category>, activeId: String) {
        state = state.copy(categories = categories, activeCategoryId = activeId)
    }

    fun setReports(reports: List<JSONObject>, loading: Boolean = false) {
        state = state.copy(reports = reports, reportsLoading = loading)
    }

    fun setDiagnostics(events: List<DiagnosticEventUiModel>, rawJson: String,
                        error: String = "", loading: Boolean = false) {
        state = state.copy(
            diagnosticEvents = events,
            diagnosticsRawJson = rawJson,
            diagnosticsError = error,
            diagnosticsLoading = loading
        )
    }

    fun setDiagnosticsEnabled(enabled: Boolean, loading: Boolean = false) {
        state = state.copy(diagnosticsEnabled = enabled, diagnosticsEnabledLoading = loading)
    }

    fun setRawDiagnosticFile(raw: String, loading: Boolean = false, error: String = "") {
        state = state.copy(
            diagnosticsRawFile = raw,
            diagnosticsRawFileLoading = loading,
            diagnosticsRawFileError = error
        )
    }

    fun setFolderPickerResult(path: String?) {
        state = state.copy(folderPickerResult = path)
    }

    fun setNotice(message: String) {
        state = state.copy(notice = message)
    }

    fun clearNotice() {
        state = state.copy(notice = "")
    }
}

interface MainScreenActions {
    fun onCapture()
    fun onRetryUserServiceConnection()
    fun onRequestShizukuPermission()
    fun onRequestOverlayPermission()
    fun onRequestStorageAccess()
    fun onOverlayEnabledChanged(enabled: Boolean)
    fun onCompressionChanged(level: Int)
    fun onSelectCategory(id: String)
    fun onSaveCategory(id: String?, name: String, path: String): String?
    fun onDeleteCategory(id: String): String?
    fun onBrowseFolder()
    fun onRefreshReports()
    fun onRefreshDiagnostics()
    fun onDiagnosticLoggingChanged(enabled: Boolean)
    fun onLoadRawDiagnostics()
    fun onCopyText(label: String, text: String)
    fun onExportReports()
    fun onExportLogs()
    fun onRunNativeTests()
}
