package lv;

import gw.C5191b;
import gw.C5195f;
import gw.C5196g;
import java.lang.reflect.Method;
import kotlin.jvm.internal.AbstractC6405j;
import p021ay.C0875c0;
import p038bx.AbstractC1226e;
import p129ew.AbstractC4335v;
import p251jx.C6226s;
import p251jx.InterfaceC6209b;
import p251jx.InterfaceC6219l;
import p358ov.AbstractC8047q;
import p406qv.C8705a;
import p432rv.InterfaceC9196f;
import p432rv.InterfaceC9207k;
import p432rv.InterfaceC9209l;
import p432rv.InterfaceC9212m0;
import p432rv.InterfaceC9216o0;
import p432rv.InterfaceC9227u;
import p448sw.AbstractC9559j;
import p448sw.C9553d;
import p474u9.AbstractC10327z7;
import p488uv.AbstractC10447m;
import p488uv.C10440i0;
import p488uv.C10442j0;
import p489uw.C10469b;
import p489uw.C10470c;
import p511vw.AbstractC10811a;
import p511vw.C10823g;
import p511vw.C10838o;
import p522w9.AbstractC11305se;
import p522w9.AbstractC11323te;
import p532wv.C11528f;
import p545x9.AbstractC11710e8;
import p545x9.AbstractC11725g;
import p564xv.AbstractC12126s;
import p564xv.C12122o;
import p564xv.C12125r;
import p564xv.C12128u;
import p564xv.C12131x;
import p565xw.AbstractC12138e;
import p565xw.AbstractC12142i;
import p565xw.AbstractC12149p;
import p566xx.AbstractC12165o;
import p566xx.AbstractC12172v;
import pw.C8291b0;
import pw.C8314j0;
import pw.C8321n;
import tw.AbstractC9894b;
import tw.C9897e;
import tw.C9900h;

