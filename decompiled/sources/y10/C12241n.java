package y10;

import ac.C0222h;
import java.security.cert.CertPathParameters;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: renamed from: y10.n */
/* JADX INFO: loaded from: classes2.dex */
public final class C12241n implements CertPathParameters {

    /* JADX INFO: renamed from: a */
    public final C12242o f46430a;

    /* JADX INFO: renamed from: b */
    public final Set f46431b;

    /* JADX INFO: renamed from: c */
    public final int f46432c;

    public C12241n(C0222h c0222h) {
        this.f46430a = (C12242o) c0222h.f677c;
        this.f46431b = Collections.unmodifiableSet((HashSet) c0222h.f678d);
        this.f46432c = c0222h.f676b;
    }

    @Override // java.security.cert.CertPathParameters
    public final Object clone() {
        return this;
    }
}
