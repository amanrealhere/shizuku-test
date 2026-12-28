package com.google.protobuf;

import java.io.Serializable;
import java.util.Collections;
import java.util.List;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: com.google.protobuf.x3 */
/* JADX INFO: loaded from: classes.dex */
public final class C2033x3 extends AbstractC1880k6 {

    /* JADX INFO: renamed from: X */
    public static final C2033x3 f8231X;

    /* JADX INFO: renamed from: Y */
    public static final C1973s3 f8232Y;

    /* JADX INFO: renamed from: H */
    public double f8233H;

    /* JADX INFO: renamed from: L */
    public ByteString f8234L;

    /* JADX INFO: renamed from: M */
    public volatile Serializable f8235M;

    /* JADX INFO: renamed from: Q */
    public byte f8236Q;

    /* JADX INFO: renamed from: c */
    public int f8237c;

    /* JADX INFO: renamed from: d */
    public List f8238d;

    /* JADX INFO: renamed from: e */
    public volatile Serializable f8239e;

    /* JADX INFO: renamed from: f */
    public long f8240f;

    /* JADX INFO: renamed from: s */
    public long f8241s;

    static {
        AbstractC1823f9.m4037a(EnumC1811e9.PUBLIC, C2033x3.class.getName());
        C2033x3 c2033x3 = new C2033x3();
        c2033x3.f8239e = "";
        c2033x3.f8240f = 0L;
        c2033x3.f8241s = 0L;
        c2033x3.f8233H = 0.0d;
        C1897m c1897m = ByteString.f7388b;
        c2033x3.f8234L = c1897m;
        c2033x3.f8235M = "";
        c2033x3.f8236Q = (byte) -1;
        c2033x3.f8238d = Collections.EMPTY_LIST;
        c2033x3.f8239e = "";
        c2033x3.f8234L = c1897m;
        c2033x3.f8235M = "";
        f8231X = c2033x3;
        f8232Y = new C1973s3();
    }

    @Override // com.google.protobuf.AbstractC1777c
    /* JADX INFO: renamed from: A */
    public final AbstractC1752a mo3886q() {
        return f8231X.mo3883d();
    }

    @Override // com.google.protobuf.AbstractC1777c
    /* JADX INFO: renamed from: B */
    public final AbstractC1752a mo3850B(InterfaceC1765b interfaceC1765b) {
        C1985t3 c1985t3 = new C1985t3(interfaceC1765b);
        c1985t3.f8103f = Collections.EMPTY_LIST;
        c1985t3.f8104s = "";
        c1985t3.f8100Q = ByteString.f7388b;
        c1985t3.f8101X = "";
        return c1985t3;
    }

    @Override // com.google.protobuf.AbstractC1880k6
    /* JADX INFO: renamed from: J */
    public final C1856i6 mo3851J() {
        C1856i6 c1856i6 = AbstractC2045y3.f8275V;
        c1856i6.mo4132c(C2033x3.class, C1985t3.class);
        return c1856i6;
    }

    /* JADX INFO: renamed from: N */
    public final String m4739N() {
        Serializable serializable = this.f8235M;
        if (serializable instanceof String) {
            return (String) serializable;
        }
        ByteString byteString = (ByteString) serializable;
        String strM3836D = byteString.m3836D();
        if (byteString.mo3845v()) {
            this.f8235M = strM3836D;
        }
        return strM3836D;
    }

    /* JADX INFO: renamed from: O */
    public final String m4740O() {
        Serializable serializable = this.f8239e;
        if (serializable instanceof String) {
            return (String) serializable;
        }
        ByteString byteString = (ByteString) serializable;
        String strM3836D = byteString.m3836D();
        if (byteString.mo3845v()) {
            this.f8239e = strM3836D;
        }
        return strM3836D;
    }

    /* JADX INFO: renamed from: P */
    public final boolean m4741P() {
        return (this.f8237c & 32) != 0;
    }

    /* JADX INFO: renamed from: Q */
    public final boolean m4742Q() {
        return (this.f8237c & 8) != 0;
    }

    /* JADX INFO: renamed from: R */
    public final boolean m4743R() {
        return (this.f8237c & 4) != 0;
    }

    /* JADX INFO: renamed from: S */
    public final boolean m4744S() {
        return (this.f8237c & 2) != 0;
    }

    /* JADX INFO: renamed from: T */
    public final boolean m4745T() {
        return (this.f8237c & 16) != 0;
    }

    @Override // com.google.protobuf.AbstractC1777c, com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: U, reason: merged with bridge method [inline-methods] */
    public final C1985t3 mo3883d() {
        if (this == f8231X) {
            return new C1985t3();
        }
        C1985t3 c1985t3 = new C1985t3();
        c1985t3.m4628d0(this);
        return c1985t3;
    }

    @Override // com.google.protobuf.InterfaceC1882k8, com.google.protobuf.InterfaceC1906m8
    /* JADX INFO: renamed from: a */
    public final AbstractC1777c mo3881a() {
        return f8231X;
    }

    @Override // com.google.protobuf.InterfaceC1882k8
    /* JADX INFO: renamed from: b */
    public final boolean mo3882b() {
        byte b9 = this.f8236Q;
        if (b9 == 1) {
            return true;
        }
        if (b9 == 0) {
            return false;
        }
        for (int i11 = 0; i11 < this.f8238d.size(); i11++) {
            if (!((C2021w3) this.f8238d.get(i11)).mo3882b()) {
                this.f8236Q = (byte) 0;
                return false;
            }
        }
        this.f8236Q = (byte) 1;
        return true;
    }

