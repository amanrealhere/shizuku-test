package lu;

import java.io.Serializable;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: lu.n */
/* JADX INFO: loaded from: classes2.dex */
public final class C6865n implements Lazy, Serializable {

    /* JADX INFO: renamed from: c */
    public static final AtomicReferenceFieldUpdater f29832c = AtomicReferenceFieldUpdater.newUpdater(C6865n.class, Object.class, "b");

    /* JADX INFO: renamed from: a */
    public volatile Function0 f29833a;

    /* JADX INFO: renamed from: b */
    public volatile Object f29834b;

    @Override // kotlin.Lazy
    /* JADX INFO: renamed from: b */
    public final boolean mo429b() {
        return this.f29834b != C6874w.f29847a;
    }

    @Override // kotlin.Lazy
    public final Object getValue() {
        Object obj = this.f29834b;
        C6874w c6874w = C6874w.f29847a;
        if (obj != c6874w) {
            return obj;
        }
        Function0 function0 = this.f29833a;
        if (function0 != null) {
            Object objInvoke = function0.invoke();
            if (f29832c.compareAndSet(this, c6874w, objInvoke)) {
                this.f29833a = null;
                return objInvoke;
            }
        }
        return this.f29834b;
    }

    public final String toString() {
        return mo429b() ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
