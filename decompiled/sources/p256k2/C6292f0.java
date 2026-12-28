package p256k2;

import kotlin.jvm.internal.AbstractC6405j;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: k2.f0 */
/* JADX INFO: loaded from: classes.dex */
public final class C6292f0 {

    /* JADX INFO: renamed from: a */
    public final String f27789a;

    public C6292f0(String str) {
        this.f27789a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C6292f0) {
            return AbstractC6405j.m14274b(this.f27789a, ((C6292f0) obj).f27789a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f27789a.hashCode();
    }

    public final String toString() {
        return AbstractC8471a.m17550k(new StringBuilder("VerbatimTtsAnnotation(verbatim="), this.f27789a, ')');
    }
}
