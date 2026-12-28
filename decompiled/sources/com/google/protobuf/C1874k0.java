package com.google.protobuf;

import q00.AbstractC8471a;

/* JADX INFO: renamed from: com.google.protobuf.k0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1874k0 extends AbstractC1880k6 {

    /* JADX INFO: renamed from: H */
    public static final C1850i0 f7688H;

    /* JADX INFO: renamed from: s */
    public static final C1874k0 f7689s;

    /* JADX INFO: renamed from: c */
    public int f7690c;

    /* JADX INFO: renamed from: d */
    public int f7691d;

    /* JADX INFO: renamed from: e */
    public int f7692e;

    /* JADX INFO: renamed from: f */
    public byte f7693f;

    static {
        AbstractC1823f9.m4037a(EnumC1811e9.PUBLIC, C1874k0.class.getName());
        C1874k0 c1874k0 = new C1874k0();
        c1874k0.f7691d = 0;
        c1874k0.f7692e = 0;
        c1874k0.f7693f = (byte) -1;
        f7689s = c1874k0;
        f7688H = new C1850i0();
    }

    @Override // com.google.protobuf.AbstractC1777c
    /* JADX INFO: renamed from: A */
    public final AbstractC1752a mo3886q() {
        return f7689s.mo3883d();
    }

    @Override // com.google.protobuf.AbstractC1777c
    /* JADX INFO: renamed from: B */
    public final AbstractC1752a mo3850B(InterfaceC1765b interfaceC1765b) {
        return new C1862j0(interfaceC1765b);
    }

    @Override // com.google.protobuf.AbstractC1880k6
    /* JADX INFO: renamed from: J */
    public final C1856i6 mo3851J() {
        C1856i6 c1856i6 = AbstractC2045y3.f8308t;
        c1856i6.mo4132c(C1874k0.class, C1862j0.class);
        return c1856i6;
    }

    /* JADX INFO: renamed from: N */
    public final boolean m4176N() {
        return (this.f7690c & 2) != 0;
    }

    @Override // com.google.protobuf.AbstractC1777c, com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: O, reason: merged with bridge method [inline-methods] */
    public final C1862j0 mo3883d() {
        if (this == f7689s) {
            return new C1862j0(null);
        }
        C1862j0 c1862j0 = new C1862j0(null);
        c1862j0.m4157d0(this);
        return c1862j0;
    }

    @Override // com.google.protobuf.InterfaceC1882k8, com.google.protobuf.InterfaceC1906m8
    /* JADX INFO: renamed from: a */
    public final AbstractC1777c mo3881a() {
        return f7689s;
    }

    @Override // com.google.protobuf.InterfaceC1882k8
    /* JADX INFO: renamed from: b */
    public final boolean mo3882b() {
        byte b9 = this.f7693f;
        if (b9 == 1) {
            return true;
        }
        if (b9 == 0) {
            return false;
        }
        this.f7693f = (byte) 1;
        return true;
    }

    @Override // com.google.protobuf.AbstractC1777c
    public final boolean equals(Object obj) {
        if (obj != this) {
            if (!(obj instanceof C1874k0)) {
                return super.equals(obj);
            }
            C1874k0 c1874k0 = (C1874k0) obj;
            int i11 = this.f7690c;
            if (((i11 & 1) != 0) != ((c1874k0.f7690c & 1) != 0) || (((i11 & 1) != 0 && this.f7691d != c1874k0.f7691d) || m4176N() != c1874k0.m4176N() || ((m4176N() && this.f7692e != c1874k0.f7692e) || !this.f7740b.equals(c1874k0.f7740b)))) {
                return false;
            }
        }
        return true;
    }

    @Override // com.google.protobuf.AbstractC1880k6, com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: f */
    public final void mo3884f(AbstractC1993u abstractC1993u) {
        if ((this.f7690c & 1) != 0) {
            abstractC1993u.mo4595z(1, this.f7691d);
        }
        if ((this.f7690c & 2) != 0) {
            abstractC1993u.mo4595z(2, this.f7692e);
        }
        this.f7740b.mo3884f(abstractC1993u);
    }

    @Override // com.google.protobuf.AbstractC1777c
    public final int hashCode() {
        int i11 = this.memoizedHashCode;
        if (i11 != 0) {
            return i11;
        }
        int iHashCode = AbstractC2045y3.f8307s.hashCode() + 779;
        if ((this.f7690c & 1) != 0) {
            iHashCode = AbstractC8471a.m17540a(iHashCode, 37, 1, 53) + this.f7691d;
        }
        if (m4176N()) {
            iHashCode = AbstractC8471a.m17540a(iHashCode, 37, 2, 53) + this.f7692e;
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
        int iM4638f = (this.f7690c & 1) != 0 ? AbstractC1993u.m4638f(1, this.f7691d) : 0;
        if ((this.f7690c & 2) != 0) {
            iM4638f += AbstractC1993u.m4638f(2, this.f7692e);
        }
        int iMo3885k = this.f7740b.mo3885k() + iM4638f;
        this.f7468a = iMo3885k;
        return iMo3885k;
    }

    @Override // com.google.protobuf.AbstractC1777c, com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: q */
    public final InterfaceC1858i8 mo3886q() {
        return f7689s.mo3883d();
    }

    @Override // com.google.protobuf.AbstractC1880k6, com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: v */
    public final InterfaceC2026w8 mo3887v() {
        return f7688H;
    }

    @Override // com.google.protobuf.InterfaceC1882k8, com.google.protobuf.InterfaceC1906m8
    /* JADX INFO: renamed from: a */
    public final InterfaceC1870j8 mo3881a() {
        return f7689s;
    }
}
