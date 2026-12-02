package com.aman.shizukutest

import android.text.format.DateFormat
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.weight
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.VerticalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedCard
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Slider
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.ComposeView
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.json.JSONObject
import java.util.Locale

data class ScreenshotMainUiState(
    val shizukuAvailable: Boolean = false,
    val shizukuPermissionGranted: Boolean = false,
    val overlayPermissionGranted: Boolean = false,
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

fun setScreenshotMainContent(
    composeView: ComposeView,
    stateHolder: ScreenshotMainUiStateHolder,
    actions: ScreenshotMainActions
) {
    composeView.setContent {
        ScreenshotTheme {
            ScreenshotMainScreen(stateHolder.state, stateHolder, actions)
        }
    }
}

@Composable
fun ScreenshotTheme(
    darkTheme: Boolean = androidx.compose.foundation.isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val light = lightColorScheme(
        primary = Color(0xFF315B91),
        onPrimary = Color.White,
        primaryContainer = Color(0xFFD8E7FF),
        onPrimaryContainer = Color(0xFF102F56),
        secondary = Color(0xFF526477),
        onSecondary = Color.White,
        secondaryContainer = Color(0xFFDCE5F1),
        onSecondaryContainer = Color(0xFF1B2B3C),
        background = Color(0xFFF4F6FA),
        onBackground = Color(0xFF171C24),
        surface = Color(0xFFFFFFFF),
        onSurface = Color(0xFF171C24),
        surfaceVariant = Color(0xFFE8EDF4),
        onSurfaceVariant = Color(0xFF465365),
        outline = Color(0xFF77869A),
        error = Color(0xFFBA1A1A)
    )
    val dark = darkColorScheme(
        primary = Color(0xFFB3CCF5),
        onPrimary = Color(0xFF17365D),
        primaryContainer = Color(0xFF294B75),
        onPrimaryContainer = Color(0xFFD9E7FF),
        secondary = Color(0xFFBEC9D9),
        onSecondary = Color(0xFF293544),
        secondaryContainer = Color(0xFF3A4859),
        onSecondaryContainer = Color(0xFFDCE5F1),
        background = Color(0xFF111821),
        onBackground = Color(0xFFE5EAF2),
        surface = Color(0xFF18222D),
        onSurface = Color(0xFFE5EAF2),
        surfaceVariant = Color(0xFF293645),
        onSurfaceVariant = Color(0xFFC1CAD7),
        outline = Color(0xFF637286),
        error = Color(0xFFFFB4AB)
    )
    MaterialTheme(
        colorScheme = if (darkTheme) dark else light,
        content = content
    )
}

private data class MainDestination(val id: String, val label: String, val glyph: String)

private val mainDestinations = listOf(
    MainDestination("capture", "Capture", "●"),
    MainDestination("history", "History", "▤"),
    MainDestination("categories", "Folders", "▣"),
    MainDestination("diagnostics", "System", "⌁")
)

@Composable
private fun ScreenshotMainScreen(
    state: ScreenshotMainUiState,
    holder: ScreenshotMainUiStateHolder,
    actions: ScreenshotMainActions
) {
    var destination by rememberSaveable { mutableStateOf("capture") }
    var selectedReportId by rememberSaveable { mutableStateOf("") }
    var search by rememberSaveable { mutableStateOf("") }
    val tablet = androidx.compose.ui.platform.LocalConfiguration.current.screenWidthDp >= 720

    Scaffold(
        bottomBar = {
            if (!tablet) {
                NavigationBar(containerColor = MaterialTheme.colorScheme.surface) {
                    mainDestinations.forEach { item ->
                        NavigationBarItem(
                            selected = destination == item.id,
                            onClick = { destination = item.id },
                            icon = { Text(item.glyph, fontSize = 18.sp) },
                            label = { Text(item.label) }
                        )
                    }
                }
            }
        }
    ) { innerPadding ->
        Row(
            Modifier.fillMaxSize()
                .background(MaterialTheme.colorScheme.background)
                .padding(innerPadding)
        ) {
            if (tablet) {
                NavigationRail(
                    containerColor = MaterialTheme.colorScheme.surface,
                    windowInsets = WindowInsets(0, 0, 0, 0),
                    header = {
                        Surface(
                            modifier = Modifier.padding(top = 18.dp, bottom = 24.dp).size(48.dp),
                            shape = RoundedCornerShape(16.dp),
                            color = MaterialTheme.colorScheme.primaryContainer
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Text("S", color = MaterialTheme.colorScheme.onPrimaryContainer,
                                    style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                            }
                        }
                    }
                ) {
                    Spacer(Modifier.height(8.dp))
                    mainDestinations.forEach { item ->
                        NavigationRailItem(
                            selected = destination == item.id,
                            onClick = { destination = item.id },
                            icon = { Text(item.glyph, fontSize = 20.sp) },
                            label = { Text(item.label) },
                            alwaysShowLabel = true
                        )
                    }
                }
                VerticalDivider(
                    modifier = Modifier.fillMaxHeight().width(1.dp),
                    color = MaterialTheme.colorScheme.outline.copy(alpha = 0.18f)
                )
            }
            Column(Modifier.weight(1f).fillMaxSize()) {
                MainTopBar(destination)
                if (state.notice.isNotBlank()) {
                    Surface(
                        modifier = Modifier.fillMaxWidth().padding(horizontal = 24.dp),
                        color = MaterialTheme.colorScheme.secondaryContainer,
                        shape = RoundedCornerShape(14.dp)
                    ) {
                        Row(Modifier.padding(start = 14.dp, end = 6.dp, top = 6.dp, bottom = 6.dp),
                            verticalAlignment = Alignment.CenterVertically) {
                            Text(state.notice, Modifier.weight(1f),
                                color = MaterialTheme.colorScheme.onSecondaryContainer,
                                style = MaterialTheme.typography.bodySmall)
                            TextButton(onClick = holder::clearNotice) { Text("Dismiss") }
                        }
                    }
                }
                when (destination) {
                    "capture" -> CaptureDestination(state, actions) { destination = "categories" }
                    "history" -> HistoryDestination(
                        state = state,
                        selectedReportId = selectedReportId,
                        onSelectReport = { selectedReportId = it },
                        search = search,
                        onSearch = { search = it },
                        onRefresh = actions::onRefreshReports,
                        onExport = actions::onExportReports,
                        onExportLogs = actions::onExportLogs,
                        onCopyText = actions::onCopyText
                    )
                    "categories" -> CategoriesDestination(state, holder, actions)
                    else -> DiagnosticsDestination(state, actions)
                }
            }
        }
    }
}

@Composable
private fun MainTopBar(destination: String) {
    val title = when (destination) {
        "capture" -> "Capture"
        "history" -> "History"
        "categories" -> "Save locations"
        else -> "System health"
    }
    Row(
        Modifier.fillMaxWidth().padding(horizontal = 24.dp, vertical = 18.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(Modifier.weight(1f)) {
            Text("SCREENSHOT", style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold)
            Text(title, style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.SemiBold)
        }
        Text("PERSONAL WORKSPACE", style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant)
    }
}

@Composable
private fun CaptureDestination(
    state: ScreenshotMainUiState,
    actions: ScreenshotMainActions,
    openCategories: () -> Unit
) {
    BoxWithConstraints(Modifier.fillMaxSize()) {
        val wide = maxWidth >= 920.dp
        Column(
            Modifier.fillMaxSize().verticalScroll(rememberScrollState())
                .padding(horizontal = 24.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(18.dp)
        ) {
            if (!state.shizukuAvailable || !state.shizukuPermissionGranted || !state.overlayPermissionGranted) {
                SetupNotice(state, actions)
            }
            if (wide) {
                Row(horizontalArrangement = Arrangement.spacedBy(18.dp)) {
                    CaptureActionCard(state, actions, Modifier.weight(1.25f))
                    CaptureSettingsCard(state, actions, openCategories, Modifier.weight(0.85f))
                }
            } else {
                CaptureActionCard(state, actions, Modifier.fillMaxWidth())
                CaptureSettingsCard(state, actions, openCategories, Modifier.fillMaxWidth())
            }
            SystemStatusCard(state, actions)
            CaptureResultCard(state)
            Spacer(Modifier.height(20.dp))
        }
    }
}

@Composable
private fun SetupNotice(state: ScreenshotMainUiState, actions: ScreenshotMainActions) {
    val message = when {
        !state.shizukuAvailable -> "Shizuku is not running. Start it before taking a screenshot."
        !state.shizukuPermissionGranted -> "Screenshot needs Shizuku authorization."
        !state.overlayPermissionGranted -> "Allow display-over-other-apps to use the floating capture control."
        else -> ""
    }
    Card(
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer),
        shape = RoundedCornerShape(20.dp)
    ) {
        Column(Modifier.fillMaxWidth().padding(18.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Text("One setup step remains", style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onSecondaryContainer, fontWeight = FontWeight.SemiBold)
            Text(message, color = MaterialTheme.colorScheme.onSecondaryContainer)
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                if (state.shizukuAvailable && !state.shizukuPermissionGranted) {
                    Button(onClick = actions::onRequestShizukuPermission) { Text("Authorize Shizuku") }
                }
                if (!state.overlayPermissionGranted) {
                    OutlinedButton(onClick = actions::onRequestOverlayPermission) { Text("Allow overlay") }
                }
            }
        }
    }
}

@Composable
private fun CaptureActionCard(
    state: ScreenshotMainUiState,
    actions: ScreenshotMainActions,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.heightIn(min = 260.dp),
        shape = RoundedCornerShape(28.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer)
    ) {
        Column(
            Modifier.fillMaxSize().padding(24.dp),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                StatusPill(
                    if (state.captureInProgress) "CAPTURING" else if (state.shizukuAvailable && state.shizukuPermissionGranted) "READY" else "SETUP REQUIRED",
                    state.captureInProgress
                )
                Text(
                    if (state.captureInProgress) "Your screenshot is being processed"
                    else "Capture the screen",
                    style = MaterialTheme.typography.headlineSmall,
                    color = MaterialTheme.colorScheme.onPrimaryContainer,
                    fontWeight = FontWeight.SemiBold
                )
                Text(
                    "Save a full-resolution PNG with capture timing and diagnostic details.",
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.82f)
                )
                Text(
                    "Floating control: tap once to capture, or double-tap for the timer and folder switcher.",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.72f)
                )
            }
            Button(
                onClick = actions::onCapture,
                enabled = !state.captureInProgress && state.shizukuAvailable && state.shizukuPermissionGranted,
                modifier = Modifier.fillMaxWidth().height(58.dp),
                shape = RoundedCornerShape(18.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    contentColor = MaterialTheme.colorScheme.onPrimary
                )
            ) {
                Text(if (state.captureInProgress) "Capturing…" else "Capture now",
                    style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
            }
        }
    }
}

