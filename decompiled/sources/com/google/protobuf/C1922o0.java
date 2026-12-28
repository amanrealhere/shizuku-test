package com.google.protobuf;

import java.util.Collections;
import java.util.List;
import net.zetetic.database.sqlcipher.SQLiteDatabase;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: com.google.protobuf.o0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1922o0 extends AbstractC2047y5 {

    /* JADX INFO: renamed from: Q */
    public static final C1922o0 f7877Q;

    /* JADX INFO: renamed from: X */
    public static final C1898m0 f7878X;

    /* JADX INFO: renamed from: H */
    public C1875k1 f7879H;

    /* JADX INFO: renamed from: L */
    public List f7880L;

    /* JADX INFO: renamed from: M */
    public byte f7881M;

    /* JADX INFO: renamed from: d */
    public int f7882d;

    /* JADX INFO: renamed from: e */
    public boolean f7883e;

    /* JADX INFO: renamed from: f */
    public boolean f7884f;

    /* JADX INFO: renamed from: s */
    public boolean f7885s;

    static {
        AbstractC1823f9.m4037a(EnumC1811e9.PUBLIC, C1922o0.class.getName());
        C1922o0 c1922o0 = new C1922o0();
        c1922o0.f7883e = false;
        c1922o0.f7884f = false;
        c1922o0.f7885s = false;
        c1922o0.f7881M = (byte) -1;
        c1922o0.f7880L = Collections.EMPTY_LIST;
        f7877Q = c1922o0;
        f7878X = new C1898m0();
    }

    @Override // com.google.protobuf.AbstractC1777c
    /* JADX INFO: renamed from: A */
    public final AbstractC1752a mo3886q() {
        return f7877Q.mo3883d();
    }

    @Override // com.google.protobuf.AbstractC1777c
    /* JADX INFO: renamed from: B */
    public final AbstractC1752a mo3850B(InterfaceC1765b interfaceC1765b) {
        C1910n0 c1910n0 = new C1910n0(interfaceC1765b);
        c1910n0.f7833X = Collections.EMPTY_LIST;
        return c1910n0;
    }

    @Override // com.google.protobuf.AbstractC1880k6
    /* JADX INFO: renamed from: J */
    public final C1856i6 mo3851J() {
        C1856i6 c1856i6 = AbstractC2045y3.f8267N;
        c1856i6.mo4132c(C1922o0.class, C1910n0.class);
        return c1856i6;
    }

    /* JADX INFO: renamed from: P */
    public final C1875k1 m4390P() {
        C1875k1 c1875k1 = this.f7879H;
        return c1875k1 == null ? C1875k1.f7694X : c1875k1;
    }

    /* JADX INFO: renamed from: Q */
    public final boolean m4391Q() {
        return (this.f7882d & 2) != 0;
    }

    /* JADX INFO: renamed from: R */
    public final boolean m4392R() {
        return (this.f7882d & 4) != 0;
    }

    /* JADX INFO: renamed from: S */
    public final boolean m4393S() {
        return (this.f7882d & 8) != 0;
    }

    @Override // com.google.protobuf.AbstractC1777c, com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: T, reason: merged with bridge method [inline-methods] */
    public final C1910n0 mo3883d() {
        if (this == f7877Q) {
            return new C1910n0();
        }
        C1910n0 c1910n0 = new C1910n0();
        c1910n0.m4320k0(this);
        return c1910n0;
    }

    @Override // com.google.protobuf.InterfaceC1882k8, com.google.protobuf.InterfaceC1906m8
    /* JADX INFO: renamed from: a */
    public final AbstractC1777c mo3881a() {
        return f7877Q;
    }

    @Override // com.google.protobuf.AbstractC2047y5, com.google.protobuf.InterfaceC1882k8
    /* JADX INFO: renamed from: b */
    public final boolean mo3882b() {
        byte b9 = this.f7881M;
        if (b9 == 1) {
            return true;
        }
        if (b9 == 0) {
            return false;
        }
        if (m4393S() && !m4390P().mo3882b()) {
            this.f7881M = (byte) 0;
            return false;
        }
        for (int i11 = 0; i11 < this.f7880L.size(); i11++) {
            if (!((C2033x3) this.f7880L.get(i11)).mo3882b()) {
                this.f7881M = (byte) 0;
                return false;
            }
        }
        if (this.f8317c.m4347m()) {
            this.f7881M = (byte) 1;
            return true;
        }
        this.f7881M = (byte) 0;
        return false;
    }

    @Override // com.google.protobuf.AbstractC1777c
    public final boolean equals(Object obj) {
        if (obj != this) {
            if (!(obj instanceof C1922o0)) {
                return super.equals(obj);
            }
            C1922o0 c1922o0 = (C1922o0) obj;
            int i11 = this.f7882d;
            if (((i11 & 1) != 0) != ((c1922o0.f7882d & 1) != 0) || (((i11 & 1) != 0 && this.f7883e != c1922o0.f7883e) || m4391Q() != c1922o0.m4391Q() || ((m4391Q() && this.f7884f != c1922o0.f7884f) || m4392R() != c1922o0.m4392R() || ((m4392R() && this.f7885s != c1922o0.f7885s) || m4393S() != c1922o0.m4393S() || ((m4393S() && !m4390P().equals(c1922o0.m4390P())) || !this.f7880L.equals(c1922o0.f7880L) || !this.f7740b.equals(c1922o0.f7740b) || !this.f8317c.m4342g().equals(c1922o0.f8317c.m4342g())))))) {
                return false;
            }
        }
        return true;
    }

    @Override // com.google.protobuf.AbstractC1880k6, com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: f */
    public final void mo3884f(AbstractC1993u abstractC1993u) {
        InterfaceC2011v5 interfaceC2011v5M4759O = m4759O();
        if ((this.f7882d & 1) != 0) {
            abstractC1993u.mo4587r(2, this.f7883e);
        }
        if ((this.f7882d & 2) != 0) {
            abstractC1993u.mo4587r(3, this.f7884f);
        }
        if ((this.f7882d & 4) != 0) {
            abstractC1993u.mo4587r(6, this.f7885s);
        }
        if ((this.f7882d & 8) != 0) {
            abstractC1993u.mo4571B(7, m4390P());
        }
        for (int i11 = 0; i11 < this.f7880L.size(); i11++) {
            abstractC1993u.mo4571B(999, (InterfaceC1870j8) this.f7880L.get(i11));
        }
        interfaceC2011v5M4759O.mo4711a(SQLiteDatabase.ENABLE_WRITE_AHEAD_LOGGING, abstractC1993u);
        this.f7740b.mo3884f(abstractC1993u);
    }

    @Override // com.google.protobuf.AbstractC1777c
    public final int hashCode() {
        int i11 = this.memoizedHashCode;
        if (i11 != 0) {
            return i11;
        }
        int iHashCode = AbstractC2045y3.f8266M.hashCode() + 779;
        if ((this.f7882d & 1) != 0) {
            iHashCode = AbstractC8471a.m17540a(iHashCode, 37, 2, 53) + AbstractC2048y6.m4761b(this.f7883e);
        }
        if (m4391Q()) {
            iHashCode = AbstractC8471a.m17540a(iHashCode, 37, 3, 53) + AbstractC2048y6.m4761b(this.f7884f);
        }
        if (m4392R()) {
            iHashCode = AbstractC8471a.m17540a(iHashCode, 37, 6, 53) + AbstractC2048y6.m4761b(this.f7885s);
        }
        if (m4393S()) {
            iHashCode = AbstractC8471a.m17540a(iHashCode, 37, 7, 53) + m4390P().hashCode();
        }
        if (this.f7880L.size() > 0) {
            iHashCode = AbstractC8471a.m17540a(iHashCode, 37, 999, 53) + this.f7880L.hashCode();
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
        int iM4635c = (this.f7882d & 1) != 0 ? AbstractC1993u.m4635c(2) : 0;
        if ((2 & this.f7882d) != 0) {
            iM4635c += AbstractC1993u.m4635c(3);
        }
        if ((this.f7882d & 4) != 0) {
            iM4635c += AbstractC1993u.m4635c(6);
        }
        if ((this.f7882d & 8) != 0) {
            iM4635c += AbstractC1993u.m4640h(7, m4390P());
        }
        for (int i12 = 0; i12 < this.f7880L.size(); i12++) {
            iM4635c += AbstractC1993u.m4640h(999, (InterfaceC1870j8) this.f7880L.get(i12));
        }
        int iMo3885k = this.f7740b.mo3885k() + this.f8317c.m4345k() + iM4635c;
        this.f7468a = iMo3885k;
        return iMo3885k;
    }

    @Override // com.google.protobuf.AbstractC1777c, com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: q */
    public final InterfaceC1858i8 mo3886q() {
        return f7877Q.mo3883d();
    }

    @Override // com.google.protobuf.AbstractC1880k6, com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: v */
    public final InterfaceC2026w8 mo3887v() {
        return f7878X;
    }

    @Override // com.google.protobuf.InterfaceC1882k8, com.google.protobuf.InterfaceC1906m8
    /* JADX INFO: renamed from: a */
    public final InterfaceC1870j8 mo3881a() {
        return f7877Q;
    }
}
