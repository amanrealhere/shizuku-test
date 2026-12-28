package com.google.protobuf;

import java.io.Serializable;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: com.google.protobuf.z0 */
/* JADX INFO: loaded from: classes.dex */
public final class C2054z0 extends AbstractC1880k6 {

    /* JADX INFO: renamed from: M */
    public static final C2054z0 f8330M;

    /* JADX INFO: renamed from: Q */
    public static final C2030x0 f8331Q;

    /* JADX INFO: renamed from: H */
    public boolean f8332H;

    /* JADX INFO: renamed from: L */
    public byte f8333L;

    /* JADX INFO: renamed from: c */
    public int f8334c;

    /* JADX INFO: renamed from: d */
    public int f8335d;

    /* JADX INFO: renamed from: e */
    public volatile Serializable f8336e;

    /* JADX INFO: renamed from: f */
    public volatile Serializable f8337f;

    /* JADX INFO: renamed from: s */
    public boolean f8338s;

    static {
        AbstractC1823f9.m4037a(EnumC1811e9.PUBLIC, C2054z0.class.getName());
        C2054z0 c2054z0 = new C2054z0();
        c2054z0.f8335d = 0;
        c2054z0.f8336e = "";
        c2054z0.f8337f = "";
        c2054z0.f8338s = false;
        c2054z0.f8332H = false;
        c2054z0.f8333L = (byte) -1;
        c2054z0.f8336e = "";
        c2054z0.f8337f = "";
        f8330M = c2054z0;
        f8331Q = new C2030x0();
    }

    @Override // com.google.protobuf.AbstractC1777c
    /* JADX INFO: renamed from: A */
    public final AbstractC1752a mo3886q() {
        return f8330M.mo3883d();
    }

    @Override // com.google.protobuf.AbstractC1777c
    /* JADX INFO: renamed from: B */
    public final AbstractC1752a mo3850B(InterfaceC1765b interfaceC1765b) {
        C2042y0 c2042y0 = new C2042y0(interfaceC1765b);
        c2042y0.f8253s = "";
        c2042y0.f8248H = "";
        return c2042y0;
    }

    @Override // com.google.protobuf.AbstractC1880k6
    /* JADX INFO: renamed from: J */
    public final C1856i6 mo3851J() {
        C1856i6 c1856i6 = AbstractC2045y3.f8300l;
        c1856i6.mo4132c(C2054z0.class, C2042y0.class);
        return c1856i6;
    }

    /* JADX INFO: renamed from: N */
    public final String m4770N() {
        Serializable serializable = this.f8336e;
        if (serializable instanceof String) {
            return (String) serializable;
        }
        ByteString byteString = (ByteString) serializable;
        String strM3836D = byteString.m3836D();
        if (byteString.mo3845v()) {
            this.f8336e = strM3836D;
        }
        return strM3836D;
    }

    /* JADX INFO: renamed from: O */
    public final String m4771O() {
        Serializable serializable = this.f8337f;
        if (serializable instanceof String) {
            return (String) serializable;
        }
        ByteString byteString = (ByteString) serializable;
        String strM3836D = byteString.m3836D();
        if (byteString.mo3845v()) {
            this.f8337f = strM3836D;
        }
        return strM3836D;
    }

    /* JADX INFO: renamed from: P */
    public final boolean m4772P() {
        return (this.f8334c & 2) != 0;
    }

    /* JADX INFO: renamed from: Q */
    public final boolean m4773Q() {
        return (this.f8334c & 16) != 0;
    }

    /* JADX INFO: renamed from: R */
    public final boolean m4774R() {
        return (this.f8334c & 8) != 0;
    }

    /* JADX INFO: renamed from: S */
    public final boolean m4775S() {
        return (this.f8334c & 4) != 0;
    }

    @Override // com.google.protobuf.AbstractC1777c, com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: T, reason: merged with bridge method [inline-methods] */
    public final C2042y0 mo3883d() {
        if (this == f8330M) {
            return new C2042y0();
        }
        C2042y0 c2042y0 = new C2042y0();
        c2042y0.m4754d0(this);
        return c2042y0;
    }

    @Override // com.google.protobuf.InterfaceC1882k8, com.google.protobuf.InterfaceC1906m8
    /* JADX INFO: renamed from: a */
    public final AbstractC1777c mo3881a() {
        return f8330M;
    }

    @Override // com.google.protobuf.InterfaceC1882k8
    /* JADX INFO: renamed from: b */
    public final boolean mo3882b() {
        byte b9 = this.f8333L;
        if (b9 == 1) {
            return true;
        }
        if (b9 == 0) {
            return false;
        }
        this.f8333L = (byte) 1;
        return true;
    }

