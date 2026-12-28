package com.samsung.android.app.smartcapture.screenrecorder.profile.view.customview;

import android.graphics.Color;
import com.samsung.android.app.smartcapture.screenrecorder.util.Log;
import com.samsung.android.sdk.cover.ScoverState;

/* JADX INFO: loaded from: classes.dex */
class ChromaKey {

    /* JADX INFO: renamed from: n */
    public static final int f14133n = Color.argb(ScoverState.TYPE_NFC_SMART_COVER, 0, 177, 64);

    /* JADX INFO: renamed from: b */
    public int f14135b;

    /* JADX INFO: renamed from: a */
    public boolean f14134a = false;

    /* JADX INFO: renamed from: c */
    public final float[] f14136c = {0.0f, 0.0f, 0.0f};

    /* JADX INFO: renamed from: d */
    public final float[] f14137d = {0.1f, 0.2f, 0.2f};

    /* JADX INFO: renamed from: e */
    public final float[] f14138e = {0.0f, 0.0f, 0.0f};

    /* JADX INFO: renamed from: f */
    public final float[] f14139f = {0.0f, 0.0f, 0.0f};

    /* JADX INFO: renamed from: g */
    public int f14140g = -1;

    /* JADX INFO: renamed from: h */
    public int f14141h = -1;

    /* JADX INFO: renamed from: i */
    public int f14142i = -1;

    /* JADX INFO: renamed from: j */
    public boolean f14143j = false;

    /* JADX INFO: renamed from: k */
    public boolean f14144k = true;

    /* JADX INFO: renamed from: l */
    public int f14145l = 0;

    /* JADX INFO: renamed from: m */
    public int f14146m = 0;

    /* JADX INFO: renamed from: a */
    public final void m7083a() {
        float[] fArr = this.f14136c;
        float f11 = fArr[0];
        float[] fArr2 = this.f14137d;
        float f12 = f11 - fArr2[0];
        float[] fArr3 = this.f14138e;
        fArr3[0] = f12;
        if (f12 < 0.0f) {
            fArr3[0] = f12 + 1.0f;
        }
        float f13 = fArr[0] + fArr2[0];
        float[] fArr4 = this.f14139f;
        fArr4[0] = f13;
        if (f13 > 1.0f) {
            fArr4[0] = f13 - 1.0f;
        }
        float f14 = fArr[1] - fArr2[1];
        fArr3[1] = f14;
        if (f14 < 0.0f) {
            fArr3[1] = 0.0f;
        }
        float f15 = fArr[1] + fArr2[1];
        fArr4[1] = f15;
        if (f15 > 1.0f) {
            fArr4[1] = 1.0f;
        }
        float f16 = fArr[2] - fArr2[2];
        fArr3[2] = f16;
        if (f16 < 0.0f) {
            fArr3[2] = 0.0f;
        }
        float f17 = fArr[2] + fArr2[2];
        fArr4[2] = f17;
        if (f17 > 1.0f) {
            fArr4[2] = 1.0f;
        }
        Log.m7178d("ChromaKey", "Base h = " + fArr[0] + ", s = " + fArr[1] + ", v = " + fArr[2]);
        Log.m7178d("ChromaKey", "Range h = " + fArr2[0] + ", s = " + fArr2[1] + ", v = " + fArr2[2]);
        Log.m7178d("ChromaKey", "Min h = " + fArr3[0] + ", s = " + fArr3[1] + ", v = " + fArr3[2]);
        Log.m7178d("ChromaKey", "Max h = " + fArr4[0] + ", s = " + fArr4[1] + ", v = " + fArr4[2]);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Enabled = ");
        sb2.append(this.f14134a);
        sb2.append(", auto detection enabled = ");
        sb2.append(this.f14143j);
        sb2.append(", smoothness = 0.08, color R = ");
        sb2.append(Color.red(this.f14135b));
        sb2.append(", G = ");
        sb2.append(Color.green(this.f14135b));
        sb2.append(", B = ");
        sb2.append(Color.blue(this.f14135b));
        sb2.append(", HSV range H = ");
        float[] fArr = this.f14137d;
        sb2.append(fArr[0]);
        sb2.append(", S = ");
        sb2.append(fArr[1]);
        sb2.append(", V = ");
        sb2.append(fArr[2]);
        return sb2.toString();
    }
}
