package p522w9;

import com.samsung.android.ocr.AbstractC2834b;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.reflect.KClass;
import lv.AbstractC6878a;
import lv.AbstractC6949u;
import lv.C6880a1;
import lv.C6886c;
import lv.C6889c2;
import lv.C6891d0;
import lv.C6901f2;
import lv.C6948t1;
import lv.C6960x1;
import lv.C6966z1;
import mu.AbstractC7332o;
import p224iv.C5860x;
import p224iv.EnumC5849m;
import p224iv.InterfaceC5834c;
import p224iv.InterfaceC5836d;
import p224iv.InterfaceC5850n;
import p224iv.InterfaceC5857u;
import p224iv.InterfaceC5858v;
import p295lx.AbstractC6977b0;
import p295lx.AbstractC6978b1;
import p295lx.AbstractC7010r;
import p295lx.AbstractC7022x;
import p295lx.C6973a;
import p295lx.C7000m;
import p358ov.AbstractC8039i;
import p358ov.AbstractC8046p;
import p358ov.AbstractC8047q;
import p378pv.C8280h;
import p406qv.C8708d;
import p432rv.InterfaceC9196f;
import p432rv.InterfaceC9203i;
import p489uw.C10470c;
import p489uw.C10471d;
import p489uw.C10473f;
import p533ww.C11532d;
import p545x9.AbstractC11738h0;
import p565xw.AbstractC12138e;
import p566xx.AbstractC12172v;
import p578y9.AbstractC12577pc;
import p578y9.AbstractC12670uf;

