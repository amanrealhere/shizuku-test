package p040c0;

import p004a3.AbstractC0073a;

/* JADX INFO: renamed from: c0.r */
/* JADX INFO: loaded from: classes.dex */
public final class C1299r extends AbstractC1301s {

    /* JADX INFO: renamed from: a */
    public float f5378a;

    /* JADX INFO: renamed from: b */
    public float f5379b;

    /* JADX INFO: renamed from: c */
    public float f5380c;

    /* JADX INFO: renamed from: d */
    public float f5381d;

    public C1299r(float f11, float f12, float f13, float f14) {
        this.f5378a = f11;
        this.f5379b = f12;
        this.f5380c = f13;
        this.f5381d = f14;
    }

    @Override // p040c0.AbstractC1301s
    /* JADX INFO: renamed from: a */
    public final float mo3023a(int i11) {
        if (i11 == 0) {
            return this.f5378a;
        }
        if (i11 == 1) {
            return this.f5379b;
        }
        if (i11 == 2) {
            return this.f5380c;
        }
        if (i11 != 3) {
            return 0.0f;
        }
        return this.f5381d;
    }

    @Override // p040c0.AbstractC1301s
    /* JADX INFO: renamed from: b */
    public final int mo3024b() {
        return 4;
    }

    @Override // p040c0.AbstractC1301s
    /* JADX INFO: renamed from: c */
    public final AbstractC1301s mo3025c() {
        return new C1299r(0.0f, 0.0f, 0.0f, 0.0f);
    }

    @Override // p040c0.AbstractC1301s
    /* JADX INFO: renamed from: d */
    public final void mo3026d() {
        this.f5378a = 0.0f;
        this.f5379b = 0.0f;
        this.f5380c = 0.0f;
        this.f5381d = 0.0f;
    }

    @Override // p040c0.AbstractC1301s
    /* JADX INFO: renamed from: e */
    public final void mo3027e(float f11, int i11) {
        if (i11 == 0) {
            this.f5378a = f11;
            return;
        }
        if (i11 == 1) {
            this.f5379b = f11;
        } else if (i11 == 2) {
            this.f5380c = f11;
        } else {
            if (i11 != 3) {
                return;
            }
            this.f5381d = f11;
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C1299r)) {
            return false;
        }
        C1299r c1299r = (C1299r) obj;
        return c1299r.f5378a == this.f5378a && c1299r.f5379b == this.f5379b && c1299r.f5380c == this.f5380c && c1299r.f5381d == this.f5381d;
    }

    public final int hashCode() {
        return Float.hashCode(this.f5381d) + AbstractC0073a.m149a(this.f5380c, AbstractC0073a.m149a(this.f5379b, Float.hashCode(this.f5378a) * 31, 31), 31);
    }

    public final String toString() {
        return "AnimationVector4D: v1 = " + this.f5378a + ", v2 = " + this.f5379b + ", v3 = " + this.f5380c + ", v4 = " + this.f5381d;
    }
}
