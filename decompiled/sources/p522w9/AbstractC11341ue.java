package p522w9;

import androidx.fragment.app.C0436e0;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import kotlin.jvm.internal.AbstractC6405j;
import lv.AbstractC6909h2;
import lv.AbstractC6911i0;
import lv.AbstractC6917j2;
import lv.AbstractC6924l1;
import lv.AbstractC6939q1;
import lv.C6925m;
import lv.C6928n;
import lv.C6931o;
import lv.C6934p;
import lv.C6937q;
import mu.AbstractC7333p;
import mv.AbstractC7369w;
import mv.C7345a0;
import mv.C7356j;
import mv.C7357k;
import mv.C7358l;
import mv.C7360n;
import mv.C7361o;
import mv.C7362p;
import mv.C7364r;
import mv.C7365s;
import mv.C7366t;
import mv.C7368v;
import mv.C7370x;
import mv.C7371y;
import mv.InterfaceC7353g;
import p021ay.C0875c0;
import p251jx.C6226s;
import p295lx.AbstractC7027z0;
import p432rv.AbstractC9217p;
import p432rv.EnumC9199g;
import p432rv.InterfaceC9209l;
import p432rv.InterfaceC9212m0;
import p448sw.C9552c;
import p448sw.C9553d;
import p489uw.C10469b;
import p565xw.AbstractC12138e;
import p565xw.AbstractC12142i;
import rw.InterfaceC9244f;
import tw.C9897e;
import tw.C9900h;

