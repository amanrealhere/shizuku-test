package p363p0;

import p004a3.AbstractC0073a;

/* JADX INFO: renamed from: p0.f */
/* JADX INFO: loaded from: classes.dex */
public final class C8080f {

    /* JADX INFO: renamed from: a */
    public final float f34163a;

    /* JADX INFO: renamed from: b */
    public final float f34164b;

    /* JADX INFO: renamed from: c */
    public final float f34165c;

    /* JADX INFO: renamed from: d */
    public final float f34166d;

    public C8080f(float f11, float f12, float f13, float f14) {
        this.f34163a = f11;
        this.f34164b = f12;
        this.f34165c = f13;
        this.f34166d = f14;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8080f)) {
            return false;
        }
        C8080f c8080f = (C8080f) obj;
        return this.f34163a == c8080f.f34163a && this.f34164b == c8080f.f34164b && this.f34165c == c8080f.f34165c && this.f34166d == c8080f.f34166d;
    }

    public final int hashCode() {
        return Float.hashCode(this.f34166d) + AbstractC0073a.m149a(this.f34165c, AbstractC0073a.m149a(this.f34164b, Float.hashCode(this.f34163a) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("RippleAlpha(draggedAlpha=");
        sb2.append(this.f34163a);
        sb2.append(", focusedAlpha=");
        sb2.append(this.f34164b);
        sb2.append(", hoveredAlpha=");
        sb2.append(this.f34165c);
        sb2.append(", pressedAlpha=");
        return AbstractC0073a.m165q(sb2, this.f34166d, ')');
    }
}
