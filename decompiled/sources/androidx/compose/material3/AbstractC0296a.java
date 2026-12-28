package androidx.compose.material3;

import androidx.compose.foundation.AbstractC0282a;
import androidx.compose.foundation.AbstractC0285d;
import androidx.compose.foundation.BorderModifierNodeElement;
import androidx.compose.foundation.layout.AbstractC0290c;
import androidx.compose.foundation.layout.C0288a;
import androidx.compose.foundation.selection.AbstractC0295b;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import p003a2.InterfaceC0035i0;
import p004a3.AbstractC0073a;
import p040c0.C1282i0;
import p040c0.C1302s0;
import p042c2.C1432h;
import p042c2.C1435i;
import p042c2.C1438j;
import p042c2.InterfaceC1441k;
import p134f0.C4462i;
import p135f1.AbstractC4520m;
import p135f1.C4508a;
import p135f1.C4516i;
import p135f1.InterfaceC4519l;
import p163g0.AbstractC4969m;
import p208i2.C5609f;
import p299m1.AbstractC7044d0;
import p299m1.C7056j0;
import p299m1.C7064p;
import p299m1.InterfaceC7052h0;
import p382q0.AbstractC8366a1;
import p382q0.AbstractC8392g0;
import p382q0.AbstractC8440s0;
import p382q0.AbstractC8445t1;
import p382q0.C8438r2;
import p382q0.C8442s2;
import p382q0.C8446t2;
import p437s0.AbstractC9377p;
import p450t0.C9620a2;
import p450t0.C9629d;
import p450t0.C9641g1;
import p450t0.C9654l;
import p450t0.C9663o;
import p450t0.InterfaceC9631d1;

