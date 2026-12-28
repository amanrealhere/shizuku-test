package kotlin;

import java.io.Serializable;
import kotlin.jvm.internal.AbstractC6405j;
import lu.C6864m;

/* JADX INFO: loaded from: classes2.dex */
public final class Result implements Serializable {

    /* JADX INFO: renamed from: a */
    public final Object f28133a;

    public /* synthetic */ Result(Object obj) {
        this.f28133a = obj;
    }

    /* JADX INFO: renamed from: a */
    public static final Throwable m14262a(Object obj) {
        if (obj instanceof C6864m) {
            return ((C6864m) obj).f29831a;
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof Result) {
            return AbstractC6405j.m14274b(this.f28133a, ((Result) obj).f28133a);
        }
        return false;
    }

    public final int hashCode() {
        Object obj = this.f28133a;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public final String toString() {
        Object obj = this.f28133a;
        if (obj instanceof C6864m) {
            return ((C6864m) obj).toString();
        }
        return "Success(" + obj + ')';
    }
}
