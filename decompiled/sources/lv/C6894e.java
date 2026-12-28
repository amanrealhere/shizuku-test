package lv;

import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.reflect.KClass;
import p330ny.InterfaceC7696a;
import p434ry.C9308k;
import p434ry.InterfaceC9313l1;
import p578y9.AbstractC12670uf;

/* JADX INFO: renamed from: lv.e */
/* JADX INFO: loaded from: classes2.dex */
public final class C6894e implements InterfaceC9313l1 {

    /* JADX INFO: renamed from: a */
    public final Function1 f29904a;

    /* JADX INFO: renamed from: b */
    public final ConcurrentHashMap f29905b;

    public C6894e(int i11, Function1 function1) {
        switch (i11) {
            case 1:
                this.f29904a = function1;
                this.f29905b = new ConcurrentHashMap();
                break;
            default:
                this.f29904a = function1;
                this.f29905b = new ConcurrentHashMap();
                break;
        }
    }

    /* JADX INFO: renamed from: a */
    public Object m15069a(Class key) {
        AbstractC6405j.m14278f(key, "key");
        ConcurrentHashMap concurrentHashMap = this.f29905b;
        Object obj = concurrentHashMap.get(key);
        if (obj != null) {
            return obj;
        }
        Object objInvoke = this.f29904a.invoke(key);
        Object objPutIfAbsent = concurrentHashMap.putIfAbsent(key, objInvoke);
        return objPutIfAbsent == null ? objInvoke : objPutIfAbsent;
    }

    @Override // p434ry.InterfaceC9313l1
    /* JADX INFO: renamed from: f */
    public InterfaceC7696a mo15070f(KClass kClass) {
        Object objPutIfAbsent;
        Class clsM22192b = AbstractC12670uf.m22192b(kClass);
        ConcurrentHashMap concurrentHashMap = this.f29905b;
        Object c9308k = concurrentHashMap.get(clsM22192b);
        if (c9308k == null && (objPutIfAbsent = concurrentHashMap.putIfAbsent(clsM22192b, (c9308k = new C9308k((InterfaceC7696a) this.f29904a.invoke(kClass))))) != null) {
            c9308k = objPutIfAbsent;
        }
        return ((C9308k) c9308k).f38302a;
    }
}
