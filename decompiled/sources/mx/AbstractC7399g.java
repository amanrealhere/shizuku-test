package mx;

import bd.C1106b;
import com.arcsoft.libarccommon.utils.ArcCommonLog;
import com.samsung.android.ocr.AbstractC2834b;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.AbstractC6416u;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import p251jx.C6212e;
import p295lx.AbstractC6977b0;
import p295lx.AbstractC6978b1;
import p295lx.AbstractC6979c;
import p295lx.AbstractC7003n0;
import p295lx.AbstractC7007p0;
import p295lx.AbstractC7010r;
import p295lx.AbstractC7022x;
import p295lx.AbstractC7027z0;
import p295lx.C6985e0;
import p295lx.C6989g0;
import p295lx.C6993i0;
import p295lx.C6999l0;
import p295lx.C7000m;
import p295lx.C7020w;
import p295lx.C7021w0;
import p295lx.EnumC6981c1;
import p295lx.InterfaceC7001m0;
import p358ov.AbstractC8039i;
import p358ov.AbstractC8046p;
import p360ox.EnumC8060b;
import p360ox.EnumC8069k;
import p360ox.InterfaceC8061c;
import p360ox.InterfaceC8062d;
import p360ox.InterfaceC8063e;
import p360ox.InterfaceC8064f;
import p360ox.InterfaceC8065g;
import p360ox.InterfaceC8066h;
import p360ox.InterfaceC8067i;
import p432rv.C9229v;
import p432rv.EnumC9199g;
import p432rv.EnumC9237z;
import p432rv.InterfaceC9196f;
import p432rv.InterfaceC9203i;
import p432rv.InterfaceC9209l;
import p432rv.InterfaceC9224s0;
import p489uw.C10470c;
import p533ww.C11539k;
import p545x9.AbstractC11732g6;
import p545x9.AbstractC11762j0;
import p596yw.InterfaceC12894b;
import zw.C13204p;

