package com.google.protobuf;

import q00.AbstractC8471a;

/* JADX INFO: renamed from: com.google.protobuf.k1 */
/* JADX INFO: loaded from: classes.dex */
public final class C1875k1 extends AbstractC2047y5 {

    /* JADX INFO: renamed from: X */
    public static final C1875k1 f7694X;

    /* JADX INFO: renamed from: Y */
    public static final C1779c1 f7695Y;

    /* JADX INFO: renamed from: H */
    public int f7696H;

    /* JADX INFO: renamed from: L */
    public int f7697L;

    /* JADX INFO: renamed from: M */
    public int f7698M;

    /* JADX INFO: renamed from: Q */
    public byte f7699Q;

    /* JADX INFO: renamed from: d */
    public int f7700d;

    /* JADX INFO: renamed from: e */
    public int f7701e;

    /* JADX INFO: renamed from: f */
    public int f7702f;

    /* JADX INFO: renamed from: s */
    public int f7703s;

    static {
        AbstractC1823f9.m4037a(EnumC1811e9.PUBLIC, C1875k1.class.getName());
        C1875k1 c1875k1 = new C1875k1();
        c1875k1.f7699Q = (byte) -1;
        c1875k1.f7701e = 0;
        c1875k1.f7702f = 0;
        c1875k1.f7703s = 0;
        c1875k1.f7696H = 0;
        c1875k1.f7697L = 0;
        c1875k1.f7698M = 0;
        f7694X = c1875k1;
        f7695Y = new C1779c1();
    }

    @Override // com.google.protobuf.AbstractC1777c
    /* JADX INFO: renamed from: A */
    public final AbstractC1752a mo3886q() {
        return f7694X.mo3883d();
    }

    @Override // com.google.protobuf.AbstractC1777c
    /* JADX INFO: renamed from: B */
    public final AbstractC1752a mo3850B(InterfaceC1765b interfaceC1765b) {
        C1791d1 c1791d1 = new C1791d1(interfaceC1765b);
        c1791d1.f7500s = 0;
        c1791d1.f7494H = 0;
        c1791d1.f7495L = 0;
        c1791d1.f7496M = 0;
        c1791d1.f7497Q = 0;
        c1791d1.f7498X = 0;
        return c1791d1;
    }

    @Override // com.google.protobuf.AbstractC1880k6
    /* JADX INFO: renamed from: J */
    public final C1856i6 mo3851J() {
        C1856i6 c1856i6 = AbstractC2045y3.f8279Z;
        c1856i6.mo4132c(C1875k1.class, C1791d1.class);
        return c1856i6;
    }

    /* JADX INFO: renamed from: P */
    public final boolean m4178P() {
        return (this.f7700d & 2) != 0;
    }

    /* JADX INFO: renamed from: Q */
    public final boolean m4179Q() {
        return (this.f7700d & 32) != 0;
    }

    /* JADX INFO: renamed from: R */
    public final boolean m4180R() {
        return (this.f7700d & 16) != 0;
    }

    /* JADX INFO: renamed from: S */
    public final boolean m4181S() {
        return (this.f7700d & 4) != 0;
    }

    /* JADX INFO: renamed from: T */
    public final boolean m4182T() {
        return (this.f7700d & 8) != 0;
    }

    @Override // com.google.protobuf.AbstractC1777c, com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: U, reason: merged with bridge method [inline-methods] */
    public final C1791d1 mo3883d() {
        if (this == f7694X) {
            return new C1791d1();
        }
        C1791d1 c1791d1 = new C1791d1();
        c1791d1.m3982l0(this);
        return c1791d1;
    }

    @Override // com.google.protobuf.InterfaceC1882k8, com.google.protobuf.InterfaceC1906m8
    /* JADX INFO: renamed from: a */
    public final AbstractC1777c mo3881a() {
        return f7694X;
    }

    @Override // com.google.protobuf.AbstractC2047y5, com.google.protobuf.InterfaceC1882k8
    /* JADX INFO: renamed from: b */
    public final boolean mo3882b() {
        byte b9 = this.f7699Q;
        if (b9 == 1) {
            return true;
        }
        if (b9 == 0) {
            return false;
        }
        if (this.f8317c.m4347m()) {
            this.f7699Q = (byte) 1;
            return true;
        }
        this.f7699Q = (byte) 0;
        return false;
    }

