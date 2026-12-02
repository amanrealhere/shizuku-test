package com.aman.shizukutest

import android.app.Service
import android.graphics.PixelFormat
import android.os.Build
import android.view.Gravity
import android.view.WindowManager
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.ComposeView
import androidx.compose.ui.unit.dp
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleOwner
import androidx.lifecycle.LifecycleRegistry
import androidx.lifecycle.setViewTreeLifecycleOwner
import androidx.savedstate.SavedStateRegistry
import androidx.savedstate.SavedStateRegistryController
import androidx.savedstate.SavedStateRegistryOwner
import androidx.savedstate.setViewTreeSavedStateRegistryOwner

/**
 * A short-lived Compose window attached to the floating screenshot service.
 * Timer state deliberately lives in FloatingOverlayService, never in this UI.
 */
class AssistantMenuController(
    private val service: Service,
    private val windowManager: WindowManager,
    private val onTimerAction: (Int) -> Unit,
    private val onCaptureNow: () -> Unit,
    private val onCategorySelected: (String) -> Unit,
    private val onDismiss: () -> Unit
) : LifecycleOwner, SavedStateRegistryOwner {

    private val lifecycleRegistry = LifecycleRegistry(this)
    private val savedStateController = SavedStateRegistryController.create(this)
    private var composeView: ComposeView? = null
    private var activeWindowManager: WindowManager? = null
    private var timerRunning by mutableStateOf(false)
    private var remainingSeconds by mutableIntStateOf(0)

    override val lifecycle: Lifecycle
        get() = lifecycleRegistry

    override val savedStateRegistry: SavedStateRegistry
        get() = savedStateController.savedStateRegistry

    fun isVisible(): Boolean = composeView != null

    fun show(
        anchorX: Int,
        anchorY: Int,
        displayWidth: Int,
        displayHeight: Int,
        running: Boolean,
        remaining: Int
    ) {
        if (composeView != null) return

        val windowType = if (Build.VERSION.SDK_INT >= 26) {
            WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY
        } else {
            WindowManager.LayoutParams.TYPE_PHONE
        }
        val display = windowManager.defaultDisplay
        val windowContext = if (Build.VERSION.SDK_INT >= 31) {
            service.createWindowContext(display, windowType, null)
        } else if (Build.VERSION.SDK_INT >= 30) {
            service.createDisplayContext(display).createWindowContext(windowType, null)
        } else {
            service
        }
        val overlayWindowManager = if (Build.VERSION.SDK_INT >= 30) {
            windowContext.getSystemService(WindowManager::class.java) ?: windowManager
        } else {
            windowManager
        }

        timerRunning = running
        remainingSeconds = remaining

        savedStateController.performAttach()
        savedStateController.performRestore(null)
        lifecycleRegistry.handleLifecycleEvent(Lifecycle.Event.ON_CREATE)

        val density = windowContext.resources.displayMetrics.density
        fun dp(value: Int) = (value * density).toInt()

        val view = ComposeView(windowContext)
        view.setViewTreeLifecycleOwner(this)
        view.setViewTreeSavedStateRegistryOwner(this)
        view.setContent {
            ScreenshotTheme {
                AssistantMenuContent(
                timerRunning = timerRunning,
                remainingSeconds = remainingSeconds,
                onTimerAction = onTimerAction,
                categories = CaptureCategoryStore.getAll(service),
                activeCategoryId = CaptureCategoryStore.getActiveId(service),
                maxWidthDp = ((displayWidth - dp(16)) / density).coerceAtLeast(220f),
                maxHeightDp = ((displayHeight - dp(24)) / density).coerceAtLeast(240f),
                onCategorySelected = onCategorySelected,
                onCaptureNow = onCaptureNow,
                onDismiss = onDismiss
                )
            }
        }

        val menuWidth = minOf(dp(356), (displayWidth - dp(24)).coerceAtLeast(dp(260)))
        val menuHeightEstimate = minOf(dp(540), (displayHeight - dp(32)).coerceAtLeast(dp(280)))
        val fitsToRight = anchorX + dp(48) + dp(12) + menuWidth <= displayWidth
        val preferredX = if (fitsToRight) {
            anchorX + dp(60)
        } else {
            anchorX - menuWidth - dp(12)
        }
        val maximumX = (displayWidth - menuWidth - dp(8)).coerceAtLeast(dp(8))
        val x = preferredX.coerceIn(dp(8), maximumX)
        val centeredY = anchorY - (menuHeightEstimate / 3)
        val y = centeredY.coerceIn(dp(8), (displayHeight - menuHeightEstimate - dp(8)).coerceAtLeast(dp(8)))

        val params = WindowManager.LayoutParams(
            WindowManager.LayoutParams.WRAP_CONTENT,
            WindowManager.LayoutParams.WRAP_CONTENT,
            windowType,
            WindowManager.LayoutParams.FLAG_NOT_TOUCH_MODAL
                    or WindowManager.LayoutParams.FLAG_LAYOUT_IN_SCREEN,
            PixelFormat.TRANSLUCENT
        ).apply {
            gravity = Gravity.TOP or Gravity.START
            this.x = x
            this.y = y
            softInputMode = WindowManager.LayoutParams.SOFT_INPUT_ADJUST_RESIZE
            windowAnimations = android.R.style.Animation_Dialog
        }

        composeView = view
        activeWindowManager = overlayWindowManager
        try {
            overlayWindowManager.addView(view, params)
            lifecycleRegistry.handleLifecycleEvent(Lifecycle.Event.ON_START)
            lifecycleRegistry.handleLifecycleEvent(Lifecycle.Event.ON_RESUME)
        } catch (error: Exception) {
            composeView = null
            activeWindowManager = null
            view.disposeComposition()
            lifecycleRegistry.handleLifecycleEvent(Lifecycle.Event.ON_DESTROY)
            throw error
        }
    }

    fun updateTimerState(running: Boolean, remaining: Int) {
        timerRunning = running
        remainingSeconds = remaining.coerceAtLeast(0)
    }

    fun dismiss() {
        val view = composeView ?: return
        composeView = null
        try {
            (activeWindowManager ?: windowManager).removeView(view)
        } catch (_: Exception) {
        }
        activeWindowManager = null
        if (lifecycleRegistry.currentState.isAtLeast(Lifecycle.State.RESUMED)) {
            lifecycleRegistry.handleLifecycleEvent(Lifecycle.Event.ON_PAUSE)
        }
        if (lifecycleRegistry.currentState.isAtLeast(Lifecycle.State.STARTED)) {
            lifecycleRegistry.handleLifecycleEvent(Lifecycle.Event.ON_STOP)
        }
        lifecycleRegistry.handleLifecycleEvent(Lifecycle.Event.ON_DESTROY)
        view.disposeComposition()
    }
}

