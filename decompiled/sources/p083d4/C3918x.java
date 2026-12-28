package p083d4;

import p004a3.AbstractC0073a;

/* JADX INFO: renamed from: d4.x */
/* JADX INFO: loaded from: classes.dex */
public final class C3918x {

    /* JADX INFO: renamed from: e */
    public static final C3918x f20502e = new C3918x(0, 0, 0, 0);

    /* JADX INFO: renamed from: a */
    public final int f20503a;

    /* JADX INFO: renamed from: b */
    public final int f20504b;

    /* JADX INFO: renamed from: c */
    public final int f20505c;

    /* JADX INFO: renamed from: d */
    public final int f20506d;

    public C3918x(int i11, int i12, int i13, int i14) {
        this.f20505c = i11;
        this.f20503a = i12;
        this.f20506d = i13;
        this.f20504b = i14;
    }

    /* JADX INFO: renamed from: a */
    public static C3918x m11347a(int i11, int i12, int i13, int i14) {
        return (i11 == 0 && i12 == 0 && i13 == 0 && i14 == 0) ? f20502e : new C3918x(i11, i12, i13, i14);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C3918x.class != obj.getClass()) {
            return false;
        }
        C3918x c3918x = (C3918x) obj;
        return this.f20504b == c3918x.f20504b && this.f20505c == c3918x.f20505c && this.f20506d == c3918x.f20506d && this.f20503a == c3918x.f20503a;
    }

    public final int hashCode() {
        return (((((this.f20505c * 31) + this.f20503a) * 31) + this.f20506d) * 31) + this.f20504b;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ExtraInsets{left=");
        sb2.append(this.f20505c);
        sb2.append(", top=");
        sb2.append(this.f20503a);
        sb2.append(", right=");
        sb2.append(this.f20506d);
        sb2.append(", bottom=");
        return AbstractC0073a.m166r(sb2, this.f20504b, '}');
    }
}
