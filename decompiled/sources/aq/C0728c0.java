package aq;

import p021ay.C0919r;

/* JADX INFO: renamed from: aq.c0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C0728c0 extends AbstractC0738h0 {

    /* JADX INFO: renamed from: a */
    public final C0919r f3524a;

    public C0728c0(C0919r c0919r) {
        this.f3524a = c0919r;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0728c0) && this.f3524a.equals(((C0728c0) obj).f3524a);
    }

    public final int hashCode() {
        return this.f3524a.hashCode();
    }

    public final String toString() {
        return "Flush(completion=" + this.f3524a + ")";
    }
}
