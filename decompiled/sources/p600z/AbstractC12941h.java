package p600z;

import mu.AbstractC7329l;

/* JADX INFO: renamed from: z.h */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC12941h {

    /* JADX INFO: renamed from: a */
    public static final float[] f47863a;

    static {
        long[] jArr = AbstractC12934d0.f47848a;
        int iM22422d = AbstractC12934d0.m22422d(0);
        int iMax = iM22422d > 0 ? Math.max(7, AbstractC12934d0.m22421c(iM22422d)) : 0;
        if (iMax != 0) {
            jArr = new long[((iMax + 15) & (-8)) >> 3];
            AbstractC7329l.m15702s(jArr);
        }
        int i11 = iMax >> 3;
        long j11 = 255 << ((iMax & 7) << 3);
        jArr[i11] = (jArr[i11] & (~j11)) | j11;
        float[] fArr = new float[iMax];
        f47863a = new float[0];
    }
}
