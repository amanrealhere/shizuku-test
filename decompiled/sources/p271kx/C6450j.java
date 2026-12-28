package p271kx;

import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.functions.Function1;
import p027b4.C0998f;
import p490ux.AbstractC10488k;
import p490ux.C10487j;

/* JADX INFO: renamed from: kx.j */
/* JADX INFO: loaded from: classes2.dex */
public class C6450j implements Function1 {

    /* JADX INFO: renamed from: a */
    public final C6452l f28233a;

    /* JADX INFO: renamed from: b */
    public final ConcurrentHashMap f28234b;

    /* JADX INFO: renamed from: c */
    public final Function1 f28235c;

    public C6450j(C6452l c6452l, ConcurrentHashMap concurrentHashMap, Function1 function1) {
        this.f28233a = c6452l;
        this.f28234b = concurrentHashMap;
        this.f28235c = function1;
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m14332a(int i11) {
        String str = (i11 == 3 || i11 == 4) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i11 == 3 || i11 == 4) ? 2 : 3];
        if (i11 == 1) {
            objArr[0] = "map";
        } else if (i11 == 2) {
            objArr[0] = "compute";
        } else if (i11 == 3 || i11 == 4) {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$MapBasedMemoizedFunction";
        } else {
            objArr[0] = "storageManager";
        }
        if (i11 == 3) {
            objArr[1] = "recursionDetected";
        } else if (i11 != 4) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$MapBasedMemoizedFunction";
        } else {
            objArr[1] = "raceCondition";
        }
        if (i11 != 3 && i11 != 4) {
            objArr[2] = "<init>";
        }
        String str2 = String.format(str, objArr);
        if (i11 != 3 && i11 != 4) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    /* JADX INFO: renamed from: d */
    public final AssertionError m14333d(Object obj, Object obj2) {
        AssertionError assertionError = new AssertionError("Inconsistent key detected. " + EnumC6451k.COMPUTING + " is expected, was: " + obj2 + ", most probably race condition detected on input " + obj + " under " + this.f28233a);
        C6452l.m14336e(assertionError);
        return assertionError;
    }

    /* JADX INFO: renamed from: e */
    public final AssertionError m14334e(Object obj, Object obj2) {
        AssertionError assertionError = new AssertionError("Race condition detected on input " + obj + ". Old value is " + obj2 + " under " + this.f28233a);
        C6452l.m14336e(assertionError);
        return assertionError;
    }

    /* JADX INFO: renamed from: g */
    public final AssertionError m14335g(Object obj, Throwable th2) {
        AssertionError assertionError = new AssertionError("Unable to remove " + obj + " under " + this.f28233a, th2);
        C6452l.m14336e(assertionError);
        return assertionError;
    }

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) throws Throwable {
        C6452l c6452l = this.f28233a;
        C6441a c6441a = c6452l.f28239b;
        InterfaceC6454n interfaceC6454n = c6452l.f28238a;
        ConcurrentHashMap concurrentHashMap = this.f28234b;
        Object obj2 = concurrentHashMap.get(obj);
        Object obj3 = AbstractC10488k.f41944a;
        AssertionError assertionErrorM14334e = null;
        if (obj2 != null && obj2 != EnumC6451k.COMPUTING) {
            AbstractC10488k.m19789k(obj2);
            if (obj2 == obj3) {
                return null;
            }
            return obj2;
        }
        interfaceC6454n.lock();
        try {
            Object obj4 = concurrentHashMap.get(obj);
            EnumC6451k enumC6451k = EnumC6451k.COMPUTING;
            if (obj4 == enumC6451k) {
                obj4 = EnumC6451k.RECURSION_WAS_DETECTED;
                C0998f c0998fMo14325d = c6452l.mo14325d(obj, "");
                if (c0998fMo14325d == null) {
                    m14332a(3);
                    throw null;
                }
                if (!c0998fMo14325d.f4148b) {
                    Object obj5 = c0998fMo14325d.f4149c;
                    interfaceC6454n.unlock();
                    return obj5;
                }
            }
            if (obj4 == EnumC6451k.RECURSION_WAS_DETECTED) {
                C0998f c0998fMo14325d2 = c6452l.mo14325d(obj, "");
                if (c0998fMo14325d2 == null) {
                    m14332a(3);
                    throw null;
                }
                if (!c0998fMo14325d2.f4148b) {
                    Object obj6 = c0998fMo14325d2.f4149c;
                    interfaceC6454n.unlock();
                    return obj6;
                }
            }
            if (obj4 != null) {
                AbstractC10488k.m19789k(obj4);
                Object obj7 = obj4 != obj3 ? obj4 : null;
                interfaceC6454n.unlock();
                return obj7;
            }
            try {
                concurrentHashMap.put(obj, enumC6451k);
                Object objInvoke = this.f28235c.invoke(obj);
                if (objInvoke != null) {
                    obj3 = objInvoke;
                }
                Object objPut = concurrentHashMap.put(obj, obj3);
                if (objPut == enumC6451k) {
                    interfaceC6454n.unlock();
                    return objInvoke;
                }
                assertionErrorM14334e = m14334e(obj, objPut);
                throw assertionErrorM14334e;
            } catch (Throwable th2) {
                if (AbstractC10488k.m19788i(th2)) {
                    try {
                        Object objRemove = concurrentHashMap.remove(obj);
                        if (objRemove != EnumC6451k.COMPUTING) {
                            throw m14333d(obj, objRemove);
                        }
                        throw th2;
                    } catch (Throwable th3) {
                        throw m14335g(obj, th3);
                    }
                }
                if (th2 != assertionErrorM14334e) {
                    Object objPut2 = concurrentHashMap.put(obj, new C10487j(th2));
                    if (objPut2 != EnumC6451k.COMPUTING) {
                        throw m14334e(obj, objPut2);
                    }
                    c6441a.getClass();
                    throw th2;
                }
                try {
                    concurrentHashMap.remove(obj);
                    c6441a.getClass();
                    throw th2;
                } catch (Throwable th4) {
                    throw m14335g(obj, th4);
                }
            }
            interfaceC6454n.unlock();
            throw th;
        } catch (Throwable th5) {
            interfaceC6454n.unlock();
            throw th5;
        }
    }
}
