package com.google.protobuf;

import q00.AbstractC8471a;

/* JADX INFO: renamed from: com.google.protobuf.d0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1790d0 extends AbstractC1880k6 {

    /* JADX INFO: renamed from: H */
    public static final C1766b0 f7488H;

    /* JADX INFO: renamed from: s */
    public static final C1790d0 f7489s;

    /* JADX INFO: renamed from: c */
    public int f7490c;

    /* JADX INFO: renamed from: d */
    public int f7491d;

    /* JADX INFO: renamed from: e */
    public int f7492e;

    /* JADX INFO: renamed from: f */
    public byte f7493f;

    static {
        AbstractC1823f9.m4037a(EnumC1811e9.PUBLIC, C1790d0.class.getName());
        C1790d0 c1790d0 = new C1790d0();
        c1790d0.f7491d = 0;
        c1790d0.f7492e = 0;
        c1790d0.f7493f = (byte) -1;
        f7489s = c1790d0;
        f7488H = new C1766b0();
    }

    @Override // com.google.protobuf.AbstractC1777c
    /* JADX INFO: renamed from: A */
    public final AbstractC1752a mo3886q() {
        return f7489s.mo3883d();
    }

    @Override // com.google.protobuf.AbstractC1777c
    /* JADX INFO: renamed from: B */
    public final AbstractC1752a mo3850B(InterfaceC1765b interfaceC1765b) {
        return new C1778c0(interfaceC1765b);
    }

    @Override // com.google.protobuf.AbstractC1880k6
    /* JADX INFO: renamed from: J */
    public final C1856i6 mo3851J() {
        C1856i6 c1856i6 = AbstractC2045y3.f8294h;
        c1856i6.mo4132c(C1790d0.class, C1778c0.class);
        return c1856i6;
    }

    /* JADX INFO: renamed from: N */
    public final boolean m3978N() {
        return (this.f7490c & 2) != 0;
    }

    @Override // com.google.protobuf.AbstractC1777c, com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: O, reason: merged with bridge method [inline-methods] */
    public final C1778c0 mo3883d() {
        if (this == f7489s) {
            return new C1778c0(null);
        }
        C1778c0 c1778c0 = new C1778c0(null);
        c1778c0.m3958d0(this);
        return c1778c0;
    }

    @Override // com.google.protobuf.InterfaceC1882k8, com.google.protobuf.InterfaceC1906m8
    /* JADX INFO: renamed from: a */
    public final AbstractC1777c mo3881a() {
        return f7489s;
    }

    @Override // com.google.protobuf.InterfaceC1882k8
    /* JADX INFO: renamed from: b */
    public final boolean mo3882b() {
        byte b9 = this.f7493f;
        if (b9 == 1) {
            return true;
        }
        if (b9 == 0) {
            return false;
        }
        this.f7493f = (byte) 1;
        return true;
    }

    @Override // com.google.protobuf.AbstractC1777c
    public final boolean equals(Object obj) {
        if (obj != this) {
            if (!(obj instanceof C1790d0)) {
                return super.equals(obj);
            }
            C1790d0 c1790d0 = (C1790d0) obj;
            int i11 = this.f7490c;
            if (((i11 & 1) != 0) != ((c1790d0.f7490c & 1) != 0) || (((i11 & 1) != 0 && this.f7491d != c1790d0.f7491d) || m3978N() != c1790d0.m3978N() || ((m3978N() && this.f7492e != c1790d0.f7492e) || !this.f7740b.equals(c1790d0.f7740b)))) {
                return false;
            }
        }
        return true;
    }

    @Override // com.google.protobuf.AbstractC1880k6, com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: f */
    public final void mo3884f(AbstractC1993u abstractC1993u) {
        if ((this.f7490c & 1) != 0) {
            abstractC1993u.mo4595z(1, this.f7491d);
        }
        if ((this.f7490c & 2) != 0) {
            abstractC1993u.mo4595z(2, this.f7492e);
        }
        this.f7740b.mo3884f(abstractC1993u);
    }

    @Override // com.google.protobuf.AbstractC1777c
    public final int hashCode() {
        int i11 = this.memoizedHashCode;
        if (i11 != 0) {
            return i11;
        }
        int iHashCode = AbstractC2045y3.f8292g.hashCode() + 779;
        if ((this.f7490c & 1) != 0) {
            iHashCode = AbstractC8471a.m17540a(iHashCode, 37, 1, 53) + this.f7491d;
        }
        if (m3978N()) {
            iHashCode = AbstractC8471a.m17540a(iHashCode, 37, 2, 53) + this.f7492e;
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
        int iM4638f = (this.f7490c & 1) != 0 ? AbstractC1993u.m4638f(1, this.f7491d) : 0;
        if ((this.f7490c & 2) != 0) {
            iM4638f += AbstractC1993u.m4638f(2, this.f7492e);
        }
        int iMo3885k = this.f7740b.mo3885k() + iM4638f;
        this.f7468a = iMo3885k;
        return iMo3885k;
    }

    @Override // com.google.protobuf.AbstractC1777c, com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: q */
    public final InterfaceC1858i8 mo3886q() {
        return f7489s.mo3883d();
    }

    @Override // com.google.protobuf.AbstractC1880k6, com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: v */
    public final InterfaceC2026w8 mo3887v() {
        return f7488H;
    }

    @Override // com.google.protobuf.InterfaceC1882k8, com.google.protobuf.InterfaceC1906m8
    /* JADX INFO: renamed from: a */
    public final InterfaceC1870j8 mo3881a() {
        return f7489s;
    }
}
