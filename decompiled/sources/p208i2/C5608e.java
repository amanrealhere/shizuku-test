package p208i2;

import p200hv.C5475d;

/* JADX INFO: renamed from: i2.e */
/* JADX INFO: loaded from: classes.dex */
public final class C5608e {

    /* JADX INFO: renamed from: c */
    public static final C5608e f25583c = new C5608e(0.0f, new C5475d(0.0f, 0.0f));

    /* JADX INFO: renamed from: a */
    public final float f25584a;

    /* JADX INFO: renamed from: b */
    public final C5475d f25585b;

    public C5608e(float f11, C5475d c5475d) {
        this.f25584a = f11;
        this.f25585b = c5475d;
        if (Float.isNaN(f11)) {
            throw new IllegalArgumentException("current must not be NaN");
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5608e)) {
            return false;
        }
        C5608e c5608e = (C5608e) obj;
        return this.f25584a == c5608e.f25584a && this.f25585b.equals(c5608e.f25585b);
    }

    public final int hashCode() {
        return (this.f25585b.hashCode() + (Float.hashCode(this.f25584a) * 31)) * 31;
    }

    public final String toString() {
        return "ProgressBarRangeInfo(current=" + this.f25584a + ", range=" + this.f25585b + ", steps=0)";
    }
}
