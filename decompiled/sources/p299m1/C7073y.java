package p299m1;

import kotlin.jvm.internal.AbstractC6405j;
import p274l1.C6519d;

/* JADX INFO: renamed from: m1.y */
/* JADX INFO: loaded from: classes.dex */
public final class C7073y extends AbstractC7038a0 {

    /* JADX INFO: renamed from: a */
    public final C6519d f30221a;

    public C7073y(C6519d c6519d) {
        this.f30221a = c6519d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C7073y) {
            return AbstractC6405j.m14274b(this.f30221a, ((C7073y) obj).f30221a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f30221a.hashCode();
    }
}
