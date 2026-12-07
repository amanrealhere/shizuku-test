package com.aman.shizukutest

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.selected
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp

/**
 * Presentation-only content for the expanded assistant panel.
 * Window ownership, timer execution and category persistence stay outside this UI.
 */
@Composable
internal fun AssistantMenuContent(
    timerRunning: Boolean,
    remainingSeconds: Int,
    categories: List<CaptureCategoryStore.Category>,
    activeCategoryId: String,
    maxWidthDp: Float,
    maxHeightDp: Float,
    onTimerAction: (Int) -> Unit,
    onCaptureNow: () -> Unit,
    onCategorySelected: (String) -> Unit,
    onDismiss: () -> Unit
) {
    var selectedSeconds by remember { mutableStateOf("5") }
    var selectedSection by remember { mutableStateOf(AssistantMenuSection.CAPTURE) }
    var currentCategoryId by remember(activeCategoryId) { mutableStateOf(activeCategoryId) }

    val seconds = selectedSeconds.toIntOrNull()
    val validSeconds = seconds != null && seconds in 1..999
    val activeCategory = categories.firstOrNull { it.id == currentCategoryId }
    val desiredWidth = minOf(348f, maxWidthDp).coerceAtLeast(240f).dp

    Surface(
        modifier = Modifier.width(desiredWidth),
        shape = RoundedCornerShape(24.dp),
        color = MaterialTheme.colorScheme.surface,
        contentColor = MaterialTheme.colorScheme.onSurface,
        shadowElevation = 20.dp,
        tonalElevation = 2.dp,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.42f))
    ) {
        Column(
            Modifier
                .heightIn(max = maxHeightDp.dp)
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            AssistantMenuHeader(onDismiss)
            AssistantMenuSectionPicker(selectedSection) { selectedSection = it }
            HorizontalDivider(color = MaterialTheme.colorScheme.outline.copy(alpha = 0.32f))

            when (selectedSection) {
                AssistantMenuSection.CAPTURE -> CaptureSection(
                    activeCategoryName = activeCategory?.name ?: "Default",
                    activeCategoryPath = activeCategory?.path ?: CaptureCategoryStore.DEFAULT_DIRECTORY,
                    timerRunning = timerRunning,
                    remainingSeconds = remainingSeconds,
                    onCaptureNow = onCaptureNow,
                    onOpenCategories = { selectedSection = AssistantMenuSection.CATEGORIES },
                    onTimerAction = onTimerAction,
                    onOpenTimer = { selectedSection = AssistantMenuSection.TIMER }
                )
                AssistantMenuSection.TIMER -> TimerSection(
                    timerRunning = timerRunning,
                    remainingSeconds = remainingSeconds,
                    selectedSeconds = selectedSeconds,
                    validSeconds = validSeconds,
                    onSecondsChanged = { selectedSeconds = it.filter(Char::isDigit).take(3) },
                    onTimerAction = onTimerAction
                )
                AssistantMenuSection.CATEGORIES -> CategoriesSection(
                    categories = categories,
                    activeCategoryId = currentCategoryId,
                    onCategorySelected = {
                        currentCategoryId = it
                        onCategorySelected(it)
                    }
                )
            }
        }
    }
}

private enum class AssistantMenuSection(val label: String) {
    CAPTURE("Capture"), TIMER("Timer"), CATEGORIES("Save to")
}

@Composable
private fun AssistantMenuHeader(onDismiss: () -> Unit) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(2.dp)) {
            Text("Quick controls", style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.SemiBold)
            Text("Screenshot", style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
        TextButton(onClick = onDismiss) { Text("Close") }
    }
}

@Composable
private fun AssistantMenuSectionPicker(
    selected: AssistantMenuSection,
    onSelected: (AssistantMenuSection) -> Unit
) {
    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(6.dp)) {
        AssistantMenuSection.values().forEach { section ->
            val isSelected = selected == section
            Surface(
                modifier = Modifier.weight(1f).heightIn(min = 44.dp)
                    .selectable(selected = isSelected, role = Role.Tab, onClick = { onSelected(section) })
                    .semantics { this.selected = isSelected },
                shape = RoundedCornerShape(12.dp),
                color = if (isSelected) MaterialTheme.colorScheme.secondaryContainer
                    else MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.52f),
                contentColor = if (isSelected) MaterialTheme.colorScheme.onSecondaryContainer
                    else MaterialTheme.colorScheme.onSurfaceVariant
            ) {
                Box(Modifier.fillMaxWidth().padding(horizontal = 6.dp, vertical = 11.dp),
                    contentAlignment = Alignment.Center) {
                    Text(section.label, style = MaterialTheme.typography.labelLarge,
                        fontWeight = if (isSelected) FontWeight.SemiBold else FontWeight.Medium,
                        maxLines = 1)
                }
            }
        }
    }
}

