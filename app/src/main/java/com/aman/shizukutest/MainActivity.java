package com.aman.shizukutest;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.media.MediaScannerConnection;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.SystemClock;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

import rikka.shizuku.Shizuku;

public class MainActivity extends AppCompatActivity {

    private static final int SHIZUKU_REQUEST_CODE = 100;

    private static final String SCREENSHOT_DIRECTORY =
            "/storage/emulated/0/Pictures/Screenshot Test";

    private TextView statusText;
    private TextView uidText;
    private TextView captureText;

    private volatile long screenshotStartNanos;
    private volatile long scheduleStartNanos;
    private volatile long bindStartNanos;
    private volatile long userServiceConnectedNanos;
    private volatile long screenshotCallStartNanos;
    private volatile long screenshotReturnNanos;

    private final Handler mainHandler =
            new Handler(Looper.getMainLooper());

    private IScreenshotUserService screenshotUserService;

    private final ServiceConnection userServiceConnection =
            new ServiceConnection() {

                @Override
                public void onServiceConnected(
                        ComponentName componentName,
                        IBinder binder) {

                    screenshotUserService =
                            IScreenshotUserService.Stub
                                    .asInterface(binder);

                    userServiceConnectedNanos =
                            SystemClock.elapsedRealtimeNanos();

                    runScreenshot();
                }

                @Override
                public void onServiceDisconnected(
                        ComponentName componentName) {

                    screenshotUserService = null;
                }
            };

    private final Shizuku.OnRequestPermissionResultListener
            permissionResultListener =
            (requestCode, grantResult) -> {

                if (requestCode == SHIZUKU_REQUEST_CODE) {
                    updateStatus();

                    if (grantResult == android.content.pm.PackageManager.PERMISSION_GRANTED) {
                        scheduleScreenshot();
                    }
                }
            };

    private final Shizuku.OnBinderReceivedListener
            binderReceivedListener =
            this::updateStatus;

    private final Shizuku.OnBinderDeadListener
            binderDeadListener =
            this::updateStatus;

    private final Shizuku.UserServiceArgs userServiceArgs =
            new Shizuku.UserServiceArgs(
                    new ComponentName(
                            "com.aman.shizukutest",
                            ScreenshotUserService.class.getName()
                    )
            )
                    .daemon(false)
                    .processNameSuffix("screenshot")
                    .tag("ScreenshotUserService");

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        Shizuku.addRequestPermissionResultListener(
                permissionResultListener
        );

        Shizuku.addBinderReceivedListener(
                binderReceivedListener
        );

        Shizuku.addBinderDeadListener(
                binderDeadListener
        );

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(48, 48, 48, 48);

        TextView title = new TextView(this);
        title.setText("Screenshot Test");
        title.setTextSize(28);
        layout.addView(title);

        statusText = new TextView(this);
        statusText.setTextSize(18);
        statusText.setPadding(0, 32, 0, 16);
        layout.addView(statusText);

        uidText = new TextView(this);
        uidText.setTextSize(18);
        uidText.setPadding(0, 0, 0, 16);
        layout.addView(uidText);

        Button permissionButton = new Button(this);
        permissionButton.setText("Request Shizuku Permission");
        permissionButton.setOnClickListener(
                v -> requestShizukuPermission()
        );
        layout.addView(permissionButton);

        Button screenshotButton = new Button(this);
        screenshotButton.setText("Take Screenshot");
        screenshotButton.setOnClickListener(
                v -> {
                    screenshotStartNanos =
                            SystemClock.elapsedRealtimeNanos();
                    scheduleScreenshot();
                }
        );
        layout.addView(screenshotButton);

        captureText = new TextView(this);
        captureText.setTextSize(18);
        captureText.setPadding(0, 24, 0, 0);
        captureText.setTextIsSelectable(true);
        captureText.setText("Screenshot: READY");
        layout.addView(captureText);

        setContentView(layout);

