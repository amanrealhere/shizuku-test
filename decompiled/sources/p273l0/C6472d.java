package p273l0;

import kotlin.jvm.internal.AbstractC6405j;
import p004a3.AbstractC0073a;
import p274l1.C6519d;
import p274l1.C6520e;
import p274l1.C6521f;
import p299m1.AbstractC7038a0;
import p299m1.C7073y;
import p299m1.C7074z;
import p299m1.InterfaceC7052h0;
import p494v2.EnumC10649j;
import p494v2.InterfaceC10641b;
import p522w9.AbstractC11209nd;
import p522w9.AbstractC11266qd;

/* JADX INFO: renamed from: l0.d */
/* JADX INFO: loaded from: classes.dex */
public final class C6472d implements InterfaceC7052h0 {

    /* JADX INFO: renamed from: a */
    public final InterfaceC6469a f28277a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC6469a f28278b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC6469a f28279c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC6469a f28280d;

    public C6472d(InterfaceC6469a interfaceC6469a, InterfaceC6469a interfaceC6469a2, InterfaceC6469a interfaceC6469a3, InterfaceC6469a interfaceC6469a4) {
        this.f28277a = interfaceC6469a;
        this.f28278b = interfaceC6469a2;
        this.f28279c = interfaceC6469a3;
        this.f28280d = interfaceC6469a4;
    }

    /* JADX INFO: renamed from: b */
    public static C6472d m14375b(C6472d c6472d, C6470b c6470b, C6470b c6470b2, C6470b c6470b3, C6470b c6470b4, int i11) {
        InterfaceC6469a interfaceC6469a = c6470b;
        if ((i11 & 1) != 0) {
            interfaceC6469a = c6472d.f28277a;
        }
        InterfaceC6469a interfaceC6469a2 = c6470b2;
        if ((i11 & 2) != 0) {
            interfaceC6469a2 = c6472d.f28278b;
        }
        InterfaceC6469a interfaceC6469a3 = c6470b3;
        if ((i11 & 4) != 0) {
            interfaceC6469a3 = c6472d.f28279c;
        }
        InterfaceC6469a interfaceC6469a4 = c6470b4;
        if ((i11 & 8) != 0) {
            interfaceC6469a4 = c6472d.f28280d;
        }
        c6472d.getClass();
        return new C6472d(interfaceC6469a, interfaceC6469a2, interfaceC6469a3, interfaceC6469a4);
    }

    @Override // p299m1.InterfaceC7052h0
    /* JADX INFO: renamed from: a */
    public final AbstractC7038a0 mo10897a(long j11, EnumC10649j enumC10649j, InterfaceC10641b interfaceC10641b) {
        float fMo14374a = this.f28277a.mo14374a(j11, interfaceC10641b);
        float fMo14374a2 = this.f28278b.mo14374a(j11, interfaceC10641b);
        float fMo14374a3 = this.f28279c.mo14374a(j11, interfaceC10641b);
        float fMo14374a4 = this.f28280d.mo14374a(j11, interfaceC10641b);
        float fM14538c = C6521f.m14538c(j11);
        float f11 = fMo14374a + fMo14374a4;
        if (f11 > fM14538c) {
            float f12 = fM14538c / f11;
            fMo14374a *= f12;
            fMo14374a4 *= f12;
        }
        float f13 = fMo14374a2 + fMo14374a3;
        if (f13 > fM14538c) {
            float f14 = fM14538c / f13;
            fMo14374a2 *= f14;
            fMo14374a3 *= f14;
        }
        if (fMo14374a < 0.0f || fMo14374a2 < 0.0f || fMo14374a3 < 0.0f || fMo14374a4 < 0.0f) {
            StringBuilder sbM172x = AbstractC0073a.m172x("Corner size in Px can't be negative(topStart = ", ", topEnd = ", ", bottomEnd = ", fMo14374a, fMo14374a2);
            sbM172x.append(fMo14374a3);
            sbM172x.append(", bottomStart = ");
            sbM172x.append(fMo14374a4);
            sbM172x.append(")!");
            throw new IllegalArgumentException(sbM172x.toString().toString());
        }
        if (fMo14374a + fMo14374a2 + fMo14374a3 + fMo14374a4 == 0.0f) {
            return new C7073y(AbstractC11266qd.m20540a(0L, j11));
        }
        C6519d c6519dM20540a = AbstractC11266qd.m20540a(0L, j11);
        EnumC10649j enumC10649j2 = EnumC10649j.Ltr;
        float f15 = enumC10649j == enumC10649j2 ? fMo14374a : fMo14374a2;
        long jM20504a = AbstractC11209nd.m20504a(f15, f15);
        if (enumC10649j == enumC10649j2) {
            fMo14374a = fMo14374a2;
        }
        long jM20504a2 = AbstractC11209nd.m20504a(fMo14374a, fMo14374a);
        float f16 = enumC10649j == enumC10649j2 ? fMo14374a3 : fMo14374a4;
        long jM20504a3 = AbstractC11209nd.m20504a(f16, f16);
        if (enumC10649j != enumC10649j2) {
            fMo14374a4 = fMo14374a3;
        }
        return new C7074z(new C6520e(c6519dM20540a.f28598a, c6519dM20540a.f28599b, c6519dM20540a.f28600c, c6519dM20540a.f28601d, jM20504a, jM20504a2, jM20504a3, AbstractC11209nd.m20504a(fMo14374a4, fMo14374a4)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6472d)) {
            return false;
        }
        C6472d c6472d = (C6472d) obj;
        return AbstractC6405j.m14274b(this.f28277a, c6472d.f28277a) && AbstractC6405j.m14274b(this.f28278b, c6472d.f28278b) && AbstractC6405j.m14274b(this.f28279c, c6472d.f28279c) && AbstractC6405j.m14274b(this.f28280d, c6472d.f28280d);
    }

    public final int hashCode() {
        return this.f28280d.hashCode() + ((this.f28279c.hashCode() + ((this.f28278b.hashCode() + (this.f28277a.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "RoundedCornerShape(topStart = " + this.f28277a + ", topEnd = " + this.f28278b + ", bottomEnd = " + this.f28279c + ", bottomStart = " + this.f28280d + ')';
    }
}
