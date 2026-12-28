package p028b5;

import p084d5.AbstractC3933g;

/* JADX INFO: renamed from: b5.a1 */
/* JADX INFO: loaded from: classes.dex */
public final class C1005a1 {

    /* JADX INFO: renamed from: d */
    public static final C1005a1 f4183d = new C1005a1(new C1060z0());

    /* JADX INFO: renamed from: e */
    public static final String f4184e;

    /* JADX INFO: renamed from: f */
    public static final String f4185f;

    /* JADX INFO: renamed from: g */
    public static final String f4186g;

    /* JADX INFO: renamed from: a */
    public final int f4187a;

    /* JADX INFO: renamed from: b */
    public final boolean f4188b;

    /* JADX INFO: renamed from: c */
    public final boolean f4189c;

    static {
        int i11 = AbstractC3933g.f20530a;
        f4184e = Integer.toString(1, 36);
        f4185f = Integer.toString(2, 36);
        f4186g = Integer.toString(3, 36);
    }

    public C1005a1(C1060z0 c1060z0) {
        this.f4187a = c1060z0.f4794a;
        this.f4188b = c1060z0.f4795b;
        this.f4189c = c1060z0.f4796c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C1005a1.class == obj.getClass()) {
            C1005a1 c1005a1 = (C1005a1) obj;
            if (this.f4187a == c1005a1.f4187a && this.f4188b == c1005a1.f4188b && this.f4189c == c1005a1.f4189c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((this.f4187a + 31) * 31) + (this.f4188b ? 1 : 0)) * 31) + (this.f4189c ? 1 : 0);
    }
}
