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
import androidx.compose.material3.darkColorScheme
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

        val view = ComposeView(windowContext)
        view.setViewTreeLifecycleOwner(this)
        view.setViewTreeSavedStateRegistryOwner(this)
        view.setContent {
            AssistantMenuContent(
                timerRunning = timerRunning,
                remainingSeconds = remainingSeconds,
                onTimerAction = onTimerAction,
                onDismiss = onDismiss
            )
        }

        val density = windowContext.resources.displayMetrics.density
        fun dp(value: Int) = (value * density).toInt()
        val menuWidth = dp(312)
        val menuHeightEstimate = dp(390)
        val fitsToRight = anchorX + dp(48) + dp(12) + menuWidth <= displayWidth
        val preferredX = if (fitsToRight) {
            anchorX + dp(60)
        } else {
            anchorX - menuWidth - dp(12)
        }
        val maximumX = (displayWidth - menuWidth - dp(8)).coerceAtLeast(dp(8))
        val x = preferredX.coerceIn(dp(8), maximumX)
        val below = anchorY + dp(60)
        val y = if (below + menuHeightEstimate < displayHeight - dp(12)) {
            below
        } else {
            (anchorY - menuHeightEstimate - dp(12)).coerceAtLeast(dp(8))
        }

        val params = WindowManager.LayoutParams(
            menuWidth,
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

private val AssistantColors = darkColorScheme(
    primary = Color(0xFFF5F5F5),
    onPrimary = Color(0xFF111111),
    secondary = Color(0xFFBDBDBD),
    onSecondary = Color(0xFF111111),
    background = Color(0xFF111111),
    onBackground = Color(0xFFF5F5F5),
    surface = Color(0xFF191919),
    onSurface = Color(0xFFF5F5F5),
    surfaceVariant = Color(0xFF292929),
    onSurfaceVariant = Color(0xFFCBCBCB),
    outline = Color(0xFF484848)
)

@Composable
private fun AssistantMenuContent(
    timerRunning: Boolean,
    remainingSeconds: Int,
    onTimerAction: (Int) -> Unit,
    onDismiss: () -> Unit
) {
    var selectedSeconds by remember { mutableStateOf("5") }
    val seconds = selectedSeconds.toIntOrNull()
    val valid = seconds != null && seconds in 1..999

    MaterialTheme(colorScheme = AssistantColors) {
        Surface(
            modifier = Modifier.width(312.dp),
            shape = RoundedCornerShape(30.dp),
            color = Color(0xFF191919),
            contentColor = Color(0xFFF5F5F5),
            border = BorderStroke(1.dp, Color(0xFF3A3A3A)),
            shadowElevation = 20.dp
        ) {
            Column(
                modifier = Modifier.padding(horizontal = 20.dp, vertical = 18.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column {
                        Text("Assistant", style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.SemiBold)
                        Text("Quick actions", color = Color(0xFFAAAAAA),
                            style = MaterialTheme.typography.bodySmall)
                    }
                    TextButton(onClick = onDismiss) {
                        Text("×", style = MaterialTheme.typography.headlineSmall,
                            color = Color(0xFFEAEAEA))
                    }
                }

                Spacer(Modifier.height(1.dp))
                Text("SCREENSHOT TIMER", color = Color(0xFFBDBDBD),
                    style = MaterialTheme.typography.labelMedium,
                    fontWeight = FontWeight.SemiBold)
                Text(
                    if (timerRunning) "A screenshot is scheduled"
                    else "Take a screenshot after a short delay",
                    style = MaterialTheme.typography.bodyMedium,
                    color = Color(0xFFD2D2D2)
                )

                if (timerRunning) {
                    Surface(
                        shape = RoundedCornerShape(18.dp),
                        color = Color(0xFF252525),
                        border = BorderStroke(1.dp, Color(0xFF414141))
                    ) {
                        Column(
                            Modifier.fillMaxWidth().padding(16.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text("SCREENSHOT IN", color = Color(0xFFBDBDBD),
                                style = MaterialTheme.typography.labelMedium)
                            Text(
                                "%02d".format(remainingSeconds) + "s",
                                style = MaterialTheme.typography.displaySmall,
                                fontWeight = FontWeight.Medium
                            )
                        }
                    }
                    Button(
                        onClick = { onTimerAction(0) },
                        modifier = Modifier.fillMaxWidth(),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color(0xFFE5E5E5),
                            contentColor = Color(0xFF111111)
                        ),
                        shape = RoundedCornerShape(16.dp)
                    ) {
                        Text("Cancel timer")
                    }
                } else {
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        listOf(2, 3, 4, 5).forEach { preset ->
                            OutlinedButton(
                                onClick = { selectedSeconds = preset.toString() },
                                modifier = Modifier.weight(1f),
                                shape = RoundedCornerShape(14.dp),
                                border = BorderStroke(
                                    1.dp,
                                    if (selectedSeconds == preset.toString())
                                        Color.White else Color(0xFF494949)
                                )
                            ) {
                                Text(preset.toString(),
                                    color = if (selectedSeconds == preset.toString())
                                        Color.White else Color(0xFFCCCCCC))
                            }
                        }
                    }
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        listOf(6, 7, 8, 9).forEach { preset ->
                            OutlinedButton(
                                onClick = { selectedSeconds = preset.toString() },
                                modifier = Modifier.weight(1f),
                                shape = RoundedCornerShape(14.dp),
                                border = BorderStroke(
                                    1.dp,
                                    if (selectedSeconds == preset.toString())
                                        Color.White else Color(0xFF494949)
                                )
                            ) {
                                Text(preset.toString(),
                                    color = if (selectedSeconds == preset.toString())
                                        Color.White else Color(0xFFCCCCCC))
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
                        shape = RoundedCornerShape(14.dp)
                    )
                    Button(
                        onClick = { if (valid) onTimerAction(seconds!!) },
                        enabled = valid,
                        modifier = Modifier.fillMaxWidth(),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color(0xFFF0F0F0),
                            contentColor = Color(0xFF111111),
                            disabledContainerColor = Color(0xFF3A3A3A),
                            disabledContentColor = Color(0xFF888888)
                        ),
                        shape = RoundedCornerShape(16.dp)
                    ) {
                        Text("Start screenshot timer")
                    }
                }
                Text(
                    "A single tap on the floating button still takes a screenshot.",
                    color = Color(0xFF8F8F8F),
                    style = MaterialTheme.typography.bodySmall
                )
            }
        }
    }
}
