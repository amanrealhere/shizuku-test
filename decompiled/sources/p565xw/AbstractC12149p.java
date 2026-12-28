package p565xw;

import bd.C1106b;
import com.samsung.android.scs.p069ai.sdkcommon.text.TextConst;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7332o;
import p038bx.AbstractC1226e;
import p106dy.C4075x;
import p129ew.C4328o;
import p130ex.C4345f;
import p130ex.InterfaceC4354o;
import p159fx.C4905a;
import p159fx.C4906b;
import p251jx.C6228u;
import p295lx.AbstractC6977b0;
import p295lx.AbstractC6979c;
import p295lx.AbstractC7022x;
import p295lx.C6989g0;
import p295lx.C6993i0;
import p295lx.EnumC6981c1;
import p295lx.InterfaceC7001m0;
import p358ov.AbstractC8047q;
import p432rv.AbstractC9217p;
import p432rv.AbstractC9231w;
import p432rv.EnumC9187c;
import p432rv.EnumC9199g;
import p432rv.EnumC9237z;
import p432rv.InterfaceC9182a0;
import p432rv.InterfaceC9184b;
import p432rv.InterfaceC9190d;
import p432rv.InterfaceC9196f;
import p432rv.InterfaceC9203i;
import p432rv.InterfaceC9209l;
import p432rv.InterfaceC9212m0;
import p432rv.InterfaceC9216o0;
import p432rv.InterfaceC9222r0;
import p432rv.InterfaceC9227u;
import p474u9.AbstractC10097d8;
import p488uv.AbstractC10425b;
import p488uv.C10438h0;
import p488uv.C10440i0;
import p488uv.C10442j0;
import p488uv.C10444k0;
import p488uv.C10458r0;
import p488uv.C10462u;
import p489uw.AbstractC10474g;
import p489uw.C10473f;
import p489uw.C10476i;
import p490ux.AbstractC10488k;
import p490ux.C10485h;
import p566xx.C12163m;
import p622zv.EnumC13187c;
import sv.C9541g;
import sv.InterfaceC9542h;

