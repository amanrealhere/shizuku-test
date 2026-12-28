package p250jw;

import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7333p;
import p106dy.C4075x;
import p130ex.InterfaceC4354o;
import p271kx.C6455o;
import p295lx.AbstractC6977b0;
import p295lx.AbstractC6979c;
import p295lx.AbstractC7007p0;
import p295lx.AbstractC7013s0;
import p295lx.AbstractC7022x;
import p295lx.C6989g0;
import p295lx.C6993i0;
import p295lx.EnumC6981c1;
import p295lx.EnumC7023x0;
import p295lx.InterfaceC7001m0;
import p329nx.C7694l;
import p329nx.EnumC7693k;
import p358ov.AbstractC8039i;
import p432rv.InterfaceC9196f;
import p432rv.InterfaceC9203i;
import p432rv.InterfaceC9224s0;
import p522w9.AbstractC11208nc;

/* JADX INFO: renamed from: jw.g */
/* JADX INFO: loaded from: classes2.dex */
public final class C6205g extends AbstractC7013s0 {

    /* JADX INFO: renamed from: c */
    public static final C6199a f27555c;

    /* JADX INFO: renamed from: d */
    public static final C6199a f27556d;

    /* JADX INFO: renamed from: b */
    public final C6455o f27557b = new C6455o(new C6204f());

    static {
        EnumC7023x0 enumC7023x0 = EnumC7023x0.COMMON;
        f27555c = AbstractC11208nc.m20503a(enumC7023x0, false, null, 5).m14009b(EnumC6200b.FLEXIBLE_LOWER_BOUND);
        f27556d = AbstractC11208nc.m20503a(enumC7023x0, false, null, 5).m14009b(EnumC6200b.FLEXIBLE_UPPER_BOUND);
    }

    @Override // p295lx.AbstractC7013s0
    /* JADX INFO: renamed from: d */
    public final AbstractC7007p0 mo14011d(AbstractC7022x abstractC7022x) {
        return new C6989g0(m14013h(abstractC7022x, new C6199a(EnumC7023x0.COMMON, false, false, null, 62)));
    }

    /* JADX INFO: renamed from: g */
    public final Pair m14012g(AbstractC6977b0 abstractC6977b0, InterfaceC9196f interfaceC9196f, C6199a c6199a) {
        if (abstractC6977b0.mo15168i0().getParameters().isEmpty()) {
            return new Pair(abstractC6977b0, Boolean.FALSE);
        }
        if (AbstractC8039i.m17080y(abstractC6977b0)) {
            AbstractC7007p0 abstractC7007p0 = (AbstractC7007p0) abstractC6977b0.mo15166R().get(0);
            EnumC6981c1 enumC6981c1Mo15189a = abstractC7007p0.mo15189a();
            AbstractC7022x abstractC7022xMo15190b = abstractC7007p0.mo15190b();
            AbstractC6405j.m14277e(abstractC7022xMo15190b, "getType(...)");
            return new Pair(AbstractC6979c.m15159u(AbstractC7333p.m15779i(new C6989g0(m14013h(abstractC7022xMo15190b, c6199a), enumC6981c1Mo15189a)), abstractC6977b0.mo15167a0(), abstractC6977b0.mo15168i0(), abstractC6977b0.mo15124k0()), Boolean.FALSE);
        }
        if (AbstractC6979c.m15149k(abstractC6977b0)) {
            return new Pair(C7694l.m16251c(EnumC7693k.ERROR_RAW_TYPE, abstractC6977b0.mo15168i0().toString()), Boolean.FALSE);
        }
        InterfaceC4354o interfaceC4354oMo18461V = interfaceC9196f.mo18461V(this);
        AbstractC6405j.m14277e(interfaceC4354oMo18461V, "getMemberScope(...)");
        C6993i0 c6993i0Mo15167a0 = abstractC6977b0.mo15167a0();
        InterfaceC7001m0 interfaceC7001m0Mo13451s = interfaceC9196f.mo13451s();
        AbstractC6405j.m14277e(interfaceC7001m0Mo13451s, "getTypeConstructor(...)");
        List<InterfaceC9224s0> parameters = interfaceC9196f.mo13451s().getParameters();
        AbstractC6405j.m14277e(parameters, "getParameters(...)");
        ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(parameters, 10));
        for (InterfaceC9224s0 interfaceC9224s0 : parameters) {
            AbstractC6405j.m14275c(interfaceC9224s0);
            C6455o c6455o = this.f27557b;
            arrayList.add(C6204f.m14010a(interfaceC9224s0, c6199a, c6455o, c6455o.m14361t(interfaceC9224s0, c6199a)));
        }
        return new Pair(AbstractC6979c.m15161w(c6993i0Mo15167a0, interfaceC7001m0Mo13451s, arrayList, abstractC6977b0.mo15124k0(), interfaceC4354oMo18461V, new C4075x(interfaceC9196f, this, abstractC6977b0, c6199a)), Boolean.TRUE);
    }

    /* JADX INFO: renamed from: h */
    public final AbstractC7022x m14013h(AbstractC7022x abstractC7022x, C6199a c6199a) {
        InterfaceC9203i interfaceC9203iMo13435f = abstractC7022x.mo15168i0().mo13435f();
        if (interfaceC9203iMo13435f instanceof InterfaceC9224s0) {
            c6199a.getClass();
            return m14013h(this.f27557b.m14361t((InterfaceC9224s0) interfaceC9203iMo13435f, C6199a.m14008a(c6199a, null, true, null, null, 59)), c6199a);
        }
        if (!(interfaceC9203iMo13435f instanceof InterfaceC9196f)) {
            throw new IllegalStateException(("Unexpected declaration kind: " + interfaceC9203iMo13435f).toString());
        }
        InterfaceC9203i interfaceC9203iMo13435f2 = AbstractC6979c.m15136F(abstractC7022x).mo15168i0().mo13435f();
        if (interfaceC9203iMo13435f2 instanceof InterfaceC9196f) {
            Pair pairM14012g = m14012g(AbstractC6979c.m15151m(abstractC7022x), (InterfaceC9196f) interfaceC9203iMo13435f, f27555c);
            AbstractC6977b0 abstractC6977b0 = (AbstractC6977b0) pairM14012g.f28131a;
            boolean zBooleanValue = ((Boolean) pairM14012g.f28132b).booleanValue();
            Pair pairM14012g2 = m14012g(AbstractC6979c.m15136F(abstractC7022x), (InterfaceC9196f) interfaceC9203iMo13435f2, f27556d);
            AbstractC6977b0 abstractC6977b1 = (AbstractC6977b0) pairM14012g2.f28131a;
            return (zBooleanValue || ((Boolean) pairM14012g2.f28132b).booleanValue()) ? new C6207i(abstractC6977b0, abstractC6977b1) : AbstractC6979c.m15144f(abstractC6977b0, abstractC6977b1);
        }
        throw new IllegalStateException(("For some reason declaration for upper bound is not a class but \"" + interfaceC9203iMo13435f2 + "\" while for lower it's \"" + interfaceC9203iMo13435f + '\"').toString());
    }
}
