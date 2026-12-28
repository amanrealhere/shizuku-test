package lv;

import androidx.fragment.app.C0436e0;
import aw.C0804a1;
import aw.C0810c1;
import aw.C0839n0;
import aw.C0844q;
import aw.C0847r0;
import aw.C0857w0;
import aw.EnumC0851t0;
import aw.EnumC0853u0;
import bw.AbstractC1221k;
import bw.C1219i;
import cw.C3567d;
import cw.InterfaceC3564a;
import cw.InterfaceC3574k;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.reflect.KProperty;
import mu.AbstractC7332o;
import mu.C7339v;
import p004a3.C0080h;
import p010a9.C0178c;
import p105dw.C4041a;
import p105dw.C4042b;
import p105dw.C4043c;
import p105dw.C4044d;
import p251jx.C6216i;
import p403qr.C8642l;
import p432rv.InterfaceC9196f;
import p448sw.AbstractC9559j;
import p474u9.AbstractC10249s;
import p474u9.AbstractC10259t;
import p474u9.AbstractC10325z5;
import p511vw.C10823g;
import p511vw.C10838o;
import p545x9.AbstractC11710e8;
import p545x9.AbstractC11722f8;
import p545x9.AbstractC11734g8;
import pw.C8291b0;
import pw.C8292b1;
import pw.C8307g1;
import pw.C8308h;
import pw.C8314j0;
import pw.C8315k;
import pw.C8321n;
import pw.C8325p;
import pw.C8334t0;
import pw.C8335u;
import pw.C8338v0;
import pw.C8339w;
import pw.C8344y0;
import pw.C8345z;
import pw.C8346z0;
import pw.EnumC8331s;
import pw.EnumC8333t;
import rw.C9249k;
import rw.InterfaceC9244f;
import tw.C9897e;
import tw.C9900h;

