package p301m3;

import android.graphics.Insets;
import p004a3.AbstractC0073a;

/* JADX INFO: renamed from: m3.d */
/* JADX INFO: loaded from: classes.dex */
public final class C7141d {

    /* JADX INFO: renamed from: e */
    public static final C7141d f30399e = new C7141d(0, 0, 0, 0);

    /* JADX INFO: renamed from: a */
    public final int f30400a;

    /* JADX INFO: renamed from: b */
    public final int f30401b;

    /* JADX INFO: renamed from: c */
    public final int f30402c;

    /* JADX INFO: renamed from: d */
    public final int f30403d;

    public C7141d(int i11, int i12, int i13, int i14) {
        this.f30400a = i11;
        this.f30401b = i12;
        this.f30402c = i13;
        this.f30403d = i14;
    }

    /* JADX INFO: renamed from: a */
    public static C7141d m15476a(C7141d c7141d, C7141d c7141d2) {
        return m15477b(Math.max(c7141d.f30400a, c7141d2.f30400a), Math.max(c7141d.f30401b, c7141d2.f30401b), Math.max(c7141d.f30402c, c7141d2.f30402c), Math.max(c7141d.f30403d, c7141d2.f30403d));
    }

    /* JADX INFO: renamed from: b */
    public static C7141d m15477b(int i11, int i12, int i13, int i14) {
        return (i11 == 0 && i12 == 0 && i13 == 0 && i14 == 0) ? f30399e : new C7141d(i11, i12, i13, i14);
    }

    /* JADX INFO: renamed from: c */
    public static C7141d m15478c(Insets insets) {
        return m15477b(insets.left, insets.top, insets.right, insets.bottom);
    }

    /* JADX INFO: renamed from: d */
    public final Insets m15479d() {
        return Insets.of(this.f30400a, this.f30401b, this.f30402c, this.f30403d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C7141d.class != obj.getClass()) {
            return false;
        }
        C7141d c7141d = (C7141d) obj;
        return this.f30403d == c7141d.f30403d && this.f30400a == c7141d.f30400a && this.f30402c == c7141d.f30402c && this.f30401b == c7141d.f30401b;
    }

    public final int hashCode() {
        return (((((this.f30400a * 31) + this.f30401b) * 31) + this.f30402c) * 31) + this.f30403d;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Insets{left=");
        sb2.append(this.f30400a);
        sb2.append(", top=");
        sb2.append(this.f30401b);
        sb2.append(", right=");
        sb2.append(this.f30402c);
        sb2.append(", bottom=");
        return AbstractC0073a.m166r(sb2, this.f30403d, '}');
    }
}
