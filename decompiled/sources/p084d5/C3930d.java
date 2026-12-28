package p084d5;

/* JADX INFO: renamed from: d5.d */
/* JADX INFO: loaded from: classes.dex */
public final class C3930d {

    /* JADX INFO: renamed from: c */
    public static final /* synthetic */ int f20525c = 0;

    /* JADX INFO: renamed from: a */
    public final int f20526a;

    /* JADX INFO: renamed from: b */
    public final int f20527b;

    static {
        new C3930d(-1, -1);
        new C3930d(0, 0);
    }

    public C3930d(int i11, int i12) {
        AbstractC3927a.m11352c((i11 == -1 || i11 >= 0) && (i12 == -1 || i12 >= 0));
        this.f20526a = i11;
        this.f20527b = i12;
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (obj instanceof C3930d) {
            C3930d c3930d = (C3930d) obj;
            if (this.f20526a == c3930d.f20526a && this.f20527b == c3930d.f20527b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i11 = this.f20526a;
        int i12 = i11 << 16;
        return this.f20527b ^ ((i11 >>> 16) | i12);
    }

    public final String toString() {
        return this.f20526a + "x" + this.f20527b;
    }
}
