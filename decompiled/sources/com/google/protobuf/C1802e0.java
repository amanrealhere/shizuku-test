package com.google.protobuf;

import java.io.Serializable;
import java.util.Collections;
import java.util.List;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: com.google.protobuf.e0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1802e0 extends AbstractC1880k6 {

    /* JADX INFO: renamed from: V1 */
    public static final C1802e0 f7525V1;

    /* JADX INFO: renamed from: h2 */
    public static final C2017w f7526h2;

    /* JADX INFO: renamed from: H */
    public List f7527H;

    /* JADX INFO: renamed from: L */
    public List f7528L;

    /* JADX INFO: renamed from: M */
    public List f7529M;

    /* JADX INFO: renamed from: Q */
    public C1972s2 f7530Q;

    /* JADX INFO: renamed from: X */
    public List f7531X;

    /* JADX INFO: renamed from: Y */
    public C1893l7 f7532Y;

    /* JADX INFO: renamed from: Z */
    public byte f7533Z;

    /* JADX INFO: renamed from: c */
    public int f7534c;

    /* JADX INFO: renamed from: d */
    public volatile Serializable f7535d;

    /* JADX INFO: renamed from: e */
    public List f7536e;

    /* JADX INFO: renamed from: f */
    public List f7537f;

    /* JADX INFO: renamed from: s */
    public List f7538s;

    static {
        AbstractC1823f9.m4037a(EnumC1811e9.PUBLIC, C1802e0.class.getName());
        C1802e0 c1802e0 = new C1802e0();
        c1802e0.f7535d = "";
        C1893l7 c1893l7 = C1893l7.f7800c;
        c1802e0.f7532Y = c1893l7;
        c1802e0.f7533Z = (byte) -1;
        c1802e0.f7535d = "";
        List list = Collections.EMPTY_LIST;
        c1802e0.f7536e = list;
        c1802e0.f7537f = list;
        c1802e0.f7538s = list;
        c1802e0.f7527H = list;
        c1802e0.f7528L = list;
        c1802e0.f7529M = list;
        c1802e0.f7531X = list;
        c1802e0.f7532Y = c1893l7;
        f7525V1 = c1802e0;
        f7526h2 = new C2017w();
    }

    @Override // com.google.protobuf.AbstractC1777c
    /* JADX INFO: renamed from: A */
    public final AbstractC1752a mo3886q() {
        return f7525V1.mo3883d();
    }

    @Override // com.google.protobuf.AbstractC1777c
    /* JADX INFO: renamed from: B */
    public final AbstractC1752a mo3850B(InterfaceC1765b interfaceC1765b) {
        C2029x c2029x = new C2029x(interfaceC1765b);
        c2029x.f8205f = "";
        List list = Collections.EMPTY_LIST;
        c2029x.f8207s = list;
        c2029x.f8196H = list;
        c2029x.f8197L = list;
        c2029x.f8198M = list;
        c2029x.f8199Q = list;
        c2029x.f8201X = list;
        c2029x.f8200V1 = list;
        c2029x.f8206h2 = C1893l7.f7800c;
        return c2029x;
    }

    @Override // com.google.protobuf.AbstractC1880k6
    /* JADX INFO: renamed from: J */
    public final C1856i6 mo3851J() {
        C1856i6 c1856i6 = AbstractC2045y3.f8286d;
        c1856i6.mo4132c(C1802e0.class, C2029x.class);
        return c1856i6;
    }

    /* JADX INFO: renamed from: N */
    public final String m3997N() {
        Serializable serializable = this.f7535d;
        if (serializable instanceof String) {
            return (String) serializable;
        }
        ByteString byteString = (ByteString) serializable;
        String strM3836D = byteString.m3836D();
        if (byteString.mo3845v()) {
            this.f7535d = strM3836D;
        }
        return strM3836D;
    }

    /* JADX INFO: renamed from: O */
    public final C1972s2 m3998O() {
        C1972s2 c1972s2 = this.f7530Q;
        return c1972s2 == null ? C1972s2.f8067Y : c1972s2;
    }

    /* JADX INFO: renamed from: P */
    public final boolean m3999P() {
        return (this.f7534c & 2) != 0;
    }

    @Override // com.google.protobuf.AbstractC1777c, com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: Q, reason: merged with bridge method [inline-methods] */
    public final C2029x mo3883d() {
        if (this == f7525V1) {
            return new C2029x();
        }
        C2029x c2029x = new C2029x();
        c2029x.m4729f0(this);
        return c2029x;
    }

    @Override // com.google.protobuf.InterfaceC1882k8, com.google.protobuf.InterfaceC1906m8
    /* JADX INFO: renamed from: a */
    public final AbstractC1777c mo3881a() {
        return f7525V1;
    }

    @Override // com.google.protobuf.InterfaceC1882k8
    /* JADX INFO: renamed from: b */
    public final boolean mo3882b() {
        byte b9 = this.f7533Z;
        if (b9 == 1) {
            return true;
        }
        if (b9 == 0) {
            return false;
        }
        for (int i11 = 0; i11 < this.f7536e.size(); i11++) {
            if (!((C2007v1) this.f7536e.get(i11)).mo3882b()) {
                this.f7533Z = (byte) 0;
                return false;
            }
        }
        for (int i12 = 0; i12 < this.f7537f.size(); i12++) {
            if (!((C2007v1) this.f7537f.get(i12)).mo3882b()) {
                this.f7533Z = (byte) 0;
                return false;
            }
        }
        for (int i13 = 0; i13 < this.f7538s.size(); i13++) {
            if (!((C1802e0) this.f7538s.get(i13)).mo3882b()) {
                this.f7533Z = (byte) 0;
                return false;
            }
        }
        for (int i14 = 0; i14 < this.f7527H.size(); i14++) {
            if (!((C1886l0) this.f7527H.get(i14)).mo3882b()) {
                this.f7533Z = (byte) 0;
                return false;
            }
        }
        for (int i15 = 0; i15 < this.f7528L.size(); i15++) {
            if (!((C1753a0) this.f7528L.get(i15)).mo3882b()) {
                this.f7533Z = (byte) 0;
                return false;
            }
        }
        for (int i16 = 0; i16 < this.f7529M.size(); i16++) {
            if (!((C1781c3) this.f7529M.get(i16)).mo3882b()) {
                this.f7533Z = (byte) 0;
                return false;
            }
        }
        if (!m3999P() || m3998O().mo3882b()) {
            this.f7533Z = (byte) 1;
            return true;
        }
        this.f7533Z = (byte) 0;
        return false;
    }

    @Override // com.google.protobuf.AbstractC1777c
    public final boolean equals(Object obj) {
        if (obj != this) {
            if (!(obj instanceof C1802e0)) {
                return super.equals(obj);
            }
            C1802e0 c1802e0 = (C1802e0) obj;
            int i11 = this.f7534c;
            if (((i11 & 1) != 0) != ((c1802e0.f7534c & 1) != 0) || (((i11 & 1) != 0 && !m3997N().equals(c1802e0.m3997N())) || !this.f7536e.equals(c1802e0.f7536e) || !this.f7537f.equals(c1802e0.f7537f) || !this.f7538s.equals(c1802e0.f7538s) || !this.f7527H.equals(c1802e0.f7527H) || !this.f7528L.equals(c1802e0.f7528L) || !this.f7529M.equals(c1802e0.f7529M) || m3999P() != c1802e0.m3999P() || ((m3999P() && !m3998O().equals(c1802e0.m3998O())) || !this.f7531X.equals(c1802e0.f7531X) || !this.f7532Y.equals(c1802e0.f7532Y) || !this.f7740b.equals(c1802e0.f7740b)))) {
                return false;
            }
        }
        return true;
    }

    @Override // com.google.protobuf.AbstractC1880k6, com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: f */
    public final void mo3884f(AbstractC1993u abstractC1993u) {
        if ((this.f7534c & 1) != 0) {
            AbstractC1880k6.m4221M(abstractC1993u, 1, this.f7535d);
        }
        for (int i11 = 0; i11 < this.f7536e.size(); i11++) {
            abstractC1993u.mo4571B(2, (InterfaceC1870j8) this.f7536e.get(i11));
        }
        for (int i12 = 0; i12 < this.f7538s.size(); i12++) {
            abstractC1993u.mo4571B(3, (InterfaceC1870j8) this.f7538s.get(i12));
        }
        for (int i13 = 0; i13 < this.f7527H.size(); i13++) {
            abstractC1993u.mo4571B(4, (InterfaceC1870j8) this.f7527H.get(i13));
        }
        for (int i14 = 0; i14 < this.f7528L.size(); i14++) {
            abstractC1993u.mo4571B(5, (InterfaceC1870j8) this.f7528L.get(i14));
        }
        for (int i15 = 0; i15 < this.f7537f.size(); i15++) {
            abstractC1993u.mo4571B(6, (InterfaceC1870j8) this.f7537f.get(i15));
        }
        if ((this.f7534c & 2) != 0) {
            abstractC1993u.mo4571B(7, m3998O());
        }
        for (int i16 = 0; i16 < this.f7529M.size(); i16++) {
            abstractC1993u.mo4571B(8, (InterfaceC1870j8) this.f7529M.get(i16));
        }
        for (int i17 = 0; i17 < this.f7531X.size(); i17++) {
            abstractC1993u.mo4571B(9, (InterfaceC1870j8) this.f7531X.get(i17));
        }
        for (int i18 = 0; i18 < this.f7532Y.f7801b.size(); i18++) {
            AbstractC1880k6.m4221M(abstractC1993u, 10, this.f7532Y.f7801b.get(i18));
        }
        this.f7740b.mo3884f(abstractC1993u);
    }

    @Override // com.google.protobuf.AbstractC1777c
    public final int hashCode() {
        int i11 = this.memoizedHashCode;
        if (i11 != 0) {
            return i11;
        }
        int iHashCode = AbstractC2045y3.f8284c.hashCode() + 779;
        if ((this.f7534c & 1) != 0) {
            iHashCode = AbstractC8471a.m17540a(iHashCode, 37, 1, 53) + m3997N().hashCode();
        }
        if (this.f7536e.size() > 0) {
            iHashCode = AbstractC8471a.m17540a(iHashCode, 37, 2, 53) + this.f7536e.hashCode();
        }
        if (this.f7537f.size() > 0) {
            iHashCode = AbstractC8471a.m17540a(iHashCode, 37, 6, 53) + this.f7537f.hashCode();
        }
        if (this.f7538s.size() > 0) {
            iHashCode = AbstractC8471a.m17540a(iHashCode, 37, 3, 53) + this.f7538s.hashCode();
        }
        if (this.f7527H.size() > 0) {
            iHashCode = AbstractC8471a.m17540a(iHashCode, 37, 4, 53) + this.f7527H.hashCode();
        }
        if (this.f7528L.size() > 0) {
            iHashCode = AbstractC8471a.m17540a(iHashCode, 37, 5, 53) + this.f7528L.hashCode();
        }
        if (this.f7529M.size() > 0) {
            iHashCode = AbstractC8471a.m17540a(iHashCode, 37, 8, 53) + this.f7529M.hashCode();
        }
        if (m3999P()) {
            iHashCode = AbstractC8471a.m17540a(iHashCode, 37, 7, 53) + m3998O().hashCode();
        }
        if (this.f7531X.size() > 0) {
            iHashCode = AbstractC8471a.m17540a(iHashCode, 37, 9, 53) + this.f7531X.hashCode();
        }
        if (this.f7532Y.f7801b.size() > 0) {
            iHashCode = AbstractC8471a.m17540a(iHashCode, 37, 10, 53) + this.f7532Y.hashCode();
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
        int iM4217F = (this.f7534c & 1) != 0 ? AbstractC1880k6.m4217F(1, this.f7535d) : 0;
        for (int i12 = 0; i12 < this.f7536e.size(); i12++) {
            iM4217F += AbstractC1993u.m4640h(2, (InterfaceC1870j8) this.f7536e.get(i12));
        }
        for (int i13 = 0; i13 < this.f7538s.size(); i13++) {
            iM4217F += AbstractC1993u.m4640h(3, (InterfaceC1870j8) this.f7538s.get(i13));
        }
        for (int i14 = 0; i14 < this.f7527H.size(); i14++) {
            iM4217F += AbstractC1993u.m4640h(4, (InterfaceC1870j8) this.f7527H.get(i14));
        }
        for (int i15 = 0; i15 < this.f7528L.size(); i15++) {
            iM4217F += AbstractC1993u.m4640h(5, (InterfaceC1870j8) this.f7528L.get(i15));
        }
        for (int i16 = 0; i16 < this.f7537f.size(); i16++) {
            iM4217F += AbstractC1993u.m4640h(6, (InterfaceC1870j8) this.f7537f.get(i16));
        }
        if ((this.f7534c & 2) != 0) {
            iM4217F += AbstractC1993u.m4640h(7, m3998O());
        }
        for (int i17 = 0; i17 < this.f7529M.size(); i17++) {
            iM4217F += AbstractC1993u.m4640h(8, (InterfaceC1870j8) this.f7529M.get(i17));
        }
        for (int i18 = 0; i18 < this.f7531X.size(); i18++) {
            iM4217F += AbstractC1993u.m4640h(9, (InterfaceC1870j8) this.f7531X.get(i18));
        }
        int iM4218G = 0;
        for (int i19 = 0; i19 < this.f7532Y.f7801b.size(); i19++) {
            iM4218G += AbstractC1880k6.m4218G(this.f7532Y.f7801b.get(i19));
        }
        int iMo3885k = this.f7740b.mo3885k() + this.f7532Y.f7801b.size() + iM4217F + iM4218G;
        this.f7468a = iMo3885k;
        return iMo3885k;
    }

    @Override // com.google.protobuf.AbstractC1777c, com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: q */
    public final InterfaceC1858i8 mo3886q() {
        return f7525V1.mo3883d();
    }

    @Override // com.google.protobuf.AbstractC1880k6, com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: v */
    public final InterfaceC2026w8 mo3887v() {
        return f7526h2;
    }

    @Override // com.google.protobuf.InterfaceC1882k8, com.google.protobuf.InterfaceC1906m8
    /* JADX INFO: renamed from: a */
    public final InterfaceC1870j8 mo3881a() {
        return f7525V1;
    }
}
