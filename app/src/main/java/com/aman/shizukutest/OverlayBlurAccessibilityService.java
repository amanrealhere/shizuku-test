package com.aman.shizukutest;

import android.accessibilityservice.AccessibilityService;
import android.accessibilityservice.AccessibilityServiceInfo;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.Display;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityWindowInfo;

import java.util.List;

/**
 * Supplies pixels from the app window directly underneath the floating camera
 * control. It is used only to render the icon's local frosted-glass background.
 */
public class OverlayBlurAccessibilityService extends AccessibilityService {
    private static final String TAG = "OverlayGlass";
    private static final long REFRESH_INTERVAL_MS = 650L;
    private final Handler handler = new Handler(Looper.getMainLooper());
    private boolean requestInFlight;

    private final Runnable refresh = new Runnable() {
        @Override public void run() {
            if (Build.VERSION.SDK_INT < 34 || !FloatingOverlayService.isOverlayVisible()) {
                handler.postDelayed(this, REFRESH_INTERVAL_MS);
                return;
            }
            requestUnderlyingWindow();
            handler.postDelayed(this, REFRESH_INTERVAL_MS);
        }
    };

    @Override public void onServiceConnected() {
        super.onServiceConnected();
        AccessibilityServiceInfo info = getServiceInfo();
        if (info != null) {
            info.flags |= AccessibilityServiceInfo.FLAG_RETRIEVE_INTERACTIVE_WINDOWS;
            setServiceInfo(info);
        }
        handler.removeCallbacks(refresh);
        handler.post(refresh);
        Log.i(TAG, "Overlay glass accessibility service connected");
    }

    @Override public void onAccessibilityEvent(AccessibilityEvent event) {
        // Window events are intentionally not inspected; only visible window
        // geometry is used to locate the app surface under the floating icon.
    }

    @Override public void onInterrupt() {
        handler.removeCallbacks(refresh);
        requestInFlight = false;
    }

    private void requestUnderlyingWindow() {
        if (requestInFlight || Build.VERSION.SDK_INT < 34) return;
        Rect overlay = FloatingOverlayService.getOverlayScreenBounds();
        if (overlay == null || overlay.isEmpty()) return;

        AccessibilityWindowInfo target = null;
        List<AccessibilityWindowInfo> windows = getWindows();
        if (windows == null) return;
        int centerX = overlay.centerX();
        int centerY = overlay.centerY();
        for (AccessibilityWindowInfo window : windows) {
            if (window == null || window.getType() != AccessibilityWindowInfo.TYPE_APPLICATION) continue;
            Rect bounds = new Rect();
            window.getBoundsInScreen(bounds);
            if (!bounds.contains(centerX, centerY)) continue;
            target = window;
            break;
        }
        if (target == null) return;

        Rect windowBounds = new Rect();
        target.getBoundsInScreen(windowBounds);
        final int windowId = target.getId();
        requestInFlight = true;
        try {
            takeScreenshotOfWindow(windowId, getMainExecutor(),
                    new TakeScreenshotCallback() {
                        @Override public void onSuccess(ScreenshotResult result) {
                            requestInFlight = false;
                            Bitmap bitmap = null;
                            try {
                                if (result.getHardwareBuffer() != null) {
                                    bitmap = Bitmap.wrapHardwareBuffer(
                                            result.getHardwareBuffer(), result.getColorSpace());
                                    if (bitmap != null) {
                                        Bitmap software = bitmap.copy(Bitmap.Config.ARGB_8888, false);
                                        bitmap.recycle();
                                        bitmap = null;
                                        if (software != null) {
                                            FloatingOverlayService.updateOverlayBlur(software, windowBounds);
                                            software.recycle();
                                        }
                                    }
                                }
                            } catch (Throwable error) {
                                Log.w(TAG, "Could not prepare the overlay glass sample", error);
                            } finally {
                                if (bitmap != null && !bitmap.isRecycled()) bitmap.recycle();
                                if (result.getHardwareBuffer() != null) result.getHardwareBuffer().close();
                            }
                        }

                        @Override public void onFailure(int errorCode) {
                            requestInFlight = false;
                            if (errorCode != 3) {
                                Log.d(TAG, "Underlying window screenshot unavailable: " + errorCode);
                            }
                        }
                    });
        } catch (RuntimeException error) {
            requestInFlight = false;
            Log.w(TAG, "Could not request underlying window pixels", error);
        }
    }

    @Override public void onDestroy() {
        handler.removeCallbacksAndMessages(null);
        super.onDestroy();
    }
}
