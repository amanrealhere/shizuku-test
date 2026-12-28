package p163g0;

import kotlin.jvm.internal.AbstractC6405j;
import p494v2.EnumC10649j;
import p494v2.InterfaceC10641b;

/* JADX INFO: renamed from: g0.w0 */
/* JADX INFO: loaded from: classes.dex */
public final class C4990w0 implements InterfaceC4996z0 {

    /* JADX INFO: renamed from: a */
    public final InterfaceC4996z0 f23560a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC4996z0 f23561b;

    public C4990w0(InterfaceC4996z0 interfaceC4996z0, InterfaceC4996z0 interfaceC4996z1) {
        this.f23560a = interfaceC4996z0;
        this.f23561b = interfaceC4996z1;
    }

    @Override // p163g0.InterfaceC4996z0
    /* JADX INFO: renamed from: a */
    public final int mo12374a(InterfaceC10641b interfaceC10641b, EnumC10649j enumC10649j) {
        return Math.max(this.f23560a.mo12374a(interfaceC10641b, enumC10649j), this.f23561b.mo12374a(interfaceC10641b, enumC10649j));
    }

    @Override // p163g0.InterfaceC4996z0
    /* JADX INFO: renamed from: b */
    public final int mo12375b(InterfaceC10641b interfaceC10641b, EnumC10649j enumC10649j) {
        return Math.max(this.f23560a.mo12375b(interfaceC10641b, enumC10649j), this.f23561b.mo12375b(interfaceC10641b, enumC10649j));
    }

    @Override // p163g0.InterfaceC4996z0
    /* JADX INFO: renamed from: c */
    public final int mo12376c(InterfaceC10641b interfaceC10641b) {
        return Math.max(this.f23560a.mo12376c(interfaceC10641b), this.f23561b.mo12376c(interfaceC10641b));
    }

    @Override // p163g0.InterfaceC4996z0
    /* JADX INFO: renamed from: d */
    public final int mo12377d(InterfaceC10641b interfaceC10641b) {
        return Math.max(this.f23560a.mo12377d(interfaceC10641b), this.f23561b.mo12377d(interfaceC10641b));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4990w0)) {
            return false;
        }
        C4990w0 c4990w0 = (C4990w0) obj;
        return AbstractC6405j.m14274b(c4990w0.f23560a, this.f23560a) && AbstractC6405j.m14274b(c4990w0.f23561b, this.f23561b);
    }

    public final int hashCode() {
        return (this.f23561b.hashCode() * 31) + this.f23560a.hashCode();
    }

    public final String toString() {
        return "(" + this.f23560a + " ∪ " + this.f23561b + ')';
    }
}
