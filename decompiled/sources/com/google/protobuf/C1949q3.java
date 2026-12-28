package com.google.protobuf;

import java.io.Serializable;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: com.google.protobuf.q3 */
/* JADX INFO: loaded from: classes.dex */
public final class C1949q3 extends AbstractC1880k6 {

    /* JADX INFO: renamed from: X */
    public static final C1949q3 f7978X;

    /* JADX INFO: renamed from: Y */
    public static final C1925o3 f7979Y;

    /* JADX INFO: renamed from: H */
    public volatile Serializable f7980H;

    /* JADX INFO: renamed from: L */
    public volatile Serializable f7981L;

    /* JADX INFO: renamed from: M */
    public C1893l7 f7982M;

    /* JADX INFO: renamed from: Q */
    public byte f7983Q;

    /* JADX INFO: renamed from: c */
    public int f7984c;

    /* JADX INFO: renamed from: d */
    public InterfaceC2024w6 f7985d;

    /* JADX INFO: renamed from: e */
    public int f7986e;

    /* JADX INFO: renamed from: f */
    public InterfaceC2024w6 f7987f;

    /* JADX INFO: renamed from: s */
    public int f7988s;

    static {
        AbstractC1823f9.m4037a(EnumC1811e9.PUBLIC, C1949q3.class.getName());
        C1949q3 c1949q3 = new C1949q3();
        C1976s6 c1976s6 = C1976s6.f8080d;
        c1949q3.f7985d = c1976s6;
        c1949q3.f7986e = -1;
        c1949q3.f7987f = c1976s6;
        c1949q3.f7988s = -1;
        c1949q3.f7980H = "";
        c1949q3.f7981L = "";
        C1893l7 c1893l7 = C1893l7.f7800c;
        c1949q3.f7982M = c1893l7;
        c1949q3.f7983Q = (byte) -1;
        c1949q3.f7985d = c1976s6;
        c1949q3.f7987f = c1976s6;
        c1949q3.f7980H = "";
        c1949q3.f7981L = "";
        c1949q3.f7982M = c1893l7;
        f7978X = c1949q3;
        f7979Y = new C1925o3();
    }

    @Override // com.google.protobuf.AbstractC1777c
    /* JADX INFO: renamed from: A */
    public final AbstractC1752a mo3886q() {
        return f7978X.mo3883d();
    }

    @Override // com.google.protobuf.AbstractC1777c
    /* JADX INFO: renamed from: B */
    public final AbstractC1752a mo3850B(InterfaceC1765b interfaceC1765b) {
        C1937p3 c1937p3 = new C1937p3(interfaceC1765b);
        C1976s6 c1976s6 = C1976s6.f8080d;
        c1937p3.f7951f = c1976s6;
        c1937p3.f7952s = c1976s6;
        c1937p3.f7947H = "";
        c1937p3.f7948L = "";
        c1937p3.f7949M = C1893l7.f7800c;
        return c1937p3;
    }

    @Override // com.google.protobuf.AbstractC1880k6
    /* JADX INFO: renamed from: J */
    public final C1856i6 mo3851J() {
        C1856i6 c1856i6 = AbstractC2045y3.f8295h0;
        c1856i6.mo4132c(C1949q3.class, C1937p3.class);
        return c1856i6;
    }

    /* JADX INFO: renamed from: N */
    public final String m4484N() {
        Serializable serializable = this.f7980H;
        if (serializable instanceof String) {
            return (String) serializable;
        }
        ByteString byteString = (ByteString) serializable;
        String strM3836D = byteString.m3836D();
        if (byteString.mo3845v()) {
            this.f7980H = strM3836D;
        }
        return strM3836D;
    }

    /* JADX INFO: renamed from: O */
    public final String m4485O() {
        Serializable serializable = this.f7981L;
        if (serializable instanceof String) {
            return (String) serializable;
        }
        ByteString byteString = (ByteString) serializable;
        String strM3836D = byteString.m3836D();
        if (byteString.mo3845v()) {
            this.f7981L = strM3836D;
        }
        return strM3836D;
    }

