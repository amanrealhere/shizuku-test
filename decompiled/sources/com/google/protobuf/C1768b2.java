package com.google.protobuf;

import java.io.Serializable;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: com.google.protobuf.b2 */
/* JADX INFO: loaded from: classes.dex */
public final class C1768b2 extends AbstractC1880k6 {

    /* JADX INFO: renamed from: H */
    public static final C2055z1 f7434H;

    /* JADX INFO: renamed from: s */
    public static final C1768b2 f7435s;

    /* JADX INFO: renamed from: c */
    public int f7436c;

    /* JADX INFO: renamed from: d */
    public int f7437d;

    /* JADX INFO: renamed from: e */
    public volatile Serializable f7438e;

    /* JADX INFO: renamed from: f */
    public byte f7439f;

    static {
        AbstractC1823f9.m4037a(EnumC1811e9.PUBLIC, C1768b2.class.getName());
        C1768b2 c1768b2 = new C1768b2();
        c1768b2.f7437d = 0;
        c1768b2.f7438e = "";
        c1768b2.f7439f = (byte) -1;
        c1768b2.f7437d = 0;
        c1768b2.f7438e = "";
        f7435s = c1768b2;
        f7434H = new C2055z1();
    }

    @Override // com.google.protobuf.AbstractC1777c
    /* JADX INFO: renamed from: A */
    public final AbstractC1752a mo3886q() {
        return f7435s.mo3883d();
    }

    @Override // com.google.protobuf.AbstractC1777c
    /* JADX INFO: renamed from: B */
    public final AbstractC1752a mo3850B(InterfaceC1765b interfaceC1765b) {
        C1755a2 c1755a2 = new C1755a2(interfaceC1765b);
        c1755a2.f7399f = 0;
        c1755a2.f7400s = "";
        return c1755a2;
    }

    @Override // com.google.protobuf.AbstractC1880k6
    /* JADX INFO: renamed from: J */
    public final C1856i6 mo3851J() {
        C1856i6 c1856i6 = AbstractC2045y3.f8261H;
        c1856i6.mo4132c(C1768b2.class, C1755a2.class);
        return c1856i6;
    }

    /* JADX INFO: renamed from: N */
    public final String m3929N() {
        Serializable serializable = this.f7438e;
        if (serializable instanceof String) {
            return (String) serializable;
        }
        ByteString byteString = (ByteString) serializable;
        String strM3836D = byteString.m3836D();
        if (byteString.mo3845v()) {
            this.f7438e = strM3836D;
        }
        return strM3836D;
    }

    /* JADX INFO: renamed from: O */
    public final boolean m3930O() {
        return (this.f7436c & 2) != 0;
    }

    @Override // com.google.protobuf.AbstractC1777c, com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: P, reason: merged with bridge method [inline-methods] */
    public final C1755a2 mo3883d() {
        if (this == f7435s) {
            return new C1755a2();
        }
        C1755a2 c1755a2 = new C1755a2();
        c1755a2.m3891d0(this);
        return c1755a2;
    }

    @Override // com.google.protobuf.InterfaceC1882k8, com.google.protobuf.InterfaceC1906m8
    /* JADX INFO: renamed from: a */
    public final AbstractC1777c mo3881a() {
        return f7435s;
    }

    @Override // com.google.protobuf.InterfaceC1882k8
    /* JADX INFO: renamed from: b */
    public final boolean mo3882b() {
        byte b9 = this.f7439f;
        if (b9 == 1) {
            return true;
        }
        if (b9 == 0) {
            return false;
        }
        this.f7439f = (byte) 1;
        return true;
    }

    @Override // com.google.protobuf.AbstractC1777c
    public final boolean equals(Object obj) {
        if (obj != this) {
            if (!(obj instanceof C1768b2)) {
                return super.equals(obj);
            }
            C1768b2 c1768b2 = (C1768b2) obj;
            int i11 = this.f7436c;
            if (((i11 & 1) != 0) != ((c1768b2.f7436c & 1) != 0) || (((i11 & 1) != 0 && this.f7437d != c1768b2.f7437d) || m3930O() != c1768b2.m3930O() || ((m3930O() && !m3929N().equals(c1768b2.m3929N())) || !this.f7740b.equals(c1768b2.f7740b)))) {
                return false;
            }
        }
        return true;
    }

    @Override // com.google.protobuf.AbstractC1880k6, com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: f */
    public final void mo3884f(AbstractC1993u abstractC1993u) {
        if ((this.f7436c & 2) != 0) {
            AbstractC1880k6.m4221M(abstractC1993u, 2, this.f7438e);
        }
        if ((this.f7436c & 1) != 0) {
            abstractC1993u.mo4595z(3, this.f7437d);
        }
        this.f7740b.mo3884f(abstractC1993u);
    }

    @Override // com.google.protobuf.AbstractC1777c
    public final int hashCode() {
        int i11 = this.memoizedHashCode;
        if (i11 != 0) {
            return i11;
        }
        int iHashCode = AbstractC2045y3.f8260G.hashCode() + 779;
        if ((this.f7436c & 1) != 0) {
            iHashCode = AbstractC8471a.m17540a(iHashCode, 37, 3, 53) + this.f7437d;
        }
        if (m3930O()) {
            iHashCode = AbstractC8471a.m17540a(iHashCode, 37, 2, 53) + m3929N().hashCode();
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
        int iM4217F = (this.f7436c & 2) != 0 ? AbstractC1880k6.m4217F(2, this.f7438e) : 0;
        if ((this.f7436c & 1) != 0) {
            iM4217F += AbstractC1993u.m4637e(3, this.f7437d);
        }
        int iMo3885k = this.f7740b.mo3885k() + iM4217F;
        this.f7468a = iMo3885k;
        return iMo3885k;
    }

    @Override // com.google.protobuf.AbstractC1777c, com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: q */
    public final InterfaceC1858i8 mo3886q() {
        return f7435s.mo3883d();
    }

    @Override // com.google.protobuf.AbstractC1880k6, com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: v */
    public final InterfaceC2026w8 mo3887v() {
        return f7434H;
    }

    @Override // com.google.protobuf.InterfaceC1882k8, com.google.protobuf.InterfaceC1906m8
    /* JADX INFO: renamed from: a */
    public final InterfaceC1870j8 mo3881a() {
        return f7435s;
    }
}
