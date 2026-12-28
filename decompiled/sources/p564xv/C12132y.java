package p564xv;

import java.util.Collection;
import kotlin.jvm.internal.AbstractC6405j;
import mu.C7339v;
import p294lw.InterfaceC6968b;
import p489uw.C10470c;

/* JADX INFO: renamed from: xv.y */
/* JADX INFO: loaded from: classes2.dex */
public final class C12132y extends AbstractC12126s implements InterfaceC6968b {

    /* JADX INFO: renamed from: a */
    public final C10470c f46067a;

    public C12132y(C10470c fqName) {
        AbstractC6405j.m14278f(fqName, "fqName");
        this.f46067a = fqName;
    }

    @Override // p294lw.InterfaceC6968b
    /* JADX INFO: renamed from: a */
    public final C12111e mo15116a(C10470c fqName) {
        AbstractC6405j.m14278f(fqName, "fqName");
        return null;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C12132y) {
            return AbstractC6405j.m14274b(this.f46067a, ((C12132y) obj).f46067a);
        }
        return false;
    }

    @Override // p294lw.InterfaceC6968b
    public final /* bridge */ /* synthetic */ Collection getAnnotations() {
        return C7339v.f30921a;
    }

    public final int hashCode() {
        return this.f46067a.hashCode();
    }

    public final String toString() {
        return C12132y.class.getName() + ": " + this.f46067a;
    }
}
