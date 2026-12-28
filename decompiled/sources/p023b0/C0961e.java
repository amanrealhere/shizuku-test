package p023b0;

import p004a3.AbstractC0073a;

/* JADX INFO: renamed from: b0.e */
/* JADX INFO: loaded from: classes.dex */
public final class C0961e {

    /* JADX INFO: renamed from: a */
    public final float f4036a;

    /* JADX INFO: renamed from: b */
    public final float f4037b;

    /* JADX INFO: renamed from: c */
    public final long f4038c;

    public C0961e(float f11, float f12, long j11) {
        this.f4036a = f11;
        this.f4037b = f12;
        this.f4038c = j11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0961e)) {
            return false;
        }
        C0961e c0961e = (C0961e) obj;
        return Float.compare(this.f4036a, c0961e.f4036a) == 0 && Float.compare(this.f4037b, c0961e.f4037b) == 0 && this.f4038c == c0961e.f4038c;
    }

    public final int hashCode() {
        return Long.hashCode(this.f4038c) + AbstractC0073a.m149a(this.f4037b, Float.hashCode(this.f4036a) * 31, 31);
    }

    public final String toString() {
        return "FlingInfo(initialVelocity=" + this.f4036a + ", distance=" + this.f4037b + ", duration=" + this.f4038c + ')';
    }
}
