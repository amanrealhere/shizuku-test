package p139f5;

import p028b5.C1010c0;

/* JADX INFO: renamed from: f5.q0 */
/* JADX INFO: loaded from: classes.dex */
public final class C4601q0 {

    /* JADX INFO: renamed from: a */
    public final C1010c0 f22666a;

    /* JADX INFO: renamed from: b */
    public final long f22667b;

    /* JADX INFO: renamed from: c */
    public final long f22668c;

    public C4601q0(C1010c0 c1010c0, long j11, long j12) {
        this.f22666a = c1010c0;
        this.f22667b = j11;
        this.f22668c = j12;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4601q0)) {
            return false;
        }
        C4601q0 c4601q0 = (C4601q0) obj;
        return this.f22667b == c4601q0.f22667b && this.f22666a.equals(c4601q0.f22666a) && this.f22668c == c4601q0.f22668c;
    }

    public final int hashCode() {
        long j11 = this.f22667b;
        int iHashCode = (this.f22666a.hashCode() + ((217 + ((int) (j11 ^ (j11 >>> 32)))) * 31)) * 31;
        long j12 = this.f22668c;
        return iHashCode + ((int) ((j12 >>> 32) ^ j12));
    }
}
