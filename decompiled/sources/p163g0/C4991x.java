package p163g0;

import kotlin.jvm.internal.AbstractC6405j;
import p494v2.EnumC10649j;
import p494v2.InterfaceC10641b;

/* JADX INFO: renamed from: g0.x */
/* JADX INFO: loaded from: classes.dex */
public final class C4991x implements InterfaceC4996z0 {

    /* JADX INFO: renamed from: a */
    public final InterfaceC4996z0 f23562a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC4996z0 f23563b;

    public C4991x(InterfaceC4996z0 interfaceC4996z0, InterfaceC4996z0 interfaceC4996z1) {
        this.f23562a = interfaceC4996z0;
        this.f23563b = interfaceC4996z1;
    }

    @Override // p163g0.InterfaceC4996z0
    /* JADX INFO: renamed from: a */
    public final int mo12374a(InterfaceC10641b interfaceC10641b, EnumC10649j enumC10649j) {
        int iMo12374a = this.f23562a.mo12374a(interfaceC10641b, enumC10649j) - this.f23563b.mo12374a(interfaceC10641b, enumC10649j);
        if (iMo12374a < 0) {
            return 0;
        }
        return iMo12374a;
    }

    @Override // p163g0.InterfaceC4996z0
    /* JADX INFO: renamed from: b */
    public final int mo12375b(InterfaceC10641b interfaceC10641b, EnumC10649j enumC10649j) {
        int iMo12375b = this.f23562a.mo12375b(interfaceC10641b, enumC10649j) - this.f23563b.mo12375b(interfaceC10641b, enumC10649j);
        if (iMo12375b < 0) {
            return 0;
        }
        return iMo12375b;
    }

    @Override // p163g0.InterfaceC4996z0
    /* JADX INFO: renamed from: c */
    public final int mo12376c(InterfaceC10641b interfaceC10641b) {
        int iMo12376c = this.f23562a.mo12376c(interfaceC10641b) - this.f23563b.mo12376c(interfaceC10641b);
        if (iMo12376c < 0) {
            return 0;
        }
        return iMo12376c;
    }

    @Override // p163g0.InterfaceC4996z0
    /* JADX INFO: renamed from: d */
    public final int mo12377d(InterfaceC10641b interfaceC10641b) {
        int iMo12377d = this.f23562a.mo12377d(interfaceC10641b) - this.f23563b.mo12377d(interfaceC10641b);
        if (iMo12377d < 0) {
            return 0;
        }
        return iMo12377d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4991x)) {
            return false;
        }
        C4991x c4991x = (C4991x) obj;
        return AbstractC6405j.m14274b(c4991x.f23562a, this.f23562a) && AbstractC6405j.m14274b(c4991x.f23563b, this.f23563b);
    }

    public final int hashCode() {
        return this.f23563b.hashCode() + (this.f23562a.hashCode() * 31);
    }

    public final String toString() {
        return "(" + this.f23562a + " - " + this.f23563b + ')';
    }
}
