package p522w9;

import kotlin.jvm.internal.AbstractC6405j;
import lu.C6864m;

/* JADX INFO: renamed from: w9.qe */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC11267qe {
    /* JADX INFO: renamed from: a */
    public static final C6864m m20541a(Throwable exception) {
        AbstractC6405j.m14278f(exception, "exception");
        return new C6864m(exception);
    }

    /* JADX INFO: renamed from: b */
    public static final void m20542b(Object obj) {
        if (obj instanceof C6864m) {
            throw ((C6864m) obj).f29831a;
        }
    }
}
