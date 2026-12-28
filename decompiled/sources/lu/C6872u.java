package lu;

import p522w9.AbstractC11286re;

/* JADX INFO: renamed from: lu.u */
/* JADX INFO: loaded from: classes2.dex */
public final class C6872u implements Comparable {

    /* JADX INFO: renamed from: a */
    public final long f29845a;

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        long j11 = ((C6872u) obj).f29845a;
        long j12 = this.f29845a ^ Long.MIN_VALUE;
        long j13 = j11 ^ Long.MIN_VALUE;
        if (j12 < j13) {
            return -1;
        }
        return j12 == j13 ? 0 : 1;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C6872u) {
            return this.f29845a == ((C6872u) obj).f29845a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f29845a);
    }

    public final String toString() {
        return AbstractC11286re.m20549b(10, this.f29845a);
    }
}
