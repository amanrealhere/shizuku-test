package com.google.protobuf;

import java.io.Serializable;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: com.google.protobuf.e2 */
/* JADX INFO: loaded from: classes.dex */
public final class C1804e2 extends AbstractC1880k6 {

    /* JADX INFO: renamed from: L */
    public static final C1804e2 f7539L;

    /* JADX INFO: renamed from: M */
    public static final C1780c2 f7540M;

    /* JADX INFO: renamed from: H */
    public byte f7541H;

    /* JADX INFO: renamed from: c */
    public int f7542c;

    /* JADX INFO: renamed from: d */
    public int f7543d;

    /* JADX INFO: renamed from: e */
    public int f7544e;

    /* JADX INFO: renamed from: f */
    public volatile Serializable f7545f;

    /* JADX INFO: renamed from: s */
    public int f7546s;

    static {
        AbstractC1823f9.m4037a(EnumC1811e9.PUBLIC, C1804e2.class.getName());
        C1804e2 c1804e2 = new C1804e2();
        c1804e2.f7543d = 0;
        c1804e2.f7544e = 0;
        c1804e2.f7545f = "";
        c1804e2.f7546s = 0;
        c1804e2.f7541H = (byte) -1;
        c1804e2.f7543d = 0;
        c1804e2.f7544e = 0;
        c1804e2.f7545f = "";
        c1804e2.f7546s = 0;
        f7539L = c1804e2;
        f7540M = new C1780c2();
    }

    @Override // com.google.protobuf.AbstractC1777c
    /* JADX INFO: renamed from: A */
    public final AbstractC1752a mo3886q() {
        return f7539L.mo3883d();
    }

    @Override // com.google.protobuf.AbstractC1777c
    /* JADX INFO: renamed from: B */
    public final AbstractC1752a mo3850B(InterfaceC1765b interfaceC1765b) {
        C1792d2 c1792d2 = new C1792d2(interfaceC1765b);
        c1792d2.f7504f = 0;
        c1792d2.f7505s = 0;
        c1792d2.f7501H = "";
        c1792d2.f7502L = 0;
        return c1792d2;
    }

    @Override // com.google.protobuf.AbstractC1880k6
    /* JADX INFO: renamed from: J */
    public final C1856i6 mo3851J() {
        C1856i6 c1856i6 = AbstractC2045y3.f8263J;
        c1856i6.mo4132c(C1804e2.class, C1792d2.class);
        return c1856i6;
    }

    /* JADX INFO: renamed from: N */
    public final String m4002N() {
        Serializable serializable = this.f7545f;
        if (serializable instanceof String) {
            return (String) serializable;
        }
        ByteString byteString = (ByteString) serializable;
        String strM3836D = byteString.m3836D();
        if (byteString.mo3845v()) {
            this.f7545f = strM3836D;
        }
        return strM3836D;
    }

    /* JADX INFO: renamed from: O */
    public final boolean m4003O() {
        return (this.f7542c & 4) != 0;
    }

    /* JADX INFO: renamed from: P */
    public final boolean m4004P() {
        return (this.f7542c & 2) != 0;
    }

    /* JADX INFO: renamed from: Q */
    public final boolean m4005Q() {
        return (this.f7542c & 8) != 0;
    }

    @Override // com.google.protobuf.AbstractC1777c, com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: R, reason: merged with bridge method [inline-methods] */
    public final C1792d2 mo3883d() {
        if (this == f7539L) {
            return new C1792d2();
        }
        C1792d2 c1792d2 = new C1792d2();
        c1792d2.m3986d0(this);
        return c1792d2;
    }

    @Override // com.google.protobuf.InterfaceC1882k8, com.google.protobuf.InterfaceC1906m8
    /* JADX INFO: renamed from: a */
    public final AbstractC1777c mo3881a() {
        return f7539L;
    }

    @Override // com.google.protobuf.InterfaceC1882k8
    /* JADX INFO: renamed from: b */
    public final boolean mo3882b() {
        byte b9 = this.f7541H;
        if (b9 == 1) {
            return true;
        }
        if (b9 == 0) {
            return false;
        }
        this.f7541H = (byte) 1;
        return true;
    }

