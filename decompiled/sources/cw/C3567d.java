package cw;

import kotlin.jvm.internal.AbstractC6405j;
import kotlin.reflect.KClass;
import p578y9.AbstractC12670uf;

/* JADX INFO: renamed from: cw.d */
/* JADX INFO: loaded from: classes2.dex */
public final class C3567d {

    /* JADX INFO: renamed from: a */
    public final KClass f19400a;

    public C3567d(KClass klass) {
        AbstractC6405j.m14278f(klass, "klass");
        this.f19400a = klass;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C3567d) {
            return AbstractC6405j.m14274b(this.f19400a, ((C3567d) obj).f19400a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f19400a.hashCode();
    }

    public final String toString() {
        return AbstractC12670uf.m22192b(this.f19400a).getName();
    }
}
