package com.aman.shizukutest

import android.app.Service
import android.graphics.PixelFormat
import android.os.Build
import android.view.Gravity
import android.view.WindowManager
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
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
import androidx.compose.ui.text.font.FontWeight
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
            ScreenshotTheme(darkTheme = true) {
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
        shape = RoundedCornerShape(18.dp),
        color = Color(0xFF111720),
        contentColor = Color(0xFFE7EDF6),
        border = BorderStroke(1.dp, Color(0xFF303D4D)),
        shadowElevation = 18.dp
    ) {
        Column(
            modifier = Modifier.padding(14.dp)
                .heightIn(max = maxHeightDp.dp)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(Modifier.weight(1f)) {
                    Text(
                        "Screenshot",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.SemiBold
                    )
                    Text(
                        when (screen) {
                            "timer" -> "Timer"
                            "categories" -> "Save location"
                            else -> "Quick capture"
                        },
                        color = Color(0xFF9EADBF),
                        style = MaterialTheme.typography.labelSmall
                    )
                }
                TextButton(onClick = onDismiss) {
                    Text("×", style = MaterialTheme.typography.titleLarge, color = Color(0xFFE7EDF6))
                }
            }

            when (screen) {
                "home" -> {
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = Color(0xFF1A2532)
                    ) {
                        Column(Modifier.fillMaxWidth().padding(11.dp)) {
                            Text(
                                "SAVING TO",
                                color = Color(0xFF9EADBF),
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = FontWeight.SemiBold
                            )
                            Text(
                                activeCategory?.name ?: "Default",
                                style = MaterialTheme.typography.bodyLarge,
                                fontWeight = FontWeight.SemiBold
                            )
                            Text(
                                activeCategory?.path ?: CaptureCategoryStore.DEFAULT_DIRECTORY,
                                color = Color(0xFF9EADBF),
                                style = MaterialTheme.typography.labelSmall
                            )
                        }
                    }
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        Button(
                            onClick = onCaptureNow,
                            modifier = Modifier.weight(1f).heightIn(min = 48.dp),
                            shape = RoundedCornerShape(11.dp)
                        ) { Text("Capture") }
                        OutlinedButton(
                            onClick = { screen = "timer" },
                            modifier = Modifier.weight(1f).heightIn(min = 48.dp),
                            shape = RoundedCornerShape(11.dp)
                        ) { Text("Timer") }
                    }
                    TextButton(
                        onClick = { screen = "categories" },
                        modifier = Modifier.fillMaxWidth()
                    ) { Text("Change save location") }
                    if (timerRunning) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(
                                "Timer running · " + "%02ds".format(remainingSeconds),
                                Modifier.weight(1f),
                                color = Color(0xFFB9C7D9),
                                style = MaterialTheme.typography.bodySmall
                            )
                            TextButton(onClick = { onTimerAction(0) }) { Text("Cancel") }
                        }
                    }
                }

                "categories" -> {
                    Text(
                        "Choose where new screenshots are saved.",
                        color = Color(0xFFB9C7D9),
                        style = MaterialTheme.typography.bodySmall
                    )
                    OutlinedButton(
                        onClick = {
                            currentCategoryId = ""
                            onCategorySelected("")
                            screen = "home"
                        },
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(11.dp),
                        border = BorderStroke(
                            1.dp,
                            if (currentCategoryId.isEmpty()) Color(0xFFB8D0F5) else Color(0xFF3B4858)
                        )
                    ) {
                        Column(Modifier.fillMaxWidth()) {
                            Text((if (currentCategoryId.isEmpty()) "✓  " else "") + "Default")
                            Text(
                                CaptureCategoryStore.DEFAULT_DIRECTORY,
                                color = Color(0xFF9EADBF),
                                style = MaterialTheme.typography.labelSmall
                            )
                        }
                    }
                    if (categories.isEmpty()) {
                        Text(
                            "No custom folders. Add them in the main app.",
                            color = Color(0xFF9EADBF),
                            style = MaterialTheme.typography.labelSmall
                        )
                    }
                    categories.forEach { category ->
                        OutlinedButton(
                            onClick = {
                                currentCategoryId = category.id
                                onCategorySelected(category.id)
                                screen = "home"
                            },
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(11.dp),
                            border = BorderStroke(
                                1.dp,
                                if (currentCategoryId == category.id) Color(0xFFB8D0F5) else Color(0xFF3B4858)
                            )
                        ) {
                            Column(Modifier.fillMaxWidth()) {
                                Text((if (currentCategoryId == category.id) "✓  " else "") + category.name)
                                Text(
                                    category.path,
                                    color = Color(0xFF9EADBF),
                                    style = MaterialTheme.typography.labelSmall
                                )
                            }
                        }
                    }
                    TextButton(onClick = { screen = "home" }) { Text("Back") }
                }

                else -> {
                    if (timerRunning) {
                        Text(
                            "Screenshot scheduled in " + remainingSeconds + " seconds.",
                            style = MaterialTheme.typography.bodyMedium
                        )
                        Button(
                            onClick = { onTimerAction(0) },
                            modifier = Modifier.fillMaxWidth().heightIn(min = 48.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = Color(0xFF2A3543),
                                contentColor = Color(0xFFE7EDF6)
                            ),
                            shape = RoundedCornerShape(11.dp)
                        ) { Text("Cancel timer") }
                    } else {
                        Text(
                            "Capture after a short delay.",
                            style = MaterialTheme.typography.bodySmall,
                            color = Color(0xFFB9C7D9)
                        )
                        Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                            listOf(2, 3, 4, 5).forEach { preset ->
                                OutlinedButton(
                                    onClick = { selectedSeconds = preset.toString() },
                                    modifier = Modifier.weight(1f),
                                    shape = RoundedCornerShape(10.dp),
                                    border = BorderStroke(
                                        1.dp,
                                        if (selectedSeconds == preset.toString()) Color(0xFFB8D0F5)
                                        else Color(0xFF3B4858)
                                    )
                                ) {
                                    Text(
                                        preset.toString(),
                                        color = if (selectedSeconds == preset.toString()) Color.White
                                        else Color(0xFFB9C7D9)
                                    )
                                }
                            }
                        }
                        Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                            listOf(6, 7, 8, 9).forEach { preset ->
                                OutlinedButton(
                                    onClick = { selectedSeconds = preset.toString() },
                                    modifier = Modifier.weight(1f),
                                    shape = RoundedCornerShape(10.dp),
                                    border = BorderStroke(
                                        1.dp,
                                        if (selectedSeconds == preset.toString()) Color(0xFFB8D0F5)
                                        else Color(0xFF3B4858)
                                    )
                                ) {
                                    Text(
                                        preset.toString(),
                                        color = if (selectedSeconds == preset.toString()) Color.White
                                        else Color(0xFFB9C7D9)
                                    )
                                }
                            }
                        }
                        OutlinedTextField(
                            value = selectedSeconds,
                            onValueChange = { value ->
                                selectedSeconds = value.filter { it in '0'..'9' }.take(3)
                            },
                            modifier = Modifier.fillMaxWidth(),
                            label = { Text("Seconds (1–999)") },
                            singleLine = true,
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                            isError = selectedSeconds.isNotEmpty() && !valid,
                            shape = RoundedCornerShape(11.dp)
                        )
                        Button(
                            onClick = { if (valid) onTimerAction(seconds!!) },
                            enabled = valid,
                            modifier = Modifier.fillMaxWidth().heightIn(min = 48.dp),
                            shape = RoundedCornerShape(11.dp)
                        ) { Text("Start timer") }
                    }
                    TextButton(onClick = { screen = "home" }) { Text("Back") }
                }
            }
        }
    }
}
