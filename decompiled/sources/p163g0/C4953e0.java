package p163g0;

import p004a3.AbstractC0073a;

/* JADX INFO: renamed from: g0.e0 */
/* JADX INFO: loaded from: classes.dex */
public final class C4953e0 {

    /* JADX INFO: renamed from: a */
    public final int f23475a;

    /* JADX INFO: renamed from: b */
    public final int f23476b;

    /* JADX INFO: renamed from: c */
    public final int f23477c;

    /* JADX INFO: renamed from: d */
    public final int f23478d;

    public C4953e0(int i11, int i12, int i13, int i14) {
        this.f23475a = i11;
        this.f23476b = i12;
        this.f23477c = i13;
        this.f23478d = i14;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4953e0)) {
            return false;
        }
        C4953e0 c4953e0 = (C4953e0) obj;
        return this.f23475a == c4953e0.f23475a && this.f23476b == c4953e0.f23476b && this.f23477c == c4953e0.f23477c && this.f23478d == c4953e0.f23478d;
    }

    public final int hashCode() {
        return (((((this.f23475a * 31) + this.f23476b) * 31) + this.f23477c) * 31) + this.f23478d;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("InsetsValues(left=");
        sb2.append(this.f23475a);
        sb2.append(", top=");
        sb2.append(this.f23476b);
        sb2.append(", right=");
        sb2.append(this.f23477c);
        sb2.append(", bottom=");
        return AbstractC0073a.m166r(sb2, this.f23478d, ')');
    }
}
