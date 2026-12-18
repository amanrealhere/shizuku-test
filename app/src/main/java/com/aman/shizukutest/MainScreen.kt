package com.aman.shizukutest

import android.text.format.DateFormat
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.text.selection.SelectionContainer
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Slider
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.VerticalDivider
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.ComposeView
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import org.json.JSONArray
import org.json.JSONObject
import java.util.Locale

fun setMainScreenContent(composeView: ComposeView, stateHolder: MainScreenStateHolder, actions: MainScreenActions) {
    composeView.setContent {
        AppTheme { MainScreen(stateHolder.state, stateHolder, actions) }
    }
}

private data class MainDestination(val id: String, val label: String, val icon: Int)
private val mainDestinations = listOf(
    MainDestination("capture", "Capture", R.drawable.ic_nav_capture),
    MainDestination("categories", "Categories", R.drawable.ic_nav_categories),
    MainDestination("history", "History", R.drawable.ic_nav_history),
    MainDestination("more", "More", R.drawable.ic_nav_system)
)

@Composable
private fun MainScreen(state: MainScreenState, holder: MainScreenStateHolder, actions: MainScreenActions) {
    var destination by rememberSaveable { mutableStateOf("capture") }
    var selectedReportId by rememberSaveable { mutableStateOf("") }
    var search by rememberSaveable { mutableStateOf("") }
    val tablet = androidx.compose.ui.platform.LocalConfiguration.current.screenWidthDp >= 720
    Scaffold(
        containerColor = MaterialTheme.colorScheme.background,
        bottomBar = {
            if (!tablet) NavigationBar(containerColor = MaterialTheme.colorScheme.background, tonalElevation = 0.dp) {
                mainDestinations.forEach { item ->
                    NavigationBarItem(
                        selected = destination == item.id || (item.id == "more" && destination == "diagnostics"),
                        onClick = { destination = item.id },
                        icon = { Icon(painterResource(item.icon), item.label, Modifier.size(22.dp)) },
                        label = { Text(item.label) },
                        alwaysShowLabel = true
                    )
                }
            }
        }
    ) { innerPadding ->
        Row(Modifier.fillMaxSize().background(MaterialTheme.colorScheme.background).padding(innerPadding)) {
            if (tablet) {
                NavigationRail(containerColor = MaterialTheme.colorScheme.background, windowInsets = WindowInsets(0, 0, 0, 0)) {
                    mainDestinations.forEach { item ->
                        NavigationRailItem(
                            selected = destination == item.id || (item.id == "more" && destination == "diagnostics"),
                            onClick = { destination = item.id },
                            icon = { Icon(painterResource(item.icon), item.label, Modifier.size(22.dp)) },
                            label = { Text(item.label) },
                            alwaysShowLabel = true
                        )
                    }
                }
                VerticalDivider(Modifier.fillMaxHeight().width(1.dp), color = MaterialTheme.colorScheme.outline.copy(alpha = 0.35f))
            }
            Column(Modifier.weight(1f).fillMaxSize()) {
                MainTopBar(destination)
                if (state.notice.isNotBlank()) {
                    Surface(Modifier.fillMaxWidth().padding(horizontal = 20.dp, vertical = 4.dp), color = MaterialTheme.colorScheme.surfaceVariant, shape = RoundedCornerShape(8.dp)) {
                        Row(Modifier.padding(start = 12.dp, end = 4.dp, top = 4.dp, bottom = 4.dp), verticalAlignment = Alignment.CenterVertically) {
                            Text(state.notice, Modifier.weight(1f), style = MaterialTheme.typography.bodySmall)
                            TextButton(onClick = holder::clearNotice) { Text("Dismiss") }
                        }
                    }
                }
                when (destination) {
                    "capture" -> CaptureDestination(state, actions, { destination = "categories" }, { destination = "history"; selectedReportId = "" }, actions::onCopyText)
                    "history" -> HistoryDestination(
                        state, selectedReportId, { selectedReportId = it }, search, { search = it },
                        actions::onRefreshReports, actions::onExportReports, actions::onExportLogs, actions::onCopyText
                    )
                    "more" -> MoreDestination(
                        openSystem = { destination = "diagnostics" }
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
    val title = when (destination) { "capture" -> "Screenshot"; "history" -> "History"; "categories" -> "Categories"
        "more" -> "More"; else -> "System" }
    Text(title, Modifier.fillMaxWidth().padding(horizontal = 20.dp, vertical = 14.dp), style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Medium)
}

@Composable
private fun MoreDestination(openSystem: () -> Unit) {
    Column(
        Modifier.fillMaxSize().padding(horizontal = 20.dp, vertical = 4.dp),
        verticalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        Text(
            "Additional controls",
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        MoreRow(
            "System",
            "Shizuku status, permissions and diagnostics.",
            R.drawable.ic_nav_system,
            openSystem
        )
    }
}

@Composable
private fun MoreRow(title: String, description: String, icon: Int, onClick: () -> Unit) {
    Row(
        Modifier.fillMaxWidth().clickable(onClick = onClick).padding(vertical = 16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            painterResource(icon),
            contentDescription = null,
            tint = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.size(22.dp)
        )
        Column(
            Modifier.weight(1f).padding(start = 14.dp),
            verticalArrangement = Arrangement.spacedBy(2.dp)
        ) {
            Text(title, style = MaterialTheme.typography.bodyLarge)
            Text(description, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
    }
}

@Composable
private fun CaptureDestination(state: MainScreenState, actions: MainScreenActions, openCategories: () -> Unit, openHistory: () -> Unit, onCopyText: (String, String) -> Unit) {
    val latestReport = state.reports.firstOrNull()
    val activeCategory = state.categories.firstOrNull { it.id == state.activeCategoryId }
    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(horizontal = 20.dp, vertical = 4.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
        if (!state.userServiceConnected || !state.overlayPermissionGranted) SetupNotice(state, actions)
        Button(
            onClick = actions::onCapture,
            enabled = !state.captureInProgress && state.userServiceConnected,
            modifier = Modifier.fillMaxWidth().height(54.dp),
            shape = RoundedCornerShape(10.dp)
        ) {
            Icon(painterResource(R.drawable.ic_nav_capture), null, Modifier.size(20.dp))
            Spacer(Modifier.width(10.dp))
            Text(if (state.captureInProgress) "Capturing…" else "Capture screenshot", style = MaterialTheme.typography.labelLarge)
        }
        if (!state.userServiceConnected) {
            Text(state.userServiceConnectionMessage, style = MaterialTheme.typography.bodySmall,
                color = if (state.userServiceConnectionState == "FAILED") MaterialTheme.colorScheme.error
                else MaterialTheme.colorScheme.onSurfaceVariant)
            if (state.userServiceConnectionError.isNotBlank()) {
                Text(state.userServiceConnectionError, style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.error)
            }
        } else if (state.captureMessage != "Ready to capture" || state.captureInProgress) {
            Text(state.captureMessage, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
        } else {
            Text("Screenshot service connected", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
        Row(Modifier.fillMaxWidth().padding(vertical = 2.dp), verticalAlignment = Alignment.CenterVertically) {
            Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                Text("Floating overlay", style = MaterialTheme.typography.bodyLarge)
                Text(
                    when {
                        !state.overlayEnabled -> "The floating screenshot button is off."
                        !state.overlayPermissionGranted -> "Turned on · overlay permission required."
                        else -> "The floating screenshot button is active."
                    },
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            Switch(checked = state.overlayEnabled, onCheckedChange = actions::onOverlayEnabledChanged)
        }
        HorizontalDivider(color = MaterialTheme.colorScheme.outline.copy(alpha = 0.35f))
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text("Category", style = MaterialTheme.typography.titleSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
            Row(Modifier.fillMaxWidth().clickable(onClick = openCategories).padding(vertical = 4.dp), verticalAlignment = Alignment.CenterVertically) {
                Icon(painterResource(R.drawable.ic_nav_categories), null, tint = MaterialTheme.colorScheme.onSurfaceVariant, modifier = Modifier.size(22.dp))
                Column(Modifier.weight(1f).padding(start = 12.dp), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                    Text(activeCategory?.name ?: "Default", style = MaterialTheme.typography.bodyLarge)
                    Text(activeCategory?.path ?: CaptureCategoryStore.DEFAULT_DIRECTORY, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant, maxLines = 1, overflow = TextOverflow.Ellipsis)
                }
                Text("Switch", style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.primary)
            }
        }
        Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text("PNG compression", Modifier.weight(1f), style = MaterialTheme.typography.bodyMedium)
                Text(state.compressionLevel.toString(), style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
            Slider(value = state.compressionLevel.toFloat(), onValueChange = { actions.onCompressionChanged(it.toInt()) }, valueRange = 0f..9f, steps = 8)
            Text("Lower is faster. Higher may reduce file size.", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
        HorizontalDivider(color = MaterialTheme.colorScheme.outline.copy(alpha = 0.35f))
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text("Latest report", Modifier.weight(1f), style = MaterialTheme.typography.titleMedium)
                if (state.reports.isNotEmpty()) TextButton(onClick = openHistory) { Text("All reports") }
            }
            if (latestReport == null) {
                Text(if (state.reportsLoading) "Loading reports…" else "No captures yet.", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
            } else {
                ReportDetailPane(latestReport, Modifier.fillMaxWidth(), onCopyText, scrollable = false)
            }
        }
        Spacer(Modifier.height(12.dp))
    }
}

@Composable
private fun LatestReportRow(report: JSONObject, onClick: () -> Unit) {
    val path = jsonText(report, "screenshotPath", "")
    val fileName = jsonText(report, "screenshotName", if (path.isBlank()) "No image file" else path.substringAfterLast('/'))
    val fileSize = jsonText(report, "screenshotSizeFormatted", report.optLong("screenshotSizeBytes", -1L).takeIf { it >= 0L }?.let { formatBytes(it) } ?: "Size unavailable")
    Column(Modifier.fillMaxWidth().clickable(onClick = onClick).padding(vertical = 8.dp), verticalArrangement = Arrangement.spacedBy(5.dp)) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            StatusText(report.optString("status", "UNKNOWN"))
            Spacer(Modifier.weight(1f))
            Text(reportDate(report), style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
        Text(jsonText(report, "categoryName", "Uncategorized"), style = MaterialTheme.typography.bodyLarge, fontWeight = FontWeight.Medium)
        Text(jsonText(report, "source", "Unknown") + " · " + fileName + " · " + fileSize, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant, maxLines = 2, overflow = TextOverflow.Ellipsis)
    }
}

@Composable
private fun SetupNotice(state: MainScreenState, actions: MainScreenActions) {
    val message = when {
        state.userServiceConnectionState == "CHECKING" -> "Checking Shizuku availability…"
        state.userServiceConnectionState == "CONNECTING" -> state.userServiceConnectionMessage
        !state.shizukuAvailable -> "Start Shizuku. The screenshot service cannot connect until Shizuku is running."
        !state.shizukuPermissionGranted -> "Authorize Screenshot in Shizuku so the screenshot service can start."
        !state.userServiceConnected -> state.userServiceConnectionMessage
        !state.overlayPermissionGranted -> "Allow display over other apps to use the floating button."
        else -> ""
    }
    Surface(Modifier.fillMaxWidth(), color = MaterialTheme.colorScheme.surfaceVariant, shape = RoundedCornerShape(8.dp)) {
        Column(Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text(message, style = MaterialTheme.typography.bodyMedium)
            if (state.userServiceConnectionError.isNotBlank()) {
                Text(state.userServiceConnectionError, style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.error)
            }
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                if (state.shizukuAvailable && !state.shizukuPermissionGranted) {
                    Button(onClick = actions::onRequestShizukuPermission) { Text("Authorize") }
                } else if (state.shizukuAvailable && state.shizukuPermissionGranted
                    && !state.userServiceConnected && state.userServiceConnectionState != "CONNECTING"
                    && state.userServiceConnectionState != "RECONNECTING") {
                    Button(onClick = actions::onRetryUserServiceConnection) { Text("Retry connection") }
                }
                if (!state.overlayPermissionGranted) {
                    TextButton(onClick = actions::onRequestOverlayPermission) { Text("Overlay access") }
                }
            }
        }
    }
}

private fun jsonText(json: JSONObject, key: String, fallback: String): String {
    if (!json.has(key) || json.isNull(key)) return fallback
    val value = json.optString(key, fallback).trim()
    return if (value.isEmpty() || "null".equals(value, ignoreCase = true)) fallback else value
}

private fun formatBytes(bytes: Long): String = when {
    bytes < 0L -> "Unavailable"
    bytes < 1024L -> "$bytes B"
    bytes < 1024L * 1024L -> String.format(Locale.US, "%.2f KB", bytes / 1024.0)
    bytes < 1024L * 1024L * 1024L -> String.format(Locale.US, "%.2f MB", bytes / (1024.0 * 1024.0))
    else -> String.format(Locale.US, "%.2f GB", bytes / (1024.0 * 1024.0 * 1024.0))
}

@Composable
private fun StatusText(status: String) {
    val color = when (status.uppercase(Locale.ROOT)) {
        "SUCCESS" -> Color(0xFF81C995)
        "FAILED", "INTERRUPTED" -> MaterialTheme.colorScheme.error
        else -> MaterialTheme.colorScheme.onSurfaceVariant
    }
    Text(status.lowercase(Locale.ROOT).replaceFirstChar { it.titlecase(Locale.ROOT) }, style = MaterialTheme.typography.labelMedium, color = color)
}

@Composable
private fun HistoryDestination(
    state: MainScreenState, selectedReportId: String, onSelectReport: (String) -> Unit,
    search: String, onSearch: (String) -> Unit, onRefresh: () -> Unit, onExport: () -> Unit,
    onExportLogs: () -> Unit, onCopyText: (String, String) -> Unit
) {
    val filtered = remember(state.reports, search) {
        state.reports.filter {
            val query = search.trim().lowercase(Locale.ROOT)
            query.isEmpty() || listOf(it.optString("status"), it.optString("source"), it.optString("categoryName"), it.optString("screenshotPath"), it.optString("__rawJson"))
                .any { value -> value.lowercase(Locale.ROOT).contains(query) }
        }
    }
    BoxWithConstraints(Modifier.fillMaxSize()) {
        val split = maxWidth >= 900.dp
        val selected = filtered.firstOrNull { it.optString("captureId") == selectedReportId }
        if (split) {
            Row(Modifier.fillMaxSize().padding(horizontal = 20.dp, vertical = 4.dp), horizontalArrangement = Arrangement.spacedBy(20.dp)) {
                HistoryList(state, filtered, selectedReportId, onSelectReport, search, onSearch, onRefresh, onExport, onExportLogs, Modifier.width(340.dp).fillMaxHeight())
                VerticalDivider(Modifier.fillMaxHeight().width(1.dp), color = MaterialTheme.colorScheme.outline.copy(alpha = 0.35f))
                ReportDetailPane(selected, Modifier.weight(1f).fillMaxHeight(), onCopyText)
            }
        } else if (selected != null) {
            Column(Modifier.fillMaxSize().padding(horizontal = 20.dp, vertical = 4.dp)) {
                TextButton(onClick = { onSelectReport("") }) { Text("Back to reports") }
                ReportDetailPane(selected, Modifier.weight(1f).fillMaxWidth(), onCopyText)
            }
        } else {
            HistoryList(state, filtered, selectedReportId, onSelectReport, search, onSearch, onRefresh, onExport, onExportLogs, Modifier.fillMaxSize().padding(horizontal = 20.dp, vertical = 4.dp))
        }
    }
}

@Composable
private fun HistoryList(
    state: MainScreenState, reports: List<JSONObject>, selectedId: String, onSelect: (String) -> Unit,
    search: String, onSearch: (String) -> Unit, onRefresh: () -> Unit, onExport: () -> Unit,
    onExportLogs: () -> Unit, modifier: Modifier = Modifier
) {
    Column(modifier, verticalArrangement = Arrangement.spacedBy(10.dp)) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(state.reports.size.toString() + " reports", Modifier.weight(1f), style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
            TextButton(onClick = onRefresh) { Text(if (state.reportsLoading) "Loading…" else "Refresh") }
        }
        OutlinedTextField(value = search, onValueChange = onSearch, modifier = Modifier.fillMaxWidth(), singleLine = true, label = { Text("Search reports") }, shape = RoundedCornerShape(10.dp))
        Row(verticalAlignment = Alignment.CenterVertically) {
            TextButton(onClick = onExport) { Text("Export reports") }
            TextButton(onClick = onExportLogs) { Text("Export logs") }
        }
        val successCount = state.reports.count { it.optString("status") == "SUCCESS" }
        val failedCount = state.reports.count { it.optString("status") == "FAILED" }
        val interruptedCount = state.reports.count { it.optString("status") == "INTERRUPTED" }
        Text("$successCount successful · $failedCount failed · $interruptedCount interrupted", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
        if (reports.isEmpty()) {
            EmptyState(if (state.reportsLoading) "Loading reports" else "No matching reports", if (state.reports.isEmpty()) "Take a screenshot and its report will appear here." else "Try another search.")
        } else {
            LazyColumn(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(0.dp)) {
                items(reports, key = { it.optString("captureId") }) { report ->
                    val id = report.optString("captureId")
                    ReportRow(report, selectedId == id) { onSelect(id) }
                    HorizontalDivider(color = MaterialTheme.colorScheme.outline.copy(alpha = 0.25f))
                }
            }
        }
    }
}

@Composable
private fun ReportRow(report: JSONObject, selected: Boolean, onClick: () -> Unit) {
    Column(
        Modifier.fillMaxWidth().background(if (selected) MaterialTheme.colorScheme.surfaceVariant else Color.Transparent, RoundedCornerShape(8.dp))
            .clickable(onClick = onClick).padding(horizontal = 10.dp, vertical = 12.dp),
        verticalArrangement = Arrangement.spacedBy(3.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            StatusText(report.optString("status", "UNKNOWN"))
            Spacer(Modifier.weight(1f))
            Text(reportDate(report), style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
        Text(jsonText(report, "categoryName", "Uncategorized"), style = MaterialTheme.typography.bodyLarge, fontWeight = FontWeight.Medium, maxLines = 1, overflow = TextOverflow.Ellipsis)
        val fileName = jsonText(report, "screenshotName", "No image file")
        val fileSize = jsonText(report, "screenshotSizeFormatted", report.optLong("screenshotSizeBytes", -1L).takeIf { it >= 0L }?.let { formatBytes(it) } ?: "Size unavailable")
        Text(jsonText(report, "source", "Unknown") + " · " + fileName + " · " + fileSize, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant, maxLines = 2, overflow = TextOverflow.Ellipsis)
    }
}

@Composable
private fun ReportDetailPane(report: JSONObject?, modifier: Modifier = Modifier, onCopyText: (String, String) -> Unit, scrollable: Boolean = true) {
    if (report == null) {
        EmptyState("Select a report", "Choose a capture to inspect its details.")
        return
    }
    val rawJson = report.optString("__rawJson", report.toString(2))
    val contentModifier = if (scrollable) modifier.verticalScroll(rememberScrollState()) else modifier

    SelectionContainer {
        Column(contentModifier.padding(vertical = 8.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                StatusText(report.optString("status", "UNKNOWN"))
                Text(jsonText(report, "categoryName", "Default"), style = MaterialTheme.typography.titleLarge)
                Text(jsonText(report, "source", "Unknown") + " · " + reportDate(report),
                    style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text("Capture details", style = MaterialTheme.typography.titleMedium)
                DetailLine("File name", jsonText(report, "screenshotName", "Unavailable"))
                DetailLine("File size", report.optLong("screenshotSizeBytes", -1L).takeIf { it >= 0L }?.let { formatBytes(it) } ?: "Unavailable")
                DetailLine("File exists", if (report.has("screenshotExists")) { if (report.optBoolean("screenshotExists")) "Yes" else "No" } else "Unknown")
                DetailLine("File path", jsonText(report, "screenshotPath", "Unavailable"))
                DetailLine("Save location", jsonText(report, "categoryPath", "Unavailable"))
                DetailLine("Compression level", if (report.has("compressionLevel")) report.optInt("compressionLevel").toString() else "Unavailable")
                DetailLine("Capture ID", jsonText(report, "captureId", "Unavailable"))
                val metricsForDetails = report.optJSONObject("metrics") ?: JSONObject()
                DetailLine("Foreground package", jsonText(metricsForDetails, "packageName", "Unavailable"))
                DetailLine("Foreground activity", jsonText(metricsForDetails, "activityName", "Unavailable"))
            }
            val pipeline = report.optJSONObject("capturePipeline")
            if (pipeline != null) {
                HorizontalDivider(color = MaterialTheme.colorScheme.outline.copy(alpha = 0.3f))
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("Capture pipeline", style = MaterialTheme.typography.titleMedium)
                    DetailLine("Capture engine", jsonText(pipeline, "captureEngine", "Unavailable"))
                    DetailLine("Execution service", jsonText(pipeline, "executionService", "Unavailable"))
                    DetailLine("Image format", jsonText(pipeline, "imageFormat", "Unavailable"))
                    DetailLine("Metadata format", jsonText(pipeline, "metadataFormat", "Unavailable"))
                    DetailLine("File finalization", jsonText(pipeline, "finalizationStatus", "Unavailable"))
                    DetailLine("Metadata verification", jsonText(pipeline, "metadataVerificationStatus", "Unavailable"))
                }
            }
            val preview = report.optJSONObject("notificationPreview")
            if (preview != null) {
                HorizontalDivider(color = MaterialTheme.colorScheme.outline.copy(alpha = 0.3f))
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("Notification preview", style = MaterialTheme.typography.titleMedium)
                    DetailLine("Result", jsonText(preview, "status", "Unknown"))
                    DetailLine("Preview format", jsonText(preview, "format", "Unavailable"))
                    DetailLine("Processing", jsonText(preview, "processing", "Unavailable"))
                    if (preview.has("maximumDimensionPx")) DetailLine("Maximum dimension", preview.optInt("maximumDimensionPx").toString() + " px")
                    if (preview.has("bitmapConfig")) DetailLine("Decode configuration", jsonText(preview, "bitmapConfig", "Unavailable"))
                    if (preview.has("quality")) DetailLine("JPEG quality", preview.optInt("quality").toString() + "/100")
                    if (preview.has("maximumBytes")) DetailLine("Maximum size", formatBytes(preview.optLong("maximumBytes")))
                    if (preview.has("processingDurationMs")) DetailLine("Processing time", preview.optLong("processingDurationMs").toString() + " ms")
                    if (preview.has("generatedBytes")) DetailLine("Generated preview", formatBytes(preview.optLong("generatedBytes")))
                    if (preview.has("detail")) DetailLine("Result details", jsonText(preview, "detail", ""))
                    Text("The preview is generated asynchronously for the latest-screenshot notification. It is not another saved screenshot file.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
            }
            val fileAccess = report.optJSONObject("fileAccess")
            if (fileAccess != null) {
                HorizontalDivider(color = MaterialTheme.colorScheme.outline.copy(alpha = 0.3f))
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("Screenshot access and deletion", style = MaterialTheme.typography.titleMedium)
                    DetailLine("Open With", if (fileAccess.optBoolean("openWithSupported")) "Android chooser available" else "Unavailable")
                    DetailLine("Open method", jsonText(fileAccess, "openWithMethod", "Unavailable"))
                    DetailLine("Shared URI", jsonText(fileAccess, "uriType", "Unavailable"))
                    DetailLine("Image type", jsonText(fileAccess, "mimeType", "Unavailable"))
                    DetailLine("Permission", jsonText(fileAccess, "readGrant", "Unavailable") + " read-only")
                    DetailLine("Write permission", if (fileAccess.optBoolean("writeGrant")) "Granted" else "Not granted")
                    DetailLine("Delete confirmation", if (fileAccess.optBoolean("deleteConfirmationRequired")) "Required" else "Not required")
                    DetailLine("Deletion scope", jsonText(fileAccess, "deleteScope", "Unavailable"))
                    DetailLine("Recursive deletion", if (fileAccess.optBoolean("recursiveDeletion")) "Allowed" else "Never")
                    val checks = fileAccess.optJSONArray("deletionValidation")
                    if (checks != null) {
                        val values = (0 until checks.length()).map { checks.optString(it) }
                        DetailLine("Deletion checks", values.joinToString(" · "))
                    }
                }
            }
            val environment = report.optJSONObject("environment")
            if (environment != null) {
                HorizontalDivider(color = MaterialTheme.colorScheme.outline.copy(alpha = 0.3f))
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("Device and app", style = MaterialTheme.typography.titleMedium)
                    DetailLine("App version", jsonText(environment, "appVersionName", "Unavailable") +
                        " (" + jsonText(environment, "appVersionCode", "—") + ")")
                    DetailLine("Android API", jsonText(environment, "androidApiLevel", "Unavailable"))
                    DetailLine("Device", (jsonText(environment, "deviceManufacturer", "") + " " +
                        jsonText(environment, "deviceModel", "")).trim())
                }
            }
            val captureDiagnostics = report.optJSONObject("captureDiagnostics")
            if (captureDiagnostics != null) {
                HorizontalDivider(color = MaterialTheme.colorScheme.outline.copy(alpha = 0.3f))
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("Capture diagnostic timeline", style = MaterialTheme.typography.titleMedium)
                    DetailLine("Logging enabled at save", if (captureDiagnostics.optBoolean("loggingEnabledAtSave")) "Yes" else "No")
                    val diagnosticSnapshotAt = captureDiagnostics.optLong("snapshotAtMillis", 0L)
                    if (diagnosticSnapshotAt > 0L) {
                        DetailLine("Snapshot time",
                            DateFormat.format("yyyy-MM-dd HH:mm:ss.SSS", diagnosticSnapshotAt).toString())
                    }
                    if (captureDiagnostics.has("scope")) {
                        Text(jsonText(captureDiagnostics, "scope", ""),
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                    if (!captureDiagnostics.optBoolean("available", true)) {
                        DetailLine("Diagnostic data", "Unavailable")
                        Text(jsonText(captureDiagnostics, "error", "The event history could not be read."),
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant)
                    } else {
                        DetailLine("Related events", captureDiagnostics.optInt("eventCount").toString())
                        if (captureDiagnostics.optBoolean("scanWindowLimited")) {
                            Text("Only the most recent 512 KiB of the diagnostic file was checked for this capture. Export logs contains the full available history.",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant)
                        } else if (captureDiagnostics.optBoolean("eventsTruncated")) {
                            Text("Showing the latest " + captureDiagnostics.optInt("includedEventCount") +
                                " related events. Export logs contains the full available history.",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                    }
                    val events = captureDiagnostics.optJSONArray("events") ?: JSONArray()
                    if (captureDiagnostics.optBoolean("available", true) && events.length() == 0) {
                        Text("No capture-linked diagnostic events were recorded.",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant)
                    } else if (captureDiagnostics.optBoolean("available", true)) {
                        for (index in 0 until events.length()) {
                            val event = events.optJSONObject(index) ?: continue
                            Column(verticalArrangement = Arrangement.spacedBy(3.dp)) {
                                Text(jsonText(event, "event", "Unknown event"),
                                    style = MaterialTheme.typography.bodyMedium,
                                    fontWeight = FontWeight.Medium)
                                val timestamp = event.optLong("timestampMillis", 0L)
                                if (timestamp > 0L) DetailLine("Time",
                                    DateFormat.format("yyyy-MM-dd HH:mm:ss.SSS", timestamp).toString())
                                DetailLine("Severity", jsonText(event, "severity", "INFO"))
                                DetailLine("Category", jsonText(event, "category", "SYSTEM"))
                                val details = event.optJSONObject("details")
                                val detailText = if (details != null) details.toString(2)
                                    else jsonText(event, "detailsText", "")
                                if (detailText.isNotBlank()) {
                                    Text(detailText,
                                        style = MaterialTheme.typography.bodySmall.copy(fontFamily = FontFamily.Monospace),
                                        color = MaterialTheme.colorScheme.onSurfaceVariant)
                                }
                            }
                        }
                    }
                }
            }
            val timer = report.optJSONObject("timer")
            if (timer != null) {
                HorizontalDivider(color = MaterialTheme.colorScheme.outline.copy(alpha = 0.3f))
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("Assistant timer", style = MaterialTheme.typography.titleMedium)
                    if (timer.has("durationSeconds")) DetailLine("Configured duration", timer.optInt("durationSeconds").toString() + " s")
                    if (timer.has("elapsedBeforeCaptureMillis")) DetailLine("Elapsed before capture", timer.optLong("elapsedBeforeCaptureMillis").toString() + " ms")
                }
            }
            val metadata = report.optJSONObject("metadata")
            if (metadata != null) {
                HorizontalDivider(color = MaterialTheme.colorScheme.outline.copy(alpha = 0.3f))
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("Image metadata", style = MaterialTheme.typography.titleMedium)
                    DetailLine("XMP verification", jsonText(metadata, "verificationStatus", "Unavailable"))
                    if (metadata.has("writeDurationNanos")) DetailLine("Metadata write", String.format(Locale.US, "%.3f ms", metadata.optLong("writeDurationNanos") / 1_000_000.0))
                }
            }
            val metrics = report.optJSONObject("metrics")
            if (metrics != null && metrics.length() > 0) {
                HorizontalDivider(color = MaterialTheme.colorScheme.outline.copy(alpha = 0.3f))
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("Performance", style = MaterialTheme.typography.titleMedium)
                    val keys = listOf(
                        "capturePreparationDurationMs" to "Capture preparation",
                        "rawCaptureDurationMs" to "Raw capture",
                        "pngEncodingDurationMs" to "PNG encoding",
                        "userServiceCallTotalMs" to "UserService total",
                        "floatingCaptureDurationMs" to "Floating capture",
                        "buttonToScheduleMs" to "Button to schedule",
                        "buttonToBindMs" to "Button to bind service",
                        "buttonToUserServiceConnectedMs" to "Button to service ready",
                        "userServiceConnectedToIpcCallMs" to "Service ready to IPC",
                        "ipcCallToUserServiceReturnMs" to "IPC duration",
                        "buttonToCaptureReturnMs" to "Button to capture return",
                        "returnToUiUpdateMs" to "Return to UI",
                        "buttonToUiResultMs" to "Total app response"
                    )
                    keys.forEach { pair ->
                        if (metrics.has(pair.first) && !metrics.isNull(pair.first)) {
                            DetailLine(pair.second, String.format(Locale.US, "%.3f ms", metrics.optDouble(pair.first)))
                        }
                    }
                    val screenWidth = metrics.optLong("screenWidth", -1L)
                    val screenHeight = metrics.optLong("screenHeight", -1L)
                    if (screenWidth > 0L && screenHeight > 0L) {
                        val megapixels = screenWidth.toDouble() * screenHeight.toDouble() / 1_000_000.0
                        DetailLine("Resolution", "$screenWidth × $screenHeight px (" + String.format(Locale.US, "%.2f MP", megapixels) + ")")
                    }
                    val rawBytes = metrics.optLong("rawRgbaBytes", -1L)
                    val pngBytes = metrics.optLong("pngBytes", -1L)
                    if (rawBytes > 0L) DetailLine("Raw pixel data", formatBytes(rawBytes))
                    if (pngBytes > 0L) DetailLine("Encoded PNG", formatBytes(pngBytes))
                    if (metrics.has("screencapPixelFormat")) DetailLine("Pixel format", metrics.optString("screencapPixelFormat"))
                    if (rawBytes > 0L && pngBytes > 0L) {
                        DetailLine("Raw-to-PNG ratio", String.format(Locale.US, "%.3f:1", rawBytes.toDouble() / pngBytes))
                        val finalBytes = report.optLong("screenshotSizeBytes", -1L)
                        if (finalBytes >= pngBytes) DetailLine("Metadata/file overhead", formatBytes(finalBytes - pngBytes))
                    }
                }
            }
            HorizontalDivider(color = MaterialTheme.colorScheme.outline.copy(alpha = 0.3f))
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text("Raw report JSON", style = MaterialTheme.typography.titleMedium)
                Text(rawJson, style = MaterialTheme.typography.bodySmall.copy(fontFamily = FontFamily.Monospace),
                    color = MaterialTheme.colorScheme.onSurfaceVariant)
                TextButton(onClick = { onCopyText("Capture report JSON", rawJson) }) { Text("Copy JSON") }
            }
        }
    }
}

@Composable
private fun DetailLine(label: String, value: String) {
    Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.Top) {
        Text(label, Modifier.weight(0.42f), style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
        Text(value.ifBlank { "—" }, Modifier.weight(0.58f), style = MaterialTheme.typography.bodySmall)
    }
}

@Composable
private fun CategoriesDestination(state: MainScreenState, holder: MainScreenStateHolder, actions: MainScreenActions) {
    var editingId by rememberSaveable { mutableStateOf<String?>(null) }
    var showEditor by rememberSaveable { mutableStateOf(false) }
    var deleteTarget by remember { mutableStateOf<CaptureCategoryStore.Category?>(null) }
    var name by rememberSaveable { mutableStateOf("") }
    var path by rememberSaveable { mutableStateOf(CaptureCategoryStore.DEFAULT_DIRECTORY) }
    var editorError by remember { mutableStateOf("") }
    val activeCategory = state.categories.firstOrNull { it.id == state.activeCategoryId }

    Column(
        Modifier.fillMaxSize().verticalScroll(rememberScrollState())
            .padding(horizontal = 20.dp, vertical = 8.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        Surface(
            Modifier.fillMaxWidth(),
            color = MaterialTheme.colorScheme.surfaceVariant,
            shape = RoundedCornerShape(16.dp)
        ) {
            Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                Text("Choose where screenshots go", style = MaterialTheme.typography.titleMedium)
                Text(
                    "Categories are named absolute directory paths. New screenshots use the selected category; reports and logs stay in Pictures.",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Text(
                    "Active: " + (activeCategory?.name ?: "Default"),
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.primary
                )
            }
        }

        Row(verticalAlignment = Alignment.CenterVertically) {
            Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                Text("Categories", style = MaterialTheme.typography.titleMedium)
                Text(
                    "${state.categories.size} of ${CaptureCategoryStore.MAX_CATEGORIES} used",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            Button(
                onClick = {
                    editingId = null
                    name = ""
                    path = CaptureCategoryStore.DEFAULT_DIRECTORY
                    editorError = ""
                    showEditor = true
                },
                enabled = state.categories.size < CaptureCategoryStore.MAX_CATEGORIES
            ) { Text("Add category") }
        }

        Surface(
            Modifier.fillMaxWidth(),
            color = if (state.activeCategoryId.isEmpty()) MaterialTheme.colorScheme.secondaryContainer
                else MaterialTheme.colorScheme.surface,
            shape = RoundedCornerShape(14.dp)
        ) {
            CategoryRow(
                "Default",
                CaptureCategoryStore.DEFAULT_DIRECTORY,
                state.activeCategoryId.isEmpty(),
                { actions.onSelectCategory("") }
            )
        }

        if (state.categories.isEmpty()) {
            Surface(
                Modifier.fillMaxWidth(),
                color = MaterialTheme.colorScheme.surface,
                shape = RoundedCornerShape(14.dp)
            ) {
                Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text("No categories yet", style = MaterialTheme.typography.titleSmall)
                    Text("Add a category to save screenshots to another directory.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
            }
        } else {
            state.categories.forEach { category ->
                Surface(
                    Modifier.fillMaxWidth(),
                    color = if (category.id == state.activeCategoryId)
                        MaterialTheme.colorScheme.secondaryContainer else MaterialTheme.colorScheme.surface,
                    shape = RoundedCornerShape(14.dp)
                ) {
                    CategoryRow(
                        category.name,
                        category.path,
                        category.id == state.activeCategoryId,
                        { actions.onSelectCategory(category.id) },
                        onEdit = {
                            editingId = category.id
                            name = category.name
                            path = category.path
                            editorError = ""
                            showEditor = true
                        },
                        onDelete = { deleteTarget = category }
                    )
                }
            }
        }

        Text(
            "Deleting a category removes only its saved name and path. The directory and all files inside it are left untouched.",
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Spacer(Modifier.height(8.dp))
    }

    if (showEditor) {
        AlertDialog(
            onDismissRequest = { showEditor = false },
            title = { Text(if (editingId == null) "Create category" else "Edit category") },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    OutlinedTextField(
                        value = name,
                        onValueChange = { name = it },
                        label = { Text("Category name") },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth()
                    )
                    OutlinedTextField(
                        value = path,
                        onValueChange = { path = it },
                        label = { Text("Absolute directory path") },
                        placeholder = { Text("/storage/emulated/0/Pictures/My screenshots") },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth()
                    )
                    Text(
                        "Enter the path manually, starting with /. The app does not open a folder picker.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    if (editorError.isNotBlank()) {
                        Text(editorError, color = MaterialTheme.colorScheme.error,
                            style = MaterialTheme.typography.bodySmall)
                    }
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        val error = actions.onSaveCategory(editingId, name, path)
                        if (error == null) showEditor = false else editorError = error
                    },
                    enabled = name.isNotBlank() && path.trim().startsWith("/")
                ) { Text("Save category") }
            },
            dismissButton = { TextButton(onClick = { showEditor = false }) { Text("Cancel") } }
        )
    }

    deleteTarget?.let { category ->
        AlertDialog(
            onDismissRequest = { deleteTarget = null },
            title = { Text("Delete ${category.name}?") },
            text = {
                Text(
                    "This removes only the category entry. Nothing in this directory will be deleted or changed:\n\n${category.path}"
                )
            },
            confirmButton = {
                Button(
                    onClick = {
                        val error = actions.onDeleteCategory(category.id)
                        if (error == null) deleteTarget = null else holder.setNotice(error)
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.error)
                ) { Text("Delete category") }
            },
            dismissButton = { TextButton(onClick = { deleteTarget = null }) { Text("Cancel") } }
        )
    }
}

@Composable
private fun CategoryRow(
    name: String,
    path: String,
    active: Boolean,
    onUse: () -> Unit,
    onEdit: (() -> Unit)? = null,
    onDelete: (() -> Unit)? = null
) {
    Column(Modifier.fillMaxWidth().padding(horizontal = 14.dp, vertical = 10.dp)) {
        Row(
            Modifier.fillMaxWidth().clickable(enabled = !active, onClick = onUse),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(3.dp)) {
                Text(name, style = MaterialTheme.typography.bodyLarge, fontWeight = FontWeight.Medium)
                Text(
                    path,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
            }
            Text(
                if (active) "Active" else "Use",
                style = MaterialTheme.typography.labelLarge,
                color = if (active) MaterialTheme.colorScheme.primary
                    else MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
        if (onEdit != null && onDelete != null) {
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.End) {
                TextButton(onClick = onEdit) { Text("Edit") }
                TextButton(onClick = onDelete) { Text("Delete") }
            }
        }
    }
}

@Composable
private fun DiagnosticsDestination(state: MainScreenState, actions: MainScreenActions) {
    var showRawFile by rememberSaveable { mutableStateOf(false) }
    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(horizontal = 20.dp, vertical = 4.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
        SystemStatusPanel(state, actions)
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text("Runtime information", style = MaterialTheme.typography.titleMedium)
            DetailLine("Build", android.os.Build.DISPLAY.ifBlank { "Unavailable" })
            DetailLine("CPU cores", Runtime.getRuntime().availableProcessors().toString())
            val runtime = Runtime.getRuntime()
            DetailLine("App heap", formatBytes(runtime.totalMemory() - runtime.freeMemory()) + " used / " + formatBytes(runtime.maxMemory()) + " max")
        }
        HorizontalDivider(color = MaterialTheme.colorScheme.outline.copy(alpha = 0.35f))
        Row(verticalAlignment = Alignment.CenterVertically) {
            Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(3.dp)) {
                Text("Diagnostic event logging", style = MaterialTheme.typography.titleMedium)
                Text(
                    if (state.diagnosticsEnabled) "Recording app and service diagnostic events."
                    else "Paused. No new diagnostic events will be written until you turn this back on.",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            Switch(
                checked = state.diagnosticsEnabled,
                onCheckedChange = actions::onDiagnosticLoggingChanged,
                enabled = !state.diagnosticsEnabledLoading
            )
        }
        if (state.diagnosticsEnabledLoading) {
            Text("Updating diagnostic logging setting…", style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
        HorizontalDivider(color = MaterialTheme.colorScheme.outline.copy(alpha = 0.35f))
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text("Recent events", Modifier.weight(1f), style = MaterialTheme.typography.titleMedium)
            TextButton(onClick = actions::onRefreshDiagnostics) { Text(if (state.diagnosticsLoading) "Loading…" else "Refresh") }
        }
        Text(
            "All files access is only for the app-process fallback used to save or read reports and logs when the Shizuku UserService is unavailable or a remote storage operation fails. Screenshot files are written by the Shizuku UserService; this permission does not replace Shizuku for screenshots.",
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        if (!state.directStorageAccess && android.os.Build.VERSION.SDK_INT >= 30) {
            TextButton(onClick = actions::onRequestStorageAccess) { Text("Enable all-files access for report and diagnostics fallback") }
        }
        if (state.diagnosticsError.isNotBlank()) {
            Text(state.diagnosticsError, style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.error)
        }
        if (state.diagnosticEvents.isEmpty()) {
            Text(if (state.diagnosticsLoading) "Loading diagnostic events…"
                else "No diagnostic events recorded.", style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant)
        } else {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                state.diagnosticEvents.forEach { event -> DiagnosticEventCard(event, actions::onCopyText) }
            }
        }
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            TextButton(onClick = {
                showRawFile = true
                actions.onLoadRawDiagnostics()
            }, enabled = !state.diagnosticsRawFileLoading) {
                Text(if (state.diagnosticsRawFileLoading) "Loading raw file…" else "View raw NDJSON file")
            }
            if (state.diagnosticsRawJson.isNotBlank()) {
                TextButton(onClick = { actions.onCopyText("Diagnostic events JSON", state.diagnosticsRawJson) }) {
                    Text("Copy event data")
                }
            }
        }
        if (showRawFile) {
            AlertDialog(
                onDismissRequest = { showRawFile = false },
                title = { Text("Raw diagnostic-events.ndjson") },
                text = {
                    if (state.diagnosticsRawFileLoading) {
                        Text("Reading the raw file…")
                    } else if (state.diagnosticsRawFileError.isNotBlank()) {
                        Text(state.diagnosticsRawFileError, color = MaterialTheme.colorScheme.error)
                    } else if (state.diagnosticsRawFile.isEmpty()) {
                        Text("The diagnostic file is empty or has not been created yet.")
                    } else {
                        SelectionContainer {
                            Text(state.diagnosticsRawFile,
                                Modifier.fillMaxWidth().heightIn(max = 440.dp).verticalScroll(rememberScrollState()),
                                style = MaterialTheme.typography.bodySmall.copy(fontFamily = FontFamily.Monospace))
                        }
                    }
                },
                confirmButton = {
                    TextButton(
                        enabled = !state.diagnosticsRawFileLoading && state.diagnosticsRawFile.isNotEmpty(),
                        onClick = {
                            actions.onCopyText("Raw diagnostic-events.ndjson", state.diagnosticsRawFile)
                        }
                    ) { Text("Copy full file") }
                },
                dismissButton = { TextButton(onClick = { showRawFile = false }) { Text("Close") } }
            )
        }
        HorizontalDivider(color = MaterialTheme.colorScheme.outline.copy(alpha = 0.35f))
        Row(verticalAlignment = Alignment.CenterVertically) {
            Column(Modifier.weight(1f)) {
                Text("Native metadata checks", style = MaterialTheme.typography.bodyMedium)
                Text("Run a local check of the native capture components.", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
            Button(onClick = actions::onRunNativeTests) { Text("Run") }
        }
        TextButton(onClick = actions::onExportLogs) { Text("Export logs") }
    }
}

@Composable
private fun DiagnosticEventCard(
    event: DiagnosticEventUiModel,
    onCopyText: (String, String) -> Unit
) {
    val severityColor = when (event.severity) {
        "ERROR" -> MaterialTheme.colorScheme.error
        "WARNING" -> Color(0xFFE0A12B)
        else -> Color(0xFF42A5F5)
    }
    var showRawLine by rememberSaveable(event.id) { mutableStateOf(false) }
    Surface(
        Modifier.fillMaxWidth(),
        color = severityColor.copy(alpha = 0.075f),
        shape = RoundedCornerShape(10.dp)
    ) {
        Column(Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Surface(color = severityColor.copy(alpha = 0.16f), shape = RoundedCornerShape(5.dp)) {
                    Text(event.severity, Modifier.padding(horizontal = 7.dp, vertical = 3.dp),
                        style = MaterialTheme.typography.labelSmall,
                        color = severityColor, fontWeight = FontWeight.Bold)
                }
                Text(" · " + event.category, style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant)
                Spacer(Modifier.weight(1f))
                Text(
                    if (event.timestampMillis > 0L)
                        DateFormat.format("MMM d · h:mm:ss a", event.timestampMillis).toString()
                    else "Time unavailable",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            Text(event.title, style = MaterialTheme.typography.titleSmall)
            Text(event.description, style = MaterialTheme.typography.bodySmall)
            Text(event.event, style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant)
            event.details.take(8).forEach { (key, value) ->
                DetailLine(key.replace('_', ' '), value)
            }
            if (event.details.size > 8) {
                Text("${event.details.size - 8} additional detail fields are available in the raw event JSON.",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                TextButton(onClick = { showRawLine = true }) { Text("View raw event line") }
                TextButton(onClick = { onCopyText("Raw diagnostic event", event.rawJson) }) { Text("Copy raw line") }
            }
            if (showRawLine) {
                AlertDialog(
                    onDismissRequest = { showRawLine = false },
                    title = { Text("Raw event JSON") },
                    text = {
                        SelectionContainer {
                            Text(event.rawJson,
                                Modifier.fillMaxWidth().heightIn(max = 360.dp).verticalScroll(rememberScrollState()),
                                style = MaterialTheme.typography.bodySmall.copy(fontFamily = FontFamily.Monospace))
                        }
                    },
                    confirmButton = {
                        TextButton(onClick = {
                            onCopyText("Raw diagnostic event", event.rawJson)
                        }) { Text("Copy") }
                    },
                    dismissButton = { TextButton(onClick = { showRawLine = false }) { Text("Close") } }
                )
            }
        }
    }
}

@Composable
private fun SystemStatusPanel(state: MainScreenState, actions: MainScreenActions) {
    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        Text("System status", style = MaterialTheme.typography.titleMedium)
        StatusRow("Shizuku service", state.shizukuAvailable,
            if (state.userServiceConnectionState == "CHECKING") "Checking…" else if (state.shizukuAvailable) "Running" else "Not running")
        StatusRow("App authorization", state.shizukuPermissionGranted,
            if (state.userServiceConnectionState == "CHECKING") "Checking…" else if (state.shizukuPermissionGranted) "Granted" else "Required")
        StatusRow("Floating control", state.overlayPermissionGranted, if (state.overlayPermissionGranted) "Allowed" else "Permission needed")
        StatusRow("Report storage", state.userServiceConnected || state.directStorageAccess,
            if (state.userServiceConnected) "Shizuku UserService"
            else if (state.directStorageAccess) "App fallback available"
            else "Unavailable")
        StatusRow("Capture connection", state.userServiceConnected, state.userServiceConnectionMessage)
        if (state.userServiceConnectionError.isNotBlank()) {
            Text(state.userServiceConnectionError, style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.error)
        }
        if (state.shizukuAvailable && state.shizukuPermissionGranted && !state.userServiceConnected
            && state.userServiceConnectionState != "CONNECTING"
            && state.userServiceConnectionState != "RECONNECTING") {
            TextButton(onClick = actions::onRetryUserServiceConnection) { Text("Retry screenshot connection") }
        }
        if (state.shizukuAvailable && !state.shizukuPermissionGranted) TextButton(onClick = actions::onRequestShizukuPermission) { Text("Authorize Shizuku") }
    }
}

@Composable
private fun StatusRow(label: String, good: Boolean, value: String) {
    Row(Modifier.fillMaxWidth().padding(vertical = 3.dp), verticalAlignment = Alignment.CenterVertically) {
        Text(label, Modifier.weight(1f), style = MaterialTheme.typography.bodyMedium)
        Text(value, style = MaterialTheme.typography.bodySmall, color = if (good) Color(0xFF81C995) else MaterialTheme.colorScheme.onSurfaceVariant)
    }
}

@Composable
private fun EmptyState(title: String, description: String) {
    Box(Modifier.fillMaxSize().padding(24.dp), contentAlignment = Alignment.Center) {
        Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(6.dp)) {
            Text(title, style = MaterialTheme.typography.titleMedium)
            Text(description, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
    }
}

private fun reportDate(report: JSONObject): String {
    val millis = if (report.has("createdAtMillis") && !report.isNull("createdAtMillis")) report.optLong("createdAtMillis", 0L) else 0L
    return if (millis <= 0L) "Date unavailable" else DateFormat.format("MMM d, yyyy · h:mm a", millis).toString()
}
