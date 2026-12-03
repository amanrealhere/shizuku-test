package com.aman.shizukutest

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import org.json.JSONObject

data class ScreenshotMainUiState(
    val shizukuAvailable: Boolean = false,
    val shizukuPermissionGranted: Boolean = false,
    val overlayPermissionGranted: Boolean = false,
    val overlayEnabled: Boolean = true,
    val directStorageAccess: Boolean = false,
    val userServiceConnected: Boolean = false,
    val captureMessage: String = "Ready to capture",
    val captureInProgress: Boolean = false,
    val compressionLevel: Int = 1,
    val categories: List<CaptureCategoryStore.Category> = emptyList(),
    val activeCategoryId: String = "",
    val reports: List<JSONObject> = emptyList(),
    val reportsLoading: Boolean = false,
    val diagnosticsText: String = "",
    val diagnosticsLoading: Boolean = false,
    val folderPickerResult: String? = null,
    val notice: String = ""
)

class ScreenshotMainUiStateHolder {
    var state by mutableStateOf(ScreenshotMainUiState())
        private set

    fun setSystemStatus(shizuku: Boolean, permission: Boolean, overlay: Boolean,
                        directStorage: Boolean, service: Boolean) {
        state = state.copy(
            shizukuAvailable = shizuku,
            shizukuPermissionGranted = permission,
            overlayPermissionGranted = overlay,
            directStorageAccess = directStorage,
            userServiceConnected = service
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

    fun setDiagnostics(text: String, loading: Boolean = false) {
        state = state.copy(diagnosticsText = text, diagnosticsLoading = loading)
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

interface ScreenshotMainActions {
    fun onCapture()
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
    fun onCopyText(label: String, text: String)
    fun onExportReports()
    fun onExportLogs()
    fun onRunNativeTests()
}
