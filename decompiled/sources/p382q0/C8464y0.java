package p382q0;

import p299m1.C7064p;

/* JADX INFO: renamed from: q0.y0 */
/* JADX INFO: loaded from: classes.dex */
public final class C8464y0 {

    /* JADX INFO: renamed from: a */
    public final long f35914a = C7064p.f30210g;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C8464y0) {
            return C7064p.m15307c(this.f35914a, ((C8464y0) obj).f35914a);
        }
        return false;
    }

    public final int hashCode() {
        int i11 = C7064p.f30211h;
        return Long.hashCode(this.f35914a) * 31;
    }

    public final String toString() {
        return "RippleConfiguration(color=" + ((Object) C7064p.m15313i(this.f35914a)) + ", rippleAlpha=null)";
    }
}
