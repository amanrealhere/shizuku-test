package p251jx;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.AbstractC6416u;
import kotlin.jvm.internal.C6410o;
import kotlin.jvm.internal.C6417v;
import kotlin.reflect.KProperty;
import mu.AbstractC7336s;
import p086d7.C3950h;
import p130ex.AbstractC4355p;
import p130ex.C4345f;
import p130ex.C4349j;
import p202hx.C5500k;
import p202hx.C5502m;
import p257k3.AbstractC6317a;
import p271kx.C6448h;
import p271kx.C6449i;
import p271kx.C6452l;
import p432rv.InterfaceC9203i;
import p432rv.InterfaceC9222r0;
import p489uw.C10469b;
import p489uw.C10473f;
import p490ux.AbstractC10488k;
import p522w9.AbstractC11190md;
import p565xw.C12143j;
import p622zv.EnumC13187c;
import p622zv.InterfaceC13185a;

/* JADX INFO: renamed from: jx.q */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC6224q extends AbstractC4355p {

    /* JADX INFO: renamed from: f */
    public static final /* synthetic */ KProperty[] f27615f;

    /* JADX INFO: renamed from: b */
    public final C5502m f27616b;

    /* JADX INFO: renamed from: c */
    public final C6223p f27617c;

    /* JADX INFO: renamed from: d */
    public final C6449i f27618d;

    /* JADX INFO: renamed from: e */
    public final C6448h f27619e;

    static {
        C6410o c6410o = new C6410o(AbstractC6224q.class, "classNames", "getClassNames$deserialization()Ljava/util/Set;", 0);
        C6417v c6417v = AbstractC6416u.f28156a;
        f27615f = new KProperty[]{c6417v.mo14292g(c6410o), AbstractC6317a.m14161e(AbstractC6224q.class, "classifierNamesLazy", "getClassifierNamesLazy()Ljava/util/Set;", 0, c6417v)};
    }

    public AbstractC6224q(C5502m c11, List functionList, List propertyList, List typeAliasList, Function0 function0) {
        AbstractC6405j.m14278f(c11, "c");
        AbstractC6405j.m14278f(functionList, "functionList");
        AbstractC6405j.m14278f(propertyList, "propertyList");
        AbstractC6405j.m14278f(typeAliasList, "typeAliasList");
        this.f27616b = c11;
        C5500k c5500k = (C5500k) c11.f25308a;
        c5500k.f25283c.getClass();
        this.f27617c = new C6223p(this, functionList, propertyList, typeAliasList);
        C6452l c6452l = c5500k.f25281a;
        C4349j c4349j = new C4349j(1, function0);
        c6452l.getClass();
        this.f27618d = new C6449i(c6452l, c4349j);
        C3950h c3950h = new C3950h(10, this);
        c6452l.getClass();
        this.f27619e = new C6448h(c6452l, c3950h);
    }

    @Override // p130ex.AbstractC4355p, p130ex.InterfaceC4354o
    /* JADX INFO: renamed from: a */
    public final Set mo11794a() {
        return (Set) AbstractC11190md.m20489a(this.f27617c.f27612g, C6223p.f27605j[0]);
    }

    @Override // p130ex.AbstractC4355p, p130ex.InterfaceC4354o
    /* JADX INFO: renamed from: c */
    public Collection mo11796c(C10473f name, InterfaceC13185a location) {
        AbstractC6405j.m14278f(name, "name");
        AbstractC6405j.m14278f(location, "location");
        return this.f27617c.m14046b(name, location);
    }

    @Override // p130ex.AbstractC4355p, p130ex.InterfaceC4354o
    /* JADX INFO: renamed from: d */
    public final Set mo11797d() {
        KProperty p3 = f27615f[1];
        C6448h c6448h = this.f27619e;
        AbstractC6405j.m14278f(c6448h, "<this>");
        AbstractC6405j.m14278f(p3, "p");
        return (Set) c6448h.invoke();
    }

    @Override // p130ex.AbstractC4355p, p130ex.InterfaceC4356q
    /* JADX INFO: renamed from: e */
    public InterfaceC9203i mo11798e(C10473f name, InterfaceC13185a location) {
        AbstractC6405j.m14278f(name, "name");
        AbstractC6405j.m14278f(location, "location");
        if (mo14049q(name)) {
            return ((C5500k) this.f27616b.f25308a).m13026b(mo14033l(name));
        }
        C6223p c6223p = this.f27617c;
        if (!c6223p.f27608c.keySet().contains(name)) {
            return null;
        }
        c6223p.getClass();
        return (InterfaceC9222r0) c6223p.f27611f.invoke(name);
    }

    @Override // p130ex.AbstractC4355p, p130ex.InterfaceC4354o
    /* JADX INFO: renamed from: f */
    public Collection mo11799f(C10473f name, InterfaceC13185a location) {
        AbstractC6405j.m14278f(name, "name");
        AbstractC6405j.m14278f(location, "location");
        return this.f27617c.m14045a(name, location);
    }

    @Override // p130ex.AbstractC4355p, p130ex.InterfaceC4354o
    /* JADX INFO: renamed from: g */
    public final Set mo11800g() {
        return (Set) AbstractC11190md.m20489a(this.f27617c.f27613h, C6223p.f27605j[1]);
    }

    /* JADX INFO: renamed from: h */
    public abstract void mo14030h(ArrayList arrayList, Function1 function1);

    /* JADX INFO: renamed from: i */
    public final List m14047i(C4345f kindFilter, Function1 function1, EnumC13187c location) {
        AbstractC6405j.m14278f(kindFilter, "kindFilter");
        AbstractC6405j.m14278f(location, "location");
        ArrayList arrayList = new ArrayList(0);
        if (kindFilter.m11802a(C4345f.f21688f)) {
            mo14030h(arrayList, function1);
        }
        C6223p c6223p = this.f27617c;
        c6223p.getClass();
        boolean zM11802a = kindFilter.m11802a(C4345f.f21692j);
        C12143j c12143j = C12143j.f46075b;
        if (zM11802a) {
            Set<C10473f> set = (Set) AbstractC11190md.m20489a(c6223p.f27613h, C6223p.f27605j[1]);
            ArrayList arrayList2 = new ArrayList();
            for (C10473f c10473f : set) {
                if (((Boolean) function1.invoke(c10473f)).booleanValue()) {
                    arrayList2.addAll(c6223p.m14046b(c10473f, location));
                }
            }
            AbstractC7336s.m15787q(arrayList2, c12143j);
            arrayList.addAll(arrayList2);
        }
        if (kindFilter.m11802a(C4345f.f21691i)) {
            Set<C10473f> set2 = (Set) AbstractC11190md.m20489a(c6223p.f27612g, C6223p.f27605j[0]);
            ArrayList arrayList3 = new ArrayList();
            for (C10473f c10473f2 : set2) {
                if (((Boolean) function1.invoke(c10473f2)).booleanValue()) {
                    arrayList3.addAll(c6223p.m14045a(c10473f2, location));
                }
            }
            AbstractC7336s.m15787q(arrayList3, c12143j);
            arrayList.addAll(arrayList3);
        }
        if (kindFilter.m11802a(C4345f.f21694l)) {
            for (C10473f c10473f3 : m14048m()) {
                if (((Boolean) function1.invoke(c10473f3)).booleanValue()) {
                    AbstractC10488k.m19782a(arrayList, ((C5500k) this.f27616b.f25308a).m13026b(mo14033l(c10473f3)));
                }
            }
        }
        if (kindFilter.m11802a(C4345f.f21689g)) {
            for (Object name : c6223p.f27608c.keySet()) {
                if (((Boolean) function1.invoke(name)).booleanValue()) {
                    c6223p.getClass();
                    AbstractC6405j.m14278f(name, "name");
                    AbstractC10488k.m19782a(arrayList, (InterfaceC9222r0) c6223p.f27611f.invoke(name));
                }
            }
        }
        return AbstractC10488k.m19783d(arrayList);
    }

    /* JADX INFO: renamed from: j */
    public void mo14031j(ArrayList arrayList, C10473f name) {
        AbstractC6405j.m14278f(name, "name");
    }

    /* JADX INFO: renamed from: k */
    public void mo14032k(ArrayList arrayList, C10473f name) {
        AbstractC6405j.m14278f(name, "name");
    }

    /* JADX INFO: renamed from: l */
    public abstract C10469b mo14033l(C10473f c10473f);

    /* JADX INFO: renamed from: m */
    public final Set m14048m() {
        return (Set) AbstractC11190md.m20489a(this.f27618d, f27615f[0]);
    }

    /* JADX INFO: renamed from: n */
    public abstract Set mo14034n();

    /* JADX INFO: renamed from: o */
    public abstract Set mo14035o();

    /* JADX INFO: renamed from: p */
    public abstract Set mo14036p();

    /* JADX INFO: renamed from: q */
    public boolean mo14049q(C10473f name) {
        AbstractC6405j.m14278f(name, "name");
        return m14048m().contains(name);
    }

    /* JADX INFO: renamed from: r */
    public boolean mo14037r(C6227t c6227t) {
        return true;
    }
}
