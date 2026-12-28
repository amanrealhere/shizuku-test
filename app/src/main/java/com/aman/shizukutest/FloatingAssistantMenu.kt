package com.aman.shizukutest

import android.app.Service
import android.graphics.PixelFormat
import android.os.Build
import android.view.Gravity
import android.view.MotionEvent
import android.view.WindowManager
import android.view.animation.DecelerateInterpolator
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.platform.ComposeView
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleOwner
import androidx.lifecycle.LifecycleRegistry
import androidx.lifecycle.setViewTreeLifecycleOwner
import androidx.savedstate.SavedStateRegistry
import androidx.savedstate.SavedStateRegistryController
import androidx.savedstate.SavedStateRegistryOwner
import androidx.savedstate.setViewTreeSavedStateRegistryOwner

/**
 * Owns the short-lived WindowManager window used by the expanded assistant menu.
 *
 * The Compose presentation lives in AssistantMenuContent.kt. Timer execution and
 * category persistence remain in FloatingOverlayService and CaptureCategoryStore.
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
    private var remainingSeconds by mutableStateOf(0)
    private var categories by mutableStateOf(CaptureCategoryStore.getAll(service))
    private var activeCategoryId by mutableStateOf(CaptureCategoryStore.getActiveId(service))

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

        val windowType = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY
        } else {
            WindowManager.LayoutParams.TYPE_PHONE
        }
        val display = windowManager.defaultDisplay
        val windowContext = when {
            Build.VERSION.SDK_INT >= Build.VERSION_CODES.S ->
                service.createWindowContext(display, windowType, null)
            Build.VERSION.SDK_INT >= Build.VERSION_CODES.R ->
                service.createDisplayContext(display).createWindowContext(windowType, null)
            else -> service
        }
        val overlayWindowManager = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
            windowContext.getSystemService(WindowManager::class.java) ?: windowManager
        } else {
            windowManager
        }

        timerRunning = running
        remainingSeconds = remaining.coerceAtLeast(0)
        val categorySnapshot = CaptureCategoryStore.getSnapshot(service)
        categories = categorySnapshot.categories
        activeCategoryId = categorySnapshot.activeCategoryId

        savedStateController.performAttach()
        savedStateController.performRestore(null)
        lifecycleRegistry.handleLifecycleEvent(Lifecycle.Event.ON_CREATE)

        val density = windowContext.resources.displayMetrics.density
        fun dp(value: Int): Int = (value * density).toInt()

        val view = ComposeView(windowContext).apply {
            setViewTreeLifecycleOwner(this@FloatingAssistantMenu)
            setViewTreeSavedStateRegistryOwner(this@FloatingAssistantMenu)
            setBackgroundColor(android.graphics.Color.TRANSPARENT)
            setOnTouchListener { _, event ->
                if (event.actionMasked == MotionEvent.ACTION_OUTSIDE) {
                    onDismiss()
                    true
                } else {
                    false
                }
            }
            setContent {
                AppTheme {
                    AssistantMenuContent(
                        timerRunning = timerRunning,
                        remainingSeconds = remainingSeconds,
                        categories = categories,
                        activeCategoryId = activeCategoryId,
                        maxWidthDp = ((displayWidth - dp(16)) / density).coerceAtLeast(240f),
                        maxHeightDp = ((displayHeight - dp(24)) / density).coerceAtLeast(280f),
                        onTimerAction = onTimerAction,
                        onCaptureNow = onCaptureNow,
                        onCategorySelected = onCategorySelected,
                        onDismiss = onDismiss
                    )
                }
            }
        }

        val menuWidth = minOf(dp(360), (displayWidth - dp(24)).coerceAtLeast(dp(260)))
        val menuHeightEstimate = minOf(dp(600), (displayHeight - dp(32)).coerceAtLeast(dp(300)))
        val fitsToRight = anchorX + dp(56) + dp(12) + menuWidth <= displayWidth
        val preferredX = if (fitsToRight) anchorX + dp(60) else anchorX - menuWidth - dp(12)
        val maximumX = (displayWidth - menuWidth - dp(8)).coerceAtLeast(dp(8))
        val x = preferredX.coerceIn(dp(8), maximumX)
        val centeredY = anchorY - (menuHeightEstimate / 3)
        val y = centeredY.coerceIn(
            dp(8),
            (displayHeight - menuHeightEstimate - dp(8)).coerceAtLeast(dp(8))
        )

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

    fun updateCategoryState(snapshot: CaptureCategoryStore.Snapshot) {
        categories = snapshot.categories
        activeCategoryId = snapshot.activeCategoryId
    }

    fun updateTimerState(running: Boolean, remaining: Int) {
        timerRunning = running
        remainingSeconds = remaining.coerceAtLeast(0)
        // Compose observes these state holders and redraws the visible timer.
    }

    fun dismiss() {
        val view = composeView ?: return
        composeView = null
        try {
            (activeWindowManager ?: windowManager).removeView(view)
        } catch (_: Exception) {
            // The window may already have been detached by the system.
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
