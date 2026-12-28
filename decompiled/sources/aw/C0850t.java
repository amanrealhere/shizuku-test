package aw;

import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: aw.t */
/* JADX INFO: loaded from: classes2.dex */
public final class C0850t extends AbstractC0837m0 {

    /* JADX INFO: renamed from: a */
    public final C0848s f3850a;

    public C0850t(C0848s c0848s) {
        this.f3850a = c0848s;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0850t) && AbstractC6405j.m14274b(this.f3850a, ((C0850t) obj).f3850a);
    }

    public final int hashCode() {
        return this.f3850a.hashCode();
    }

    public final String toString() {
        return "AnnotationValue(" + this.f3850a + ')';
    }
}
