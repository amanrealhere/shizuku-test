package p565xw;

import java.util.Collection;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7332o;
import mx.InterfaceC7395c;
import p016an.C0275a;
import p295lx.InterfaceC7001m0;
import p432rv.EnumC9187c;
import p432rv.InterfaceC9184b;
import p432rv.InterfaceC9190d;
import p432rv.InterfaceC9196f;
import p432rv.InterfaceC9197f0;
import p432rv.InterfaceC9209l;
import p432rv.InterfaceC9216o0;
import p432rv.InterfaceC9224s0;
import p432rv.InterfaceC9233x;
import p488uv.AbstractC10426b0;

/* JADX INFO: renamed from: xw.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C12136c implements InterfaceC7395c {

    /* JADX INFO: renamed from: a */
    public static final C12136c f46072a = new C12136c();

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ void m21562b(int i11) {
        Object[] objArr = new Object[3];
        if (i11 != 1) {
            objArr[0] = "a";
        } else {
            objArr[0] = "b";
        }
        objArr[1] = "kotlin/reflect/jvm/internal/impl/resolve/OverridingUtil$1";
        objArr[2] = "equals";
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
    }

    /* JADX INFO: renamed from: e */
    public static InterfaceC9216o0 m21563e(InterfaceC9184b interfaceC9184b) {
        while (interfaceC9184b instanceof InterfaceC9190d) {
            InterfaceC9190d interfaceC9190d = (InterfaceC9190d) interfaceC9184b;
            if (interfaceC9190d.mo16238f() != EnumC9187c.FAKE_OVERRIDE) {
                break;
            }
            Collection collectionMo16242k = interfaceC9190d.mo16242k();
            AbstractC6405j.m14277e(collectionMo16242k, "getOverriddenDescriptors(...)");
            interfaceC9184b = (InterfaceC9190d) AbstractC7332o.m15750l0(collectionMo16242k);
            if (interfaceC9184b == null) {
                return null;
            }
        }
        return interfaceC9184b.mo13478o();
    }

    @Override // mx.InterfaceC7395c
    /* JADX INFO: renamed from: a */
    public boolean mo581a(InterfaceC7001m0 interfaceC7001m0, InterfaceC7001m0 interfaceC7001m1) {
        if (interfaceC7001m0 == null) {
            m21562b(0);
            throw null;
        }
        if (interfaceC7001m1 != null) {
            return interfaceC7001m0.equals(interfaceC7001m1);
        }
        m21562b(1);
        throw null;
    }

    /* JADX INFO: renamed from: c */
    public boolean m21564c(InterfaceC9209l interfaceC9209l, InterfaceC9209l interfaceC9209l2, boolean z9) {
        if ((interfaceC9209l instanceof InterfaceC9196f) && (interfaceC9209l2 instanceof InterfaceC9196f)) {
            return AbstractC6405j.m14274b(((InterfaceC9196f) interfaceC9209l).mo13451s(), ((InterfaceC9196f) interfaceC9209l2).mo13451s());
        }
        if ((interfaceC9209l instanceof InterfaceC9224s0) && (interfaceC9209l2 instanceof InterfaceC9224s0)) {
            return m21565d((InterfaceC9224s0) interfaceC9209l, (InterfaceC9224s0) interfaceC9209l2, z9, C12134a.f46069a);
        }
        if (!(interfaceC9209l instanceof InterfaceC9184b) || !(interfaceC9209l2 instanceof InterfaceC9184b)) {
            return ((interfaceC9209l instanceof InterfaceC9197f0) && (interfaceC9209l2 instanceof InterfaceC9197f0)) ? AbstractC6405j.m14274b(((AbstractC10426b0) ((InterfaceC9197f0) interfaceC9209l)).f41696f, ((AbstractC10426b0) ((InterfaceC9197f0) interfaceC9209l2)).f41696f) : AbstractC6405j.m14274b(interfaceC9209l, interfaceC9209l2);
        }
        InterfaceC9184b interfaceC9184b = (InterfaceC9184b) interfaceC9209l;
        InterfaceC9184b interfaceC9184b2 = (InterfaceC9184b) interfaceC9209l2;
        if (!interfaceC9184b.equals(interfaceC9184b2)) {
            if (AbstractC6405j.m14274b(interfaceC9184b.getName(), interfaceC9184b2.getName()) && ((!(interfaceC9184b instanceof InterfaceC9233x) || !(interfaceC9184b2 instanceof InterfaceC9233x) || ((InterfaceC9233x) interfaceC9184b).mo13439D() == ((InterfaceC9233x) interfaceC9184b2).mo13439D()) && ((!AbstractC6405j.m14274b(interfaceC9184b.mo14041j(), interfaceC9184b2.mo14041j()) || (z9 && AbstractC6405j.m14274b(m21563e(interfaceC9184b), m21563e(interfaceC9184b2)))) && !AbstractC12138e.m21579n(interfaceC9184b) && !AbstractC12138e.m21579n(interfaceC9184b2)))) {
                InterfaceC9209l interfaceC9209lMo14041j = interfaceC9184b.mo14041j();
                InterfaceC9209l interfaceC9209lMo14041j2 = interfaceC9184b2.mo14041j();
                if (((interfaceC9209lMo14041j instanceof InterfaceC9190d) || (interfaceC9209lMo14041j2 instanceof InterfaceC9190d)) ? false : m21564c(interfaceC9209lMo14041j, interfaceC9209lMo14041j2, z9)) {
                    C12148o c12148o = new C12148o(new C0275a(interfaceC9184b, interfaceC9184b2, z9));
                    EnumC12146m enumC12146mM21596b = c12148o.m21614m(interfaceC9184b, interfaceC9184b2, null, true).m21596b();
                    EnumC12146m enumC12146m = EnumC12146m.OVERRIDABLE;
                    if (enumC12146mM21596b != enumC12146m || c12148o.m21614m(interfaceC9184b2, interfaceC9184b, null, true).m21596b() != enumC12146m) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    /* JADX INFO: renamed from: d */
    public boolean m21565d(InterfaceC9224s0 a11, InterfaceC9224s0 b9, boolean z9, Function2 function2) {
        AbstractC6405j.m14278f(a11, "a");
        AbstractC6405j.m14278f(b9, "b");
        if (a11.equals(b9)) {
            return true;
        }
        if (AbstractC6405j.m14274b(a11.mo14041j(), b9.mo14041j())) {
            return false;
        }
        InterfaceC9209l interfaceC9209lMo14041j = a11.mo14041j();
        InterfaceC9209l interfaceC9209lMo14041j2 = b9.mo14041j();
        return (((interfaceC9209lMo14041j instanceof InterfaceC9190d) || (interfaceC9209lMo14041j2 instanceof InterfaceC9190d)) ? ((Boolean) function2.invoke(interfaceC9209lMo14041j, interfaceC9209lMo14041j2)).booleanValue() : m21564c(interfaceC9209lMo14041j, interfaceC9209lMo14041j2, z9)) && a11.getIndex() == b9.getIndex();
    }
}
