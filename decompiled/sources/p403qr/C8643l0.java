package p403qr;

import p430rr.C8977a4;
import p578y9.AbstractC12580pf;

/* JADX INFO: renamed from: qr.l0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C8643l0 extends AbstractC8652o0 {

    /* JADX INFO: renamed from: a */
    public final C8646m0 f36397a;

    public C8643l0(C8646m0 c8646m0) {
        AbstractC12580pf.m22112i(c8646m0, "result");
        this.f36397a = c8646m0;
    }

    @Override // p403qr.AbstractC8652o0
    /* JADX INFO: renamed from: a */
    public final C8646m0 mo17808a(C8977a4 c8977a4) {
        return this.f36397a;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C8643l0) {
            return this.f36397a.equals(((C8643l0) obj).f36397a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f36397a.hashCode();
    }

    public final String toString() {
        return "FixedResultPicker(" + this.f36397a + ")";
    }
}
