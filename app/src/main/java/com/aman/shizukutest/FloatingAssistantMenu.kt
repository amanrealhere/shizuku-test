package com.aman.shizukutest

import android.app.Service
import android.graphics.PixelFormat
import android.os.Build
import android.view.Gravity
import android.view.MotionEvent
import android.view.WindowManager
import android.view.animation.DecelerateInterpolator
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.HorizontalDivider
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.ComposeView
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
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
 * A short-lived, drawer-style Compose window attached to the floating screenshot service.
 * Timer state deliberately lives in FloatingOverlayService, never in this UI.
 */
class FloatingAssistantMenu(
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
        view.setBackgroundColor(android.graphics.Color.TRANSPARENT)
        view.setOnTouchListener { _, event ->
            if (event.actionMasked == MotionEvent.ACTION_OUTSIDE) {
                onDismiss()
                true
            } else {
                false
            }
        }
        view.setContent {
            MaterialTheme(colorScheme = AssistantOverlayColors) {
                AssistantMenuContent(
                    timerRunning = timerRunning,
                    remainingSeconds = remainingSeconds,
                    onTimerAction = onTimerAction,
                    categories = CaptureCategoryStore.getAll(service),
                    activeCategoryId = CaptureCategoryStore.getActiveId(service),
                    maxWidthDp = ((displayWidth - dp(16)) / density).coerceAtLeast(240f),
                    maxHeightDp = ((displayHeight - dp(24)) / density).coerceAtLeast(280f),
                    onCategorySelected = onCategorySelected,
                    onCaptureNow = onCaptureNow,
                    onDismiss = onDismiss
                )
            }
        }

        val menuWidth = minOf(dp(352), (displayWidth - dp(24)).coerceAtLeast(dp(260)))
        val menuHeightEstimate = minOf(dp(560), (displayHeight - dp(32)).coerceAtLeast(dp(300)))
        val fitsToRight = anchorX + dp(56) + dp(12) + menuWidth <= displayWidth
        val preferredX = if (fitsToRight) anchorX + dp(60) else anchorX - menuWidth - dp(12)
        val maximumX = (displayWidth - menuWidth - dp(8)).coerceAtLeast(dp(8))
        val x = preferredX.coerceIn(dp(8), maximumX)
        val centeredY = anchorY - (menuHeightEstimate / 3)
        val y = centeredY.coerceIn(dp(8), (displayHeight - menuHeightEstimate - dp(8)).coerceAtLeast(dp(8)))

        val params = WindowManager.LayoutParams(
            WindowManager.LayoutParams.WRAP_CONTENT,
            WindowManager.LayoutParams.WRAP_CONTENT,
            windowType,
            WindowManager.LayoutParams.FLAG_NOT_TOUCH_MODAL
                    or WindowManager.LayoutParams.FLAG_LAYOUT_IN_SCREEN
                    or WindowManager.LayoutParams.FLAG_WATCH_OUTSIDE_TOUCH,
            PixelFormat.TRANSLUCENT
        ).apply {
            gravity = Gravity.TOP or Gravity.START
            this.x = x
            this.y = y
            softInputMode = WindowManager.LayoutParams.SOFT_INPUT_ADJUST_RESIZE
            windowAnimations = 0
        }

        composeView = view
        activeWindowManager = overlayWindowManager
        try {
            overlayWindowManager.addView(view, params)
            view.alpha = 0f
            view.scaleX = 0.96f
            view.scaleY = 0.96f
            view.translationY = dp(10).toFloat()
            view.animate()
                .alpha(1f)
                .scaleX(1f)
                .scaleY(1f)
                .translationY(0f)
                .setDuration(190)
                .setInterpolator(DecelerateInterpolator())
                .start()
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
    var screen by remember { mutableStateOf("home") }
    var currentCategoryId by remember { mutableStateOf(activeCategoryId) }
    val seconds = selectedSeconds.toIntOrNull()
    val valid = seconds != null && seconds in 1..999
    val activeCategory = categories.firstOrNull { it.id == currentCategoryId }
    val desiredWidth = minOf(340f, maxWidthDp).coerceAtLeast(240f).dp

    Surface(
        modifier = Modifier.width(desiredWidth),
        shape = RoundedCornerShape(30.dp),
        color = Color(0xFF151A21),
        contentColor = Color(0xFFF4F6FA),
        border = BorderStroke(1.dp, Color(0xFF394453)),
        shadowElevation = 26.dp
    ) {
        Column(
            Modifier.padding(horizontal = 18.dp, vertical = 16.dp)
                .heightIn(max = maxHeightDp.dp).verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(13.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(3.dp)) {
                    Text("SCREENSHOT", style = MaterialTheme.typography.labelSmall,
                        color = Color(0xFF9DB8DD), fontWeight = FontWeight.Bold)
                    Text("Assistant", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.SemiBold)
                    Text("Quick controls", style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
                TextButton(onClick = onDismiss) { Text("Close") }
            }
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                AssistantTab("Home", screen == "home", Modifier.weight(1f)) { screen = "home" }
                AssistantTab("Timer", screen == "timer", Modifier.weight(1f)) { screen = "timer" }
                AssistantTab("Categories", screen == "categories", Modifier.weight(1.25f)) { screen = "categories" }
            }
            HorizontalDivider(color = MaterialTheme.colorScheme.outline.copy(alpha = 0.35f))

            when (screen) {
                "home" -> {
                    Column(verticalArrangement = Arrangement.spacedBy(5.dp)) {
                        Text("ACTIVE CATEGORY", style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant, fontWeight = FontWeight.SemiBold)
                        Text(activeCategory?.name ?: "Default", style = MaterialTheme.typography.titleMedium)
                        Text(activeCategory?.path ?: CaptureCategoryStore.DEFAULT_DIRECTORY,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant)
                        TextButton(onClick = { screen = "categories" }) { Text("Switch category") }
                    }
                    Button(onClick = onCaptureNow, modifier = Modifier.fillMaxWidth().heightIn(min = 52.dp)) {
                        Text("Take screenshot")
                    }
                    Surface(
                        Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(14.dp),
                        color = MaterialTheme.colorScheme.surfaceVariant
                    ) {
                        Row(Modifier.padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
                            Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                                Text(if (timerRunning) "Timer running" else "Screenshot timer",
                                    style = MaterialTheme.typography.titleSmall)
                                Text(
                                    if (timerRunning) "Capture in %02d seconds".format(remainingSeconds)
                                    else "Schedule a delayed screenshot",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                            TextButton(onClick = {
                                if (timerRunning) onTimerAction(0) else screen = "timer"
                            }) { Text(if (timerRunning) "Cancel" else "Set up") }
                        }
                    }
                }

                "categories" -> {
                    Text("Choose where the next screenshots will be saved.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant)
                    AssistantCategoryRow("Default", CaptureCategoryStore.DEFAULT_DIRECTORY,
                        currentCategoryId.isEmpty()) {
                        currentCategoryId = ""
                        onCategorySelected("")
                    }
                    categories.forEach { category ->
                        AssistantCategoryRow(category.name, category.path,
                            currentCategoryId == category.id) {
                            currentCategoryId = category.id
                            onCategorySelected(category.id)
                        }
                    }
                }

                else -> {
                    if (timerRunning) {
                        Surface(
                            Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(14.dp),
                            color = MaterialTheme.colorScheme.surfaceVariant
                        ) {
                            Column(Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                Text("Screenshot scheduled", style = MaterialTheme.typography.titleSmall)
                                Text("The screenshot will be captured in $remainingSeconds seconds.",
                                    style = MaterialTheme.typography.bodySmall)
                                Button(onClick = { onTimerAction(0) }, modifier = Modifier.fillMaxWidth()) {
                                    Text("Cancel timer")
                                }
                            }
                        }
                    } else {
                        Text("Capture after a delay.", style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant)
                        Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                            listOf(3, 5, 10, 15).forEach { preset ->
                                if (selectedSeconds == preset.toString()) {
                                    Button(onClick = { selectedSeconds = preset.toString() },
                                        modifier = Modifier.weight(1f).heightIn(min = 44.dp)) { Text(preset.toString() + "s") }
                                } else {
                                    TextButton(onClick = { selectedSeconds = preset.toString() },
                                        modifier = Modifier.weight(1f).heightIn(min = 44.dp)) { Text(preset.toString() + "s") }
                                }
                            }
                        }
                        OutlinedTextField(
                            value = selectedSeconds,
                            onValueChange = { selectedSeconds = it.filter { ch -> ch in '0'..'9' }.take(3) },
                            modifier = Modifier.fillMaxWidth(),
                            label = { Text("Seconds") },
                            singleLine = true,
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                            isError = selectedSeconds.isNotEmpty() && !valid,
                            shape = RoundedCornerShape(12.dp)
                        )
                        Button(onClick = { if (valid) onTimerAction(seconds!!) }, enabled = valid,
                            modifier = Modifier.fillMaxWidth().heightIn(min = 48.dp)) {
                            Text("Start timer")
                        }
                    }
                }
            }
        }
    }
}

@Composable
private val AssistantOverlayColors = darkColorScheme(
    primary = Color(0xFFB9D5F5),
    onPrimary = Color(0xFF102033),
    secondary = Color(0xFF9DB8DD),
    onSecondary = Color(0xFF102033),
    background = Color(0xFF151A21),
    onBackground = Color(0xFFF4F6FA),
    surface = Color(0xFF151A21),
    onSurface = Color(0xFFF4F6FA),
    surfaceVariant = Color(0xFF202936),
    onSurfaceVariant = Color(0xFFB8C2D0),
    outline = Color(0xFF394453)
)

private fun AssistantTab(label: String, selected: Boolean, modifier: Modifier = Modifier, onClick: () -> Unit) {
    if (selected) {
        Button(onClick = onClick, modifier = modifier.heightIn(min = 42.dp),
            shape = RoundedCornerShape(13.dp)) { Text(label, maxLines = 1) }
    } else {
        TextButton(onClick = onClick, modifier = modifier.heightIn(min = 42.dp),
            shape = RoundedCornerShape(13.dp)) { Text(label, maxLines = 1) }
    }
}

@Composable
private fun AssistantCategoryRow(name: String, path: String, selected: Boolean, onClick: () -> Unit) {
    Surface(
        Modifier.fillMaxWidth().clickable(onClick = onClick),
        shape = RoundedCornerShape(12.dp),
        color = if (selected) MaterialTheme.colorScheme.secondaryContainer
            else MaterialTheme.colorScheme.surfaceVariant
    ) {
        Row(Modifier.padding(horizontal = 12.dp, vertical = 11.dp), verticalAlignment = Alignment.CenterVertically) {
            Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                Text(name, style = MaterialTheme.typography.bodyMedium,
                    fontWeight = if (selected) FontWeight.SemiBold else FontWeight.Normal)
                Text(path, style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant, maxLines = 2)
            }
            if (selected) Text("Active", style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.primary)
        }
    }
}
