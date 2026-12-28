package com.samsung.android.app.smartcapture.screenrecorder.recorder.gles;

import android.graphics.RectF;
import java.nio.FloatBuffer;

/* JADX INFO: loaded from: classes.dex */
public class SelectedAreaDrawable2d extends Drawable2d {

    /* JADX INFO: renamed from: j */
    public static final float[] f14423j = {0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f};

    /* JADX INFO: renamed from: i */
    public final FloatBuffer f14424i;

    public SelectedAreaDrawable2d(Drawable2d.Prefab prefab, RectF rectF) {
        super(prefab);
        float f11 = rectF.left;
        float[] fArr = f14423j;
        fArr[0] = f11;
        float f12 = rectF.bottom;
        fArr[1] = 1.0f - f12;
        float f13 = rectF.right;
        fArr[2] = f13;
        fArr[3] = 1.0f - f12;
        fArr[4] = f11;
        float f14 = rectF.top;
        fArr[5] = 1.0f - f14;
        fArr[6] = f13;
        fArr[7] = 1.0f - f14;
        this.f14424i = GlUtil.m7164c(fArr);
    }

    @Override // com.samsung.android.app.smartcapture.screenrecorder.recorder.gles.Drawable2d
    /* JADX INFO: renamed from: a */
    public final FloatBuffer mo7158a() {
        return this.f14424i;
    }
}
