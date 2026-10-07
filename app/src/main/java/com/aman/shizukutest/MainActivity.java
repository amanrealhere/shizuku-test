package com.aman.shizukutest;

import android.os.Bundle;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import rikka.shizuku.Shizuku;

public class MainActivity extends AppCompatActivity {

    private static final int SHIZUKU_REQUEST_CODE = 100;

    private TextView statusText;
    private TextView uidText;

    private final Shizuku.OnRequestPermissionResultListener permissionResultListener =
            (requestCode, grantResult) -> {
                if (requestCode == SHIZUKU_REQUEST_CODE) {
                    updateStatus();
                }
            };

    private final Shizuku.OnBinderReceivedListener binderReceivedListener =
            this::updateStatus;

    private final Shizuku.OnBinderDeadListener binderDeadListener =
            this::updateStatus;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        Shizuku.addRequestPermissionResultListener(permissionResultListener);
        Shizuku.addBinderReceivedListener(binderReceivedListener);
        Shizuku.addBinderDeadListener(binderDeadListener);

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(48, 48, 48, 48);

        TextView title = new TextView(this);
        title.setText("Shizuku Test");
        title.setTextSize(28);
        layout.addView(title);

        statusText = new TextView(this);
        statusText.setTextSize(18);
        statusText.setPadding(0, 32, 0, 16);
        layout.addView(statusText);

        uidText = new TextView(this);
        uidText.setTextSize(18);
        uidText.setPadding(0, 0, 0, 32);
        layout.addView(uidText);

        Button permissionButton = new Button(this);
        permissionButton.setText("Request Shizuku Permission");
        permissionButton.setOnClickListener(v -> requestShizukuPermission());
        layout.addView(permissionButton);

        setContentView(layout);

        updateStatus();
    }

    private void updateStatus() {
        boolean binderAvailable = Shizuku.pingBinder();

        if (binderAvailable) {
            statusText.setText("Shizuku binder: AVAILABLE");
            uidText.setText("Shizuku UID: " + Shizuku.getUid());
        } else {
            statusText.setText("Shizuku binder: NOT AVAILABLE");
            uidText.setText("Shizuku UID: unavailable");
        }
    }

    private void requestShizukuPermission() {
        if (!Shizuku.pingBinder()) {
            statusText.setText("Shizuku is not available.");
            return;
        }

        if (Shizuku.checkSelfPermission() == android.content.pm.PackageManager.PERMISSION_GRANTED) {
            statusText.setText("Shizuku permission: GRANTED");
            return;
        }

        Shizuku.requestPermission(SHIZUKU_REQUEST_CODE);
    }

    @Override
    protected void onDestroy() {
        Shizuku.removeRequestPermissionResultListener(permissionResultListener);
        Shizuku.removeBinderReceivedListener(binderReceivedListener);
        Shizuku.removeBinderDeadListener(binderDeadListener);

        super.onDestroy();
    }
}
