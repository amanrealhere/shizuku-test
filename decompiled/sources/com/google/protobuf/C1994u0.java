package com.google.protobuf;

import java.util.Collections;
import java.util.List;
import net.zetetic.database.sqlcipher.SQLiteDatabase;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: com.google.protobuf.u0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1994u0 extends AbstractC2047y5 {

    /* JADX INFO: renamed from: Q */
    public static final C1994u0 f8115Q;

    /* JADX INFO: renamed from: X */
    public static final C1970s0 f8116X;

    /* JADX INFO: renamed from: H */
    public C1804e2 f8117H;

    /* JADX INFO: renamed from: L */
    public List f8118L;

    /* JADX INFO: renamed from: M */
    public byte f8119M;

    /* JADX INFO: renamed from: d */
    public int f8120d;

    /* JADX INFO: renamed from: e */
    public boolean f8121e;

    /* JADX INFO: renamed from: f */
    public C1875k1 f8122f;

    /* JADX INFO: renamed from: s */
    public boolean f8123s;

    static {
        AbstractC1823f9.m4037a(EnumC1811e9.PUBLIC, C1994u0.class.getName());
        C1994u0 c1994u0 = new C1994u0();
        c1994u0.f8121e = false;
        c1994u0.f8123s = false;
        c1994u0.f8119M = (byte) -1;
        c1994u0.f8118L = Collections.EMPTY_LIST;
        f8115Q = c1994u0;
        f8116X = new C1970s0();
    }

    @Override // com.google.protobuf.AbstractC1777c
    /* JADX INFO: renamed from: A */
    public final AbstractC1752a mo3886q() {
        return f8115Q.mo3883d();
    }

    @Override // com.google.protobuf.AbstractC1777c
    /* JADX INFO: renamed from: B */
    public final AbstractC1752a mo3850B(InterfaceC1765b interfaceC1765b) {
        C1982t0 c1982t0 = new C1982t0(interfaceC1765b);
        c1982t0.f8094Y = Collections.EMPTY_LIST;
        return c1982t0;
    }

    @Override // com.google.protobuf.AbstractC1880k6
    /* JADX INFO: renamed from: J */
    public final C1856i6 mo3851J() {
        C1856i6 c1856i6 = AbstractC2045y3.f8269P;
        c1856i6.mo4132c(C1994u0.class, C1982t0.class);
        return c1856i6;
    }

    /* JADX INFO: renamed from: P */
    public final C1804e2 m4649P() {
        C1804e2 c1804e2 = this.f8117H;
        return c1804e2 == null ? C1804e2.f7539L : c1804e2;
    }

    /* JADX INFO: renamed from: Q */
    public final C1875k1 m4650Q() {
        C1875k1 c1875k1 = this.f8122f;
        return c1875k1 == null ? C1875k1.f7694X : c1875k1;
    }

    /* JADX INFO: renamed from: R */
    public final boolean m4651R() {
        return (this.f8120d & 4) != 0;
    }

    /* JADX INFO: renamed from: S */
    public final boolean m4652S() {
        return (this.f8120d & 8) != 0;
    }

    /* JADX INFO: renamed from: T */
    public final boolean m4653T() {
        return (this.f8120d & 2) != 0;
    }

    @Override // com.google.protobuf.AbstractC1777c, com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: U, reason: merged with bridge method [inline-methods] */
    public final C1982t0 mo3883d() {
        if (this == f8115Q) {
            return new C1982t0();
        }
        C1982t0 c1982t0 = new C1982t0();
        c1982t0.m4624l0(this);
        return c1982t0;
    }

    @Override // com.google.protobuf.InterfaceC1882k8, com.google.protobuf.InterfaceC1906m8
    /* JADX INFO: renamed from: a */
    public final AbstractC1777c mo3881a() {
        return f8115Q;
    }

    @Override // com.google.protobuf.AbstractC2047y5, com.google.protobuf.InterfaceC1882k8
    /* JADX INFO: renamed from: b */
    public final boolean mo3882b() {
        byte b9 = this.f8119M;
        if (b9 == 1) {
            return true;
        }
        if (b9 == 0) {
            return false;
        }
        if (m4653T() && !m4650Q().mo3882b()) {
            this.f8119M = (byte) 0;
            return false;
        }
        for (int i11 = 0; i11 < this.f8118L.size(); i11++) {
            if (!((C2033x3) this.f8118L.get(i11)).mo3882b()) {
                this.f8119M = (byte) 0;
                return false;
            }
        }
        if (this.f8317c.m4347m()) {
            this.f8119M = (byte) 1;
            return true;
        }
        this.f8119M = (byte) 0;
        return false;
    }

    @Override // com.google.protobuf.AbstractC1777c
    public final boolean equals(Object obj) {
        if (obj != this) {
            if (!(obj instanceof C1994u0)) {
                return super.equals(obj);
            }
            C1994u0 c1994u0 = (C1994u0) obj;
            int i11 = this.f8120d;
            if (((i11 & 1) != 0) != ((c1994u0.f8120d & 1) != 0) || (((i11 & 1) != 0 && this.f8121e != c1994u0.f8121e) || m4653T() != c1994u0.m4653T() || ((m4653T() && !m4650Q().equals(c1994u0.m4650Q())) || m4651R() != c1994u0.m4651R() || ((m4651R() && this.f8123s != c1994u0.f8123s) || m4652S() != c1994u0.m4652S() || ((m4652S() && !m4649P().equals(c1994u0.m4649P())) || !this.f8118L.equals(c1994u0.f8118L) || !this.f7740b.equals(c1994u0.f7740b) || !this.f8317c.m4342g().equals(c1994u0.f8317c.m4342g())))))) {
                return false;
            }
        }
        return true;
    }

    @Override // com.google.protobuf.AbstractC1880k6, com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: f */
    public final void mo3884f(AbstractC1993u abstractC1993u) {
        InterfaceC2011v5 interfaceC2011v5M4759O = m4759O();
        if ((this.f8120d & 1) != 0) {
            abstractC1993u.mo4587r(1, this.f8121e);
        }
        if ((this.f8120d & 2) != 0) {
            abstractC1993u.mo4571B(2, m4650Q());
        }
        if ((this.f8120d & 4) != 0) {
            abstractC1993u.mo4587r(3, this.f8123s);
        }
        if ((this.f8120d & 8) != 0) {
            abstractC1993u.mo4571B(4, m4649P());
        }
        for (int i11 = 0; i11 < this.f8118L.size(); i11++) {
            abstractC1993u.mo4571B(999, (InterfaceC1870j8) this.f8118L.get(i11));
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
        int iHashCode = AbstractC2045y3.f8268O.hashCode() + 779;
        if ((this.f8120d & 1) != 0) {
            iHashCode = AbstractC8471a.m17540a(iHashCode, 37, 1, 53) + AbstractC2048y6.m4761b(this.f8121e);
        }
        if (m4653T()) {
            iHashCode = AbstractC8471a.m17540a(iHashCode, 37, 2, 53) + m4650Q().hashCode();
        }
        if (m4651R()) {
            iHashCode = AbstractC8471a.m17540a(iHashCode, 37, 3, 53) + AbstractC2048y6.m4761b(this.f8123s);
        }
        if (m4652S()) {
            iHashCode = AbstractC8471a.m17540a(iHashCode, 37, 4, 53) + m4649P().hashCode();
        }
        if (this.f8118L.size() > 0) {
            iHashCode = AbstractC8471a.m17540a(iHashCode, 37, 999, 53) + this.f8118L.hashCode();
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
        int iM4635c = (this.f8120d & 1) != 0 ? AbstractC1993u.m4635c(1) : 0;
        if ((this.f8120d & 2) != 0) {
            iM4635c += AbstractC1993u.m4640h(2, m4650Q());
        }
        if ((this.f8120d & 4) != 0) {
            iM4635c += AbstractC1993u.m4635c(3);
        }
        if ((this.f8120d & 8) != 0) {
            iM4635c += AbstractC1993u.m4640h(4, m4649P());
        }
        for (int i12 = 0; i12 < this.f8118L.size(); i12++) {
            iM4635c += AbstractC1993u.m4640h(999, (InterfaceC1870j8) this.f8118L.get(i12));
        }
        int iMo3885k = this.f7740b.mo3885k() + this.f8317c.m4345k() + iM4635c;
        this.f7468a = iMo3885k;
        return iMo3885k;
    }

    @Override // com.google.protobuf.AbstractC1777c, com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: q */
    public final InterfaceC1858i8 mo3886q() {
        return f8115Q.mo3883d();
    }

    @Override // com.google.protobuf.AbstractC1880k6, com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: v */
    public final InterfaceC2026w8 mo3887v() {
        return f8116X;
    }

    @Override // com.google.protobuf.InterfaceC1882k8, com.google.protobuf.InterfaceC1906m8
    /* JADX INFO: renamed from: a */
    public final InterfaceC1870j8 mo3881a() {
        return f8115Q;
    }
}