    /* JADX INFO: renamed from: P */
    public final boolean m4486P() {
        return (this.f7984c & 2) != 0;
    }

    @Override // com.google.protobuf.AbstractC1777c, com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: Q, reason: merged with bridge method [inline-methods] */
    public final C1937p3 mo3883d() {
        if (this == f7978X) {
            return new C1937p3();
        }
        C1937p3 c1937p3 = new C1937p3();
        c1937p3.m4454f0(this);
        return c1937p3;
    }

    @Override // com.google.protobuf.InterfaceC1882k8, com.google.protobuf.InterfaceC1906m8
    /* JADX INFO: renamed from: a */
    public final AbstractC1777c mo3881a() {
        return f7978X;
    }

    @Override // com.google.protobuf.InterfaceC1882k8
    /* JADX INFO: renamed from: b */
    public final boolean mo3882b() {
        byte b9 = this.f7983Q;
        if (b9 == 1) {
            return true;
        }
        if (b9 == 0) {
            return false;
        }
        this.f7983Q = (byte) 1;
        return true;
    }

    @Override // com.google.protobuf.AbstractC1777c
    public final boolean equals(Object obj) {
        if (obj != this) {
            if (!(obj instanceof C1949q3)) {
                return super.equals(obj);
            }
            C1949q3 c1949q3 = (C1949q3) obj;
            if (((C1976s6) this.f7985d).equals(c1949q3.f7985d)) {
                if (((C1976s6) this.f7987f).equals(c1949q3.f7987f)) {
                    int i11 = this.f7984c;
                    if (((i11 & 1) != 0) == ((c1949q3.f7984c & 1) != 0) && (((i11 & 1) == 0 || m4484N().equals(c1949q3.m4484N())) && m4486P() == c1949q3.m4486P() && ((!m4486P() || m4485O().equals(c1949q3.m4485O())) && this.f7982M.equals(c1949q3.f7982M) && this.f7740b.equals(c1949q3.f7740b)))) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    @Override // com.google.protobuf.AbstractC1880k6, com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: f */
    public final void mo3884f(AbstractC1993u abstractC1993u) {
        mo3885k();
        if (((C1976s6) this.f7985d).f8082c > 0) {
            abstractC1993u.mo4580K(10);
            abstractC1993u.mo4580K(this.f7986e);
        }
        int i11 = 0;
        while (true) {
            C1976s6 c1976s6 = (C1976s6) this.f7985d;
            if (i11 >= c1976s6.f8082c) {
                break;
            }
            abstractC1993u.mo4570A(c1976s6.m4608k(i11));
            i11++;
        }
        if (((C1976s6) this.f7987f).f8082c > 0) {
            abstractC1993u.mo4580K(18);
            abstractC1993u.mo4580K(this.f7988s);
        }
        int i12 = 0;
        while (true) {
            C1976s6 c1976s7 = (C1976s6) this.f7987f;
            if (i12 >= c1976s7.f8082c) {
                break;
            }
            abstractC1993u.mo4570A(c1976s7.m4608k(i12));
            i12++;
        }
        if ((this.f7984c & 1) != 0) {
            AbstractC1880k6.m4221M(abstractC1993u, 3, this.f7980H);
        }
        if ((this.f7984c & 2) != 0) {
            AbstractC1880k6.m4221M(abstractC1993u, 4, this.f7981L);
        }
        for (int i13 = 0; i13 < this.f7982M.f7801b.size(); i13++) {
            AbstractC1880k6.m4221M(abstractC1993u, 6, this.f7982M.f7801b.get(i13));
        }
        this.f7740b.mo3884f(abstractC1993u);
    }

    @Override // com.google.protobuf.AbstractC1777c
    public final int hashCode() {
        int i11 = this.memoizedHashCode;
        if (i11 != 0) {
            return i11;
        }
        int iHashCode = AbstractC2045y3.f8293g0.hashCode() + 779;
        InterfaceC2024w6 interfaceC2024w6 = this.f7985d;
        if (((C1976s6) interfaceC2024w6).f8082c > 0) {
            iHashCode = AbstractC8471a.m17540a(iHashCode, 37, 1, 53) + ((C1976s6) interfaceC2024w6).hashCode();
        }
        InterfaceC2024w6 interfaceC2024w7 = this.f7987f;
        if (((C1976s6) interfaceC2024w7).f8082c > 0) {
            iHashCode = AbstractC8471a.m17540a(iHashCode, 37, 2, 53) + ((C1976s6) interfaceC2024w7).hashCode();
        }
        if ((this.f7984c & 1) != 0) {
            iHashCode = AbstractC8471a.m17540a(iHashCode, 37, 3, 53) + m4484N().hashCode();
        }
        if (m4486P()) {
            iHashCode = AbstractC8471a.m17540a(iHashCode, 37, 4, 53) + m4485O().hashCode();
        }
        if (this.f7982M.f7801b.size() > 0) {
            iHashCode = AbstractC8471a.m17540a(iHashCode, 37, 6, 53) + this.f7982M.hashCode();
        }
        int iHashCode2 = this.f7740b.hashCode() + (iHashCode * 29);
        this.memoizedHashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.google.protobuf.AbstractC1880k6, com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: k */
    public final int mo3885k() {
        InterfaceC2024w6 interfaceC2024w6;
        InterfaceC2024w6 interfaceC2024w7;
        int i11 = this.f7468a;
        if (i11 != -1) {
            return i11;
        }
        int i12 = 0;
        int iM4646n = 0;
        while (true) {
            interfaceC2024w6 = this.f7985d;
            C1976s6 c1976s6 = (C1976s6) interfaceC2024w6;
            if (i12 >= c1976s6.f8082c) {
                break;
            }
            iM4646n += AbstractC1993u.m4646n(c1976s6.m4608k(i12));
            i12++;
        }
        int iM4646n2 = interfaceC2024w6.isEmpty() ? iM4646n : AbstractC1993u.m4646n(iM4646n) + iM4646n + 1;
        this.f7986e = iM4646n;
        int i13 = 0;
        int iM4646n3 = 0;
        while (true) {
            interfaceC2024w7 = this.f7987f;
            C1976s6 c1976s7 = (C1976s6) interfaceC2024w7;
            if (i13 >= c1976s7.f8082c) {
                break;
            }
            iM4646n3 += AbstractC1993u.m4646n(c1976s7.m4608k(i13));
            i13++;
        }
        int iM4217F = iM4646n2 + iM4646n3;
        if (!interfaceC2024w7.isEmpty()) {
            iM4217F = iM4217F + 1 + AbstractC1993u.m4646n(iM4646n3);
        }
        this.f7988s = iM4646n3;
        if ((this.f7984c & 1) != 0) {
            iM4217F += AbstractC1880k6.m4217F(3, this.f7980H);
        }
        if ((this.f7984c & 2) != 0) {
            iM4217F += AbstractC1880k6.m4217F(4, this.f7981L);
        }
        int iM4218G = 0;
        for (int i14 = 0; i14 < this.f7982M.f7801b.size(); i14++) {
            iM4218G += AbstractC1880k6.m4218G(this.f7982M.f7801b.get(i14));
        }
        int iMo3885k = this.f7740b.mo3885k() + this.f7982M.f7801b.size() + iM4217F + iM4218G;
        this.f7468a = iMo3885k;
        return iMo3885k;
    }

    @Override // com.google.protobuf.AbstractC1777c, com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: q */
    public final InterfaceC1858i8 mo3886q() {
        return f7978X.mo3883d();
    }

    @Override // com.google.protobuf.AbstractC1880k6, com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: v */
    public final InterfaceC2026w8 mo3887v() {
        return f7979Y;
    }

    @Override // com.google.protobuf.InterfaceC1882k8, com.google.protobuf.InterfaceC1906m8
    /* JADX INFO: renamed from: a */
    public final InterfaceC1870j8 mo3881a() {
        return f7978X;
    }
}
