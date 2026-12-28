package p040c0;

/* JADX INFO: renamed from: c0.p */
/* JADX INFO: loaded from: classes.dex */
public final class C1295p extends AbstractC1301s {

    /* JADX INFO: renamed from: a */
    public float f5351a;

    /* JADX INFO: renamed from: b */
    public float f5352b;

    public C1295p(float f11, float f12) {
        this.f5351a = f11;
        this.f5352b = f12;
    }

    @Override // p040c0.AbstractC1301s
    /* JADX INFO: renamed from: a */
    public final float mo3023a(int i11) {
        if (i11 == 0) {
            return this.f5351a;
        }
        if (i11 != 1) {
            return 0.0f;
        }
        return this.f5352b;
    }

    @Override // p040c0.AbstractC1301s
    /* JADX INFO: renamed from: b */
    public final int mo3024b() {
        return 2;
    }

    @Override // p040c0.AbstractC1301s
    /* JADX INFO: renamed from: c */
    public final AbstractC1301s mo3025c() {
        return new C1295p(0.0f, 0.0f);
    }

    @Override // p040c0.AbstractC1301s
    /* JADX INFO: renamed from: d */
    public final void mo3026d() {
        this.f5351a = 0.0f;
        this.f5352b = 0.0f;
    }

    @Override // p040c0.AbstractC1301s
    /* JADX INFO: renamed from: e */
    public final void mo3027e(float f11, int i11) {
        if (i11 == 0) {
            this.f5351a = f11;
        } else {
            if (i11 != 1) {
                return;
            }
            this.f5352b = f11;
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C1295p)) {
            return false;
        }
        C1295p c1295p = (C1295p) obj;
        return c1295p.f5351a == this.f5351a && c1295p.f5352b == this.f5352b;
    }

    public final int hashCode() {
        return Float.hashCode(this.f5352b) + (Float.hashCode(this.f5351a) * 31);
    }

    public final String toString() {
        return "AnimationVector2D: v1 = " + this.f5351a + ", v2 = " + this.f5352b;
    }
}