    @Override // com.google.protobuf.AbstractC1777c
    public final boolean equals(Object obj) {
        if (obj != this) {
            if (!(obj instanceof C2033x3)) {
                return super.equals(obj);
            }
            C2033x3 c2033x3 = (C2033x3) obj;
            if (this.f8238d.equals(c2033x3.f8238d)) {
                int i11 = this.f8237c;
                if (((i11 & 1) != 0) == ((c2033x3.f8237c & 1) != 0) && (((i11 & 1) == 0 || m4740O().equals(c2033x3.m4740O())) && m4744S() == c2033x3.m4744S() && ((!m4744S() || this.f8240f == c2033x3.f8240f) && m4743R() == c2033x3.m4743R() && ((!m4743R() || this.f8241s == c2033x3.f8241s) && m4742Q() == c2033x3.m4742Q() && ((!m4742Q() || Double.doubleToLongBits(this.f8233H) == Double.doubleToLongBits(c2033x3.f8233H)) && m4745T() == c2033x3.m4745T() && ((!m4745T() || this.f8234L.equals(c2033x3.f8234L)) && m4741P() == c2033x3.m4741P() && ((!m4741P() || m4739N().equals(c2033x3.m4739N())) && this.f7740b.equals(c2033x3.f7740b)))))))) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // com.google.protobuf.AbstractC1880k6, com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: f */
    public final void mo3884f(AbstractC1993u abstractC1993u) {
        for (int i11 = 0; i11 < this.f8238d.size(); i11++) {
            abstractC1993u.mo4571B(2, (InterfaceC1870j8) this.f8238d.get(i11));
        }
        if ((this.f8237c & 1) != 0) {
            AbstractC1880k6.m4221M(abstractC1993u, 3, this.f8239e);
        }
        if ((this.f8237c & 2) != 0) {
            abstractC1993u.mo4581L(4, this.f8240f);
        }
        if ((this.f8237c & 4) != 0) {
            abstractC1993u.mo4581L(5, this.f8241s);
        }
        if ((this.f8237c & 8) != 0) {
            double d11 = this.f8233H;
            abstractC1993u.getClass();
            abstractC1993u.mo4593x(6, Double.doubleToRawLongBits(d11));
        }
        if ((this.f8237c & 16) != 0) {
            abstractC1993u.mo4589t(7, this.f8234L);
        }
        if ((this.f8237c & 32) != 0) {
            AbstractC1880k6.m4221M(abstractC1993u, 8, this.f8235M);
        }
        this.f7740b.mo3884f(abstractC1993u);
    }

    @Override // com.google.protobuf.AbstractC1777c
    public final int hashCode() {
        int i11 = this.memoizedHashCode;
        if (i11 != 0) {
            return i11;
        }
        int iHashCode = AbstractC2045y3.f8274U.hashCode() + 779;
        if (this.f8238d.size() > 0) {
            iHashCode = AbstractC8471a.m17540a(iHashCode, 37, 2, 53) + this.f8238d.hashCode();
        }
        if ((this.f8237c & 1) != 0) {
            iHashCode = AbstractC8471a.m17540a(iHashCode, 37, 3, 53) + m4740O().hashCode();
        }
        if (m4744S()) {
            iHashCode = AbstractC8471a.m17540a(iHashCode, 37, 4, 53) + AbstractC2048y6.m4762c(this.f8240f);
        }
        if (m4743R()) {
            iHashCode = AbstractC8471a.m17540a(iHashCode, 37, 5, 53) + AbstractC2048y6.m4762c(this.f8241s);
        }
        if (m4742Q()) {
            iHashCode = AbstractC8471a.m17540a(iHashCode, 37, 6, 53) + AbstractC2048y6.m4762c(Double.doubleToLongBits(this.f8233H));
        }
        if (m4745T()) {
            iHashCode = AbstractC8471a.m17540a(iHashCode, 37, 7, 53) + this.f8234L.hashCode();
        }
        if (m4741P()) {
            iHashCode = AbstractC8471a.m17540a(iHashCode, 37, 8, 53) + m4739N().hashCode();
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
        int iM4217F = 0;
        for (int i12 = 0; i12 < this.f8238d.size(); i12++) {
            iM4217F += AbstractC1993u.m4640h(2, (InterfaceC1870j8) this.f8238d.get(i12));
        }
        if ((this.f8237c & 1) != 0) {
            iM4217F += AbstractC1880k6.m4217F(3, this.f8239e);
        }
        if ((this.f8237c & 2) != 0) {
            iM4217F += AbstractC1993u.m4646n(this.f8240f) + AbstractC1993u.m4644l(4);
        }
        if ((this.f8237c & 4) != 0) {
            iM4217F += AbstractC1993u.m4646n(this.f8241s) + AbstractC1993u.m4644l(5);
        }
        if ((this.f8237c & 8) != 0) {
            iM4217F += AbstractC1993u.m4644l(6) + 8;
        }
        if ((this.f8237c & 16) != 0) {
            iM4217F += AbstractC1993u.m4636d(7, this.f8234L);
        }
        if ((this.f8237c & 32) != 0) {
            iM4217F += AbstractC1880k6.m4217F(8, this.f8235M);
        }
        int iMo3885k = this.f7740b.mo3885k() + iM4217F;
        this.f7468a = iMo3885k;
        return iMo3885k;
    }

    @Override // com.google.protobuf.AbstractC1777c, com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: q */
    public final InterfaceC1858i8 mo3886q() {
        return f8231X.mo3883d();
    }

    @Override // com.google.protobuf.AbstractC1880k6, com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: v */
    public final InterfaceC2026w8 mo3887v() {
        return f8232Y;
    }

    @Override // com.google.protobuf.InterfaceC1882k8, com.google.protobuf.InterfaceC1906m8
    /* JADX INFO: renamed from: a */
    public final InterfaceC1870j8 mo3881a() {
        return f8231X;
    }
}