/* JADX INFO: renamed from: w9.ue */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC11341ue {
    /* JADX WARN: Code duplicated, block: B:13:0x0036  */
    /* JADX WARN: Type inference failed for: r0v40, types: [java.lang.Object, kotlin.Lazy] */
    /* JADX INFO: renamed from: a */
    public static final InterfaceC7353g m20587a(AbstractC6924l1 abstractC6924l1, boolean z9) {
        C6925m c6925m;
        Method method;
        InterfaceC7353g c7364r;
        C9552c c9552c;
        InterfaceC7353g c7366t;
        if (AbstractC6911i0.f29922a.m21642d(abstractC6924l1.mo15058v().f29977M)) {
            return C7345a0.f30926a;
        }
        C10469b c10469b = AbstractC6909h2.f29920a;
        AbstractC11323te abstractC11323teM15073b = AbstractC6909h2.m15073b(abstractC6924l1.mo15058v().mo15100q());
        if (abstractC11323teM15073b instanceof C6934p) {
            C6934p c6934p = (C6934p) abstractC11323teM15073b;
            InterfaceC9244f interfaceC9244f = c6934p.f29964d;
            C9553d c9553d = c6934p.f29963c;
            if (z9) {
                if (c9553d.m18704i()) {
                    c9552c = c9553d.f39214e;
                } else {
                    c9552c = null;
                }
            } else if ((c9553d.f39211b & 8) == 8) {
                c9552c = c9553d.f39215f;
            } else {
                c9552c = null;
            }
            Method methodM15080o = c9552c != null ? abstractC6924l1.mo15058v().f29975H.m15080o(interfaceC9244f.getString(c9552c.f39202c), interfaceC9244f.getString(c9552c.f39203d)) : null;
            if (methodM15080o != null) {
                if (!Modifier.isStatic(methodM15080o.getModifiers())) {
                    c7366t = abstractC6924l1.mo15101t() ? new C7364r(methodM15080o, m20590d(abstractC6924l1)) : new C7368v(methodM15080o);
                } else if (abstractC6924l1.mo15058v().mo15100q().getAnnotations().mo13018n(AbstractC6917j2.f29930a)) {
                    c7366t = abstractC6924l1.mo15101t() ? new C7365s(methodM15080o, false, 4) : new C7368v(4, 1, methodM15080o, true);
                } else {
                    c7366t = abstractC6924l1.mo15101t() ? new C7366t(methodM15080o, false, m20590d(abstractC6924l1)) : new C7368v(6, 2, methodM15080o, false);
                }
                c7364r = c7366t;
            } else if (AbstractC12142i.m21588d(abstractC6924l1.mo15058v().mo15100q()) && AbstractC6405j.m14274b(abstractC6924l1.mo15058v().mo15100q().getVisibility(), AbstractC9217p.f38083d)) {
                Class clsM20674h = AbstractC11396xf.m20674h(abstractC6924l1.mo15058v().mo15100q().mo14041j());
                if (clsM20674h == null) {
                    throw new C0875c0("Underlying property of inline class " + abstractC6924l1.mo15058v() + " should have a field");
                }
                Method methodM20670d = AbstractC11396xf.m20670d(clsM20674h, abstractC6924l1.mo15058v().mo15100q());
                c7364r = abstractC6924l1.mo15101t() ? new C7370x(methodM20670d, m20590d(abstractC6924l1)) : new C7371y(methodM20670d, AbstractC7333p.m15779i(methodM20670d.getDeclaringClass()));
            } else {
                Field field = (Field) abstractC6924l1.mo15058v().f29979X.getValue();
                if (field == null) {
                    throw new C0875c0("No accessors or field is found for property " + abstractC6924l1.mo15058v());
                }
                c7364r = m20588b(abstractC6924l1, z9, field);
            }
        } else if (abstractC11323teM15073b instanceof C6928n) {
            c7364r = m20588b(abstractC6924l1, z9, ((C6928n) abstractC11323teM15073b).f29951a);
        } else {
            if (!(abstractC11323teM15073b instanceof C6931o)) {
                if (!(abstractC11323teM15073b instanceof C6937q)) {
                    throw new C0436e0(7);
                }
                if (z9) {
                    c6925m = ((C6937q) abstractC11323teM15073b).f29971a;
                } else {
                    c6925m = ((C6937q) abstractC11323teM15073b).f29972b;
                    if (c6925m == null) {
                        throw new C0875c0("No setter found for property " + abstractC6924l1.mo15058v());
                    }
                }
                AbstractC6911i0 abstractC6911i0 = abstractC6924l1.mo15058v().f29975H;
                C9897e c9897e = c6925m.f29946a;
                Method methodM15080o2 = abstractC6911i0.m15080o(c9897e.f40561b, c9897e.f40562c);
                if (methodM15080o2 != null) {
                    Modifier.isStatic(methodM15080o2.getModifiers());
                    return abstractC6924l1.mo15101t() ? new C7364r(methodM15080o2, m20590d(abstractC6924l1)) : new C7368v(methodM15080o2);
                }
                throw new C0875c0("No accessor found for property " + abstractC6924l1.mo15058v());
            }
            if (z9) {
                method = ((C6931o) abstractC11323teM15073b).f29956a;
            } else {
                C6931o c6931o = (C6931o) abstractC11323teM15073b;
                method = c6931o.f29957b;
                if (method == null) {
                    throw new C0875c0("No source found for setter of Java method property: " + c6931o.f29956a);
                }
            }
            c7364r = abstractC6924l1.mo15101t() ? new C7364r(method, m20590d(abstractC6924l1)) : new C7368v(method);
        }
        return AbstractC11396xf.m20668b(c7364r, abstractC6924l1.mo15105u(), false);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x003c  */
    /* JADX WARN: Code duplicated, block: B:30:0x0086  */
    /* JADX WARN: Code duplicated, block: B:32:0x009b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:33:0x009d  */
    /* JADX WARN: Code duplicated, block: B:35:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:37:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:39:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:41:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:43:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:45:0x00cb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:46:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:48:0x00d4  */
    /* JADX INFO: renamed from: b */
    public static final AbstractC7369w m20588b(AbstractC6924l1 abstractC6924l1, boolean z9, Field field) {
        InterfaceC9212m0 interfaceC9212m0Mo15100q = abstractC6924l1.mo15058v().mo15100q();
        InterfaceC9209l interfaceC9209lMo14041j = interfaceC9212m0Mo15100q.mo14041j();
        AbstractC6405j.m14277e(interfaceC9209lMo14041j, "getContainingDeclaration(...)");
        if (AbstractC12138e.m21577l(interfaceC9209lMo14041j)) {
            InterfaceC9209l interfaceC9209lMo14041j2 = interfaceC9209lMo14041j.mo14041j();
            if ((AbstractC12138e.m21578m(interfaceC9209lMo14041j2, EnumC9199g.INTERFACE) || AbstractC12138e.m21578m(interfaceC9209lMo14041j2, EnumC9199g.ANNOTATION_CLASS)) && (!(interfaceC9212m0Mo15100q instanceof C6226s) || !C9900h.m19133d(((C6226s) interfaceC9212m0Mo15100q).f27623t2))) {
                if (Modifier.isStatic(field.getModifiers())) {
                    if (abstractC6924l1.mo15058v().mo15100q().getAnnotations().mo13018n(AbstractC6917j2.f29930a)) {
                        if (z9) {
                        }
                    }
                    if (z9) {
                        if (abstractC6924l1.mo15101t()) {
                        }
                    }
                    if (abstractC6924l1.mo15101t()) {
                    }
                }
            }
        } else if (Modifier.isStatic(field.getModifiers())) {
            if (abstractC6924l1.mo15058v().mo15100q().getAnnotations().mo13018n(AbstractC6917j2.f29930a)) {
                return z9 ? new C7358l(field, false, 2) : new C7362p(field, m20589c(abstractC6924l1), false, 2);
            }
            if (z9) {
                return abstractC6924l1.mo15101t() ? new C7357k(field, false) : new C7358l(field, true, 1);
            }
            return abstractC6924l1.mo15101t() ? new C7361o(field, m20589c(abstractC6924l1), false) : new C7362p(field, m20589c(abstractC6924l1), true, 1);
        }
        if (z9) {
            if (abstractC6924l1.mo15101t()) {
                return new C7356j(m20590d(abstractC6924l1), field);
            }
            AbstractC6405j.m14278f(field, "field");
            return new C7358l(field, true, 0);
        }
        if (abstractC6924l1.mo15101t()) {
            return new C7360n(field, m20589c(abstractC6924l1), m20590d(abstractC6924l1));
        }
        boolean zM20589c = m20589c(abstractC6924l1);
        AbstractC6405j.m14278f(field, "field");
        return new C7362p(field, zM20589c, true, 0);
    }

    /* JADX INFO: renamed from: c */
    public static final boolean m20589c(AbstractC6924l1 abstractC6924l1) {
        return !AbstractC7027z0.m15230e(abstractC6924l1.mo15058v().mo15100q().getType());
    }

    /* JADX INFO: renamed from: d */
    public static final Object m20590d(AbstractC6924l1 abstractC6924l1) {
        AbstractC6939q1 abstractC6939q1Mo15058v = abstractC6924l1.mo15058v();
        return AbstractC11396xf.m20667a(abstractC6939q1Mo15058v.f29978Q, abstractC6939q1Mo15058v.mo15100q());
    }
}
