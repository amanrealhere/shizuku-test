package p040c0;

import aq.C0726b0;

/* JADX INFO: renamed from: c0.b0 */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC1268b0 extends InterfaceC1289m {
    @Override // p040c0.InterfaceC1289m
    /* JADX INFO: renamed from: a */
    default InterfaceC1312x0 mo2993a(C1304t0 c1304t0) {
        return new C0726b0(this);
    }

    /* JADX INFO: renamed from: b */
    float mo2994b(long j11, float f11, float f12, float f13);

    /* JADX INFO: renamed from: c */
    long mo2995c(float f11, float f12, float f13);

    /* JADX INFO: renamed from: d */
    default float mo2996d(float f11, float f12, float f13) {
        return mo2994b(mo2995c(f11, f12, f13), f11, f12, f13);
    }

    /* JADX INFO: renamed from: e */
    float mo2997e(long j11, float f11, float f12, float f13);
}
