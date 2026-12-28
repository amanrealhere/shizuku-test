package com.samsung.android.app.settings.developermenu;

import ai.C0260c;
import androidx.compose.foundation.layout.AbstractC0289b;
import androidx.compose.foundation.layout.AbstractC0290c;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.material3.AbstractC0296a;
import androidx.compose.material3.ColorScheme;
import aq.C0731e;
import com.samsung.android.app.settings.developermenu.DeveloperMenuComponentKt;
import com.samsung.android.sesl.visualeffect.lighteffects.transitionlight.C3124a;
import java.util.Comparator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7315c0;
import ng.C7548a;
import p004a3.AbstractC0073a;
import p008a7.C0130f0;
import p021ay.C0901l;
import p021ay.C0934w;
import p024b1.AbstractC0977g;
import p024b1.C0972b;
import p042c2.C1432h;
import p042c2.C1435i;
import p042c2.C1438j;
import p042c2.InterfaceC1441k;
import p135f1.AbstractC4520m;
import p135f1.C4508a;
import p135f1.C4509b;
import p135f1.C4516i;
import p135f1.InterfaceC4519l;
import p163g0.AbstractC4961i;
import p163g0.AbstractC4977q;
import p163g0.AbstractC4978q0;
import p163g0.C4949d;
import p163g0.C4981s;
import p163g0.C4982s0;
import p200hv.C5475d;
import p208i2.C5609f;
import p254k0.C6249b;
import p299m1.AbstractC7044d0;
import p299m1.C7064p;
import p382q0.AbstractC8378c3;
import p382q0.AbstractC8392g0;
import p382q0.AbstractC8410k2;
import p382q0.AbstractC8427p;
import p382q0.AbstractC8429p1;
import p382q0.AbstractC8454v2;
import p382q0.AbstractC8460x0;
import p382q0.AbstractC8468z0;
import p382q0.C8365a0;
import p382q0.C8368a3;
import p382q0.C8370b0;
import p395qg.C8585n;
import p395qg.C8586o;
import p395qg.C8587p;
import p437s0.AbstractC9370i;
import p437s0.EnumC9364c;
import p450t0.AbstractC9621b;
import p450t0.C9620a2;
import p450t0.C9629d;
import p450t0.C9641g1;
import p450t0.C9654l;
import p450t0.C9663o;
import p450t0.C9664o0;
import p450t0.C9688w0;
import p450t0.C9691x0;
import p450t0.C9694y0;
import p450t0.InterfaceC9631d1;
import p450t0.InterfaceC9679t0;
import p502vd.AbstractC10752c;
import p545x9.AbstractC11726g0;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\u001e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010$\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\t\n\u0002\u0010\b\n\u0000¨\u0006\t²\u0006\u000e\u0010\u0001\u001a\u00020\u00008\n@\nX\u008a\u008e\u0002²\u0006 \u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00000\u0003\"\u0004\b\u0000\u0010\u00028\n@\nX\u008a\u008e\u0002²\u0006 \u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00000\u0003\"\u0004\b\u0000\u0010\u00028\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u0006\u001a\u00020\u00058\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u0006\u001a\u00020\u00078\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u0006\u001a\u00020\u00058\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u0006\u001a\u00020\b8\n@\nX\u008a\u008e\u0002"}, m14256d2 = {"", "checked", "T", "", "options", "", "value", "", "", "SmartCapture-6.3.51.8_aiRelease"}, m14257k = 2, m14258mv = {2, 2, 0}, m14260xi = 48)
public abstract class DeveloperMenuComponentKt {
    /* JADX INFO: renamed from: a */
    public static final void m5519a(final Function0 onClick, final String title, C9663o c9663o, final int i11) throws Throwable {
        int i12;
        AbstractC6405j.m14278f(onClick, "onClick");
        AbstractC6405j.m14278f(title, "title");
        c9663o.m18844R(1544254918);
        if ((i11 & 6) == 0) {
            i12 = (c9663o.m18863h(onClick) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= c9663o.m18861f(title) ? 32 : 16;
        }
        if ((i12 & 19) == 18 && c9663o.m18879x()) {
            c9663o.m18838L();
        } else {
            InterfaceC4519l interfaceC4519lM748f = AbstractC0289b.m748f(C4516i.f22167a, 16, 2);
            C4982s0 c4982s0M12409a = AbstractC4978q0.m12409a(AbstractC4961i.f23486a, c9663o, 48);
            int i13 = c9663o.f39893P;
            InterfaceC9631d1 interfaceC9631d1M18868m = c9663o.m18868m();
            InterfaceC4519l interfaceC4519lM11936c = AbstractC4520m.m11936c(interfaceC4519lM748f, c9663o);
            InterfaceC1441k.f5830g.getClass();
            C1435i c1435i = C1438j.f5799b;
            c9663o.m18846T();
            if (c9663o.f39892O) {
                c9663o.m18867l(c1435i);
            } else {
                c9663o.m18858c0();
            }
            C1432h c1432h = C1438j.f5803f;
            C9629d.m18755M(c4982s0M12409a, c1432h, c9663o);
            C1432h c1432h2 = C1438j.f5802e;
            C9629d.m18755M(interfaceC9631d1M18868m, c1432h2, c9663o);
            C1432h c1432h3 = C1438j.f5804g;
            if (c9663o.f39892O || !AbstractC6405j.m14274b(c9663o.m18834G(), Integer.valueOf(i13))) {
                AbstractC0073a.m173y(i13, c9663o, i13, c1432h3);
            }
            C1432h c1432h4 = C1438j.f5801d;
            C9629d.m18755M(interfaceC4519lM11936c, c1432h4, c9663o);
            if (1.0f <= 0.0d) {
                throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero");
            }
            LayoutWeightElement layoutWeightElement = new LayoutWeightElement(1.0f, true);
            C4981s c4981sM12408a = AbstractC4977q.m12408a(C4508a.f22148X, c9663o, 0);
            int i14 = c9663o.f39893P;
            InterfaceC9631d1 interfaceC9631d1M18868m2 = c9663o.m18868m();
            InterfaceC4519l interfaceC4519lM11936c2 = AbstractC4520m.m11936c(layoutWeightElement, c9663o);
            c9663o.m18846T();
            if (c9663o.f39892O) {
                c9663o.m18867l(c1435i);
            } else {
                c9663o.m18858c0();
            }
            C9629d.m18755M(c4981sM12408a, c1432h, c9663o);
            C9629d.m18755M(interfaceC9631d1M18868m2, c1432h2, c9663o);
            if (c9663o.f39892O || !AbstractC6405j.m14274b(c9663o.m18834G(), Integer.valueOf(i14))) {
                AbstractC0073a.m173y(i14, c9663o, i14, c1432h3);
            }
            C9629d.m18755M(interfaceC4519lM11936c2, c1432h4, c9663o);
            m5523e(title, c9663o, (i12 >> 3) & 14);
            c9663o.m18871p(true);
            ComposableSingletons$DeveloperMenuComponentKt.f10058a.getClass();
            AbstractC8468z0.m17533d(onClick, null, false, null, null, null, null, ComposableSingletons$DeveloperMenuComponentKt.f10060c, c9663o, (i12 & 14) | 805306368);
            c9663o.m18871p(true);
        }
        C9641g1 c9641g1M18873r = c9663o.m18873r();
        if (c9641g1M18873r != null) {
            c9641g1M18873r.f39799d = new Function2() { // from class: qg.q
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) throws Throwable {
                    ((Integer) obj2).getClass();
                    int iM18758P = C9629d.m18758P(i11 | 1);
                    DeveloperMenuComponentKt.m5519a(onClick, title, (C9663o) obj, iM18758P);
                    return Unit.f28134a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m5520b(C0972b c0972b, C9663o c9663o, int i11) {
        c9663o.m18844R(-668931699);
        if ((i11 & 3) == 2 && c9663o.m18879x()) {
            c9663o.m18838L();
        } else {
            InterfaceC4519l interfaceC4519lM749g = AbstractC0289b.m749g(AbstractC0290c.f1289a, 0.0f, 4, 1);
            C9620a2 c9620a2 = AbstractC8392g0.f35582a;
            long j11 = ((ColorScheme) c9663o.m18866k(c9620a2)).f1356b;
            long jM17495b = AbstractC8392g0.m17495b(j11, c9663o);
            long j12 = C7064p.f30210g;
            long jM15306b = C7064p.m15306b(jM17495b, 0.38f);
            ColorScheme colorScheme = (ColorScheme) c9663o.m18866k(c9620a2);
            C8365a0 c8365a0 = colorScheme.f1349M;
            if (c8365a0 == null) {
                EnumC9364c enumC9364c = AbstractC9370i.f38473a;
                c8365a0 = new C8365a0(AbstractC8392g0.m17496c(colorScheme, enumC9364c), AbstractC8392g0.m17494a(colorScheme, AbstractC8392g0.m17496c(colorScheme, enumC9364c)), AbstractC7044d0.m15270j(C7064p.m15306b(AbstractC8392g0.m17496c(colorScheme, AbstractC9370i.f38476d), AbstractC9370i.f38478f), AbstractC8392g0.m17496c(colorScheme, enumC9364c)), C7064p.m15306b(AbstractC8392g0.m17494a(colorScheme, AbstractC8392g0.m17496c(colorScheme, enumC9364c)), 0.38f));
                colorScheme.f1349M = c8365a0;
            }
            long j13 = j11 != 16 ? j11 : c8365a0.f35417a;
            if (jM17495b == 16) {
                jM17495b = c8365a0.f35418b;
            }
            long j14 = jM17495b;
            if (j12 == 16) {
                j12 = c8365a0.f35419c;
            }
            C8365a0 c8365a1 = new C8365a0(j13, j14, j12, jM15306b != 16 ? jM15306b : c8365a0.f35420d);
            float f11 = 1;
            if ((62 & 1) != 0) {
                f11 = AbstractC9370i.f38474b;
            }
            AbstractC8468z0.m17532c(interfaceC4519lM749g, null, c8365a1, new C8370b0(f11, AbstractC9370i.f38482j, AbstractC9370i.f38480h, AbstractC9370i.f38481i, AbstractC9370i.f38479g, AbstractC9370i.f38477e), AbstractC0977g.m2520b(1583893595, new C0901l(6, c0972b), c9663o), c9663o, 196614);
        }
        C9641g1 c9641g1M18873r = c9663o.m18873r();
        if (c9641g1M18873r != null) {
            c9641g1M18873r.f39799d = new C0731e(i11, 11, c0972b);
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m5521c(C9663o c9663o, int i11) {
        C9663o c9663o2;
        c9663o.m18844R(221252209);
        if (i11 == 0 && c9663o.m18879x()) {
            c9663o.m18838L();
            c9663o2 = c9663o;
        } else {
            c9663o2 = c9663o;
            AbstractC8468z0.m17534e(AbstractC0289b.m749g(C4516i.f22167a, 16, 0.0f, 2), 0.0f, C7064p.m15306b(((ColorScheme) c9663o.m18866k(AbstractC8392g0.f35582a)).f1355a, 0.1f), c9663o2, 6, 2);
        }
        C9641g1 c9641g1M18873r = c9663o2.m18873r();
        if (c9641g1M18873r != null) {
            c9641g1M18873r.f39799d = new C0934w(i11, 23);
        }
    }

    /* JADX INFO: renamed from: d */
    public static final void m5522d(String str, C9663o c9663o, int i11) {
        c9663o.m18844R(361319322);
        if ((i11 & 3) == 2 && c9663o.m18879x()) {
            c9663o.m18838L();
        } else {
            float f11 = 16;
            AbstractC8454v2.m17528b(str, AbstractC0289b.m750h(C4516i.f22167a, f11, 12, f11, 2), ((ColorScheme) c9663o.m18866k(AbstractC8392g0.f35582a)).f1360f, 0L, 0L, 0L, 0, false, 0, 0, ((C8368a3) c9663o.m18866k(AbstractC8378c3.f35491a)).f35448n, c9663o, 6, 65528);
        }
        C9641g1 c9641g1M18873r = c9663o.m18873r();
        if (c9641g1M18873r != null) {
            c9641g1M18873r.f39799d = new C0731e(i11, 12, str);
        }
    }

    /* JADX INFO: renamed from: e */
    public static final void m5523e(final String text, C9663o c9663o, final int i11) throws Throwable {
        int i12;
        AbstractC6405j.m14278f(text, "text");
        c9663o.m18844R(-44243233);
        if ((i11 & 6) == 0) {
            i12 = i11 | (c9663o.m18861f(text) ? 4 : 2);
        } else {
            i12 = i11;
        }
        if ((i12 & 3) == 2 && c9663o.m18879x()) {
            c9663o.m18838L();
        } else {
            AbstractC8454v2.m17528b(text, null, 0L, 0L, 0L, 0L, 0, false, 0, 0, ((C8368a3) c9663o.m18866k(AbstractC8378c3.f35491a)).f35442h, c9663o, i12 & 14, 65534);
        }
        C9641g1 c9641g1M18873r = c9663o.m18873r();
        if (c9641g1M18873r != null) {
            c9641g1M18873r.f39799d = new Function2() { // from class: qg.r
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) throws Throwable {
                    ((Integer) obj2).intValue();
                    int iM18758P = C9629d.m18758P(i11 | 1);
                    DeveloperMenuComponentKt.m5523e(text, (C9663o) obj, iM18758P);
                    return Unit.f28134a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: f */
    public static final void m5524f(Function0 getter, Function1 setter, String str, C9663o c9663o, int i11) throws Throwable {
        C9663o c9663o2 = c9663o;
        AbstractC6405j.m14278f(getter, "getter");
        AbstractC6405j.m14278f(setter, "setter");
        c9663o2.m18844R(-827936512);
        int i12 = i11 | (c9663o2.m18863h(getter) ? 4 : 2);
        int i13 = 32;
        if ((i11 & 48) == 0) {
            i12 |= c9663o2.m18863h(setter) ? 32 : 16;
        }
        if ((i12 & 147) == 146 && c9663o2.m18879x()) {
            c9663o2.m18838L();
        } else {
            Object objM18834G = c9663o2.m18834G();
            C9664o0 c9664o0 = C9654l.f39858a;
            if (objM18834G == c9664o0) {
                objM18834G = C9629d.m18748F(getter.invoke(), C9664o0.f39924f);
                c9663o2.m18852Z(objM18834G);
            }
            InterfaceC9679t0 interfaceC9679t0 = (InterfaceC9679t0) objM18834G;
            float f11 = 16;
            C4516i c4516i = C4516i.f22167a;
            InterfaceC4519l interfaceC4519lM748f = AbstractC0289b.m748f(c4516i, f11, f11);
            C4949d c4949d = AbstractC4961i.f23486a;
            boolean z9 = false;
            C4981s c4981sM12408a = AbstractC4977q.m12408a(C4508a.f22148X, c9663o2, 0);
            int i14 = c9663o2.f39893P;
            InterfaceC9631d1 interfaceC9631d1M18868m = c9663o2.m18868m();
            InterfaceC4519l interfaceC4519lM11936c = AbstractC4520m.m11936c(interfaceC4519lM748f, c9663o2);
            InterfaceC1441k.f5830g.getClass();
            C1435i c1435i = C1438j.f5799b;
            c9663o2.m18846T();
            if (c9663o2.f39892O) {
                c9663o2.m18867l(c1435i);
            } else {
                c9663o2.m18858c0();
            }
            C9629d.m18755M(c4981sM12408a, C1438j.f5803f, c9663o2);
            C9629d.m18755M(interfaceC9631d1M18868m, C1438j.f5802e, c9663o2);
            C1432h c1432h = C1438j.f5804g;
            if (c9663o2.f39892O || !AbstractC6405j.m14274b(c9663o2.m18834G(), Integer.valueOf(i14))) {
                AbstractC0073a.m173y(i14, c9663o2, i14, c1432h);
            }
            C9629d.m18755M(interfaceC4519lM11936c, C1438j.f5801d, c9663o2);
            m5523e(str, c9663o2, 6);
            float f12 = 10;
            AbstractC10752c.m20083a(AbstractC0290c.m754b(c4516i, f12), c9663o2);
            c9663o2.m18843Q(-437918833);
            for (Map.Entry entry : AbstractC7315c0.m15649c((Map) interfaceC9679t0.getValue(), new Comparator() { // from class: com.samsung.android.app.settings.developermenu.DeveloperMenuComponentKt$RadioRow$lambda$3$$inlined$compareBy$1
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return AbstractC11726g0.m21021b(String.valueOf(obj), String.valueOf(obj2));
                }
            }).entrySet()) {
                Object key = entry.getKey();
                Boolean bool = (Boolean) entry.getValue();
                FillElement fillElement = AbstractC0290c.f1289a;
                AbstractC6405j.m14275c(bool);
                boolean zBooleanValue = bool.booleanValue();
                C5609f c5609f = new C5609f(3);
                boolean zM18863h = ((i12 & 112) == i13) | c9663o2.m18863h(key);
                Object objM18834G2 = c9663o2.m18834G();
                if (zM18863h || objM18834G2 == c9664o0) {
                    objM18834G2 = new C0130f0(key, setter, interfaceC9679t0, 7);
                    c9663o2.m18852Z(objM18834G2);
                }
                InterfaceC4519l interfaceC4519lM748f2 = AbstractC0289b.m748f(AbstractC4520m.m11934a(fillElement, new C6249b(zBooleanValue, c5609f, (Function0) objM18834G2)), 8, 2);
                C4982s0 c4982s0M12409a = AbstractC4978q0.m12409a(AbstractC4961i.f23486a, c9663o2, 48);
                int i15 = c9663o2.f39893P;
                InterfaceC9631d1 interfaceC9631d1M18868m2 = c9663o2.m18868m();
                InterfaceC4519l interfaceC4519lM11936c2 = AbstractC4520m.m11936c(interfaceC4519lM748f2, c9663o2);
                InterfaceC1441k.f5830g.getClass();
                C1435i c1435i2 = C1438j.f5799b;
                c9663o2.m18846T();
                if (c9663o2.f39892O) {
                    c9663o2.m18867l(c1435i2);
                } else {
                    c9663o2.m18858c0();
                }
                C9629d.m18755M(c4982s0M12409a, C1438j.f5803f, c9663o2);
                C9629d.m18755M(interfaceC9631d1M18868m2, C1438j.f5802e, c9663o2);
                C1432h c1432h2 = C1438j.f5804g;
                if (c9663o2.f39892O || !AbstractC6405j.m14274b(c9663o2.m18834G(), Integer.valueOf(i15))) {
                    AbstractC0073a.m173y(i15, c9663o2, i15, c1432h2);
                }
                C9629d.m18755M(interfaceC4519lM11936c2, C1438j.f5801d, c9663o2);
                AbstractC8460x0.m17529a(bool.booleanValue(), null, false, null, c9663o2, 48);
                AbstractC10752c.m20083a(AbstractC0290c.m762j(f12), c9663o2);
                AbstractC8454v2.m17528b(String.valueOf(key), null, 0L, 0L, 0L, 0L, 0, false, 0, 0, null, c9663o, 0, 131070);
                c9663o2 = c9663o;
                c9663o2.m18871p(true);
                interfaceC9679t0 = interfaceC9679t0;
                c9664o0 = c9664o0;
                i13 = 32;
                f12 = f12;
                i12 = i12;
                z9 = false;
            }
            c9663o2.m18871p(z9);
            c9663o2.m18871p(true);
        }
        C9641g1 c9641g1M18873r = c9663o2.m18873r();
        if (c9641g1M18873r != null) {
            c9641g1M18873r.f39799d = new C8585n(getter, setter, str, i11, 1);
        }
    }

    /* JADX INFO: renamed from: g */
    public static final void m5525g(Function0 getter, Function1 setter, String str, C9663o c9663o, int i11) throws Throwable {
        AbstractC6405j.m14278f(getter, "getter");
        AbstractC6405j.m14278f(setter, "setter");
        c9663o.m18844R(803916617);
        if ((((c9663o.m18863h(getter) ? 4 : 2) | i11 | (c9663o.m18863h(setter) ? 32 : 16)) & 147) == 146 && c9663o.m18879x()) {
            c9663o.m18838L();
        } else {
            Object objM18834G = c9663o.m18834G();
            if (objM18834G == C9654l.f39858a) {
                objM18834G = C9629d.m18748F(getter.invoke(), C9664o0.f39924f);
                c9663o.m18852Z(objM18834G);
            }
            InterfaceC9679t0 interfaceC9679t0 = (InterfaceC9679t0) objM18834G;
            float f11 = 16;
            C4516i c4516i = C4516i.f22167a;
            InterfaceC4519l interfaceC4519lM748f = AbstractC0289b.m748f(c4516i, f11, f11);
            C4949d c4949d = AbstractC4961i.f23486a;
            C4981s c4981sM12408a = AbstractC4977q.m12408a(C4508a.f22148X, c9663o, 0);
            int i12 = c9663o.f39893P;
            InterfaceC9631d1 interfaceC9631d1M18868m = c9663o.m18868m();
            InterfaceC4519l interfaceC4519lM11936c = AbstractC4520m.m11936c(interfaceC4519lM748f, c9663o);
            InterfaceC1441k.f5830g.getClass();
            C1435i c1435i = C1438j.f5799b;
            c9663o.m18846T();
            if (c9663o.f39892O) {
                c9663o.m18867l(c1435i);
            } else {
                c9663o.m18858c0();
            }
            C9629d.m18755M(c4981sM12408a, C1438j.f5803f, c9663o);
            C9629d.m18755M(interfaceC9631d1M18868m, C1438j.f5802e, c9663o);
            C1432h c1432h = C1438j.f5804g;
            if (c9663o.f39892O || !AbstractC6405j.m14274b(c9663o.m18834G(), Integer.valueOf(i12))) {
                AbstractC0073a.m173y(i12, c9663o, i12, c1432h);
            }
            C9629d.m18755M(interfaceC4519lM11936c, C1438j.f5801d, c9663o);
            m5523e(str, c9663o, 6);
            AbstractC10752c.m20083a(AbstractC0290c.m754b(c4516i, 10), c9663o);
            AbstractC8429p1.m17518b(AbstractC0290c.f1289a, 0.0f, AbstractC0977g.m2520b(493488990, new C3124a(1, interfaceC9679t0, setter), c9663o), c9663o, 390);
            c9663o.m18871p(true);
        }
        C9641g1 c9641g1M18873r = c9663o.m18873r();
        if (c9641g1M18873r != null) {
            c9641g1M18873r.f39799d = new C8586o(getter, setter, str, i11, 2);
        }
    }

    /* JADX INFO: renamed from: h */
    public static final void m5526h(Function0 getter, Function1 setter, C9663o c9663o, int i11) throws Throwable {
        AbstractC6405j.m14278f(getter, "getter");
        AbstractC6405j.m14278f(setter, "setter");
        c9663o.m18844R(1381049150);
        if ((((c9663o.m18863h(getter) ? 4 : 2) | i11) & 147) == 146 && c9663o.m18879x()) {
            c9663o.m18838L();
        } else {
            Object objM18834G = c9663o.m18834G();
            C9664o0 c9664o0 = C9654l.f39858a;
            if (objM18834G == c9664o0) {
                objM18834G = C9629d.m18746D(((Number) getter.invoke()).floatValue());
                c9663o.m18852Z(objM18834G);
            }
            C9688w0 c9688w0 = (C9688w0) objM18834G;
            float f11 = 16;
            C4516i c4516i = C4516i.f22167a;
            InterfaceC4519l interfaceC4519lM748f = AbstractC0289b.m748f(c4516i, f11, f11);
            C4949d c4949d = AbstractC4961i.f23486a;
            C4981s c4981sM12408a = AbstractC4977q.m12408a(C4508a.f22148X, c9663o, 0);
            int i12 = c9663o.f39893P;
            InterfaceC9631d1 interfaceC9631d1M18868m = c9663o.m18868m();
            InterfaceC4519l interfaceC4519lM11936c = AbstractC4520m.m11936c(interfaceC4519lM748f, c9663o);
            InterfaceC1441k.f5830g.getClass();
            C1435i c1435i = C1438j.f5799b;
            c9663o.m18846T();
            if (c9663o.f39892O) {
                c9663o.m18867l(c1435i);
            } else {
                c9663o.m18858c0();
            }
            C9629d.m18755M(c4981sM12408a, C1438j.f5803f, c9663o);
            C9629d.m18755M(interfaceC9631d1M18868m, C1438j.f5802e, c9663o);
            C1432h c1432h = C1438j.f5804g;
            if (c9663o.f39892O || !AbstractC6405j.m14274b(c9663o.m18834G(), Integer.valueOf(i12))) {
                AbstractC0073a.m173y(i12, c9663o, i12, c1432h);
            }
            C9629d.m18755M(interfaceC4519lM11936c, C1438j.f5801d, c9663o);
            m5523e("Move threshold : " + c9688w0.m18963d() + " dp", c9663o, 0);
            AbstractC10752c.m20083a(AbstractC0290c.m754b(c4516i, (float) 10), c9663o);
            float fM18963d = c9688w0.m18963d();
            C5475d c5475d = new C5475d(0.0f, 50.0f);
            Object objM18834G2 = c9663o.m18834G();
            if (objM18834G2 == c9664o0) {
                objM18834G2 = new C8587p(setter, c9688w0, 1);
                c9663o.m18852Z(objM18834G2);
            }
            AbstractC8410k2.m17506a(fM18963d, (Function1) objM18834G2, null, false, c5475d, null, null, c9663o, 0);
            c9663o.m18871p(true);
        }
        C9641g1 c9641g1M18873r = c9663o.m18873r();
        if (c9641g1M18873r != null) {
            c9641g1M18873r.f39799d = new C0260c(getter, setter, i11);
        }
    }

    /* JADX INFO: renamed from: i */
    public static final void m5527i(Function0 getter, Function1 setter, String str, C9663o c9663o, int i11) throws Throwable {
        AbstractC6405j.m14278f(getter, "getter");
        AbstractC6405j.m14278f(setter, "setter");
        c9663o.m18844R(-25796262);
        if ((((c9663o.m18863h(getter) ? 4 : 2) | i11) & 147) == 146 && c9663o.m18879x()) {
            c9663o.m18838L();
        } else {
            Object objM18834G = c9663o.m18834G();
            C9664o0 c9664o0 = C9654l.f39858a;
            if (objM18834G == c9664o0) {
                long jLongValue = ((Number) getter.invoke()).longValue();
                int i12 = AbstractC9621b.f39748b;
                objM18834G = new C9694y0(jLongValue);
                c9663o.m18852Z(objM18834G);
            }
            C9694y0 c9694y0 = (C9694y0) objM18834G;
            float f11 = 16;
            C4516i c4516i = C4516i.f22167a;
            InterfaceC4519l interfaceC4519lM748f = AbstractC0289b.m748f(c4516i, f11, f11);
            C4949d c4949d = AbstractC4961i.f23486a;
            C4981s c4981sM12408a = AbstractC4977q.m12408a(C4508a.f22148X, c9663o, 0);
            int i13 = c9663o.f39893P;
            InterfaceC9631d1 interfaceC9631d1M18868m = c9663o.m18868m();
            InterfaceC4519l interfaceC4519lM11936c = AbstractC4520m.m11936c(interfaceC4519lM748f, c9663o);
            InterfaceC1441k.f5830g.getClass();
            C1435i c1435i = C1438j.f5799b;
            c9663o.m18846T();
            if (c9663o.f39892O) {
                c9663o.m18867l(c1435i);
            } else {
                c9663o.m18858c0();
            }
            C9629d.m18755M(c4981sM12408a, C1438j.f5803f, c9663o);
            C9629d.m18755M(interfaceC9631d1M18868m, C1438j.f5802e, c9663o);
            C1432h c1432h = C1438j.f5804g;
            if (c9663o.f39892O || !AbstractC6405j.m14274b(c9663o.m18834G(), Integer.valueOf(i13))) {
                AbstractC0073a.m173y(i13, c9663o, i13, c1432h);
            }
            C9629d.m18755M(interfaceC4519lM11936c, C1438j.f5801d, c9663o);
            m5523e(str + " : " + c9694y0.m18967d() + "s", c9663o, 0);
            AbstractC10752c.m20083a(AbstractC0290c.m754b(c4516i, (float) 10), c9663o);
            float fM18967d = (float) c9694y0.m18967d();
            C5475d c5475d = new C5475d(100.0f, 1500.0f);
            Object objM18834G2 = c9663o.m18834G();
            if (objM18834G2 == c9664o0) {
                objM18834G2 = new C7548a(5, setter, c9694y0);
                c9663o.m18852Z(objM18834G2);
            }
            AbstractC8410k2.m17506a(fM18967d, (Function1) objM18834G2, null, false, c5475d, null, null, c9663o, 0);
            c9663o.m18871p(true);
        }
        C9641g1 c9641g1M18873r = c9663o.m18873r();
        if (c9641g1M18873r != null) {
            c9641g1M18873r.f39799d = new C8586o(getter, setter, str, i11, 3);
        }
    }

    /* JADX INFO: renamed from: j */
    public static final void m5528j(Function0 getter, Function1 setter, String str, C9663o c9663o, int i11) throws Throwable {
        AbstractC6405j.m14278f(getter, "getter");
        AbstractC6405j.m14278f(setter, "setter");
        c9663o.m18844R(1707422030);
        if ((((c9663o.m18863h(getter) ? 4 : 2) | i11) & 147) == 146 && c9663o.m18879x()) {
            c9663o.m18838L();
        } else {
            Object objM18834G = c9663o.m18834G();
            C9664o0 c9664o0 = C9654l.f39858a;
            if (objM18834G == c9664o0) {
                objM18834G = C9629d.m18746D(((Number) getter.invoke()).floatValue());
                c9663o.m18852Z(objM18834G);
            }
            C9688w0 c9688w0 = (C9688w0) objM18834G;
            float f11 = 16;
            C4516i c4516i = C4516i.f22167a;
            InterfaceC4519l interfaceC4519lM748f = AbstractC0289b.m748f(c4516i, f11, f11);
            C4949d c4949d = AbstractC4961i.f23486a;
            C4981s c4981sM12408a = AbstractC4977q.m12408a(C4508a.f22148X, c9663o, 0);
            int i12 = c9663o.f39893P;
            InterfaceC9631d1 interfaceC9631d1M18868m = c9663o.m18868m();
            InterfaceC4519l interfaceC4519lM11936c = AbstractC4520m.m11936c(interfaceC4519lM748f, c9663o);
            InterfaceC1441k.f5830g.getClass();
            C1435i c1435i = C1438j.f5799b;
            c9663o.m18846T();
            if (c9663o.f39892O) {
                c9663o.m18867l(c1435i);
            } else {
                c9663o.m18858c0();
            }
            C9629d.m18755M(c4981sM12408a, C1438j.f5803f, c9663o);
            C9629d.m18755M(interfaceC9631d1M18868m, C1438j.f5802e, c9663o);
            C1432h c1432h = C1438j.f5804g;
            if (c9663o.f39892O || !AbstractC6405j.m14274b(c9663o.m18834G(), Integer.valueOf(i12))) {
                AbstractC0073a.m173y(i12, c9663o, i12, c1432h);
            }
            C9629d.m18755M(interfaceC4519lM11936c, C1438j.f5801d, c9663o);
            m5523e(str + " : " + c9688w0.m18963d() + " %", c9663o, 0);
            AbstractC10752c.m20083a(AbstractC0290c.m754b(c4516i, (float) 10), c9663o);
            float fM18963d = c9688w0.m18963d();
            C5475d c5475d = new C5475d(0.0f, 100.0f);
            Object objM18834G2 = c9663o.m18834G();
            if (objM18834G2 == c9664o0) {
                objM18834G2 = new C8587p(setter, c9688w0, 0);
                c9663o.m18852Z(objM18834G2);
            }
            AbstractC8410k2.m17506a(fM18963d, (Function1) objM18834G2, null, false, c5475d, null, null, c9663o, 0);
            c9663o.m18871p(true);
        }
        C9641g1 c9641g1M18873r = c9663o.m18873r();
        if (c9641g1M18873r != null) {
            c9641g1M18873r.f39799d = new C8586o(getter, setter, str, i11, 1);
        }
    }

    /* JADX INFO: renamed from: k */
    public static final void m5529k(Function0 getter, Function1 setter, String str, C9663o c9663o, int i11) throws Throwable {
        AbstractC6405j.m14278f(getter, "getter");
        AbstractC6405j.m14278f(setter, "setter");
        c9663o.m18844R(72678817);
        int i12 = 4;
        if (((i11 | (c9663o.m18863h(getter) ? 4 : 2)) & 147) == 146 && c9663o.m18879x()) {
            c9663o.m18838L();
        } else {
            Object objM18834G = c9663o.m18834G();
            C9664o0 c9664o0 = C9654l.f39858a;
            if (objM18834G == c9664o0) {
                objM18834G = C9629d.m18747E(((Number) getter.invoke()).intValue());
                c9663o.m18852Z(objM18834G);
            }
            C9691x0 c9691x0 = (C9691x0) objM18834G;
            float f11 = 16;
            C4516i c4516i = C4516i.f22167a;
            InterfaceC4519l interfaceC4519lM748f = AbstractC0289b.m748f(c4516i, f11, f11);
            C4949d c4949d = AbstractC4961i.f23486a;
            C4981s c4981sM12408a = AbstractC4977q.m12408a(C4508a.f22148X, c9663o, 0);
            int i13 = c9663o.f39893P;
            InterfaceC9631d1 interfaceC9631d1M18868m = c9663o.m18868m();
            InterfaceC4519l interfaceC4519lM11936c = AbstractC4520m.m11936c(interfaceC4519lM748f, c9663o);
            InterfaceC1441k.f5830g.getClass();
            C1435i c1435i = C1438j.f5799b;
            c9663o.m18846T();
            if (c9663o.f39892O) {
                c9663o.m18867l(c1435i);
            } else {
                c9663o.m18858c0();
            }
            C9629d.m18755M(c4981sM12408a, C1438j.f5803f, c9663o);
            C9629d.m18755M(interfaceC9631d1M18868m, C1438j.f5802e, c9663o);
            C1432h c1432h = C1438j.f5804g;
            if (c9663o.f39892O || !AbstractC6405j.m14274b(c9663o.m18834G(), Integer.valueOf(i13))) {
                AbstractC0073a.m173y(i13, c9663o, i13, c1432h);
            }
            C9629d.m18755M(interfaceC4519lM11936c, C1438j.f5801d, c9663o);
            m5523e(str + " : " + c9691x0.m18965d() + " char", c9663o, 0);
            AbstractC10752c.m20083a(AbstractC0290c.m754b(c4516i, (float) 10), c9663o);
            float fM18965d = (float) c9691x0.m18965d();
            C5475d c5475d = new C5475d(0.0f, 100.0f);
            Object objM18834G2 = c9663o.m18834G();
            if (objM18834G2 == c9664o0) {
                objM18834G2 = new C7548a(i12, setter, c9691x0);
                c9663o.m18852Z(objM18834G2);
            }
            AbstractC8410k2.m17506a(fM18965d, (Function1) objM18834G2, null, false, c5475d, null, null, c9663o, 0);
            c9663o.m18871p(true);
        }
        C9641g1 c9641g1M18873r = c9663o.m18873r();
        if (c9641g1M18873r != null) {
            c9641g1M18873r.f39799d = new C8586o(getter, setter, str, i11, 0);
        }
    }

    /* JADX INFO: renamed from: l */
    public static final void m5530l(Function0 getter, Function1 setter, String str, C9663o c9663o, int i11) throws Throwable {
        String str2;
        AbstractC6405j.m14278f(getter, "getter");
        AbstractC6405j.m14278f(setter, "setter");
        c9663o.m18844R(-1700279605);
        int i12 = i11 | (c9663o.m18863h(getter) ? 4 : 2);
        if ((i11 & 48) == 0) {
            i12 |= c9663o.m18863h(setter) ? 32 : 16;
        }
        if ((i12 & 147) == 146 && c9663o.m18879x()) {
            c9663o.m18838L();
            str2 = str;
        } else {
            Object objM18834G = c9663o.m18834G();
            C9664o0 c9664o0 = C9654l.f39858a;
            if (objM18834G == c9664o0) {
                objM18834G = C9629d.m18748F(getter.invoke(), C9664o0.f39924f);
                c9663o.m18852Z(objM18834G);
            }
            InterfaceC9679t0 interfaceC9679t0 = (InterfaceC9679t0) objM18834G;
            C4516i c4516i = C4516i.f22167a;
            InterfaceC4519l interfaceC4519lM748f = AbstractC0289b.m748f(c4516i, 16, 2);
            C4982s0 c4982s0M12409a = AbstractC4978q0.m12409a(AbstractC4961i.f23486a, c9663o, 48);
            int i13 = c9663o.f39893P;
            InterfaceC9631d1 interfaceC9631d1M18868m = c9663o.m18868m();
            InterfaceC4519l interfaceC4519lM11936c = AbstractC4520m.m11936c(interfaceC4519lM748f, c9663o);
            InterfaceC1441k.f5830g.getClass();
            C1435i c1435i = C1438j.f5799b;
            c9663o.m18846T();
            if (c9663o.f39892O) {
                c9663o.m18867l(c1435i);
            } else {
                c9663o.m18858c0();
            }
            C1432h c1432h = C1438j.f5803f;
            C9629d.m18755M(c4982s0M12409a, c1432h, c9663o);
            C1432h c1432h2 = C1438j.f5802e;
            C9629d.m18755M(interfaceC9631d1M18868m, c1432h2, c9663o);
            C1432h c1432h3 = C1438j.f5804g;
            if (c9663o.f39892O || !AbstractC6405j.m14274b(c9663o.m18834G(), Integer.valueOf(i13))) {
                AbstractC0073a.m173y(i13, c9663o, i13, c1432h3);
            }
            C1432h c1432h4 = C1438j.f5801d;
            C9629d.m18755M(interfaceC4519lM11936c, c1432h4, c9663o);
            if (1.0f <= 0.0d) {
                throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero");
            }
            LayoutWeightElement layoutWeightElement = new LayoutWeightElement(1.0f, true);
            C4509b c4509b = C4508a.f22148X;
            C4981s c4981sM12408a = AbstractC4977q.m12408a(c4509b, c9663o, 0);
            int i14 = c9663o.f39893P;
            int i15 = i12;
            InterfaceC9631d1 interfaceC9631d1M18868m2 = c9663o.m18868m();
            InterfaceC4519l interfaceC4519lM11936c2 = AbstractC4520m.m11936c(layoutWeightElement, c9663o);
            c9663o.m18846T();
            if (c9663o.f39892O) {
                c9663o.m18867l(c1435i);
            } else {
                c9663o.m18858c0();
            }
            C9629d.m18755M(c4981sM12408a, c1432h, c9663o);
            C9629d.m18755M(interfaceC9631d1M18868m2, c1432h2, c9663o);
            if (c9663o.f39892O || !AbstractC6405j.m14274b(c9663o.m18834G(), Integer.valueOf(i14))) {
                AbstractC0073a.m173y(i14, c9663o, i14, c1432h3);
            }
            C9629d.m18755M(interfaceC4519lM11936c2, c1432h4, c9663o);
            str2 = str;
            m5523e(str2, c9663o, 6);
            c9663o.m18871p(true);
            C4981s c4981sM12408a2 = AbstractC4977q.m12408a(c4509b, c9663o, 0);
            int i16 = c9663o.f39893P;
            InterfaceC9631d1 interfaceC9631d1M18868m3 = c9663o.m18868m();
            InterfaceC4519l interfaceC4519lM11936c3 = AbstractC4520m.m11936c(c4516i, c9663o);
            c9663o.m18846T();
            if (c9663o.f39892O) {
                c9663o.m18867l(c1435i);
            } else {
                c9663o.m18858c0();
            }
            C9629d.m18755M(c4981sM12408a2, c1432h, c9663o);
            C9629d.m18755M(interfaceC9631d1M18868m3, c1432h2, c9663o);
            if (c9663o.f39892O || !AbstractC6405j.m14274b(c9663o.m18834G(), Integer.valueOf(i16))) {
                AbstractC0073a.m173y(i16, c9663o, i16, c1432h3);
            }
            C9629d.m18755M(interfaceC4519lM11936c3, c1432h4, c9663o);
            boolean zBooleanValue = ((Boolean) interfaceC9679t0.getValue()).booleanValue();
            boolean z9 = (i15 & 112) == 32;
            Object objM18834G2 = c9663o.m18834G();
            if (z9 || objM18834G2 == c9664o0) {
                objM18834G2 = new C7548a(6, setter, interfaceC9679t0);
                c9663o.m18852Z(objM18834G2);
            }
            AbstractC0296a.m773a(zBooleanValue, (Function1) objM18834G2, null, false, null, c9663o, 0);
            c9663o.m18871p(true);
            c9663o.m18871p(true);
        }
        C9641g1 c9641g1M18873r = c9663o.m18873r();
        if (c9641g1M18873r != null) {
            c9641g1M18873r.f39799d = new C8585n(getter, setter, str2, i11, 0);
        }
    }

    /* JADX INFO: renamed from: m */
    public static final void m5531m(C9663o c9663o, int i11) {
        C9663o c9663o2;
        c9663o.m18844R(-1954003706);
        if ((i11 & 3) == 2 && c9663o.m18879x()) {
            c9663o.m18838L();
            c9663o2 = c9663o;
        } else {
            c9663o2 = c9663o;
            AbstractC8427p.m17515b(AbstractC0977g.m2520b(-1939607350, new C0934w(22), c9663o), null, null, null, 0.0f, null, null, c9663o2, 6);
        }
        C9641g1 c9641g1M18873r = c9663o2.m18873r();
        if (c9641g1M18873r != null) {
            c9641g1M18873r.f39799d = new C0934w(i11, 24);
        }
    }
}
