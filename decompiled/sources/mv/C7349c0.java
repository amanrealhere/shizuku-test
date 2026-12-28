package mv;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.AbstractC6405j;
import lv.AbstractC6917j2;
import mu.AbstractC7329l;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import nu.C7654d;
import p021ay.C0875c0;
import p200hv.C5478g;
import p200hv.C5479h;
import p295lx.AbstractC6977b0;
import p295lx.AbstractC6979c;
import p295lx.AbstractC7022x;
import p306m8.C7238b;
import p358ov.AbstractC8039i;
import p432rv.InterfaceC9190d;
import p432rv.InterfaceC9196f;
import p432rv.InterfaceC9207k;
import p432rv.InterfaceC9209l;
import p432rv.InterfaceC9227u;
import p488uv.C10458r0;
import p488uv.C10462u;
import p522w9.AbstractC11346v1;
import p522w9.AbstractC11378wf;
import p522w9.AbstractC11396xf;
import p545x9.AbstractC11732g6;
import p565xw.AbstractC12142i;
import p578y9.AbstractC12670uf;
import ru.EnumC9174a;

/* JADX INFO: renamed from: mv.c0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C7349c0 implements InterfaceC7353g {

    /* JADX INFO: renamed from: a */
    public final boolean f30939a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC7353g f30940b;

    /* JADX INFO: renamed from: c */
    public final Member f30941c;

    /* JADX INFO: renamed from: d */
    public final C7238b f30942d;

    /* JADX INFO: renamed from: e */
    public final C5479h[] f30943e;

    /* JADX INFO: renamed from: f */
    public final boolean f30944f;

    /* JADX WARN: Code duplicated, block: B:133:0x0287  */
    /* JADX WARN: Code duplicated, block: B:25:0x0072 A[LOOP:1: B:23:0x006c->B:25:0x0072, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:58:0x012d  */
    /* JADX WARN: Code duplicated, block: B:93:0x01c4  */
    public C7349c0(InterfaceC7353g interfaceC7353g, InterfaceC9190d descriptor, boolean z9) {
        Class clsM20673g;
        Method declaredMethod;
        boolean z11;
        C7238b c7238b;
        List listM20671e;
        AbstractC6977b0 abstractC6977b0M21592h;
        ArrayList arrayList;
        Iterator it;
        AbstractC6405j.m14278f(descriptor, "descriptor");
        this.f30939a = z9;
        boolean z12 = false;
        if (interfaceC7353g instanceof C7366t) {
            C10462u c10462uMo16236c0 = descriptor.mo16236c0();
            c10462uMo16236c0 = c10462uMo16236c0 == null ? descriptor.mo16232X() : c10462uMo16236c0;
            AbstractC7022x type = c10462uMo16236c0 != null ? c10462uMo16236c0.getType() : null;
            if (type != null && AbstractC12142i.m21591g(type)) {
                if (z9) {
                    List listMo16231Q = descriptor.mo16231Q();
                    AbstractC6405j.m14277e(listMo16231Q, "getValueParameters(...)");
                    if (!listMo16231Q.isEmpty()) {
                        Iterator it2 = listMo16231Q.iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                if (((C10458r0) it2.next()).m19734a1()) {
                                    ArrayList arrayListM20671e = AbstractC11396xf.m20671e(AbstractC6979c.m15140b(type));
                                    AbstractC6405j.m14275c(arrayListM20671e);
                                    arrayList = new ArrayList(AbstractC7333p.m15774d(arrayListM20671e, 10));
                                    it = arrayListM20671e.iterator();
                                    while (it.hasNext()) {
                                        arrayList.add(((Method) it.next()).invoke(((C7366t) interfaceC7353g).f30962h, null));
                                    }
                                    interfaceC7353g = new C7367u((Method) ((AbstractC7363q) interfaceC7353g).f30965a, arrayList.toArray(new Object[0]));
                                }
                            }
                        }
                    }
                } else {
                    ArrayList arrayListM20671e2 = AbstractC11396xf.m20671e(AbstractC6979c.m15140b(type));
                    AbstractC6405j.m14275c(arrayListM20671e2);
                    arrayList = new ArrayList(AbstractC7333p.m15774d(arrayListM20671e2, 10));
                    it = arrayListM20671e2.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((Method) it.next()).invoke(((C7366t) interfaceC7353g).f30962h, null));
                    }
                    interfaceC7353g = new C7367u((Method) ((AbstractC7363q) interfaceC7353g).f30965a, arrayList.toArray(new Object[0]));
                }
            }
        }
        this.f30940b = interfaceC7353g;
        this.f30941c = interfaceC7353g.mo15792b();
        AbstractC7022x returnType = descriptor.getReturnType();
        AbstractC6405j.m14275c(returnType);
        boolean z13 = descriptor instanceof InterfaceC9227u;
        if ((z13 && ((InterfaceC9227u) descriptor).isSuspend() && (abstractC6977b0M21592h = AbstractC12142i.m21592h(returnType)) != null && AbstractC8039i.m17071F(abstractC6977b0M21592h)) || (clsM20673g = AbstractC11396xf.m20673g(returnType)) == null) {
            declaredMethod = null;
        } else {
            try {
                declaredMethod = clsM20673g.getDeclaredMethod("box-impl", AbstractC11396xf.m20670d(clsM20673g, descriptor).getReturnType());
                AbstractC6405j.m14275c(declaredMethod);
            } catch (NoSuchMethodException unused) {
                throw new C0875c0("No box method found in inline class: " + clsM20673g + " (calling " + descriptor + ')');
            }
        }
        if (AbstractC12142i.m21585a(descriptor)) {
            c7238b = new C7238b(C5479h.f25229d, new List[0], declaredMethod);
        } else {
            int i11 = -1;
            if ((!(interfaceC7353g instanceof C7366t) || ((C7366t) interfaceC7353g).f30961g) && !(interfaceC7353g instanceof C7367u)) {
                if (descriptor instanceof InterfaceC9207k) {
                    if (!(interfaceC7353g instanceof InterfaceC7352f)) {
                        i11 = 0;
                    }
                } else if (descriptor.mo16232X() == null || (interfaceC7353g instanceof InterfaceC7352f)) {
                    i11 = 0;
                } else {
                    InterfaceC9209l interfaceC9209lMo14041j = descriptor.mo14041j();
                    AbstractC6405j.m14277e(interfaceC9209lMo14041j, "getContainingDeclaration(...)");
                    if (AbstractC12142i.m21589e(interfaceC9209lMo14041j)) {
                        i11 = 0;
                    } else {
                        i11 = 1;
                    }
                }
            }
            int i12 = interfaceC7353g instanceof C7367u ? -((C7367u) interfaceC7353g).f30963g.length : i11;
            Member memberMo15792b = interfaceC7353g.mo15792b();
            ArrayList arrayList2 = new ArrayList();
            C10462u c10462uMo16236c1 = descriptor.mo16236c0();
            AbstractC7022x type2 = c10462uMo16236c1 != null ? c10462uMo16236c1.getType() : null;
            if (type2 != null) {
                arrayList2.add(type2);
            } else if (descriptor instanceof InterfaceC9207k) {
                InterfaceC9196f interfaceC9196fMo18464y = ((InterfaceC9207k) descriptor).mo18464y();
                AbstractC6405j.m14277e(interfaceC9196fMo18464y, "getConstructedClass(...)");
                if (interfaceC9196fMo18464y.mo13440F()) {
                    InterfaceC9209l interfaceC9209lMo14041j2 = interfaceC9196fMo18464y.mo14041j();
                    AbstractC6405j.m14276d(interfaceC9209lMo14041j2, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                    arrayList2.add(((InterfaceC9196f) interfaceC9209lMo14041j2).mo14055n());
                }
            } else {
                InterfaceC9209l interfaceC9209lMo14041j3 = descriptor.mo14041j();
                AbstractC6405j.m14277e(interfaceC9209lMo14041j3, "getContainingDeclaration(...)");
                if (interfaceC9209lMo14041j3 instanceof InterfaceC9196f) {
                    InterfaceC9196f interfaceC9196f = (InterfaceC9196f) interfaceC9209lMo14041j3;
                    if (AbstractC12142i.m21589e(interfaceC9196f)) {
                        if (memberMo15792b == null) {
                            z11 = false;
                        } else {
                            Class<?> declaringClass = memberMo15792b.getDeclaringClass();
                            if (declaringClass == null ? false : !AbstractC12670uf.m22195e(declaringClass).mo14265h()) {
                                z11 = true;
                            } else {
                                z11 = false;
                            }
                        }
                        if (z11) {
                            AbstractC6977b0 abstractC6977b0Mo14055n = interfaceC9196f.mo14055n();
                            AbstractC6405j.m14277e(abstractC6977b0Mo14055n, "getDefaultType(...)");
                            arrayList2.add(AbstractC11732g6.m21030h(abstractC6977b0Mo14055n));
                        } else {
                            arrayList2.add(interfaceC9196f.mo14055n());
                        }
                    }
                }
            }
            List listMo16231Q2 = descriptor.mo16231Q();
            AbstractC6405j.m14277e(listMo16231Q2, "getValueParameters(...)");
            Iterator it3 = listMo16231Q2.iterator();
            while (it3.hasNext()) {
                arrayList2.add(((C10458r0) it3.next()).getType());
            }
            Iterator it4 = arrayList2.iterator();
            int size = 0;
            while (it4.hasNext()) {
                ArrayList arrayListM20671e3 = AbstractC11396xf.m20671e(AbstractC6979c.m15140b((AbstractC7022x) it4.next()));
                size += arrayListM20671e3 != null ? arrayListM20671e3.size() : 1;
            }
            int i13 = size + i12 + (this.f30939a ? ((size + 31) / 32) + 1 : 0) + ((z13 && ((InterfaceC9227u) descriptor).isSuspend()) ? 1 : 0);
            boolean z14 = this.f30939a;
            if (AbstractC11378wf.m20635a(this) != i13) {
                throw new C0875c0("Inconsistent number of parameters in the descriptor and Java reflection object: " + AbstractC11378wf.m20635a(this) + " != " + i13 + "\nCalling: " + descriptor + "\nParameter types: " + this.f30940b.mo15791a() + ")\nDefault: " + z14);
            }
            C5479h c5479hM20600g = AbstractC11346v1.m20600g(Math.max(i11, 0), arrayList2.size() + i11);
            List[] listArr = new List[i13];
            int i14 = 0;
            while (i14 < i13) {
                if (i14 <= c5479hM20600g.f25223b && c5479hM20600g.f25222a <= i14) {
                    AbstractC6977b0 abstractC6977b0M15140b = AbstractC6979c.m15140b((AbstractC7022x) arrayList2.get(i14 - i11));
                    listM20671e = AbstractC11396xf.m20671e(abstractC6977b0M15140b);
                    if (listM20671e == null) {
                        Class clsM20673g2 = AbstractC11396xf.m20673g(abstractC6977b0M15140b);
                        if (clsM20673g2 != null) {
                            listM20671e = AbstractC7333p.m15779i(AbstractC11396xf.m20670d(clsM20673g2, descriptor));
                        } else {
                            listM20671e = null;
                        }
                    }
                } else {
                    listM20671e = null;
                }
                listArr[i14] = listM20671e;
                i14++;
            }
            c7238b = new C7238b(c5479hM20600g, listArr, declaredMethod);
        }
        this.f30942d = c7238b;
        C7654d c7654dM15775e = AbstractC7333p.m15775e();
        InterfaceC7353g interfaceC7353g2 = this.f30940b;
        int length = interfaceC7353g2 instanceof C7367u ? ((C7367u) interfaceC7353g2).f30963g.length : interfaceC7353g2 instanceof C7366t ? 1 : 0;
        if (length > 0) {
            c7654dM15775e.add(AbstractC11346v1.m20600g(0, length));
        }
        List[] listArr2 = (List[]) c7238b.f30698c;
        int length2 = listArr2.length;
        int i15 = 0;
        while (i15 < length2) {
            List list = listArr2[i15];
            int size2 = (list != null ? list.size() : 1) + length;
            c7654dM15775e.add(AbstractC11346v1.m20600g(length, size2));
            i15++;
            length = size2;
        }
        this.f30943e = (C5479h[]) AbstractC7333p.m15773c(c7654dM15775e).toArray(new C5479h[0]);
        Iterable iterable = (C5479h) this.f30942d.f30697b;
        if (!(iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
            C5478g it5 = iterable.iterator();
            while (it5.f25227c) {
                List list2 = ((List[]) this.f30942d.f30698c)[it5.nextInt()];
                if (list2 != null && list2.size() > 1) {
                    z12 = true;
                    break;
                }
            }
        }
        this.f30944f = z12;
    }

    @Override // mv.InterfaceC7353g
    /* JADX INFO: renamed from: a */
    public final List mo15791a() {
        return this.f30940b.mo15791a();
    }

    @Override // mv.InterfaceC7353g
    /* JADX INFO: renamed from: b */
    public final Member mo15792b() {
        return this.f30941c;
    }

    @Override // mv.InterfaceC7353g
    /* JADX INFO: renamed from: c */
    public final boolean mo15793c() {
        return this.f30940b instanceof C7364r;
    }

    @Override // mv.InterfaceC7353g
    public final Object call(Object[] args) throws IllegalAccessException, InvocationTargetException {
        Object objInvoke;
        Object objM15089e;
        Object objM15089e2;
        AbstractC6405j.m14278f(args, "args");
        C7238b c7238b = this.f30942d;
        C5479h c5479h = (C5479h) c7238b.f30697b;
        List[] listArr = (List[]) c7238b.f30698c;
        Method method = (Method) c7238b.f30699d;
        boolean zIsEmpty = c5479h.isEmpty();
        int i11 = c5479h.f25223b;
        int i12 = c5479h.f25222a;
        if (!zIsEmpty) {
            if (this.f30944f) {
                C7654d c7654d = new C7654d(args.length);
                for (int i13 = 0; i13 < i12; i13++) {
                    c7654d.add(args[i13]);
                }
                if (i12 <= i11) {
                    while (true) {
                        List<Method> list = listArr[i12];
                        Object obj = args[i12];
                        if (list != null) {
                            for (Method method2 : list) {
                                if (obj != null) {
                                    objM15089e2 = method2.invoke(obj, null);
                                } else {
                                    Class<?> returnType = method2.getReturnType();
                                    AbstractC6405j.m14277e(returnType, "getReturnType(...)");
                                    objM15089e2 = AbstractC6917j2.m15089e(returnType);
                                }
                                c7654d.add(objM15089e2);
                            }
                        } else {
                            c7654d.add(obj);
                        }
                        if (i12 == i11) {
                            break;
                        }
                        i12++;
                    }
                }
                int i14 = i11 + 1;
                int length = args.length - 1;
                if (i14 <= length) {
                    while (true) {
                        c7654d.add(args[i14]);
                        if (i14 == length) {
                            break;
                        }
                        i14++;
                    }
                }
                args = AbstractC7333p.m15773c(c7654d).toArray(new Object[0]);
            } else {
                int length2 = args.length;
                Object[] objArr = new Object[length2];
                for (int i15 = 0; i15 < length2; i15++) {
                    if (i15 > i11 || i12 > i15) {
                        objM15089e = args[i15];
                    } else {
                        List list2 = listArr[i15];
                        Method method3 = list2 != null ? (Method) AbstractC7332o.m15749k0(list2) : null;
                        objM15089e = args[i15];
                        if (method3 != null) {
                            if (objM15089e != null) {
                                objM15089e = method3.invoke(objM15089e, null);
                            } else {
                                Class<?> returnType2 = method3.getReturnType();
                                AbstractC6405j.m14277e(returnType2, "getReturnType(...)");
                                objM15089e = AbstractC6917j2.m15089e(returnType2);
                            }
                        }
                    }
                    objArr[i15] = objM15089e;
                }
                args = objArr;
            }
        }
        Object objCall = this.f30940b.call(args);
        return (objCall == EnumC9174a.COROUTINE_SUSPENDED || method == null || (objInvoke = method.invoke(null, objCall)) == null) ? objCall : objInvoke;
    }

    /* JADX INFO: renamed from: d */
    public final C5479h m15794d(int i11) {
        C5479h[] c5479hArr = this.f30943e;
        if (i11 >= 0 && i11 < c5479hArr.length) {
            return c5479hArr[i11];
        }
        if (c5479hArr.length == 0) {
            return new C5479h(i11, i11, 1);
        }
        int length = ((C5479h) AbstractC7329l.m15672F(c5479hArr)).f25223b + 1 + (i11 - c5479hArr.length);
        return new C5479h(length, length, 1);
    }

    @Override // mv.InterfaceC7353g
    public final Type getReturnType() {
        return this.f30940b.getReturnType();
    }
}