/* JADX INFO: renamed from: androidx.compose.material3.a */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0296a {

    /* JADX INFO: renamed from: a */
    public static final float f1384a;

    /* JADX INFO: renamed from: b */
    public static final float f1385b;

    /* JADX INFO: renamed from: c */
    public static final float f1386c;

    /* JADX INFO: renamed from: d */
    public static final float f1387d;

    /* JADX INFO: renamed from: e */
    public static final float f1388e;

    /* JADX INFO: renamed from: f */
    public static final C1282i0 f1389f;

    /* JADX INFO: renamed from: g */
    public static final C1302s0 f1390g;

    static {
        float f11 = AbstractC9377p.f38575k;
        f1384a = f11;
        f1385b = AbstractC9377p.f38585u;
        f1386c = AbstractC9377p.f38582r;
        float f12 = AbstractC9377p.f38579o;
        f1387d = f12;
        f1388e = (f12 - f11) / 2;
        f1389f = new C1282i0();
        f1390g = new C1302s0(100, null, 6);
    }

    /* JADX INFO: renamed from: a */
    public static final void m773a(boolean z9, Function1 function1, InterfaceC4519l interfaceC4519l, boolean z11, C8438r2 c8438r2, C9663o c9663o, int i11) throws Throwable {
        C8438r2 c8438r3;
        int i12;
        boolean z12;
        InterfaceC4519l interfaceC4519l2;
        boolean z13;
        C8438r2 c8438r4;
        InterfaceC4519l interfaceC4519l3;
        c9663o.m18844R(1580463220);
        int i13 = i11 | (c9663o.m18862g(z9) ? 4 : 2) | (c9663o.m18863h(function1) ? 32 : 16) | 1666432;
        if ((599187 & i13) == 599186 && c9663o.m18879x()) {
            c9663o.m18838L();
            interfaceC4519l3 = interfaceC4519l;
            z13 = z11;
            c8438r4 = c8438r2;
        } else {
            c9663o.m18840N();
            int i14 = i11 & 1;
            InterfaceC4519l interfaceC4519l4 = C4516i.f22167a;
            if (i14 == 0 || c9663o.m18878w()) {
                ColorScheme colorScheme = (ColorScheme) c9663o.m18866k(AbstractC8392g0.f35582a);
                C8438r2 c8438r5 = colorScheme.f1354R;
                long j11 = colorScheme.f1370p;
                if (c8438r5 == null) {
                    long jM17496c = AbstractC8392g0.m17496c(colorScheme, AbstractC9377p.f38574j);
                    long jM17496c2 = AbstractC8392g0.m17496c(colorScheme, AbstractC9377p.f38577m);
                    long j12 = C7064p.f30209f;
                    c8438r3 = new C8438r2(jM17496c, jM17496c2, j12, AbstractC8392g0.m17496c(colorScheme, AbstractC9377p.f38576l), AbstractC8392g0.m17496c(colorScheme, AbstractC9377p.f38584t), AbstractC8392g0.m17496c(colorScheme, AbstractC9377p.f38587w), AbstractC8392g0.m17496c(colorScheme, AbstractC9377p.f38583s), AbstractC8392g0.m17496c(colorScheme, AbstractC9377p.f38586v), AbstractC7044d0.m15270j(C7064p.m15306b(AbstractC8392g0.m17496c(colorScheme, AbstractC9377p.f38565a), 1.0f), j11), AbstractC7044d0.m15270j(C7064p.m15306b(AbstractC8392g0.m17496c(colorScheme, AbstractC9377p.f38567c), 0.12f), j11), j12, AbstractC7044d0.m15270j(C7064p.m15306b(AbstractC8392g0.m17496c(colorScheme, AbstractC9377p.f38566b), 0.38f), j11), AbstractC7044d0.m15270j(C7064p.m15306b(AbstractC8392g0.m17496c(colorScheme, AbstractC9377p.f38568d), 0.38f), j11), AbstractC7044d0.m15270j(C7064p.m15306b(AbstractC8392g0.m17496c(colorScheme, AbstractC9377p.f38570f), 0.12f), j11), AbstractC7044d0.m15270j(C7064p.m15306b(AbstractC8392g0.m17496c(colorScheme, AbstractC9377p.f38571g), 0.12f), j11), AbstractC7044d0.m15270j(C7064p.m15306b(AbstractC8392g0.m17496c(colorScheme, AbstractC9377p.f38569e), 0.38f), j11));
                    colorScheme.f1354R = c8438r3;
                } else {
                    c8438r3 = c8438r5;
                }
                i12 = i13 & (-458753);
                z12 = true;
                interfaceC4519l2 = interfaceC4519l4;
            } else {
                c9663o.m18838L();
                i12 = i13 & (-458753);
                interfaceC4519l2 = interfaceC4519l;
                z12 = z11;
                c8438r3 = c8438r2;
            }
            int i15 = i12;
            c9663o.m18872q();
            c9663o.m18843Q(783532531);
            Object objM18834G = c9663o.m18834G();
            if (objM18834G == C9654l.f39858a) {
                objM18834G = new C4462i();
                c9663o.m18852Z(objM18834G);
            }
            C4462i c4462i = (C4462i) objM18834G;
            c9663o.m18871p(false);
            if (function1 != null) {
                C9620a2 c9620a2 = AbstractC8440s0.f35815a;
                InterfaceC4519l interfaceC4519lM772b = AbstractC0295b.m772b(MinimumInteractiveModifier.f1381a, z9, c4462i, z12, new C5609f(2), function1);
                c4462i = c4462i;
                interfaceC4519l4 = interfaceC4519lM772b;
            }
            boolean z14 = z12;
            C8438r2 c8438r6 = c8438r3;
            m774b(AbstractC0290c.m757e(AbstractC0290c.m763k(interfaceC4519l2.mo11932d(interfaceC4519l4)), f1386c, f1387d), z9, z14, c8438r6, c4462i, AbstractC8445t1.m17524a(AbstractC9377p.f38572h, c9663o), c9663o, ((i15 << 3) & 112) | 24960);
            z13 = z14;
            c8438r4 = c8438r6;
            interfaceC4519l3 = interfaceC4519l2;
        }
        C9641g1 c9641g1M18873r = c9663o.m18873r();
        if (c9641g1M18873r != null) {
            c9641g1M18873r.f39799d = new C8442s2(z9, function1, interfaceC4519l3, z13, c8438r4, i11);
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m774b(InterfaceC4519l interfaceC4519l, boolean z9, boolean z11, C8438r2 c8438r2, C4462i c4462i, InterfaceC7052h0 interfaceC7052h0, C9663o c9663o, int i11) throws Throwable {
        int i12;
        long j11;
        long j12;
        long j13;
        c9663o.m18844R(-1594099146);
        if ((i11 & 6) == 0) {
            i12 = (c9663o.m18861f(interfaceC4519l) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= c9663o.m18862g(z9) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i12 |= c9663o.m18862g(z11) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i12 |= c9663o.m18861f(c8438r2) ? SpenSettingSelectionInfo.FIND_TYPE_TABLE : SpenSettingSelectionInfo.FIND_TYPE_FORMULA;
        }
        if ((i11 & 24576) == 0) {
            i12 |= c9663o.m18863h(null) ? 16384 : SpenSettingSelectionInfo.FIND_TYPE_PAINTING;
        }
        if ((196608 & i11) == 0) {
            i12 |= c9663o.m18861f(c4462i) ? SpenSettingSelectionInfo.FIND_TYPE_STROKE_BRUSH : SpenSettingSelectionInfo.FIND_TYPE_LINK;
        }
        if ((1572864 & i11) == 0) {
            i12 |= c9663o.m18861f(interfaceC7052h0) ? SpenSettingSelectionInfo.FIND_TYPE_MATH : SpenSettingSelectionInfo.FIND_TYPE_PLOT;
        }
        if ((i12 & 599187) == 599186 && c9663o.m18879x()) {
            c9663o.m18838L();
        } else {
            if (z11) {
                j11 = z9 ? c8438r2.f35798b : c8438r2.f35802f;
            } else {
                j11 = z9 ? c8438r2.f35806j : c8438r2.f35810n;
            }
            if (z11) {
                j12 = z9 ? c8438r2.f35797a : c8438r2.f35801e;
            } else {
                j12 = z9 ? c8438r2.f35805i : c8438r2.f35809m;
            }
            InterfaceC7052h0 interfaceC7052h0M17524a = AbstractC8445t1.m17524a(AbstractC9377p.f38581q, c9663o);
            float f11 = AbstractC9377p.f38580p;
            if (z11) {
                j13 = z9 ? c8438r2.f35799c : c8438r2.f35803g;
            } else {
                j13 = z9 ? c8438r2.f35807k : c8438r2.f35811o;
            }
            InterfaceC4519l interfaceC4519lM735a = AbstractC0282a.m735a(interfaceC4519l.mo11932d(new BorderModifierNodeElement(f11, new C7056j0(j13), interfaceC7052h0M17524a)), j11, interfaceC7052h0M17524a);
            InterfaceC0035i0 interfaceC0035i0M12398d = AbstractC4969m.m12398d(C4508a.f22151a, false);
            int i13 = c9663o.f39893P;
            InterfaceC9631d1 interfaceC9631d1M18868m = c9663o.m18868m();
            InterfaceC4519l interfaceC4519lM11936c = AbstractC4520m.m11936c(interfaceC4519lM735a, c9663o);
            InterfaceC1441k.f5830g.getClass();
            C1435i c1435i = C1438j.f5799b;
            c9663o.m18846T();
            if (c9663o.f39892O) {
                c9663o.m18867l(c1435i);
            } else {
                c9663o.m18858c0();
            }
            C1432h c1432h = C1438j.f5803f;
            C9629d.m18755M(interfaceC0035i0M12398d, c1432h, c9663o);
            C1432h c1432h2 = C1438j.f5802e;
            C9629d.m18755M(interfaceC9631d1M18868m, c1432h2, c9663o);
            C1432h c1432h3 = C1438j.f5804g;
            if (c9663o.f39892O || !AbstractC6405j.m14274b(c9663o.m18834G(), Integer.valueOf(i13))) {
                AbstractC0073a.m173y(i13, c9663o, i13, c1432h3);
            }
            C1432h c1432h4 = C1438j.f5801d;
            C9629d.m18755M(interfaceC4519lM11936c, c1432h4, c9663o);
            InterfaceC4519l interfaceC4519lM735a2 = AbstractC0282a.m735a(AbstractC0285d.m739a(C0288a.f1288a.m742a().mo11932d(new ThumbElement(c4462i, z9)), c4462i, AbstractC8366a1.m17486a(AbstractC9377p.f38578n / 2, c9663o, 54, 4)), j12, interfaceC7052h0);
            InterfaceC0035i0 interfaceC0035i0M12398d2 = AbstractC4969m.m12398d(C4508a.f22155e, false);
            int i14 = c9663o.f39893P;
            InterfaceC9631d1 interfaceC9631d1M18868m2 = c9663o.m18868m();
            InterfaceC4519l interfaceC4519lM11936c2 = AbstractC4520m.m11936c(interfaceC4519lM735a2, c9663o);
            c9663o.m18846T();
            if (c9663o.f39892O) {
                c9663o.m18867l(c1435i);
            } else {
                c9663o.m18858c0();
            }
            C9629d.m18755M(interfaceC0035i0M12398d2, c1432h, c9663o);
            C9629d.m18755M(interfaceC9631d1M18868m2, c1432h2, c9663o);
            if (c9663o.f39892O || !AbstractC6405j.m14274b(c9663o.m18834G(), Integer.valueOf(i14))) {
                AbstractC0073a.m173y(i14, c9663o, i14, c1432h3);
            }
            C9629d.m18755M(interfaceC4519lM11936c2, c1432h4, c9663o);
            c9663o.m18843Q(1163457794);
            c9663o.m18871p(false);
            c9663o.m18871p(true);
            c9663o.m18871p(true);
        }
        C9641g1 c9641g1M18873r = c9663o.m18873r();
        if (c9641g1M18873r != null) {
            c9641g1M18873r.f39799d = new C8446t2(interfaceC4519l, z9, z11, c8438r2, c4462i, interfaceC7052h0, i11);
        }
    }
}
