package p295lx;

import kotlin.jvm.internal.AbstractC6405j;
import sv.InterfaceC9542h;

/* JADX INFO: renamed from: lx.h */
/* JADX INFO: loaded from: classes2.dex */
public final class C6990h {

    /* JADX INFO: renamed from: a */
    public final InterfaceC9542h f30069a;

    public C6990h(InterfaceC9542h annotations) {
        AbstractC6405j.m14278f(annotations, "annotations");
        this.f30069a = annotations;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C6990h) {
            return AbstractC6405j.m14274b(((C6990h) obj).f30069a, this.f30069a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f30069a.hashCode();
    }
}