@Composable
private fun CaptureSettingsCard(
    state: ScreenshotMainUiState,
    actions: ScreenshotMainActions,
    openCategories: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(modifier = modifier, shape = RoundedCornerShape(28.dp)) {
        Column(Modifier.fillMaxWidth().padding(22.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
            Text("Capture settings", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.SemiBold)
            Column(verticalArrangement = Arrangement.spacedBy(5.dp)) {
                Text("SAVE LOCATION", style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant, fontWeight = FontWeight.Bold)
                Text(
                    state.categories.firstOrNull { it.id == state.activeCategoryId }?.name ?: "Default",
                    style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
                Text(
                    state.categories.firstOrNull { it.id == state.activeCategoryId }?.path
                        ?: CaptureCategoryStore.DEFAULT_DIRECTORY,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                TextButton(onClick = openCategories) { Text("Change location") }
            }
            HorizontalDivider(color = MaterialTheme.colorScheme.outline.copy(alpha = 0.25f))
            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text("PNG compression", Modifier.weight(1f), fontWeight = FontWeight.Medium)
                    Text(state.compressionLevel.toString(), color = MaterialTheme.colorScheme.primary,
                        style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                }
                Slider(
                    value = state.compressionLevel.toFloat(),
                    onValueChange = { actions.onCompressionChanged(it.toInt()) },
                    valueRange = 0f..9f,
                    steps = 8
                )
                Text("Lower is faster. Higher can reduce file size but takes longer.",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
        }
    }
}

@Composable
private fun SystemStatusCard(state: ScreenshotMainUiState, actions: ScreenshotMainActions) {
    OutlinedCard(shape = RoundedCornerShape(24.dp)) {
        Column(Modifier.fillMaxWidth().padding(20.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text("System readiness", Modifier.weight(1f), style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.SemiBold)
                Text("Refresh on app resume", style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
            StatusRow("Shizuku service", state.shizukuAvailable, if (state.shizukuAvailable) "Running" else "Not running")
            StatusRow("App authorization", state.shizukuPermissionGranted, if (state.shizukuPermissionGranted) "Granted" else "Required")
            StatusRow("Floating control", state.overlayPermissionGranted, if (state.overlayPermissionGranted) "Allowed" else "Permission needed")
            StatusRow("Report fallback", state.directStorageAccess || state.shizukuPermissionGranted,
                if (state.directStorageAccess) "Available" else if (state.shizukuPermissionGranted) "Not needed" else "Not available")
            StatusRow("Capture connection", state.userServiceConnected, if (state.userServiceConnected) "Connected" else "Connects when needed")
            if (state.shizukuAvailable && !state.shizukuPermissionGranted) {
                TextButton(onClick = actions::onRequestShizukuPermission) { Text("Authorize Shizuku") }
            }
        }
    }
}

@Composable
private fun StatusRow(label: String, good: Boolean, value: String) {
    Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
        Surface(
            modifier = Modifier.size(9.dp),
            shape = CircleShape,
            color = if (good) Color(0xFF27835B) else MaterialTheme.colorScheme.error
        ) {}
        Text(label, Modifier.weight(1f).padding(start = 12.dp), style = MaterialTheme.typography.bodyMedium)
        Text(value, color = MaterialTheme.colorScheme.onSurfaceVariant, style = MaterialTheme.typography.bodyMedium)
    }
}

@Composable
private fun CaptureResultCard(state: ScreenshotMainUiState) {
    Card(shape = RoundedCornerShape(24.dp)) {
        Column(Modifier.fillMaxWidth().padding(20.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text("Latest activity", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.SemiBold)
            Text(state.captureMessage, style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
    }
}

@Composable
private fun StatusPill(text: String, active: Boolean) {
    val isError = text == "FAILED" || text == "INTERRUPTED"
    val isPositive = active || text == "SUCCESS"
    Surface(
        shape = RoundedCornerShape(50),
        color = when {
            isError -> MaterialTheme.colorScheme.errorContainer
            isPositive -> MaterialTheme.colorScheme.tertiaryContainer
            else -> MaterialTheme.colorScheme.surfaceVariant
        },
        contentColor = when {
            isError -> MaterialTheme.colorScheme.onErrorContainer
            isPositive -> MaterialTheme.colorScheme.onTertiaryContainer
            else -> MaterialTheme.colorScheme.onSurfaceVariant
        }
    ) {
        Text(text, Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
            style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Bold)
    }
}

@Composable
private fun HistoryDestination(
    state: ScreenshotMainUiState,
    selectedReportId: String,
    onSelectReport: (String) -> Unit,
    search: String,
    onSearch: (String) -> Unit,
    onRefresh: () -> Unit,
    onExport: () -> Unit,
    onExportLogs: () -> Unit,
    onCopyText: (String, String) -> Unit
) {
    val filtered = remember(state.reports, search) {
        state.reports.filter {
            val query = search.trim().lowercase(Locale.ROOT)
            query.isEmpty() || listOf(
                it.optString("status"), it.optString("source"), it.optString("categoryName"),
                it.optString("screenshotPath"), it.optString("reportText")
            ).any { value -> value.lowercase(Locale.ROOT).contains(query) }
        }
    }
    BoxWithConstraints(Modifier.fillMaxSize()) {
        val split = maxWidth >= 1000.dp
        if (split) {
            Row(Modifier.fillMaxSize().padding(horizontal = 20.dp, vertical = 8.dp),
                horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                HistoryList(state, filtered, selectedReportId, onSelectReport, search, onSearch,
                    onRefresh, onExport, onExportLogs, onCopyText, Modifier.width(360.dp).fillMaxSize())
                val selected = filtered.firstOrNull { it.optString("captureId") == selectedReportId }
                ReportDetailPane(selected, Modifier.weight(1f).fillMaxSize(), onCopyText)
            }
        } else {
            val selected = filtered.firstOrNull { it.optString("captureId") == selectedReportId }
            if (selected != null) {
                Column(Modifier.fillMaxSize().padding(horizontal = 20.dp, vertical = 8.dp)) {
                    TextButton(onClick = { onSelectReport("") }) { Text("← All reports") }
                    ReportDetailPane(selected, Modifier.weight(1f).fillMaxWidth(), onCopyText)
                }
            } else {
                HistoryList(state, filtered, selectedReportId, onSelectReport, search, onSearch,
                    onRefresh, onExport, onExportLogs, onCopyText, Modifier.fillMaxSize().padding(horizontal = 20.dp, vertical = 8.dp))
            }
        }
    }
}

@Composable
private fun HistoryList(
    state: ScreenshotMainUiState,
    reports: List<JSONObject>,
    selectedId: String,
    onSelect: (String) -> Unit,
    search: String,
    onSearch: (String) -> Unit,
    onRefresh: () -> Unit,
    onExport: () -> Unit,
    onExportLogs: () -> Unit,
    onCopyText: (String, String) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(modifier) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Column(Modifier.weight(1f)) {
                Text(state.reports.size.toString() + " capture reports",
                    style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
                Text("Success, failures and timing details",
                    style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
            TextButton(onClick = onRefresh) { Text(if (state.reportsLoading) "Loading…" else "Refresh") }
        }
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            FilledTonalButton(onClick = onExport) { Text("Export reports") }
            OutlinedButton(onClick = onExportLogs) { Text("Export logs") }
        }
        val successCount = state.reports.count { it.optString("status") == "SUCCESS" }
        val failedCount = state.reports.count { it.optString("status") == "FAILED" }
        val interruptedCount = state.reports.count { it.optString("status") == "INTERRUPTED" }
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            ReportStat("SUCCESS", successCount, Modifier.weight(1f))
            ReportStat("FAILED", failedCount, Modifier.weight(1f))
            ReportStat("INTERRUPTED", interruptedCount, Modifier.weight(1f))
        }
        OutlinedTextField(
            value = search, onValueChange = onSearch,
            modifier = Modifier.fillMaxWidth().padding(top = 10.dp, bottom = 8.dp),
            singleLine = true, label = { Text("Search reports") },
            shape = RoundedCornerShape(16.dp)
        )
        if (reports.isEmpty()) {
            EmptyState(
                if (state.reportsLoading) "Loading reports" else "No matching reports",
                if (state.reports.isEmpty()) "Capture a screen and its report will appear here."
                else "Try another search term."
            )
        } else {
            LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                items(reports, key = { it.optString("captureId") }) { report ->
                    val id = report.optString("captureId")
                    ReportRow(report, selectedId == id) { onSelect(id) }
                }
            }
        }
    }
}

@Composable
private fun ReportStat(label: String, value: Int, modifier: Modifier = Modifier) {
    Card(modifier = modifier, shape = RoundedCornerShape(14.dp)) {
        Column(Modifier.fillMaxWidth().padding(horizontal = 10.dp, vertical = 9.dp)) {
            Text(value.toString(), style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.SemiBold)
            Text(label, style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant, maxLines = 1)
        }
    }
}

@Composable
private fun ReportRow(report: JSONObject, selected: Boolean, onClick: () -> Unit) {
    val status = report.optString("status", "UNKNOWN")
    OutlinedCard(
        onClick = onClick,
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.outlinedCardColors(
            containerColor = if (selected) MaterialTheme.colorScheme.secondaryContainer
            else MaterialTheme.colorScheme.surface
        )
    ) {
        Row(Modifier.fillMaxWidth().padding(14.dp), verticalAlignment = Alignment.CenterVertically) {
            StatusPill(status, status == "SUCCESS")
            Column(Modifier.weight(1f).padding(start = 12.dp), verticalArrangement = Arrangement.spacedBy(3.dp)) {
                Text(report.optString("categoryName", "Uncategorized"),
                    fontWeight = FontWeight.SemiBold, maxLines = 1, overflow = TextOverflow.Ellipsis)
                Text(report.optString("source", "Unknown") + " · " + reportDate(report),
                    style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1, overflow = TextOverflow.Ellipsis)
            }
            Text("›", style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
    }
}

@Composable
private fun ReportDetailPane(
    report: JSONObject?,
    modifier: Modifier = Modifier,
    onCopyText: (String, String) -> Unit
) {
    if (report == null) {
        EmptyState("Select a report", "Choose a capture from the list to inspect its result and timing.")
        return
    }
    Column(modifier.verticalScroll(rememberScrollState()).padding(8.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)) {
        Text(report.optString("status", "UNKNOWN"), style = MaterialTheme.typography.labelLarge,
            color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold)
        Text(report.optString("categoryName", "Uncategorized"),
            style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.SemiBold)
        Text(reportDate(report) + " · " + report.optString("source", "Unknown"),
            color = MaterialTheme.colorScheme.onSurfaceVariant)
        Card(shape = RoundedCornerShape(20.dp)) {
            Column(Modifier.fillMaxWidth().padding(18.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text("Capture details", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
                DetailLine("Saved file", report.optString("screenshotPath", "Unavailable"))
                DetailLine("Save location", report.optString("categoryPath", ""))
                DetailLine("Compression", report.optString("compressionLevel", "—"))
                DetailLine("Capture ID", report.optString("captureId", ""))
            }
        }
        val metrics = report.optJSONObject("metrics")
        if (metrics != null) {
            Card(shape = RoundedCornerShape(20.dp)) {
                Column(Modifier.fillMaxWidth().padding(18.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("Performance", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
                    val keys = listOf(
                        "rawCaptureDurationMs" to "Raw capture",
                        "pngEncodingDurationMs" to "PNG encoding",
                        "floatingCaptureDurationMs" to "Overlay total",
                        "buttonToUiResultMs" to "App response",
                        "pngBytes" to "PNG bytes",
                        "screenWidth" to "Display width",
                        "screenHeight" to "Display height"
                    )
                    keys.forEach { pair ->
                        if (metrics.has(pair.first)) DetailLine(pair.second, metrics.optString(pair.first))
                    }
                }
            }
        }
        Card(shape = RoundedCornerShape(20.dp)) {
            Column(Modifier.fillMaxWidth().padding(18.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text("Full report", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
                Text(report.optString("reportText", "Report text unavailable."),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
        }
        TextButton(onClick = {
            onCopyText("Capture report", report.optString("reportText", ""))
        }) { Text("Copy full report") }
    }
}

@Composable
private fun DetailLine(label: String, value: String) {
    Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
        Text(label, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
        Text(value.ifBlank { "—" }, style = MaterialTheme.typography.bodyMedium)
    }
}

@Composable
private fun CategoriesDestination(
    state: ScreenshotMainUiState,
    holder: ScreenshotMainUiStateHolder,
    actions: ScreenshotMainActions
) {
    var editingId by rememberSaveable { mutableStateOf<String?>(null) }
    var showEditor by rememberSaveable { mutableStateOf(false) }
    var deleteTarget by remember { mutableStateOf<CaptureCategoryStore.Category?>(null) }
    var name by rememberSaveable { mutableStateOf("") }
    var path by rememberSaveable { mutableStateOf(CaptureCategoryStore.DEFAULT_DIRECTORY) }
    var editorError by remember { mutableStateOf("") }

    LaunchedEffect(state.folderPickerResult) {
        state.folderPickerResult?.let {
            path = it
            holder.setFolderPickerResult(null)
        }
    }

    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState())
        .padding(horizontal = 24.dp, vertical = 8.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
        Card(shape = RoundedCornerShape(24.dp), colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.primaryContainer)) {
            Column(Modifier.fillMaxWidth().padding(20.dp), verticalArrangement = Arrangement.spacedBy(5.dp)) {
                Text("CURRENT DESTINATION", style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onPrimaryContainer, fontWeight = FontWeight.Bold)
                Text(state.categories.firstOrNull { it.id == state.activeCategoryId }?.name ?: "Default",
                    style = MaterialTheme.typography.headlineSmall, color = MaterialTheme.colorScheme.onPrimaryContainer,
                    fontWeight = FontWeight.SemiBold)
                Text(state.categories.firstOrNull { it.id == state.activeCategoryId }?.path
                    ?: CaptureCategoryStore.DEFAULT_DIRECTORY,
                    color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.82f))
            }
        }
        Row(verticalAlignment = Alignment.CenterVertically) {
            Column(Modifier.weight(1f)) {
                Text("Your folders", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.SemiBold)
                Text(state.categories.size.toString() + " of " + CaptureCategoryStore.MAX_CATEGORIES + " custom locations",
                    style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
            Button(onClick = {
                editingId = null
                name = ""
                path = CaptureCategoryStore.DEFAULT_DIRECTORY
                editorError = ""
                showEditor = true
            }, enabled = state.categories.size < CaptureCategoryStore.MAX_CATEGORIES) {
                Text("Add folder")
            }
        }
        CategoryCard(
            name = "Default",
            path = CaptureCategoryStore.DEFAULT_DIRECTORY,
            active = state.activeCategoryId.isEmpty(),
            onUse = { actions.onSelectCategory("") },
            onEdit = null
        )
        state.categories.forEach { category ->
            CategoryCard(
                name = category.name,
                path = category.path,
                active = category.id == state.activeCategoryId,
                onUse = { actions.onSelectCategory(category.id) }
            )
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.End) {
                TextButton(onClick = {
                    editingId = category.id
                    name = category.name
                    path = category.path
                    editorError = ""
                    showEditor = true
                }) { Text("Edit") }
                TextButton(onClick = { deleteTarget = category }) { Text("Delete") }
            }
        }
        Text("Changing or deleting a folder entry never moves or deletes screenshots already saved there.",
            style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
    }

    if (showEditor) {
        AlertDialog(
            onDismissRequest = { showEditor = false },
            title = { Text(if (editingId == null) "Add save location" else "Edit save location") },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    OutlinedTextField(name, { name = it }, label = { Text("Name") },
                        singleLine = true, modifier = Modifier.fillMaxWidth())
                    OutlinedTextField(path, { path = it }, label = { Text("Absolute folder path") },
                        modifier = Modifier.fillMaxWidth(), minLines = 2)
                    OutlinedButton(onClick = actions::onBrowseFolder, modifier = Modifier.fillMaxWidth()) {
                        Text("Browse device folders")
                    }
                    if (editorError.isNotBlank()) {
                        Text(editorError, color = MaterialTheme.colorScheme.error)
                    }
                }
            },
            confirmButton = {
                Button(onClick = {
                    val error = actions.onSaveCategory(editingId, name, path)
                    if (error == null) showEditor = false else editorError = error
                }, enabled = name.isNotBlank() && path.startsWith("/")) { Text("Save") }
            },
            dismissButton = { TextButton(onClick = { showEditor = false }) { Text("Cancel") } }
        )
    }

    deleteTarget?.let { category ->
        AlertDialog(
            onDismissRequest = { deleteTarget = null },
            title = { Text("Delete " + category.name + "?") },
            text = { Text("This removes the saved location entry only. Screenshots already in " +
                category.path + " will remain untouched.") },
            confirmButton = {
                Button(onClick = {
                    val error = actions.onDeleteCategory(category.id)
                    if (error == null) deleteTarget = null
                    else holder.setNotice(error)
                }, colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.error)) {
                    Text("Delete")
                }
            },
            dismissButton = { TextButton(onClick = { deleteTarget = null }) { Text("Cancel") } }
        )
    }
}

@Composable
private fun CategoryCard(
    name: String,
    path: String,
    active: Boolean,
    onUse: () -> Unit
) {
    OutlinedCard(
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.outlinedCardColors(
            containerColor = if (active) MaterialTheme.colorScheme.secondaryContainer
            else MaterialTheme.colorScheme.surface
        )
    ) {
        Row(Modifier.fillMaxWidth().padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
            Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text(name, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
                Text(path, style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant)
                if (active) Text("ACTIVE", style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold)
            }
            if (!active) OutlinedButton(onClick = onUse) { Text("Use") }
            else StatusPill("IN USE", true)
        }
    }
}

@Composable
private fun DiagnosticsDestination(state: ScreenshotMainUiState, actions: ScreenshotMainActions) {
    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState())
        .padding(horizontal = 24.dp, vertical = 8.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
        Text("Connection checks", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.SemiBold)
        SystemStatusCard(state, actions)
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Button(onClick = actions::onRefreshDiagnostics) {
                Text(if (state.diagnosticsLoading) "Loading…" else "Refresh logs")
            }
            OutlinedButton(onClick = actions::onExportLogs) { Text("Export all logs") }
        }
        if (!state.directStorageAccess && android.os.Build.VERSION.SDK_INT >= 30) {
            OutlinedButton(onClick = actions::onRequestStorageAccess) {
                Text("Manage optional report fallback access")
            }
        }
        Card(shape = RoundedCornerShape(22.dp)) {
            Column(Modifier.fillMaxWidth().padding(18.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Text("Recent diagnostic events", style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold)
                Text(state.diagnosticsText.ifBlank { "No diagnostic events loaded yet." },
                    style = MaterialTheme.typography.bodySmall.copy(
                        fontFamily = FontFamily.Monospace,
                        lineHeight = 18.sp),
                    color = MaterialTheme.colorScheme.onSurfaceVariant)
                if (state.diagnosticsText.isNotBlank()) {
                    TextButton(onClick = { actions.onCopyText("Diagnostic events", state.diagnosticsText) }) {
                        Text("Copy recent events")
                    }
                }
            }
        }
        Card(shape = RoundedCornerShape(22.dp)) {
            Column(Modifier.fillMaxWidth().padding(18.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text("Developer checks", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
                Text("Native metadata-library checks are kept out of the everyday capture workflow.",
                    style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                OutlinedButton(onClick = actions::onRunNativeTests) { Text("Run native library checks") }
            }
        }
    }
}

@Composable
private fun EmptyState(title: String, description: String) {
    Box(Modifier.fillMaxSize().padding(24.dp), contentAlignment = Alignment.Center) {
        Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text(title, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.SemiBold)
            Text(description, style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
    }
}

private fun reportDate(report: JSONObject): String {
    val millis = report.optLong("createdAtMillis", 0L)
    return if (millis <= 0L) "Date unknown"
    else DateFormat.format("MMM d, yyyy · h:mm a", millis).toString()
}
