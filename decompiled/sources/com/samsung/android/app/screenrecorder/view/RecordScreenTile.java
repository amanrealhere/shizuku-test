package com.samsung.android.app.screenrecorder.view;

import android.content.Intent;
import android.database.ContentObserver;
import android.os.Bundle;
import android.os.IBinder;
import android.service.quicksettings.Tile;
import android.service.quicksettings.TileService;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.baseutil.analytics.SamsungAnalyticsUtils;
import com.samsung.android.app.smartcapture.baseutil.analytics.SmartCaptureSamsungAnalyticsUtils;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import com.samsung.android.app.smartcapture.baseutil.log.MilliWatch;
import com.samsung.android.app.smartcapture.screenrecorder.ScreenRecorderService;
import com.samsung.android.app.smartcapture.screenrecorder.provider.ScreenRecorderProvider;
import com.samsung.android.app.smartcapture.screenrecorder.util.Log;
import com.samsung.android.app.smartcapture.screenrecorder.util.ScreenRecorderUtils;
import java.util.HashMap;
import p015ak.RunnableC0272g;

/* JADX INFO: loaded from: classes.dex */
public class RecordScreenTile extends TileService {
    private static final String TAG = "RecordScreenTile";
    private boolean mIsServiceRunning;
    private boolean mIsObserverRegistered = false;
    private final ContentObserver mRecordingStateObserver = new ContentObserver(null) { // from class: com.samsung.android.app.screenrecorder.view.RecordScreenTile.1
        @Override // android.database.ContentObserver
        public void onChange(boolean selfChange) {
            Bundle bundleCall = RecordScreenTile.this.getContentResolver().call(ScreenRecorderProvider.f14202s, "getScreenRecorderStatus()", (String) null, (Bundle) null);
            if (bundleCall != null) {
                int i11 = bundleCall.getInt("screen_recorder_status");
                Log.m7178d(RecordScreenTile.TAG, "onChangeRecordingState: " + i11);
                if (i11 == 1) {
                    RecordScreenTile.this.setRecordingState(true);
                    RecordScreenTile.this.mIsServiceRunning = true;
                } else if (i11 == 0) {
                    RecordScreenTile.this.setRecordingState(false);
                    RecordScreenTile.this.mIsServiceRunning = false;
                }
            }
        }
    };

