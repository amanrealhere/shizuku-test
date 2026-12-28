package p406qv;

import androidx.fragment.app.C0436e0;
import com.samsung.android.app.sdk.deepsky.objectcapture.p056ui.OCDHelperConstant;
import cz.C3604m;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.AbstractC6416u;
import kotlin.jvm.internal.C6410o;
import kotlin.jvm.internal.C6415t;
import kotlin.jvm.internal.C6417v;
import kotlin.reflect.KProperty;
import mu.AbstractC7325h0;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import mu.C7339v;
import mu.C7341x;
import p038bx.AbstractC1226e;
import p038bx.C1225d;
import p086d7.C3950h;
import p106dy.C4075x;
import p130ex.C4353n;
import p130ex.InterfaceC4354o;
import p225iw.C5877i;
import p225iw.C5882n;
import p251jx.C6216i;
import p251jx.C6227t;
import p257k3.AbstractC6317a;
import p271kx.C6445e;
import p271kx.C6446f;
import p271kx.C6447g;
import p271kx.C6449i;
import p271kx.C6452l;
import p295lx.AbstractC6977b0;
import p295lx.AbstractC7013s0;
import p295lx.C7021w0;
import p295lx.C7026z;
import p358ov.AbstractC8039i;
import p358ov.AbstractC8046p;
import p359ow.C8056e;
import p432rv.AbstractC9217p;
import p432rv.AbstractC9231w;
import p432rv.EnumC9187c;
import p432rv.EnumC9199g;
import p432rv.EnumC9237z;
import p432rv.InterfaceC9196f;
import p432rv.InterfaceC9203i;
import p432rv.InterfaceC9209l;
import p432rv.InterfaceC9225t;
import p432rv.InterfaceC9227u;
import p488uv.AbstractC10461t;
import p488uv.C10439i;
import p488uv.C10443k;
import p488uv.C10444k0;
import p488uv.C10458r0;
import p488uv.C10459s;
import p488uv.C10467z;
import p489uw.C10469b;
import p489uw.C10470c;
import p489uw.C10471d;
import p489uw.C10473f;
import p490ux.AbstractC10488k;
import p490ux.C10485h;
import p522w9.AbstractC11190md;
import p522w9.AbstractC11400y1;
import p528wm.AbstractC11459a;
import p545x9.AbstractC11661a7;
import p545x9.AbstractC11725g;
import p565xw.AbstractC12138e;
import p565xw.C12148o;
import p565xw.EnumC12146m;
import p622zv.EnumC13187c;
import pw.C8291b0;
import rw.InterfaceC9244f;
import sv.InterfaceC9542h;
import tv.AbstractC9892e;
import tv.InterfaceC9889b;
import tv.InterfaceC9891d;

/* JADX INFO: renamed from: qv.p */
/* JADX INFO: loaded from: classes2.dex */
public final class C8720p implements InterfaceC9889b, InterfaceC9891d {

    /* JADX INFO: renamed from: h */
    public static final /* synthetic */ KProperty[] f36572h;

    /* JADX INFO: renamed from: a */
    public final C10467z f36573a;

    /* JADX INFO: renamed from: b */
    public final C6449i f36574b;

    /* JADX INFO: renamed from: c */
    public final AbstractC6977b0 f36575c;

    /* JADX INFO: renamed from: d */
    public final C6449i f36576d;

    /* JADX INFO: renamed from: e */
    public final C6445e f36577e;

    /* JADX INFO: renamed from: f */
    public final C6449i f36578f;

    /* JADX INFO: renamed from: g */
    public final C6445e f36579g;

