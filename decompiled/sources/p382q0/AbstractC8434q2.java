package p382q0;

import androidx.compose.foundation.AbstractC0282a;
import androidx.compose.foundation.BorderModifierNodeElement;
import androidx.compose.material3.ColorScheme;
import androidx.compose.p017ui.graphics.AbstractC0299a;
import p024b1.AbstractC0977g;
import p024b1.C0972b;
import p079d0.C3663p;
import p135f1.C4516i;
import p135f1.InterfaceC4519l;
import p299m1.AbstractC7044d0;
import p299m1.C7064p;
import p299m1.InterfaceC7052h0;
import p450t0.C9629d;
import p450t0.C9638f1;
import p450t0.C9663o;
import p450t0.C9687w;
import p494v2.C10644e;
import p522w9.AbstractC11131jb;

/* JADX INFO: renamed from: q0.q2 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC8434q2 {

    /* JADX INFO: renamed from: a */
    public static final C9687w f35782a = new C9687w(C8384e0.f35529X);

    /* JADX INFO: renamed from: a */
    public static final void m17520a(InterfaceC4519l interfaceC4519l, InterfaceC7052h0 interfaceC7052h0, long j11, long j12, float f11, float f12, C0972b c0972b, C9663o c9663o, int i11, int i12) {
        if ((i12 & 2) != 0) {
            interfaceC7052h0 = AbstractC7044d0.f30154a;
        }
        InterfaceC7052h0 interfaceC7052h1 = interfaceC7052h0;
        long jM17495b = (i12 & 8) != 0 ? AbstractC8392g0.m17495b(j11, c9663o) : j12;
        float f13 = (i12 & 16) != 0 ? 0 : f11;
        float f14 = (i12 & 32) != 0 ? 0 : f12;
        C9687w c9687w = f35782a;
        float f15 = ((C10644e) c9663o.m18866k(c9687w)).f42520a + f13;
        C9629d.m18761b(new C9638f1[]{AbstractC8416m0.f35693a.mo18739a(new C7064p(jM17495b)), c9687w.mo18739a(new C10644e(f15))}, AbstractC0977g.m2520b(-70914509, new C8422n2(interfaceC4519l, interfaceC7052h1, j11, f15, null, f14, c0972b), c9663o), c9663o, 56);
    }

    /* JADX INFO: renamed from: b */
    public static final InterfaceC4519l m17521b(InterfaceC4519l interfaceC4519l, InterfaceC7052h0 interfaceC7052h0, long j11, C3663p c3663p, float f11) {
        InterfaceC7052h0 interfaceC7052h1;
        InterfaceC4519l interfaceC4519lM780a;
        InterfaceC4519l borderModifierNodeElement = C4516i.f22167a;
        if (f11 > 0.0f) {
            interfaceC7052h1 = interfaceC7052h0;
            interfaceC4519lM780a = AbstractC0299a.m780a(borderModifierNodeElement, f11, 0.0f, interfaceC7052h1, false, 124895);
        } else {
            interfaceC7052h1 = interfaceC7052h0;
            interfaceC4519lM780a = borderModifierNodeElement;
        }
        InterfaceC4519l interfaceC4519lMo11932d = interfaceC4519l.mo11932d(interfaceC4519lM780a);
        if (c3663p != null) {
            borderModifierNodeElement = new BorderModifierNodeElement(c3663p.f19709a, c3663p.f19710b, interfaceC7052h1);
        }
        return AbstractC11131jb.m20427a(AbstractC0282a.m735a(interfaceC4519lMo11932d.mo11932d(borderModifierNodeElement), j11, interfaceC7052h1), interfaceC7052h1);
    }

    /* JADX INFO: renamed from: c */
    public static final long m17522c(long j11, float f11, C9663o c9663o) {
        ColorScheme colorScheme = (ColorScheme) c9663o.m18866k(AbstractC8392g0.f35582a);
        boolean zBooleanValue = ((Boolean) c9663o.m18866k(AbstractC8392g0.f35583b)).booleanValue();
        long j12 = colorScheme.f1370p;
        if (!C7064p.m15307c(j11, j12) || !zBooleanValue) {
            return j11;
        }
        if (C10644e.m19969a(f11, 0)) {
            return j12;
        }
        return AbstractC7044d0.m15270j(C7064p.m15306b(colorScheme.f1374t, ((((float) Math.log(f11 + 1)) * 4.5f) + 2.0f) / 100.0f), j12);
    }
}
