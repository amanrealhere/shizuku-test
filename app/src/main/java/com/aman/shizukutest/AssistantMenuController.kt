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
            AssistantMenuContent(
                timerRunning = timerRunning,
                remainingSeconds = remainingSeconds,
                onTimerAction = onTimerAction,
                categories = CaptureCategoryStore.getAll(service),
                activeCategoryId = CaptureCategoryStore.getActiveId(service),
                maxWidthDp = ((displayWidth - dp(16)) / density).coerceAtLeast(220f),
                maxHeightDp = ((displayHeight - dp(24)) / density).coerceAtLeast(240f),
                onCategorySelected = onCategorySelected,
                onDismiss = onDismiss
            )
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

private val AssistantColors = darkColorScheme(
    primary = Color(0xFFE8F0FF),
    onPrimary = Color(0xFF111111),
    secondary = Color(0xFF9DB8DD),
    onSecondary = Color(0xFF111111),
    background = Color(0xFF101318),
    onBackground = Color(0xFFF5F5F5),
    surface = Color(0xFF151A21),
    onSurface = Color(0xFFF5F5F5),
    surfaceVariant = Color(0xFF242C37),
    onSurfaceVariant = Color(0xFFCBCBCB),
    outline = Color(0xFF3B4655)
)

@Composable
private fun AssistantMenuContent(
    timerRunning: Boolean,
    remainingSeconds: Int,
    categories: List<CaptureCategoryStore.Category>,
    activeCategoryId: String,
    maxWidthDp: Float,
    maxHeightDp: Float,
    onTimerAction: (Int) -> Unit,
    onCategorySelected: (String) -> Unit,
    onDismiss: () -> Unit
) {
    var selectedSeconds by remember { mutableStateOf("5") }
    var screen by remember { mutableStateOf("home") }
    var currentCategoryId by remember { mutableStateOf(activeCategoryId) }
    val seconds = selectedSeconds.toIntOrNull()
    val valid = seconds != null && seconds in 1..999
    val activeCategory = categories.firstOrNull { it.id == currentCategoryId }
    val desiredWidth = minOf(356f, maxWidthDp).coerceAtLeast(240f).dp

    MaterialTheme(colorScheme = AssistantColors) {
        Surface(
            modifier = Modifier.width(desiredWidth),
            shape = RoundedCornerShape(28.dp),
            color = Color(0xFF151A21),
            contentColor = Color(0xFFF5F5F5),
            border = BorderStroke(1.dp, Color(0xFF394453)),
            shadowElevation = 28.dp
        ) {
            Column(
                modifier = Modifier.padding(horizontal = 18.dp, vertical = 18.dp)
                    .heightIn(max = maxHeightDp.dp)
                    .verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column {
                        Text("SCREENSHOT", style = MaterialTheme.typography.labelSmall,
                            color = Color(0xFF9DB8DD), fontWeight = FontWeight.Bold)
                        Text("SCREENSHOT", style = MaterialTheme.typography.labelSmall,
                            color = Color(0xFF9DB8DD), fontWeight = FontWeight.Bold)
                        Text("Assistant", style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.SemiBold)
                        Text(
                            when (screen) {
                                "timer" -> "Screenshot timer"
                                "categories" -> "Choose save category"
                                else -> "Quick actions"
                            },
                            color = Color(0xFFAAAAAA),
                            style = MaterialTheme.typography.bodySmall
                        )
                    }
                    TextButton(onClick = onDismiss) {
                        Text("×", style = MaterialTheme.typography.headlineSmall,
                            color = Color(0xFFEAEAEA))
                    }
                }

                when (screen) {
                    "home" -> {
                        Surface(
                            shape = RoundedCornerShape(20.dp),
                            color = Color(0xFF202936),
                            border = BorderStroke(1.dp, Color(0xFF35465B))
                        ) {
                            Column(Modifier.fillMaxWidth().padding(14.dp)) {
                                Text("SAVING TO",
                                    color = Color(0xFFBDBDBD),
                                    style = MaterialTheme.typography.labelMedium,
                                    fontWeight = FontWeight.SemiBold)
                                Text(activeCategory?.name ?: "Default",
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.SemiBold)
                                Text(activeCategory?.path ?: CaptureCategoryStore.DEFAULT_DIRECTORY,
                                    color = Color(0xFFAAAAAA),
                                    style = MaterialTheme.typography.bodySmall)
                            }
                        }
                        Button(
                            onClick = { screen = "timer" },
                            modifier = Modifier.fillMaxWidth(),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = Color(0xFFEAEAEA),
                                contentColor = Color(0xFF111111)),
                            shape = RoundedCornerShape(16.dp)
                        ) { Text("Timer") }
                        OutlinedButton(
                            onClick = { screen = "categories" },
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(16.dp)
                        ) { Text("Categories") }
                        if (timerRunning) {
                            Text("A screenshot timer is running · %02ds".format(remainingSeconds),
                                color = Color(0xFFBDBDBD),
                                style = MaterialTheme.typography.bodySmall)
                            TextButton(onClick = { onTimerAction(0) }) {
                                Text("Cancel running timer")
                            }
                        }
                        Text("Single tap the floating handle to capture now.",
                            color = Color(0xFF8F8F8F),
                            style = MaterialTheme.typography.bodySmall)
                    }
                    "categories" -> {
                        Text("Choose where new screenshots are saved. Existing files are never moved.",
                            color = Color(0xFFD2D2D2),
                            style = MaterialTheme.typography.bodyMedium)
                        OutlinedButton(
                            onClick = {
                                currentCategoryId = ""
                                onCategorySelected("")
                                screen = "home"
                            },
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(17.dp),
                            border = BorderStroke(1.dp,
                                if (currentCategoryId.isEmpty()) Color(0xFFB8D0F2) else Color(0xFF3B4858))
                        ) {
                            Column(Modifier.fillMaxWidth()) {
                                Text((if (currentCategoryId.isEmpty()) "✓  " else "") + "Default",
                                    fontWeight = FontWeight.SemiBold)
                                Text(CaptureCategoryStore.DEFAULT_DIRECTORY,
                                    color = Color(0xFFAAAAAA),
                                    style = MaterialTheme.typography.bodySmall)
                            }
                        }
                        if (categories.isEmpty()) {
                            Text("No custom categories yet. Add them in the main app.",
                                color = Color(0xFFAAAAAA),
                                style = MaterialTheme.typography.bodySmall)
                        }
                        categories.forEach { category ->
                            OutlinedButton(
                                onClick = {
                                    currentCategoryId = category.id
                                    onCategorySelected(category.id)
                                    screen = "home"
                                },
                                modifier = Modifier.fillMaxWidth(),
                                shape = RoundedCornerShape(17.dp),
                                border = BorderStroke(1.dp,
                                    if (currentCategoryId == category.id) Color(0xFFB8D0F2) else Color(0xFF3B4858))
                            ) {
                                Column(Modifier.fillMaxWidth()) {
                                    Text((if (currentCategoryId == category.id) "✓  " else "")
                                            + category.name,
                                        fontWeight = FontWeight.SemiBold)
                                    Text(category.path,
                                        color = Color(0xFFAAAAAA),
                                        style = MaterialTheme.typography.bodySmall)
                                }
                            }
                        }
                        TextButton(onClick = { screen = "home" }) { Text("Back") }
                    }
                    else -> {
                        Text(
                            if (timerRunning) "A screenshot is scheduled"
                            else "Take a screenshot after a short delay",
                            style = MaterialTheme.typography.bodyMedium,
                            color = Color(0xFFD2D2D2)
                        )
                        if (timerRunning) {
                            Surface(
                                shape = RoundedCornerShape(22.dp),
                                color = Color(0xFF202936),
                                border = BorderStroke(1.dp, Color(0xFF35465B))
                            ) {
                                Column(
                                    Modifier.fillMaxWidth().padding(16.dp),
                                    horizontalAlignment = Alignment.CenterHorizontally
                                ) {
                                    Text("SCREENSHOT IN", color = Color(0xFFBDBDBD),
                                        style = MaterialTheme.typography.labelMedium)
                                    Text("%02d".format(remainingSeconds) + "s",
                                        style = MaterialTheme.typography.displaySmall,
                                        fontWeight = FontWeight.Medium)
                                }
                            }
                            Button(
                                onClick = { onTimerAction(0) },
                                modifier = Modifier.fillMaxWidth(),
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = Color(0xFFE5E5E5),
                                    contentColor = Color(0xFF111111)),
                                shape = RoundedCornerShape(16.dp)
                            ) { Text("Cancel timer") }
                        } else {
                            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                listOf(2, 3, 4, 5).forEach { preset ->
                                    OutlinedButton(
                                        onClick = { selectedSeconds = preset.toString() },
                                        modifier = Modifier.weight(1f),
                                        shape = RoundedCornerShape(14.dp),
                                        border = BorderStroke(1.dp,
                                            if (selectedSeconds == preset.toString()) Color.White else Color(0xFF494949))
                                    ) {
                                        Text(preset.toString(),
                                            color = if (selectedSeconds == preset.toString()) Color.White else Color(0xFFCCCCCC))
                                    }
                                }
                            }
                            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                listOf(6, 7, 8, 9).forEach { preset ->
                                    OutlinedButton(
                                        onClick = { selectedSeconds = preset.toString() },
                                        modifier = Modifier.weight(1f),
                                        shape = RoundedCornerShape(14.dp),
                                        border = BorderStroke(1.dp,
                                            if (selectedSeconds == preset.toString()) Color.White else Color(0xFF494949))
                                    ) {
                                        Text(preset.toString(),
                                            color = if (selectedSeconds == preset.toString()) Color.White else Color(0xFFCCCCCC))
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
                                    disabledContentColor = Color(0xFF888888)),
                                shape = RoundedCornerShape(16.dp)
                            ) { Text("Start timer") }
                        }
                        TextButton(onClick = { screen = "home" }) { Text("Back") }
                    }
                }
            }
        }
    }
}