/* JADX INFO: renamed from: lv.h2 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC6909h2 {

    /* JADX INFO: renamed from: a */
    public static final C10469b f29920a;

    static {
        C10470c c10470c = new C10470c("java.lang.Void");
        f29920a = new C10469b(c10470c.m19761b(), c10470c.f41884a.m19768g());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public static C6925m m15072a(InterfaceC9227u interfaceC9227u) {
        String strM19580a = AbstractC10327z7.m19580a(interfaceC9227u);
        if (strM19580a == null) {
            if (interfaceC9227u instanceof C10440i0) {
                String strM19776b = AbstractC1226e.m2950k(interfaceC9227u).getName().m19776b();
                AbstractC6405j.m14277e(strM19776b, "asString(...)");
                strM19580a = AbstractC4335v.m11791a(strM19776b);
            } else if (interfaceC9227u instanceof C10442j0) {
                String strM19776b2 = AbstractC1226e.m2950k(interfaceC9227u).getName().m19776b();
                AbstractC6405j.m14277e(strM19776b2, "asString(...)");
                strM19580a = AbstractC4335v.m11792b(strM19776b2);
            } else {
                strM19580a = ((AbstractC10447m) interfaceC9227u).getName().m19776b();
                AbstractC6405j.m14277e(strM19580a, "asString(...)");
            }
        }
        return new C6925m(new C9897e(strM19580a, AbstractC11725g.m21018a(interfaceC9227u, 1)));
    }

    /* JADX INFO: renamed from: b */
    public static AbstractC11323te m15073b(InterfaceC9212m0 possiblyOverriddenProperty) {
        AbstractC6405j.m14278f(possiblyOverriddenProperty, "possiblyOverriddenProperty");
        InterfaceC9212m0 interfaceC9212m0Mo16224a = ((InterfaceC9212m0) AbstractC12138e.m21584s(possiblyOverriddenProperty)).mo16224a();
        AbstractC6405j.m14277e(interfaceC9212m0Mo16224a, "getOriginal(...)");
        if (interfaceC9212m0Mo16224a instanceof C6226s) {
            C6226s c6226s = (C6226s) interfaceC9212m0Mo16224a;
            C8314j0 c8314j0 = c6226s.f27623t2;
            C10838o propertySignature = AbstractC9559j.f39252d;
            AbstractC6405j.m14277e(propertySignature, "propertySignature");
            C9553d c9553d = (C9553d) AbstractC11710e8.m20983a(c8314j0, propertySignature);
            if (c9553d != null) {
                return new C6934p(interfaceC9212m0Mo16224a, c8314j0, c9553d, c6226s.f27624u2, c6226s.f27625v2);
            }
        } else if (interfaceC9212m0Mo16224a instanceof C5196g) {
            C5196g c5196g = (C5196g) interfaceC9212m0Mo16224a;
            InterfaceC9216o0 interfaceC9216o0Mo13478o = c5196g.mo13478o();
            C11528f c11528f = interfaceC9216o0Mo13478o instanceof C11528f ? (C11528f) interfaceC9216o0Mo13478o : null;
            AbstractC12126s abstractC12126s = c11528f != null ? c11528f.f44563a : null;
            if (abstractC12126s instanceof C12128u) {
                return new C6928n(((C12128u) abstractC12126s).f46064a);
            }
            if (!(abstractC12126s instanceof C12131x)) {
                throw new C0875c0("Incorrect resolution sequence for Java field " + interfaceC9212m0Mo16224a + " (source = " + abstractC12126s + ')');
            }
            Method method = ((C12131x) abstractC12126s).f46066a;
            C10442j0 c10442j0 = c5196g.f41752q2;
            InterfaceC9216o0 interfaceC9216o0Mo13478o2 = c10442j0 != null ? c10442j0.mo13478o() : null;
            C11528f c11528f2 = interfaceC9216o0Mo13478o2 instanceof C11528f ? (C11528f) interfaceC9216o0Mo13478o2 : null;
            AbstractC12126s abstractC12126s2 = c11528f2 != null ? c11528f2.f44563a : null;
            C12131x c12131x = abstractC12126s2 instanceof C12131x ? (C12131x) abstractC12126s2 : null;
            return new C6931o(method, c12131x != null ? c12131x.f46066a : null);
        }
        C10440i0 c10440i0Mo16233b = interfaceC9212m0Mo16224a.mo16233b();
        AbstractC6405j.m14275c(c10440i0Mo16233b);
        C6925m c6925mM15072a = m15072a(c10440i0Mo16233b);
        C10442j0 c10442j0Mo16235c = interfaceC9212m0Mo16224a.mo16235c();
        return new C6937q(c6925mM15072a, c10442j0Mo16235c != null ? m15072a(c10442j0Mo16235c) : null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: c */
    public static AbstractC11305se m15074c(InterfaceC9227u possiblySubstitutedFunction) {
        Method method;
        AbstractC6405j.m14278f(possiblySubstitutedFunction, "possiblySubstitutedFunction");
        InterfaceC9227u interfaceC9227uMo16224a = ((InterfaceC9227u) AbstractC12138e.m21584s(possiblySubstitutedFunction)).mo16224a();
        AbstractC6405j.m14277e(interfaceC9227uMo16224a, "getOriginal(...)");
        if (!(interfaceC9227uMo16224a instanceof InterfaceC6209b)) {
            if (interfaceC9227uMo16224a instanceof C5195f) {
                InterfaceC9216o0 interfaceC9216o0Mo13478o = ((C5195f) interfaceC9227uMo16224a).mo13478o();
                C11528f c11528f = interfaceC9216o0Mo13478o instanceof C11528f ? (C11528f) interfaceC9216o0Mo13478o : null;
                AbstractC12126s abstractC12126s = c11528f != null ? c11528f.f44563a : null;
                C12131x c12131x = abstractC12126s instanceof C12131x ? (C12131x) abstractC12126s : null;
                if (c12131x != null && (method = c12131x.f46066a) != null) {
                    return new C6918k(method);
                }
                throw new C0875c0("Incorrect resolution sequence for Java method " + interfaceC9227uMo16224a);
            }
            if (!(interfaceC9227uMo16224a instanceof C5191b)) {
                AbstractC10447m abstractC10447m = (AbstractC10447m) interfaceC9227uMo16224a;
                if ((abstractC10447m.getName().equals(AbstractC8047q.f34090c) && AbstractC12149p.m21627n(interfaceC9227uMo16224a)) || ((abstractC10447m.getName().equals(AbstractC8047q.f34088a) && AbstractC12149p.m21627n(interfaceC9227uMo16224a)) || (AbstractC6405j.m14274b(abstractC10447m.getName(), C8705a.f36533e) && interfaceC9227uMo16224a.mo16231Q().isEmpty()))) {
                    return m15072a(interfaceC9227uMo16224a);
                }
                throw new C0875c0("Unknown origin of " + interfaceC9227uMo16224a + " (" + interfaceC9227uMo16224a.getClass() + ')');
            }
            InterfaceC9216o0 interfaceC9216o0Mo13478o2 = ((C5191b) interfaceC9227uMo16224a).mo13478o();
            C11528f c11528f2 = interfaceC9216o0Mo13478o2 instanceof C11528f ? (C11528f) interfaceC9216o0Mo13478o2 : null;
            Object obj = c11528f2 != null ? c11528f2.f44563a : null;
            if (obj instanceof C12125r) {
                return new C6914j(((C12125r) obj).f46062a);
            }
            if (obj instanceof C12122o) {
                Class cls = ((C12122o) obj).f46058a;
                if (cls.isAnnotation()) {
                    return new C6910i(cls);
                }
            }
            throw new C0875c0("Incorrect resolution sequence for Java constructor " + interfaceC9227uMo16224a + " (" + obj + ')');
        }
        InterfaceC6219l interfaceC6219l = (InterfaceC6219l) interfaceC9227uMo16224a;
        AbstractC10811a abstractC10811aMo14023A = interfaceC6219l.mo14023A();
        if (abstractC10811aMo14023A instanceof C8291b0) {
            C10823g c10823g = C9900h.f40568a;
            C9897e c9897eM19132c = C9900h.m19132c((C8291b0) abstractC10811aMo14023A, interfaceC6219l.mo14026S(), interfaceC6219l.mo14025M());
            if (c9897eM19132c != null) {
                return new C6925m(c9897eM19132c);
            }
        }
        if (abstractC10811aMo14023A instanceof C8321n) {
            C10823g c10823g2 = C9900h.f40568a;
            C9897e c9897eM19130a = C9900h.m19130a((C8321n) abstractC10811aMo14023A, interfaceC6219l.mo14026S(), interfaceC6219l.mo14025M());
            if (c9897eM19130a != null) {
                String name = c9897eM19130a.f40561b;
                String str = c9897eM19130a.f40562c;
                InterfaceC9209l interfaceC9209lMo14041j = possiblySubstitutedFunction.mo14041j();
                AbstractC6405j.m14277e(interfaceC9209lMo14041j, "getContainingDeclaration(...)");
                if (AbstractC12142i.m21586b(interfaceC9209lMo14041j)) {
                    return new C6925m(c9897eM19130a);
                }
                InterfaceC9209l interfaceC9209lMo14041j2 = possiblySubstitutedFunction.mo14041j();
                AbstractC6405j.m14277e(interfaceC9209lMo14041j2, "getContainingDeclaration(...)");
                if (!AbstractC12142i.m21587c(interfaceC9209lMo14041j2)) {
                    return new C6922l(c9897eM19130a);
                }
                InterfaceC9207k interfaceC9207k = (InterfaceC9207k) possiblySubstitutedFunction;
                if (interfaceC9207k.mo18463x()) {
                    if (!AbstractC6405j.m14274b(name, "constructor-impl") || !AbstractC12172v.m21686g(str, ")V", false)) {
                        throw new IllegalArgumentException(("Invalid signature: " + c9897eM19130a).toString());
                    }
                } else {
                    if (!AbstractC6405j.m14274b(name, "constructor-impl")) {
                        throw new IllegalArgumentException(("Invalid signature: " + c9897eM19130a).toString());
                    }
                    InterfaceC9196f interfaceC9196fMo18464y = interfaceC9207k.mo18464y();
                    AbstractC6405j.m14277e(interfaceC9196fMo18464y, "getConstructedClass(...)");
                    C10469b c10469bM2945f = AbstractC1226e.m2945f(interfaceC9196fMo18464y);
                    AbstractC6405j.m14275c(c10469bM2945f);
                    String strM19128b = AbstractC9894b.m19128b(c10469bM2945f.m19755b());
                    if (AbstractC12172v.m21686g(str, ")V", false)) {
                        String desc = AbstractC12165o.m21656K(str, "V") + strM19128b;
                        AbstractC6405j.m14278f(name, "name");
                        AbstractC6405j.m14278f(desc, "desc");
                        c9897eM19130a = new C9897e(name, desc);
                    } else if (!AbstractC12172v.m21686g(str, strM19128b, false)) {
                        throw new IllegalArgumentException(("Invalid signature: " + c9897eM19130a).toString());
                    }
                }
                return new C6925m(c9897eM19130a);
            }
        }
        return m15072a(interfaceC9227uMo16224a);
    }
}
