package com.google.protobuf;

import java.util.Collections;
import java.util.List;
import net.zetetic.database.sqlcipher.SQLiteDatabase;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: com.google.protobuf.s2 */
/* JADX INFO: loaded from: classes.dex */
public final class C1972s2 extends AbstractC2047y5 {

    /* JADX INFO: renamed from: Y */
    public static final C1972s2 f8067Y;

    /* JADX INFO: renamed from: Z */
    public static final C1948q2 f8068Z;

    /* JADX INFO: renamed from: H */
    public boolean f8069H;

    /* JADX INFO: renamed from: L */
    public boolean f8070L;

    /* JADX INFO: renamed from: M */
    public C1875k1 f8071M;

    /* JADX INFO: renamed from: Q */
    public List f8072Q;

    /* JADX INFO: renamed from: X */
    public byte f8073X;

    /* JADX INFO: renamed from: d */
    public int f8074d;

    /* JADX INFO: renamed from: e */
    public boolean f8075e;

    /* JADX INFO: renamed from: f */
    public boolean f8076f;

    /* JADX INFO: renamed from: s */
    public boolean f8077s;

    static {
        AbstractC1823f9.m4037a(EnumC1811e9.PUBLIC, C1972s2.class.getName());
        C1972s2 c1972s2 = new C1972s2();
        c1972s2.f8075e = false;
        c1972s2.f8076f = false;
        c1972s2.f8077s = false;
        c1972s2.f8069H = false;
        c1972s2.f8070L = false;
        c1972s2.f8073X = (byte) -1;
        c1972s2.f8072Q = Collections.EMPTY_LIST;
        f8067Y = c1972s2;
        f8068Z = new C1948q2();
    }

    @Override // com.google.protobuf.AbstractC1777c
    /* JADX INFO: renamed from: A */
    public final AbstractC1752a mo3886q() {
        return f8067Y.mo3883d();
    }

    @Override // com.google.protobuf.AbstractC1777c
    /* JADX INFO: renamed from: B */
    public final AbstractC1752a mo3850B(InterfaceC1765b interfaceC1765b) {
        C1960r2 c1960r2 = new C1960r2(interfaceC1765b);
        c1960r2.f8037Z = Collections.EMPTY_LIST;
        return c1960r2;
    }

    @Override // com.google.protobuf.AbstractC1880k6
    /* JADX INFO: renamed from: J */
    public final C1856i6 mo3851J() {
        C1856i6 c1856i6 = AbstractC2045y3.f8257D;
        c1856i6.mo4132c(C1972s2.class, C1960r2.class);
        return c1856i6;
    }

    /* JADX INFO: renamed from: P */
    public final C1875k1 m4599P() {
        C1875k1 c1875k1 = this.f8071M;
        return c1875k1 == null ? C1875k1.f7694X : c1875k1;
    }

    /* JADX INFO: renamed from: Q */
    public final boolean m4600Q() {
        return (this.f8074d & 4) != 0;
    }

    /* JADX INFO: renamed from: R */
    public final boolean m4601R() {
        return (this.f8074d & 16) != 0;
    }

    /* JADX INFO: renamed from: S */
    public final boolean m4602S() {
        return (this.f8074d & 32) != 0;
    }

    /* JADX INFO: renamed from: T */
    public final boolean m4603T() {
        return (this.f8074d & 8) != 0;
    }

    /* JADX INFO: renamed from: U */
    public final boolean m4604U() {
        return (this.f8074d & 2) != 0;
    }

    @Override // com.google.protobuf.AbstractC1777c, com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: V, reason: merged with bridge method [inline-methods] */
    public final C1960r2 mo3883d() {
        if (this == f8067Y) {
            return new C1960r2();
        }
        C1960r2 c1960r2 = new C1960r2();
        c1960r2.m4553k0(this);
        return c1960r2;
    }

    @Override // com.google.protobuf.InterfaceC1882k8, com.google.protobuf.InterfaceC1906m8
    /* JADX INFO: renamed from: a */
    public final AbstractC1777c mo3881a() {
        return f8067Y;
    }

    @Override // com.google.protobuf.AbstractC2047y5, com.google.protobuf.InterfaceC1882k8
    /* JADX INFO: renamed from: b */
    public final boolean mo3882b() {
        byte b9 = this.f8073X;
        if (b9 == 1) {
            return true;
        }
        if (b9 == 0) {
            return false;
        }
        if (m4602S() && !m4599P().mo3882b()) {
            this.f8073X = (byte) 0;
            return false;
        }
        for (int i11 = 0; i11 < this.f8072Q.size(); i11++) {
            if (!((C2033x3) this.f8072Q.get(i11)).mo3882b()) {
                this.f8073X = (byte) 0;
                return false;
            }
        }
        if (this.f8317c.m4347m()) {
            this.f8073X = (byte) 1;
            return true;
        }
        this.f8073X = (byte) 0;
        return false;
    }