    private void closePanelAndStartRecording(boolean isDeviceUnlocked) {
        ScreenRecorderUtils.m7196b(this);
        ScreenRecorderUtils.m7210p(this, true, isDeviceUnlocked);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onClick$0() {
        closePanelAndStartRecording(true);
    }

    private void registerObserver() {
        Log.m7178d(TAG, "registerObserver");
        this.mIsObserverRegistered = true;
        getContentResolver().registerContentObserver(ScreenRecorderProvider.f14202s, false, this.mRecordingStateObserver);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setRecordingState(boolean enable) {
        Log.m7178d(TAG, "setRecordingState : " + enable);
        Tile qsTile = getQsTile();
        if (qsTile == null) {
            Log.m7176b(TAG, "setRecordingState: tile is null");
        } else {
            qsTile.setState(enable ? 2 : 1);
            qsTile.updateTile();
        }
    }

    private void unregisterObserver() {
        Log.m7178d(TAG, "unregisterObserver");
        if (this.mIsObserverRegistered) {
            getContentResolver().unregisterContentObserver(this.mRecordingStateObserver);
            this.mIsObserverRegistered = false;
        }
    }

    @Override // android.service.quicksettings.TileService, android.app.Service
    public IBinder onBind(Intent intent) {
        Log.m7178d(TAG, "onBind");
        IBinder iBinderOnBind = super.onBind(intent);
        boolean zM6333p0 = DeviceUtils.m6333p0(getApplicationContext(), ScreenRecorderService.class.getName());
        Tile qsTile = getQsTile();
        if (qsTile != null) {
            CharSequence text = getText(R.string.screen_recorder_tile);
            Log.m7178d(TAG, " onBind, Screen recorder tile label: " + ((Object) text));
            qsTile.setLabel(text);
            qsTile.updateTile();
            setRecordingState(zM6333p0);
        }
        return iBinderOnBind;
    }

    @Override // android.service.quicksettings.TileService
    public void onClick() {
        Log.m7178d(TAG, "onClick");
        MilliWatch milliWatch = new MilliWatch();
        if (!ScreenRecorderUtils.m7205k(this)) {
            Log.m7178d(TAG, "Changing setting is not allowed");
            return;
        }
        if (DeviceUtils.m6333p0(this, ScreenRecorderService.class.getName())) {
            Log.m7178d(TAG, "onClick, stop service");
            ScreenRecorderUtils.m7212r(this);
            setRecordingState(false);
        } else {
            Log.m7178d(TAG, "onClick, start service");
            if (isLocked()) {
                unlockAndRun(new RunnableC0272g(7, this));
            } else {
                closePanelAndStartRecording(false);
            }
        }
        milliWatch.m6519a("[SC_SR_PF_ST][TS_onClick]");
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        Log.m7178d(TAG, "onCreate");
        registerObserver();
    }

    @Override // android.service.quicksettings.TileService, android.app.Service
    public void onDestroy() {
        Log.m7178d(TAG, "onDestroy");
        unregisterObserver();
        super.onDestroy();
    }

    @Override // android.service.quicksettings.TileService
    public void onStartListening() {
        Log.m7178d(TAG, "onStartListening");
        super.onStartListening();
        Tile qsTile = getQsTile();
        if (qsTile == null) {
            return;
        }
        this.mIsServiceRunning = DeviceUtils.m6333p0(getApplicationContext(), ScreenRecorderService.class.getName());
        Log.m7178d(TAG, "onStartListening, mIsServiceRunning is " + this.mIsServiceRunning);
        qsTile.setState(this.mIsServiceRunning ? 2 : 1);
        CharSequence text = getText(R.string.screen_recorder_tile);
        Log.m7178d(TAG, "onStartListening: Screen recorder tile label: " + ((Object) text));
        qsTile.setLabel(text);
        qsTile.updateTile();
    }

    @Override // android.service.quicksettings.TileService
    public void onStopListening() {
        Log.m7178d(TAG, "onStopListening");
        super.onStopListening();
    }

    @Override // android.service.quicksettings.TileService
    public void onTileAdded() {
        Log.m7178d(TAG, "Screen Recorder quick button is added");
        super.onTileAdded();
    }

    @Override // android.service.quicksettings.TileService
    public void onTileRemoved() {
        Log.m7178d(TAG, "Screen Recorder quick button is removed");
        super.onTileRemoved();
    }

    public Intent semGetSettingsIntent() {
        Intent intent;
        Log.m7178d(TAG, "semGetSettingsIntent -- long press");
        if (!ScreenRecorderUtils.m7205k(this)) {
            return null;
        }
        HashMap map = SamsungAnalyticsUtils.f12841a;
        SmartCaptureSamsungAnalyticsUtils.m6200f("238");
        if (DeviceUtils.m6317h0(getApplicationContext())) {
            intent = new Intent("com.samsung.android.settings.SETTINGS_EMBED_DEEP_LINK_ACTIVITY");
            Intent intent2 = new Intent("com.samsung.android.app.START_SETTINGS");
            intent.addFlags(603979776);
            intent.putExtra("android.provider.extra.SETTINGS_EMBEDDED_DEEP_LINK_INTENT_URI", intent2.toUri(1));
            intent.putExtra("android.provider.extra.SETTINGS_EMBEDDED_DEEP_LINK_HIGHLIGHT_MENU_KEY", "top_level_display");
        } else {
            intent = new Intent("com.samsung.android.app.START_SETTINGS");
        }
        intent.putExtra("key_from", "from_quick_panel");
        return intent;
    }

    public boolean semIsToggleButtonExists() {
        return false;
    }
}
