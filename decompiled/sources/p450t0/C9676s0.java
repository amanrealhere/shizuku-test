package p450t0;

import kotlin.jvm.internal.AbstractC6405j;
import p600z.C12957x;

/* JADX INFO: renamed from: t0.s0 */
/* JADX INFO: loaded from: classes.dex */
public final class C9676s0 {

    /* JADX INFO: renamed from: a */
    public final C12957x f39996a;

    public /* synthetic */ C9676s0(C12957x c12957x) {
        this.f39996a = c12957x;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C9676s0) {
            return AbstractC6405j.m14274b(this.f39996a, ((C9676s0) obj).f39996a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f39996a.hashCode();
    }

    public final String toString() {
        return "MutableScatterMultiMap(map=" + this.f39996a + ')';
    }
}
