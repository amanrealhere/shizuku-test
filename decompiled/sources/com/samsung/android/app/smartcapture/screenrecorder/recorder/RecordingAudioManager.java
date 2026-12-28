package com.samsung.android.app.smartcapture.screenrecorder.recorder;

import android.view.ContextThemeWrapper;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.screenrecorder.util.Log;

/* JADX INFO: loaded from: classes.dex */
public class RecordingAudioManager {

    /* JADX INFO: renamed from: a */
    public int f14223a;

    /* JADX INFO: renamed from: b */
    public int f14224b;

    /* JADX INFO: renamed from: c */
    public final ContextThemeWrapper f14225c;

    public RecordingAudioManager(ContextThemeWrapper contextThemeWrapper) {
        this.f14225c = new ContextThemeWrapper(contextThemeWrapper.getApplicationContext(), R.style.AppTheme);
    }

    /* JADX INFO: renamed from: a */
    public final int m7109a() {
        Log.m7178d("RecordingAudioManager", "getAudioOutputType: mAudioOutputType is " + this.f14223a);
        return this.f14223a;
    }
}
