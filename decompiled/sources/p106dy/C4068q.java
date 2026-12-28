package p106dy;

import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: dy.q */
/* JADX INFO: loaded from: classes2.dex */
public final class C4068q {

    /* JADX INFO: renamed from: b */
    public static final C4067p f20956b = new C4067p();

    /* JADX INFO: renamed from: a */
    public final Object f20957a;

    /* JADX INFO: renamed from: a */
    public static final Throwable m11509a(Object obj) {
        C4066o c4066o = obj instanceof C4066o ? (C4066o) obj : null;
        if (c4066o != null) {
            return c4066o.f20955a;
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static final Object m11510b(Object obj) {
        if (obj instanceof C4067p) {
            return null;
        }
        return obj;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C4068q) {
            return AbstractC6405j.m14274b(this.f20957a, ((C4068q) obj).f20957a);
        }
        return false;
    }

    public final int hashCode() {
        Object obj = this.f20957a;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public final String toString() {
        Object obj = this.f20957a;
        if (obj instanceof C4066o) {
            return ((C4066o) obj).toString();
        }
        return "Value(" + obj + ')';
    }
}
