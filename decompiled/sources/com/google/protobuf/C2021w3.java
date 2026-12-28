package com.google.protobuf;

import java.io.Serializable;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: com.google.protobuf.w3 */
/* JADX INFO: loaded from: classes.dex */
public final class C2021w3 extends AbstractC1880k6 {

    /* JADX INFO: renamed from: H */
    public static final C1997u3 f8185H;

    /* JADX INFO: renamed from: s */
    public static final C2021w3 f8186s;

    /* JADX INFO: renamed from: c */
    public int f8187c;

    /* JADX INFO: renamed from: d */
    public volatile Serializable f8188d;

    /* JADX INFO: renamed from: e */
    public boolean f8189e;

    /* JADX INFO: renamed from: f */
    public byte f8190f;

    static {
        AbstractC1823f9.m4037a(EnumC1811e9.PUBLIC, C2021w3.class.getName());
        C2021w3 c2021w3 = new C2021w3();
        c2021w3.f8188d = "";
        c2021w3.f8189e = false;
        c2021w3.f8190f = (byte) -1;
        c2021w3.f8188d = "";
        f8186s = c2021w3;
        f8185H = new C1997u3();
    }

    @Override // com.google.protobuf.AbstractC1777c
    /* JADX INFO: renamed from: A */
    public final AbstractC1752a mo3886q() {
        return f8186s.mo3883d();
    }

    @Override // com.google.protobuf.AbstractC1777c
    /* JADX INFO: renamed from: B */
    public final AbstractC1752a mo3850B(InterfaceC1765b interfaceC1765b) {
        C2009v3 c2009v3 = new C2009v3(interfaceC1765b);
        c2009v3.f8168f = "";
        return c2009v3;
    }

    @Override // com.google.protobuf.AbstractC1880k6
    /* JADX INFO: renamed from: J */
    public final C1856i6 mo3851J() {
        C1856i6 c1856i6 = AbstractC2045y3.f8277X;
        c1856i6.mo4132c(C2021w3.class, C2009v3.class);
        return c1856i6;
    }

    /* JADX INFO: renamed from: N */
    public final String m4717N() {
        Serializable serializable = this.f8188d;
        if (serializable instanceof String) {
            return (String) serializable;
        }
        ByteString byteString = (ByteString) serializable;
        String strM3836D = byteString.m3836D();
        if (byteString.mo3845v()) {
            this.f8188d = strM3836D;
        }
        return strM3836D;
    }

    /* JADX INFO: renamed from: O */
    public final boolean m4718O() {
        return (this.f8187c & 2) != 0;
    }

    /* JADX INFO: renamed from: P */
    public final boolean m4719P() {
        return (this.f8187c & 1) != 0;
    }

    @Override // com.google.protobuf.AbstractC1777c, com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: Q, reason: merged with bridge method [inline-methods] */
    public final C2009v3 mo3883d() {
        if (this == f8186s) {
            return new C2009v3();
        }
        C2009v3 c2009v3 = new C2009v3();
        c2009v3.m4708d0(this);
        return c2009v3;
    }

    @Override // com.google.protobuf.InterfaceC1882k8, com.google.protobuf.InterfaceC1906m8
    /* JADX INFO: renamed from: a */
    public final AbstractC1777c mo3881a() {
        return f8186s;
    }

    @Override // com.google.protobuf.InterfaceC1882k8
    /* JADX INFO: renamed from: b */
    public final boolean mo3882b() {
        byte b9 = this.f8190f;
        if (b9 == 1) {
            return true;
        }
        if (b9 == 0) {
            return false;
        }
        if (!m4719P()) {
            this.f8190f = (byte) 0;
            return false;
        }
        if (m4718O()) {
            this.f8190f = (byte) 1;
            return true;
        }
        this.f8190f = (byte) 0;
        return false;
    }

    @Override // com.google.protobuf.AbstractC1777c
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C2021w3)) {
            return super.equals(obj);
        }
        C2021w3 c2021w3 = (C2021w3) obj;
        if (m4719P() != c2021w3.m4719P()) {
            return false;
        }
        if ((!m4719P() || m4717N().equals(c2021w3.m4717N())) && m4718O() == c2021w3.m4718O()) {
            return (!m4718O() || this.f8189e == c2021w3.f8189e) && this.f7740b.equals(c2021w3.f7740b);
        }
        return false;
    }

    @Override // com.google.protobuf.AbstractC1880k6, com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: f */
    public final void mo3884f(AbstractC1993u abstractC1993u) {
        if ((this.f8187c & 1) != 0) {
            AbstractC1880k6.m4221M(abstractC1993u, 1, this.f8188d);
        }
        if ((this.f8187c & 2) != 0) {
            abstractC1993u.mo4587r(2, this.f8189e);
        }
        this.f7740b.mo3884f(abstractC1993u);
    }

    @Override // com.google.protobuf.AbstractC1777c
    public final int hashCode() {
        int i11 = this.memoizedHashCode;
        if (i11 != 0) {
            return i11;
        }
        int iHashCode = AbstractC2045y3.f8276W.hashCode() + 779;
        if (m4719P()) {
            iHashCode = AbstractC8471a.m17540a(iHashCode, 37, 1, 53) + m4717N().hashCode();
        }
        if (m4718O()) {
            iHashCode = AbstractC8471a.m17540a(iHashCode, 37, 2, 53) + AbstractC2048y6.m4761b(this.f8189e);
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
        int iM4217F = (this.f8187c & 1) != 0 ? AbstractC1880k6.m4217F(1, this.f8188d) : 0;
        if ((this.f8187c & 2) != 0) {
            iM4217F += AbstractC1993u.m4635c(2);
        }
        int iMo3885k = this.f7740b.mo3885k() + iM4217F;
        this.f7468a = iMo3885k;
        return iMo3885k;
    }

    @Override // com.google.protobuf.AbstractC1777c, com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: q */
    public final InterfaceC1858i8 mo3886q() {
        return f8186s.mo3883d();
    }

    @Override // com.google.protobuf.AbstractC1880k6, com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: v */
    public final InterfaceC2026w8 mo3887v() {
        return f8185H;
    }

    @Override // com.google.protobuf.InterfaceC1882k8, com.google.protobuf.InterfaceC1906m8
    /* JADX INFO: renamed from: a */
    public final InterfaceC1870j8 mo3881a() {
        return f8186s;
    }
}