    @Override // com.google.protobuf.AbstractC1777c
    public final boolean equals(Object obj) {
        if (obj != this) {
            if (!(obj instanceof C1875k1)) {
                return super.equals(obj);
            }
            C1875k1 c1875k1 = (C1875k1) obj;
            int i11 = this.f7700d;
            if (((i11 & 1) != 0) != ((c1875k1.f7700d & 1) != 0) || (((i11 & 1) != 0 && this.f7701e != c1875k1.f7701e) || m4178P() != c1875k1.m4178P() || ((m4178P() && this.f7702f != c1875k1.f7702f) || m4181S() != c1875k1.m4181S() || ((m4181S() && this.f7703s != c1875k1.f7703s) || m4182T() != c1875k1.m4182T() || ((m4182T() && this.f7696H != c1875k1.f7696H) || m4180R() != c1875k1.m4180R() || ((m4180R() && this.f7697L != c1875k1.f7697L) || m4179Q() != c1875k1.m4179Q() || ((m4179Q() && this.f7698M != c1875k1.f7698M) || !this.f7740b.equals(c1875k1.f7740b) || !this.f8317c.m4342g().equals(c1875k1.f8317c.m4342g())))))))) {
                return false;
            }
        }
        return true;
    }

    @Override // com.google.protobuf.AbstractC1880k6, com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: f */
    public final void mo3884f(AbstractC1993u abstractC1993u) {
        InterfaceC2011v5 interfaceC2011v5M4759O = m4759O();
        if ((this.f7700d & 1) != 0) {
            abstractC1993u.mo4595z(1, this.f7701e);
        }
        if ((this.f7700d & 2) != 0) {
            abstractC1993u.mo4595z(2, this.f7702f);
        }
        if ((this.f7700d & 4) != 0) {
            abstractC1993u.mo4595z(3, this.f7703s);
        }
        if ((this.f7700d & 8) != 0) {
            abstractC1993u.mo4595z(4, this.f7696H);
        }
        if ((this.f7700d & 16) != 0) {
            abstractC1993u.mo4595z(5, this.f7697L);
        }
        if ((this.f7700d & 32) != 0) {
            abstractC1993u.mo4595z(6, this.f7698M);
        }
        interfaceC2011v5M4759O.mo4711a(10001, abstractC1993u);
        this.f7740b.mo3884f(abstractC1993u);
    }

    @Override // com.google.protobuf.AbstractC1777c
    public final int hashCode() {
        int i11 = this.memoizedHashCode;
        if (i11 != 0) {
            return i11;
        }
        int iHashCode = AbstractC2045y3.f8278Y.hashCode() + 779;
        if ((this.f7700d & 1) != 0) {
            iHashCode = AbstractC8471a.m17540a(iHashCode, 37, 1, 53) + this.f7701e;
        }
        if (m4178P()) {
            iHashCode = AbstractC8471a.m17540a(iHashCode, 37, 2, 53) + this.f7702f;
        }
        if (m4181S()) {
            iHashCode = AbstractC8471a.m17540a(iHashCode, 37, 3, 53) + this.f7703s;
        }
        if (m4182T()) {
            iHashCode = AbstractC8471a.m17540a(iHashCode, 37, 4, 53) + this.f7696H;
        }
        if (m4180R()) {
            iHashCode = AbstractC8471a.m17540a(iHashCode, 37, 5, 53) + this.f7697L;
        }
        if (m4179Q()) {
            iHashCode = AbstractC8471a.m17540a(iHashCode, 37, 6, 53) + this.f7698M;
        }
        int iHashCode2 = this.f7740b.hashCode() + (AbstractC1777c.m3953z(iHashCode, this.f8317c.m4342g()) * 29);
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
        int iM4637e = (this.f7700d & 1) != 0 ? AbstractC1993u.m4637e(1, this.f7701e) : 0;
        if ((this.f7700d & 2) != 0) {
            iM4637e += AbstractC1993u.m4637e(2, this.f7702f);
        }
        if ((this.f7700d & 4) != 0) {
            iM4637e += AbstractC1993u.m4637e(3, this.f7703s);
        }
        if ((this.f7700d & 8) != 0) {
            iM4637e += AbstractC1993u.m4637e(4, this.f7696H);
        }
        if ((this.f7700d & 16) != 0) {
            iM4637e += AbstractC1993u.m4637e(5, this.f7697L);
        }
        if ((this.f7700d & 32) != 0) {
            iM4637e += AbstractC1993u.m4637e(6, this.f7698M);
        }
        int iMo3885k = this.f7740b.mo3885k() + this.f8317c.m4345k() + iM4637e;
        this.f7468a = iMo3885k;
        return iMo3885k;
    }

    @Override // com.google.protobuf.AbstractC1777c, com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: q */
    public final InterfaceC1858i8 mo3886q() {
        return f7694X.mo3883d();
    }

    @Override // com.google.protobuf.AbstractC1880k6, com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: v */
    public final InterfaceC2026w8 mo3887v() {
        return f7695Y;
    }

    @Override // com.google.protobuf.InterfaceC1882k8, com.google.protobuf.InterfaceC1906m8
    /* JADX INFO: renamed from: a */
    public final InterfaceC1870j8 mo3881a() {
        return f7694X;
    }
}
