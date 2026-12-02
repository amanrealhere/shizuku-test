package com.aman.shizukutest

import android.text.format.DateFormat
import androidx.compose.foundation.background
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
import androidx.compose.material3.VerticalDivider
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
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.json.JSONObject
import java.util.Locale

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

private data class MainDestination(val id: String, val label: String)

private val mainDestinations = listOf(
    MainDestination("capture", "Capture"),
    MainDestination("history", "History"),
    MainDestination("categories", "Folders"),
    MainDestination("diagnostics", "System")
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
        containerColor = MaterialTheme.colorScheme.background,
        bottomBar = {
            if (!tablet) {
                NavigationBar(containerColor = MaterialTheme.colorScheme.background) {
                    mainDestinations.forEach { item ->
                        NavigationBarItem(
                            selected = destination == item.id,
                            onClick = { destination = item.id },
                            icon = {},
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
                    containerColor = MaterialTheme.colorScheme.background,
                    windowInsets = WindowInsets(0, 0, 0, 0)
                ) {
                    mainDestinations.forEach { item ->
                        NavigationRailItem(
                            selected = destination == item.id,
                            onClick = { destination = item.id },
                            icon = {},
                            label = { Text(item.label) },
                            alwaysShowLabel = true
                        )
                    }
                }
                VerticalDivider(
                    modifier = Modifier.fillMaxHeight().width(1.dp),
                    color = MaterialTheme.colorScheme.outline.copy(alpha = 0.22f)
                )
            }
            Column(Modifier.weight(1f).fillMaxSize()) {
                MainTopBar(destination)
                if (state.notice.isNotBlank()) {
                    Surface(
                        modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 4.dp),
                        color = MaterialTheme.colorScheme.secondaryContainer,
                        contentColor = MaterialTheme.colorScheme.onSecondaryContainer,
                        shape = RoundedCornerShape(8.dp)
                    ) {
                        Row(
                            Modifier.padding(start = 12.dp, end = 4.dp, top = 4.dp, bottom = 4.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                state.notice,
                                Modifier.weight(1f),
                                style = MaterialTheme.typography.bodySmall
                            )
                            TextButton(onClick = holder::clearNotice) { Text("Dismiss") }
                        }
                    }
                }
                when (destination) {
                    "capture" -> CaptureDestination(
                        state, actions,
                        openCategories = { destination = "categories" },
                        openLatestReport = { reportId ->
                            selectedReportId = reportId
                            destination = "history"
                        }
                    )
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
        "categories" -> "Folders"
        else -> "System"
    }
    Row(
        Modifier.fillMaxWidth().padding(horizontal = 18.dp, vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            title,
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.SemiBold
        )
    }
}

@Composable
private fun CaptureDestination(
    state: ScreenshotMainUiState,
    actions: ScreenshotMainActions,
    openCategories: () -> Unit,
    openLatestReport: (String) -> Unit
) {
    val latestReport = state.reports.firstOrNull()
    Column(
        Modifier.fillMaxSize().verticalScroll(rememberScrollState())
            .padding(horizontal = 18.dp, vertical = 8.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        if (!state.shizukuAvailable || !state.shizukuPermissionGranted || !state.overlayPermissionGranted) {
            SetupNotice(state, actions)
        }
        CaptureActionPanel(state, actions, Modifier.fillMaxWidth())
        Row(
            Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            CompactStatus(
                "Shizuku",
                state.shizukuAvailable && state.shizukuPermissionGranted,
                if (!state.shizukuAvailable) "Offline"
                else if (state.shizukuPermissionGranted) "Ready" else "Permission needed"
            )
            CompactStatus(
                "Floating control",
                state.overlayPermissionGranted,
                if (state.overlayPermissionGranted) "Allowed" else "Not allowed"
            )
        }
        HorizontalDivider(color = MaterialTheme.colorScheme.outline.copy(alpha = 0.35f))
        CaptureSettingsPanel(state, actions, openCategories, Modifier.fillMaxWidth())
        HorizontalDivider(color = MaterialTheme.colorScheme.outline.copy(alpha = 0.35f))
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    "Latest report",
                    Modifier.weight(1f),
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Medium
                )
                if (state.reports.isNotEmpty()) {
                    TextButton(onClick = { openLatestReport("") }) { Text("View all") }
                }
            }
            if (latestReport == null) {
                Text(
                    if (state.reportsLoading) "Loading reports…" else "No captures yet.",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            } else {
                OutlinedCard(
                    onClick = { openLatestReport(latestReport.optString("captureId")) },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(8.dp),
                    colors = CardDefaults.outlinedCardColors(
                        containerColor = MaterialTheme.colorScheme.surface
                    )
                ) {
                    Column(
                        Modifier.fillMaxWidth().padding(12.dp),
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            StatusPill(
                                latestReport.optString("status", "UNKNOWN"),
                                latestReport.optString("status") == "SUCCESS"
                            )
                            Spacer(Modifier.weight(1f))
                            Text(
                                reportDate(latestReport),
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        Text(
                            latestReport.optString("categoryName", "Uncategorized"),
                            style = MaterialTheme.typography.bodyLarge,
                            fontWeight = FontWeight.Medium
                        )
                        val savedPath = latestReport.optString("screenshotPath", "")
                        val savedName = if (savedPath.isBlank() || savedPath == "null") {
                            "No image file"
                        } else {
                            savedPath.substringAfterLast('/')
                        }
                        Text(
                            latestReport.optString("source", "Unknown") + " · " + savedName,
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }
            }
        }
        if (state.captureMessage != "Ready to capture" || state.captureInProgress) {
            Text(
                state.captureMessage,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
        Spacer(Modifier.height(8.dp))
    }
}

@Composable
private fun SetupNotice(state: ScreenshotMainUiState, actions: ScreenshotMainActions) {
    val message = when {
        !state.shizukuAvailable -> "Start Shizuku before capturing."
        !state.shizukuPermissionGranted -> "Grant Screenshot permission in Shizuku."
        !state.overlayPermissionGranted -> "Allow display-over-other-apps for the floating control."
        else -> ""
    }
    Card(
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.errorContainer),
        shape = RoundedCornerShape(8.dp)
    ) {
        Column(
            Modifier.fillMaxWidth().padding(12.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Text(
                message,
                color = MaterialTheme.colorScheme.onErrorContainer,
                style = MaterialTheme.typography.bodyMedium
            )
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                if (state.shizukuAvailable && !state.shizukuPermissionGranted) {
                    Button(onClick = actions::onRequestShizukuPermission) {
                        Text("Authorize")
                    }
                }
                if (!state.overlayPermissionGranted) {
                    OutlinedButton(onClick = actions::onRequestOverlayPermission) {
                        Text("Overlay access")
                    }
                }
            }
        }
    }
}

@Composable
private fun CaptureActionPanel(
    state: ScreenshotMainUiState,
    actions: ScreenshotMainActions,
    modifier: Modifier = Modifier
) {
    Column(modifier, verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Text(
            "Take a screenshot",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Medium
        )
        Text(
            "Save the current screen as a full-resolution PNG.",
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Button(
            onClick = actions::onCapture,
            enabled = !state.captureInProgress &&
                state.shizukuAvailable && state.shizukuPermissionGranted,
            modifier = Modifier.fillMaxWidth().height(48.dp),
            shape = RoundedCornerShape(8.dp)
        ) {
            Text(if (state.captureInProgress) "Capturing…" else "Capture")
        }
    }
}

@Composable
private fun CaptureSettingsPanel(
    state: ScreenshotMainUiState,
    actions: ScreenshotMainActions,
    openCategories: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(8.dp),
        color = MaterialTheme.colorScheme.surface
    ) {
        Column(
            Modifier.fillMaxWidth().padding(12.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(
                "Save settings",
                style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.Medium
            )
            Row(verticalAlignment = Alignment.CenterVertically) {
                Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                    Text(
                        state.categories.firstOrNull { it.id == state.activeCategoryId }?.name ?: "Default",
                        style = MaterialTheme.typography.bodyMedium
                    )
                    Text(
                        state.categories.firstOrNull { it.id == state.activeCategoryId }?.path
                            ?: CaptureCategoryStore.DEFAULT_DIRECTORY,
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
                TextButton(onClick = openCategories) { Text("Change") }
            }
            HorizontalDivider(color = MaterialTheme.colorScheme.outline.copy(alpha = 0.3f))
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text("PNG compression", Modifier.weight(1f), style = MaterialTheme.typography.bodySmall)
                Text(
                    state.compressionLevel.toString(),
                    color = MaterialTheme.colorScheme.onSurface,
                    style = MaterialTheme.typography.bodyMedium,
                    fontWeight = FontWeight.Medium
                )
            }
            Slider(
                value = state.compressionLevel.toFloat(),
                onValueChange = { actions.onCompressionChanged(it.toInt()) },
                valueRange = 0f..9f,
                steps = 8
            )
            Text(
                "Lower is faster; higher may reduce file size.",
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
private fun CompactStatus(label: String, good: Boolean, value: String) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Surface(
            modifier = Modifier.size(7.dp),
            shape = CircleShape,
            color = if (good) Color(0xFF58B78A) else MaterialTheme.colorScheme.error
        ) {}
        Text(
            label + ": " + value,
            Modifier.padding(start = 7.dp),
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

@Composable
private fun StatusPill(text: String, active: Boolean) {
    val isError = text == "FAILED" || text == "INTERRUPTED" || text == "NOT READY"
    val isPositive = active || text == "SUCCESS" || text == "READY" || text == "IN USE"
    val dotColor = when {
        isError -> MaterialTheme.colorScheme.error
        isPositive -> Color(0xFF8EBA9A)
        else -> MaterialTheme.colorScheme.onSurfaceVariant
    }
    val label = text.lowercase(Locale.ROOT).replaceFirstChar { it.titlecase(Locale.ROOT) }
    Row(verticalAlignment = Alignment.CenterVertically) {
        Surface(
            modifier = Modifier.size(6.dp),
            shape = CircleShape,
            color = dotColor
        ) {}
        Text(
            label,
            Modifier.padding(start = 6.dp),
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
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
                it.optString("status"),
                it.optString("source"),
                it.optString("categoryName"),
                it.optString("screenshotPath"),
                it.optString("reportText")
            ).any { value -> value.lowercase(Locale.ROOT).contains(query) }
        }
    }
    BoxWithConstraints(Modifier.fillMaxSize()) {
        val split = maxWidth >= 960.dp
        if (split) {
            Row(
                Modifier.fillMaxSize().padding(horizontal = 16.dp, vertical = 6.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                HistoryList(
                    state, filtered, selectedReportId, onSelectReport, search, onSearch,
                    onRefresh, onExport, onExportLogs, onCopyText,
                    Modifier.width(340.dp).fillMaxHeight()
                )
                val selected = filtered.firstOrNull { it.optString("captureId") == selectedReportId }
                ReportDetailPane(selected, Modifier.weight(1f).fillMaxHeight(), onCopyText)
            }
        } else {
            val selected = filtered.firstOrNull { it.optString("captureId") == selectedReportId }
            if (selected != null) {
                Column(Modifier.fillMaxSize().padding(horizontal = 16.dp, vertical = 4.dp)) {
                    TextButton(onClick = { onSelectReport("") }) { Text("← Reports") }
                    ReportDetailPane(selected, Modifier.weight(1f).fillMaxWidth(), onCopyText)
                }
            } else {
                HistoryList(
                    state, filtered, selectedReportId, onSelectReport, search, onSearch,
                    onRefresh, onExport, onExportLogs, onCopyText,
                    Modifier.fillMaxSize().padding(horizontal = 16.dp, vertical = 6.dp)
                )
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
    Column(modifier, verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Column(Modifier.weight(1f)) {
                Text(
                    state.reports.size.toString() + " reports",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold
                )
                Text(
                    "Capture results and timing",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            TextButton(onClick = onRefresh) {
                Text(if (state.reportsLoading) "Loading…" else "Refresh")
            }
        }
        Row(verticalAlignment = Alignment.CenterVertically) {
            TextButton(onClick = onExport) { Text("Export reports") }
            TextButton(onClick = onExportLogs) { Text("Export logs") }
        }
        val successCount = state.reports.count { it.optString("status") == "SUCCESS" }
        val failedCount = state.reports.count { it.optString("status") == "FAILED" }
        val interruptedCount = state.reports.count { it.optString("status") == "INTERRUPTED" }
        Text(
            "✓ " + successCount + "   ·   " + failedCount + " failed   ·   " +
                interruptedCount + " interrupted",
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        OutlinedTextField(
            value = search,
            onValueChange = onSearch,
            modifier = Modifier.fillMaxWidth(),
            singleLine = true,
            label = { Text("Search reports") },
            shape = RoundedCornerShape(8.dp)
        )
        if (reports.isEmpty()) {
            EmptyState(
                if (state.reportsLoading) "Loading reports" else "No matching reports",
                if (state.reports.isEmpty()) "Capture a screen and its report will appear here."
                else "Try another search term."
            )
        } else {
            LazyColumn(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                items(reports, key = { it.optString("captureId") }) { report ->
                    val id = report.optString("captureId")
                    ReportRow(report, selectedId == id) { onSelect(id) }
                }
            }
        }
    }
}

@Composable
private fun ReportRow(report: JSONObject, selected: Boolean, onClick: () -> Unit) {
    val status = report.optString("status", "UNKNOWN")
    OutlinedCard(
        onClick = onClick,
        shape = RoundedCornerShape(8.dp),
        colors = CardDefaults.outlinedCardColors(
            containerColor = if (selected) MaterialTheme.colorScheme.secondaryContainer
            else MaterialTheme.colorScheme.surface
        )
    ) {
        Row(
            Modifier.fillMaxWidth().padding(horizontal = 12.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            StatusPill(status, status == "SUCCESS")
            Column(
                Modifier.weight(1f).padding(start = 10.dp),
                verticalArrangement = Arrangement.spacedBy(2.dp)
            ) {
                Text(
                    report.optString("categoryName", "Uncategorized"),
                    fontWeight = FontWeight.SemiBold,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    report.optString("source", "Unknown") + " · " + reportDate(report),
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
            Text("›", style = MaterialTheme.typography.titleLarge, color = MaterialTheme.colorScheme.onSurfaceVariant)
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
        EmptyState("Select a report", "Choose a capture to inspect its result and timing.")
        return
    }
    Column(
        modifier.verticalScroll(rememberScrollState()).padding(6.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            StatusPill(report.optString("status", "UNKNOWN"), report.optString("status") == "SUCCESS")
            Spacer(Modifier.width(8.dp))
            Text(reportDate(report), style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
        Text(
            report.optString("categoryName", "Uncategorized"),
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.SemiBold
        )
        Text(
            report.optString("source", "Unknown"),
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Surface(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(8.dp),
            color = MaterialTheme.colorScheme.surface
        ) {
            Column(Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text("Capture details", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.SemiBold)
                DetailLine("Saved file", report.optString("screenshotPath", "Unavailable"))
                DetailLine("Save location", report.optString("categoryPath", ""))
                DetailLine("Compression", report.optString("compressionLevel", "—"))
                DetailLine("Capture ID", report.optString("captureId", ""))
            }
        }
        val metrics = report.optJSONObject("metrics")
        if (metrics != null) {
            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(8.dp),
                color = MaterialTheme.colorScheme.surface
            ) {
                Column(Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("Performance", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.SemiBold)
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
        Surface(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(8.dp),
            color = MaterialTheme.colorScheme.surface
        ) {
            Column(Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text("Full report", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.SemiBold)
                Text(
                    report.optString("reportText", "Report text unavailable."),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
        TextButton(onClick = {
            onCopyText("Capture report", report.optString("reportText", ""))
        }) { Text("Copy full report") }
    }
}

@Composable
private fun DetailLine(label: String, value: String) {
    Column(verticalArrangement = Arrangement.spacedBy(1.dp)) {
        Text(label, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
        Text(value.ifBlank { "—" }, style = MaterialTheme.typography.bodySmall)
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

    Column(
        Modifier.fillMaxSize().verticalScroll(rememberScrollState())
            .padding(horizontal = 16.dp, vertical = 6.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Surface(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(8.dp),
            color = MaterialTheme.colorScheme.surface
        ) {
            Column(Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(3.dp)) {
                Text("CURRENT SAVE LOCATION", style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold)
                Text(
                    state.categories.firstOrNull { it.id == state.activeCategoryId }?.name ?: "Default",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold
                )
                Text(
                    state.categories.firstOrNull { it.id == state.activeCategoryId }?.path
                        ?: CaptureCategoryStore.DEFAULT_DIRECTORY,
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
        Row(verticalAlignment = Alignment.CenterVertically) {
            Column(Modifier.weight(1f)) {
                Text("Folders", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
                Text(
                    state.categories.size.toString() + " custom · max " + CaptureCategoryStore.MAX_CATEGORIES,
                    style = MaterialTheme.typography.labelSmall,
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
            ) { Text("Add folder") }
        }
        CategoryRow(
            name = "Default",
            path = CaptureCategoryStore.DEFAULT_DIRECTORY,
            active = state.activeCategoryId.isEmpty(),
            onUse = { actions.onSelectCategory("") }
        )
        state.categories.forEach { category ->
            CategoryRow(
                name = category.name,
                path = category.path,
                active = category.id == state.activeCategoryId,
                onUse = { actions.onSelectCategory(category.id) },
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
        Text(
            "Changing or deleting a folder entry never moves or deletes existing screenshots.",
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }

    if (showEditor) {
        AlertDialog(
            onDismissRequest = { showEditor = false },
            title = { Text(if (editingId == null) "Add folder" else "Edit folder") },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedTextField(
                        name, { name = it },
                        label = { Text("Name") },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth()
                    )
                    OutlinedTextField(
                        path, { path = it },
                        label = { Text("Absolute folder path") },
                        modifier = Modifier.fillMaxWidth(),
                        minLines = 2
                    )
                    OutlinedButton(onClick = actions::onBrowseFolder, modifier = Modifier.fillMaxWidth()) {
                        Text("Browse folders")
                    }
                    if (editorError.isNotBlank()) {
                        Text(editorError, color = MaterialTheme.colorScheme.error)
                    }
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        val error = actions.onSaveCategory(editingId, name, path)
                        if (error == null) showEditor = false else editorError = error
                    },
                    enabled = name.isNotBlank() && path.startsWith("/")
                ) { Text("Save") }
            },
            dismissButton = { TextButton(onClick = { showEditor = false }) { Text("Cancel") } }
        )
    }

    deleteTarget?.let { category ->
        AlertDialog(
            onDismissRequest = { deleteTarget = null },
            title = { Text("Delete " + category.name + "?") },
            text = {
                Text(
                    "This removes only the saved folder entry. Screenshots already in " +
                        category.path + " remain untouched."
                )
            },
            confirmButton = {
                Button(
                    onClick = {
                        val error = actions.onDeleteCategory(category.id)
                        if (error == null) deleteTarget = null else holder.setNotice(error)
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.error)
                ) { Text("Delete") }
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
    Card(
        shape = RoundedCornerShape(8.dp),
        colors = CardDefaults.cardColors(
            containerColor = if (active) MaterialTheme.colorScheme.secondaryContainer
            else MaterialTheme.colorScheme.surface
        )
    ) {
        Column(Modifier.fillMaxWidth().padding(horizontal = 12.dp, vertical = 9.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                    Text(
                        name,
                        style = MaterialTheme.typography.bodyLarge,
                        fontWeight = FontWeight.SemiBold,
                        color = if (active) MaterialTheme.colorScheme.onSecondaryContainer
                        else MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        path,
                        style = MaterialTheme.typography.labelSmall,
                        color = if (active) MaterialTheme.colorScheme.onSecondaryContainer.copy(alpha = 0.8f)
                        else MaterialTheme.colorScheme.onSurfaceVariant,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis
                    )
                }
                if (active) {
                    StatusPill("IN USE", true)
                } else {
                    TextButton(onClick = onUse) { Text("Use") }
                }
            }
            if (onEdit != null && onDelete != null) {
                HorizontalDivider(
                    modifier = Modifier.padding(top = 4.dp),
                    color = MaterialTheme.colorScheme.outline.copy(alpha = 0.2f)
                )
                Row(
                    Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.End
                ) {
                    TextButton(onClick = onEdit) { Text("Edit") }
                    TextButton(onClick = onDelete) { Text("Delete") }
                }
            }
        }
    }
}

@Composable
private fun DiagnosticsDestination(state: ScreenshotMainUiState, actions: ScreenshotMainActions) {
    Column(
        Modifier.fillMaxSize().verticalScroll(rememberScrollState())
            .padding(horizontal = 16.dp, vertical = 6.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        SystemStatusPanel(state, actions)
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text("Diagnostics", Modifier.weight(1f), style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold)
            TextButton(onClick = actions::onRefreshDiagnostics) {
                Text(if (state.diagnosticsLoading) "Loading…" else "Refresh")
            }
            TextButton(onClick = actions::onExportLogs) { Text("Export logs") }
        }
        if (!state.directStorageAccess && !state.shizukuPermissionGranted && android.os.Build.VERSION.SDK_INT >= 30) {
            OutlinedButton(onClick = actions::onRequestStorageAccess) {
                Text("Allow optional report fallback access")
            }
        }
        Surface(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(8.dp),
            color = MaterialTheme.colorScheme.surface
        ) {
            Column(Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text("Recent events", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.SemiBold)
                Text(
                    state.diagnosticsText.ifBlank { "No diagnostic events loaded yet." },
                    style = MaterialTheme.typography.bodySmall.copy(
                        fontFamily = FontFamily.Monospace,
                        lineHeight = 17.sp
                    ),
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                if (state.diagnosticsText.isNotBlank()) {
                    TextButton(onClick = {
                        actions.onCopyText("Diagnostic events", state.diagnosticsText)
                    }) { Text("Copy events") }
                }
            }
        }
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(
                "Native metadata checks",
                Modifier.weight(1f),
                style = MaterialTheme.typography.bodyMedium
            )
            TextButton(onClick = actions::onRunNativeTests) { Text("Run") }
        }
    }
}

@Composable
private fun SystemStatusPanel(state: ScreenshotMainUiState, actions: ScreenshotMainActions) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(8.dp),
        color = MaterialTheme.colorScheme.surface
    ) {
        Column(Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text("System status", Modifier.weight(1f), style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold)
                Text("Auto-refresh on resume", style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
            StatusRow("Shizuku service", state.shizukuAvailable,
                if (state.shizukuAvailable) "Running" else "Not running")
            StatusRow("App authorization", state.shizukuPermissionGranted,
                if (state.shizukuPermissionGranted) "Granted" else "Required")
            StatusRow("Floating control", state.overlayPermissionGranted,
                if (state.overlayPermissionGranted) "Allowed" else "Permission needed")
            StatusRow("Report fallback", state.directStorageAccess || state.shizukuPermissionGranted,
                if (state.directStorageAccess) "Available"
                else if (state.shizukuPermissionGranted) "Not needed" else "Not available")
            StatusRow("Capture connection", state.userServiceConnected,
                if (state.userServiceConnected) "Connected" else "Connects when needed")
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
            modifier = Modifier.size(7.dp),
            shape = CircleShape,
            color = if (good) Color(0xFF58B78A) else MaterialTheme.colorScheme.error
        ) {}
        Text(label, Modifier.weight(1f).padding(start = 10.dp), style = MaterialTheme.typography.bodySmall)
        Text(value, color = MaterialTheme.colorScheme.onSurfaceVariant, style = MaterialTheme.typography.labelSmall)
    }
}

@Composable
private fun EmptyState(title: String, description: String) {
    Box(Modifier.fillMaxSize().padding(20.dp), contentAlignment = Alignment.Center) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Text(title, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
            Text(
                description,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

private fun reportDate(report: JSONObject): String {
    val millis = report.optLong("createdAtMillis", 0L)
    return if (millis <= 0L) "Date unknown"
    else DateFormat.format("MMM d, yyyy · h:mm a", millis).toString()
}
