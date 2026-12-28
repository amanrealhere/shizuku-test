package p225iw;

import aq.C0726b0;
import gw.InterfaceC5197h;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.WildcardType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.AbstractC6416u;
import kotlin.jvm.internal.C6410o;
import kotlin.jvm.internal.C6417v;
import kotlin.reflect.KProperty;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import p004a3.C0076d;
import p038bx.AbstractC1226e;
import p129ew.AbstractC4336w;
import p201hw.C5480a;
import p257k3.AbstractC6317a;
import p271kx.C6448h;
import p271kx.C6449i;
import p271kx.C6452l;
import p271kx.InterfaceC6456p;
import p294lw.InterfaceC6967a;
import p294lw.InterfaceC6970d;
import p295lx.AbstractC6977b0;
import p295lx.AbstractC6979c;
import p295lx.AbstractC7007p0;
import p295lx.AbstractC7022x;
import p295lx.EnumC6981c1;
import p295lx.EnumC7023x0;
import p329nx.C7694l;
import p329nx.EnumC7693k;
import p358ov.AbstractC8039i;
import p358ov.AbstractC8046p;
import p432rv.InterfaceC9196f;
import p432rv.InterfaceC9203i;
import p432rv.InterfaceC9216o0;
import p432rv.InterfaceC9224s0;
import p474u9.AbstractC10308x8;
import p488uv.C10458r0;
import p489uw.C10469b;
import p489uw.C10470c;
import p489uw.C10473f;
import p522w9.AbstractC11190md;
import p522w9.AbstractC11208nc;
import p532wv.C11528f;
import p533ww.C11539k;
import p564xv.AbstractC12109d;
import p564xv.C12111e;
import p564xv.C12112e0;
import p564xv.C12114g;
import p564xv.C12115h;
import p564xv.C12116i;
import p564xv.C12123p;
import p564xv.C12124q;
import p564xv.C12127t;
import p564xv.C12129v;
import p564xv.C12133z;
import zw.AbstractC13195g;
import zw.C13188a;
import zw.C13196h;
import zw.C13197i;
import zw.C13206r;
import zw.C13209u;
import zw.C13211w;
import zw.C13214z;

/* JADX INFO: renamed from: iw.f */
/* JADX INFO: loaded from: classes2.dex */
public final class C5873f implements InterfaceC5197h {

    /* JADX INFO: renamed from: h */
    public static final /* synthetic */ KProperty[] f26399h;

    /* JADX INFO: renamed from: a */
    public final C0726b0 f26400a;

    /* JADX INFO: renamed from: b */
    public final C12111e f26401b;

    /* JADX INFO: renamed from: c */
    public final C6448h f26402c;

    /* JADX INFO: renamed from: d */
    public final C6449i f26403d;

    /* JADX INFO: renamed from: e */
    public final C11528f f26404e;

    /* JADX INFO: renamed from: f */
    public final C6449i f26405f;

    /* JADX INFO: renamed from: g */
    public final boolean f26406g;

    static {
        C6410o c6410o = new C6410o(C5873f.class, "fqName", "getFqName()Lorg/jetbrains/kotlin/name/FqName;", 0);
        C6417v c6417v = AbstractC6416u.f28156a;
        f26399h = new KProperty[]{c6417v.mo14292g(c6410o), AbstractC6317a.m14161e(C5873f.class, "type", "getType()Lorg/jetbrains/kotlin/types/SimpleType;", 0, c6417v), AbstractC6317a.m14161e(C5873f.class, "allValueArguments", "getAllValueArguments()Ljava/util/Map;", 0, c6417v)};
    }

    public C5873f(C0726b0 c11, C12111e javaAnnotation, boolean z9) {
        AbstractC6405j.m14278f(c11, "c");
        AbstractC6405j.m14278f(javaAnnotation, "javaAnnotation");
        this.f26400a = c11;
        this.f26401b = javaAnnotation;
        C5480a c5480a = (C5480a) c11.f3519b;
        InterfaceC6456p interfaceC6456p = c5480a.f25230a;
        C5871e c5871e = new C5871e(this, 0);
        C6452l c6452l = (C6452l) interfaceC6456p;
        c6452l.getClass();
        this.f26402c = new C6448h(c6452l, c5871e);
        C5871e c5871e2 = new C5871e(this, 1);
        C6452l c6452l2 = (C6452l) interfaceC6456p;
        c6452l2.getClass();
        this.f26403d = new C6449i(c6452l2, c5871e2);
        this.f26404e = c5480a.f25239j.m20734b(javaAnnotation);
        C5871e c5871e3 = new C5871e(this, 2);
        C6452l c6452l3 = (C6452l) interfaceC6456p;
        c6452l3.getClass();
        this.f26405f = new C6449i(c6452l3, c5871e3);
        this.f26406g = z9;
    }

    @Override // sv.InterfaceC9536b
    /* JADX INFO: renamed from: a */
    public final C10470c mo12356a() {
        KProperty p3 = f26399h[0];
        C6448h c6448h = this.f26402c;
        AbstractC6405j.m14278f(c6448h, "<this>");
        AbstractC6405j.m14278f(p3, "p");
        return (C10470c) c6448h.invoke();
    }