/* JADX INFO: renamed from: xw.p */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC12149p {

    /* JADX INFO: renamed from: a */
    public static final C1106b f46088a = new C1106b("ResolutionAnchorProvider", 5);

    /* JADX INFO: renamed from: b */
    public static final C1106b f46089b = new C1106b("StdlibClassFinder", 5);

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m21616a(int i11) {
        String str = (i11 == 12 || i11 == 23 || i11 == 25) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i11 == 12 || i11 == 23 || i11 == 25) ? 2 : 3];
        switch (i11) {
            case 1:
            case 4:
            case 8:
            case 14:
            case 16:
            case 18:
            case 31:
            case 33:
            case 35:
                objArr[0] = "annotations";
                break;
            case 2:
            case 5:
            case 9:
                objArr[0] = "parameterAnnotations";
                break;
            case 3:
            case 7:
            case 13:
            case 15:
            case 17:
            default:
                objArr[0] = "propertyDescriptor";
                break;
            case 6:
            case 11:
            case 19:
                objArr[0] = "sourceElement";
                break;
            case 10:
                objArr[0] = "visibility";
                break;
            case 12:
            case 23:
            case 25:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/resolve/DescriptorFactory";
                break;
            case 20:
                objArr[0] = "containingClass";
                break;
            case 21:
                objArr[0] = TextConst.KEY_PARAM_SOURCE;
                break;
            case 22:
            case 24:
            case 26:
                objArr[0] = "enumClass";
                break;
            case 27:
            case 28:
            case 29:
                objArr[0] = "descriptor";
                break;
            case 30:
            case 32:
            case 34:
                objArr[0] = "owner";
                break;
        }
        if (i11 == 12) {
            objArr[1] = "createSetter";
        } else if (i11 == 23) {
            objArr[1] = "createEnumValuesMethod";
        } else if (i11 != 25) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/resolve/DescriptorFactory";
        } else {
            objArr[1] = "createEnumValueOfMethod";
        }
        switch (i11) {
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
                objArr[2] = "createSetter";
                break;
            case 12:
            case 23:
            case 25:
                break;
            case 13:
            case 14:
                objArr[2] = "createDefaultGetter";
                break;
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
                objArr[2] = "createGetter";
                break;
            case 20:
            case 21:
                objArr[2] = "createPrimaryConstructorForObject";
                break;
            case 22:
                objArr[2] = "createEnumValuesMethod";
                break;
            case 24:
                objArr[2] = "createEnumValueOfMethod";
                break;
            case 26:
                objArr[2] = "createEnumEntriesProperty";
                break;
            case 27:
                objArr[2] = "isEnumValuesMethod";
                break;
            case 28:
                objArr[2] = "isEnumValueOfMethod";
                break;
            case 29:
                objArr[2] = "isEnumSpecialMethod";
                break;
            case 30:
            case 31:
                objArr[2] = "createExtensionReceiverParameterForCallable";
                break;
            case 32:
            case 33:
                objArr[2] = "createContextReceiverParameterForCallable";
                break;
            case 34:
            case 35:
                objArr[2] = "createContextReceiverParameterForClass";
                break;
            default:
                objArr[2] = "createDefaultSetter";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i11 != 12 && i11 != 23 && i11 != 25) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    /* JADX INFO: renamed from: c */
    public static final void m21617c(InterfaceC9196f interfaceC9196f, LinkedHashSet linkedHashSet, InterfaceC4354o interfaceC4354o, boolean z9) {
        for (InterfaceC9209l interfaceC9209l : AbstractC10097d8.m19346a(interfaceC4354o, C4345f.f21697o, 2)) {
            if (interfaceC9209l instanceof InterfaceC9196f) {
                InterfaceC9196f interfaceC9196fM14050Z0 = (InterfaceC9196f) interfaceC9209l;
                if (interfaceC9196fM14050Z0.mo13439D()) {
                    C10473f name = interfaceC9196fM14050Z0.getName();
                    AbstractC6405j.m14277e(name, "getName(...)");
                    InterfaceC9203i interfaceC9203iMo11798e = interfaceC4354o.mo11798e(name, EnumC13187c.WHEN_GET_ALL_DESCRIPTORS);
                    interfaceC9196fM14050Z0 = interfaceC9203iMo11798e instanceof InterfaceC9196f ? (InterfaceC9196f) interfaceC9203iMo11798e : interfaceC9203iMo11798e instanceof InterfaceC9222r0 ? ((C6228u) ((InterfaceC9222r0) interfaceC9203iMo11798e)).m14050Z0() : null;
                }
                if (interfaceC9196fM14050Z0 != null) {
                    int i11 = AbstractC12138e.f46073a;
                    Iterator it = interfaceC9196fM14050Z0.mo13451s().mo15193g().iterator();
                    while (it.hasNext()) {
                        if (AbstractC12138e.m21580o((AbstractC7022x) it.next(), interfaceC9196f.mo16224a())) {
                            linkedHashSet.add(interfaceC9196fM14050Z0);
                            break;
                        }
                    }
                    if (z9) {
                        InterfaceC4354o interfaceC4354oMo13449q0 = interfaceC9196fM14050Z0.mo13449q0();
                        AbstractC6405j.m14277e(interfaceC4354oMo13449q0, "getUnsubstitutedInnerClassesScope(...)");
                        m21617c(interfaceC9196f, linkedHashSet, interfaceC4354oMo13449q0, z9);
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public static C10462u m21618e(InterfaceC9184b interfaceC9184b, AbstractC7022x abstractC7022x, C10473f c10473f, InterfaceC9542h interfaceC9542h, int i11) {
        if (interfaceC9184b == null) {
            m21616a(32);
            throw null;
        }
        if (interfaceC9542h == null) {
            m21616a(33);
            throw null;
        }
        if (abstractC7022x == null) {
            return null;
        }
        C4905a c4905a = new C4905a(interfaceC9184b, abstractC7022x, c10473f);
        C12163m c12163m = AbstractC10474g.f41894a;
        return new C10462u(interfaceC9184b, c4905a, interfaceC9542h, C10473f.m19773e(AbstractC10474g.f41895b + '_' + i11));
    }

    /* JADX INFO: renamed from: f */
    public static C10440i0 m21619f(InterfaceC9212m0 interfaceC9212m0, InterfaceC9542h interfaceC9542h) {
        return m21625l(interfaceC9212m0, interfaceC9542h, true, interfaceC9212m0.mo13478o());
    }

    /* JADX INFO: renamed from: g */
    public static C10442j0 m21620g(InterfaceC9212m0 interfaceC9212m0, InterfaceC9542h interfaceC9542h) {
        InterfaceC9216o0 interfaceC9216o0Mo13478o = interfaceC9212m0.mo13478o();
        if (interfaceC9216o0Mo13478o != null) {
            return m21626m(interfaceC9212m0, interfaceC9542h, C9541g.f39176a, true, interfaceC9212m0.getVisibility(), interfaceC9216o0Mo13478o);
        }
        m21616a(6);
        throw null;
    }

    /* JADX INFO: renamed from: h */
    public static C10438h0 m21621h(AbstractC10425b abstractC10425b) {
        if (abstractC10425b == null) {
            m21616a(26);
            throw null;
        }
        InterfaceC9182a0 interfaceC9182a0M21569d = AbstractC12138e.m21569d(abstractC10425b);
        AbstractC6405j.m14278f(interfaceC9182a0M21569d, "<this>");
        InterfaceC9196f interfaceC9196fM18477d = AbstractC9231w.m18477d(interfaceC9182a0M21569d, C10476i.f41903A);
        if (interfaceC9196fM18477d == null) {
            return null;
        }
        EnumC9237z enumC9237z = EnumC9237z.FINAL;
        C4328o c4328o = AbstractC9217p.f38084e;
        C10473f c10473f = AbstractC8047q.f34089b;
        EnumC9187c enumC9187c = EnumC9187c.SYNTHESIZED;
        C10438h0 c10438h0M19693a1 = C10438h0.m19693a1(abstractC10425b, enumC9237z, c4328o, false, c10473f, enumC9187c, abstractC10425b.mo13478o());
        C10440i0 c10440i0 = new C10440i0(c10438h0M19693a1, C9541g.f39176a, enumC9237z, c4328o, false, false, false, enumC9187c, null, abstractC10425b.mo13478o());
        c10438h0M19693a1.m19696d1(c10440i0, null, null, null);
        C6993i0.f30074b.getClass();
        C6993i0 attributes = C6993i0.f30075c;
        InterfaceC7001m0 constructor = interfaceC9196fM18477d.mo13451s();
        List arguments = Collections.singletonList(new C6989g0(abstractC10425b.mo14055n()));
        AbstractC6405j.m14278f(attributes, "attributes");
        AbstractC6405j.m14278f(constructor, "constructor");
        AbstractC6405j.m14278f(arguments, "arguments");
        AbstractC6977b0 abstractC6977b0M15159u = AbstractC6979c.m15159u(arguments, attributes, constructor, false);
        List list = Collections.EMPTY_LIST;
        c10438h0M19693a1.m19698g1(abstractC6977b0M15159u, list, null, null, list);
        c10440i0.m19707c1(c10438h0M19693a1.getReturnType());
        return c10438h0M19693a1;
    }

    /* JADX INFO: renamed from: i */
    public static C10444k0 m21622i(AbstractC10425b abstractC10425b) {
        if (abstractC10425b == null) {
            m21616a(24);
            throw null;
        }
        C10444k0 c10444k0M19715k1 = C10444k0.m19715k1(abstractC10425b, AbstractC8047q.f34090c, EnumC9187c.SYNTHESIZED, abstractC10425b.mo13478o());
        C10458r0 c10458r0 = new C10458r0(c10444k0M19715k1, null, 0, C9541g.f39176a, C10473f.m19773e("value"), AbstractC1226e.m2944e(abstractC10425b).m17098u(), false, false, false, null, abstractC10425b.mo13478o());
        List list = Collections.EMPTY_LIST;
        return c10444k0M19715k1.mo19716e1(null, null, list, list, Collections.singletonList(c10458r0), abstractC10425b.mo14055n(), EnumC9237z.FINAL, AbstractC9217p.f38084e);
    }

    /* JADX INFO: renamed from: j */
    public static C10444k0 m21623j(AbstractC10425b abstractC10425b) {
        if (abstractC10425b == null) {
            m21616a(22);
            throw null;
        }
        C10444k0 c10444k0M19715k1 = C10444k0.m19715k1(abstractC10425b, AbstractC8047q.f34088a, EnumC9187c.SYNTHESIZED, abstractC10425b.mo13478o());
        List list = Collections.EMPTY_LIST;
        return c10444k0M19715k1.mo19716e1(null, null, list, list, list, AbstractC1226e.m2944e(abstractC10425b).m17087h(abstractC10425b.mo14055n(), EnumC6981c1.INVARIANT), EnumC9237z.FINAL, AbstractC9217p.f38084e);
    }

    /* JADX INFO: renamed from: k */
    public static C10462u m21624k(InterfaceC9184b interfaceC9184b, AbstractC7022x abstractC7022x, InterfaceC9542h interfaceC9542h) {
        if (abstractC7022x == null) {
            return null;
        }
        return new C10462u(interfaceC9184b, new C4906b(interfaceC9184b, abstractC7022x), interfaceC9542h);
    }

    /* JADX INFO: renamed from: l */
    public static C10440i0 m21625l(InterfaceC9212m0 interfaceC9212m0, InterfaceC9542h interfaceC9542h, boolean z9, InterfaceC9216o0 interfaceC9216o0) {
        if (interfaceC9542h == null) {
            m21616a(18);
            throw null;
        }
        if (interfaceC9216o0 != null) {
            return new C10440i0(interfaceC9212m0, interfaceC9542h, interfaceC9212m0.mo13445g(), interfaceC9212m0.getVisibility(), z9, false, false, EnumC9187c.DECLARATION, null, interfaceC9216o0);
        }
        m21616a(19);
        throw null;
    }

    /* JADX INFO: renamed from: m */
    public static C10442j0 m21626m(InterfaceC9212m0 interfaceC9212m0, InterfaceC9542h interfaceC9542h, InterfaceC9542h interfaceC9542h2, boolean z9, C4328o c4328o, InterfaceC9216o0 interfaceC9216o0) {
        if (interfaceC9542h == null) {
            m21616a(8);
            throw null;
        }
        if (interfaceC9542h2 == null) {
            m21616a(9);
            throw null;
        }
        if (c4328o == null) {
            m21616a(10);
            throw null;
        }
        if (interfaceC9216o0 == null) {
            m21616a(11);
            throw null;
        }
        C10442j0 c10442j0 = new C10442j0(interfaceC9212m0, interfaceC9542h, interfaceC9212m0.mo13445g(), c4328o, z9, false, false, EnumC9187c.DECLARATION, null, interfaceC9216o0);
        c10442j0.f41762Z = C10442j0.m19710b1(c10442j0, interfaceC9212m0.getType(), interfaceC9542h2);
        return c10442j0;
    }

    /* JADX INFO: renamed from: n */
    public static boolean m21627n(InterfaceC9227u interfaceC9227u) {
        if (interfaceC9227u.mo16238f() != EnumC9187c.SYNTHESIZED) {
            return false;
        }
        InterfaceC9209l interfaceC9209lMo14041j = interfaceC9227u.mo14041j();
        int i11 = AbstractC12138e.f46073a;
        return AbstractC12138e.m21578m(interfaceC9209lMo14041j, EnumC9199g.ENUM_CLASS);
    }

    /* JADX INFO: renamed from: o */
    public static final Collection m21628o(Collection collection, Function1 function1) {
        AbstractC6405j.m14278f(collection, "<this>");
        if (collection.size() <= 1) {
            return collection;
        }
        LinkedList linkedList = new LinkedList(collection);
        int i11 = C10485h.f41940c;
        C10485h c10485hM19784e = AbstractC10488k.m19784e();
        while (!linkedList.isEmpty()) {
            Object objM15720H = AbstractC7332o.m15720H(linkedList);
            int i12 = C10485h.f41940c;
            C10485h c10485hM19784e2 = AbstractC10488k.m19784e();
            ArrayList arrayListM21602g = C12148o.m21602g(objM15720H, linkedList, function1, new C4075x(25, c10485hM19784e2));
            if (arrayListM21602g.size() == 1 && c10485hM19784e2.isEmpty()) {
                Object objM15748j0 = AbstractC7332o.m15748j0(arrayListM21602g);
                AbstractC6405j.m14277e(objM15748j0, "single(...)");
                c10485hM19784e.add(objM15748j0);
            } else {
                Object objM21610s = C12148o.m21610s(arrayListM21602g, function1);
                InterfaceC9184b interfaceC9184b = (InterfaceC9184b) function1.invoke(objM21610s);
                for (Object obj : arrayListM21602g) {
                    AbstractC6405j.m14275c(obj);
                    if (!C12148o.m21605k(interfaceC9184b, (InterfaceC9184b) function1.invoke(obj))) {
                        c10485hM19784e2.add(obj);
                    }
                }
                if (!c10485hM19784e2.isEmpty()) {
                    c10485hM19784e.addAll(c10485hM19784e2);
                }
                c10485hM19784e.add(objM21610s);
            }
        }
        return c10485hM19784e;
    }

    /* JADX INFO: renamed from: b */
    public abstract void mo11803b(InterfaceC9190d interfaceC9190d);

    /* JADX INFO: renamed from: d */
    public abstract void mo11804d(InterfaceC9190d interfaceC9190d, InterfaceC9190d interfaceC9190d2);

    /* JADX INFO: renamed from: p */
    public void mo12355p(InterfaceC9190d member, Collection collection) {
        AbstractC6405j.m14278f(member, "member");
        member.mo16219p0(collection);
    }
}
