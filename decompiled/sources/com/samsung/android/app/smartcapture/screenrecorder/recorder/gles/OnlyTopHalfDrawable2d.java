package com.samsung.android.app.smartcapture.screenrecorder.recorder.gles;

import java.nio.FloatBuffer;

/* JADX INFO: loaded from: classes.dex */
public class OnlyTopHalfDrawable2d extends Drawable2d {

    /* JADX INFO: renamed from: i */
    public static final FloatBuffer f14422i = GlUtil.m7164c(new float[]{0.0f, 0.5f, 1.0f, 0.5f, 0.0f, 1.0f, 1.0f, 1.0f});

    @Override // com.samsung.android.app.smartcapture.screenrecorder.recorder.gles.Drawable2d
    /* JADX INFO: renamed from: a */
    public final FloatBuffer mo7158a() {
        return f14422i;
    }
}
