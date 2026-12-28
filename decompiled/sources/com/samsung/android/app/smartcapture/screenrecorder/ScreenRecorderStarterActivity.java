package com.samsung.android.app.smartcapture.screenrecorder;

import android.app.SemStatusBarManager;
import android.content.Intent;
import android.os.Bundle;
import com.samsung.android.app.smartcapture.screenrecorder.util.Log;
import p228j.AbstractActivityC5956p;

/* JADX INFO: loaded from: classes.dex */
public class ScreenRecorderStarterActivity extends AbstractActivityC5956p {
    @Override // androidx.fragment.app.AbstractActivityC0464l0, p039c.AbstractActivityC1250l, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Log.m7178d("ScreenRecorderStarterActivity", "onCreate");
        Intent intent = new Intent(this, (Class<?>) ScreenRecorderService.class);
        String action = getIntent().getAction();
        intent.setAction(action);
        if ("com.samsung.android.app.screenrecorder.ACTION_STOP".equals(action)) {
            intent.putExtra("Way to stop", "Quick panel");
        }
        startService(intent);
        SemStatusBarManager semStatusBarManager = (SemStatusBarManager) getSystemService("sem_statusbar");
        if (semStatusBarManager != null) {
            semStatusBarManager.collapsePanels();
        }
        finish();
    }
}
