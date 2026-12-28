package com.google.protobuf;

import java.io.Serializable;
import java.util.Collections;
import java.util.List;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: com.google.protobuf.l0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1886l0 extends AbstractC1880k6 {

    /* JADX INFO: renamed from: M */
    public static final C1886l0 f7753M;

    /* JADX INFO: renamed from: Q */
    public static final C1826g0 f7754Q;

    /* JADX INFO: renamed from: H */
    public C1893l7 f7755H;

    /* JADX INFO: renamed from: L */
    public byte f7756L;

    /* JADX INFO: renamed from: c */
    public int f7757c;

    /* JADX INFO: renamed from: d */
    public volatile Serializable f7758d;

    /* JADX INFO: renamed from: e */
    public List f7759e;

    /* JADX INFO: renamed from: f */
    public C1922o0 f7760f;

    /* JADX INFO: renamed from: s */
    public List f7761s;

    static {
        AbstractC1823f9.m4037a(EnumC1811e9.PUBLIC, C1886l0.class.getName());
        C1886l0 c1886l0 = new C1886l0();
        c1886l0.f7758d = "";
        C1893l7 c1893l7 = C1893l7.f7800c;
        c1886l0.f7755H = c1893l7;
        c1886l0.f7756L = (byte) -1;
        c1886l0.f7758d = "";
        List list = Collections.EMPTY_LIST;
        c1886l0.f7759e = list;
        c1886l0.f7761s = list;
        c1886l0.f7755H = c1893l7;
        f7753M = c1886l0;
        f7754Q = new C1826g0();
    }

    @Override // com.google.protobuf.AbstractC1777c
    /* JADX INFO: renamed from: A */
    public final AbstractC1752a mo3886q() {
        return f7753M.mo3883d();
    }

    @Override // com.google.protobuf.AbstractC1777c
    /* JADX INFO: renamed from: B */
    public final AbstractC1752a mo3850B(InterfaceC1765b interfaceC1765b) {
        C1838h0 c1838h0 = new C1838h0(interfaceC1765b);
        c1838h0.f7605f = "";
        List list = Collections.EMPTY_LIST;
        c1838h0.f7606s = list;
        c1838h0.f7602M = list;
        c1838h0.f7603Q = C1893l7.f7800c;
        return c1838h0;
    }

    @Override // com.google.protobuf.AbstractC1880k6
    /* JADX INFO: renamed from: J */
    public final C1856i6 mo3851J() {
        C1856i6 c1856i6 = AbstractC2045y3.f8306r;
        c1856i6.mo4132c(C1886l0.class, C1838h0.class);
        return c1856i6;
    }

    /* JADX INFO: renamed from: N */
    public final String m4241N() {
        Serializable serializable = this.f7758d;
        if (serializable instanceof String) {
            return (String) serializable;
        }
        ByteString byteString = (ByteString) serializable;
        String strM3836D = byteString.m3836D();
        if (byteString.mo3845v()) {
            this.f7758d = strM3836D;
        }
        return strM3836D;
    }

    /* JADX INFO: renamed from: O */
    public final C1922o0 m4242O() {
        C1922o0 c1922o0 = this.f7760f;
        return c1922o0 == null ? C1922o0.f7877Q : c1922o0;
    }

    /* JADX INFO: renamed from: P */
    public final boolean m4243P() {
        return (this.f7757c & 2) != 0;
    }

    @Override // com.google.protobuf.AbstractC1777c, com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: Q, reason: merged with bridge method [inline-methods] */
    public final C1838h0 mo3883d() {
        if (this == f7753M) {
            return new C1838h0();
        }
        C1838h0 c1838h0 = new C1838h0();
        c1838h0.m4068e0(this);
        return c1838h0;
    }

    @Override // com.google.protobuf.InterfaceC1882k8, com.google.protobuf.InterfaceC1906m8
    /* JADX INFO: renamed from: a */
    public final AbstractC1777c mo3881a() {
        return f7753M;
    }

    @Override // com.google.protobuf.InterfaceC1882k8
    /* JADX INFO: renamed from: b */
    public final boolean mo3882b() {
        byte b9 = this.f7756L;
        if (b9 == 1) {
            return true;
        }
        if (b9 == 0) {
            return false;
        }
        for (int i11 = 0; i11 < this.f7759e.size(); i11++) {
            if (!((C1958r0) this.f7759e.get(i11)).mo3882b()) {
                this.f7756L = (byte) 0;
                return false;
            }
        }
        if (!m4243P() || m4242O().mo3882b()) {
            this.f7756L = (byte) 1;
            return true;
        }
        this.f7756L = (byte) 0;
        return false;
    }

    @Override // com.google.protobuf.AbstractC1777c
    public final boolean equals(Object obj) {
        if (obj != this) {
            if (!(obj instanceof C1886l0)) {
                return super.equals(obj);
            }
            C1886l0 c1886l0 = (C1886l0) obj;
            int i11 = this.f7757c;
            if (((i11 & 1) != 0) != ((c1886l0.f7757c & 1) != 0) || (((i11 & 1) != 0 && !m4241N().equals(c1886l0.m4241N())) || !this.f7759e.equals(c1886l0.f7759e) || m4243P() != c1886l0.m4243P() || ((m4243P() && !m4242O().equals(c1886l0.m4242O())) || !this.f7761s.equals(c1886l0.f7761s) || !this.f7755H.equals(c1886l0.f7755H) || !this.f7740b.equals(c1886l0.f7740b)))) {
                return false;
            }
        }
        return true;
    }

    @Override // com.google.protobuf.AbstractC1880k6, com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: f */
    public final void mo3884f(AbstractC1993u abstractC1993u) {
        if ((this.f7757c & 1) != 0) {
            AbstractC1880k6.m4221M(abstractC1993u, 1, this.f7758d);
        }
        for (int i11 = 0; i11 < this.f7759e.size(); i11++) {
            abstractC1993u.mo4571B(2, (InterfaceC1870j8) this.f7759e.get(i11));
        }
        if ((this.f7757c & 2) != 0) {
            abstractC1993u.mo4571B(3, m4242O());
        }
        for (int i12 = 0; i12 < this.f7761s.size(); i12++) {
            abstractC1993u.mo4571B(4, (InterfaceC1870j8) this.f7761s.get(i12));
        }
        for (int i13 = 0; i13 < this.f7755H.f7801b.size(); i13++) {
            AbstractC1880k6.m4221M(abstractC1993u, 5, this.f7755H.f7801b.get(i13));
        }
        this.f7740b.mo3884f(abstractC1993u);
    }

    @Override // com.google.protobuf.AbstractC1777c
    public final int hashCode() {
        int i11 = this.memoizedHashCode;
        if (i11 != 0) {
            return i11;
        }
        int iHashCode = AbstractC2045y3.f8305q.hashCode() + 779;
        if ((this.f7757c & 1) != 0) {
            iHashCode = AbstractC8471a.m17540a(iHashCode, 37, 1, 53) + m4241N().hashCode();
        }
        if (this.f7759e.size() > 0) {
            iHashCode = AbstractC8471a.m17540a(iHashCode, 37, 2, 53) + this.f7759e.hashCode();
        }
        if (m4243P()) {
            iHashCode = AbstractC8471a.m17540a(iHashCode, 37, 3, 53) + m4242O().hashCode();
        }
        if (this.f7761s.size() > 0) {
            iHashCode = AbstractC8471a.m17540a(iHashCode, 37, 4, 53) + this.f7761s.hashCode();
        }
        if (this.f7755H.f7801b.size() > 0) {
            iHashCode = AbstractC8471a.m17540a(iHashCode, 37, 5, 53) + this.f7755H.hashCode();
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
        int iM4217F = (this.f7757c & 1) != 0 ? AbstractC1880k6.m4217F(1, this.f7758d) : 0;
        for (int i12 = 0; i12 < this.f7759e.size(); i12++) {
            iM4217F += AbstractC1993u.m4640h(2, (InterfaceC1870j8) this.f7759e.get(i12));
        }
        if ((this.f7757c & 2) != 0) {
            iM4217F += AbstractC1993u.m4640h(3, m4242O());
        }
        for (int i13 = 0; i13 < this.f7761s.size(); i13++) {
            iM4217F += AbstractC1993u.m4640h(4, (InterfaceC1870j8) this.f7761s.get(i13));
        }
        int iM4218G = 0;
        for (int i14 = 0; i14 < this.f7755H.f7801b.size(); i14++) {
            iM4218G += AbstractC1880k6.m4218G(this.f7755H.f7801b.get(i14));
        }
        int iMo3885k = this.f7740b.mo3885k() + this.f7755H.f7801b.size() + iM4217F + iM4218G;
        this.f7468a = iMo3885k;
        return iMo3885k;
    }

    @Override // com.google.protobuf.AbstractC1777c, com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: q */
    public final InterfaceC1858i8 mo3886q() {
        return f7753M.mo3883d();
    }

    @Override // com.google.protobuf.AbstractC1880k6, com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: v */
    public final InterfaceC2026w8 mo3887v() {
        return f7754Q;
    }

    @Override // com.google.protobuf.InterfaceC1882k8, com.google.protobuf.InterfaceC1906m8
    /* JADX INFO: renamed from: a */
    public final InterfaceC1870j8 mo3881a() {
        return f7753M;
    }
}
