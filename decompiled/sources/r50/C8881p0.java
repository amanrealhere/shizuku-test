package r50;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.reflect.KClass;
import p504vm.C10762a;
import p520w6.C10934b;

/* JADX INFO: renamed from: r50.p0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C8881p0 implements InvocationHandler {

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ int f37027g;

    /* JADX INFO: renamed from: h */
    public final Object f37028h;

    /* JADX INFO: renamed from: i */
    public final Object f37029i;

    public C8881p0(KClass clazz, C10934b c10934b) {
        this.f37027g = 1;
        AbstractC6405j.m14278f(clazz, "clazz");
        this.f37028h = clazz;
        this.f37029i = c10934b;
    }

    /* JADX WARN: Code duplicated, block: B:87:0x0151 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:90:0x0160 A[SYNTHETIC] */
    @Override // java.lang.reflect.InvocationHandler
    public final Object invoke(Object obj, Method method, Object[] objArr) {
        AbstractC8880p abstractC8880pM18149b;
        Object obj2;
        switch (this.f37027g) {
            case 0:
                if (method.getDeclaringClass() == Object.class) {
                    return method.invoke(this, objArr);
                }
                if (objArr == null) {
                    objArr = (Object[]) this.f37028h;
                }
                Object[] objArr2 = objArr;
                C8850a c8850a = AbstractC8867i0.f36959b;
                if (c8850a.mo18133e(method)) {
                    return c8850a.mo18132d(obj, method, objArr2);
                }
                C10762a c10762a = (C10762a) this.f37029i;
                while (true) {
                    Object objPutIfAbsent = ((ConcurrentHashMap) c10762a.f42934b).get(method);
                    if (objPutIfAbsent instanceof AbstractC8880p) {
                        abstractC8880pM18149b = (AbstractC8880p) objPutIfAbsent;
                    } else if (objPutIfAbsent == null) {
                        Object obj3 = new Object();
                        synchronized (obj3) {
                            try {
                                objPutIfAbsent = ((ConcurrentHashMap) c10762a.f42934b).putIfAbsent(method, obj3);
                                if (objPutIfAbsent == null) {
                                    try {
                                        abstractC8880pM18149b = AbstractC8880p.m18149b(c10762a, method);
                                        ((ConcurrentHashMap) c10762a.f42934b).put(method, abstractC8880pM18149b);
                                    } catch (Throwable th2) {
                                        ((ConcurrentHashMap) c10762a.f42934b).remove(method);
                                        throw th2;
                                    }
                                } else {
                                    synchronized (objPutIfAbsent) {
                                        try {
                                            obj2 = ((ConcurrentHashMap) c10762a.f42934b).get(method);
                                            if (obj2 == null) {
                                                AbstractC8880p abstractC8880p = (AbstractC8880p) obj2;
                                            }
                                        } catch (Throwable th3) {
                                            throw th3;
                                        }
                                    }
                                    abstractC8880pM18149b = abstractC8880p;
                                }
                            } catch (Throwable th4) {
                                throw th4;
                            }
                        }
                    } else {
                        synchronized (objPutIfAbsent) {
                            obj2 = ((ConcurrentHashMap) c10762a.f42934b).get(method);
                            if (obj2 == null) {
                                AbstractC8880p abstractC8880p2 = (AbstractC8880p) obj2;
                                abstractC8880pM18149b = abstractC8880p2;
                            }
                        }
                    }
                }
                return abstractC8880pM18149b.mo18148a(new C8892x(abstractC8880pM18149b.f37024a, obj, objArr2, abstractC8880pM18149b.f37025b, abstractC8880pM18149b.f37026c), objArr2);
            default:
                C10934b c10934b = (C10934b) this.f37029i;
                AbstractC6405j.m14278f(obj, "obj");
                AbstractC6405j.m14278f(method, "method");
                if (AbstractC6405j.m14274b(method.getName(), "accept") && objArr != null && objArr.length == 1) {
                    KClass kClass = (KClass) this.f37028h;
                    Object obj4 = objArr[0];
                    AbstractC6405j.m14278f(kClass, "<this>");
                    if (kClass.mo14270n(obj4)) {
                        AbstractC6405j.m14276d(obj4, "null cannot be cast to non-null type T of kotlin.reflect.KClasses.cast");
                        c10934b.invoke(obj4);
                        return Unit.f28134a;
                    }
                    throw new ClassCastException("Value cannot be cast to " + kClass.mo14266i());
                }
                if (AbstractC6405j.m14274b(method.getName(), "equals") && method.getReturnType().equals(Boolean.TYPE) && objArr != null && objArr.length == 1) {
                    return Boolean.valueOf(obj == objArr[0]);
                }
                if (AbstractC6405j.m14274b(method.getName(), "hashCode") && method.getReturnType().equals(Integer.TYPE) && objArr == null) {
                    return Integer.valueOf(c10934b.hashCode());
                }
                if (AbstractC6405j.m14274b(method.getName(), "toString") && method.getReturnType().equals(String.class) && objArr == null) {
                    return c10934b.toString();
                }
                throw new UnsupportedOperationException("Unexpected method call object:" + obj + ", method: " + method + ", args: " + objArr);
        }
    }

    public C8881p0(C10762a c10762a) {
        this.f37027g = 0;
        this.f37029i = c10762a;
        this.f37028h = new Object[0];
    }
}
