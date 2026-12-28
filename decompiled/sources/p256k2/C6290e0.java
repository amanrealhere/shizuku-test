package p256k2;

import kotlin.jvm.internal.AbstractC6405j;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: k2.e0 */
/* JADX INFO: loaded from: classes.dex */
public final class C6290e0 {

    /* JADX INFO: renamed from: a */
    public final String f27786a;

    public C6290e0(String str) {
        this.f27786a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C6290e0) {
            return AbstractC6405j.m14274b(this.f27786a, ((C6290e0) obj).f27786a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f27786a.hashCode();
    }

    public final String toString() {
        return AbstractC8471a.m17550k(new StringBuilder("UrlAnnotation(url="), this.f27786a, ')');
    }
}
