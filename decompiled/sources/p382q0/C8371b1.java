package p382q0;

import p004a3.AbstractC0073a;
import p042c2.InterfaceC1447m;
import p079d0.InterfaceC3668r0;
import p134f0.C4462i;
import p299m1.C7064p;
import p359ow.C8055d;
import p494v2.C10644e;

/* JADX INFO: renamed from: q0.b1 */
/* JADX INFO: loaded from: classes.dex */
public final class C8371b1 implements InterfaceC3668r0 {

    /* JADX INFO: renamed from: a */
    public final boolean f35457a;

    /* JADX INFO: renamed from: b */
    public final float f35458b;

    /* JADX INFO: renamed from: c */
    public final long f35459c;

    public C8371b1(boolean z9, float f11, long j11) {
        this.f35457a = z9;
        this.f35458b = f11;
        this.f35459c = j11;
    }

    @Override // p079d0.InterfaceC3668r0
    /* JADX INFO: renamed from: a */
    public final InterfaceC1447m mo10890a(C4462i c4462i) {
        return new C8424o0(c4462i, this.f35457a, this.f35458b, new C8055d(this));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8371b1)) {
            return false;
        }
        C8371b1 c8371b1 = (C8371b1) obj;
        if (this.f35457a == c8371b1.f35457a && C10644e.m19969a(this.f35458b, c8371b1.f35458b)) {
            return C7064p.m15307c(this.f35459c, c8371b1.f35459c);
        }
        return false;
    }

    public final int hashCode() {
        int iM149a = AbstractC0073a.m149a(this.f35458b, Boolean.hashCode(this.f35457a) * 31, 961);
        int i11 = C7064p.f30211h;
        return Long.hashCode(this.f35459c) + iM149a;
    }
}