@Composable
private fun CaptureSection(
    activeCategoryName: String,
    activeCategoryPath: String,
    timerRunning: Boolean,
    remainingSeconds: Int,
    onCaptureNow: () -> Unit,
    onOpenCategories: () -> Unit,
    onTimerAction: (Int) -> Unit,
    onOpenTimer: () -> Unit
) {
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Button(onClick = onCaptureNow, modifier = Modifier.fillMaxWidth().heightIn(min = 54.dp),
            shape = RoundedCornerShape(14.dp)) {
            Text("Capture screenshot", fontWeight = FontWeight.SemiBold)
        }
        Surface(
            modifier = Modifier.fillMaxWidth().clickable(onClick = onOpenCategories),
            shape = RoundedCornerShape(14.dp),
            color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.72f)
        ) {
            Column(Modifier.padding(horizontal = 14.dp, vertical = 12.dp),
                verticalArrangement = Arrangement.spacedBy(3.dp)) {
                Text("SAVE LOCATION", style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant, fontWeight = FontWeight.SemiBold)
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(activeCategoryName, Modifier.weight(1f), style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.SemiBold)
                    Text("Change", style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.primary)
                }
                Text(activeCategoryPath, style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant, maxLines = 1,
                    overflow = TextOverflow.Ellipsis)
            }
        }
        Surface(Modifier.fillMaxWidth(), shape = RoundedCornerShape(14.dp),
            color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.48f)) {
            Row(Modifier.padding(horizontal = 14.dp, vertical = 12.dp),
                verticalAlignment = Alignment.CenterVertically) {
                Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                    Text(if (timerRunning) "Timer active" else "Delayed capture",
                        style = MaterialTheme.typography.titleSmall)
                    Text(if (timerRunning) "Capturing in %02d seconds".format(remainingSeconds)
                        else "Set a countdown before capture",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
                TextButton(onClick = { if (timerRunning) onTimerAction(0) else onOpenTimer() }) {
                    Text(if (timerRunning) "Cancel" else "Set timer")
                }
            }
        }
    }
}

@Composable
private fun TimerSection(
    timerRunning: Boolean,
    remainingSeconds: Int,
    selectedSeconds: String,
    validSeconds: Boolean,
    onSecondsChanged: (String) -> Unit,
    onTimerAction: (Int) -> Unit
) {
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        if (timerRunning) {
            Surface(Modifier.fillMaxWidth(), shape = RoundedCornerShape(14.dp),
                color = MaterialTheme.colorScheme.secondaryContainer) {
                Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(5.dp)) {
                    Text("Screenshot scheduled", style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.SemiBold,
                        color = MaterialTheme.colorScheme.onSecondaryContainer)
                    Text("%02d seconds remaining".format(remainingSeconds),
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSecondaryContainer)
                    Button(onClick = { onTimerAction(0) },
                        modifier = Modifier.fillMaxWidth().heightIn(min = 48.dp)) {
                        Text("Cancel timer")
                    }
                }
            }
        } else {
            Text("Choose when the screenshot should be taken.",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant)
            Row(horizontalArrangement = Arrangement.spacedBy(7.dp)) {
                listOf(3, 5, 10, 15).forEach { preset ->
                    val selectedPreset = selectedSeconds == preset.toString()
                    Surface(
                        modifier = Modifier.weight(1f).heightIn(min = 44.dp)
                            .clickable { onSecondsChanged(preset.toString()) },
                        shape = RoundedCornerShape(12.dp),
                        color = if (selectedPreset) MaterialTheme.colorScheme.secondaryContainer
                            else MaterialTheme.colorScheme.surfaceVariant
                    ) {
                        Box(Modifier.padding(vertical = 11.dp), contentAlignment = Alignment.Center) {
                            Text("${preset}s", style = MaterialTheme.typography.labelLarge,
                                color = if (selectedPreset) MaterialTheme.colorScheme.onSecondaryContainer
                                    else MaterialTheme.colorScheme.onSurfaceVariant,
                                fontWeight = if (selectedPreset) FontWeight.SemiBold else FontWeight.Medium)
                        }
                    }
                }
            }
            OutlinedTextField(value = selectedSeconds, onValueChange = onSecondsChanged,
                modifier = Modifier.fillMaxWidth(), label = { Text("Custom delay (seconds)") },
                singleLine = true, keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                isError = selectedSeconds.isNotEmpty() && !validSeconds,
                shape = RoundedCornerShape(12.dp))
            Text("Enter a value from 1 to 999 seconds.", style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant)
            Button(onClick = { if (validSeconds) onTimerAction(selectedSeconds.toInt()) },
                enabled = validSeconds, modifier = Modifier.fillMaxWidth().heightIn(min = 50.dp),
                shape = RoundedCornerShape(14.dp)) {
                Text("Start countdown")
            }
        }
    }
}

@Composable
private fun CategoriesSection(
    categories: List<CaptureCategoryStore.Category>,
    activeCategoryId: String,
    onCategorySelected: (String) -> Unit
) {
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Text("Choose where new screenshots are saved.", style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant)
        AssistantCategoryRow("Default", CaptureCategoryStore.DEFAULT_DIRECTORY,
            activeCategoryId.isEmpty()) { onCategorySelected("") }
        if (categories.isEmpty()) {
            Text("No custom categories yet. Create them from the Categories section in the main app.",
                Modifier.padding(horizontal = 4.dp, vertical = 8.dp),
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant)
        } else {
            categories.forEach { category ->
                AssistantCategoryRow(category.name, category.path,
                    activeCategoryId == category.id) { onCategorySelected(category.id) }
            }
        }
    }
}

@Composable
private fun AssistantCategoryRow(name: String, path: String, selected: Boolean, onClick: () -> Unit) {
    Surface(
        modifier = Modifier.fillMaxWidth().heightIn(min = 58.dp).clickable(onClick = onClick),
        shape = RoundedCornerShape(13.dp),
        color = if (selected) MaterialTheme.colorScheme.secondaryContainer
            else MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.62f),
        contentColor = if (selected) MaterialTheme.colorScheme.onSecondaryContainer
            else MaterialTheme.colorScheme.onSurface
    ) {
        Row(Modifier.padding(horizontal = 13.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically) {
            Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                Text(name, style = MaterialTheme.typography.bodyMedium,
                    fontWeight = if (selected) FontWeight.SemiBold else FontWeight.Medium)
                Text(path, style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant, maxLines = 1,
                    overflow = TextOverflow.Ellipsis)
            }
            if (selected) {
                Spacer(Modifier.width(12.dp))
                Text("Selected", style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.SemiBold)
            }
        }
    }
}
