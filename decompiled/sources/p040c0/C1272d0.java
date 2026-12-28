package p040c0;

import p522w9.AbstractC11346v1;

/* JADX INFO: renamed from: c0.d0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1272d0 implements InterfaceC1268b0 {

    /* JADX INFO: renamed from: a */
    public final int f5279a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC1313y f5280b;

    /* JADX INFO: renamed from: c */
    public final long f5281c;

    /* JADX INFO: renamed from: d */
    public final long f5282d = ((long) 0) * 1000000;

    public C1272d0(int i11, InterfaceC1313y interfaceC1313y) {
        this.f5279a = i11;
        this.f5280b = interfaceC1313y;
        this.f5281c = ((long) i11) * 1000000;
    }

    @Override // p040c0.InterfaceC1268b0
    /* JADX INFO: renamed from: b */
    public final float mo2994b(long j11, float f11, float f12, float f13) {
        long jM20597d = AbstractC11346v1.m20597d(j11 - this.f5282d, 0L, this.f5281c);
        if (jM20597d < 0) {
            return 0.0f;
        }
        if (jM20597d == 0) {
            return f13;
        }
        return (mo2997e(jM20597d, f11, f12, f13) - mo2997e(jM20597d - 1000000, f11, f12, f13)) * 1000.0f;
    }

    @Override // p040c0.InterfaceC1268b0
    /* JADX INFO: renamed from: c */
    public final long mo2995c(float f11, float f12, float f13) {
        return ((long) this.f5279a) * 1000000;
    }

    @Override // p040c0.InterfaceC1268b0
    /* JADX INFO: renamed from: e */
    public final float mo2997e(long j11, float f11, float f12, float f13) {
        float fM20597d = this.f5279a == 0 ? 1.0f : AbstractC11346v1.m20597d(j11 - this.f5282d, 0L, this.f5281c) / this.f5281c;
        if (fM20597d < 0.0f) {
            fM20597d = 0.0f;
        }
        float fMo2584a = this.f5280b.mo2584a(fM20597d <= 1.0f ? fM20597d : 1.0f);
        C1304t0 c1304t0 = AbstractC1306u0.f5397a;
        return (f12 * fMo2584a) + ((1 - fMo2584a) * f11);
    }
}
