package p191hb;

import java.util.ArrayList;
import p522w9.AbstractC11197n1;

/* JADX INFO: renamed from: hb.k */
/* JADX INFO: loaded from: classes.dex */
public final class C5379k extends AbstractC11197n1 {
    @Override // p522w9.AbstractC11197n1
    /* JADX INFO: renamed from: a */
    public final void mo12869a(C5390v c5390v, float f11, float f12) {
        float f13 = f12 * f11;
        c5390v.m12910d(f13, 180.0f, 90.0f);
        float f14 = f13 * 2.0f;
        C5386r c5386r = new C5386r(0.0f, 0.0f, f14, f14);
        c5386r.f24997f = 180.0f;
        c5386r.f24998g = 90.0f;
        ((ArrayList) c5390v.f25007f).add(c5386r);
        C5384p c5384p = new C5384p(c5386r);
        c5390v.m12907a(180.0f);
        ((ArrayList) c5390v.f25008g).add(c5384p);
        c5390v.f25005d = 270.0f;
        float f15 = (0.0f + f14) * 0.5f;
        float f16 = (f14 - 0.0f) / 2.0f;
        double d11 = 270.0f;
        c5390v.f25003b = (((float) Math.cos(Math.toRadians(d11))) * f16) + f15;
        c5390v.f25004c = (f16 * ((float) Math.sin(Math.toRadians(d11)))) + f15;
    }
}
