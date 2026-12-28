package p225iw;

import aq.C0726b0;
import g10.C5031p;
import gw.C5195f;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.AbstractC6416u;
import kotlin.jvm.internal.C6410o;
import kotlin.jvm.internal.C6417v;
import kotlin.reflect.KProperty;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import mu.C7311a0;
import mu.C7331n;
import mu.C7339v;
import mu.C7340w;
import mu.C7343z;
import p004a3.C0076d;
import p027b4.C0998f;
import p130ex.AbstractC4355p;
import p130ex.C4345f;
import p130ex.C4351l;
import p201hw.C5480a;
import p201hw.C5482c;
import p201hw.InterfaceC5484e;
import p250jw.C6199a;
import p257k3.AbstractC6317a;
import p271kx.C6443c;
import p271kx.C6445e;
import p271kx.C6449i;
import p271kx.C6450j;
import p271kx.C6452l;
import p271kx.InterfaceC6456p;
import p295lx.AbstractC6978b1;
import p295lx.AbstractC7022x;
import p295lx.EnumC7023x0;
import p432rv.C9235y;
import p432rv.EnumC9237z;
import p432rv.InterfaceC9182a0;
import p432rv.InterfaceC9209l;
import p432rv.InterfaceC9224s0;
import p474u9.AbstractC10064a8;
import p488uv.AbstractC10461t;
import p488uv.C10458r0;
import p488uv.C10462u;
import p489uw.C10473f;
import p522w9.AbstractC11190md;
import p522w9.AbstractC11208nc;
import p522w9.AbstractC11382x1;
import p564xv.AbstractC12106b0;
import p564xv.C12108c0;
import p564xv.C12110d0;
import p564xv.C12116i;
import p564xv.C12131x;
import p622zv.InterfaceC13185a;

