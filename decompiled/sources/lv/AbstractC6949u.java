package lv;

import at.C0776a;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.AbstractC6405j;
import lu.EnumC6861j;
import mu.AbstractC7333p;
import mv.InterfaceC7353g;
import p021ay.C0875c0;
import p129ew.C4328o;
import p224iv.EnumC5849m;
import p224iv.EnumC5862z;
import p224iv.InterfaceC5834c;
import p224iv.InterfaceC5850n;
import p224iv.InterfaceC5857u;
import p295lx.AbstractC6979c;
import p432rv.AbstractC9217p;
import p432rv.EnumC9237z;
import p432rv.InterfaceC9190d;
import p489uw.C10470c;
import p522w9.AbstractC11152kd;
import p522w9.AbstractC11248pe;
import p522w9.AbstractC11377we;
import p522w9.AbstractC11396xf;
import p578y9.AbstractC12670uf;

/* JADX INFO: renamed from: lv.u */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC6949u implements InterfaceC5834c, InterfaceC6881a2 {

    /* JADX INFO: renamed from: a */
    public final C6889c2 f29995a = AbstractC11377we.m20634a(null, new C6940r(this, 0));

    /* JADX INFO: renamed from: b */
    public final C6889c2 f29996b = AbstractC11377we.m20634a(null, new C6940r(this, 2));

    /* JADX INFO: renamed from: c */
    public final C6889c2 f29997c = AbstractC11377we.m20634a(null, new C6940r(this, 3));

    /* JADX INFO: renamed from: d */
    public final C6889c2 f29998d = AbstractC11377we.m20634a(null, new C6940r(this, 4));

    /* JADX INFO: renamed from: e */
    public final C6889c2 f29999e = AbstractC11377we.m20634a(null, new C6940r(this, 5));

    /* JADX INFO: renamed from: f */
    public final C6889c2 f30000f = AbstractC11377we.m20634a(null, new C6940r(this, 6));

    /* JADX INFO: renamed from: s */
    public final Object f30001s = AbstractC11248pe.m20528a(EnumC6861j.PUBLICATION, new C6940r(this, 7));

    /* JADX INFO: renamed from: g */
    public static Object m15109g(C6960x1 c6960x1) {
        Class clsM22192b = AbstractC12670uf.m22192b(AbstractC11152kd.m20445b(c6960x1));
        if (clsM22192b.isArray()) {
            Object objNewInstance = Array.newInstance(clsM22192b.getComponentType(), 0);
            AbstractC6405j.m14277e(objNewInstance, "run(...)");
            return objNewInstance;
        }
        throw new C0875c0("Cannot instantiate the default empty array of type " + clsM22192b.getSimpleName() + ", because it is not an array type");
    }

    @Override // p224iv.InterfaceC5834c
    public final Object call(Object... args) throws C0776a {
        AbstractC6405j.m14278f(args, "args");
        try {
            return mo15097m().call(args);
        } catch (IllegalAccessException e2) {
            throw new C0776a(e2);
        }
    }

    /* JADX WARN: Type inference failed for: r6v1, types: [java.lang.Object, kotlin.Lazy] */
    @Override // p224iv.InterfaceC5834c
    public final Object callBy(Map args) throws C0776a {
        boolean z9;
        Object objM15109g;
        AbstractC6405j.m14278f(args, "args");
        boolean z11 = false;
        if (m15111s()) {
            List<InterfaceC5850n> parameters = getParameters();
            ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(parameters, 10));
            for (InterfaceC5850n interfaceC5850n : parameters) {
                if (args.containsKey(interfaceC5850n)) {
                    objM15109g = args.get(interfaceC5850n);
                    if (objM15109g == null) {
                        throw new IllegalArgumentException("Annotation argument value cannot be null (" + interfaceC5850n + ')');
                    }
                } else {
                    C6880a1 c6880a1 = (C6880a1) interfaceC5850n;
                    if (c6880a1.m15055m()) {
                        objM15109g = null;
                    } else {
                        if (!c6880a1.m15056o()) {
                            throw new IllegalArgumentException("No argument provided for a required parameter: " + c6880a1);
                        }
                        objM15109g = m15109g(c6880a1.m15054g());
                    }
                }
                arrayList.add(objM15109g);
            }
            InterfaceC7353g interfaceC7353gMo15099p = mo15099p();
            if (interfaceC7353gMo15099p != null) {
                try {
                    return interfaceC7353gMo15099p.call(arrayList.toArray(new Object[0]));
                } catch (IllegalAccessException e2) {
                    throw new C0776a(e2);
                }
            }
            throw new C0875c0("This callable does not support a default call: " + mo15100q());
        }
        List<InterfaceC5850n> parameters2 = getParameters();
        if (parameters2.isEmpty()) {
            try {
                return mo15097m().call(isSuspend() ? new Continuation[]{null} : new Continuation[0]);
            } catch (IllegalAccessException e11) {
                throw new C0776a(e11);
            }
        }
        int size = (isSuspend() ? 1 : 0) + parameters2.size();
        Object[] objArr = (Object[]) ((Object[]) this.f30000f.invoke()).clone();
        if (isSuspend()) {
            objArr[parameters2.size()] = null;
        }
        boolean zBooleanValue = ((Boolean) this.f30001s.getValue()).booleanValue();
        int i11 = 0;
        for (InterfaceC5850n interfaceC5850n2 : parameters2) {
            int iM15110r = zBooleanValue ? m15110r(interfaceC5850n2) : 1;
            if (args.containsKey(interfaceC5850n2)) {
                objArr[((C6880a1) interfaceC5850n2).f29868b] = args.get(interfaceC5850n2);
            } else {
                C6880a1 c6880a2 = (C6880a1) interfaceC5850n2;
                if (c6880a2.m15055m()) {
                    if (zBooleanValue) {
                        int i12 = i11 + iM15110r;
                        for (int i13 = i11; i13 < i12; i13++) {
                            int i14 = (i13 / 32) + size;
                            Object obj = objArr[i14];
                            AbstractC6405j.m14276d(obj, "null cannot be cast to non-null type kotlin.Int");
                            objArr[i14] = Integer.valueOf(((Integer) obj).intValue() | (1 << (i13 % 32)));
                        }
                        z9 = true;
                    } else {
                        z9 = true;
                        int i15 = (i11 / 32) + size;
                        Object obj2 = objArr[i15];
                        AbstractC6405j.m14276d(obj2, "null cannot be cast to non-null type kotlin.Int");
                        objArr[i15] = Integer.valueOf(((Integer) obj2).intValue() | (1 << (i11 % 32)));
                    }
                    z11 = z9;
                } else if (!c6880a2.m15056o()) {
                    throw new IllegalArgumentException("No argument provided for a required parameter: " + c6880a2);
                }
            }
            if (((C6880a1) interfaceC5850n2).f29869c == EnumC5849m.VALUE) {
                i11 += iM15110r;
            }
        }
        if (!z11) {
            try {
                InterfaceC7353g interfaceC7353gMo15097m = mo15097m();
                Object[] objArrCopyOf = Arrays.copyOf(objArr, size);
                AbstractC6405j.m14277e(objArrCopyOf, "copyOf(...)");
                return interfaceC7353gMo15097m.call(objArrCopyOf);
            } catch (IllegalAccessException e12) {
                throw new C0776a(e12);
            }
        }
        InterfaceC7353g interfaceC7353gMo15099p2 = mo15099p();
        if (interfaceC7353gMo15099p2 != null) {
            try {
                return interfaceC7353gMo15099p2.call(objArr);
            } catch (IllegalAccessException e13) {
                throw new C0776a(e13);
            }
        }
        throw new C0875c0("This callable does not support a default call: " + mo15100q());
    }

    @Override // p224iv.InterfaceC5832b
    public final List getAnnotations() {
        Object objInvoke = this.f29995a.invoke();
        AbstractC6405j.m14277e(objInvoke, "invoke(...)");
        return (List) objInvoke;
    }

    @Override // p224iv.InterfaceC5834c
    public final List getParameters() {
        Object objInvoke = this.f29997c.invoke();
        AbstractC6405j.m14277e(objInvoke, "invoke(...)");
        return (List) objInvoke;
    }

    @Override // p224iv.InterfaceC5834c
    public final InterfaceC5857u getReturnType() {
        Object objInvoke = this.f29998d.invoke();
        AbstractC6405j.m14277e(objInvoke, "invoke(...)");
        return (InterfaceC5857u) objInvoke;
    }

    @Override // p224iv.InterfaceC5834c
    public final List getTypeParameters() {
        Object objInvoke = this.f29999e.invoke();
        AbstractC6405j.m14277e(objInvoke, "invoke(...)");
        return (List) objInvoke;
    }

    @Override // p224iv.InterfaceC5834c
    public final EnumC5862z getVisibility() {
        C4328o visibility = mo15100q().getVisibility();
        AbstractC6405j.m14277e(visibility, "getVisibility(...)");
        C10470c c10470c = AbstractC6917j2.f29930a;
        if (visibility.equals(AbstractC9217p.f38084e)) {
            return EnumC5862z.PUBLIC;
        }
        if (visibility.equals(AbstractC9217p.f38082c)) {
            return EnumC5862z.PROTECTED;
        }
        if (visibility.equals(AbstractC9217p.f38083d)) {
            return EnumC5862z.INTERNAL;
        }
        if (visibility.equals(AbstractC9217p.f38080a) || visibility.equals(AbstractC9217p.f38081b)) {
            return EnumC5862z.PRIVATE;
        }
        return null;
    }

    @Override // p224iv.InterfaceC5834c
    public final boolean isAbstract() {
        return mo15100q().mo13445g() == EnumC9237z.ABSTRACT;
    }

    @Override // p224iv.InterfaceC5834c
    public final boolean isFinal() {
        return mo15100q().mo13445g() == EnumC9237z.FINAL;
    }

    @Override // p224iv.InterfaceC5834c
    public final boolean isOpen() {
        return mo15100q().mo13445g() == EnumC9237z.OPEN;
    }

    /* JADX INFO: renamed from: m */
    public abstract InterfaceC7353g mo15097m();

    /* JADX INFO: renamed from: o */
    public abstract AbstractC6911i0 mo15098o();

    /* JADX INFO: renamed from: p */
    public abstract InterfaceC7353g mo15099p();

    /* JADX INFO: renamed from: q */
    public abstract InterfaceC9190d mo15100q();

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, kotlin.Lazy] */
    /* JADX INFO: renamed from: r */
    public final int m15110r(InterfaceC5850n interfaceC5850n) {
        if (!((Boolean) this.f30001s.getValue()).booleanValue()) {
            throw new IllegalArgumentException("Check if parametersNeedMFVCFlattening is true before");
        }
        C6880a1 c6880a1 = (C6880a1) interfaceC5850n;
        if (!AbstractC6917j2.m15091g(c6880a1.m15054g())) {
            return 1;
        }
        ArrayList arrayListM20671e = AbstractC11396xf.m20671e(AbstractC6979c.m15140b(c6880a1.m15054g().f30029a));
        AbstractC6405j.m14275c(arrayListM20671e);
        return arrayListM20671e.size();
    }

    /* JADX INFO: renamed from: s */
    public final boolean m15111s() {
        return AbstractC6405j.m14274b(getName(), "<init>") && mo15098o().mo14264f().isAnnotation();
    }

    /* JADX INFO: renamed from: t */
    public abstract boolean mo15101t();
}
