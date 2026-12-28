package p578y9;

import p600z.C12939g;

/* JADX INFO: renamed from: y9.t0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC12637t0 {
    /* JADX INFO: renamed from: a */
    public static final long m22164a(float[] fArr) {
        float f11 = 0.0f;
        int i11 = 0;
        float f12 = 0.0f;
        while (i11 < fArr.length) {
            int i12 = i11 + 1;
            f11 += fArr[i11];
            i11 += 2;
            f12 += fArr[i12];
        }
        return C12939g.m22436a(f11 / (fArr.length / 2), f12 / (fArr.length / 2));
    }
}
