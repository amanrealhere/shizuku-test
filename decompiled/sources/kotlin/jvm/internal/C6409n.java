package kotlin.jvm.internal;

/* JADX INFO: renamed from: kotlin.jvm.internal.n */
/* JADX INFO: loaded from: classes2.dex */
public final class C6409n implements InterfaceC6399d {

    /* JADX INFO: renamed from: a */
    public final Class f28150a;

    public C6409n(Class jClass) {
        AbstractC6405j.m14278f(jClass, "jClass");
        this.f28150a = jClass;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C6409n) {
            return AbstractC6405j.m14274b(this.f28150a, ((C6409n) obj).f28150a);
        }
        return false;
    }

    @Override // kotlin.jvm.internal.InterfaceC6399d
    /* JADX INFO: renamed from: f */
    public final Class mo14264f() {
        return this.f28150a;
    }

    public final int hashCode() {
        return this.f28150a.hashCode();
    }

    public final String toString() {
        return this.f28150a.toString() + " (Kotlin reflection is not available)";
    }
}