    @Override // sv.InterfaceC9536b
    /* JADX INFO: renamed from: b */
    public final Map mo12357b() {
        return (Map) AbstractC11190md.m20489a(this.f26405f, f26399h[2]);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: c */
    public final AbstractC13195g m13430c(InterfaceC6967a interfaceC6967a) {
        InterfaceC6970d c12116i;
        AbstractC7022x abstractC7022xM17087h;
        if (interfaceC6967a instanceof C12129v) {
            return C13196h.m22668b(((C12129v) interfaceC6967a).f46065b, null);
        }
        if (interfaceC6967a instanceof C12127t) {
            Enum r11 = ((C12127t) interfaceC6967a).f46063b;
            Class<?> enclosingClass = r11.getClass();
            if (!enclosingClass.isEnum()) {
                enclosingClass = enclosingClass.getEnclosingClass();
            }
            AbstractC6405j.m14275c(enclosingClass);
            return new C13197i(AbstractC12109d.m21542a(enclosingClass), C10473f.m19773e(r11.name()));
        }
        boolean z9 = interfaceC6967a instanceof C12115h;
        C0726b0 c0726b0 = this.f26400a;
        if (z9) {
            C12115h c12115h = (C12115h) interfaceC6967a;
            C10473f c10473f = c12115h.f46047a;
            if (c10473f == null) {
                c10473f = AbstractC4336w.f21643b;
            }
            AbstractC6405j.m14275c(c10473f);
            ArrayList arrayListM21548a = c12115h.m21548a();
            if (!AbstractC6979c.m15149k((AbstractC6977b0) AbstractC11190md.m20489a(this.f26403d, f26399h[1]))) {
                InterfaceC9196f interfaceC9196fM2943d = AbstractC1226e.m2943d(this);
                AbstractC6405j.m14275c(interfaceC9196fM2943d);
                C10458r0 c10458r0M19566b = AbstractC10308x8.m19566b(c10473f, interfaceC9196fM2943d);
                if (c10458r0M19566b == null || (abstractC7022xM17087h = c10458r0M19566b.getType()) == null) {
                    abstractC7022xM17087h = ((C5480a) c0726b0.f3519b).f25244o.mo16225e().m17087h(C7694l.m16251c(EnumC7693k.UNKNOWN_ARRAY_ELEMENT_TYPE_OF_ANNOTATION_ARGUMENT, new String[0]), EnumC6981c1.INVARIANT);
                }
                ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(arrayListM21548a, 10));
                Iterator it = arrayListM21548a.iterator();
                while (it.hasNext()) {
                    AbstractC13195g abstractC13195gM13430c = m13430c((InterfaceC6967a) it.next());
                    if (abstractC13195gM13430c == null) {
                        abstractC13195gM13430c = new C13211w(null);
                    }
                    arrayList.add(abstractC13195gM13430c);
                }
                return new C13214z(arrayList, abstractC7022xM17087h);
            }
        } else {
            if (interfaceC6967a instanceof C12114g) {
                return new C13188a((Object) new C5873f(c0726b0, new C12111e(((C12114g) interfaceC6967a).f46048b), false));
            }
            if (interfaceC6967a instanceof C12123p) {
                Class cls = ((C12123p) interfaceC6967a).f46059b;
                if (cls.isPrimitive()) {
                    c12116i = new C12133z(cls);
                } else if ((cls instanceof GenericArrayType) || cls.isArray()) {
                    c12116i = new C12116i(cls);
                } else {
                    c12116i = cls instanceof WildcardType ? new C12112e0((WildcardType) cls) : new C12124q(cls);
                }
                AbstractC7022x abstractC7022xM203J = ((C0076d) c0726b0.f3522e).m203J(c12116i, AbstractC11208nc.m20503a(EnumC7023x0.COMMON, false, null, 7));
                if (!AbstractC6979c.m15149k(abstractC7022xM203J)) {
                    AbstractC7022x abstractC7022xMo15190b = abstractC7022xM203J;
                    int i11 = 0;
                    while (AbstractC8039i.m17080y(abstractC7022xMo15190b)) {
                        abstractC7022xMo15190b = ((AbstractC7007p0) AbstractC7332o.m15749k0(abstractC7022xMo15190b.mo15166R())).mo15190b();
                        AbstractC6405j.m14277e(abstractC7022xMo15190b, "getType(...)");
                        i11++;
                    }
                    InterfaceC9203i interfaceC9203iMo13435f = abstractC7022xMo15190b.mo15168i0().mo13435f();
                    if (interfaceC9203iMo13435f instanceof InterfaceC9196f) {
                        C10469b c10469bM2945f = AbstractC1226e.m2945f(interfaceC9203iMo13435f);
                        return c10469bM2945f == null ? new C13209u(new C13206r(abstractC7022xM203J)) : new C13209u(c10469bM2945f, i11);
                    }
                    if (interfaceC9203iMo13435f instanceof InterfaceC9224s0) {
                        C10470c c10470cM19770i = AbstractC8046p.f34055a.m19770i();
                        return new C13209u(new C10469b(c10470cM19770i.m19761b(), c10470cM19770i.f41884a.m19768g()), 0);
                    }
                }
            }
        }
        return null;
    }

    @Override // sv.InterfaceC9536b
    public final AbstractC7022x getType() {
        return (AbstractC6977b0) AbstractC11190md.m20489a(this.f26403d, f26399h[1]);
    }

    @Override // sv.InterfaceC9536b
    /* JADX INFO: renamed from: o */
    public final InterfaceC9216o0 mo12358o() {
        return this.f26404e;
    }

    public final String toString() {
        return C11539k.f44595c.m20798x(this, null);
    }
}
