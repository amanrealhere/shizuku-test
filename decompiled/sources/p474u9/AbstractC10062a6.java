package p474u9;

import p038bx.AbstractC1226e;
import p295lx.AbstractC7022x;
import p358ov.AbstractC8047q;
import p432rv.InterfaceC9196f;
import p432rv.InterfaceC9203i;
import p432rv.InterfaceC9224s0;
import p545x9.AbstractC11732g6;
import p565xw.AbstractC12142i;

/* JADX INFO: renamed from: u9.a6 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC10062a6 {
    /* JADX INFO: renamed from: a */
    public static final boolean m19323a(AbstractC7022x abstractC7022x) {
        InterfaceC9203i interfaceC9203iMo13435f = abstractC7022x.mo15168i0().mo13435f();
        if (interfaceC9203iMo13435f != null && ((AbstractC12142i.m21586b(interfaceC9203iMo13435f) && AbstractC12142i.m21589e(interfaceC9203iMo13435f) && !AbstractC1226e.m2946g((InterfaceC9196f) interfaceC9203iMo13435f).equals(AbstractC8047q.f34095h)) || AbstractC12142i.m21591g(abstractC7022x))) {
            return true;
        }
        InterfaceC9203i interfaceC9203iMo13435f2 = abstractC7022x.mo15168i0().mo13435f();
        InterfaceC9224s0 interfaceC9224s0 = interfaceC9203iMo13435f2 instanceof InterfaceC9224s0 ? (InterfaceC9224s0) interfaceC9203iMo13435f2 : null;
        return interfaceC9224s0 != null && m19323a(AbstractC11732g6.m21028f(interfaceC9224s0));
    }
}