    static {
        C6410o c6410o = new C6410o(C8720p.class, "settings", "getSettings()Lorg/jetbrains/kotlin/builtins/jvm/JvmBuiltIns$Settings;", 0);
        C6417v c6417v = AbstractC6416u.f28156a;
        f36572h = new KProperty[]{c6417v.mo14292g(c6410o), AbstractC6317a.m14161e(C8720p.class, "cloneableType", "getCloneableType()Lorg/jetbrains/kotlin/types/SimpleType;", 0, c6417v), AbstractC6317a.m14161e(C8720p.class, "notConsideredDeprecation", "getNotConsideredDeprecation()Lorg/jetbrains/kotlin/descriptors/annotations/Annotations;", 0, c6417v)};
    }

    public C8720p(C10467z c10467z, C6452l c6452l, C3950h c3950h) {
        this.f36573a = c10467z;
        this.f36574b = new C6449i(c6452l, c3950h);
        C10443k c10443k = new C10443k(new C8719o(c10467z, new C10470c("java.io"), 0), C10473f.m19773e("Serializable"), EnumC9237z.ABSTRACT, EnumC9199g.INTERFACE, AbstractC7333p.m15779i(new C7026z(c6452l, new C8716l(this, 1))), c6452l);
        c10443k.m19713R(C4353n.f21720b, C7341x.f30923a, null);
        this.f36575c = c10443k.mo14055n();
        this.f36576d = new C6449i(c6452l, new C3604m(16, this, c6452l, false));
        this.f36577e = new C6445e(c6452l, new ConcurrentHashMap(3, 1.0f, 2), new C6446f(), 0);
        this.f36578f = new C6449i(c6452l, new C8716l(this, 0));
        this.f36579g = c6452l.m14338b(new C4075x(20, this));
    }

    @Override // tv.InterfaceC9889b
    /* JADX INFO: renamed from: a */
    public final Collection mo17869a(InterfaceC9196f interfaceC9196f) {
        C10471d c10471dM2947h = AbstractC1226e.m2947h(interfaceC9196f);
        LinkedHashSet linkedHashSet = C8723s.f36586a;
        C10471d c10471d = AbstractC8046p.f34067g;
        boolean zEquals = c10471dM2947h.equals(c10471d);
        boolean zIsAssignableFrom = true;
        AbstractC6977b0 abstractC6977b0 = this.f36575c;
        if (!zEquals) {
            HashMap map = AbstractC8046p.f34068g0;
            if (map.get(c10471dM2947h) == null) {
                if (!c10471dM2947h.equals(c10471d) && map.get(c10471dM2947h) == null) {
                    String str = C8708d.f36538a;
                    C10469b c10469bM17865f = C8708d.m17865f(c10471dM2947h);
                    zIsAssignableFrom = false;
                    if (c10469bM17865f != null) {
                        try {
                            zIsAssignableFrom = Serializable.class.isAssignableFrom(Class.forName(c10469bM17865f.m19754a().f41884a.f41887a));
                        } catch (ClassNotFoundException unused) {
                        }
                    }
                }
                return zIsAssignableFrom ? AbstractC7333p.m15779i(abstractC6977b0) : C7339v.f30921a;
            }
        }
        return AbstractC7333p.m15780j((AbstractC6977b0) AbstractC11190md.m20489a(this.f36576d, f36572h[1]), abstractC6977b0);
    }

    @Override // tv.InterfaceC9891d
    /* JADX INFO: renamed from: b */
    public final boolean mo17870b(InterfaceC9196f classDescriptor, C6227t c6227t) {
        AbstractC6405j.m14278f(classDescriptor, "classDescriptor");
        C5877i c5877iM17874f = m17874f(classDescriptor);
        if (c5877iM17874f == null || !c6227t.getAnnotations().mo13018n(AbstractC9892e.f40555a)) {
            return true;
        }
        m17875g().getClass();
        String strM21018a = AbstractC11725g.m21018a(c6227t, 3);
        C5882n c5882nM13443R = c5877iM17874f.m13443R();
        C10473f name = c6227t.getName();
        AbstractC6405j.m14277e(name, "getName(...)");
        Collection collectionMo11799f = c5882nM13443R.mo11799f(name, EnumC13187c.FROM_BUILTINS);
        if ((collectionMo11799f instanceof Collection) && collectionMo11799f.isEmpty()) {
            return false;
        }
        Iterator it = collectionMo11799f.iterator();
        while (it.hasNext()) {
            if (AbstractC6405j.m14274b(AbstractC11725g.m21018a((C10444k0) it.next(), 3), strM21018a)) {
                return true;
            }
        }
        return false;
    }

