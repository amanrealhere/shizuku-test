package lu;

import java.io.Serializable;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: lu.m */
/* JADX INFO: loaded from: classes2.dex */
public final class C6864m implements Serializable {

    /* JADX INFO: renamed from: a */
    public final Throwable f29831a;

    public C6864m(Throwable exception) {
        AbstractC6405j.m14278f(exception, "exception");
        this.f29831a = exception;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C6864m) {
            return AbstractC6405j.m14274b(this.f29831a, ((C6864m) obj).f29831a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f29831a.hashCode();
    }

    public final String toString() {
        return "Failure(" + this.f29831a + ')';
    }
}