    @Override // com.google.protobuf.AbstractC1777c
    public final boolean equals(Object obj) {
        if (obj != this) {
            if (!(obj instanceof C1972s2)) {
                return super.equals(obj);
            }
            C1972s2 c1972s2 = (C1972s2) obj;
            int i11 = this.f8074d;
            if (((i11 & 1) != 0) != ((c1972s2.f8074d & 1) != 0) || (((i11 & 1) != 0 && this.f8075e != c1972s2.f8075e) || m4604U() != c1972s2.m4604U() || ((m4604U() && this.f8076f != c1972s2.f8076f) || m4600Q() != c1972s2.m4600Q() || ((m4600Q() && this.f8077s != c1972s2.f8077s) || m4603T() != c1972s2.m4603T() || ((m4603T() && this.f8069H != c1972s2.f8069H) || m4601R() != c1972s2.m4601R() || ((m4601R() && this.f8070L != c1972s2.f8070L) || m4602S() != c1972s2.m4602S() || ((m4602S() && !m4599P().equals(c1972s2.m4599P())) || !this.f8072Q.equals(c1972s2.f8072Q) || !this.f7740b.equals(c1972s2.f7740b) || !this.f8317c.m4342g().equals(c1972s2.f8317c.m4342g())))))))) {
                return false;
            }
        }
        return true;
    }

    @Override // com.google.protobuf.AbstractC1880k6, com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: f */
    public final void mo3884f(AbstractC1993u abstractC1993u) {
        InterfaceC2011v5 interfaceC2011v5M4759O = m4759O();
        if ((this.f8074d & 1) != 0) {
            abstractC1993u.mo4587r(1, this.f8075e);
        }
        if ((this.f8074d & 2) != 0) {
            abstractC1993u.mo4587r(2, this.f8076f);
        }
        if ((this.f8074d & 4) != 0) {
            abstractC1993u.mo4587r(3, this.f8077s);
        }
        if ((this.f8074d & 8) != 0) {
            abstractC1993u.mo4587r(7, this.f8069H);
        }
        if ((this.f8074d & 16) != 0) {
            abstractC1993u.mo4587r(11, this.f8070L);
        }
        if ((this.f8074d & 32) != 0) {
            abstractC1993u.mo4571B(12, m4599P());
        }
        for (int i11 = 0; i11 < this.f8072Q.size(); i11++) {
            abstractC1993u.mo4571B(999, (InterfaceC1870j8) this.f8072Q.get(i11));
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
        int iHashCode = AbstractC2045y3.f8256C.hashCode() + 779;
        if ((this.f8074d & 1) != 0) {
            iHashCode = AbstractC8471a.m17540a(iHashCode, 37, 1, 53) + AbstractC2048y6.m4761b(this.f8075e);
        }
        if (m4604U()) {
            iHashCode = AbstractC8471a.m17540a(iHashCode, 37, 2, 53) + AbstractC2048y6.m4761b(this.f8076f);
        }
        if (m4600Q()) {
            iHashCode = AbstractC8471a.m17540a(iHashCode, 37, 3, 53) + AbstractC2048y6.m4761b(this.f8077s);
        }
        if (m4603T()) {
            iHashCode = AbstractC8471a.m17540a(iHashCode, 37, 7, 53) + AbstractC2048y6.m4761b(this.f8069H);
        }
        if (m4601R()) {
            iHashCode = AbstractC8471a.m17540a(iHashCode, 37, 11, 53) + AbstractC2048y6.m4761b(this.f8070L);
        }
        if (m4602S()) {
            iHashCode = AbstractC8471a.m17540a(iHashCode, 37, 12, 53) + m4599P().hashCode();
        }
        if (this.f8072Q.size() > 0) {
            iHashCode = AbstractC8471a.m17540a(iHashCode, 37, 999, 53) + this.f8072Q.hashCode();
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
        int iM4635c = (this.f8074d & 1) != 0 ? AbstractC1993u.m4635c(1) : 0;
        if ((this.f8074d & 2) != 0) {
            iM4635c += AbstractC1993u.m4635c(2);
        }
        if ((this.f8074d & 4) != 0) {
            iM4635c += AbstractC1993u.m4635c(3);
        }
        if ((this.f8074d & 8) != 0) {
            iM4635c += AbstractC1993u.m4635c(7);
        }
        if ((this.f8074d & 16) != 0) {
            iM4635c += AbstractC1993u.m4635c(11);
        }
        if ((this.f8074d & 32) != 0) {
            iM4635c += AbstractC1993u.m4640h(12, m4599P());
        }
        for (int i12 = 0; i12 < this.f8072Q.size(); i12++) {
            iM4635c += AbstractC1993u.m4640h(999, (InterfaceC1870j8) this.f8072Q.get(i12));
        }
        int iMo3885k = this.f7740b.mo3885k() + this.f8317c.m4345k() + iM4635c;
        this.f7468a = iMo3885k;
        return iMo3885k;
    }

    @Override // com.google.protobuf.AbstractC1777c, com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: q */
    public final InterfaceC1858i8 mo3886q() {
        return f8067Y.mo3883d();
    }

    @Override // com.google.protobuf.AbstractC1880k6, com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: v */
    public final InterfaceC2026w8 mo3887v() {
        return f8068Z;
    }

    @Override // com.google.protobuf.InterfaceC1882k8, com.google.protobuf.InterfaceC1906m8
    /* JADX INFO: renamed from: a */
    public final InterfaceC1870j8 mo3881a() {
        return f8067Y;
    }
}
