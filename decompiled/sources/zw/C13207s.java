package zw;

import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: zw.s */
/* JADX INFO: loaded from: classes2.dex */
public final class C13207s extends AbstractC13208t {

    /* JADX INFO: renamed from: a */
    public final C13194f f48439a;

    public C13207s(C13194f c13194f) {
        this.f48439a = c13194f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C13207s) && AbstractC6405j.m14274b(this.f48439a, ((C13207s) obj).f48439a);
    }

    public final int hashCode() {
        return this.f48439a.hashCode();
    }

    public final String toString() {
        return "NormalClass(value=" + this.f48439a + ')';
    }
}
