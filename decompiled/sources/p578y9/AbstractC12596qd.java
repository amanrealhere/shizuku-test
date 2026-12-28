package p578y9;

import android.view.View;
import java.util.UUID;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import p003a2.C0012a1;
import p004a3.AbstractC0073a;
import p024b1.C0971a;
import p024b1.C0972b;
import p042c2.C1432h;
import p042c2.C1435i;
import p042c2.C1438j;
import p042c2.InterfaceC1441k;
import p081d2.AbstractC3740e1;
import p081d2.AbstractC3787q0;
import p135f1.AbstractC4520m;
import p135f1.InterfaceC4519l;
import p450t0.C9629d;
import p450t0.C9641g1;
import p450t0.C9654l;
import p450t0.C9660n;
import p450t0.C9663o;
import p450t0.C9664o0;
import p450t0.InterfaceC9631d1;
import p450t0.InterfaceC9679t0;
import p474u9.AbstractC10289w;
import p494v2.EnumC10649j;
import p494v2.InterfaceC10641b;
import p572y2.C12244a;
import p572y2.C12245b;
import p572y2.C12247d;
import p572y2.C12248e;
import p572y2.C12249f;
import p572y2.C12253j;
import p572y2.C12254k;
import p572y2.DialogC12256m;

/* JADX INFO: renamed from: y9.qd */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC12596qd {
    /* JADX INFO: renamed from: a */
    public static final void m22126a(Function0 function0, C12254k c12254k, C0972b c0972b, C9663o c9663o, int i11) {
        int i12;
        boolean z9;
        EnumC10649j enumC10649j;
        Object obj;
        C9663o c9663o2;
        c9663o.m18844R(-2032877254);
        if ((i11 & 6) == 0) {
            i12 = (c9663o.m18863h(function0) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= c9663o.m18861f(c12254k) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i12 |= c9663o.m18863h(c0972b) ? 256 : 128;
        }
        int i13 = i12;
        if ((i13 & 147) == 146 && c9663o.m18879x()) {
            c9663o.m18838L();
            c9663o2 = c9663o;
        } else {
            View view = (View) c9663o.m18866k(AbstractC3787q0.f20156f);
            InterfaceC10641b interfaceC10641b = (InterfaceC10641b) c9663o.m18866k(AbstractC3740e1.f20008f);
            EnumC10649j enumC10649j2 = (EnumC10649j) c9663o.m18866k(AbstractC3740e1.f20014l);
            C9660n c9660nM18750H = C9629d.m18750H(c9663o);
            InterfaceC9679t0 interfaceC9679t0M18751I = C9629d.m18751I(c0972b, c9663o);
            C9663o c9663o3 = c9663o;
            UUID uuid = (UUID) AbstractC10289w.m19553b(new Object[0], null, C12248e.f46454c, c9663o, 3072, 6);
            boolean zM18861f = c9663o3.m18861f(view) | c9663o3.m18861f(interfaceC10641b);
            Object objM18834G = c9663o3.m18834G();
            C9664o0 c9664o0 = C9654l.f39858a;
            if (zM18861f || objM18834G == c9664o0) {
                z9 = true;
                enumC10649j = enumC10649j2;
                DialogC12256m dialogC12256m = new DialogC12256m(function0, c12254k, view, enumC10649j, interfaceC10641b, uuid);
                C0972b c0972b2 = new C0972b(new C12247d(interfaceC9679t0M18751I, 1), 488261145, true);
                C12253j c12253j = dialogC12256m.f46470d;
                c12253j.setParentCompositionContext(c9660nM18750H);
                c12253j.f46462M.setValue(c0972b2);
                c12253j.f46464V1 = true;
                if (c12253j.f19907d == null && !c12253j.isAttachedToWindow()) {
                    throw new IllegalStateException("createComposition requires either a parent reference or the View to be attachedto a window. Attach the View or call setParentCompositionReference.");
                }
                c12253j.m11010d();
                c9663o3.m18852Z(dialogC12256m);
                obj = dialogC12256m;
            } else {
                obj = objM18834G;
                z9 = true;
                enumC10649j = enumC10649j2;
            }
            DialogC12256m dialogC12256m2 = (DialogC12256m) obj;
            boolean zM18863h = c9663o3.m18863h(dialogC12256m2);
            Object objM18834G2 = c9663o3.m18834G();
            if (zM18863h || objM18834G2 == c9664o0) {
                objM18834G2 = new C12244a(dialogC12256m2, 0);
                c9663o3.m18852Z(objM18834G2);
            }
            C9629d.m18762c(dialogC12256m2, (Function1) objM18834G2, c9663o3);
            boolean zM18863h2 = c9663o3.m18863h(dialogC12256m2) | ((i13 & 14) == 4 ? z9 : false) | ((i13 & 112) == 32 ? z9 : false) | c9663o3.m18861f(enumC10649j);
            Object objM18834G3 = c9663o3.m18834G();
            if (zM18863h2 || objM18834G3 == c9664o0) {
                objM18834G3 = new C12245b(dialogC12256m2, function0, c12254k, enumC10649j);
                c9663o3.m18852Z(objM18834G3);
            }
            C9629d.m18764e((Function0) objM18834G3, c9663o3);
            c9663o2 = c9663o3;
        }
        C9641g1 c9641g1M18873r = c9663o2.m18873r();
        if (c9641g1M18873r != null) {
            c9641g1M18873r.f39799d = new C0012a1(function0, c12254k, c0972b, i11, 4);
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m22127b(InterfaceC4519l interfaceC4519l, C0972b c0972b, C9663o c9663o, int i11) {
        int i12;
        c9663o.m18844R(-1177876616);
        if ((i11 & 6) == 0) {
            i12 = (c9663o.m18861f(interfaceC4519l) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= c9663o.m18863h(c0972b) ? 32 : 16;
        }
        if ((i12 & 19) == 18 && c9663o.m18879x()) {
            c9663o.m18838L();
        } else {
            int i13 = c9663o.f39893P;
            InterfaceC9631d1 interfaceC9631d1M18868m = c9663o.m18868m();
            InterfaceC4519l interfaceC4519lM11936c = AbstractC4520m.m11936c(interfaceC4519l, c9663o);
            InterfaceC1441k.f5830g.getClass();
            C1435i c1435i = C1438j.f5799b;
            int i14 = (((((i12 << 3) & 112) | (((i12 >> 3) & 14) | 384)) << 6) & 896) | 6;
            c9663o.m18846T();
            if (c9663o.f39892O) {
                c9663o.m18867l(c1435i);
            } else {
                c9663o.m18858c0();
            }
            C9629d.m18755M(C12249f.f46457a, C1438j.f5803f, c9663o);
            C9629d.m18755M(interfaceC9631d1M18868m, C1438j.f5802e, c9663o);
            C1432h c1432h = C1438j.f5804g;
            if (c9663o.f39892O || !AbstractC6405j.m14274b(c9663o.m18834G(), Integer.valueOf(i13))) {
                AbstractC0073a.m173y(i13, c9663o, i13, c1432h);
            }
            C9629d.m18755M(interfaceC4519lM11936c, C1438j.f5801d, c9663o);
            c0972b.invoke(c9663o, Integer.valueOf((i14 >> 6) & 14));
            c9663o.m18871p(true);
        }
        C9641g1 c9641g1M18873r = c9663o.m18873r();
        if (c9641g1M18873r != null) {
            c9641g1M18873r.f39799d = new C0971a((Object) interfaceC4519l, c0972b, i11, 5);
        }
    }
}
