package lu;

import java.io.Serializable;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: lu.o */
/* JADX INFO: loaded from: classes2.dex */
public final class C6866o implements Lazy, Serializable {

    /* JADX INFO: renamed from: a */
    public Function0 f29835a;

    /* JADX INFO: renamed from: b */
    public volatile Object f29836b;

    /* JADX INFO: renamed from: c */
    public final Object f29837c;

    public C6866o(Function0 initializer) {
        AbstractC6405j.m14278f(initializer, "initializer");
        this.f29835a = initializer;
        this.f29836b = C6874w.f29847a;
        this.f29837c = this;
    }

    @Override // kotlin.Lazy
    /* JADX INFO: renamed from: b */
    public final boolean mo429b() {
        return this.f29836b != C6874w.f29847a;
    }

    @Override // kotlin.Lazy
    public final Object getValue() {
        Object objInvoke;
        Object obj = this.f29836b;
        C6874w c6874w = C6874w.f29847a;
        if (obj != c6874w) {
            return obj;
        }
        synchronized (this.f29837c) {
            objInvoke = this.f29836b;
            if (objInvoke == c6874w) {
                Function0 function0 = this.f29835a;
                AbstractC6405j.m14275c(function0);
                objInvoke = function0.invoke();
                this.f29836b = objInvoke;
                this.f29835a = null;
            }
        }
        return objInvoke;
    }

    public final String toString() {
        return mo429b() ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