    @Override // com.google.protobuf.AbstractC1777c
    public final boolean equals(Object obj) {
        if (obj != this) {
            if (!(obj instanceof C1804e2)) {
                return super.equals(obj);
            }
            C1804e2 c1804e2 = (C1804e2) obj;
            int i11 = this.f7542c;
            if (((i11 & 1) != 0) != ((c1804e2.f7542c & 1) != 0) || (((i11 & 1) != 0 && this.f7543d != c1804e2.f7543d) || m4004P() != c1804e2.m4004P() || ((m4004P() && this.f7544e != c1804e2.f7544e) || m4003O() != c1804e2.m4003O() || ((m4003O() && !m4002N().equals(c1804e2.m4002N())) || m4005Q() != c1804e2.m4005Q() || ((m4005Q() && this.f7546s != c1804e2.f7546s) || !this.f7740b.equals(c1804e2.f7740b)))))) {
                return false;
            }
        }
        return true;
    }

    @Override // com.google.protobuf.AbstractC1880k6, com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: f */
    public final void mo3884f(AbstractC1993u abstractC1993u) {
        if ((this.f7542c & 1) != 0) {
            abstractC1993u.mo4595z(1, this.f7543d);
        }
        if ((this.f7542c & 2) != 0) {
            abstractC1993u.mo4595z(2, this.f7544e);
        }
        if ((this.f7542c & 4) != 0) {
            AbstractC1880k6.m4221M(abstractC1993u, 3, this.f7545f);
        }
        if ((this.f7542c & 8) != 0) {
            abstractC1993u.mo4595z(4, this.f7546s);
        }
        this.f7740b.mo3884f(abstractC1993u);
    }

    @Override // com.google.protobuf.AbstractC1777c
    public final int hashCode() {
        int i11 = this.memoizedHashCode;
        if (i11 != 0) {
            return i11;
        }
        int iHashCode = AbstractC2045y3.f8262I.hashCode() + 779;
        if ((this.f7542c & 1) != 0) {
            iHashCode = AbstractC8471a.m17540a(iHashCode, 37, 1, 53) + this.f7543d;
        }
        if (m4004P()) {
            iHashCode = AbstractC8471a.m17540a(iHashCode, 37, 2, 53) + this.f7544e;
        }
        if (m4003O()) {
            iHashCode = AbstractC8471a.m17540a(iHashCode, 37, 3, 53) + m4002N().hashCode();
        }
        if (m4005Q()) {
            iHashCode = AbstractC8471a.m17540a(iHashCode, 37, 4, 53) + this.f7546s;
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
        int iM4637e = (this.f7542c & 1) != 0 ? AbstractC1993u.m4637e(1, this.f7543d) : 0;
        if ((this.f7542c & 2) != 0) {
            iM4637e += AbstractC1993u.m4637e(2, this.f7544e);
        }
        if ((this.f7542c & 4) != 0) {
            iM4637e += AbstractC1880k6.m4217F(3, this.f7545f);
        }
        if ((this.f7542c & 8) != 0) {
            iM4637e += AbstractC1993u.m4637e(4, this.f7546s);
        }
        int iMo3885k = this.f7740b.mo3885k() + iM4637e;
        this.f7468a = iMo3885k;
        return iMo3885k;
    }

    @Override // com.google.protobuf.AbstractC1777c, com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: q */
    public final InterfaceC1858i8 mo3886q() {
        return f7539L.mo3883d();
    }

    @Override // com.google.protobuf.AbstractC1880k6, com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: v */
    public final InterfaceC2026w8 mo3887v() {
        return f7540M;
    }

    @Override // com.google.protobuf.InterfaceC1882k8, com.google.protobuf.InterfaceC1906m8
    /* JADX INFO: renamed from: a */
    public final InterfaceC1870j8 mo3881a() {
        return f7539L;
    }
}
