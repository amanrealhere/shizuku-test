package p106dy;

import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: dy.o */
/* JADX INFO: loaded from: classes2.dex */
public final class C4066o extends C4067p {

    /* JADX INFO: renamed from: a */
    public final Throwable f20955a;

    public C4066o(Throwable th2) {
        this.f20955a = th2;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C4066o) {
            return AbstractC6405j.m14274b(this.f20955a, ((C4066o) obj).f20955a);
        }
        return false;
    }

    public final int hashCode() {
        Throwable th2 = this.f20955a;
        if (th2 != null) {
            return th2.hashCode();
        }
        return 0;
    }

    @Override // p106dy.C4067p
    public final String toString() {
        return "Closed(" + this.f20955a + ')';
    }
}
