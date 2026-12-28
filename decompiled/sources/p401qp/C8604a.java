package p401qp;

import p004a3.AbstractC0073a;

/* JADX INFO: renamed from: qp.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C8604a {
    public final boolean equals(Object obj) {
        return this == obj || (obj instanceof C8604a);
    }

    public final int hashCode() {
        return Long.hashCode(1800L) + AbstractC0073a.m153e(Integer.hashCode(16) * 31, 600L, 31);
    }

    public final String toString() {
        return "ReusePolicy(hardcap=16, idleTimeoutSeconds=600, absoluteTimeoutSeconds=1800)";
    }
}