/* JADX INFO: renamed from: lv.x */
/* JADX INFO: loaded from: classes2.dex */
public final class C6958x implements Function0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f30023a;

    /* JADX INFO: renamed from: b */
    public final C6879a0 f30024b;

    public /* synthetic */ C6958x(C6879a0 c6879a0, int i11) {
        this.f30023a = i11;
        this.f30024b = c6879a0;
    }

    /* JADX WARN: Code duplicated, block: B:219:0x0747  */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String str;
        EnumC0853u0 enumC0853u0;
        int i11 = this.f30023a;
        C6879a0 c6879a0 = this.f30024b;
        switch (i11) {
            case 0:
                InterfaceC9196f interfaceC9196fM15052a = c6879a0.m15052a();
                C6216i c6216i = interfaceC9196fM15052a instanceof C6216i ? (C6216i) interfaceC9196fM15052a : null;
                if (c6216i == null) {
                    return null;
                }
                C8315k c8315k = c6216i.f27586e;
                InterfaceC9244f strings = (InterfaceC9244f) c6216i.f27583X.f25309b;
                AbstractC6405j.m14278f(c8315k, "<this>");
                AbstractC6405j.m14278f(strings, "strings");
                C0839n0 c0839n0 = new C0839n0();
                C8346z0 c8346z0 = c8315k.f35149s2;
                AbstractC6405j.m14277e(c8346z0, "getTypeTable(...)");
                C0178c c0178c = new C0178c(c8346z0);
                C9249k c9249k = C9249k.f38171b;
                C8307g1 c8307g1 = c8315k.f35151u2;
                AbstractC6405j.m14277e(c8307g1, "getVersionRequirementTable(...)");
                C1219i c1219i = new C1219i(strings, c0178c, AbstractC11734g8.m21033a(c8307g1), (C1219i) null, C7339v.f30921a);
                List list = c8315k.f35148s;
                String str2 = "getTypeParameterList(...)";
                AbstractC6405j.m14277e(list, "getTypeParameterList(...)");
                C1219i c1219iM2925E = c1219i.m2925E(list);
                List list2 = (List) c1219iM2925E.f5124s;
                C0178c c0178c2 = (C0178c) c1219iM2925E.f5120c;
                c0839n0.f3817a = c8315k.f35134d;
                int i12 = c8315k.f35135e;
                InterfaceC9244f interfaceC9244f = (InterfaceC9244f) c1219iM2925E.f5119b;
                String strM19521a = AbstractC10249s.m19521a(interfaceC9244f, i12);
                AbstractC6405j.m14278f(strM19521a, "<set-?>");
                c0839n0.f3818b = strM19521a;
                List<C8344y0> list3 = c8315k.f35148s;
                AbstractC6405j.m14277e(list3, "getTypeParameterList(...)");
                for (C8344y0 c8344y0 : list3) {
                    AbstractC6405j.m14275c(c8344y0);
                    c0839n0.f3819c.add(AbstractC10259t.m19533f(c8344y0, c1219iM2925E));
                }
                Iterator it = AbstractC11722f8.m21009m(c8315k, c0178c2).iterator();
                while (it.hasNext()) {
                    c0839n0.f3820d.add(AbstractC10259t.m19532e((C8334t0) it.next(), c1219iM2925E));
                }
                List list4 = c8315k.f35137h2;
                AbstractC6405j.m14277e(list4, "getConstructorList(...)");
                Iterator it2 = list4.iterator();
                while (true) {
                    String str3 = "getValueParameterList(...)";
                    if (it2.hasNext()) {
                        C8321n c8321n = (C8321n) it2.next();
                        AbstractC6405j.m14275c(c8321n);
                        List list5 = list2;
                        C0847r0 c0847r0 = new C0847r0(c8321n.f35189d);
                        List list6 = c8321n.f35190e;
                        AbstractC6405j.m14277e(list6, "getValueParameterList(...)");
                        for (Iterator it3 = list6.iterator(); it3.hasNext(); it3 = it3) {
                            C8292b1 c8292b1 = (C8292b1) it3.next();
                            AbstractC6405j.m14275c(c8292b1);
                            c0847r0.f3842b.add(AbstractC10259t.m19534g(c8292b1, c1219iM2925E));
                        }
                        List<Integer> list7 = c8321n.f35191f;
                        AbstractC6405j.m14277e(list7, "getVersionRequirementList(...)");
                        for (Integer num : list7) {
                            AbstractC6405j.m14275c(num);
                            c0847r0.f3843c.add(AbstractC10259t.m19529b(num.intValue(), c1219iM2925E));
                        }
                        Iterator it4 = list5.iterator();
                        while (it4.hasNext()) {
                            ((C4044d) ((InterfaceC3574k) it4.next())).getClass();
                            C3567d type = C4042b.f20901a;
                            AbstractC6405j.m14278f(type, "type");
                            List<C8308h> list8 = c8321n.f35184H;
                            AbstractC6405j.m14277e(list8, "getAnnotationList(...)");
                            for (C8308h c8308h : list8) {
                                AbstractC6405j.m14275c(c8308h);
                                c0847r0.f3844d.add(AbstractC10249s.m19522b(c8308h, interfaceC9244f));
                                it4 = it4;
                            }
                            Iterator it5 = it4;
                            C10823g c10823g = C9900h.f40568a;
                            C9897e c9897eM19130a = C9900h.m19130a(c8321n, interfaceC9244f, c0178c2);
                            if (c9897eM19130a != null) {
                                String name = c9897eM19130a.f40561b;
                                String descriptor = c9897eM19130a.f40562c;
                                AbstractC6405j.m14278f(name, "name");
                                AbstractC6405j.m14278f(descriptor, "descriptor");
                            }
                            it4 = it5;
                        }
                        c0839n0.f3824h.add(c0847r0);
                        list2 = list5;
                    } else {
                        List list9 = list2;
                        List list10 = c8315k.f35138i2;
                        AbstractC6405j.m14277e(list10, "getFunctionList(...)");
                        List list11 = c8315k.f35139j2;
                        String str4 = "getPropertyList(...)";
                        AbstractC6405j.m14277e(list11, "getPropertyList(...)");
                        List list12 = c8315k.f35140k2;
                        AbstractC6405j.m14277e(list12, "getTypeAliasList(...)");
                        Iterator it6 = list10.iterator();
                        while (true) {
                            Iterator it7 = it6;
                            int i13 = 4;
                            if (!it6.hasNext()) {
                                C8315k c8315k2 = c8315k;
                                C1219i c1219i2 = c1219iM2925E;
                                String str5 = str2;
                                C0178c c0178c3 = c0178c2;
                                String str6 = str4;
                                InterfaceC9244f interfaceC9244f2 = interfaceC9244f;
                                List<C8338v0> list13 = list12;
                                boolean z9 = false;
                                Iterator it8 = list11.iterator();
                                while (it8.hasNext()) {
                                    c0839n0.f3822f.add(AbstractC10259t.m19531d((C8314j0) it8.next(), c1219i2));
                                }
                                for (C8338v0 c8338v0 : list13) {
                                    InterfaceC9244f interfaceC9244f3 = interfaceC9244f2;
                                    C0804a1 c0804a1 = new C0804a1(c8338v0.f35307d, interfaceC9244f3.getString(c8338v0.f35308e));
                                    List list14 = c8338v0.f35309f;
                                    String str7 = str5;
                                    AbstractC6405j.m14277e(list14, str7);
                                    C1219i c1219iM2925E2 = c1219i2.m2925E(list14);
                                    C0178c c0178c4 = (C0178c) c1219iM2925E2.f5120c;
                                    List<C8344y0> list15 = c8338v0.f35309f;
                                    AbstractC6405j.m14277e(list15, str7);
                                    for (C8344y0 c8344y1 : list15) {
                                        AbstractC6405j.m14275c(c8344y1);
                                        c0804a1.f3782b.add(AbstractC10259t.m19533f(c8344y1, c1219iM2925E2));
                                    }
                                    AbstractC10259t.m19532e(AbstractC11722f8.m21012p(c8338v0, c0178c4), c1219iM2925E2);
                                    AbstractC10259t.m19532e(AbstractC11722f8.m21001e(c8338v0, c0178c4), c1219iM2925E2);
                                    List<C8308h> list16 = c8338v0.f35300Q;
                                    AbstractC6405j.m14277e(list16, "getAnnotationList(...)");
                                    for (C8308h c8308h2 : list16) {
                                        AbstractC6405j.m14275c(c8308h2);
                                        c0804a1.f3783c.add(AbstractC10249s.m19522b(c8308h2, (InterfaceC9244f) c1219iM2925E2.f5119b));
                                    }
                                    List<Integer> list17 = c8338v0.f35302X;
                                    AbstractC6405j.m14277e(list17, "getVersionRequirementList(...)");
                                    for (Integer num2 : list17) {
                                        AbstractC6405j.m14275c(num2);
                                        c0804a1.f3784d.add(AbstractC10259t.m19529b(num2.intValue(), c1219iM2925E2));
                                    }
                                    Iterator it9 = ((List) c1219iM2925E2.f5124s).iterator();
                                    while (it9.hasNext()) {
                                        ((C4044d) ((InterfaceC3574k) it9.next())).getClass();
                                    }
                                    c0839n0.f3823g.add(c0804a1);
                                    str5 = str7;
                                    interfaceC9244f2 = interfaceC9244f3;
                                }
                                InterfaceC9244f interfaceC9244f4 = interfaceC9244f2;
                                if ((c8315k2.f35133c & 4) == 4) {
                                    interfaceC9244f4.getString(c8315k2.f35136f);
                                }
                                List<Integer> list18 = c8315k2.f35127Q;
                                AbstractC6405j.m14277e(list18, "getNestedClassNameList(...)");
                                for (Integer num3 : list18) {
                                    AbstractC6405j.m14275c(num3);
                                    c0839n0.f3825i.add(interfaceC9244f4.getString(num3.intValue()));
                                }
                                for (C8339w c8339w : c8315k2.f35141l2) {
                                    if ((c8339w.f35314c & 1) != 1) {
                                        throw new C0844q("No name for EnumEntry");
                                    }
                                    c0839n0.f3826j.add(interfaceC9244f4.getString(c8339w.f35315d));
                                    C0080h c0080h = new C0080h(interfaceC9244f4.getString(c8339w.f35315d), 7);
                                    Iterator it10 = list9.iterator();
                                    while (it10.hasNext()) {
                                        ((C4044d) ((InterfaceC3574k) it10.next())).getClass();
                                        for (C8308h c8308h3 : c8339w.f35316e) {
                                            ArrayList arrayList = (ArrayList) c0080h.f203c;
                                            AbstractC6405j.m14275c(c8308h3);
                                            arrayList.add(AbstractC10249s.m19522b(c8308h3, interfaceC9244f4));
                                        }
                                    }
                                    c0839n0.f3827k.add(c0080h);
                                }
                                List<Integer> list19 = c8315k2.f35142m2;
                                AbstractC6405j.m14277e(list19, "getSealedSubclassFqNameList(...)");
                                for (Integer num4 : list19) {
                                    AbstractC6405j.m14275c(num4);
                                    c0839n0.f3828l.add(AbstractC10249s.m19521a(interfaceC9244f4, num4.intValue()));
                                }
                                if ((c8315k2.f35133c & 8) == 8) {
                                    interfaceC9244f4.getString(c8315k2.f35144o2);
                                }
                                C8334t0 c8334t0M21003g = AbstractC11722f8.m21003g(c8315k2, c0178c3);
                                if (c8334t0M21003g == null) {
                                    if ((c8315k2.f35133c & 8) == 8) {
                                        List list20 = c8315k2.f35139j2;
                                        AbstractC6405j.m14277e(list20, str6);
                                        Iterator it11 = list20.iterator();
                                        Object obj = null;
                                        while (true) {
                                            if (it11.hasNext()) {
                                                Object next = it11.next();
                                                C8314j0 c8314j0 = (C8314j0) next;
                                                AbstractC6405j.m14275c(c8314j0);
                                                if (AbstractC11722f8.m21006j(c8314j0, c0178c3) == null && interfaceC9244f4.getString(c8314j0.f35107f).equals(interfaceC9244f4.getString(c8315k2.f35144o2))) {
                                                    if (!z9) {
                                                        obj = next;
                                                        z9 = true;
                                                    }
                                                }
                                            } else if (!z9) {
                                            }
                                            obj = null;
                                        }
                                        C8314j0 c8314j1 = (C8314j0) obj;
                                        if (c8314j1 != null) {
                                            c8334t0M21003g = AbstractC11722f8.m21008l(c8314j1, c0178c3);
                                        } else {
                                            c8334t0M21003g = null;
                                        }
                                    } else {
                                        c8334t0M21003g = null;
                                    }
                                }
                                c0839n0.f3829m = c8334t0M21003g != null ? AbstractC10259t.m19532e(c8334t0M21003g, c1219i2) : null;
                                Iterator it12 = AbstractC11722f8.m20998b(c8315k2, c0178c3).iterator();
                                while (it12.hasNext()) {
                                    c0839n0.f3831o.add(AbstractC10259t.m19532e((C8334t0) it12.next(), c1219i2));
                                }
                                List<Integer> list21 = c8315k2.f35150t2;
                                AbstractC6405j.m14277e(list21, "getVersionRequirementList(...)");
                                for (Integer num5 : list21) {
                                    AbstractC6405j.m14275c(num5);
                                    c0839n0.f3832p.add(AbstractC10259t.m19529b(num5.intValue(), c1219i2));
                                }
                                Iterator it13 = list9.iterator();
                                while (it13.hasNext()) {
                                    ((C4044d) ((InterfaceC3574k) it13.next())).getClass();
                                    C3567d type2 = C4041a.f20899b;
                                    AbstractC6405j.m14278f(type2, "type");
                                    C4041a c4041a = (C4041a) ((InterfaceC3564a) AbstractC10325z5.m19578a(c0839n0.f3833q, type2));
                                    List<C8308h> list22 = c8315k2.f35147r2;
                                    AbstractC6405j.m14277e(list22, "getAnnotationList(...)");
                                    for (C8308h c8308h4 : list22) {
                                        AbstractC6405j.m14275c(c8308h4);
                                        c0839n0.f3830n.add(AbstractC10249s.m19522b(c8308h4, interfaceC9244f4));
                                    }
                                    C10838o anonymousObjectOriginName = AbstractC9559j.f39259k;
                                    AbstractC6405j.m14277e(anonymousObjectOriginName, "anonymousObjectOriginName");
                                    Integer num6 = (Integer) AbstractC11710e8.m20983a(c8315k2, anonymousObjectOriginName);
                                    if (num6 != null) {
                                        interfaceC9244f4.getString(num6.intValue());
                                    }
                                    for (C8314j0 c8314j2 : (List) c8315k2.m20213k(AbstractC9559j.f39258j)) {
                                        ArrayList arrayList2 = c4041a.f20900a;
                                        AbstractC6405j.m14275c(c8314j2);
                                        arrayList2.add(AbstractC10259t.m19531d(c8314j2, c1219i2));
                                    }
                                    C10838o classModuleName = AbstractC9559j.f39257i;
                                    AbstractC6405j.m14277e(classModuleName, "classModuleName");
                                    Integer num7 = (Integer) AbstractC11710e8.m20983a(c8315k2, classModuleName);
                                    if (num7 != null) {
                                        interfaceC9244f4.getString(num7.intValue());
                                    }
                                    C10838o jvmClassFlags = AbstractC9559j.f39260l;
                                    AbstractC6405j.m14277e(jvmClassFlags, "jvmClassFlags");
                                }
                                return c0839n0;
                            }
                            C8291b0 c8291b0 = (C8291b0) it7.next();
                            List list23 = list11;
                            List list24 = list12;
                            String str8 = str4;
                            C0857w0 c0857w0 = new C0857w0(c8291b0.f34913d, interfaceC9244f.getString(c8291b0.f34915f));
                            List list25 = c8291b0.f34904L;
                            AbstractC6405j.m14277e(list25, str2);
                            C1219i c1219iM2925E3 = c1219iM2925E.m2925E(list25);
                            C0178c c0178c5 = (C0178c) c1219iM2925E3.f5120c;
                            C0178c c0178c6 = c0178c2;
                            List list26 = c8291b0.f34904L;
                            AbstractC6405j.m14277e(list26, str2);
                            Iterator it14 = list26.iterator();
                            while (it14.hasNext()) {
                                Iterator it15 = it14;
                                C8344y0 c8344y2 = (C8344y0) it14.next();
                                AbstractC6405j.m14275c(c8344y2);
                                c0857w0.f3859b.add(AbstractC10259t.m19533f(c8344y2, c1219iM2925E3));
                                c8315k = c8315k;
                                it14 = it15;
                            }
                            C8315k c8315k3 = c8315k;
                            C8334t0 c8334t0M21005i = AbstractC11722f8.m21005i(c8291b0, c0178c5);
                            if (c8334t0M21005i != null) {
                                AbstractC10259t.m19532e(c8334t0M21005i, c1219iM2925E3);
                            }
                            List list27 = c8291b0.f34907V1;
                            AbstractC6405j.m14277e(list27, "getContextParameterList(...)");
                            Iterator it16 = list27.iterator();
                            while (true) {
                                boolean zHasNext = it16.hasNext();
                                Iterator it17 = it16;
                                ArrayList arrayList3 = c0857w0.f3862e;
                                if (zHasNext) {
                                    C8292b1 c8292b2 = (C8292b1) it17.next();
                                    AbstractC6405j.m14275c(c8292b2);
                                    arrayList3.add(AbstractC10259t.m19534g(c8292b2, c1219iM2925E3));
                                    it16 = it17;
                                } else {
                                    if (c8291b0.f34907V1.isEmpty()) {
                                        List list28 = c8291b0.f34908X;
                                        str = str2;
                                        AbstractC6405j.m14277e(list28, "getContextReceiverTypeList(...)");
                                        if (!list28.isEmpty()) {
                                            Iterator it18 = AbstractC11722f8.m20999c(c8291b0, c0178c5).iterator();
                                            while (it18.hasNext()) {
                                                AbstractC10259t.m19532e((C8334t0) it18.next(), c1219iM2925E3);
                                                arrayList3.add(new C0810c1(0, "_"));
                                                it18 = it18;
                                                interfaceC9244f = interfaceC9244f;
                                            }
                                        }
                                    } else {
                                        str = str2;
                                    }
                                    InterfaceC9244f interfaceC9244f5 = interfaceC9244f;
                                    List<C8292b1> list29 = c8291b0.f34916h2;
                                    AbstractC6405j.m14277e(list29, str3);
                                    for (C8292b1 c8292b3 : list29) {
                                        AbstractC6405j.m14275c(c8292b3);
                                        c0857w0.f3861d.add(AbstractC10259t.m19534g(c8292b3, c1219iM2925E3));
                                    }
                                    AbstractC10259t.m19532e(AbstractC11722f8.m21007k(c8291b0, c0178c5), c1219iM2925E3);
                                    if ((c8291b0.f34912c & 256) == 256) {
                                        C8325p c8325p = c8291b0.f34919k2;
                                        AbstractC6405j.m14277e(c8325p, "getContract(...)");
                                        int i14 = 1;
                                        ArrayList arrayList4 = new ArrayList(1);
                                        Iterator it19 = c8325p.f35211b.iterator();
                                        while (it19.hasNext()) {
                                            C8335u c8335u = (C8335u) it19.next();
                                            it19 = it19;
                                            if ((c8335u.f35275b & i14) == i14) {
                                                EnumC8331s enumC8331s = c8335u.f35276c;
                                                if (enumC8331s == null) {
                                                    throw new IllegalArgumentException("Required value was null.");
                                                }
                                                int i15 = AbstractC1221k.f5130e[enumC8331s.ordinal()];
                                                String str9 = str3;
                                                C1219i c1219i3 = c1219iM2925E;
                                                if (i15 == 1) {
                                                    enumC0853u0 = EnumC0853u0.RETURNS_CONSTANT;
                                                } else if (i15 == 2) {
                                                    enumC0853u0 = EnumC0853u0.CALLS;
                                                } else {
                                                    if (i15 != 3) {
                                                        throw new C0436e0(7);
                                                    }
                                                    enumC0853u0 = EnumC0853u0.RETURNS_NOT_NULL;
                                                }
                                                if ((c8335u.f35275b & 4) == i13) {
                                                    EnumC8333t enumC8333t = c8335u.f35279f;
                                                    if (enumC8333t == null) {
                                                        throw new IllegalArgumentException("Required value was null.");
                                                    }
                                                    int i16 = AbstractC1221k.f5131f[enumC8333t.ordinal()];
                                                    if (i16 != 1 && i16 != 2 && i16 != 3) {
                                                        throw new C0436e0(7);
                                                    }
                                                    EnumC0851t0 enumC0851t0 = EnumC0851t0.AT_MOST_ONCE;
                                                }
                                                C8642l c8642l = new C8642l(enumC0853u0);
                                                List<C8345z> list30 = c8335u.f35277d;
                                                AbstractC6405j.m14277e(list30, "getEffectConstructorArgumentList(...)");
                                                ArrayList arrayList5 = (ArrayList) c8642l.f36396b;
                                                for (C8345z c8345z : list30) {
                                                    AbstractC6405j.m14275c(c8345z);
                                                    arrayList5.add(AbstractC10259t.m19530c(c8345z, c1219iM2925E3));
                                                }
                                                if ((c8335u.f35275b & 2) == 2) {
                                                    C8345z c8345z2 = c8335u.f35278e;
                                                    AbstractC6405j.m14277e(c8345z2, "getConclusionOfConditionalEffect(...)");
                                                    AbstractC10259t.m19530c(c8345z2, c1219iM2925E3);
                                                }
                                                arrayList4.add(c8642l);
                                                str3 = str9;
                                                c1219iM2925E = c1219i3;
                                                i14 = 1;
                                            }
                                            i13 = 4;
                                        }
                                    }
                                    C1219i c1219i4 = c1219iM2925E;
                                    String str10 = str3;
                                    List<Integer> list31 = c8291b0.f34918j2;
                                    AbstractC6405j.m14277e(list31, "getVersionRequirementList(...)");
                                    for (Integer num8 : list31) {
                                        AbstractC6405j.m14275c(num8);
                                        c0857w0.f3863f.add(AbstractC10259t.m19529b(num8.intValue(), c1219iM2925E3));
                                    }
                                    Iterator it20 = ((List) c1219iM2925E3.f5124s).iterator();
                                    while (it20.hasNext()) {
                                        ((C4044d) ((InterfaceC3574k) it20.next())).getClass();
                                        InterfaceC9244f interfaceC9244f6 = (InterfaceC9244f) c1219iM2925E3.f5119b;
                                        C3567d type3 = C4043c.f20902a;
                                        AbstractC6405j.m14278f(type3, "type");
                                        List<C8308h> list32 = c8291b0.f34921m2;
                                        AbstractC6405j.m14277e(list32, "getAnnotationList(...)");
                                        for (C8308h c8308h5 : list32) {
                                            AbstractC6405j.m14275c(c8308h5);
                                            c0857w0.f3864g.add(AbstractC10249s.m19522b(c8308h5, interfaceC9244f6));
                                        }
                                        List<C8308h> list33 = c8291b0.f34922n2;
                                        AbstractC6405j.m14277e(list33, "getExtensionReceiverAnnotationList(...)");
                                        for (C8308h c8308h6 : list33) {
                                            AbstractC6405j.m14275c(c8308h6);
                                            c0857w0.f3860c.add(AbstractC10249s.m19522b(c8308h6, interfaceC9244f6));
                                        }
                                        C10823g c10823g2 = C9900h.f40568a;
                                        C9897e c9897eM19132c = C9900h.m19132c(c8291b0, interfaceC9244f6, c0178c5);
                                        if (c9897eM19132c != null) {
                                            String name2 = c9897eM19132c.f40561b;
                                            String descriptor2 = c9897eM19132c.f40562c;
                                            AbstractC6405j.m14278f(name2, "name");
                                            AbstractC6405j.m14278f(descriptor2, "descriptor");
                                        }
                                        C10838o lambdaClassOriginName = AbstractC9559j.f39251c;
                                        AbstractC6405j.m14277e(lambdaClassOriginName, "lambdaClassOriginName");
                                        Integer num9 = (Integer) AbstractC11710e8.m20983a(c8291b0, lambdaClassOriginName);
                                        if (num9 != null) {
                                            interfaceC9244f6.getString(num9.intValue());
                                        }
                                    }
                                    c0839n0.f3821e.add(c0857w0);
                                    list11 = list23;
                                    it6 = it7;
                                    list12 = list24;
                                    str4 = str8;
                                    c0178c2 = c0178c6;
                                    c8315k = c8315k3;
                                    str2 = str;
                                    str3 = str10;
                                    interfaceC9244f = interfaceC9244f5;
                                    c1219iM2925E = c1219i4;
                                }
                            }
                        }
                    }
                }
                break;
            case 1:
                C6889c2 c6889c2 = c6879a0.f29860j;
                KProperty[] kPropertyArr = C6879a0.f29852p;
                KProperty kProperty = kPropertyArr[9];
                Object objInvoke = c6889c2.invoke();
                AbstractC6405j.m14277e(objInvoke, "getValue(...)");
                C6889c2 c6889c3 = c6879a0.f29862l;
                KProperty kProperty2 = kPropertyArr[11];
                Object objInvoke2 = c6889c3.invoke();
                AbstractC6405j.m14277e(objInvoke2, "getValue(...)");
                return AbstractC7332o.m15744f0((Collection) objInvoke, (Collection) objInvoke2);
            case 2:
                C6889c2 c6889c4 = c6879a0.f29861k;
                KProperty[] kPropertyArr2 = C6879a0.f29852p;
                KProperty kProperty3 = kPropertyArr2[10];
                Object objInvoke3 = c6889c4.invoke();
                AbstractC6405j.m14277e(objInvoke3, "getValue(...)");
                C6889c2 c6889c5 = c6879a0.f29863m;
                KProperty kProperty4 = kPropertyArr2[12];
                Object objInvoke4 = c6889c5.invoke();
                AbstractC6405j.m14277e(objInvoke4, "getValue(...)");
                return AbstractC7332o.m15744f0((Collection) objInvoke3, (Collection) objInvoke4);
            case 3:
                C6889c2 c6889c6 = c6879a0.f29860j;
                KProperty[] kPropertyArr3 = C6879a0.f29852p;
                KProperty kProperty5 = kPropertyArr3[9];
                Object objInvoke5 = c6889c6.invoke();
                AbstractC6405j.m14277e(objInvoke5, "getValue(...)");
                C6889c2 c6889c7 = c6879a0.f29861k;
                KProperty kProperty6 = kPropertyArr3[10];
                Object objInvoke6 = c6889c7.invoke();
                AbstractC6405j.m14277e(objInvoke6, "getValue(...)");
                return AbstractC7332o.m15744f0((Collection) objInvoke5, (Collection) objInvoke6);
            default:
                C6889c2 c6889c8 = c6879a0.f29864n;
                KProperty[] kPropertyArr4 = C6879a0.f29852p;
                KProperty kProperty7 = kPropertyArr4[13];
                Object objInvoke7 = c6889c8.invoke();
                AbstractC6405j.m14277e(objInvoke7, "getValue(...)");
                C6889c2 c6889c9 = c6879a0.f29865o;
                KProperty kProperty8 = kPropertyArr4[14];
                Object objInvoke8 = c6889c9.invoke();
                AbstractC6405j.m14277e(objInvoke8, "getValue(...)");
                return AbstractC7332o.m15744f0((Collection) objInvoke7, (Collection) objInvoke8);
        }
    }
}