    @Override // tv.InterfaceC9889b
    /* JADX INFO: renamed from: c */
    public final Collection mo17871c(InterfaceC9196f interfaceC9196f) {
        InterfaceC9196f interfaceC9196fM17867b;
        if (interfaceC9196f.mo13444f() == EnumC9199g.CLASS) {
            m17875g().getClass();
            C5877i c5877iM17874f = m17874f(interfaceC9196f);
            if (c5877iM17874f != null && (interfaceC9196fM17867b = C8709e.m17867b(AbstractC1226e.m2946g(c5877iM17874f), C8706b.f36534f)) != null) {
                C7021w0 c7021w0 = new C7021w0(AbstractC11661a7.m20948a(interfaceC9196fM17867b, c5877iM17874f));
                List list = (List) c5877iM17874f.f26423i2.f26447q.invoke();
                ArrayList<C10439i> arrayList = new ArrayList();
                Iterator it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    C10439i c10439i = (C10439i) next;
                    C10439i c10439i2 = c10439i;
                    if (c10439i2.getVisibility().f21621a.f32321b) {
                        Collection collectionMo13453v = interfaceC9196fM17867b.mo13453v();
                        AbstractC6405j.m14277e(collectionMo13453v, "getConstructors(...)");
                        Collection collection = collectionMo13453v;
                        if (!(collection instanceof Collection) || !collection.isEmpty()) {
                            Iterator it2 = collection.iterator();
                            while (true) {
                                if (it2.hasNext()) {
                                    C10439i c10439i3 = (C10439i) it2.next();
                                    AbstractC6405j.m14275c(c10439i3);
                                    if (C12148o.m21604j(c10439i3, c10439i.mo14054d(c7021w0)) == EnumC12146m.OVERRIDABLE) {
                                    }
                                }
                            }
                        }
                        if (c10439i2.mo16231Q().size() == 1) {
                            List listMo16231Q = c10439i2.mo16231Q();
                            AbstractC6405j.m14277e(listMo16231Q, "getValueParameters(...)");
                            InterfaceC9203i interfaceC9203iMo13435f = ((C10458r0) AbstractC7332o.m15749k0(listMo16231Q)).getType().mo15168i0().mo13435f();
                            if (AbstractC6405j.m14274b(interfaceC9203iMo13435f != null ? AbstractC1226e.m2947h(interfaceC9203iMo13435f) : null, AbstractC1226e.m2947h(interfaceC9196f))) {
                            }
                        }
                        if (!AbstractC8039i.m17068C(c10439i) && !C8723s.f36591f.contains(AbstractC11459a.m20700c(c5877iM17874f, AbstractC11725g.m21018a(c10439i, 3)))) {
                            arrayList.add(next);
                        }
                    }
                }
                ArrayList arrayList2 = new ArrayList(AbstractC7333p.m15774d(arrayList, 10));
                for (C10439i c10439i4 : arrayList) {
                    C10439i c10439i5 = c10439i4;
                    c10439i5.getClass();
                    C10459s c10459sM19742f1 = c10439i5.m19742f1(C7021w0.f30117b);
                    c10459sM19742f1.f41811b = interfaceC9196f;
                    c10459sM19742f1.mo11631l(interfaceC9196f.mo14055n());
                    c10459sM19742f1.f41806V1 = true;
                    AbstractC7013s0 abstractC7013s0M15220f = c7021w0.m15220f();
                    if (abstractC7013s0M15220f == null) {
                        C10459s.m19737a(37);
                        throw null;
                    }
                    c10459sM19742f1.f41810a = abstractC7013s0M15220f;
                    if (!C8723s.f36592g.contains(AbstractC11459a.m20700c(c5877iM17874f, AbstractC11725g.m21018a(c10439i4, 3)))) {
                        c10459sM19742f1.mo11627f((InterfaceC9542h) AbstractC11190md.m20489a(this.f36578f, f36572h[2]));
                    }
                    AbstractC10461t abstractC10461tMo17373c1 = c10459sM19742f1.f41824p2.mo17373c1(c10459sM19742f1);
                    AbstractC6405j.m14276d(abstractC10461tMo17373c1, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassConstructorDescriptor");
                    arrayList2.add((C10439i) abstractC10461tMo17373c1);
                }
                return arrayList2;
            }
        }
        return C7339v.f30921a;
    }

