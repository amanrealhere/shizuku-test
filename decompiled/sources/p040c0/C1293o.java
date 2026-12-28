package p040c0;

/* JADX INFO: renamed from: c0.o */
/* JADX INFO: loaded from: classes.dex */
public final class C1293o extends AbstractC1301s {

    /* JADX INFO: renamed from: a */
    public float f5345a;

    public C1293o(float f11) {
        this.f5345a = f11;
    }

    @Override // p040c0.AbstractC1301s
    /* JADX INFO: renamed from: a */
    public final float mo3023a(int i11) {
        if (i11 == 0) {
            return this.f5345a;
        }
        return 0.0f;
    }

    @Override // p040c0.AbstractC1301s
    /* JADX INFO: renamed from: b */
    public final int mo3024b() {
        return 1;
    }

    @Override // p040c0.AbstractC1301s
    /* JADX INFO: renamed from: c */
    public final AbstractC1301s mo3025c() {
        return new C1293o(0.0f);
    }

    @Override // p040c0.AbstractC1301s
    /* JADX INFO: renamed from: d */
    public final void mo3026d() {
        this.f5345a = 0.0f;
    }

    @Override // p040c0.AbstractC1301s
    /* JADX INFO: renamed from: e */
    public final void mo3027e(float f11, int i11) {
        if (i11 == 0) {
            this.f5345a = f11;
        }
    }

    public final boolean equals(Object obj) {
        return (obj instanceof C1293o) && ((C1293o) obj).f5345a == this.f5345a;
    }

    public final int hashCode() {
        return Float.hashCode(this.f5345a);
    }

    public final String toString() {
        return "AnimationVector1D: value = " + this.f5345a;
    }
}
