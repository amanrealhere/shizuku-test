package p028b5;

import p084d5.AbstractC3933g;

/* JADX INFO: renamed from: b5.f1 */
/* JADX INFO: loaded from: classes.dex */
public final class C1020f1 {

    /* JADX INFO: renamed from: d */
    public static final C1020f1 f4459d = new C1020f1(1.0f, 0, 0);

    /* JADX INFO: renamed from: e */
    public static final String f4460e;

    /* JADX INFO: renamed from: f */
    public static final String f4461f;

    /* JADX INFO: renamed from: g */
    public static final String f4462g;

    /* JADX INFO: renamed from: a */
    public final int f4463a;

    /* JADX INFO: renamed from: b */
    public final int f4464b;

    /* JADX INFO: renamed from: c */
    public final float f4465c;

    static {
        int i11 = AbstractC3933g.f20530a;
        f4460e = Integer.toString(0, 36);
        f4461f = Integer.toString(1, 36);
        f4462g = Integer.toString(3, 36);
    }

    public C1020f1(float f11, int i11, int i12) {
        this.f4463a = i11;
        this.f4464b = i12;
        this.f4465c = f11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1020f1) {
            C1020f1 c1020f1 = (C1020f1) obj;
            if (this.f4463a == c1020f1.f4463a && this.f4464b == c1020f1.f4464b && this.f4465c == c1020f1.f4465c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Float.floatToRawIntBits(this.f4465c) + ((((217 + this.f4463a) * 31) + this.f4464b) * 31);
    }
}