/* JADX INFO: renamed from: mx.g */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC7399g {

    /* JADX INFO: renamed from: a */
    public static final C1106b f31019a = new C1106b("KotlinTypeRefiner", 5);

    /* JADX INFO: renamed from: A */
    public static boolean m15879A(InterfaceC8066h interfaceC8066h) {
        if (interfaceC8066h instanceof InterfaceC7001m0) {
            return AbstractC8039i.m17073H((InterfaceC7001m0) interfaceC8066h, AbstractC8046p.f34055a);
        }
        StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb2.append(interfaceC8066h);
        sb2.append(ArcCommonLog.TAG_COMMA);
        throw new IllegalArgumentException(AbstractC2834b.m8498o(AbstractC6416u.f28156a, interfaceC8066h.getClass(), sb2).toString());
    }

    /* JADX INFO: renamed from: B */
    public static boolean m15880B(InterfaceC8066h receiver) {
        AbstractC6405j.m14278f(receiver, "$receiver");
        if (receiver instanceof InterfaceC7001m0) {
            return ((InterfaceC7001m0) receiver).mo13435f() instanceof InterfaceC9196f;
        }
        StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb2.append(receiver);
        sb2.append(ArcCommonLog.TAG_COMMA);
        throw new IllegalArgumentException(AbstractC2834b.m8498o(AbstractC6416u.f28156a, receiver.getClass(), sb2).toString());
    }

    /* JADX INFO: renamed from: C */
    public static boolean m15881C(InterfaceC8066h interfaceC8066h) {
        if (interfaceC8066h instanceof InterfaceC7001m0) {
            InterfaceC9203i interfaceC9203iMo13435f = ((InterfaceC7001m0) interfaceC8066h).mo13435f();
            InterfaceC9196f interfaceC9196f = interfaceC9203iMo13435f instanceof InterfaceC9196f ? (InterfaceC9196f) interfaceC9203iMo13435f : null;
            return (interfaceC9196f == null || interfaceC9196f.mo13445g() != EnumC9237z.FINAL || interfaceC9196f.mo13444f() == EnumC9199g.ENUM_CLASS || interfaceC9196f.mo13444f() == EnumC9199g.ENUM_ENTRY || interfaceC9196f.mo13444f() == EnumC9199g.ANNOTATION_CLASS) ? false : true;
        }
        StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb2.append(interfaceC8066h);
        sb2.append(ArcCommonLog.TAG_COMMA);
        throw new IllegalArgumentException(AbstractC2834b.m8498o(AbstractC6416u.f28156a, interfaceC8066h.getClass(), sb2).toString());
    }

    /* JADX INFO: renamed from: D */
    public static boolean m15882D(InterfaceC8066h interfaceC8066h) {
        if (interfaceC8066h instanceof InterfaceC7001m0) {
            return ((InterfaceC7001m0) interfaceC8066h).mo13436h();
        }
        StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb2.append(interfaceC8066h);
        sb2.append(ArcCommonLog.TAG_COMMA);
        throw new IllegalArgumentException(AbstractC2834b.m8498o(AbstractC6416u.f28156a, interfaceC8066h.getClass(), sb2).toString());
    }

    /* JADX INFO: renamed from: E */
    public static boolean m15883E(InterfaceC8062d receiver) {
        AbstractC6405j.m14278f(receiver, "$receiver");
        if (receiver instanceof AbstractC7022x) {
            return AbstractC6979c.m15149k((AbstractC7022x) receiver);
        }
        StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb2.append(receiver);
        sb2.append(ArcCommonLog.TAG_COMMA);
        throw new IllegalArgumentException(AbstractC2834b.m8498o(AbstractC6416u.f28156a, receiver.getClass(), sb2).toString());
    }

    /* JADX INFO: renamed from: F */
    public static boolean m15884F(InterfaceC8066h receiver) {
        AbstractC6405j.m14278f(receiver, "$receiver");
        if (receiver instanceof InterfaceC7001m0) {
            InterfaceC9203i interfaceC9203iMo13435f = ((InterfaceC7001m0) receiver).mo13435f();
            InterfaceC9196f interfaceC9196f = interfaceC9203iMo13435f instanceof InterfaceC9196f ? (InterfaceC9196f) interfaceC9203iMo13435f : null;
            return (interfaceC9196f != null ? interfaceC9196f.mo13450r0() : null) instanceof C9229v;
        }
        StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb2.append(receiver);
        sb2.append(ArcCommonLog.TAG_COMMA);
        throw new IllegalArgumentException(AbstractC2834b.m8498o(AbstractC6416u.f28156a, receiver.getClass(), sb2).toString());
    }

    /* JADX INFO: renamed from: G */
    public static boolean m15885G(InterfaceC8066h receiver) {
        AbstractC6405j.m14278f(receiver, "$receiver");
        if (receiver instanceof InterfaceC7001m0) {
            return receiver instanceof C13204p;
        }
        StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb2.append(receiver);
        sb2.append(ArcCommonLog.TAG_COMMA);
        throw new IllegalArgumentException(AbstractC2834b.m8498o(AbstractC6416u.f28156a, receiver.getClass(), sb2).toString());
    }

    /* JADX INFO: renamed from: H */
    public static boolean m15886H(InterfaceC8066h receiver) {
        AbstractC6405j.m14278f(receiver, "$receiver");
        if (receiver instanceof InterfaceC7001m0) {
            return receiver instanceof C7020w;
        }
        StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb2.append(receiver);
        sb2.append(ArcCommonLog.TAG_COMMA);
        throw new IllegalArgumentException(AbstractC2834b.m8498o(AbstractC6416u.f28156a, receiver.getClass(), sb2).toString());
    }

    /* JADX INFO: renamed from: I */
    public static boolean m15887I(InterfaceC8062d receiver) {
        AbstractC6405j.m14278f(receiver, "$receiver");
        return (receiver instanceof AbstractC6977b0) && ((AbstractC6977b0) receiver).mo15124k0();
    }

    /* JADX INFO: renamed from: J */
    public static boolean m15888J(InterfaceC8066h receiver) {
        AbstractC6405j.m14278f(receiver, "$receiver");
        if (receiver instanceof InterfaceC7001m0) {
            return AbstractC8039i.m17073H((InterfaceC7001m0) receiver, AbstractC8046p.f34057b);
        }
        StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb2.append(receiver);
        sb2.append(ArcCommonLog.TAG_COMMA);
        throw new IllegalArgumentException(AbstractC2834b.m8498o(AbstractC6416u.f28156a, receiver.getClass(), sb2).toString());
    }

    /* JADX INFO: renamed from: K */
    public static boolean m15889K(InterfaceC8062d receiver) {
        AbstractC6405j.m14278f(receiver, "$receiver");
        if (receiver instanceof AbstractC7022x) {
            return AbstractC7027z0.m15230e((AbstractC7022x) receiver);
        }
        StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb2.append(receiver);
        sb2.append(ArcCommonLog.TAG_COMMA);
        throw new IllegalArgumentException(AbstractC2834b.m8498o(AbstractC6416u.f28156a, receiver.getClass(), sb2).toString());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: L */
    public static boolean m15890L(InterfaceC8064f interfaceC8064f) {
        if (interfaceC8064f instanceof AbstractC7022x) {
            return AbstractC8039i.m17071F((AbstractC7022x) interfaceC8064f);
        }
        StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb2.append(interfaceC8064f);
        sb2.append(ArcCommonLog.TAG_COMMA);
        throw new IllegalArgumentException(AbstractC2834b.m8498o(AbstractC6416u.f28156a, interfaceC8064f.getClass(), sb2).toString());
    }

    /* JADX INFO: renamed from: M */
    public static boolean m15891M(InterfaceC8061c interfaceC8061c) {
        if (interfaceC8061c instanceof C7400h) {
            return ((C7400h) interfaceC8061c).f31025s;
        }
        StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb2.append(interfaceC8061c);
        sb2.append(ArcCommonLog.TAG_COMMA);
        throw new IllegalArgumentException(AbstractC2834b.m8498o(AbstractC6416u.f28156a, interfaceC8061c.getClass(), sb2).toString());
    }

    /* JADX INFO: renamed from: N */
    public static boolean m15892N(AbstractC7007p0 receiver) {
        AbstractC6405j.m14278f(receiver, "$receiver");
        if (receiver instanceof AbstractC7007p0) {
            return receiver.mo15191c();
        }
        StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb2.append(receiver);
        sb2.append(ArcCommonLog.TAG_COMMA);
        throw new IllegalArgumentException(AbstractC2834b.m8498o(AbstractC6416u.f28156a, receiver.getClass(), sb2).toString());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: O */
    public static void m15893O(InterfaceC8063e receiver) {
        AbstractC6405j.m14278f(receiver, "$receiver");
        if (receiver instanceof AbstractC6977b0) {
            return;
        }
        StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb2.append(receiver);
        sb2.append(ArcCommonLog.TAG_COMMA);
        throw new IllegalArgumentException(AbstractC2834b.m8498o(AbstractC6416u.f28156a, receiver.getClass(), sb2).toString());
    }

    /* JADX INFO: renamed from: P */
    public static void m15894P(InterfaceC8063e interfaceC8063e) {
        if (interfaceC8063e instanceof AbstractC6977b0) {
            return;
        }
        StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb2.append(interfaceC8063e);
        sb2.append(ArcCommonLog.TAG_COMMA);
        throw new IllegalArgumentException(AbstractC2834b.m8498o(AbstractC6416u.f28156a, interfaceC8063e.getClass(), sb2).toString());
    }

    /* JADX INFO: renamed from: Q */
    public static AbstractC6977b0 m15895Q(AbstractC7010r abstractC7010r) {
        if (abstractC7010r instanceof AbstractC7010r) {
            return abstractC7010r.f30101b;
        }
        StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb2.append(abstractC7010r);
        sb2.append(ArcCommonLog.TAG_COMMA);
        throw new IllegalArgumentException(AbstractC2834b.m8498o(AbstractC6416u.f28156a, abstractC7010r.getClass(), sb2).toString());
    }

    /* JADX INFO: renamed from: R */
    public static AbstractC6978b1 m15896R(InterfaceC8061c interfaceC8061c) {
        if (interfaceC8061c instanceof C7400h) {
            return ((C7400h) interfaceC8061c).f31022d;
        }
        StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb2.append(interfaceC8061c);
        sb2.append(ArcCommonLog.TAG_COMMA);
        throw new IllegalArgumentException(AbstractC2834b.m8498o(AbstractC6416u.f28156a, interfaceC8061c.getClass(), sb2).toString());
    }

    /* JADX INFO: renamed from: S */
    public static AbstractC6978b1 m15897S(InterfaceC8062d interfaceC8062d) {
        if (interfaceC8062d instanceof AbstractC6978b1) {
            return AbstractC6979c.m15152n((AbstractC6978b1) interfaceC8062d);
        }
        StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb2.append(interfaceC8062d);
        sb2.append(ArcCommonLog.TAG_COMMA);
        throw new IllegalArgumentException(AbstractC2834b.m8498o(AbstractC6416u.f28156a, interfaceC8062d.getClass(), sb2).toString());
    }

    /* JADX INFO: renamed from: T */
    public static int m15898T(InterfaceC8066h receiver) {
        AbstractC6405j.m14278f(receiver, "$receiver");
        if (receiver instanceof InterfaceC7001m0) {
            return ((InterfaceC7001m0) receiver).getParameters().size();
        }
        StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb2.append(receiver);
        sb2.append(ArcCommonLog.TAG_COMMA);
        throw new IllegalArgumentException(AbstractC2834b.m8498o(AbstractC6416u.f28156a, receiver.getClass(), sb2).toString());
    }

    /* JADX INFO: renamed from: U */
    public static Collection m15899U(InterfaceC7394b interfaceC7394b, InterfaceC8063e interfaceC8063e) {
        InterfaceC7001m0 interfaceC7001m0Mo15861o0 = interfaceC7394b.mo15861o0(interfaceC8063e);
        if (interfaceC7001m0Mo15861o0 instanceof C13204p) {
            return ((C13204p) interfaceC7001m0Mo15861o0).f48436a;
        }
        StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb2.append(interfaceC8063e);
        sb2.append(ArcCommonLog.TAG_COMMA);
        throw new IllegalArgumentException(AbstractC2834b.m8498o(AbstractC6416u.f28156a, interfaceC8063e.getClass(), sb2).toString());
    }

    /* JADX INFO: renamed from: V */
    public static AbstractC7007p0 m15900V(InterfaceC12894b receiver) {
        AbstractC6405j.m14278f(receiver, "$receiver");
        if (receiver instanceof C7401i) {
            return ((C7401i) receiver).f31026a;
        }
        StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb2.append(receiver);
        sb2.append(ArcCommonLog.TAG_COMMA);
        throw new IllegalArgumentException(AbstractC2834b.m8498o(AbstractC6416u.f28156a, receiver.getClass(), sb2).toString());
    }

    /* JADX INFO: renamed from: W */
    public static AbstractC7022x m15901W(InterfaceC8067i receiver, InterfaceC8062d type) {
        AbstractC6405j.m14278f(receiver, "$receiver");
        AbstractC6405j.m14278f(type, "type");
        if (!(type instanceof AbstractC6978b1)) {
            StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb2.append(type);
            sb2.append(ArcCommonLog.TAG_COMMA);
            throw new IllegalArgumentException(AbstractC2834b.m8498o(AbstractC6416u.f28156a, type.getClass(), sb2).toString());
        }
        if (receiver instanceof C7021w0) {
            return ((C7021w0) receiver).m15221g((AbstractC7022x) type, EnumC6981c1.INVARIANT);
        }
        StringBuilder sb3 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb3.append(receiver);
        sb3.append(ArcCommonLog.TAG_COMMA);
        throw new IllegalArgumentException(AbstractC2834b.m8498o(AbstractC6416u.f28156a, receiver.getClass(), sb3).toString());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: X */
    public static C7393a m15902X(InterfaceC7394b interfaceC7394b, InterfaceC8063e interfaceC8063e) {
        if (interfaceC8063e instanceof AbstractC6977b0) {
            AbstractC7022x abstractC7022x = (AbstractC7022x) interfaceC8063e;
            return new C7393a(interfaceC7394b, new C7021w0(AbstractC7003n0.f30094b.m15184g(abstractC7022x.mo15168i0(), abstractC7022x.mo15166R())));
        }
        StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb2.append(interfaceC8063e);
        sb2.append(ArcCommonLog.TAG_COMMA);
        throw new IllegalArgumentException(AbstractC2834b.m8498o(AbstractC6416u.f28156a, interfaceC8063e.getClass(), sb2).toString());
    }

    /* JADX INFO: renamed from: Y */
    public static Collection m15903Y(InterfaceC8066h receiver) {
        AbstractC6405j.m14278f(receiver, "$receiver");
        if (receiver instanceof InterfaceC7001m0) {
            Collection collectionMo15193g = ((InterfaceC7001m0) receiver).mo15193g();
            AbstractC6405j.m14277e(collectionMo15193g, "getSupertypes(...)");
            return collectionMo15193g;
        }
        StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb2.append(receiver);
        sb2.append(ArcCommonLog.TAG_COMMA);
        throw new IllegalArgumentException(AbstractC2834b.m8498o(AbstractC6416u.f28156a, receiver.getClass(), sb2).toString());
    }

    /* JADX INFO: renamed from: Z */
    public static InterfaceC7001m0 m15904Z(InterfaceC8063e receiver) {
        AbstractC6405j.m14278f(receiver, "$receiver");
        if (receiver instanceof AbstractC6977b0) {
            return ((AbstractC6977b0) receiver).mo15168i0();
        }
        StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb2.append(receiver);
        sb2.append(ArcCommonLog.TAG_COMMA);
        throw new IllegalArgumentException(AbstractC2834b.m8498o(AbstractC6416u.f28156a, receiver.getClass(), sb2).toString());
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m15905a(int i11) {
        Object[] objArr = new Object[3];
        switch (i11) {
            case 1:
            case 4:
                objArr[0] = "b";
                break;
            case 2:
            case 7:
                objArr[0] = "typeCheckingProcedure";
                break;
            case 3:
            default:
                objArr[0] = "a";
                break;
            case 5:
            case 10:
                objArr[0] = "subtype";
                break;
            case 6:
            case 11:
                objArr[0] = "supertype";
                break;
            case 8:
                objArr[0] = "type";
                break;
            case 9:
                objArr[0] = "typeProjection";
                break;
        }
        objArr[1] = "kotlin/reflect/jvm/internal/impl/types/checker/TypeCheckerProcedureCallbacksImpl";
        switch (i11) {
            case 3:
            case 4:
                objArr[2] = "assertEqualTypeConstructors";
                break;
            case 5:
            case 6:
            case 7:
                objArr[2] = "assertSubtype";
                break;
            case 8:
            case 9:
                objArr[2] = "capture";
                break;
            case 10:
            case 11:
                objArr[2] = "noCorrespondingSupertype";
                break;
            default:
                objArr[2] = "assertEqualTypes";
                break;
        }
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
    }

    /* JADX INFO: renamed from: a0 */
    public static C7401i m15906a0(InterfaceC8061c interfaceC8061c) {
        if (interfaceC8061c instanceof C7400h) {
            return ((C7400h) interfaceC8061c).f31021c;
        }
        StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb2.append(interfaceC8061c);
        sb2.append(ArcCommonLog.TAG_COMMA);
        throw new IllegalArgumentException(AbstractC2834b.m8498o(AbstractC6416u.f28156a, interfaceC8061c.getClass(), sb2).toString());
    }

    /* JADX INFO: renamed from: b */
    public static boolean m15907b(InterfaceC8066h c11, InterfaceC8066h c12) {
        AbstractC6405j.m14278f(c11, "c1");
        AbstractC6405j.m14278f(c12, "c2");
        if (!(c11 instanceof InterfaceC7001m0)) {
            StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb2.append(c11);
            sb2.append(ArcCommonLog.TAG_COMMA);
            throw new IllegalArgumentException(AbstractC2834b.m8498o(AbstractC6416u.f28156a, c11.getClass(), sb2).toString());
        }
        if (c12 instanceof InterfaceC7001m0) {
            return c11.equals(c12);
        }
        StringBuilder sb3 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb3.append(c12);
        sb3.append(ArcCommonLog.TAG_COMMA);
        throw new IllegalArgumentException(AbstractC2834b.m8498o(AbstractC6416u.f28156a, c12.getClass(), sb3).toString());
    }

    /* JADX INFO: renamed from: b0 */
    public static AbstractC6977b0 m15908b0(AbstractC7010r abstractC7010r) {
        if (abstractC7010r instanceof AbstractC7010r) {
            return abstractC7010r.f30102c;
        }
        StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb2.append(abstractC7010r);
        sb2.append(ArcCommonLog.TAG_COMMA);
        throw new IllegalArgumentException(AbstractC2834b.m8498o(AbstractC6416u.f28156a, abstractC7010r.getClass(), sb2).toString());
    }

    /* JADX INFO: renamed from: c */
    public static int m15909c(InterfaceC8062d receiver) {
        AbstractC6405j.m14278f(receiver, "$receiver");
        if (receiver instanceof AbstractC7022x) {
            return ((AbstractC7022x) receiver).mo15166R().size();
        }
        StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb2.append(receiver);
        sb2.append(ArcCommonLog.TAG_COMMA);
        throw new IllegalArgumentException(AbstractC2834b.m8498o(AbstractC6416u.f28156a, receiver.getClass(), sb2).toString());
    }

    /* JADX INFO: renamed from: c0 */
    public static AbstractC6977b0 m15910c0(InterfaceC8063e receiver, boolean z9) {
        AbstractC6405j.m14278f(receiver, "$receiver");
        if (receiver instanceof AbstractC6977b0) {
            return ((AbstractC6977b0) receiver).mo14021u0(z9);
        }
        StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb2.append(receiver);
        sb2.append(ArcCommonLog.TAG_COMMA);
        throw new IllegalArgumentException(AbstractC2834b.m8498o(AbstractC6416u.f28156a, receiver.getClass(), sb2).toString());
    }

    /* JADX INFO: renamed from: d */
    public static InterfaceC8065g m15911d(InterfaceC8063e receiver) {
        AbstractC6405j.m14278f(receiver, "$receiver");
        if (receiver instanceof AbstractC6977b0) {
            return (InterfaceC8065g) receiver;
        }
        StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb2.append(receiver);
        sb2.append(ArcCommonLog.TAG_COMMA);
        throw new IllegalArgumentException(AbstractC2834b.m8498o(AbstractC6416u.f28156a, receiver.getClass(), sb2).toString());
    }

    /* JADX INFO: renamed from: d0 */
    public static InterfaceC8062d m15912d0(InterfaceC7394b interfaceC7394b, InterfaceC8062d interfaceC8062d) {
        if (interfaceC8062d instanceof InterfaceC8063e) {
            return interfaceC7394b.mo15839d0((InterfaceC8063e) interfaceC8062d);
        }
        if (!(interfaceC8062d instanceof AbstractC7010r)) {
            throw new IllegalStateException("sealed");
        }
        AbstractC7010r abstractC7010r = (AbstractC7010r) interfaceC8062d;
        return interfaceC7394b.mo15859n0(interfaceC7394b.mo15839d0(interfaceC7394b.mo15822O(abstractC7010r)), interfaceC7394b.mo15839d0(interfaceC7394b.mo15821N(abstractC7010r)));
    }

    /* JADX INFO: renamed from: e */
    public static InterfaceC8061c m15913e(InterfaceC7394b interfaceC7394b, InterfaceC8064f receiver) {
        AbstractC6405j.m14278f(receiver, "$receiver");
        if (receiver instanceof AbstractC6977b0) {
            if (receiver instanceof C6985e0) {
                return interfaceC7394b.mo15864q(((C6985e0) receiver).f30059b);
            }
            if (receiver instanceof C7400h) {
                return (C7400h) receiver;
            }
            return null;
        }
        StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb2.append(receiver);
        sb2.append(ArcCommonLog.TAG_COMMA);
        throw new IllegalArgumentException(AbstractC2834b.m8498o(AbstractC6416u.f28156a, receiver.getClass(), sb2).toString());
    }

    /* JADX INFO: renamed from: f */
    public static C7000m m15914f(InterfaceC8063e receiver) {
        AbstractC6405j.m14278f(receiver, "$receiver");
        if (receiver instanceof AbstractC6977b0) {
            if (receiver instanceof C7000m) {
                return (C7000m) receiver;
            }
            return null;
        }
        StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb2.append(receiver);
        sb2.append(ArcCommonLog.TAG_COMMA);
        throw new IllegalArgumentException(AbstractC2834b.m8498o(AbstractC6416u.f28156a, receiver.getClass(), sb2).toString());
    }

    /* JADX INFO: renamed from: g */
    public static AbstractC7010r m15915g(InterfaceC8062d receiver) {
        AbstractC6405j.m14278f(receiver, "$receiver");
        if (receiver instanceof AbstractC7022x) {
            AbstractC6978b1 abstractC6978b1Mo15131s0 = ((AbstractC7022x) receiver).mo15131s0();
            if (abstractC6978b1Mo15131s0 instanceof AbstractC7010r) {
                return (AbstractC7010r) abstractC6978b1Mo15131s0;
            }
            return null;
        }
        StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb2.append(receiver);
        sb2.append(ArcCommonLog.TAG_COMMA);
        throw new IllegalArgumentException(AbstractC2834b.m8498o(AbstractC6416u.f28156a, receiver.getClass(), sb2).toString());
    }

    /* JADX INFO: renamed from: h */
    public static AbstractC6977b0 m15916h(InterfaceC8062d receiver) {
        AbstractC6405j.m14278f(receiver, "$receiver");
        if (receiver instanceof AbstractC7022x) {
            AbstractC6978b1 abstractC6978b1Mo15131s0 = ((AbstractC7022x) receiver).mo15131s0();
            if (abstractC6978b1Mo15131s0 instanceof AbstractC6977b0) {
                return (AbstractC6977b0) abstractC6978b1Mo15131s0;
            }
            return null;
        }
        StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb2.append(receiver);
        sb2.append(ArcCommonLog.TAG_COMMA);
        throw new IllegalArgumentException(AbstractC2834b.m8498o(AbstractC6416u.f28156a, receiver.getClass(), sb2).toString());
    }

    /* JADX INFO: renamed from: i */
    public static C6989g0 m15917i(InterfaceC8062d interfaceC8062d) {
        if (interfaceC8062d instanceof AbstractC7022x) {
            return AbstractC11732g6.m21023a((AbstractC7022x) interfaceC8062d);
        }
        StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb2.append(interfaceC8062d);
        sb2.append(ArcCommonLog.TAG_COMMA);
        throw new IllegalArgumentException(AbstractC2834b.m8498o(AbstractC6416u.f28156a, interfaceC8062d.getClass(), sb2).toString());
    }

    /* JADX INFO: renamed from: j */
    public static AbstractC6977b0 m15918j(InterfaceC8063e interfaceC8063e, EnumC8060b status) {
        List listMo15166R;
        ArrayList arrayList;
        C7397e c7397e;
        EnumC8060b enumC8060b;
        AbstractC6405j.m14278f(status, "status");
        if (!(interfaceC8063e instanceof AbstractC6977b0)) {
            StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb2.append(interfaceC8063e);
            sb2.append(ArcCommonLog.TAG_COMMA);
            throw new IllegalArgumentException(AbstractC2834b.m8498o(AbstractC6416u.f28156a, interfaceC8063e.getClass(), sb2).toString());
        }
        AbstractC6977b0 abstractC6977b0 = (AbstractC6977b0) interfaceC8063e;
        C6212e c6212e = null;
        if (abstractC6977b0.mo15166R().size() == abstractC6977b0.mo15168i0().getParameters().size() && ((listMo15166R = abstractC6977b0.mo15166R()) == null || !listMo15166R.isEmpty())) {
            Iterator it = listMo15166R.iterator();
            while (it.hasNext()) {
                if (((AbstractC7007p0) it.next()).mo15189a() != EnumC6981c1.INVARIANT) {
                    List parameters = abstractC6977b0.mo15168i0().getParameters();
                    AbstractC6405j.m14277e(parameters, "getParameters(...)");
                    ArrayList<Pair> arrayListM15715C0 = AbstractC7332o.m15715C0(listMo15166R, parameters);
                    arrayList = new ArrayList(AbstractC7333p.m15774d(arrayListM15715C0, 10));
                    for (Pair pair : arrayListM15715C0) {
                        AbstractC7007p0 abstractC7007p0M21023a = (AbstractC7007p0) pair.f28131a;
                        InterfaceC9224s0 interfaceC9224s0 = (InterfaceC9224s0) pair.f28132b;
                        if (abstractC7007p0M21023a.mo15189a() == EnumC6981c1.INVARIANT) {
                            enumC8060b = status;
                        } else {
                            AbstractC6978b1 abstractC6978b1Mo15131s0 = (abstractC7007p0M21023a.mo15191c() || abstractC7007p0M21023a.mo15189a() != EnumC6981c1.IN_VARIANCE) ? null : abstractC7007p0M21023a.mo15190b().mo15131s0();
                            AbstractC6405j.m14275c(interfaceC9224s0);
                            enumC8060b = status;
                            abstractC7007p0M21023a = AbstractC11732g6.m21023a(new C7400h(enumC8060b, new C7401i(abstractC7007p0M21023a, c6212e, interfaceC9224s0, 6), abstractC6978b1Mo15131s0, (C6993i0) null, false, 56));
                        }
                        arrayList.add(abstractC7007p0M21023a);
                        status = enumC8060b;
                    }
                    C7021w0 c7021w0 = new C7021w0(AbstractC7003n0.f30094b.m15184g(abstractC6977b0.mo15168i0(), arrayList));
                    int size = listMo15166R.size();
                    for (int i11 = 0; i11 < size; i11++) {
                        AbstractC7007p0 abstractC7007p0 = (AbstractC7007p0) listMo15166R.get(i11);
                        AbstractC7007p0 abstractC7007p1 = (AbstractC7007p0) arrayList.get(i11);
                        if (abstractC7007p0.mo15189a() != EnumC6981c1.INVARIANT) {
                            List upperBounds = ((InterfaceC9224s0) abstractC6977b0.mo15168i0().getParameters().get(i11)).getUpperBounds();
                            AbstractC6405j.m14277e(upperBounds, "getUpperBounds(...)");
                            ArrayList arrayList2 = new ArrayList();
                            Iterator it2 = upperBounds.iterator();
                            while (true) {
                                boolean zHasNext = it2.hasNext();
                                c7397e = C7397e.f31017a;
                                if (!zHasNext) {
                                    break;
                                }
                                arrayList2.add(c7397e.m15878a(c7021w0.m15221g((AbstractC7022x) it2.next(), EnumC6981c1.INVARIANT).mo15131s0()));
                            }
                            if (!abstractC7007p0.mo15191c() && abstractC7007p0.mo15189a() == EnumC6981c1.OUT_VARIANCE) {
                                arrayList2.add(c7397e.m15878a(abstractC7007p0.mo15190b().mo15131s0()));
                            }
                            AbstractC7022x abstractC7022xMo15190b = abstractC7007p1.mo15190b();
                            AbstractC6405j.m14276d(abstractC7022xMo15190b, "null cannot be cast to non-null type org.jetbrains.kotlin.types.checker.NewCapturedType");
                            C7401i c7401i = ((C7400h) abstractC7022xMo15190b).f31021c;
                            c7401i.getClass();
                            c7401i.f31027b = new C6212e(2, arrayList2);
                        }
                    }
                }
            }
            arrayList = null;
        } else {
            arrayList = null;
        }
        if (arrayList != null) {
            return AbstractC6979c.m15159u(arrayList, abstractC6977b0.mo15167a0(), abstractC6977b0.mo15168i0(), abstractC6977b0.mo15124k0());
        }
        return null;
    }

    /* JADX INFO: renamed from: k */
    public static EnumC8060b m15919k(InterfaceC8061c interfaceC8061c) {
        if (interfaceC8061c instanceof C7400h) {
            return ((C7400h) interfaceC8061c).f31020b;
        }
        StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb2.append(interfaceC8061c);
        sb2.append(ArcCommonLog.TAG_COMMA);
        throw new IllegalArgumentException(AbstractC2834b.m8498o(AbstractC6416u.f28156a, interfaceC8061c.getClass(), sb2).toString());
    }

    /* JADX INFO: renamed from: l */
    public static C6999l0 m15920l(boolean z9, InterfaceC7394b interfaceC7394b, C7397e c7397e, int i11) {
        if ((i11 & 4) != 0) {
            interfaceC7394b = C7405m.f31036a;
        }
        InterfaceC7394b interfaceC7394b2 = interfaceC7394b;
        if ((i11 & 8) != 0) {
            c7397e = C7397e.f31017a;
        }
        return new C6999l0(z9, true, interfaceC7394b2, c7397e, C7398f.f31018a);
    }

    /* JADX INFO: renamed from: m */
    public static AbstractC6978b1 m15921m(InterfaceC7394b interfaceC7394b, InterfaceC8063e lowerBound, InterfaceC8063e upperBound) {
        AbstractC6405j.m14278f(lowerBound, "lowerBound");
        AbstractC6405j.m14278f(upperBound, "upperBound");
        if (!(lowerBound instanceof AbstractC6977b0)) {
            StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb2.append(interfaceC7394b);
            sb2.append(ArcCommonLog.TAG_COMMA);
            throw new IllegalArgumentException(AbstractC2834b.m8498o(AbstractC6416u.f28156a, interfaceC7394b.getClass(), sb2).toString());
        }
        if (upperBound instanceof AbstractC6977b0) {
            return AbstractC6979c.m15144f((AbstractC6977b0) lowerBound, (AbstractC6977b0) upperBound);
        }
        StringBuilder sb3 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb3.append(interfaceC7394b);
        sb3.append(ArcCommonLog.TAG_COMMA);
        throw new IllegalArgumentException(AbstractC2834b.m8498o(AbstractC6416u.f28156a, interfaceC7394b.getClass(), sb3).toString());
    }

    /* JADX INFO: renamed from: n */
    public static final String m15922n(InterfaceC7001m0 interfaceC7001m0) {
        StringBuilder sb2 = new StringBuilder();
        m15923o(sb2, "type: " + interfaceC7001m0);
        m15923o(sb2, "hashCode: " + interfaceC7001m0.hashCode());
        m15923o(sb2, "javaClass: " + interfaceC7001m0.getClass().getCanonicalName());
        for (InterfaceC9209l interfaceC9209lMo13435f = interfaceC7001m0.mo13435f(); interfaceC9209lMo13435f != null; interfaceC9209lMo13435f = interfaceC9209lMo13435f.mo14041j()) {
            m15923o(sb2, "fqName: " + C11539k.f44595c.m20797w(interfaceC9209lMo13435f));
            m15923o(sb2, "javaClass: " + interfaceC9209lMo13435f.getClass().getCanonicalName());
        }
        return sb2.toString();
    }

    /* JADX INFO: renamed from: o */
    public static final void m15923o(StringBuilder sb2, String str) {
        AbstractC6405j.m14278f(str, "<this>");
        sb2.append(str);
        sb2.append('\n');
    }

    /* JADX INFO: renamed from: p */
    public static AbstractC7007p0 m15924p(InterfaceC8062d receiver, int i11) {
        AbstractC6405j.m14278f(receiver, "$receiver");
        if (receiver instanceof AbstractC7022x) {
            return (AbstractC7007p0) ((AbstractC7022x) receiver).mo15166R().get(i11);
        }
        StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb2.append(receiver);
        sb2.append(ArcCommonLog.TAG_COMMA);
        throw new IllegalArgumentException(AbstractC2834b.m8498o(AbstractC6416u.f28156a, receiver.getClass(), sb2).toString());
    }

    /* JADX INFO: renamed from: q */
    public static List m15925q(InterfaceC8062d receiver) {
        AbstractC6405j.m14278f(receiver, "$receiver");
        if (receiver instanceof AbstractC7022x) {
            return ((AbstractC7022x) receiver).mo15166R();
        }
        StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb2.append(receiver);
        sb2.append(ArcCommonLog.TAG_COMMA);
        throw new IllegalArgumentException(AbstractC2834b.m8498o(AbstractC6416u.f28156a, receiver.getClass(), sb2).toString());
    }

    /* JADX INFO: renamed from: r */
    public static InterfaceC9224s0 m15926r(InterfaceC8066h receiver, int i11) {
        AbstractC6405j.m14278f(receiver, "$receiver");
        if (receiver instanceof InterfaceC7001m0) {
            Object obj = ((InterfaceC7001m0) receiver).getParameters().get(i11);
            AbstractC6405j.m14277e(obj, "get(...)");
            return (InterfaceC9224s0) obj;
        }
        StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb2.append(receiver);
        sb2.append(ArcCommonLog.TAG_COMMA);
        throw new IllegalArgumentException(AbstractC2834b.m8498o(AbstractC6416u.f28156a, receiver.getClass(), sb2).toString());
    }

    /* JADX INFO: renamed from: s */
    public static List m15927s(InterfaceC8066h receiver) {
        AbstractC6405j.m14278f(receiver, "$receiver");
        if (receiver instanceof InterfaceC7001m0) {
            List parameters = ((InterfaceC7001m0) receiver).getParameters();
            AbstractC6405j.m14277e(parameters, "getParameters(...)");
            return parameters;
        }
        StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb2.append(receiver);
        sb2.append(ArcCommonLog.TAG_COMMA);
        throw new IllegalArgumentException(AbstractC2834b.m8498o(AbstractC6416u.f28156a, receiver.getClass(), sb2).toString());
    }

    /* JADX INFO: renamed from: t */
    public static AbstractC6978b1 m15928t(InterfaceC7394b interfaceC7394b, AbstractC7007p0 receiver) {
        AbstractC6405j.m14278f(receiver, "$receiver");
        if (interfaceC7394b.mo15852k(receiver)) {
            return null;
        }
        if (receiver instanceof AbstractC7007p0) {
            return receiver.mo15190b().mo15131s0();
        }
        StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb2.append(receiver);
        sb2.append(ArcCommonLog.TAG_COMMA);
        throw new IllegalArgumentException(AbstractC2834b.m8498o(AbstractC6416u.f28156a, receiver.getClass(), sb2).toString());
    }

    /* JADX INFO: renamed from: u */
    public static InterfaceC9224s0 m15929u(InterfaceC8066h receiver) {
        AbstractC6405j.m14278f(receiver, "$receiver");
        if (receiver instanceof InterfaceC7001m0) {
            InterfaceC9203i interfaceC9203iMo13435f = ((InterfaceC7001m0) receiver).mo13435f();
            if (interfaceC9203iMo13435f instanceof InterfaceC9224s0) {
                return (InterfaceC9224s0) interfaceC9203iMo13435f;
            }
            return null;
        }
        StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb2.append(receiver);
        sb2.append(ArcCommonLog.TAG_COMMA);
        throw new IllegalArgumentException(AbstractC2834b.m8498o(AbstractC6416u.f28156a, receiver.getClass(), sb2).toString());
    }

    /* JADX INFO: renamed from: v */
    public static EnumC8069k m15930v(AbstractC7007p0 receiver) {
        AbstractC6405j.m14278f(receiver, "$receiver");
        if (receiver instanceof AbstractC7007p0) {
            EnumC6981c1 enumC6981c1Mo15189a = receiver.mo15189a();
            AbstractC6405j.m14277e(enumC6981c1Mo15189a, "getProjectionKind(...)");
            return AbstractC11762j0.m21078a(enumC6981c1Mo15189a);
        }
        StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb2.append(receiver);
        sb2.append(ArcCommonLog.TAG_COMMA);
        throw new IllegalArgumentException(AbstractC2834b.m8498o(AbstractC6416u.f28156a, receiver.getClass(), sb2).toString());
    }

    /* JADX INFO: renamed from: w */
    public static EnumC8069k m15931w(InterfaceC9224s0 receiver) {
        AbstractC6405j.m14278f(receiver, "$receiver");
        EnumC6981c1 enumC6981c1Mo18457G = receiver.mo18457G();
        AbstractC6405j.m14277e(enumC6981c1Mo18457G, "getVariance(...)");
        return AbstractC11762j0.m21078a(enumC6981c1Mo18457G);
    }

    /* JADX INFO: renamed from: x */
    public static boolean m15932x(InterfaceC8062d receiver, C10470c fqName) {
        AbstractC6405j.m14278f(receiver, "$receiver");
        AbstractC6405j.m14278f(fqName, "fqName");
        if (receiver instanceof AbstractC7022x) {
            return ((AbstractC7022x) receiver).getAnnotations().mo13018n(fqName);
        }
        StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb2.append(receiver);
        sb2.append(ArcCommonLog.TAG_COMMA);
        throw new IllegalArgumentException(AbstractC2834b.m8498o(AbstractC6416u.f28156a, receiver.getClass(), sb2).toString());
    }

    /* JADX INFO: renamed from: y */
    public static boolean m15933y(InterfaceC9224s0 interfaceC9224s0, InterfaceC8066h interfaceC8066h) {
        if (interfaceC8066h == null ? true : interfaceC8066h instanceof InterfaceC7001m0) {
            return AbstractC11732g6.m21029g(interfaceC9224s0, (InterfaceC7001m0) interfaceC8066h, null);
        }
        StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb2.append(interfaceC9224s0);
        sb2.append(ArcCommonLog.TAG_COMMA);
        throw new IllegalArgumentException(AbstractC2834b.m8498o(AbstractC6416u.f28156a, interfaceC9224s0.getClass(), sb2).toString());
    }

    /* JADX INFO: renamed from: z */
    public static boolean m15934z(InterfaceC8063e a11, InterfaceC8063e b9) {
        AbstractC6405j.m14278f(a11, "a");
        AbstractC6405j.m14278f(b9, "b");
        if (!(a11 instanceof AbstractC6977b0)) {
            StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb2.append(a11);
            sb2.append(ArcCommonLog.TAG_COMMA);
            throw new IllegalArgumentException(AbstractC2834b.m8498o(AbstractC6416u.f28156a, a11.getClass(), sb2).toString());
        }
        if (b9 instanceof AbstractC6977b0) {
            return ((AbstractC6977b0) a11).mo15166R() == ((AbstractC6977b0) b9).mo15166R();
        }
        StringBuilder sb3 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb3.append(b9);
        sb3.append(ArcCommonLog.TAG_COMMA);
        throw new IllegalArgumentException(AbstractC2834b.m8498o(AbstractC6416u.f28156a, b9.getClass(), sb3).toString());
    }
}
