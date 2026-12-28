package com.google.protobuf;

import java.io.Serializable;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: com.google.protobuf.v2 */
/* JADX INFO: loaded from: classes.dex */
public final class C2008v2 extends AbstractC1880k6 {

    /* JADX INFO: renamed from: Q */
    public static final C2008v2 f8157Q;

    /* JADX INFO: renamed from: X */
    public static final C1984t2 f8158X;

    /* JADX INFO: renamed from: H */
    public boolean f8159H;

    /* JADX INFO: renamed from: L */
    public boolean f8160L;

    /* JADX INFO: renamed from: M */
    public byte f8161M;

    /* JADX INFO: renamed from: c */
    public int f8162c;

    /* JADX INFO: renamed from: d */
    public volatile Serializable f8163d;

    /* JADX INFO: renamed from: e */
    public volatile Serializable f8164e;

    /* JADX INFO: renamed from: f */
    public volatile Serializable f8165f;

    /* JADX INFO: renamed from: s */
    public C2056z2 f8166s;

    static {
        AbstractC1823f9.m4037a(EnumC1811e9.PUBLIC, C2008v2.class.getName());
        C2008v2 c2008v2 = new C2008v2();
        c2008v2.f8163d = "";
        c2008v2.f8164e = "";
        c2008v2.f8165f = "";
        c2008v2.f8159H = false;
        c2008v2.f8160L = false;
        c2008v2.f8161M = (byte) -1;
        c2008v2.f8163d = "";
        c2008v2.f8164e = "";
        c2008v2.f8165f = "";
        f8157Q = c2008v2;
        f8158X = new C1984t2();
    }

    @Override // com.google.protobuf.AbstractC1777c
    /* JADX INFO: renamed from: A */
    public final AbstractC1752a mo3886q() {
        return f8157Q.mo3883d();
    }

    @Override // com.google.protobuf.AbstractC1777c
    /* JADX INFO: renamed from: B */
    public final AbstractC1752a mo3850B(InterfaceC1765b interfaceC1765b) {
        C1996u2 c1996u2 = new C1996u2(interfaceC1765b);
        c1996u2.f8130f = "";
        c1996u2.f8131s = "";
        c1996u2.f8124H = "";
        return c1996u2;
    }

    @Override // com.google.protobuf.AbstractC1880k6
    /* JADX INFO: renamed from: J */
    public final C1856i6 mo3851J() {
        C1856i6 c1856i6 = AbstractC2045y3.f8314z;
        c1856i6.mo4132c(C2008v2.class, C1996u2.class);
        return c1856i6;
    }

    /* JADX INFO: renamed from: N */
    public final String m4697N() {
        Serializable serializable = this.f8164e;
        if (serializable instanceof String) {
            return (String) serializable;
        }
        ByteString byteString = (ByteString) serializable;
        String strM3836D = byteString.m3836D();
        if (byteString.mo3845v()) {
            this.f8164e = strM3836D;
        }
        return strM3836D;
    }

    /* JADX INFO: renamed from: O */
    public final String m4698O() {
        Serializable serializable = this.f8163d;
        if (serializable instanceof String) {
            return (String) serializable;
        }
        ByteString byteString = (ByteString) serializable;
        String strM3836D = byteString.m3836D();
        if (byteString.mo3845v()) {
            this.f8163d = strM3836D;
        }
        return strM3836D;
    }

    /* JADX INFO: renamed from: P */
    public final C2056z2 m4699P() {
        C2056z2 c2056z2 = this.f8166s;
        return c2056z2 == null ? C2056z2.f8339M : c2056z2;
    }

    /* JADX INFO: renamed from: Q */
    public final String m4700Q() {
        Serializable serializable = this.f8165f;
        if (serializable instanceof String) {
            return (String) serializable;
        }
        ByteString byteString = (ByteString) serializable;
        String strM3836D = byteString.m3836D();
        if (byteString.mo3845v()) {
            this.f8165f = strM3836D;
        }
        return strM3836D;
    }

    /* JADX INFO: renamed from: R */
    public final boolean m4701R() {
        return (this.f8162c & 16) != 0;
    }

    /* JADX INFO: renamed from: S */
    public final boolean m4702S() {
        return (this.f8162c & 2) != 0;
    }

    /* JADX INFO: renamed from: T */
    public final boolean m4703T() {
        return (this.f8162c & 8) != 0;
    }

    /* JADX INFO: renamed from: U */
    public final boolean m4704U() {
        return (this.f8162c & 4) != 0;
    }

    /* JADX INFO: renamed from: V */
    public final boolean m4705V() {
        return (this.f8162c & 32) != 0;
    }

    @Override // com.google.protobuf.AbstractC1777c, com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: W, reason: merged with bridge method [inline-methods] */
    public final C1996u2 mo3883d() {
        if (this == f8157Q) {
            return new C1996u2();
        }
        C1996u2 c1996u2 = new C1996u2();
        c1996u2.m4657d0(this);
        return c1996u2;
    }

    @Override // com.google.protobuf.InterfaceC1882k8, com.google.protobuf.InterfaceC1906m8
    /* JADX INFO: renamed from: a */
    public final AbstractC1777c mo3881a() {
        return f8157Q;
    }

    @Override // com.google.protobuf.InterfaceC1882k8
    /* JADX INFO: renamed from: b */
    public final boolean mo3882b() {
        byte b9 = this.f8161M;
        if (b9 == 1) {
            return true;
        }
        if (b9 == 0) {
            return false;
        }
        if (!m4703T() || m4699P().mo3882b()) {
            this.f8161M = (byte) 1;
            return true;
        }
        this.f8161M = (byte) 0;
        return false;
    }

