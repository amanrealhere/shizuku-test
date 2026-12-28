package p522w9;

import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.AbstractC6405j;
import lv.AbstractC6917j2;
import mu.AbstractC7333p;
import mu.AbstractC7337t;
import mv.C7349c0;
import mv.InterfaceC7353g;
import p021ay.C0875c0;
import p038bx.AbstractC1226e;
import p295lx.AbstractC6977b0;
import p295lx.AbstractC6979c;
import p295lx.AbstractC7022x;
import p295lx.AbstractC7027z0;
import p358ov.AbstractC8039i;
import p432rv.AbstractC9226t0;
import p432rv.C9185b0;
import p432rv.InterfaceC9190d;
import p432rv.InterfaceC9196f;
import p432rv.InterfaceC9203i;
import p432rv.InterfaceC9207k;
import p432rv.InterfaceC9209l;
import p432rv.InterfaceC9212m0;
import p432rv.InterfaceC9230v0;
import p488uv.C10458r0;
import p488uv.C10462u;
import p489uw.C10473f;
import p565xw.AbstractC12142i;

/* JADX INFO: renamed from: w9.xf */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC11396xf {
    /* JADX INFO: renamed from: a */
    public static final Object m20667a(Object obj, InterfaceC9190d interfaceC9190d) {
        AbstractC7022x abstractC7022xM20669c;
        Class clsM20673g;
        return (((interfaceC9190d instanceof InterfaceC9212m0) && AbstractC12142i.m21588d((InterfaceC9230v0) interfaceC9190d)) || (abstractC7022xM20669c = m20669c(interfaceC9190d)) == null || (clsM20673g = m20673g(abstractC7022xM20669c)) == null) ? obj : m20670d(clsM20673g, interfaceC9190d).invoke(obj, null);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0046  */
    /* JADX WARN: Code duplicated, block: B:19:0x0050  */
    /* JADX WARN: Code duplicated, block: B:22:0x0068  */
    /* JADX WARN: Code duplicated, block: B:24:0x006f  */
    /* JADX WARN: Code duplicated, block: B:26:0x0079  */
    /* JADX WARN: Code duplicated, block: B:27:0x007e  */
    /* JADX WARN: Code duplicated, block: B:30:0x0082  */
    /* JADX WARN: Code duplicated, block: B:32:0x0088  */
    /* JADX WARN: Code duplicated, block: B:42:0x0090 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:43:? A[LOOP:1: B:17:0x004a->B:43:?, LOOP_END, SYNTHETIC] */
    /* JADX INFO: renamed from: b */
    public static final InterfaceC7353g m20668b(InterfaceC7353g interfaceC7353g, InterfaceC9190d descriptor, boolean z9) {
        List listMo16231Q;
        AbstractC7022x returnType;
        AbstractC7022x abstractC7022xM20669c;
        InterfaceC9203i interfaceC9203iMo13435f;
        boolean zM21586b;
        Iterator it;
        AbstractC7022x type;
        AbstractC6405j.m14278f(descriptor, "descriptor");
        if (!AbstractC12142i.m21585a(descriptor)) {
            List listMo16240h0 = descriptor.mo16240h0();
            AbstractC6405j.m14277e(listMo16240h0, "getContextReceiverParameters(...)");
            if (listMo16240h0.isEmpty()) {
                listMo16231Q = descriptor.mo16231Q();
                AbstractC6405j.m14277e(listMo16231Q, "getValueParameters(...)");
                if (listMo16231Q.isEmpty()) {
                    returnType = descriptor.getReturnType();
                    if (returnType == null) {
                        abstractC7022xM20669c = m20669c(descriptor);
                        if (abstractC7022xM20669c != null || !AbstractC12142i.m21590f(abstractC7022xM20669c)) {
                            return interfaceC7353g;
                        }
                    } else {
                        interfaceC9203iMo13435f = returnType.mo15168i0().mo13435f();
                        if (interfaceC9203iMo13435f != null) {
                            zM21586b = AbstractC12142i.m21586b(interfaceC9203iMo13435f);
                        } else {
                            zM21586b = false;
                        }
                        if (!zM21586b) {
                            abstractC7022xM20669c = m20669c(descriptor);
                            if (abstractC7022xM20669c != null) {
                            }
                            return interfaceC7353g;
                        }
                    }
                } else {
                    it = listMo16231Q.iterator();
                    while (it.hasNext()) {
                        type = ((C10458r0) it.next()).getType();
                        AbstractC6405j.m14277e(type, "getType(...)");
                        if (AbstractC12142i.m21590f(type)) {
                        }
                    }
                    returnType = descriptor.getReturnType();
                    if (returnType == null) {
                        abstractC7022xM20669c = m20669c(descriptor);
                        if (abstractC7022xM20669c != null) {
                        }
                        return interfaceC7353g;
                    }
                    interfaceC9203iMo13435f = returnType.mo15168i0().mo13435f();
                    if (interfaceC9203iMo13435f != null) {
                        zM21586b = AbstractC12142i.m21586b(interfaceC9203iMo13435f);
                    } else {
                        zM21586b = false;
                    }
                    if (!zM21586b) {
                        abstractC7022xM20669c = m20669c(descriptor);
                        if (abstractC7022xM20669c != null) {
                        }
                        return interfaceC7353g;
                    }
                }
            } else {
                Iterator it2 = listMo16240h0.iterator();
                while (it2.hasNext()) {
                    if (AbstractC12142i.m21590f(((C10462u) it2.next()).getType())) {
                    }
                }
                listMo16231Q = descriptor.mo16231Q();
                AbstractC6405j.m14277e(listMo16231Q, "getValueParameters(...)");
                if (listMo16231Q.isEmpty()) {
                    returnType = descriptor.getReturnType();
                    if (returnType == null) {
                        abstractC7022xM20669c = m20669c(descriptor);
                        if (abstractC7022xM20669c != null) {
                        }
                        return interfaceC7353g;
                    }
                    interfaceC9203iMo13435f = returnType.mo15168i0().mo13435f();
                    if (interfaceC9203iMo13435f != null) {
                        zM21586b = AbstractC12142i.m21586b(interfaceC9203iMo13435f);
                    } else {
                        zM21586b = false;
                    }
                    if (!zM21586b) {
                        abstractC7022xM20669c = m20669c(descriptor);
                        if (abstractC7022xM20669c != null) {
                        }
                        return interfaceC7353g;
                    }
                } else {
                    it = listMo16231Q.iterator();
                    while (it.hasNext()) {
                        type = ((C10458r0) it.next()).getType();
                        AbstractC6405j.m14277e(type, "getType(...)");
                        if (AbstractC12142i.m21590f(type)) {
                        }
                    }
                    returnType = descriptor.getReturnType();
                    if (returnType == null) {
                        abstractC7022xM20669c = m20669c(descriptor);
                        if (abstractC7022xM20669c != null) {
                        }
                        return interfaceC7353g;
                    }
                    interfaceC9203iMo13435f = returnType.mo15168i0().mo13435f();
                    if (interfaceC9203iMo13435f != null) {
                        zM21586b = AbstractC12142i.m21586b(interfaceC9203iMo13435f);
                    } else {
                        zM21586b = false;
                    }
                    if (!zM21586b) {
                        abstractC7022xM20669c = m20669c(descriptor);
                        if (abstractC7022xM20669c != null) {
                        }
                        return interfaceC7353g;
                    }
                }
            }
        }
        return new C7349c0(interfaceC7353g, descriptor, z9);
    }

    /* JADX INFO: renamed from: c */
    public static final AbstractC7022x m20669c(InterfaceC9190d interfaceC9190d) {
        C10462u c10462uMo16236c0 = interfaceC9190d.mo16236c0();
        C10462u c10462uMo16232X = interfaceC9190d.mo16232X();
        if (c10462uMo16236c0 != null) {
            return c10462uMo16236c0.getType();
        }
        if (c10462uMo16232X != null) {
            if (interfaceC9190d instanceof InterfaceC9207k) {
                return c10462uMo16232X.getType();
            }
            InterfaceC9209l interfaceC9209lMo14041j = interfaceC9190d.mo14041j();
            InterfaceC9196f interfaceC9196f = interfaceC9209lMo14041j instanceof InterfaceC9196f ? (InterfaceC9196f) interfaceC9209lMo14041j : null;
            if (interfaceC9196f != null) {
                return interfaceC9196f.mo14055n();
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    public static final Method m20670d(Class cls, InterfaceC9190d descriptor) {
        AbstractC6405j.m14278f(descriptor, "descriptor");
        try {
            Method declaredMethod = cls.getDeclaredMethod("unbox-impl", null);
            AbstractC6405j.m14275c(declaredMethod);
            return declaredMethod;
        } catch (NoSuchMethodException unused) {
            throw new C0875c0("No unbox method found in inline class: " + cls + " (calling " + descriptor + ')');
        }
    }

    /* JADX INFO: renamed from: e */
    public static final ArrayList m20671e(AbstractC6977b0 abstractC6977b0) {
        ArrayList arrayListM20672f = m20672f(AbstractC6979c.m15140b(abstractC6977b0));
        if (arrayListM20672f == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(arrayListM20672f, 10));
        Iterator it = arrayListM20672f.iterator();
        while (it.hasNext()) {
            arrayList.add("unbox-impl-" + ((String) it.next()));
        }
        InterfaceC9203i interfaceC9203iMo13435f = abstractC6977b0.mo15168i0().mo13435f();
        AbstractC6405j.m14276d(interfaceC9203iMo13435f, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
        Class clsM15094j = AbstractC6917j2.m15094j((InterfaceC9196f) interfaceC9203iMo13435f);
        AbstractC6405j.m14275c(clsM15094j);
        ArrayList arrayList2 = new ArrayList(AbstractC7333p.m15774d(arrayList, 10));
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            arrayList2.add(clsM15094j.getDeclaredMethod((String) it2.next(), null));
        }
        return arrayList2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.util.ArrayList] */
    /* JADX INFO: renamed from: f */
    public static final ArrayList m20672f(AbstractC6977b0 abstractC6977b0) {
        ?? M15779i;
        if (!AbstractC12142i.m21591g(abstractC6977b0)) {
            return null;
        }
        InterfaceC9203i interfaceC9203iMo13435f = abstractC6977b0.mo15168i0().mo13435f();
        AbstractC6405j.m14276d(interfaceC9203iMo13435f, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
        int i11 = AbstractC1226e.f5141a;
        AbstractC9226t0 abstractC9226t0Mo13450r0 = ((InterfaceC9196f) interfaceC9203iMo13435f).mo13450r0();
        C9185b0 c9185b0 = abstractC9226t0Mo13450r0 instanceof C9185b0 ? (C9185b0) abstractC9226t0Mo13450r0 : null;
        AbstractC6405j.m14275c(c9185b0);
        ArrayList<Pair> arrayList = c9185b0.f38054a;
        ArrayList arrayList2 = new ArrayList();
        for (Pair pair : arrayList) {
            C10473f c10473f = (C10473f) pair.f28131a;
            ArrayList arrayListM20672f = m20672f((AbstractC6977b0) pair.f28132b);
            if (arrayListM20672f != null) {
                M15779i = new ArrayList(AbstractC7333p.m15774d(arrayListM20672f, 10));
                Iterator it = arrayListM20672f.iterator();
                while (it.hasNext()) {
                    M15779i.add(c10473f.m19777c() + '-' + ((String) it.next()));
                }
            } else {
                M15779i = AbstractC7333p.m15779i(c10473f.m19777c());
            }
            AbstractC7337t.m15788r(arrayList2, M15779i);
        }
        return arrayList2;
    }

    /* JADX INFO: renamed from: g */
    public static final Class m20673g(AbstractC7022x abstractC7022x) {
        AbstractC6977b0 abstractC6977b0M21592h;
        Class clsM20674h = m20674h(abstractC7022x.mo15168i0().mo13435f());
        if (clsM20674h == null) {
            return null;
        }
        if (AbstractC7027z0.m15230e(abstractC7022x) && ((abstractC6977b0M21592h = AbstractC12142i.m21592h(abstractC7022x)) == null || AbstractC7027z0.m15230e(abstractC6977b0M21592h) || AbstractC8039i.m17071F(abstractC6977b0M21592h))) {
            return null;
        }
        return clsM20674h;
    }

    /* JADX INFO: renamed from: h */
    public static final Class m20674h(InterfaceC9209l interfaceC9209l) {
        if (!(interfaceC9209l instanceof InterfaceC9196f) || !AbstractC12142i.m21586b(interfaceC9209l)) {
            return null;
        }
        InterfaceC9196f interfaceC9196f = (InterfaceC9196f) interfaceC9209l;
        Class clsM15094j = AbstractC6917j2.m15094j(interfaceC9196f);
        if (clsM15094j != null) {
            return clsM15094j;
        }
        throw new C0875c0("Class object for the class " + interfaceC9196f.getName() + " cannot be found (classId=" + AbstractC1226e.m2945f((InterfaceC9203i) interfaceC9209l) + ')');
    }
}
