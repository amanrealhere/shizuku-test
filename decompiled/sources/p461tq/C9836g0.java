package p461tq;

import com.samsung.android.ocr.AbstractC2834b;

/* JADX INFO: renamed from: tq.g0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C9836g0 {

    /* JADX INFO: renamed from: a */
    public final int f40343a;

    /* JADX INFO: renamed from: b */
    public final int f40344b;

    /* JADX INFO: renamed from: c */
    public final int f40345c;

    /* JADX INFO: renamed from: d */
    public final int f40346d;

    public C9836g0(int i11, int i12, int i13, int i14) {
        this.f40343a = i11;
        this.f40344b = i12;
        this.f40345c = i13;
        this.f40346d = i14;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9836g0)) {
            return false;
        }
        C9836g0 c9836g0 = (C9836g0) obj;
        return this.f40343a == c9836g0.f40343a && this.f40344b == c9836g0.f40344b && this.f40345c == c9836g0.f40345c && this.f40346d == c9836g0.f40346d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f40346d) + AbstractC2834b.m8485b(this.f40345c, AbstractC2834b.m8485b(this.f40344b, Integer.hashCode(this.f40343a) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sbM8502s = AbstractC2834b.m8502s("PendingCheckpointDrainResult(proven=", ", disproved=", ", retryable=", this.f40343a, this.f40344b);
        sbM8502s.append(this.f40345c);
        sbM8502s.append(", expired=");
        sbM8502s.append(this.f40346d);
        sbM8502s.append(")");
        return sbM8502s.toString();
    }
}
