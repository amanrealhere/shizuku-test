package androidx.lifecycle;

import java.lang.reflect.Method;

/* JADX INFO: renamed from: androidx.lifecycle.c */
/* JADX INFO: loaded from: classes.dex */
public final class C0523c {

    /* JADX INFO: renamed from: a */
    public final int f2122a;

    /* JADX INFO: renamed from: b */
    public final Method f2123b;

    public C0523c(Method method, int i11) {
        this.f2122a = i11;
        this.f2123b = method;
        method.setAccessible(true);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0523c)) {
            return false;
        }
        C0523c c0523c = (C0523c) obj;
        return this.f2122a == c0523c.f2122a && this.f2123b.getName().equals(c0523c.f2123b.getName());
    }

    public final int hashCode() {
        return this.f2123b.getName().hashCode() + (this.f2122a * 31);
    }
}
