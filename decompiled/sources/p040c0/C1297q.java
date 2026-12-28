package p040c0;

import p004a3.AbstractC0073a;

/* JADX INFO: renamed from: c0.q */
/* JADX INFO: loaded from: classes.dex */
public final class C1297q extends AbstractC1301s {

    /* JADX INFO: renamed from: a */
    public float f5373a;

    /* JADX INFO: renamed from: b */
    public float f5374b;

    /* JADX INFO: renamed from: c */
    public float f5375c;

    public C1297q(float f11, float f12, float f13) {
        this.f5373a = f11;
        this.f5374b = f12;
        this.f5375c = f13;
    }

    @Override // p040c0.AbstractC1301s
    /* JADX INFO: renamed from: a */
    public final float mo3023a(int i11) {
        if (i11 == 0) {
            return this.f5373a;
        }
        if (i11 == 1) {
            return this.f5374b;
        }
        if (i11 != 2) {
            return 0.0f;
        }
        return this.f5375c;
    }

    @Override // p040c0.AbstractC1301s
    /* JADX INFO: renamed from: b */
    public final int mo3024b() {
        return 3;
    }

    @Override // p040c0.AbstractC1301s
    /* JADX INFO: renamed from: c */
    public final AbstractC1301s mo3025c() {
        return new C1297q(0.0f, 0.0f, 0.0f);
    }

    @Override // p040c0.AbstractC1301s
    /* JADX INFO: renamed from: d */
    public final void mo3026d() {
        this.f5373a = 0.0f;
        this.f5374b = 0.0f;
        this.f5375c = 0.0f;
    }

    @Override // p040c0.AbstractC1301s
    /* JADX INFO: renamed from: e */
    public final void mo3027e(float f11, int i11) {
        if (i11 == 0) {
            this.f5373a = f11;
        } else if (i11 == 1) {
            this.f5374b = f11;
        } else {
            if (i11 != 2) {
                return;
            }
            this.f5375c = f11;
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C1297q)) {
            return false;
        }
        C1297q c1297q = (C1297q) obj;
        return c1297q.f5373a == this.f5373a && c1297q.f5374b == this.f5374b && c1297q.f5375c == this.f5375c;
    }

    public final int hashCode() {
        return Float.hashCode(this.f5375c) + AbstractC0073a.m149a(this.f5374b, Float.hashCode(this.f5373a) * 31, 31);
    }

    public final String toString() {
        return "AnimationVector3D: v1 = " + this.f5373a + ", v2 = " + this.f5374b + ", v3 = " + this.f5375c;
    }
}
