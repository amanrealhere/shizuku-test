package p565xw;

import kotlin.jvm.internal.AbstractC6405j;
import p038bx.AbstractC1226e;
import p295lx.AbstractC6977b0;
import p295lx.AbstractC7022x;
import p295lx.AbstractC7027z0;
import p432rv.AbstractC9226t0;
import p432rv.C9185b0;
import p432rv.C9229v;
import p432rv.InterfaceC9190d;
import p432rv.InterfaceC9196f;
import p432rv.InterfaceC9203i;
import p432rv.InterfaceC9209l;
import p432rv.InterfaceC9212m0;
import p432rv.InterfaceC9230v0;
import p488uv.C10440i0;
import p489uw.C10470c;
import p489uw.C10473f;
import p578y9.AbstractC12674v1;

/* JADX INFO: renamed from: xw.i */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC12142i {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int f46074a = 0;

    static {
        C10470c c10470c = new C10470c("kotlin.jvm.JvmInline");
        c10470c.m19761b();
        C10473f c10473fM19768g = c10470c.f41884a.m19768g();
        C10470c c10470c2 = C10470c.f41883c;
        AbstractC12674v1.m22197a(c10473fM19768g).f41884a.m19765c();
        new C10470c("kotlin.jvm.JvmName");
    }

    /* JADX INFO: renamed from: a */
    public static final boolean m21585a(InterfaceC9190d interfaceC9190d) {
        AbstractC9226t0 abstractC9226t0Mo13450r0;
        AbstractC6405j.m14278f(interfaceC9190d, "<this>");
        if (!(interfaceC9190d instanceof C10440i0)) {
            return false;
        }
        InterfaceC9212m0 interfaceC9212m0M19686Z0 = ((C10440i0) interfaceC9190d).m19686Z0();
        AbstractC6405j.m14277e(interfaceC9212m0M19686Z0, "getCorrespondingProperty(...)");
        if (interfaceC9212m0M19686Z0.mo16236c0() != null) {
            return false;
        }
        InterfaceC9209l interfaceC9209lMo14041j = interfaceC9212m0M19686Z0.mo14041j();
        InterfaceC9196f interfaceC9196f = interfaceC9209lMo14041j instanceof InterfaceC9196f ? (InterfaceC9196f) interfaceC9209lMo14041j : null;
        if (interfaceC9196f == null || (abstractC9226t0Mo13450r0 = interfaceC9196f.mo13450r0()) == null) {
            return false;
        }
        C10473f name = interfaceC9212m0M19686Z0.getName();
        AbstractC6405j.m14277e(name, "getName(...)");
        return abstractC9226t0Mo13450r0.mo18455a(name);
    }

    /* JADX INFO: renamed from: b */
    public static final boolean m21586b(InterfaceC9209l interfaceC9209l) {
        AbstractC6405j.m14278f(interfaceC9209l, "<this>");
        return (interfaceC9209l instanceof InterfaceC9196f) && (((InterfaceC9196f) interfaceC9209l).mo13450r0() instanceof C9229v);
    }

    /* JADX INFO: renamed from: c */
    public static final boolean m21587c(InterfaceC9209l interfaceC9209l) {
        AbstractC6405j.m14278f(interfaceC9209l, "<this>");
        return (interfaceC9209l instanceof InterfaceC9196f) && (((InterfaceC9196f) interfaceC9209l).mo13450r0() instanceof C9185b0);
    }

    /* JADX INFO: renamed from: d */
    public static final boolean m21588d(InterfaceC9230v0 interfaceC9230v0) {
        if (interfaceC9230v0.mo16236c0() != null) {
            return false;
        }
        InterfaceC9209l interfaceC9209lMo14041j = interfaceC9230v0.mo14041j();
        C10473f c10473f = null;
        InterfaceC9196f interfaceC9196f = interfaceC9209lMo14041j instanceof InterfaceC9196f ? (InterfaceC9196f) interfaceC9209lMo14041j : null;
        if (interfaceC9196f != null) {
            int i11 = AbstractC1226e.f5141a;
            AbstractC9226t0 abstractC9226t0Mo13450r0 = interfaceC9196f.mo13450r0();
            C9229v c9229v = abstractC9226t0Mo13450r0 instanceof C9229v ? (C9229v) abstractC9226t0Mo13450r0 : null;
            if (c9229v != null) {
                c10473f = c9229v.f38105a;
            }
        }
        return AbstractC6405j.m14274b(c10473f, interfaceC9230v0.getName());
    }

    /* JADX INFO: renamed from: e */
    public static final boolean m21589e(InterfaceC9209l interfaceC9209l) {
        AbstractC6405j.m14278f(interfaceC9209l, "<this>");
        return m21586b(interfaceC9209l) || m21587c(interfaceC9209l);
    }

    /* JADX INFO: renamed from: f */
    public static final boolean m21590f(AbstractC7022x abstractC7022x) {
        InterfaceC9203i interfaceC9203iMo13435f = abstractC7022x.mo15168i0().mo13435f();
        if (interfaceC9203iMo13435f != null) {
            return m21589e(interfaceC9203iMo13435f);
        }
        return false;
    }

    /* JADX INFO: renamed from: g */
    public static final boolean m21591g(AbstractC7022x abstractC7022x) {
        AbstractC6405j.m14278f(abstractC7022x, "<this>");
        InterfaceC9203i interfaceC9203iMo13435f = abstractC7022x.mo15168i0().mo13435f();
        return (interfaceC9203iMo13435f == null || !m21587c(interfaceC9203iMo13435f) || AbstractC7027z0.m15230e(abstractC7022x)) ? false : true;
    }

    /* JADX INFO: renamed from: h */
    public static final AbstractC6977b0 m21592h(AbstractC7022x abstractC7022x) {
        AbstractC6405j.m14278f(abstractC7022x, "<this>");
        InterfaceC9203i interfaceC9203iMo13435f = abstractC7022x.mo15168i0().mo13435f();
        InterfaceC9196f interfaceC9196f = interfaceC9203iMo13435f instanceof InterfaceC9196f ? (InterfaceC9196f) interfaceC9203iMo13435f : null;
        if (interfaceC9196f != null) {
            int i11 = AbstractC1226e.f5141a;
            AbstractC9226t0 abstractC9226t0Mo13450r0 = interfaceC9196f.mo13450r0();
            C9229v c9229v = abstractC9226t0Mo13450r0 instanceof C9229v ? (C9229v) abstractC9226t0Mo13450r0 : null;
            if (c9229v != null) {
                return (AbstractC6977b0) c9229v.f38106b;
            }
        }
        return null;
    }
}