    /* JADX WARN: Code duplicated, block: B:103:0x02d9  */
    /* JADX WARN: Code duplicated, block: B:35:0x0109  */
    /* JADX WARN: Code duplicated, block: B:80:0x0226  */
    /* JADX WARN: Code duplicated, block: B:81:0x0228  */
    /* JADX WARN: Code duplicated, block: B:83:0x0242  */
    @Override // tv.InterfaceC9889b
    /* JADX INFO: renamed from: d */
    public final Collection mo17872d(C10473f name, InterfaceC9196f classDescriptor) throws Throwable {
        C10444k0 c10444k0;
        InterfaceC9542h interfaceC9542h;
        Set setM15780j;
        Object obj;
        InterfaceC9209l interfaceC9209lMo14041j;
        boolean zBooleanValue;
        AbstractC6405j.m14278f(name, "name");
        AbstractC6405j.m14278f(classDescriptor, "classDescriptor");
        boolean zEquals = name.equals(C8705a.f36533e);
        KProperty[] kPropertyArr = f36572h;
        List<C10444k0> list = C7339v.f30921a;
        if (zEquals && (classDescriptor instanceof C6216i) && (AbstractC8039i.m17076b(classDescriptor, AbstractC8046p.f34067g) || AbstractC8039i.m17077r(classDescriptor) != null)) {
            C6216i c6216i = (C6216i) classDescriptor;
            List list2 = c6216i.f27586e.f35138i2;
            AbstractC6405j.m14277e(list2, "getFunctionList(...)");
            if (!list2.isEmpty()) {
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    if (AbstractC11400y1.m20676b((InterfaceC9244f) c6216i.f27583X.f25309b, ((C8291b0) it.next()).f34915f).equals(C8705a.f36533e)) {
                        return list;
                    }
                }
            }
            InterfaceC9225t interfaceC9225tMo16220v0 = ((C10444k0) AbstractC7332o.m15748j0(((AbstractC6977b0) AbstractC11190md.m20489a(this.f36576d, kPropertyArr[1])).mo14019O().mo11799f(name, EnumC13187c.FROM_BUILTINS))).mo16220v0();
            interfaceC9225tMo16220v0.mo11636r(c6216i);
            interfaceC9225tMo16220v0.mo11630j(AbstractC9217p.f38084e);
            interfaceC9225tMo16220v0.mo11631l(c6216i.mo14055n());
            interfaceC9225tMo16220v0.mo11635p(c6216i.mo18460D0());
            InterfaceC9227u interfaceC9227uBuild = interfaceC9225tMo16220v0.build();
            AbstractC6405j.m14275c(interfaceC9227uBuild);
            return AbstractC7333p.m15779i((C10444k0) interfaceC9227uBuild);
        }
        m17875g().getClass();
        C5877i c5877iM17874f = m17874f(classDescriptor);
        boolean z9 = false;
        if (c5877iM17874f != null) {
            C10470c c10470cM2946g = AbstractC1226e.m2946g(c5877iM17874f);
            C8706b builtIns = C8706b.f36534f;
            AbstractC6405j.m14278f(builtIns, "builtIns");
            InterfaceC9196f interfaceC9196fM17867b = C8709e.m17867b(c10470cM2946g, builtIns);
            if (interfaceC9196fM17867b == null) {
                setM15780j = C7341x.f30923a;
            } else {
                String str = C8708d.f36538a;
                C10470c c10470c = (C10470c) C8708d.f36548k.get(AbstractC1226e.m2947h(interfaceC9196fM17867b));
                if (c10470c == null) {
                    setM15780j = AbstractC7325h0.m15659g(interfaceC9196fM17867b);
                } else {
                    InterfaceC9196f interfaceC9196fM17089j = builtIns.m17089j(c10470c);
                    AbstractC6405j.m14277e(interfaceC9196fM17089j, "getBuiltInClassByFqName(...)");
                    setM15780j = AbstractC7333p.m15780j(interfaceC9196fM17867b, interfaceC9196fM17089j);
                }
            }
            Iterable iterable = setM15780j;
            if (iterable instanceof List) {
                List list3 = (List) iterable;
                if (list3.isEmpty()) {
                    obj = null;
                } else {
                    obj = list3.get(list3.size() - 1);
                }
            } else {
                Iterator it2 = iterable.iterator();
                if (it2.hasNext()) {
                    Object next = it2.next();
                    while (it2.hasNext()) {
                        next = it2.next();
                    }
                    obj = next;
                } else {
                    obj = null;
                }
            }
            InterfaceC9196f interfaceC9196f = (InterfaceC9196f) obj;
            if (interfaceC9196f != null) {
                int i11 = C10485h.f41940c;
                ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(iterable, 10));
                Iterator it3 = iterable.iterator();
                while (it3.hasNext()) {
                    arrayList.add(AbstractC1226e.m2946g((InterfaceC9196f) it3.next()));
                }
                C10485h c10485h = new C10485h(0);
                c10485h.addAll(arrayList);
                String str2 = C8708d.f36538a;
                boolean zContainsKey = C8708d.f36547j.containsKey(AbstractC12138e.m21572g(classDescriptor));
                C10470c c10470cM2946g2 = AbstractC1226e.m2946g(c5877iM17874f);
                C3604m c3604m = new C3604m(17, c5877iM17874f, interfaceC9196f, false);
                C6445e c6445e = this.f36577e;
                c6445e.getClass();
                Object objInvoke = c6445e.invoke(new C6447g(c10470cM2946g2, c3604m));
                if (objInvoke == null) {
                    C6445e.m14330a(3);
                    throw null;
                }
                InterfaceC4354o interfaceC4354oMo13454w0 = ((InterfaceC9196f) objInvoke).mo13454w0();
                AbstractC6405j.m14277e(interfaceC4354oMo13454w0, "getUnsubstitutedMemberScope(...)");
                Collection collectionMo11799f = interfaceC4354oMo13454w0.mo11799f(name, EnumC13187c.FROM_BUILTINS);
                ArrayList arrayList2 = new ArrayList();
                for (Object obj2 : collectionMo11799f) {
                    C10444k0 c10444k1 = (C10444k0) obj2;
                    if (c10444k1.mo16238f() == EnumC9187c.DECLARATION && c10444k1.getVisibility().f21621a.f32321b && !AbstractC8039i.m17068C(c10444k1)) {
                        Collection collectionMo16242k = c10444k1.mo16242k();
                        if ((collectionMo16242k instanceof Collection) && collectionMo16242k.isEmpty()) {
                            interfaceC9209lMo14041j = c10444k1.mo14041j();
                            AbstractC6405j.m14276d(interfaceC9209lMo14041j, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                            if (C8723s.f36590e.contains(AbstractC11459a.m20700c((InterfaceC9196f) interfaceC9209lMo14041j, AbstractC11725g.m21018a(c10444k1, 3))) ^ zContainsKey) {
                                zBooleanValue = true;
                            } else {
                                Boolean boolM19787h = AbstractC10488k.m19787h(AbstractC7333p.m15779i(c10444k1), C8709e.f36552a, new C8710f(this));
                                AbstractC6405j.m14277e(boolM19787h, "ifAny(...)");
                                zBooleanValue = boolM19787h.booleanValue();
                            }
                            if (zBooleanValue) {
                                z9 = false;
                            } else {
                                z9 = true;
                            }
                        } else {
                            Iterator it4 = collectionMo16242k.iterator();
                            while (true) {
                                if (it4.hasNext()) {
                                    InterfaceC9209l interfaceC9209lMo14041j2 = ((InterfaceC9227u) it4.next()).mo14041j();
                                    AbstractC6405j.m14277e(interfaceC9209lMo14041j2, "getContainingDeclaration(...)");
                                    if (c10485h.contains(AbstractC1226e.m2946g(interfaceC9209lMo14041j2))) {
                                    }
                                } else {
                                    interfaceC9209lMo14041j = c10444k1.mo14041j();
                                    AbstractC6405j.m14276d(interfaceC9209lMo14041j, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                                    if (C8723s.f36590e.contains(AbstractC11459a.m20700c((InterfaceC9196f) interfaceC9209lMo14041j, AbstractC11725g.m21018a(c10444k1, 3))) ^ zContainsKey) {
                                        zBooleanValue = true;
                                    } else {
                                        Boolean boolM19787h2 = AbstractC10488k.m19787h(AbstractC7333p.m15779i(c10444k1), C8709e.f36552a, new C8710f(this));
                                        AbstractC6405j.m14277e(boolM19787h2, "ifAny(...)");
                                        zBooleanValue = boolM19787h2.booleanValue();
                                    }
                                    if (zBooleanValue) {
                                        z9 = true;
                                    }
                                }
                                z9 = false;
                            }
                        }
                    }
                    if (z9) {
                        arrayList2.add(obj2);
                    }
                    z9 = false;
                }
                list = arrayList2;
            }
        }
        ArrayList arrayList3 = new ArrayList();
        for (C10444k0 c10444k2 : list) {
            InterfaceC9209l interfaceC9209lMo14041j3 = c10444k2.mo14041j();
            AbstractC6405j.m14276d(interfaceC9209lMo14041j3, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
            InterfaceC9227u interfaceC9227uMo14054d = c10444k2.mo14054d(new C7021w0(AbstractC11661a7.m20948a((InterfaceC9196f) interfaceC9209lMo14041j3, classDescriptor)));
            AbstractC6405j.m14276d(interfaceC9227uMo14054d, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.SimpleFunctionDescriptor");
            InterfaceC9225t interfaceC9225tMo16220v1 = ((C10444k0) interfaceC9227uMo14054d).mo16220v0();
            interfaceC9225tMo16220v1.mo11636r(classDescriptor);
            interfaceC9225tMo16220v1.mo11635p(classDescriptor.mo18460D0());
            interfaceC9225tMo16220v1.mo11629i();
            InterfaceC9209l interfaceC9209lMo14041j4 = c10444k2.mo14041j();
            AbstractC6405j.m14276d(interfaceC9209lMo14041j4, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
            Object objM19785f = AbstractC10488k.m19785f(AbstractC7333p.m15779i((InterfaceC9196f) interfaceC9209lMo14041j4), new C8056e(6, this), new C1225d(AbstractC11725g.m21018a(c10444k2, 3), new C6415t(), 1));
            AbstractC6405j.m14277e(objM19785f, "dfs(...)");
            int i12 = AbstractC8718n.f36570a[((EnumC8717m) objM19785f).ordinal()];
            if (i12 != 1) {
                if (i12 == 2) {
                    C10473f name2 = c10444k2.getName();
                    boolean zM14274b = AbstractC6405j.m14274b(name2, AbstractC8721q.f36580a);
                    C6445e c6445e2 = this.f36579g;
                    if (zM14274b) {
                        interfaceC9542h = (InterfaceC9542h) c6445e2.invoke(new Pair(c10444k2.getName().m19776b(), "first"));
                    } else {
                        if (!AbstractC6405j.m14274b(name2, AbstractC8721q.f36581b)) {
                            throw new IllegalStateException(("Unexpected name: " + c10444k2.getName()).toString());
                        }
                        interfaceC9542h = (InterfaceC9542h) c6445e2.invoke(new Pair(c10444k2.getName().m19776b(), "last"));
                    }
                    interfaceC9225tMo16220v1.mo11627f(interfaceC9542h);
                } else if (i12 == 3) {
                    interfaceC9225tMo16220v1.mo11627f((InterfaceC9542h) AbstractC11190md.m20489a(this.f36578f, kPropertyArr[2]));
                } else if (i12 == 4) {
                    c10444k0 = null;
                } else if (i12 != 5) {
                    throw new C0436e0(7);
                }
                InterfaceC9227u interfaceC9227uBuild2 = interfaceC9225tMo16220v1.build();
                AbstractC6405j.m14275c(interfaceC9227uBuild2);
                c10444k0 = (C10444k0) interfaceC9227uBuild2;
            } else if (classDescriptor.mo13445g() == EnumC9237z.FINAL && classDescriptor.mo13444f() != EnumC9199g.ENUM_CLASS) {
                c10444k0 = null;
            } else {
                interfaceC9225tMo16220v1.mo11633n();
                InterfaceC9227u interfaceC9227uBuild3 = interfaceC9225tMo16220v1.build();
                AbstractC6405j.m14275c(interfaceC9227uBuild3);
                c10444k0 = (C10444k0) interfaceC9227uBuild3;
            }
            if (c10444k0 != null) {
                arrayList3.add(c10444k0);
            }
        }
        return arrayList3;
    }

    @Override // tv.InterfaceC9889b
    /* JADX INFO: renamed from: e */
    public final Collection mo17873e(InterfaceC9196f classDescriptor) {
        Set setMo11794a;
        AbstractC6405j.m14278f(classDescriptor, "classDescriptor");
        m17875g().getClass();
        C5877i c5877iM17874f = m17874f(classDescriptor);
        if (c5877iM17874f == null || (setMo11794a = c5877iM17874f.m13443R().mo11794a()) == null) {
            setMo11794a = C7341x.f30923a;
        }
        return setMo11794a;
    }

    /* JADX INFO: renamed from: f */
    public final C5877i m17874f(InterfaceC9196f interfaceC9196f) {
        C10470c c10470cM19754a;
        if (interfaceC9196f == null) {
            AbstractC8039i.m17075a(OCDHelperConstant.EFFECT_HEAVY_CLICK_TIC);
            throw null;
        }
        if (!AbstractC8039i.m17076b(interfaceC9196f, AbstractC8046p.f34055a) && AbstractC8039i.m17074I(interfaceC9196f)) {
            C10471d c10471dM2947h = AbstractC1226e.m2947h(interfaceC9196f);
            if (c10471dM2947h.m19766d()) {
                String str = C8708d.f36538a;
                C10469b c10469bM17865f = C8708d.m17865f(c10471dM2947h);
                if (c10469bM17865f != null && (c10470cM19754a = c10469bM17865f.m19754a()) != null) {
                    InterfaceC9196f interfaceC9196fM18483j = AbstractC9231w.m18483j(m17875g().f36563a, c10470cM19754a, EnumC13187c.FROM_BUILTINS);
                    if (interfaceC9196fM18483j instanceof C5877i) {
                        return (C5877i) interfaceC9196fM18483j;
                    }
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: g */
    public final C8713i m17875g() {
        return (C8713i) AbstractC11190md.m20489a(this.f36574b, f36572h[0]);
    }
}
