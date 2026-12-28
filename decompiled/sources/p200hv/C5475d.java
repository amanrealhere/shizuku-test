package p200hv;

/* JADX INFO: renamed from: hv.d */
/* JADX INFO: loaded from: classes2.dex */
public final class C5475d implements InterfaceC5476e {

    /* JADX INFO: renamed from: a */
    public final float f25220a;

    /* JADX INFO: renamed from: b */
    public final float f25221b;

    public C5475d(float f11, float f12) {
        this.f25220a = f11;
        this.f25221b = f12;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m13015a(Float f11, Float f12) {
        return f11.floatValue() <= f12.floatValue();
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C5475d)) {
            return false;
        }
        float f11 = this.f25220a;
        float f12 = this.f25221b;
        if (f11 > f12) {
            C5475d c5475d = (C5475d) obj;
            if (c5475d.f25220a > c5475d.f25221b) {
                return true;
            }
        }
        C5475d c5475d2 = (C5475d) obj;
        return f11 == c5475d2.f25220a && f12 == c5475d2.f25221b;
    }

    public final int hashCode() {
        float f11 = this.f25220a;
        float f12 = this.f25221b;
        if (f11 > f12) {
            return -1;
        }
        return Float.hashCode(f12) + (Float.hashCode(f11) * 31);
    }

    public final String toString() {
        return this.f25220a + ".." + this.f25221b;
    }
}
