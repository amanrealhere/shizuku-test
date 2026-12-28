package com.google.protobuf;

import q00.AbstractC8471a;

/* JADX INFO: renamed from: com.google.protobuf.f7 */
/* JADX INFO: loaded from: classes.dex */
public final class C1821f7 extends AbstractC1880k6 {

    /* JADX INFO: renamed from: H */
    public static final C1785c7 f7576H;

    /* JADX INFO: renamed from: s */
    public static final C1821f7 f7577s;

    /* JADX INFO: renamed from: c */
    public int f7578c;

    /* JADX INFO: renamed from: d */
    public boolean f7579d;

    /* JADX INFO: renamed from: e */
    public int f7580e;

    /* JADX INFO: renamed from: f */
    public byte f7581f;

    static {
        AbstractC1823f9.m4037a(EnumC1811e9.PUBLIC, C1821f7.class.getName());
        C1821f7 c1821f7 = new C1821f7();
        c1821f7.f7579d = false;
        c1821f7.f7581f = (byte) -1;
        c1821f7.f7580e = 0;
        f7577s = c1821f7;
        f7576H = new C1785c7();
    }

    @Override // com.google.protobuf.AbstractC1777c
    /* JADX INFO: renamed from: A */
    public final AbstractC1752a mo3886q() {
        return f7577s.mo3883d();
    }

    @Override // com.google.protobuf.AbstractC1777c
    /* JADX INFO: renamed from: B */
    public final AbstractC1752a mo3850B(InterfaceC1765b interfaceC1765b) {
        C1797d7 c1797d7 = new C1797d7(interfaceC1765b);
        c1797d7.f7518s = 0;
        return c1797d7;
    }

    @Override // com.google.protobuf.AbstractC1880k6
    /* JADX INFO: renamed from: J */
    public final C1856i6 mo3851J() {
        C1856i6 c1856i6 = AbstractC1833g7.f7596c;
        c1856i6.mo4132c(C1821f7.class, C1797d7.class);
        return c1856i6;
    }

    /* JADX INFO: renamed from: N */
    public final boolean m4035N() {
        return (this.f7578c & 2) != 0;
    }

    @Override // com.google.protobuf.AbstractC1777c, com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: O, reason: merged with bridge method [inline-methods] */
    public final C1797d7 mo3883d() {
        if (this == f7577s) {
            return new C1797d7();
        }
        C1797d7 c1797d7 = new C1797d7();
        c1797d7.m3990d0(this);
        return c1797d7;
    }

    @Override // com.google.protobuf.InterfaceC1882k8, com.google.protobuf.InterfaceC1906m8
    /* JADX INFO: renamed from: a */
    public final AbstractC1777c mo3881a() {
        return f7577s;
    }

    @Override // com.google.protobuf.InterfaceC1882k8
    /* JADX INFO: renamed from: b */
    public final boolean mo3882b() {
        byte b9 = this.f7581f;
        if (b9 == 1) {
            return true;
        }
        if (b9 == 0) {
            return false;
        }
        this.f7581f = (byte) 1;
        return true;
    }

    @Override // com.google.protobuf.AbstractC1777c
    public final boolean equals(Object obj) {
        if (obj != this) {
            if (!(obj instanceof C1821f7)) {
                return super.equals(obj);
            }
            C1821f7 c1821f7 = (C1821f7) obj;
            int i11 = this.f7578c;
            if (((i11 & 1) != 0) != ((c1821f7.f7578c & 1) != 0) || (((i11 & 1) != 0 && this.f7579d != c1821f7.f7579d) || m4035N() != c1821f7.m4035N() || ((m4035N() && this.f7580e != c1821f7.f7580e) || !this.f7740b.equals(c1821f7.f7740b)))) {
                return false;
            }
        }
        return true;
    }

    @Override // com.google.protobuf.AbstractC1880k6, com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: f */
    public final void mo3884f(AbstractC1993u abstractC1993u) {
        if ((this.f7578c & 1) != 0) {
            abstractC1993u.mo4587r(1, this.f7579d);
        }
        if ((this.f7578c & 2) != 0) {
            abstractC1993u.mo4595z(2, this.f7580e);
        }
        this.f7740b.mo3884f(abstractC1993u);
    }

    @Override // com.google.protobuf.AbstractC1777c
    public final int hashCode() {
        int i11 = this.memoizedHashCode;
        if (i11 != 0) {
            return i11;
        }
        int iHashCode = AbstractC1833g7.f7595b.hashCode() + 779;
        if ((this.f7578c & 1) != 0) {
            iHashCode = AbstractC8471a.m17540a(iHashCode, 37, 1, 53) + AbstractC2048y6.m4761b(this.f7579d);
        }
        if (m4035N()) {
            iHashCode = AbstractC8471a.m17540a(iHashCode, 37, 2, 53) + this.f7580e;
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
        int iM4635c = (this.f7578c & 1) != 0 ? AbstractC1993u.m4635c(1) : 0;
        if ((this.f7578c & 2) != 0) {
            iM4635c += AbstractC1993u.m4637e(2, this.f7580e);
        }
        int iMo3885k = this.f7740b.mo3885k() + iM4635c;
        this.f7468a = iMo3885k;
        return iMo3885k;
    }

    @Override // com.google.protobuf.AbstractC1777c, com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: q */
    public final InterfaceC1858i8 mo3886q() {
        return f7577s.mo3883d();
    }

    @Override // com.google.protobuf.AbstractC1880k6, com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: v */
    public final InterfaceC2026w8 mo3887v() {
        return f7576H;
    }

    @Override // com.google.protobuf.InterfaceC1882k8, com.google.protobuf.InterfaceC1906m8
    /* JADX INFO: renamed from: a */
    public final InterfaceC1870j8 mo3881a() {
        return f7577s;
    }
}
