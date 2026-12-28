package com.google.protobuf;

import q00.AbstractC8471a;

/* JADX INFO: renamed from: com.google.protobuf.a0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1753a0 extends AbstractC1880k6 {

    /* JADX INFO: renamed from: H */
    public static final C1753a0 f7391H;

    /* JADX INFO: renamed from: L */
    public static final C2041y f7392L;

    /* JADX INFO: renamed from: c */
    public int f7393c;

    /* JADX INFO: renamed from: d */
    public int f7394d;

    /* JADX INFO: renamed from: e */
    public int f7395e;

    /* JADX INFO: renamed from: f */
    public C1767b1 f7396f;

    /* JADX INFO: renamed from: s */
    public byte f7397s;

    static {
        AbstractC1823f9.m4037a(EnumC1811e9.PUBLIC, C1753a0.class.getName());
        C1753a0 c1753a0 = new C1753a0();
        c1753a0.f7394d = 0;
        c1753a0.f7395e = 0;
        c1753a0.f7397s = (byte) -1;
        f7391H = c1753a0;
        f7392L = new C2041y();
    }

    @Override // com.google.protobuf.AbstractC1777c
    /* JADX INFO: renamed from: A */
    public final AbstractC1752a mo3886q() {
        return f7391H.mo3883d();
    }

    @Override // com.google.protobuf.AbstractC1777c
    /* JADX INFO: renamed from: B */
    public final AbstractC1752a mo3850B(InterfaceC1765b interfaceC1765b) {
        return new C2053z(interfaceC1765b);
    }

    @Override // com.google.protobuf.AbstractC1880k6
    /* JADX INFO: renamed from: J */
    public final C1856i6 mo3851J() {
        C1856i6 c1856i6 = AbstractC2045y3.f8290f;
        c1856i6.mo4132c(C1753a0.class, C2053z.class);
        return c1856i6;
    }

    /* JADX INFO: renamed from: N */
    public final C1767b1 m3877N() {
        C1767b1 c1767b1 = this.f7396f;
        return c1767b1 == null ? C1767b1.f7426M : c1767b1;
    }

    /* JADX INFO: renamed from: O */
    public final boolean m3878O() {
        return (this.f7393c & 2) != 0;
    }

    /* JADX INFO: renamed from: P */
    public final boolean m3879P() {
        return (this.f7393c & 4) != 0;
    }

    @Override // com.google.protobuf.AbstractC1777c, com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: Q, reason: merged with bridge method [inline-methods] */
    public final C2053z mo3883d() {
        if (this == f7391H) {
            return new C2053z(null);
        }
        C2053z c2053z = new C2053z(null);
        c2053z.m4768e0(this);
        return c2053z;
    }

    @Override // com.google.protobuf.InterfaceC1882k8, com.google.protobuf.InterfaceC1906m8
    /* JADX INFO: renamed from: a */
    public final AbstractC1777c mo3881a() {
        return f7391H;
    }

    @Override // com.google.protobuf.InterfaceC1882k8
    /* JADX INFO: renamed from: b */
    public final boolean mo3882b() {
        byte b9 = this.f7397s;
        if (b9 == 1) {
            return true;
        }
        if (b9 == 0) {
            return false;
        }
        if (!m3879P() || m3877N().mo3882b()) {
            this.f7397s = (byte) 1;
            return true;
        }
        this.f7397s = (byte) 0;
        return false;
    }

    @Override // com.google.protobuf.AbstractC1777c
    public final boolean equals(Object obj) {
        if (obj != this) {
            if (!(obj instanceof C1753a0)) {
                return super.equals(obj);
            }
            C1753a0 c1753a0 = (C1753a0) obj;
            int i11 = this.f7393c;
            if (((i11 & 1) != 0) != ((c1753a0.f7393c & 1) != 0) || (((i11 & 1) != 0 && this.f7394d != c1753a0.f7394d) || m3878O() != c1753a0.m3878O() || ((m3878O() && this.f7395e != c1753a0.f7395e) || m3879P() != c1753a0.m3879P() || ((m3879P() && !m3877N().equals(c1753a0.m3877N())) || !this.f7740b.equals(c1753a0.f7740b))))) {
                return false;
            }
        }
        return true;
    }

    @Override // com.google.protobuf.AbstractC1880k6, com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: f */
    public final void mo3884f(AbstractC1993u abstractC1993u) {
        if ((this.f7393c & 1) != 0) {
            abstractC1993u.mo4595z(1, this.f7394d);
        }
        if ((this.f7393c & 2) != 0) {
            abstractC1993u.mo4595z(2, this.f7395e);
        }
        if ((this.f7393c & 4) != 0) {
            abstractC1993u.mo4571B(3, m3877N());
        }
        this.f7740b.mo3884f(abstractC1993u);
    }

    @Override // com.google.protobuf.AbstractC1777c
    public final int hashCode() {
        int i11 = this.memoizedHashCode;
        if (i11 != 0) {
            return i11;
        }
        int iHashCode = AbstractC2045y3.f8288e.hashCode() + 779;
        if ((this.f7393c & 1) != 0) {
            iHashCode = AbstractC8471a.m17540a(iHashCode, 37, 1, 53) + this.f7394d;
        }
        if (m3878O()) {
            iHashCode = AbstractC8471a.m17540a(iHashCode, 37, 2, 53) + this.f7395e;
        }
        if (m3879P()) {
            iHashCode = AbstractC8471a.m17540a(iHashCode, 37, 3, 53) + m3877N().hashCode();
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
        int iM4638f = (this.f7393c & 1) != 0 ? AbstractC1993u.m4638f(1, this.f7394d) : 0;
        if ((this.f7393c & 2) != 0) {
            iM4638f += AbstractC1993u.m4638f(2, this.f7395e);
        }
        if ((this.f7393c & 4) != 0) {
            iM4638f += AbstractC1993u.m4640h(3, m3877N());
        }
        int iMo3885k = this.f7740b.mo3885k() + iM4638f;
        this.f7468a = iMo3885k;
        return iMo3885k;
    }

    @Override // com.google.protobuf.AbstractC1777c, com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: q */
    public final InterfaceC1858i8 mo3886q() {
        return f7391H.mo3883d();
    }

    @Override // com.google.protobuf.AbstractC1880k6, com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: v */
    public final InterfaceC2026w8 mo3887v() {
        return f7392L;
    }

    @Override // com.google.protobuf.InterfaceC1882k8, com.google.protobuf.InterfaceC1906m8
    /* JADX INFO: renamed from: a */
    public final InterfaceC1870j8 mo3881a() {
        return f7391H;
    }
}