    @Override // com.google.protobuf.AbstractC1777c
    public final boolean equals(Object obj) {
        if (obj != this) {
            if (!(obj instanceof C2008v2)) {
                return super.equals(obj);
            }
            C2008v2 c2008v2 = (C2008v2) obj;
            int i11 = this.f8162c;
            if (((i11 & 1) != 0) != ((c2008v2.f8162c & 1) != 0) || (((i11 & 1) != 0 && !m4698O().equals(c2008v2.m4698O())) || m4702S() != c2008v2.m4702S() || ((m4702S() && !m4697N().equals(c2008v2.m4697N())) || m4704U() != c2008v2.m4704U() || ((m4704U() && !m4700Q().equals(c2008v2.m4700Q())) || m4703T() != c2008v2.m4703T() || ((m4703T() && !m4699P().equals(c2008v2.m4699P())) || m4701R() != c2008v2.m4701R() || ((m4701R() && this.f8159H != c2008v2.f8159H) || m4705V() != c2008v2.m4705V() || ((m4705V() && this.f8160L != c2008v2.f8160L) || !this.f7740b.equals(c2008v2.f7740b)))))))) {
                return false;
            }
        }
        return true;
    }

    @Override // com.google.protobuf.AbstractC1880k6, com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: f */
    public final void mo3884f(AbstractC1993u abstractC1993u) {
        if ((this.f8162c & 1) != 0) {
            AbstractC1880k6.m4221M(abstractC1993u, 1, this.f8163d);
        }
        if ((this.f8162c & 2) != 0) {
            AbstractC1880k6.m4221M(abstractC1993u, 2, this.f8164e);
        }
        if ((this.f8162c & 4) != 0) {
            AbstractC1880k6.m4221M(abstractC1993u, 3, this.f8165f);
        }
        if ((this.f8162c & 8) != 0) {
            abstractC1993u.mo4571B(4, m4699P());
        }
        if ((this.f8162c & 16) != 0) {
            abstractC1993u.mo4587r(5, this.f8159H);
        }
        if ((this.f8162c & 32) != 0) {
            abstractC1993u.mo4587r(6, this.f8160L);
        }
        this.f7740b.mo3884f(abstractC1993u);
    }

    @Override // com.google.protobuf.AbstractC1777c
    public final int hashCode() {
        int i11 = this.memoizedHashCode;
        if (i11 != 0) {
            return i11;
        }
        int iHashCode = AbstractC2045y3.f8313y.hashCode() + 779;
        if ((this.f8162c & 1) != 0) {
            iHashCode = AbstractC8471a.m17540a(iHashCode, 37, 1, 53) + m4698O().hashCode();
        }
        if (m4702S()) {
            iHashCode = AbstractC8471a.m17540a(iHashCode, 37, 2, 53) + m4697N().hashCode();
        }
        if (m4704U()) {
            iHashCode = AbstractC8471a.m17540a(iHashCode, 37, 3, 53) + m4700Q().hashCode();
        }
        if (m4703T()) {
            iHashCode = AbstractC8471a.m17540a(iHashCode, 37, 4, 53) + m4699P().hashCode();
        }
        if (m4701R()) {
            iHashCode = AbstractC8471a.m17540a(iHashCode, 37, 5, 53) + AbstractC2048y6.m4761b(this.f8159H);
        }
        if (m4705V()) {
            iHashCode = AbstractC8471a.m17540a(iHashCode, 37, 6, 53) + AbstractC2048y6.m4761b(this.f8160L);
        }
        int iHashCode2 = this.f7740b.hashCode() + (iHashCode * 29);
        this.memoizedHashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.google.protobuf.AbstractC1880k6, com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: k */
    public final int mo3885k() {
        int i11 = this.f7468a;
        if (i11 != -1) {
            return i11;
        }
        int iM4217F = (this.f8162c & 1) != 0 ? AbstractC1880k6.m4217F(1, this.f8163d) : 0;
        if ((this.f8162c & 2) != 0) {
            iM4217F += AbstractC1880k6.m4217F(2, this.f8164e);
        }
        if ((this.f8162c & 4) != 0) {
            iM4217F += AbstractC1880k6.m4217F(3, this.f8165f);
        }
        if ((this.f8162c & 8) != 0) {
            iM4217F += AbstractC1993u.m4640h(4, m4699P());
        }
        if ((this.f8162c & 16) != 0) {
            iM4217F += AbstractC1993u.m4635c(5);
        }
        if ((this.f8162c & 32) != 0) {
            iM4217F += AbstractC1993u.m4635c(6);
        }
        int iMo3885k = this.f7740b.mo3885k() + iM4217F;
        this.f7468a = iMo3885k;
        return iMo3885k;
    }

    @Override // com.google.protobuf.AbstractC1777c, com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: q */
    public final InterfaceC1858i8 mo3886q() {
        return f8157Q.mo3883d();
    }

    @Override // com.google.protobuf.AbstractC1880k6, com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: v */
    public final InterfaceC2026w8 mo3887v() {
        return f8158X;
    }

    @Override // com.google.protobuf.InterfaceC1882k8, com.google.protobuf.InterfaceC1906m8
    /* JADX INFO: renamed from: a */
    public final InterfaceC1870j8 mo3881a() {
        return f8157Q;
    }
}
