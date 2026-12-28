package lv;

import androidx.fragment.app.C0436e0;
import java.lang.reflect.Constructor;
import java.lang.reflect.GenericDeclaration;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7333p;
import mv.AbstractC7369w;
import mv.C7347b0;
import mv.C7348c;
import mv.C7364r;
import mv.C7365s;
import mv.C7368v;
import mv.EnumC7344a;
import mv.EnumC7346b;
import p021ay.C0875c0;
import p031b8.AbstractC1084g;
import p038bx.AbstractC1226e;
import p224iv.InterfaceC5850n;
import p432rv.InterfaceC9190d;
import p432rv.InterfaceC9196f;
import p432rv.InterfaceC9207k;
import p432rv.InterfaceC9209l;
import p432rv.InterfaceC9227u;
import p488uv.C10458r0;
import p489uw.C10469b;
import p522w9.AbstractC11305se;
import p522w9.AbstractC11396xf;
import p534wx.C11557e;
import p565xw.AbstractC12142i;
import tw.C9897e;

/* JADX INFO: renamed from: lv.j0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C6915j0 implements Function0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f29926a;

    /* JADX INFO: renamed from: b */
    public final C6919k0 f29927b;

    public /* synthetic */ C6915j0(C6919k0 c6919k0, int i11) {
        this.f29926a = i11;
        this.f29927b = c6919k0;
    }

    /* JADX WARN: Code duplicated, block: B:156:0x00cf A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:157:0x00e6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:158:0x00e7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:160:0x00b4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:161:0x00b4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:162:? A[LOOP:2: B:35:0x00d3->B:162:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x0096  */
    /* JADX WARN: Code duplicated, block: B:28:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:31:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:37:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:43:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:44:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:82:0x0225  */
    /* JADX WARN: Instruction removed from duplicated block: B:44:0x00ee, please report this as an issue */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Object c7348c;
        AbstractC7369w abstractC7369wM15103v;
        GenericDeclaration declaredConstructor;
        AbstractC7369w abstractC7369wM15103v2;
        InterfaceC9209l interfaceC9209lMo14041j;
        Member memberMo15792b;
        C11557e c11557e;
        Object next;
        List listMo16231Q;
        Iterator it;
        InterfaceC9227u interfaceC9227u;
        int i11 = this.f29926a;
        Object objM15080o = null;
        C6919k0 c6919k0 = this.f29927b;
        switch (i11) {
            case 0:
                C10469b c10469b = AbstractC6909h2.f29920a;
                InterfaceC9227u interfaceC9227uMo15100q = c6919k0.mo15100q();
                AbstractC6911i0 abstractC6911i0 = c6919k0.f29933H;
                AbstractC11305se abstractC11305seM15074c = AbstractC6909h2.m15074c(interfaceC9227uMo15100q);
                if (abstractC11305seM15074c instanceof C6922l) {
                    if (c6919k0.m15111s()) {
                        Class clsMo14264f = abstractC6911i0.mo14264f();
                        List parameters = c6919k0.getParameters();
                        ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(parameters, 10));
                        Iterator it2 = parameters.iterator();
                        while (it2.hasNext()) {
                            String name = ((C6880a1) ((InterfaceC5850n) it2.next())).getName();
                            AbstractC6405j.m14275c(name);
                            arrayList.add(name);
                        }
                        return new C7348c(clsMo14264f, arrayList, EnumC7344a.POSITIONAL_CALL, EnumC7346b.KOTLIN);
                    }
                    String desc = ((C6922l) abstractC11305seM15074c).f29943a.f40562c;
                    abstractC6911i0.getClass();
                    AbstractC6405j.m14278f(desc, "desc");
                    Class clsMo14264f2 = abstractC6911i0.mo14264f();
                    try {
                        Class[] clsArr = (Class[]) ((ArrayList) abstractC6911i0.m15083w(desc, false).f28242b).toArray(new Class[0]);
                        objM15080o = clsMo14264f2.getDeclaredConstructor((Class[]) Arrays.copyOf(clsArr, clsArr.length));
                        break;
                    } catch (NoSuchMethodException unused) {
                    }
                } else if (abstractC11305seM15074c instanceof C6925m) {
                    InterfaceC9227u interfaceC9227uMo15100q2 = c6919k0.mo15100q();
                    InterfaceC9209l interfaceC9209lMo14041j2 = interfaceC9227uMo15100q2.mo14041j();
                    AbstractC6405j.m14277e(interfaceC9209lMo14041j2, "getContainingDeclaration(...)");
                    if (AbstractC12142i.m21587c(interfaceC9209lMo14041j2) && (interfaceC9227uMo15100q2 instanceof InterfaceC9207k) && ((InterfaceC9207k) interfaceC9227uMo15100q2).mo18463x()) {
                        InterfaceC9227u interfaceC9227uMo15100q3 = c6919k0.mo15100q();
                        String str = ((C6925m) abstractC11305seM15074c).f29946a.f40562c;
                        List listMo16231Q2 = c6919k0.mo15100q().mo16231Q();
                        AbstractC6405j.m14277e(listMo16231Q2, "getValueParameters(...)");
                        c7348c = new C7347b0(interfaceC9227uMo15100q3, abstractC6911i0, str, listMo16231Q2);
                        return c7348c;
                    }
                    C9897e c9897e = ((C6925m) abstractC11305seM15074c).f29946a;
                    objM15080o = abstractC6911i0.m15080o(c9897e.f40561b, c9897e.f40562c);
                } else if (abstractC11305seM15074c instanceof C6918k) {
                    objM15080o = ((C6918k) abstractC11305seM15074c).f29931a;
                    AbstractC6405j.m14276d(objM15080o, "null cannot be cast to non-null type java.lang.reflect.Member");
                } else {
                    if (!(abstractC11305seM15074c instanceof C6914j)) {
                        if (!(abstractC11305seM15074c instanceof C6910i)) {
                            throw new C0436e0(7);
                        }
                        List list = ((C6910i) abstractC11305seM15074c).f29921a;
                        Class clsMo14264f3 = abstractC6911i0.mo14264f();
                        ArrayList arrayList2 = new ArrayList(AbstractC7333p.m15774d(list, 10));
                        Iterator it3 = list.iterator();
                        while (it3.hasNext()) {
                            arrayList2.add(((Method) it3.next()).getName());
                        }
                        c7348c = new C7348c(clsMo14264f3, arrayList2, EnumC7344a.POSITIONAL_CALL, EnumC7346b.JAVA, list);
                        return c7348c;
                    }
                    objM15080o = ((C6914j) abstractC11305seM15074c).f29925a;
                    AbstractC6405j.m14276d(objM15080o, "null cannot be cast to non-null type java.lang.reflect.Member");
                }
                if (objM15080o instanceof Constructor) {
                    abstractC7369wM15103v = c6919k0.m15102u((Constructor) objM15080o, c6919k0.mo15100q(), false);
                } else {
                    if (!(objM15080o instanceof Method)) {
                        throw new C0875c0("Could not compute caller for function: " + c6919k0.mo15100q() + " (member = " + objM15080o + ')');
                    }
                    Method method = (Method) objM15080o;
                    if (!Modifier.isStatic(method.getModifiers())) {
                        abstractC7369wM15103v = c6919k0.mo15101t() ? new C7364r(method, AbstractC11396xf.m20667a(c6919k0.f29935M, c6919k0.mo15100q())) : new C7368v(method);
                    } else if (((AbstractC1084g) c6919k0.mo15100q()).getAnnotations().mo13019u(AbstractC6917j2.f29930a) != null) {
                        abstractC7369wM15103v = c6919k0.mo15101t() ? new C7365s(method, false, 4) : new C7368v(4, 1, method, true);
                    } else {
                        abstractC7369wM15103v = c6919k0.m15103v(method, false);
                    }
                }
                return AbstractC11396xf.m20668b(abstractC7369wM15103v, c6919k0.mo15100q(), false);
            default:
                C10469b c10469b2 = AbstractC6909h2.f29920a;
                InterfaceC9227u interfaceC9227uMo15100q4 = c6919k0.mo15100q();
                AbstractC6911i0 abstractC6911i1 = c6919k0.f29933H;
                AbstractC11305se abstractC11305seM15074c2 = AbstractC6909h2.m15074c(interfaceC9227uMo15100q4);
                if (!(abstractC11305seM15074c2 instanceof C6925m)) {
                    if (abstractC11305seM15074c2 instanceof C6922l) {
                        if (c6919k0.m15111s()) {
                            Class clsMo14264f4 = abstractC6911i1.mo14264f();
                            List parameters2 = c6919k0.getParameters();
                            ArrayList arrayList3 = new ArrayList(AbstractC7333p.m15774d(parameters2, 10));
                            Iterator it4 = parameters2.iterator();
                            while (it4.hasNext()) {
                                String name2 = ((C6880a1) ((InterfaceC5850n) it4.next())).getName();
                                AbstractC6405j.m14275c(name2);
                                arrayList3.add(name2);
                            }
                            return new C7348c(clsMo14264f4, arrayList3, EnumC7344a.CALL_BY_NAME, EnumC7346b.KOTLIN);
                        }
                        String desc2 = ((C6922l) abstractC11305seM15074c2).f29943a.f40562c;
                        abstractC6911i1.getClass();
                        AbstractC6405j.m14278f(desc2, "desc");
                        Class clsMo14264f5 = abstractC6911i1.mo14264f();
                        ArrayList arrayList4 = new ArrayList();
                        AbstractC6911i0.m15076g(arrayList4, (ArrayList) abstractC6911i1.m15083w(desc2, false).f28242b, true);
                        try {
                            Class[] clsArr2 = (Class[]) arrayList4.toArray(new Class[0]);
                            declaredConstructor = clsMo14264f5.getDeclaredConstructor((Class[]) Arrays.copyOf(clsArr2, clsArr2.length));
                        } catch (NoSuchMethodException unused2) {
                            declaredConstructor = null;
                        }
                    } else if (abstractC11305seM15074c2 instanceof C6910i) {
                        List list2 = ((C6910i) abstractC11305seM15074c2).f29921a;
                        Class clsMo14264f6 = abstractC6911i1.mo14264f();
                        ArrayList arrayList5 = new ArrayList(AbstractC7333p.m15774d(list2, 10));
                        Iterator it5 = list2.iterator();
                        while (it5.hasNext()) {
                            arrayList5.add(((Method) it5.next()).getName());
                        }
                        return new C7348c(clsMo14264f6, arrayList5, EnumC7344a.CALL_BY_NAME, EnumC7346b.JAVA, list2);
                    }
                    declaredConstructor = null;
                    break;
                } else {
                    InterfaceC9227u interfaceC9227uMo15100q5 = c6919k0.mo15100q();
                    InterfaceC9209l interfaceC9209lMo14041j3 = interfaceC9227uMo15100q5.mo14041j();
                    AbstractC6405j.m14277e(interfaceC9209lMo14041j3, "getContainingDeclaration(...)");
                    if (AbstractC12142i.m21587c(interfaceC9209lMo14041j3) && (interfaceC9227uMo15100q5 instanceof InterfaceC9207k) && ((InterfaceC9207k) interfaceC9227uMo15100q5).mo18463x()) {
                        throw new C0875c0(c6919k0.mo15100q().mo14041j() + " cannot have default arguments");
                    }
                    InterfaceC9227u interfaceC9227uMo15100q6 = c6919k0.mo15100q();
                    List listMo16231Q3 = interfaceC9227uMo15100q6.mo16231Q();
                    AbstractC6405j.m14277e(listMo16231Q3, "getValueParameters(...)");
                    if (listMo16231Q3.isEmpty()) {
                        interfaceC9209lMo14041j = interfaceC9227uMo15100q6.mo14041j();
                        AbstractC6405j.m14277e(interfaceC9209lMo14041j, "getContainingDeclaration(...)");
                        if (AbstractC12142i.m21589e(interfaceC9209lMo14041j)) {
                            memberMo15792b = c6919k0.mo15097m().mo15792b();
                            AbstractC6405j.m14275c(memberMo15792b);
                            if (Modifier.isStatic(memberMo15792b.getModifiers())) {
                                c11557e = new C11557e(AbstractC1226e.m2951l(interfaceC9227uMo15100q6));
                                while (true) {
                                    if (c11557e.hasNext()) {
                                        next = c11557e.next();
                                        listMo16231Q = ((InterfaceC9190d) next).mo16231Q();
                                        AbstractC6405j.m14277e(listMo16231Q, "getValueParameters(...)");
                                        if (listMo16231Q.isEmpty()) {
                                            it = listMo16231Q.iterator();
                                            while (true) {
                                                if (it.hasNext()) {
                                                    continue;
                                                } else if (((C10458r0) it.next()).m19734a1()) {
                                                }
                                            }
                                        }
                                    } else {
                                        next = null;
                                    }
                                }
                                if (next instanceof InterfaceC9227u) {
                                }
                            }
                        }
                    } else {
                        Iterator it6 = listMo16231Q3.iterator();
                        while (true) {
                            if (!it6.hasNext()) {
                                interfaceC9209lMo14041j = interfaceC9227uMo15100q6.mo14041j();
                                AbstractC6405j.m14277e(interfaceC9209lMo14041j, "getContainingDeclaration(...)");
                                if (AbstractC12142i.m21589e(interfaceC9209lMo14041j)) {
                                    memberMo15792b = c6919k0.mo15097m().mo15792b();
                                    AbstractC6405j.m14275c(memberMo15792b);
                                    if (Modifier.isStatic(memberMo15792b.getModifiers())) {
                                        c11557e = new C11557e(AbstractC1226e.m2951l(interfaceC9227uMo15100q6));
                                        while (true) {
                                            if (c11557e.hasNext()) {
                                                next = c11557e.next();
                                                listMo16231Q = ((InterfaceC9190d) next).mo16231Q();
                                                AbstractC6405j.m14277e(listMo16231Q, "getValueParameters(...)");
                                                if (listMo16231Q.isEmpty()) {
                                                    it = listMo16231Q.iterator();
                                                    while (true) {
                                                        if (it.hasNext()) {
                                                            continue;
                                                        } else if (((C10458r0) it.next()).m19734a1()) {
                                                        }
                                                    }
                                                }
                                            } else {
                                                next = null;
                                            }
                                        }
                                        interfaceC9227u = next instanceof InterfaceC9227u ? (InterfaceC9227u) next : null;
                                    }
                                }
                            } else if (((C10458r0) it6.next()).m19734a1()) {
                            }
                        }
                    }
                    if (interfaceC9227u != null) {
                        C9897e c9897e2 = ((C6925m) AbstractC6909h2.m15074c(interfaceC9227u)).f29946a;
                        declaredConstructor = abstractC6911i1.m15079m(c9897e2.f40561b, c9897e2.f40562c, true);
                    } else {
                        C9897e c9897e3 = ((C6925m) abstractC11305seM15074c2).f29946a;
                        String str2 = c9897e3.f40561b;
                        String str3 = c9897e3.f40562c;
                        Member memberMo15792b2 = c6919k0.mo15097m().mo15792b();
                        AbstractC6405j.m14275c(memberMo15792b2);
                        declaredConstructor = abstractC6911i1.m15079m(str2, str3, !Modifier.isStatic(memberMo15792b2.getModifiers()));
                    }
                }
                if (declaredConstructor instanceof Constructor) {
                    abstractC7369wM15103v2 = c6919k0.m15102u((Constructor) declaredConstructor, c6919k0.mo15100q(), true);
                } else if (!(declaredConstructor instanceof Method)) {
                    abstractC7369wM15103v2 = null;
                } else if (((AbstractC1084g) c6919k0.mo15100q()).getAnnotations().mo13019u(AbstractC6917j2.f29930a) != null) {
                    InterfaceC9209l interfaceC9209lMo14041j4 = c6919k0.mo15100q().mo14041j();
                    AbstractC6405j.m14276d(interfaceC9209lMo14041j4, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                    if (((InterfaceC9196f) interfaceC9209lMo14041j4).mo13452t()) {
                        abstractC7369wM15103v2 = c6919k0.m15103v((Method) declaredConstructor, c6919k0.mo15097m().mo15793c());
                    } else {
                        Method method2 = (Method) declaredConstructor;
                        abstractC7369wM15103v2 = c6919k0.mo15101t() ? new C7365s(method2, false, 4) : new C7368v(4, 1, method2, true);
                    }
                } else {
                    abstractC7369wM15103v2 = c6919k0.m15103v((Method) declaredConstructor, c6919k0.mo15097m().mo15793c());
                }
                if (abstractC7369wM15103v2 != null) {
                    return AbstractC11396xf.m20668b(abstractC7369wM15103v2, c6919k0.mo15100q(), true);
                }
                return null;
        }
    }
}
