package p564xv;

import java.lang.reflect.Type;
import java.util.Iterator;
import kotlin.jvm.internal.AbstractC6405j;
import p294lw.InterfaceC6970d;
import p489uw.C10470c;
import p578y9.AbstractC12670uf;

/* JADX INFO: renamed from: xv.b0 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC12106b0 implements InterfaceC6970d {
    @Override // p294lw.InterfaceC6968b
    /* JADX INFO: renamed from: a */
    public C12111e mo15116a(C10470c fqName) {
        Object next;
        AbstractC6405j.m14278f(fqName, "fqName");
        Iterator it = getAnnotations().iterator();
        while (it.hasNext()) {
            next = it.next();
            if (AbstractC6405j.m14274b(AbstractC12109d.m21542a(AbstractC12670uf.m22192b(AbstractC12670uf.m22191a(((C12111e) next).f46045a))).m19754a(), fqName)) {
                return (C12111e) next;
            }
        }
        next = null;
        return (C12111e) next;
    }

    /* JADX INFO: renamed from: b */
    public abstract Type mo21541b();

    public final boolean equals(Object obj) {
        return (obj instanceof AbstractC12106b0) && AbstractC6405j.m14274b(mo21541b(), ((AbstractC12106b0) obj).mo21541b());
    }

    public final int hashCode() {
        return mo21541b().hashCode();
    }

    public final String toString() {
        return getClass().getName() + ": " + mo21541b();
    }
}
