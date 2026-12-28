package p559xq;

import java.util.List;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: xq.l */
/* JADX INFO: loaded from: classes2.dex */
public final class C12072l {

    /* JADX INFO: renamed from: a */
    public final List f45951a;

    public C12072l(List list) {
        this.f45951a = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C12072l) {
            return Double.compare(2.0d, 2.0d) == 0 && this.f45951a.equals(((C12072l) obj).f45951a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f45951a.hashCode() + ((Double.hashCode(2.0d) + (((((Integer.hashCode(3) * 31) + 1475932) * 31) + 1696) * 31)) * 31);
    }

    public final String toString() {
        return AbstractC8471a.m17549j("RetryPolicy(maxAttempts=3, initialBackoff=0.5s, maxBackoff=3s, backoffMultiplier=2.0, retryableStatusCodes=", ")", this.f45951a);
    }
}
