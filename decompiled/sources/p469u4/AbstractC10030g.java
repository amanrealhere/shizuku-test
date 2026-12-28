package p469u4;

import p600z.C12939g;

/* JADX INFO: renamed from: u4.g */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC10030g {

    /* JADX INFO: renamed from: a */
    public static final long f41049a = C12939g.m22436a(0.0f, 0.0f);

    /* JADX INFO: renamed from: b */
    public static final float f41050b = 3.1415927f;

    /* JADX INFO: renamed from: a */
    public static final long m19304a(float f11, float f12) {
        float fSqrt = (float) Math.sqrt((f12 * f12) + (f11 * f11));
        if (fSqrt > 0.0f) {
            return C12939g.m22436a(f11 / fSqrt, f12 / fSqrt);
        }
        throw new IllegalArgumentException("Required distance greater than zero");
    }

    /* JADX INFO: renamed from: b */
    public static final float m19305b(float f11, float f12, float f13) {
        return (f13 * f12) + ((1 - f13) * f11);
    }
}
