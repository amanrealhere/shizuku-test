package p422rc;

import java.lang.reflect.Method;
import java.util.Arrays;

/* JADX INFO: renamed from: rc.a */
/* JADX INFO: loaded from: classes.dex */
public final class C8947a {

    /* JADX INFO: renamed from: a */
    public final String f37236a;

    /* JADX INFO: renamed from: b */
    public final Class[] f37237b;

    /* JADX INFO: renamed from: c */
    public final Class f37238c;

    /* JADX INFO: renamed from: d */
    public final Method f37239d;

    public C8947a(Method method) {
        this.f37239d = method;
        this.f37236a = method.getName();
        this.f37237b = method.getParameterTypes();
        this.f37238c = method.getReturnType();
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C8947a) {
            C8947a c8947a = (C8947a) obj;
            if (this.f37236a.equals(c8947a.f37236a) && this.f37238c.equals(c8947a.f37238c) && Arrays.equals(this.f37237b, c8947a.f37237b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = this.f37236a.hashCode() + 544;
        int iHashCode2 = this.f37238c.hashCode() + (iHashCode * 31) + iHashCode;
        return (iHashCode2 * 31) + Arrays.hashCode(this.f37237b) + iHashCode2;
    }
}
