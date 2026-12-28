package com.google.protobuf;

import java.io.Serializable;
import java.util.Collections;
import java.util.List;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: com.google.protobuf.i3 */
/* JADX INFO: loaded from: classes.dex */
public final class C1853i3 extends AbstractC1880k6 {

    /* JADX INFO: renamed from: H */
    public static final C1853i3 f7645H;

    /* JADX INFO: renamed from: L */
    public static final C1829g3 f7646L;

    /* JADX INFO: renamed from: c */
    public int f7647c;

    /* JADX INFO: renamed from: d */
    public volatile Serializable f7648d;

    /* JADX INFO: renamed from: e */
    public List f7649e;

    /* JADX INFO: renamed from: f */
    public C1889l3 f7650f;

    /* JADX INFO: renamed from: s */
    public byte f7651s;

    static {
        AbstractC1823f9.m4037a(EnumC1811e9.PUBLIC, C1853i3.class.getName());
        C1853i3 c1853i3 = new C1853i3();
        c1853i3.f7648d = "";
        c1853i3.f7651s = (byte) -1;
        c1853i3.f7648d = "";
        c1853i3.f7649e = Collections.EMPTY_LIST;
        f7645H = c1853i3;
        f7646L = new C1829g3();
    }

    @Override // com.google.protobuf.AbstractC1777c
    /* JADX INFO: renamed from: A */
    public final AbstractC1752a mo3886q() {
        return f7645H.mo3883d();
    }

    @Override // com.google.protobuf.AbstractC1777c
    /* JADX INFO: renamed from: B */
    public final AbstractC1752a mo3850B(InterfaceC1765b interfaceC1765b) {
        C1841h3 c1841h3 = new C1841h3(interfaceC1765b);
        c1841h3.f7610f = "";
        c1841h3.f7611s = Collections.EMPTY_LIST;
        return c1841h3;
    }

    @Override // com.google.protobuf.AbstractC1880k6
    /* JADX INFO: renamed from: J */
    public final C1856i6 mo3851J() {
        C1856i6 c1856i6 = AbstractC2045y3.f8312x;
        c1856i6.mo4132c(C1853i3.class, C1841h3.class);
        return c1856i6;
    }

    /* JADX INFO: renamed from: N */
    public final String m4125N() {
        Serializable serializable = this.f7648d;
        if (serializable instanceof String) {
            return (String) serializable;
        }
        ByteString byteString = (ByteString) serializable;
        String strM3836D = byteString.m3836D();
        if (byteString.mo3845v()) {
            this.f7648d = strM3836D;
        }
        return strM3836D;
    }

    /* JADX INFO: renamed from: O */
    public final C1889l3 m4126O() {
        C1889l3 c1889l3 = this.f7650f;
        return c1889l3 == null ? C1889l3.f7779L : c1889l3;
    }

    /* JADX INFO: renamed from: P */
    public final boolean m4127P() {
        return (this.f7647c & 2) != 0;
    }

    @Override // com.google.protobuf.AbstractC1777c, com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: Q, reason: merged with bridge method [inline-methods] */
    public final C1841h3 mo3883d() {
        if (this == f7645H) {
            return new C1841h3();
        }
        C1841h3 c1841h3 = new C1841h3();
        c1841h3.m4073d0(this);
        return c1841h3;
    }

    @Override // com.google.protobuf.InterfaceC1882k8, com.google.protobuf.InterfaceC1906m8
    /* JADX INFO: renamed from: a */
    public final AbstractC1777c mo3881a() {
        return f7645H;
    }

    @Override // com.google.protobuf.InterfaceC1882k8
    /* JADX INFO: renamed from: b */
    public final boolean mo3882b() {
        byte b9 = this.f7651s;
        if (b9 == 1) {
            return true;
        }
        if (b9 == 0) {
            return false;
        }
        for (int i11 = 0; i11 < this.f7649e.size(); i11++) {
            if (!((C2008v2) this.f7649e.get(i11)).mo3882b()) {
                this.f7651s = (byte) 0;
                return false;
            }
        }
        if (!m4127P() || m4126O().mo3882b()) {
            this.f7651s = (byte) 1;
            return true;
        }
        this.f7651s = (byte) 0;
        return false;
    }

    @Override // com.google.protobuf.AbstractC1777c
    public final boolean equals(Object obj) {
        if (obj != this) {
            if (!(obj instanceof C1853i3)) {
                return super.equals(obj);
            }
            C1853i3 c1853i3 = (C1853i3) obj;
            int i11 = this.f7647c;
            if (((i11 & 1) != 0) != ((c1853i3.f7647c & 1) != 0) || (((i11 & 1) != 0 && !m4125N().equals(c1853i3.m4125N())) || !this.f7649e.equals(c1853i3.f7649e) || m4127P() != c1853i3.m4127P() || ((m4127P() && !m4126O().equals(c1853i3.m4126O())) || !this.f7740b.equals(c1853i3.f7740b)))) {
                return false;
            }
        }
        return true;
    }

    @Override // com.google.protobuf.AbstractC1880k6, com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: f */
    public final void mo3884f(AbstractC1993u abstractC1993u) {
        if ((this.f7647c & 1) != 0) {
            AbstractC1880k6.m4221M(abstractC1993u, 1, this.f7648d);
        }
        for (int i11 = 0; i11 < this.f7649e.size(); i11++) {
            abstractC1993u.mo4571B(2, (InterfaceC1870j8) this.f7649e.get(i11));
        }
        if ((this.f7647c & 2) != 0) {
            abstractC1993u.mo4571B(3, m4126O());
        }
        this.f7740b.mo3884f(abstractC1993u);
    }

    @Override // com.google.protobuf.AbstractC1777c
    public final int hashCode() {
        int i11 = this.memoizedHashCode;
        if (i11 != 0) {
            return i11;
        }
        int iHashCode = AbstractC2045y3.f8311w.hashCode() + 779;
        if ((this.f7647c & 1) != 0) {
            iHashCode = AbstractC8471a.m17540a(iHashCode, 37, 1, 53) + m4125N().hashCode();
        }
        if (this.f7649e.size() > 0) {
            iHashCode = AbstractC8471a.m17540a(iHashCode, 37, 2, 53) + this.f7649e.hashCode();
        }
        if (m4127P()) {
            iHashCode = AbstractC8471a.m17540a(iHashCode, 37, 3, 53) + m4126O().hashCode();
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
        int iM4217F = (this.f7647c & 1) != 0 ? AbstractC1880k6.m4217F(1, this.f7648d) : 0;
        for (int i12 = 0; i12 < this.f7649e.size(); i12++) {
            iM4217F += AbstractC1993u.m4640h(2, (InterfaceC1870j8) this.f7649e.get(i12));
        }
        if ((this.f7647c & 2) != 0) {
            iM4217F += AbstractC1993u.m4640h(3, m4126O());
        }
        int iMo3885k = this.f7740b.mo3885k() + iM4217F;
        this.f7468a = iMo3885k;
        return iMo3885k;
    }

    @Override // com.google.protobuf.AbstractC1777c, com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: q */
    public final InterfaceC1858i8 mo3886q() {
        return f7645H.mo3883d();
    }

    @Override // com.google.protobuf.AbstractC1880k6, com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: v */
    public final InterfaceC2026w8 mo3887v() {
        return f7646L;
    }

    @Override // com.google.protobuf.InterfaceC1882k8, com.google.protobuf.InterfaceC1906m8
    /* JADX INFO: renamed from: a */
    public final InterfaceC1870j8 mo3881a() {
        return f7645H;
    }
}
