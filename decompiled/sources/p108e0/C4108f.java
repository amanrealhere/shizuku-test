package p108e0;

import p040c0.AbstractC1273e;
import p040c0.C1302s0;
import p040c0.C1307v;
import p040c0.InterfaceC1289m;

/* JADX INFO: renamed from: e0.f */
/* JADX INFO: loaded from: classes.dex */
public final class C4108f implements InterfaceC4102d {

    /* JADX INFO: renamed from: b */
    public final C1302s0 f21049b = AbstractC1273e.m3011i(125, new C1307v(0.25f, 0.1f, 0.25f, 1.0f), 2);

    @Override // p108e0.InterfaceC4102d
    /* JADX INFO: renamed from: a */
    public final float mo11542a(float f11, float f12, float f13) {
        float fAbs = Math.abs((f12 + f11) - f11);
        float f14 = (0.3f * f13) - (0.0f * fAbs);
        float f15 = f13 - f14;
        if ((fAbs <= f13) && f15 < fAbs) {
            f14 = f13 - fAbs;
        }
        return f11 - f14;
    }

    @Override // p108e0.InterfaceC4102d
    /* JADX INFO: renamed from: b */
    public final InterfaceC1289m mo11543b() {
        return this.f21049b;
    }
}
