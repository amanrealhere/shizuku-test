package p023b0;

import p004a3.AbstractC0073a;

/* JADX INFO: renamed from: b0.a */
/* JADX INFO: loaded from: classes.dex */
public final class C0957a {

    /* JADX INFO: renamed from: a */
    public final float f4030a;

    /* JADX INFO: renamed from: b */
    public final float f4031b;

    public C0957a(float f11, float f12) {
        this.f4030a = f11;
        this.f4031b = f12;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0957a)) {
            return false;
        }
        C0957a c0957a = (C0957a) obj;
        return Float.compare(this.f4030a, c0957a.f4030a) == 0 && Float.compare(this.f4031b, c0957a.f4031b) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f4031b) + (Float.hashCode(this.f4030a) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("FlingResult(distanceCoefficient=");
        sb2.append(this.f4030a);
        sb2.append(", velocityCoefficient=");
        return AbstractC0073a.m165q(sb2, this.f4031b, ')');
    }
}
