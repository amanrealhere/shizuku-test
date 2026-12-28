package com.samsung.android.app.smartcapture.screenrecorder.recorder.core;

import android.media.MediaCodec;

/* JADX INFO: renamed from: com.samsung.android.app.smartcapture.screenrecorder.recorder.core.a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC2434a implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f14403a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ MediaCodec.Callback f14404b;

    public /* synthetic */ RunnableC2434a(MediaCodec.Callback callback, int i11) {
        this.f14403a = i11;
        this.f14404b = callback;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i11 = this.f14403a;
        MediaCodec.Callback callback = this.f14404b;
        switch (i11) {
            case 0:
                ((BaseAudioRecorder.C24255) callback).f14313a.f14285b.m7151p(1101);
                break;
            default:
                ((MP4Recorder.C24305) callback).f14381a.m7151p(1101);
                break;
        }
    }
}
