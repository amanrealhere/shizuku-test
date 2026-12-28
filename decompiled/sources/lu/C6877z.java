package lu;

import java.io.Serializable;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: lu.z */
/* JADX INFO: loaded from: classes2.dex */
public final class C6877z implements Lazy, Serializable {

    /* JADX INFO: renamed from: a */
    public Function0 f29850a;

    /* JADX INFO: renamed from: b */
    public Object f29851b;

    @Override // kotlin.Lazy
    /* JADX INFO: renamed from: b */
    public final boolean mo429b() {
        return this.f29851b != C6874w.f29847a;
    }

    @Override // kotlin.Lazy
    public final Object getValue() {
        if (this.f29851b == C6874w.f29847a) {
            Function0 function0 = this.f29850a;
            AbstractC6405j.m14275c(function0);
            this.f29851b = function0.invoke();
            this.f29850a = null;
        }
        return this.f29851b;
    }

    public final String toString() {
        return mo429b() ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
