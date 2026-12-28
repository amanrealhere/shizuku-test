package p382q0;

import androidx.compose.foundation.layout.AbstractC0289b;
import androidx.compose.foundation.layout.AbstractC0290c;
import androidx.compose.material3.ColorScheme;
import kotlin.jvm.functions.Function1;
import p023b0.AbstractC0964h;
import p040c0.AbstractC1273e;
import p040c0.AbstractC1279h;
import p040c0.AbstractC1306u0;
import p040c0.C1302s0;
import p077ct.C3542c;
import p135f1.C4516i;
import p135f1.InterfaceC4519l;
import p299m1.C7064p;
import p437s0.AbstractC9373l;
import p437s0.EnumC9364c;
import p450t0.C9629d;
import p450t0.C9641g1;
import p450t0.C9654l;
import p450t0.C9663o;
import p450t0.InterfaceC9698z1;
import p474u9.AbstractC10084c6;
import p494v2.C10644e;

/* JADX INFO: renamed from: q0.x0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC8460x0 {

    /* JADX INFO: renamed from: a */
    public static final float f35888a;

    /* JADX INFO: renamed from: b */
    public static final float f35889b = 12;

    /* JADX INFO: renamed from: c */
    public static final float f35890c;

    static {
        float f11 = 2;
        f35888a = f11;
        f35890c = f11;
    }

    /* JADX INFO: renamed from: a */
    public static final void m17529a(boolean z9, InterfaceC4519l interfaceC4519l, boolean z11, C8452v0 c8452v0, C9663o c9663o, int i11) throws Throwable {
        boolean z12;
        C8452v0 c8452v1;
        InterfaceC4519l interfaceC4519l2;
        long j11;
        Object objM18751I;
        InterfaceC4519l interfaceC4519l3;
        boolean z13;
        C8452v0 c8452v2;
        c9663o.m18844R(408580840);
        if (((i11 | (c9663o.m18862g(z9) ? 4 : 2) | 208256) & 74899) == 74898 && c9663o.m18879x()) {
            c9663o.m18838L();
            interfaceC4519l3 = interfaceC4519l;
            z13 = z11;
            c8452v2 = c8452v0;
        } else {
            c9663o.m18840N();
            int i12 = i11 & 1;
            C4516i c4516i = C4516i.f22167a;
            if (i12 == 0 || c9663o.m18878w()) {
                ColorScheme colorScheme = (ColorScheme) c9663o.m18866k(AbstractC8392g0.f35582a);
                C8452v0 c8452v3 = colorScheme.f1351O;
                if (c8452v3 == null) {
                    C8452v0 c8452v4 = new C8452v0(AbstractC8392g0.m17496c(colorScheme, AbstractC9373l.f38546d), AbstractC8392g0.m17496c(colorScheme, AbstractC9373l.f38547e), C7064p.m15306b(AbstractC8392g0.m17496c(colorScheme, AbstractC9373l.f38543a), 0.38f), C7064p.m15306b(AbstractC8392g0.m17496c(colorScheme, AbstractC9373l.f38544b), 0.38f));
                    colorScheme.f1351O = c8452v4;
                    c8452v3 = c8452v4;
                }
                z12 = true;
                c8452v1 = c8452v3;
                interfaceC4519l2 = c4516i;
            } else {
                c9663o.m18838L();
                interfaceC4519l2 = interfaceC4519l;
                z12 = z11;
                c8452v1 = c8452v0;
            }
            c9663o.m18872q();
            float f11 = z9 ? f35889b / 2 : 0;
            C1302s0 c1302s0M3011i = AbstractC1273e.m3011i(100, null, 6);
            int i13 = AbstractC1279h.f5305a;
            InterfaceC9698z1 interfaceC9698z1M3013a = AbstractC1279h.m3013a(new C10644e(f11), AbstractC1306u0.f5399c, c1302s0M3011i, "DpAnimation", c9663o, 384);
            c8452v1.getClass();
            if (z12 && z9) {
                j11 = c8452v1.f35858a;
            } else if (!z12 || z9) {
                j11 = (z12 || !z9) ? c8452v1.f35861d : c8452v1.f35860c;
            } else {
                j11 = c8452v1.f35859b;
            }
            if (z12) {
                c9663o.m18843Q(350067971);
                objM18751I = AbstractC0964h.m2504a(j11, AbstractC1273e.m3011i(100, null, 6), c9663o);
                c9663o.m18871p(false);
            } else {
                c9663o.m18843Q(350170674);
                objM18751I = C9629d.m18751I(new C7064p(j11), c9663o);
                c9663o.m18871p(false);
            }
            c9663o.m18843Q(1327106656);
            c9663o.m18871p(false);
            InterfaceC4519l interfaceC4519lM747e = AbstractC0289b.m747e(AbstractC0290c.m763k(interfaceC4519l2.mo11932d(c4516i).mo11932d(c4516i)));
            EnumC9364c enumC9364c = AbstractC9373l.f38543a;
            InterfaceC4519l interfaceC4519lM756d = AbstractC0290c.m756d(interfaceC4519lM747e);
            boolean zM18861f = c9663o.m18861f(objM18751I) | c9663o.m18861f(interfaceC9698z1M3013a);
            Object objM18834G = c9663o.m18834G();
            if (zM18861f || objM18834G == C9654l.f39858a) {
                objM18834G = new C3542c(22, objM18751I, interfaceC9698z1M3013a);
                c9663o.m18852Z(objM18834G);
            }
            AbstractC10084c6.m19334a(interfaceC4519lM756d, (Function1) objM18834G, c9663o, 0);
            interfaceC4519l3 = interfaceC4519l2;
            z13 = z12;
            c8452v2 = c8452v1;
        }
        C9641g1 c9641g1M18873r = c9663o.m18873r();
        if (c9641g1M18873r != null) {
            c9641g1M18873r.f39799d = new C8456w0(z9, interfaceC4519l3, z13, c8452v2, i11);
        }
    }
}
