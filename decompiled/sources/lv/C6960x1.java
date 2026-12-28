package lv;

import cz.C3604m;
import java.lang.reflect.Array;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.AbstractC6416u;
import kotlin.jvm.internal.C6410o;
import kotlin.jvm.internal.C6417v;
import kotlin.reflect.KProperty;
import mu.AbstractC7332o;
import p021ay.C0875c0;
import p038bx.AbstractC1226e;
import p224iv.InterfaceC5836d;
import p257k3.AbstractC6317a;
import p295lx.AbstractC7007p0;
import p295lx.AbstractC7022x;
import p295lx.AbstractC7027z0;
import p358ov.AbstractC8039i;
import p432rv.C9194e0;
import p432rv.InterfaceC9196f;
import p432rv.InterfaceC9203i;
import p432rv.InterfaceC9224s0;
import p522w9.AbstractC11152kd;
import p522w9.AbstractC11377we;
import p522w9.AbstractC11395xe;
import p545x9.AbstractC11732g6;
import p564xv.AbstractC12109d;
import p578y9.AbstractC12670uf;

/* JADX INFO: renamed from: lv.x1 */
/* JADX INFO: loaded from: classes2.dex */
public final class C6960x1 extends AbstractC6878a {

    /* JADX INFO: renamed from: f */
    public static final /* synthetic */ KProperty[] f30028f;

    /* JADX INFO: renamed from: a */
    public final AbstractC7022x f30029a;

    /* JADX INFO: renamed from: b */
    public final boolean f30030b;

    /* JADX INFO: renamed from: c */
    public final C6889c2 f30031c;

    /* JADX INFO: renamed from: d */
    public final C6889c2 f30032d;

    /* JADX INFO: renamed from: e */
    public final C6889c2 f30033e;

    static {
        C6410o c6410o = new C6410o(C6960x1.class, "classifier", "getClassifier()Lkotlin/reflect/KClassifier;", 0);
        C6417v c6417v = AbstractC6416u.f28156a;
        f30028f = new KProperty[]{c6417v.mo14292g(c6410o), AbstractC6317a.m14161e(C6960x1.class, "arguments", "getArguments()Ljava/util/List;", 0, c6417v)};
    }

    public C6960x1(AbstractC7022x type, Function0 function0, boolean z9) {
        AbstractC6405j.m14278f(type, "type");
        this.f30029a = type;
        this.f30030b = z9;
        C6889c2 c6889c2 = function0 instanceof C6889c2 ? (C6889c2) function0 : null;
        this.f30031c = c6889c2 == null ? function0 != null ? AbstractC11377we.m20634a(null, function0) : null : c6889c2;
        this.f30032d = AbstractC11377we.m20634a(null, new C6951u1(this, 0));
        this.f30033e = AbstractC11377we.m20634a(null, new C3604m(9, this, function0, false));
    }

    @Override // p224iv.InterfaceC5857u
    /* JADX INFO: renamed from: a */
    public final boolean mo13404a() {
        return this.f30029a.mo15124k0();
    }

    @Override // p224iv.InterfaceC5857u
    /* JADX INFO: renamed from: d */
    public final List mo13405d() {
        KProperty kProperty = f30028f[1];
        Object objInvoke = this.f30033e.invoke();
        AbstractC6405j.m14277e(objInvoke, "getValue(...)");
        return (List) objInvoke;
    }

    @Override // p224iv.InterfaceC5857u
    /* JADX INFO: renamed from: e */
    public final InterfaceC5836d mo13406e() {
        KProperty kProperty = f30028f[0];
        return (InterfaceC5836d) this.f30032d.invoke();
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C6960x1)) {
            return false;
        }
        C6960x1 c6960x1 = (C6960x1) obj;
        return AbstractC6405j.m14274b(this.f30029a, c6960x1.f30029a) && AbstractC6405j.m14274b(mo13406e(), c6960x1.mo13406e()) && mo13405d().equals(c6960x1.mo13405d());
    }

    /* JADX INFO: renamed from: f */
    public final InterfaceC5836d m15112f(AbstractC7022x abstractC7022x) {
        AbstractC7022x abstractC7022xMo15190b;
        if (this.f30030b) {
            InterfaceC9203i interfaceC9203iMo13435f = abstractC7022x.mo15168i0().mo13435f();
            C9194e0 c9194e0 = interfaceC9203iMo13435f instanceof C9194e0 ? (C9194e0) interfaceC9203iMo13435f : null;
            if (c9194e0 != null) {
                return new C6948t1(AbstractC1226e.m2946g(c9194e0));
            }
        }
        InterfaceC9203i interfaceC9203iMo13435f2 = abstractC7022x.mo15168i0().mo13435f();
        if (interfaceC9203iMo13435f2 instanceof InterfaceC9196f) {
            Class clsM15094j = AbstractC6917j2.m15094j((InterfaceC9196f) interfaceC9203iMo13435f2);
            if (clsM15094j != null) {
                if (!AbstractC8039i.m17080y(abstractC7022x)) {
                    if (AbstractC7027z0.m15230e(abstractC7022x)) {
                        return new C6891d0(clsM15094j);
                    }
                    Class cls = (Class) AbstractC12109d.f46038b.get(clsM15094j);
                    if (cls != null) {
                        clsM15094j = cls;
                    }
                    return new C6891d0(clsM15094j);
                }
                AbstractC7007p0 abstractC7007p0 = (AbstractC7007p0) AbstractC7332o.m15751m0(abstractC7022x.mo15166R());
                if (abstractC7007p0 == null || (abstractC7022xMo15190b = abstractC7007p0.mo15190b()) == null) {
                    return new C6891d0(clsM15094j);
                }
                InterfaceC5836d interfaceC5836dM15112f = m15112f(AbstractC11732g6.m21030h(abstractC7022xMo15190b));
                if (interfaceC5836dM15112f != null) {
                    return new C6891d0(Array.newInstance((Class<?>) AbstractC12670uf.m22192b(AbstractC11152kd.m20444a(interfaceC5836dM15112f)), 0).getClass());
                }
                throw new C0875c0("Cannot determine classifier for array element type: " + this);
            }
        } else if (interfaceC9203iMo13435f2 instanceof InterfaceC9224s0) {
            return new C6966z1(null, (InterfaceC9224s0) interfaceC9203iMo13435f2);
        }
        return null;
    }

    public final int hashCode() {
        int iHashCode = this.f30029a.hashCode() * 31;
        InterfaceC5836d interfaceC5836dMo13406e = mo13406e();
        return mo13405d().hashCode() + ((iHashCode + (interfaceC5836dMo13406e != null ? interfaceC5836dMo13406e.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return AbstractC11395xe.m20665d(this);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C6960x1(AbstractC7022x type, Function0 function0) {
        this(type, function0, false);
        AbstractC6405j.m14278f(type, "type");
    }
}
