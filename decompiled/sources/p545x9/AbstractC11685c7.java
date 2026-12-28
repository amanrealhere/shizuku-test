package p545x9;

import androidx.fragment.app.C0436e0;
import com.samsung.android.ocr.MOCRLang;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import mx.InterfaceC7396d;
import p038bx.AbstractC1226e;
import p295lx.AbstractC6977b0;
import p295lx.AbstractC6979c;
import p295lx.AbstractC7007p0;
import p295lx.AbstractC7022x;
import p295lx.AbstractC7027z0;
import p295lx.C6989g0;
import p295lx.C7021w0;
import p295lx.EnumC6981c1;
import p295lx.InterfaceC7001m0;
import p358ov.AbstractC8039i;
import p408qx.AbstractC8728c;
import p408qx.C8726a;
import p408qx.C8730e;
import p432rv.InterfaceC9224s0;
import p596yw.InterfaceC12894b;

/* JADX INFO: renamed from: x9.c7 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC11685c7 {
    /* JADX INFO: renamed from: a */
    public static final C8726a m20964a(AbstractC7022x type) {
        C8730e c8730e;
        EnumC6981c1 enumC6981c1M15215b;
        C8730e c8730e2;
        AbstractC6405j.m14278f(type, "type");
        if (AbstractC6979c.m15150l(type)) {
            C8726a c8726aM20964a = m20964a(AbstractC6979c.m15151m(type));
            C8726a c8726aM20964a2 = m20964a(AbstractC6979c.m15136F(type));
            return new C8726a(AbstractC6979c.m15147i(AbstractC6979c.m15144f(AbstractC6979c.m15151m((AbstractC7022x) c8726aM20964a.f36606a), AbstractC6979c.m15136F((AbstractC7022x) c8726aM20964a2.f36606a)), type), AbstractC6979c.m15147i(AbstractC6979c.m15144f(AbstractC6979c.m15151m((AbstractC7022x) c8726aM20964a.f36607b), AbstractC6979c.m15136F((AbstractC7022x) c8726aM20964a2.f36607b)), type));
        }
        InterfaceC7001m0 interfaceC7001m0Mo15168i0 = type.mo15168i0();
        if (type.mo15168i0() instanceof InterfaceC12894b) {
            AbstractC6405j.m14276d(interfaceC7001m0Mo15168i0, "null cannot be cast to non-null type org.jetbrains.kotlin.resolve.calls.inference.CapturedTypeConstructor");
            AbstractC7007p0 abstractC7007p0Mo15936a = ((InterfaceC12894b) interfaceC7001m0Mo15168i0).mo15936a();
            AbstractC7022x abstractC7022xMo15190b = abstractC7007p0Mo15936a.mo15190b();
            AbstractC6405j.m14277e(abstractC7022xMo15190b, "getType(...)");
            AbstractC7022x abstractC7022xM15233h = AbstractC7027z0.m15233h(abstractC7022xMo15190b, type.mo15124k0());
            AbstractC6405j.m14277e(abstractC7022xM15233h, "makeNullableIfNeeded(...)");
            int i11 = AbstractC8728c.f36609a[abstractC7007p0Mo15936a.mo15189a().ordinal()];
            if (i11 == 2) {
                return new C8726a(abstractC7022xM15233h, AbstractC11732g6.m21027e(type).m17094o());
            }
            if (i11 == 3) {
                AbstractC7022x abstractC7022xM15233h2 = AbstractC7027z0.m15233h(AbstractC11732g6.m21027e(type).m17093n(), type.mo15124k0());
                AbstractC6405j.m14277e(abstractC7022xM15233h2, "makeNullableIfNeeded(...)");
                return new C8726a(abstractC7022xM15233h2, abstractC7022xM15233h);
            }
            throw new AssertionError("Only nontrivial projections should have been captured, not: " + abstractC7007p0Mo15936a);
        }
        if (type.mo15166R().isEmpty() || type.mo15166R().size() != interfaceC7001m0Mo15168i0.getParameters().size()) {
            return new C8726a(type, type);
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        List listMo15166R = type.mo15166R();
        List parameters = interfaceC7001m0Mo15168i0.getParameters();
        AbstractC6405j.m14277e(parameters, "getParameters(...)");
        Iterator it = AbstractC7332o.m15715C0(listMo15166R, parameters).iterator();
        while (true) {
            boolean z9 = true;
            if (!it.hasNext()) {
                if (!arrayList.isEmpty()) {
                    Iterator it2 = arrayList.iterator();
                    do {
                        if (!it2.hasNext()) {
                            z9 = false;
                            break;
                        }
                        c8730e = (C8730e) it2.next();
                        c8730e.getClass();
                    } while (InterfaceC7396d.f31016a.m15938b(c8730e.f36611b, c8730e.f36612c));
                } else {
                    z9 = false;
                    break;
                }
                return new C8726a(z9 ? AbstractC11732g6.m21027e(type).m17093n() : m20965b(type, arrayList), m20965b(type, arrayList2));
            }
            Pair pair = (Pair) it.next();
            AbstractC7007p0 abstractC7007p0 = (AbstractC7007p0) pair.f28131a;
            InterfaceC9224s0 interfaceC9224s0 = (InterfaceC9224s0) pair.f28132b;
            AbstractC6405j.m14275c(interfaceC9224s0);
            EnumC6981c1 enumC6981c1Mo18457G = interfaceC9224s0.mo18457G();
            if (enumC6981c1Mo18457G == null) {
                C7021w0.m15214a(35);
                throw null;
            }
            if (abstractC7007p0 == null) {
                C7021w0.m15214a(36);
                throw null;
            }
            C7021w0 c7021w0 = C7021w0.f30117b;
            if (abstractC7007p0.mo15191c()) {
                enumC6981c1M15215b = EnumC6981c1.OUT_VARIANCE;
                if (enumC6981c1M15215b == null) {
                    C7021w0.m15214a(37);
                    throw null;
                }
            } else {
                enumC6981c1M15215b = C7021w0.m15215b(enumC6981c1Mo18457G, abstractC7007p0.mo15189a());
            }
            int i12 = AbstractC8728c.f36609a[enumC6981c1M15215b.ordinal()];
            if (i12 == 1) {
                AbstractC7022x abstractC7022xMo15190b2 = abstractC7007p0.mo15190b();
                AbstractC6405j.m14277e(abstractC7022xMo15190b2, "getType(...)");
                AbstractC7022x abstractC7022xMo15190b3 = abstractC7007p0.mo15190b();
                AbstractC6405j.m14277e(abstractC7022xMo15190b3, "getType(...)");
                c8730e2 = new C8730e(interfaceC9224s0, abstractC7022xMo15190b2, abstractC7022xMo15190b3);
            } else if (i12 == 2) {
                AbstractC7022x abstractC7022xMo15190b4 = abstractC7007p0.mo15190b();
                AbstractC6405j.m14277e(abstractC7022xMo15190b4, "getType(...)");
                c8730e2 = new C8730e(interfaceC9224s0, abstractC7022xMo15190b4, AbstractC1226e.m2944e(interfaceC9224s0).m17094o());
            } else {
                if (i12 != 3) {
                    throw new C0436e0(7);
                }
                AbstractC6977b0 abstractC6977b0M17093n = AbstractC1226e.m2944e(interfaceC9224s0).m17093n();
                AbstractC7022x abstractC7022xMo15190b5 = abstractC7007p0.mo15190b();
                AbstractC6405j.m14277e(abstractC7022xMo15190b5, "getType(...)");
                c8730e2 = new C8730e(interfaceC9224s0, abstractC6977b0M17093n, abstractC7022xMo15190b5);
            }
            if (abstractC7007p0.mo15191c()) {
                arrayList.add(c8730e2);
                arrayList2.add(c8730e2);
            } else {
                C8726a c8726aM20964a3 = m20964a(c8730e2.f36611b);
                AbstractC7022x abstractC7022x = (AbstractC7022x) c8726aM20964a3.f36606a;
                AbstractC7022x abstractC7022x2 = (AbstractC7022x) c8726aM20964a3.f36607b;
                C8726a c8726aM20964a4 = m20964a(c8730e2.f36612c);
                AbstractC7022x abstractC7022x3 = (AbstractC7022x) c8726aM20964a4.f36606a;
                AbstractC7022x abstractC7022x4 = (AbstractC7022x) c8726aM20964a4.f36607b;
                InterfaceC9224s0 interfaceC9224s1 = c8730e2.f36610a;
                C8730e c8730e3 = new C8730e(interfaceC9224s1, abstractC7022x2, abstractC7022x3);
                C8730e c8730e4 = new C8730e(interfaceC9224s1, abstractC7022x, abstractC7022x4);
                arrayList.add(c8730e3);
                arrayList2.add(c8730e4);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0091  */
    /* JADX INFO: renamed from: b */
    public static final AbstractC7022x m20965b(AbstractC7022x abstractC7022x, ArrayList arrayList) {
        C6989g0 c6989g0;
        abstractC7022x.mo15166R().size();
        arrayList.size();
        ArrayList arrayList2 = new ArrayList(AbstractC7333p.m15774d(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            C8730e c8730e = (C8730e) it.next();
            c8730e.getClass();
            AbstractC7022x abstractC7022x2 = c8730e.f36612c;
            AbstractC7022x abstractC7022x3 = c8730e.f36611b;
            InterfaceC9224s0 interfaceC9224s0 = c8730e.f36610a;
            InterfaceC7396d.f31016a.m15938b(abstractC7022x3, abstractC7022x2);
            if (AbstractC6405j.m14274b(abstractC7022x3, abstractC7022x2)) {
                c6989g0 = new C6989g0(abstractC7022x3);
            } else {
                EnumC6981c1 enumC6981c1Mo18457G = interfaceC9224s0.mo18457G();
                EnumC6981c1 enumC6981c1 = EnumC6981c1.IN_VARIANCE;
                if (enumC6981c1Mo18457G == enumC6981c1) {
                    c6989g0 = new C6989g0(abstractC7022x3);
                } else if (AbstractC8039i.m17070E(abstractC7022x3) && interfaceC9224s0.mo18457G() != enumC6981c1) {
                    EnumC6981c1 enumC6981c2 = EnumC6981c1.OUT_VARIANCE;
                    if (enumC6981c2 == interfaceC9224s0.mo18457G()) {
                        enumC6981c2 = EnumC6981c1.INVARIANT;
                    }
                    c6989g0 = new C6989g0(abstractC7022x2, enumC6981c2);
                } else {
                    if (abstractC7022x2 == null) {
                        AbstractC8039i.m17075a(MOCRLang.BENGALI);
                        throw null;
                    }
                    if (AbstractC8039i.m17079x(abstractC7022x2) && abstractC7022x2.mo15124k0()) {
                        if (enumC6981c1 == interfaceC9224s0.mo18457G()) {
                            enumC6981c1 = EnumC6981c1.INVARIANT;
                        }
                        c6989g0 = new C6989g0(abstractC7022x3, enumC6981c1);
                    } else {
                        EnumC6981c1 enumC6981c3 = EnumC6981c1.OUT_VARIANCE;
                        if (enumC6981c3 == interfaceC9224s0.mo18457G()) {
                            enumC6981c3 = EnumC6981c1.INVARIANT;
                        }
                        c6989g0 = new C6989g0(abstractC7022x2, enumC6981c3);
                    }
                }
            }
            arrayList2.add(c6989g0);
        }
        return AbstractC6979c.m15155q(abstractC7022x, arrayList2, null, 6);
    }
}
