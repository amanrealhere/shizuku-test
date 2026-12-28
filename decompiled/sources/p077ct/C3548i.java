package p077ct;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: ct.i */
/* JADX INFO: loaded from: classes2.dex */
public final class C3548i {

    /* JADX INFO: renamed from: a */
    public final ConcurrentHashMap f19362a = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a */
    public final Object m10773a(C3540a key, Function0 function0) {
        AbstractC6405j.m14278f(key, "key");
        ConcurrentHashMap concurrentHashMap = this.f19362a;
        Object obj = concurrentHashMap.get(key);
        if (obj != null) {
            return obj;
        }
        Object objInvoke = function0.invoke();
        Object objPutIfAbsent = concurrentHashMap.putIfAbsent(key, objInvoke);
        if (objPutIfAbsent != null) {
            objInvoke = objPutIfAbsent;
        }
        AbstractC6405j.m14276d(objInvoke, "null cannot be cast to non-null type T of io.ktor.util.ConcurrentSafeAttributes.computeIfAbsent");
        return objInvoke;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m10774b(C3540a key) {
        AbstractC6405j.m14278f(key, "key");
        return m10776d().containsKey(key);
    }

    /* JADX INFO: renamed from: c */
    public final Object m10775c(C3540a key) {
        AbstractC6405j.m14278f(key, "key");
        Object objM10777e = m10777e(key);
        if (objM10777e != null) {
            return objM10777e;
        }
        throw new IllegalStateException("No instance for key " + key);
    }

    /* JADX INFO: renamed from: d */
    public final Map m10776d() {
        return this.f19362a;
    }

    /* JADX INFO: renamed from: e */
    public final Object m10777e(C3540a key) {
        AbstractC6405j.m14278f(key, "key");
        return m10776d().get(key);
    }

    /* JADX INFO: renamed from: f */
    public final void m10778f(C3540a key, Object value) {
        AbstractC6405j.m14278f(key, "key");
        AbstractC6405j.m14278f(value, "value");
        m10776d().put(key, value);
    }
}