        updateStatus();
    }

    private void updateStatus() {
        boolean binderAvailable = Shizuku.pingBinder();

        if (binderAvailable) {
            statusText.setText(
                    "Shizuku binder: AVAILABLE"
            );

            uidText.setText(
                    "Shizuku UID: " + Shizuku.getUid()
            );

        } else {
            statusText.setText(
                    "Shizuku binder: NOT AVAILABLE"
            );

            uidText.setText(
                    "Shizuku UID: unavailable"
            );
        }
    }

    private void requestShizukuPermission() {

        if (!Shizuku.pingBinder()) {
            statusText.setText(
                    "Shizuku is not available."
            );
            return;
        }

        if (Shizuku.checkSelfPermission()
                == android.content.pm.PackageManager.PERMISSION_GRANTED) {

            statusText.setText(
                    "Shizuku permission: GRANTED"
            );

            return;
        }

        Shizuku.requestPermission(
                SHIZUKU_REQUEST_CODE
        );
    }

    private void scheduleScreenshot() {

        scheduleStartNanos =
                SystemClock.elapsedRealtimeNanos();

        if (!Shizuku.pingBinder()) {
            captureText.setText(
                    "Screenshot: Shizuku unavailable"
            );
            return;
        }

        if (Shizuku.checkSelfPermission()
                != android.content.pm.PackageManager.PERMISSION_GRANTED) {

            captureText.setText(
                    "Screenshot: Shizuku permission required"
            );

            requestShizukuPermission();
            return;
        }

        captureText.setText(
                "Screenshot: capturing..."
        );

        if (screenshotUserService != null) {
            runScreenshot();
        } else {
            startUserService();
        }
    }

    private void startUserService() {

        if (!Shizuku.pingBinder()) {
            captureText.setText(
                    "Screenshot: Shizuku unavailable"
            );
            return;
        }

        if (Shizuku.checkSelfPermission()
                != android.content.pm.PackageManager.PERMISSION_GRANTED) {

            captureText.setText(
                    "Screenshot: Shizuku permission lost"
            );
            return;
        }

        captureText.setText(
                "Screenshot: connecting to Shizuku..."
        );

        try {
            bindStartNanos =
                    SystemClock.elapsedRealtimeNanos();

            Shizuku.bindUserService(
                    userServiceArgs,
                    userServiceConnection
            );

        } catch (Exception e) {

            captureText.setText(
                    "Screenshot: bind failed: "
                            + e.getClass().getSimpleName()
                            + ": "
                            + e.getMessage()
            );
        }
    }

    private void runScreenshot() {

        if (screenshotUserService == null) {
            captureText.setText(
                    "Screenshot: UserService unavailable"
            );
            return;
        }

        captureText.setText(
                "Screenshot: capturing..."
        );

        final String filename =
                "Screenshot_"
                        + new SimpleDateFormat(
                                "yyyyMMdd_HHmmss_SSS",
                                Locale.US
                        ).format(new Date())
                        + ".png";

        final String path =
                SCREENSHOT_DIRECTORY
                        + "/"
                        + filename;

        new Thread(() -> {

            String result;

            try {
                screenshotCallStartNanos =
                        SystemClock.elapsedRealtimeNanos();

                result =
                        screenshotUserService
                                .takeScreenshot(path);

                screenshotReturnNanos =
                        SystemClock.elapsedRealtimeNanos();

            } catch (Exception e) {

                screenshotReturnNanos =
                        SystemClock.elapsedRealtimeNanos();

                result =
                        "Exception: "
                                + e.getClass()
                                .getSimpleName()
                                + ": "
                                + e.getMessage();
            }

            final String finalResult = result;

            mainHandler.post(() -> {

                if (finalResult.startsWith("SUCCESS\n")) {

                    long uiReceivedNanos =
                            SystemClock.elapsedRealtimeNanos();

                    long buttonToSchedule =
                            scheduleStartNanos
                                    - screenshotStartNanos;

                    long buttonToBind =
                            bindStartNanos
                                    - screenshotStartNanos;

                    long buttonToConnected =
                            userServiceConnectedNanos
                                    - screenshotStartNanos;

                    long connectedToCall =
                            screenshotCallStartNanos
                                    - userServiceConnectedNanos;

                    long callToReturn =
                            screenshotReturnNanos
                                    - screenshotCallStartNanos;

                    long buttonToReturn =
                            screenshotReturnNanos
                                    - screenshotStartNanos;

                    long returnToUi =
                            uiReceivedNanos
                                    - screenshotReturnNanos;

                    long buttonToUi =
                            uiReceivedNanos
                                    - screenshotStartNanos;

                    String report =
                            "===== SCREENSHOT TIMING REPORT =====\n"
                                    + "File: " + path + "\n"
                                    + "Result: SUCCESS\n\n"
                                    + "MAIN APP TIMING\n"
                                    + "Button → scheduleScreenshot(): "
                                    + formatMilliseconds(buttonToSchedule)
                                    + " ms\n"
                                    + "Button → bindUserService(): "
                                    + formatMilliseconds(buttonToBind)
                                    + " ms\n"
                                    + "Button → UserService connected: "
                                    + formatMilliseconds(buttonToConnected)
                                    + " ms\n"
                                    + "UserService connected → IPC call: "
                                    + formatMilliseconds(connectedToCall)
                                    + " ms\n"
                                    + "IPC call → UserService return: "
                                    + formatMilliseconds(callToReturn)
                                    + " ms\n"
                                    + "Button → SUCCESS returned: "
                                    + formatMilliseconds(buttonToReturn)
                                    + " ms\n"
                                    + "SUCCESS → UI update: "
                                    + formatMilliseconds(returnToUi)
                                    + " ms\n"
                                    + "Button → UI result: "
                                    + formatMilliseconds(buttonToUi)
                                    + " ms\n\n"
                                    + "USER SERVICE REPORT\n"
                                    + finalResult
                                    + "\n"
                                    + "====================================";

                    captureText.setText(report);

                    MediaScannerConnection.scanFile(
                            this,
                            new String[]{path},
                            new String[]{"image/png"},
                            null
                    );

                } else {

                    captureText.setText(
                            "Screenshot: FAILED\n"
                                    + finalResult
                    );
                }

            });

        }).start();
    }

    private static String formatMilliseconds(long nanos) {
        return String.format(
                Locale.US,
                "%.3f",
                nanos / 1_000_000.0
        );
    }

    private void disconnectUserService() {

        if (screenshotUserService != null) {
            screenshotUserService = null;
        }

        try {
            Shizuku.unbindUserService(
                    userServiceArgs,
                    userServiceConnection,
                    true
            );
        } catch (Exception ignored) {
        }
    }

    @Override
    protected void onDestroy() {

        mainHandler.removeCallbacksAndMessages(null);

        try {
            Shizuku.unbindUserService(
                    userServiceArgs,
                    userServiceConnection,
                    true
            );
        } catch (Exception ignored) {
        }

        Shizuku.removeRequestPermissionResultListener(
                permissionResultListener
        );

        Shizuku.removeBinderReceivedListener(
                binderReceivedListener
        );

        Shizuku.removeBinderDeadListener(
                binderDeadListener
        );

        super.onDestroy();
    }
}
