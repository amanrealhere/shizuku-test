package p083d4;

import p004a3.AbstractC0073a;

/* JADX INFO: renamed from: d4.p */
/* JADX INFO: loaded from: classes.dex */
public final class C3902p {

    /* JADX INFO: renamed from: a */
    public final int f20469a;

    /* JADX INFO: renamed from: b */
    public final float f20470b;

    /* JADX INFO: renamed from: c */
    public final float f20471c;

    /* JADX INFO: renamed from: d */
    public final float f20472d;

    /* JADX INFO: renamed from: e */
    public final float f20473e;

    /* JADX INFO: renamed from: f */
    public final float f20474f;

    /* JADX INFO: renamed from: g */
    public final float f20475g;

    public C3902p(int i11, float f11, float f12, float f13, float f14, float f15, float f16) {
        this.f20469a = i11;
        this.f20470b = f11;
        this.f20471c = f12;
        this.f20472d = f13;
        this.f20473e = f14;
        this.f20474f = f15;
        this.f20475g = f16;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3902p)) {
            return false;
        }
        C3902p c3902p = (C3902p) obj;
        return this.f20469a == c3902p.f20469a && Float.compare(this.f20470b, c3902p.f20470b) == 0 && Float.compare(this.f20471c, c3902p.f20471c) == 0 && Float.compare(this.f20472d, c3902p.f20472d) == 0 && Float.compare(this.f20473e, c3902p.f20473e) == 0 && Float.compare(this.f20474f, c3902p.f20474f) == 0 && Float.compare(this.f20475g, c3902p.f20475g) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f20475g) + AbstractC0073a.m149a(this.f20474f, AbstractC0073a.m149a(this.f20473e, AbstractC0073a.m149a(this.f20472d, AbstractC0073a.m149a(this.f20471c, AbstractC0073a.m149a(this.f20470b, Integer.hashCode(this.f20469a) * 31, 31), 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("CurveParameter(blurRadius=");
        sb2.append(this.f20469a);
        sb2.append(", saturation=");
        sb2.append(this.f20470b);
        sb2.append(", curveLevel=");
        sb2.append(this.f20471c);
        sb2.append(", curveMinX=");
        sb2.append(this.f20472d);
        sb2.append(", curveMaxX=");
        sb2.append(this.f20473e);
        sb2.append(", curveMinY=");
        sb2.append(this.f20474f);
        sb2.append(", curveMaxY=");
        return AbstractC0073a.m165q(sb2, this.f20475g, ')');
    }
}