    @Override // com.google.protobuf.AbstractC1777c
    public final boolean equals(Object obj) {
        if (obj != this) {
            if (!(obj instanceof C2054z0)) {
                return super.equals(obj);
            }
            C2054z0 c2054z0 = (C2054z0) obj;
            int i11 = this.f8334c;
            if (((i11 & 1) != 0) != ((c2054z0.f8334c & 1) != 0) || (((i11 & 1) != 0 && this.f8335d != c2054z0.f8335d) || m4772P() != c2054z0.m4772P() || ((m4772P() && !m4770N().equals(c2054z0.m4770N())) || m4775S() != c2054z0.m4775S() || ((m4775S() && !m4771O().equals(c2054z0.m4771O())) || m4774R() != c2054z0.m4774R() || ((m4774R() && this.f8338s != c2054z0.f8338s) || m4773Q() != c2054z0.m4773Q() || ((m4773Q() && this.f8332H != c2054z0.f8332H) || !this.f7740b.equals(c2054z0.f7740b))))))) {
                return false;
            }
        }
        return true;
    }

    @Override // com.google.protobuf.AbstractC1880k6, com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: f */
    public final void mo3884f(AbstractC1993u abstractC1993u) {
        if ((this.f8334c & 1) != 0) {
            abstractC1993u.mo4595z(1, this.f8335d);
        }
        if ((this.f8334c & 2) != 0) {
            AbstractC1880k6.m4221M(abstractC1993u, 2, this.f8336e);
        }
        if ((this.f8334c & 4) != 0) {
            AbstractC1880k6.m4221M(abstractC1993u, 3, this.f8337f);
        }
        if ((this.f8334c & 8) != 0) {
            abstractC1993u.mo4587r(5, this.f8338s);
        }
        if ((this.f8334c & 16) != 0) {
            abstractC1993u.mo4587r(6, this.f8332H);
        }
        this.f7740b.mo3884f(abstractC1993u);
    }

    @Override // com.google.protobuf.AbstractC1777c
    public final int hashCode() {
        int i11 = this.memoizedHashCode;
        if (i11 != 0) {
            return i11;
        }
        int iHashCode = AbstractC2045y3.f8299k.hashCode() + 779;
        if ((this.f8334c & 1) != 0) {
            iHashCode = AbstractC8471a.m17540a(iHashCode, 37, 1, 53) + this.f8335d;
        }
        if (m4772P()) {
            iHashCode = AbstractC8471a.m17540a(iHashCode, 37, 2, 53) + m4770N().hashCode();
        }
        if (m4775S()) {
            iHashCode = AbstractC8471a.m17540a(iHashCode, 37, 3, 53) + m4771O().hashCode();
        }
        if (m4774R()) {
            iHashCode = AbstractC8471a.m17540a(iHashCode, 37, 5, 53) + AbstractC2048y6.m4761b(this.f8338s);
        }
        if (m4773Q()) {
            iHashCode = AbstractC8471a.m17540a(iHashCode, 37, 6, 53) + AbstractC2048y6.m4761b(this.f8332H);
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
        int iM4638f = (this.f8334c & 1) != 0 ? AbstractC1993u.m4638f(1, this.f8335d) : 0;
        if ((this.f8334c & 2) != 0) {
            iM4638f += AbstractC1880k6.m4217F(2, this.f8336e);
        }
        if ((this.f8334c & 4) != 0) {
            iM4638f += AbstractC1880k6.m4217F(3, this.f8337f);
        }
        if ((this.f8334c & 8) != 0) {
            iM4638f += AbstractC1993u.m4635c(5);
        }
        if ((this.f8334c & 16) != 0) {
            iM4638f += AbstractC1993u.m4635c(6);
        }
        int iMo3885k = this.f7740b.mo3885k() + iM4638f;
        this.f7468a = iMo3885k;
        return iMo3885k;
    }

    @Override // com.google.protobuf.AbstractC1777c, com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: q */
    public final InterfaceC1858i8 mo3886q() {
        return f8330M.mo3883d();
    }

    @Override // com.google.protobuf.AbstractC1880k6, com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: v */
    public final InterfaceC2026w8 mo3887v() {
        return f8331Q;
    }

    @Override // com.google.protobuf.InterfaceC1882k8, com.google.protobuf.InterfaceC1906m8
    /* JADX INFO: renamed from: a */
    public final InterfaceC1870j8 mo3881a() {
        return f8330M;
    }
}
