package p474u9;

import androidx.compose.p017ui.draw.AbstractC0297a;
import kotlin.jvm.functions.Function1;
import p003a2.C0020d0;
import p135f1.InterfaceC4519l;
import p450t0.C9641g1;
import p450t0.C9663o;
import p502vd.AbstractC10752c;

/* JADX INFO: renamed from: u9.c6 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC10084c6 {
    /* JADX INFO: renamed from: a */
    public static final void m19334a(InterfaceC4519l interfaceC4519l, Function1 function1, C9663o c9663o, int i11) {
        c9663o.m18844R(-932836462);
        if ((((c9663o.m18861f(interfaceC4519l) ? 4 : 2) | i11 | (c9663o.m18863h(function1) ? 32 : 16)) & 19) == 18 && c9663o.m18879x()) {
            c9663o.m18838L();
        } else {
            AbstractC10752c.m20083a(AbstractC0297a.m775a(interfaceC4519l, function1), c9663o);
        }
        C9641g1 c9641g1M18873r = c9663o.m18873r();
        if (c9641g1M18873r != null) {
            c9641g1M18873r.f39799d = new C0020d0(interfaceC4519l, function1, i11, 2);
        }
    }
}