/* JADX INFO: renamed from: iw.a0 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC5864a0 extends AbstractC4355p {

    /* JADX INFO: renamed from: m */
    public static final /* synthetic */ KProperty[] f26372m;

    /* JADX INFO: renamed from: b */
    public final C0726b0 f26373b;

    /* JADX INFO: renamed from: c */
    public final AbstractC5864a0 f26374c;

    /* JADX INFO: renamed from: d */
    public final C6443c f26375d;

    /* JADX INFO: renamed from: e */
    public final C6449i f26376e;

    /* JADX INFO: renamed from: f */
    public final C6445e f26377f;

    /* JADX INFO: renamed from: g */
    public final C6450j f26378g;

    /* JADX INFO: renamed from: h */
    public final C6445e f26379h;

    /* JADX INFO: renamed from: i */
    public final C6449i f26380i;

    /* JADX INFO: renamed from: j */
    public final C6449i f26381j;

    /* JADX INFO: renamed from: k */
    public final C6449i f26382k;

    /* JADX INFO: renamed from: l */
    public final C6445e f26383l;

    static {
        C6410o c6410o = new C6410o(AbstractC5864a0.class, "functionNamesLazy", "getFunctionNamesLazy()Ljava/util/Set;", 0);
        C6417v c6417v = AbstractC6416u.f28156a;
        f26372m = new KProperty[]{c6417v.mo14292g(c6410o), AbstractC6317a.m14161e(AbstractC5864a0.class, "propertyNamesLazy", "getPropertyNamesLazy()Ljava/util/Set;", 0, c6417v), AbstractC6317a.m14161e(AbstractC5864a0.class, "classNamesLazy", "getClassNamesLazy()Ljava/util/Set;", 0, c6417v)};
    }

    public AbstractC5864a0(C0726b0 c11, C5882n c5882n) {
        AbstractC6405j.m14278f(c11, "c");
        this.f26373b = c11;
        this.f26374c = c5882n;
        InterfaceC6456p interfaceC6456p = ((C5480a) c11.f3519b).f25230a;
        C5891w c5891w = new C5891w(this, 0);
        C6452l c6452l = (C6452l) interfaceC6456p;
        c6452l.getClass();
        this.f26375d = new C6443c(c6452l, c5891w);
        C5891w c5891w2 = new C5891w(this, 1);
        C6452l c6452l2 = (C6452l) interfaceC6456p;
        c6452l2.getClass();
        this.f26376e = new C6449i(c6452l2, c5891w2);
        this.f26377f = ((C6452l) interfaceC6456p).m14338b(new C5893y(this, 0));
        this.f26378g = ((C6452l) interfaceC6456p).m14339c(new C5893y(this, 1));
        this.f26379h = ((C6452l) interfaceC6456p).m14338b(new C5893y(this, 2));
        C5891w c5891w3 = new C5891w(this, 2);
        C6452l c6452l3 = (C6452l) interfaceC6456p;
        c6452l3.getClass();
        this.f26380i = new C6449i(c6452l3, c5891w3);
        C5891w c5891w4 = new C5891w(this, 3);
        C6452l c6452l4 = (C6452l) interfaceC6456p;
        c6452l4.getClass();
        this.f26381j = new C6449i(c6452l4, c5891w4);
        C5891w c5891w5 = new C5891w(this, 4);
        C6452l c6452l5 = (C6452l) interfaceC6456p;
        c6452l5.getClass();
        this.f26382k = new C6449i(c6452l5, c5891w5);
        this.f26383l = ((C6452l) interfaceC6456p).m14338b(new C5893y(this, 3));
    }

    /* JADX INFO: renamed from: l */
    public static AbstractC7022x m13413l(C12131x method, C0726b0 c0726b0) {
        AbstractC6405j.m14278f(method, "method");
        Class<?> declaringClass = ((Method) method.mo21539b()).getDeclaringClass();
        AbstractC6405j.m14277e(declaringClass, "getDeclaringClass(...)");
        return ((C0076d) c0726b0.f3522e).m203J(method.m21560f(), AbstractC11208nc.m20503a(EnumC7023x0.COMMON, declaringClass.isAnnotation(), null, 6));
    }

    /* JADX INFO: renamed from: u */
    public static C0998f m13414u(C0726b0 c0726b0, AbstractC10461t abstractC10461t, List list) {
        Pair pair;
        C10473f c10473f;
        C10473f c10473fM19773e;
        C0076d c0076d = (C0076d) c0726b0.f3522e;
        C5480a c5480a = (C5480a) c0726b0.f3519b;
        InterfaceC9182a0 interfaceC9182a0 = c5480a.f25244o;
        C7331n c7331nM15713B0 = AbstractC7332o.m15713B0(list);
        ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(c7331nM15713B0, 10));
        Iterator it = c7331nM15713B0.iterator();
        boolean z9 = false;
        while (true) {
            C7311a0 c7311a0 = (C7311a0) it;
            if (!c7311a0.f30896b.hasNext()) {
                return new C0998f(AbstractC7332o.m15762v0(arrayList), z9, 4);
            }
            C7343z c7343z = (C7343z) c7311a0.next();
            int i11 = c7343z.f30924a;
            C12110d0 c12110d0 = (C12110d0) c7343z.f30925b;
            C5482c c5482cM20650a = AbstractC11382x1.m20650a(c0726b0, c12110d0);
            C6199a c6199aM20503a = AbstractC11208nc.m20503a(EnumC7023x0.COMMON, false, null, 7);
            boolean z11 = c12110d0.f46044d;
            AbstractC12106b0 abstractC12106b0 = c12110d0.f46041a;
            if (z11) {
                C12116i c12116i = abstractC12106b0 instanceof C12116i ? (C12116i) abstractC12106b0 : null;
                if (c12116i == null) {
                    throw new AssertionError("Vararg parameter should be an array: " + c12110d0);
                }
                AbstractC6978b1 abstractC6978b1M202I = c0076d.m202I(c12116i, c6199aM20503a, true);
                pair = new Pair(abstractC6978b1M202I, interfaceC9182a0.mo16225e().m17085f(abstractC6978b1M202I));
            } else {
                pair = new Pair(c0076d.m203J(abstractC12106b0, c6199aM20503a), null);
            }
            AbstractC7022x abstractC7022x = (AbstractC7022x) pair.f28131a;
            AbstractC7022x abstractC7022x2 = (AbstractC7022x) pair.f28132b;
            if (AbstractC6405j.m14274b(abstractC10461t.getName().m19776b(), "equals") && list.size() == 1 && interfaceC9182a0.mo16225e().m17094o().equals(abstractC7022x)) {
                c10473fM19773e = C10473f.m19773e("other");
            } else {
                String str = c12110d0.f46043c;
                C10473f c10473fM19772d = str != null ? C10473f.m19772d(str) : null;
                if (c10473fM19772d == null) {
                    z9 = true;
                }
                if (c10473fM19772d == null) {
                    c10473fM19773e = C10473f.m19773e("p" + i11);
                } else {
                    c10473f = c10473fM19772d;
                }
                arrayList.add(new C10458r0(abstractC10461t, null, i11, c5482cM20650a, c10473f, abstractC7022x, false, false, false, abstractC7022x2, c5480a.f25239j.m20734b(c12110d0)));
            }
            c10473f = c10473fM19773e;
            arrayList.add(new C10458r0(abstractC10461t, null, i11, c5482cM20650a, c10473f, abstractC7022x, false, false, false, abstractC7022x2, c5480a.f25239j.m20734b(c12110d0)));
        }
    }

    @Override // p130ex.AbstractC4355p, p130ex.InterfaceC4354o
    /* JADX INFO: renamed from: a */
    public final Set mo11794a() {
        return (Set) AbstractC11190md.m20489a(this.f26380i, f26372m[0]);
    }

    @Override // p130ex.AbstractC4355p, p130ex.InterfaceC4356q
    /* JADX INFO: renamed from: b */
    public Collection mo11795b(C4345f kindFilter, Function1 function1) {
        AbstractC6405j.m14278f(kindFilter, "kindFilter");
        return (Collection) this.f26375d.invoke();
    }

    @Override // p130ex.AbstractC4355p, p130ex.InterfaceC4354o
    /* JADX INFO: renamed from: c */
    public Collection mo11796c(C10473f name, InterfaceC13185a location) {
        AbstractC6405j.m14278f(name, "name");
        AbstractC6405j.m14278f(location, "location");
        return !mo11800g().contains(name) ? C7339v.f30921a : (Collection) this.f26383l.invoke(name);
    }

    @Override // p130ex.AbstractC4355p, p130ex.InterfaceC4354o
    /* JADX INFO: renamed from: d */
    public final Set mo11797d() {
        return (Set) AbstractC11190md.m20489a(this.f26382k, f26372m[2]);
    }

    @Override // p130ex.AbstractC4355p, p130ex.InterfaceC4354o
    /* JADX INFO: renamed from: f */
    public Collection mo11799f(C10473f name, InterfaceC13185a location) {
        AbstractC6405j.m14278f(name, "name");
        AbstractC6405j.m14278f(location, "location");
        return !mo11794a().contains(name) ? C7339v.f30921a : (Collection) this.f26379h.invoke(name);
    }

    @Override // p130ex.AbstractC4355p, p130ex.InterfaceC4354o
    /* JADX INFO: renamed from: g */
    public final Set mo11800g() {
        return (Set) AbstractC11190md.m20489a(this.f26381j, f26372m[1]);
    }

    /* JADX INFO: renamed from: h */
    public abstract Set mo13415h(C4345f c4345f, Function1 function1);

    /* JADX INFO: renamed from: i */
    public abstract Set mo13416i(C4345f c4345f, C4351l c4351l);

    /* JADX INFO: renamed from: j */
    public void mo13417j(ArrayList arrayList, C10473f name) {
        AbstractC6405j.m14278f(name, "name");
    }

    /* JADX INFO: renamed from: k */
    public abstract InterfaceC5867c mo13418k();

    /* JADX INFO: renamed from: m */
    public abstract void mo13419m(LinkedHashSet linkedHashSet, C10473f c10473f);

    /* JADX INFO: renamed from: n */
    public abstract void mo13420n(ArrayList arrayList, C10473f c10473f);

    /* JADX INFO: renamed from: o */
    public abstract Set mo13421o(C4345f c4345f);

    /* JADX INFO: renamed from: p */
    public abstract C10462u mo13422p();

    /* JADX INFO: renamed from: q */
    public abstract InterfaceC9209l mo13423q();

    /* JADX INFO: renamed from: r */
    public boolean mo13424r(C5195f c5195f) {
        return true;
    }

    /* JADX INFO: renamed from: s */
    public abstract C5894z mo13425s(C12131x c12131x, ArrayList arrayList, AbstractC7022x abstractC7022x, List list);

    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Object, kotlin.Lazy] */
    /* JADX INFO: renamed from: t */
    public final C5195f m13426t(C12131x method) {
        EnumC9237z enumC9237z;
        AbstractC6405j.m14278f(method, "method");
        C0726b0 c0726b0 = this.f26373b;
        C5195f c5195fM12648o1 = C5195f.m12648o1(mo13423q(), AbstractC11382x1.m20650a(c0726b0, method), method.m21557c(), ((C5480a) c0726b0.f3519b).f25239j.m20734b(method), ((InterfaceC5867c) this.f26376e.invoke()).mo13409c(method.m21557c()) != null && ((ArrayList) method.m21561g()).isEmpty());
        AbstractC6405j.m14278f(c0726b0, "<this>");
        C0726b0 c0726b1 = new C0726b0((C5480a) c0726b0.f3519b, new C5031p(c0726b0, c5195fM12648o1, method, 0), (Lazy) c0726b0.f3521d);
        ArrayList typeParameters = method.getTypeParameters();
        ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(typeParameters, 10));
        Iterator it = typeParameters.iterator();
        while (it.hasNext()) {
            InterfaceC9224s0 interfaceC9224s0Mo12495b = ((InterfaceC5484e) c0726b1.f3520c).mo12495b((C12108c0) it.next());
            AbstractC6405j.m14275c(interfaceC9224s0Mo12495b);
            arrayList.add(interfaceC9224s0Mo12495b);
        }
        C0998f c0998fM13414u = m13414u(c0726b1, c5195fM12648o1, method.m21561g());
        C5894z c5894zMo13425s = mo13425s(method, arrayList, m13413l(method, c0726b1), (List) c0998fM13414u.f4149c);
        List list = c5894zMo13425s.f26482d;
        C10462u c10462uMo13422p = mo13422p();
        ArrayList arrayList2 = c5894zMo13425s.f26481c;
        List list2 = c5894zMo13425s.f26480b;
        AbstractC7022x abstractC7022x = c5894zMo13425s.f26479a;
        C9235y c9235y = EnumC9237z.Companion;
        boolean zIsAbstract = Modifier.isAbstract(((Method) method.mo21539b()).getModifiers());
        boolean zIsFinal = Modifier.isFinal(((Method) method.mo21539b()).getModifiers());
        c9235y.getClass();
        if (zIsAbstract) {
            enumC9237z = EnumC9237z.ABSTRACT;
        } else {
            enumC9237z = !zIsFinal ? EnumC9237z.OPEN : EnumC9237z.FINAL;
        }
        c5195fM12648o1.mo12649n1(null, c10462uMo13422p, C7339v.f30921a, arrayList2, list2, abstractC7022x, enumC9237z, AbstractC10064a8.m19325a(method.m21559e()), C7340w.f30922a);
        c5195fM12648o1.m12650p1(false, c0998fM13414u.f4148b);
        if (list.isEmpty()) {
            return c5195fM12648o1;
        }
        ((C5480a) c0726b1.f3519b).f25234e.getClass();
        throw new UnsupportedOperationException("Should not be called");
    }

    public String toString() {
        return "Lazy scope for " + mo13423q();
    }
}
