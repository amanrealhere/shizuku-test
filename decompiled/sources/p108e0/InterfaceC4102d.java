package p108e0;

import p040c0.InterfaceC1289m;

/* JADX INFO: renamed from: e0.d */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC4102d {

    /* JADX INFO: renamed from: a */
    public static final C4099c f21022a = C4099c.f21014a;

    /* JADX INFO: renamed from: a */
    default float mo11542a(float f11, float f12, float f13) {
        f21022a.getClass();
        float f14 = f12 + f11;
        if ((f11 >= 0.0f && f14 <= f13) || (f11 < 0.0f && f14 > f13)) {
            return 0.0f;
        }
        float f15 = f14 - f13;
        return Math.abs(f11) < Math.abs(f15) ? f11 : f15;
    }

    /* JADX INFO: renamed from: b */
    default InterfaceC1289m mo11543b() {
        f21022a.getClass();
        return C4099c.f21015b;
    }
}
