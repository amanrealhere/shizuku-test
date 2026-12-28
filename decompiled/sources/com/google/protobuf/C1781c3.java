package com.google.protobuf;

import java.io.Serializable;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: com.google.protobuf.c3 */
/* JADX INFO: loaded from: classes.dex */
public final class C1781c3 extends AbstractC1880k6 {

    /* JADX INFO: renamed from: H */
    public static final C1756a3 f7472H;

    /* JADX INFO: renamed from: s */
    public static final C1781c3 f7473s;

    /* JADX INFO: renamed from: c */
    public int f7474c;

    /* JADX INFO: renamed from: d */
    public volatile Serializable f7475d;

    /* JADX INFO: renamed from: e */
    public C1817f3 f7476e;

    /* JADX INFO: renamed from: f */
    public byte f7477f;

    static {
        AbstractC1823f9.m4037a(EnumC1811e9.PUBLIC, C1781c3.class.getName());
        C1781c3 c1781c3 = new C1781c3();
        c1781c3.f7475d = "";
        c1781c3.f7477f = (byte) -1;
        c1781c3.f7475d = "";
        f7473s = c1781c3;
        f7472H = new C1756a3();
    }

    @Override // com.google.protobuf.AbstractC1777c
    /* JADX INFO: renamed from: A */
    public final AbstractC1752a mo3886q() {
        return f7473s.mo3883d();
    }

    @Override // com.google.protobuf.AbstractC1777c
    /* JADX INFO: renamed from: B */
    public final AbstractC1752a mo3850B(InterfaceC1765b interfaceC1765b) {
        C1769b3 c1769b3 = new C1769b3(interfaceC1765b);
        c1769b3.f7442f = "";
        return c1769b3;
    }

    @Override // com.google.protobuf.AbstractC1880k6
    /* JADX INFO: renamed from: J */
    public final C1856i6 mo3851J() {
        C1856i6 c1856i6 = AbstractC2045y3.f8304p;
        c1856i6.mo4132c(C1781c3.class, C1769b3.class);
        return c1856i6;
    }

    /* JADX INFO: renamed from: N */
    public final String m3960N() {
        Serializable serializable = this.f7475d;
        if (serializable instanceof String) {
            return (String) serializable;
        }
        ByteString byteString = (ByteString) serializable;
        String strM3836D = byteString.m3836D();
        if (byteString.mo3845v()) {
            this.f7475d = strM3836D;
        }
        return strM3836D;
    }

    /* JADX INFO: renamed from: O */
    public final C1817f3 m3961O() {
        C1817f3 c1817f3 = this.f7476e;
        return c1817f3 == null ? C1817f3.f7554H : c1817f3;
    }

    /* JADX INFO: renamed from: P */
    public final boolean m3962P() {
        return (this.f7474c & 2) != 0;
    }

    @Override // com.google.protobuf.AbstractC1777c, com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: Q, reason: merged with bridge method [inline-methods] */
    public final C1769b3 mo3883d() {
        if (this == f7473s) {
            return new C1769b3();
        }
        C1769b3 c1769b3 = new C1769b3();
        c1769b3.m3933d0(this);
        return c1769b3;
    }

    @Override // com.google.protobuf.InterfaceC1882k8, com.google.protobuf.InterfaceC1906m8
    /* JADX INFO: renamed from: a */
    public final AbstractC1777c mo3881a() {
        return f7473s;
    }

    @Override // com.google.protobuf.InterfaceC1882k8
    /* JADX INFO: renamed from: b */
    public final boolean mo3882b() {
        byte b9 = this.f7477f;
        if (b9 == 1) {
            return true;
        }
        if (b9 == 0) {
            return false;
        }
        if (!m3962P() || m3961O().mo3882b()) {
            this.f7477f = (byte) 1;
            return true;
        }
        this.f7477f = (byte) 0;
        return false;
    }

    @Override // com.google.protobuf.AbstractC1777c
    public final boolean equals(Object obj) {
        if (obj != this) {
            if (!(obj instanceof C1781c3)) {
                return super.equals(obj);
            }
            C1781c3 c1781c3 = (C1781c3) obj;
            int i11 = this.f7474c;
            if (((i11 & 1) != 0) != ((c1781c3.f7474c & 1) != 0) || (((i11 & 1) != 0 && !m3960N().equals(c1781c3.m3960N())) || m3962P() != c1781c3.m3962P() || ((m3962P() && !m3961O().equals(c1781c3.m3961O())) || !this.f7740b.equals(c1781c3.f7740b)))) {
                return false;
            }
        }
        return true;
    }

    @Override // com.google.protobuf.AbstractC1880k6, com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: f */
    public final void mo3884f(AbstractC1993u abstractC1993u) {
        if ((this.f7474c & 1) != 0) {
            AbstractC1880k6.m4221M(abstractC1993u, 1, this.f7475d);
        }
        if ((this.f7474c & 2) != 0) {
            abstractC1993u.mo4571B(2, m3961O());
        }
        this.f7740b.mo3884f(abstractC1993u);
    }

    @Override // com.google.protobuf.AbstractC1777c
    public final int hashCode() {
        int i11 = this.memoizedHashCode;
        if (i11 != 0) {
            return i11;
        }
        int iHashCode = AbstractC2045y3.f8303o.hashCode() + 779;
        if ((this.f7474c & 1) != 0) {
            iHashCode = AbstractC8471a.m17540a(iHashCode, 37, 1, 53) + m3960N().hashCode();
        }
        if (m3962P()) {
            iHashCode = AbstractC8471a.m17540a(iHashCode, 37, 2, 53) + m3961O().hashCode();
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
        int iM4217F = (this.f7474c & 1) != 0 ? AbstractC1880k6.m4217F(1, this.f7475d) : 0;
        if ((this.f7474c & 2) != 0) {
            iM4217F += AbstractC1993u.m4640h(2, m3961O());
        }
        int iMo3885k = this.f7740b.mo3885k() + iM4217F;
        this.f7468a = iMo3885k;
        return iMo3885k;
    }

    @Override // com.google.protobuf.AbstractC1777c, com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: q */
    public final InterfaceC1858i8 mo3886q() {
        return f7473s.mo3883d();
    }

    @Override // com.google.protobuf.AbstractC1880k6, com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: v */
    public final InterfaceC2026w8 mo3887v() {
        return f7472H;
    }

    @Override // com.google.protobuf.InterfaceC1882k8, com.google.protobuf.InterfaceC1906m8
    /* JADX INFO: renamed from: a */
    public final InterfaceC1870j8 mo3881a() {
        return f7473s;
    }
}