@Composable
private fun AssistantMenuContent(
    timerRunning: Boolean, remainingSeconds: Int,
    categories: List<CaptureCategoryStore.Category>, activeCategoryId: String,
    maxWidthDp: Float, maxHeightDp: Float,
    onTimerAction: (Int) -> Unit, onCaptureNow: () -> Unit,
    onCategorySelected: (String) -> Unit, onDismiss: () -> Unit
) {
    var selectedSeconds by remember { mutableStateOf("5") }
    var screen by remember { mutableStateOf("home") }
    var currentCategoryId by remember { mutableStateOf(activeCategoryId) }
    val seconds = selectedSeconds.toIntOrNull()
    val valid = seconds != null && seconds in 1..999
    val activeCategory = categories.firstOrNull { it.id == currentCategoryId }
    val desiredWidth = minOf(320f, maxWidthDp).coerceAtLeast(240f).dp

    Surface(
        modifier = Modifier.width(desiredWidth), shape = RoundedCornerShape(12.dp),
        color = MaterialTheme.colorScheme.surface, contentColor = MaterialTheme.colorScheme.onSurface,
        shadowElevation = 6.dp
    ) {
        Column(
            Modifier.padding(16.dp).heightIn(max = maxHeightDp.dp).verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                Text(when (screen) { "timer" -> "Timer"; "categories" -> "Save location"; else -> "Screenshot" },
                    Modifier.weight(1f), style = MaterialTheme.typography.titleMedium)
                TextButton(onClick = onDismiss) { Text("Close") }
            }
            when (screen) {
                "home" -> {
                    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        Text("Saving to", style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        Text(activeCategory?.name ?: "Default", style = MaterialTheme.typography.bodyLarge)
                        Text(activeCategory?.path ?: CaptureCategoryStore.DEFAULT_DIRECTORY, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        TextButton(onClick = { screen = "categories" }, modifier = Modifier.align(Alignment.Start)) { Text("Change location") }
                    }
                    Button(onClick = onCaptureNow, modifier = Modifier.fillMaxWidth().heightIn(min = 50.dp)) { Text("Capture screenshot") }
                    if (timerRunning) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text("Timer · %02ds".format(remainingSeconds), Modifier.weight(1f), style = MaterialTheme.typography.bodyMedium)
                            TextButton(onClick = { onTimerAction(0) }) { Text("Cancel") }
                        }
                    } else {
                        TextButton(onClick = { screen = "timer" }, modifier = Modifier.align(Alignment.Start)) { Text("Set timer") }
                    }
                }
                "categories" -> {
                    Text("Choose where new screenshots are saved.", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    Column {
                        AssistantCategoryRow("Default", CaptureCategoryStore.DEFAULT_DIRECTORY, currentCategoryId.isEmpty()) {
                            currentCategoryId = ""; onCategorySelected(""); screen = "home"
                        }
                        categories.forEach { category ->
                            AssistantCategoryRow(category.name, category.path, currentCategoryId == category.id) {
                                currentCategoryId = category.id; onCategorySelected(category.id); screen = "home"
                            }
                        }
                    }
                    TextButton(onClick = { screen = "home" }, modifier = Modifier.align(Alignment.Start)) { Text("Back") }
                }
                else -> {
                    if (timerRunning) {
                        Text("Screenshot scheduled in $remainingSeconds seconds.", style = MaterialTheme.typography.bodyMedium)
                        Button(onClick = { onTimerAction(0) }, modifier = Modifier.fillMaxWidth().heightIn(min = 48.dp)) { Text("Cancel timer") }
                    } else {
                        Text("Capture after a delay.", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                            listOf(3, 5, 10, 15).forEach { preset ->
                                if (selectedSeconds == preset.toString()) {
                                    Button(onClick = { selectedSeconds = preset.toString() }, modifier = Modifier.weight(1f).heightIn(min = 44.dp)) { Text(preset.toString() + "s") }
                                } else {
                                    TextButton(onClick = { selectedSeconds = preset.toString() }, modifier = Modifier.weight(1f).heightIn(min = 44.dp)) { Text(preset.toString() + "s") }
                                }
                            }
                        }
                        OutlinedTextField(
                            value = selectedSeconds,
                            onValueChange = { selectedSeconds = it.filter { ch -> ch in '0'..'9' }.take(3) },
                            modifier = Modifier.fillMaxWidth(), label = { Text("Seconds") }, singleLine = true,
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                            isError = selectedSeconds.isNotEmpty() && !valid, shape = RoundedCornerShape(10.dp)
                        )
                        Button(onClick = { if (valid) onTimerAction(seconds!!) }, enabled = valid,
                            modifier = Modifier.fillMaxWidth().heightIn(min = 48.dp)) { Text("Start timer") }
                    }
                    TextButton(onClick = { screen = "home" }, modifier = Modifier.align(Alignment.Start)) { Text("Back") }
                }
            }
        }
    }
}

@Composable
private fun AssistantCategoryRow(name: String, path: String, selected: Boolean, onClick: () -> Unit) {
    Column {
        Row(Modifier.fillMaxWidth().clickable(onClick = onClick).padding(vertical = 12.dp), verticalAlignment = Alignment.CenterVertically) {
            Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                Text(name, style = MaterialTheme.typography.bodyMedium)
                Text(path, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
            if (selected) Text("Current", style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.primary)
        }
        androidx.compose.material3.HorizontalDivider(color = MaterialTheme.colorScheme.outline.copy(alpha = 0.3f))
    }
}
