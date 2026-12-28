package p312n1;

import p004a3.AbstractC0073a;

/* JADX INFO: renamed from: n1.t */
/* JADX INFO: loaded from: classes.dex */
public final class C7457t {

    /* JADX INFO: renamed from: a */
    public final float f31211a;

    /* JADX INFO: renamed from: b */
    public final float f31212b;

    public C7457t(float f11, float f12) {
        this.f31211a = f11;
        this.f31212b = f12;
    }

    /* JADX INFO: renamed from: a */
    public final float[] m15986a() {
        float f11 = this.f31211a;
        float f12 = this.f31212b;
        return new float[]{f11 / f12, 1.0f, ((1.0f - f11) - f12) / f12};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7457t)) {
            return false;
        }
        C7457t c7457t = (C7457t) obj;
        return Float.compare(this.f31211a, c7457t.f31211a) == 0 && Float.compare(this.f31212b, c7457t.f31212b) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f31212b) + (Float.hashCode(this.f31211a) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("WhitePoint(x=");
        sb2.append(this.f31211a);
        sb2.append(", y=");
        return AbstractC0073a.m165q(sb2, this.f31212b, ')');
    }
}
