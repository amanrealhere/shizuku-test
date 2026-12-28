package p028b5;

import p084d5.AbstractC3933g;

/* JADX INFO: renamed from: b5.c */
/* JADX INFO: loaded from: classes.dex */
public final class C1009c {

    /* JADX INFO: renamed from: f */
    public static final C1009c f4242f = new C1009c(0, 0, 1, 1, 0);

    /* JADX INFO: renamed from: g */
    public static final String f4243g;

    /* JADX INFO: renamed from: h */
    public static final String f4244h;

    /* JADX INFO: renamed from: i */
    public static final String f4245i;

    /* JADX INFO: renamed from: j */
    public static final String f4246j;

    /* JADX INFO: renamed from: k */
    public static final String f4247k;

    /* JADX INFO: renamed from: a */
    public final int f4248a;

    /* JADX INFO: renamed from: b */
    public final int f4249b;

    /* JADX INFO: renamed from: c */
    public final int f4250c;

    /* JADX INFO: renamed from: d */
    public final int f4251d;

    /* JADX INFO: renamed from: e */
    public final int f4252e;

    static {
        int i11 = AbstractC3933g.f20530a;
        f4243g = Integer.toString(0, 36);
        f4244h = Integer.toString(1, 36);
        f4245i = Integer.toString(2, 36);
        f4246j = Integer.toString(3, 36);
        f4247k = Integer.toString(4, 36);
    }

    public C1009c(int i11, int i12, int i13, int i14, int i15) {
        this.f4248a = i11;
        this.f4249b = i12;
        this.f4250c = i13;
        this.f4251d = i14;
        this.f4252e = i15;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C1009c.class == obj.getClass()) {
            C1009c c1009c = (C1009c) obj;
            if (this.f4248a == c1009c.f4248a && this.f4249b == c1009c.f4249b && this.f4250c == c1009c.f4250c && this.f4251d == c1009c.f4251d && this.f4252e == c1009c.f4252e) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((((((527 + this.f4248a) * 31) + this.f4249b) * 31) + this.f4250c) * 31) + this.f4251d) * 31) + this.f4252e;
    }
}