/* JADX INFO: renamed from: w9.xe */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC11395xe {
    /* JADX INFO: renamed from: a */
    public static void m20662a(StringBuilder sb2, InterfaceC5834c interfaceC5834c) {
        List parameters = interfaceC5834c.getParameters();
        ArrayList arrayList = new ArrayList();
        for (Object obj : parameters) {
            if (((C6880a1) ((InterfaceC5850n) obj)).f29869c == EnumC5849m.CONTEXT) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        AbstractC7332o.m15726N(arrayList, sb2, null, "context(", ") ", C6886c.f29879Q, 50);
    }

    /* JADX INFO: renamed from: b */
    public static void m20663b(StringBuilder sb2, InterfaceC5834c interfaceC5834c) {
        Object objInvoke = ((AbstractC6949u) interfaceC5834c).f29996b.invoke();
        AbstractC6405j.m14277e(objInvoke, "invoke(...)");
        ArrayList arrayList = new ArrayList();
        for (Object obj : (List) objInvoke) {
            EnumC5849m enumC5849m = ((C6880a1) ((InterfaceC5850n) obj)).f29869c;
            if (enumC5849m == EnumC5849m.INSTANCE || enumC5849m == EnumC5849m.EXTENSION_RECEIVER) {
                arrayList.add(obj);
            }
        }
        InterfaceC5850n interfaceC5850n = (InterfaceC5850n) AbstractC7332o.m15723K(0, arrayList);
        if (interfaceC5850n != null) {
            sb2.append(m20665d(((C6880a1) interfaceC5850n).m15054g()));
            sb2.append(".");
        }
        InterfaceC5850n interfaceC5850n2 = (InterfaceC5850n) AbstractC7332o.m15723K(1, arrayList);
        if (interfaceC5850n2 != null) {
            sb2.append("(");
            sb2.append(m20665d(((C6880a1) interfaceC5850n2).m15054g()));
            sb2.append(".");
            sb2.append(")");
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m20664c(StringBuilder sb2, KClass kClass, C10471d c10471d, List list, boolean z9) throws IOException {
        if (kClass.getTypeParameters().size() >= list.size() || AbstractC12670uf.m22192b(kClass).getDeclaringClass() == null) {
            sb2.append(AbstractC12577pc.m22095c(C10471d.m19762f(c10471d)));
        } else {
            Class<?> declaringClass = AbstractC12670uf.m22192b(kClass).getDeclaringClass();
            AbstractC6405j.m14277e(declaringClass, "getDeclaringClass(...)");
            m20664c(sb2, AbstractC12670uf.m22195e(declaringClass), c10471d.m19767e(), AbstractC7332o.m15714C(list, kClass.getTypeParameters().size()), false);
            sb2.append(".");
            sb2.append(AbstractC12577pc.m22093a(c10471d.m19768g()));
        }
        m20666e(sb2, AbstractC7332o.m15755q0(list, kClass.getTypeParameters().size()), z9);
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0243  */
    /* JADX WARN: Code duplicated, block: B:70:0x0184  */
    /* JADX WARN: Code duplicated, block: B:71:0x0186  */
    /* JADX WARN: Code duplicated, block: B:93:0x0230  */
    /* JADX WARN: Code duplicated, block: B:94:0x0233  */
    /* JADX WARN: Code duplicated, block: B:96:0x0236  */
    /* JADX WARN: Code duplicated, block: B:97:0x0239  */
    /* JADX WARN: Code duplicated, block: B:99:0x023c  */
    /* JADX INFO: renamed from: d */
    public static String m20665d(InterfaceC5857u type) throws IOException {
        StringBuilder sb2;
        AbstractC6978b1 abstractC6978b1Mo15131s0;
        C6973a c6973a;
        AbstractC6977b0 abstractC6977b0;
        AbstractC6405j.m14278f(type, "type");
        C6960x1 c6960x1 = (C6960x1) ((AbstractC6878a) type);
        C6889c2 c6889c2 = c6960x1.f30031c;
        AbstractC7022x abstractC7022x = c6960x1.f30029a;
        AbstractC6978b1 abstractC6978b1Mo15131s1 = abstractC7022x.mo15131s0();
        C6960x1 c6960x2 = abstractC6978b1Mo15131s1 instanceof AbstractC7010r ? new C6960x1(((AbstractC7010r) abstractC6978b1Mo15131s1).f30101b, null) : null;
        AbstractC6978b1 abstractC6978b1Mo15131s2 = abstractC7022x.mo15131s0();
        C6960x1 c6960x3 = abstractC6978b1Mo15131s2 instanceof AbstractC7010r ? new C6960x1(((AbstractC7010r) abstractC6978b1Mo15131s2).f30102c, null) : null;
        if (c6960x2 != null && c6960x3 != null) {
            String strM20665d = m20665d(c6960x2);
            String strM20665d2 = m20665d(c6960x3);
            if (AbstractC6405j.m14274b(strM20665d, AbstractC12172v.m21691l(strM20665d2, "?", "", false))) {
                return AbstractC12172v.m21691l(strM20665d2, "?", "!", false);
            }
            if (AbstractC12172v.m21686g(strM20665d2, "?", false)) {
                if (AbstractC6405j.m14274b(strM20665d + '?', strM20665d2)) {
                    return strM20665d + '!';
                }
            }
            if (AbstractC6405j.m14274b("(" + strM20665d + ")?", strM20665d2)) {
                return AbstractC2834b.m8493j("(", strM20665d, ")!");
            }
            String strM22094b = AbstractC12577pc.m22094b(strM20665d, strM20665d2, new C6901f2(strM20665d, 0), new C6901f2(strM20665d, 1), C11532d.f44582i2);
            if (strM22094b != null) {
                return strM22094b;
            }
            return "(" + strM20665d + ".." + strM20665d2 + ')';
        }
        StringBuilder sb3 = new StringBuilder();
        AbstractC6405j.m14278f(abstractC7022x, "<this>");
        AbstractC6978b1 abstractC6978b1Mo15131s3 = abstractC7022x.mo15131s0();
        C6973a c6973a2 = abstractC6978b1Mo15131s3 instanceof C6973a ? (C6973a) abstractC6978b1Mo15131s3 : null;
        AbstractC6977b0 abstractC6977b1 = c6973a2 != null ? c6973a2.f30048c : null;
        C6960x1 c6960x4 = abstractC6977b1 != null ? new C6960x1(abstractC6977b1, c6889c2, true) : null;
        if (c6960x4 != null) {
            sb3.append(c6960x4);
            sb3.append(" /* = ");
        }
        InterfaceC5836d interfaceC5836dMo13406e = type.mo13406e();
        if (!(interfaceC5836dMo13406e instanceof InterfaceC5858v)) {
            if (interfaceC5836dMo13406e instanceof KClass) {
                KClass kClass = (KClass) interfaceC5836dMo13406e;
                C10473f c10473f = AbstractC8039i.f34015e;
                C10471d c10471d = AbstractC8046p.f34057b;
                if (!AbstractC8039i.m17066A(abstractC7022x, c10471d)) {
                    String strMo14266i = kClass.mo14266i();
                    if (strMo14266i != null) {
                        C10471d c10471d2 = new C10471d(strMo14266i);
                        InterfaceC9203i interfaceC9203iMo13435f = abstractC7022x.mo15168i0().mo13435f();
                        InterfaceC9196f interfaceC9196f = interfaceC9203iMo13435f instanceof InterfaceC9196f ? (InterfaceC9196f) interfaceC9203iMo13435f : null;
                        if (interfaceC9196f != null) {
                            String str = C8708d.f36538a;
                            if (C8708d.f36547j.containsKey(AbstractC12138e.m21572g(interfaceC9196f))) {
                                String str2 = C8708d.f36538a;
                                C10470c c10470c = (C10470c) C8708d.f36548k.get(c10471d2);
                                if (c10470c != null) {
                                    c10471d = c10470c.f41884a;
                                } else {
                                    c10471d = null;
                                }
                            } else {
                                c10471d = c10471d2;
                            }
                        } else {
                            c10471d = c10471d2;
                        }
                    } else {
                        c10471d = null;
                    }
                }
                if (c10471d == null) {
                    c10471d = new C10471d(((C6891d0) kClass).f29900b.getName());
                }
                if (c10471d.m19769h(AbstractC8047q.f34098k) && AbstractC6405j.m14274b(AbstractC11738h0.m21043e(c10471d), C8280h.f34857c) && !type.mo13405d().contains(C5860x.f26362c)) {
                    if (type.mo13404a()) {
                        sb3.append("(");
                    }
                    AbstractC7332o.m15726N(AbstractC7332o.m15716D(type.mo13405d()), sb3, null, "(", ") -> ", null, 114);
                    sb3.append(AbstractC7332o.m15729Q(type.mo13405d()));
                    if (type.mo13404a()) {
                        sb3.append(")?");
                    }
                } else {
                    m20664c(sb3, kClass, c10471d, type.mo13405d(), type.mo13404a());
                }
            } else if (interfaceC5836dMo13406e instanceof C6948t1) {
                C10471d c10471d3 = ((C6948t1) interfaceC5836dMo13406e).f29994a.f41884a;
                c10471d3.getClass();
                sb2 = sb3;
                AbstractC7332o.m15726N(C10471d.m19762f(c10471d3), sb2, ".", null, null, C6886c.f29883Z, 60);
                m20666e(sb2, type.mo13405d(), type.mo13404a());
            } else {
                sb2 = sb3;
                sb2.append("???");
            }
            AbstractC6405j.m14278f(abstractC7022x, "<this>");
            abstractC6978b1Mo15131s0 = abstractC7022x.mo15131s0();
            if (abstractC6978b1Mo15131s0 instanceof C6973a) {
                c6973a = (C6973a) abstractC6978b1Mo15131s0;
            } else {
                c6973a = null;
            }
            if (c6973a != null) {
                abstractC6977b0 = c6973a.f30048c;
            } else {
                abstractC6977b0 = null;
            }
            if ((abstractC6977b0 != null ? new C6960x1(abstractC6977b0, c6889c2, true) : null) != null) {
                sb2.append(" */");
            }
            return sb2.toString();
        }
        sb3.append(AbstractC12577pc.m22093a(C10473f.m19773e(((C6966z1) ((InterfaceC5858v) interfaceC5836dMo13406e)).m15115b())));
        if (type.mo13404a()) {
            sb3.append("?");
        } else if (abstractC7022x.mo15131s0() instanceof C7000m) {
            sb3.append(" & Any");
        }
        sb2 = sb3;
        AbstractC6405j.m14278f(abstractC7022x, "<this>");
        abstractC6978b1Mo15131s0 = abstractC7022x.mo15131s0();
        if (abstractC6978b1Mo15131s0 instanceof C6973a) {
            c6973a = (C6973a) abstractC6978b1Mo15131s0;
        } else {
            c6973a = null;
        }
        if (c6973a != null) {
            abstractC6977b0 = c6973a.f30048c;
        } else {
            abstractC6977b0 = null;
        }
        if ((abstractC6977b0 != null ? new C6960x1(abstractC6977b0, c6889c2, true) : null) != null) {
            sb2.append(" */");
        }
        return sb2.toString();
    }

    /* JADX INFO: renamed from: e */
    public static void m20666e(StringBuilder sb2, List list, boolean z9) throws IOException {
        StringBuilder sb3;
        if (list.isEmpty()) {
            sb3 = sb2;
        } else {
            sb3 = sb2;
            AbstractC7332o.m15726N(list, sb3, null, "<", ">", null, 114);
        }
        if (z9) {
            sb3.append("?");
        }
    }
}
