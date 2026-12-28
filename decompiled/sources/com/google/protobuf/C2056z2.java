package com.google.protobuf;

import java.util.Collections;
import java.util.List;
import net.zetetic.database.sqlcipher.SQLiteDatabase;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: com.google.protobuf.z2 */
/* JADX INFO: loaded from: classes.dex */
public final class C2056z2 extends AbstractC2047y5 {

    /* JADX INFO: renamed from: M */
    public static final C2056z2 f8339M;

    /* JADX INFO: renamed from: Q */
    public static final C2020w2 f8340Q;

    /* JADX INFO: renamed from: H */
    public List f8341H;

    /* JADX INFO: renamed from: L */
    public byte f8342L;

    /* JADX INFO: renamed from: d */
    public int f8343d;

    /* JADX INFO: renamed from: e */
    public boolean f8344e;

    /* JADX INFO: renamed from: f */
    public int f8345f;

    /* JADX INFO: renamed from: s */
    public C1875k1 f8346s;

    static {
        AbstractC1823f9.m4037a(EnumC1811e9.PUBLIC, C2056z2.class.getName());
        C2056z2 c2056z2 = new C2056z2();
        c2056z2.f8344e = false;
        c2056z2.f8342L = (byte) -1;
        c2056z2.f8345f = 0;
        c2056z2.f8341H = Collections.EMPTY_LIST;
        f8339M = c2056z2;
        f8340Q = new C2020w2();
    }

    @Override // com.google.protobuf.AbstractC1777c
    /* JADX INFO: renamed from: A */
    public final AbstractC1752a mo3886q() {
        return f8339M.mo3883d();
    }

    @Override // com.google.protobuf.AbstractC1777c
    /* JADX INFO: renamed from: B */
    public final AbstractC1752a mo3850B(InterfaceC1765b interfaceC1765b) {
        C2032x2 c2032x2 = new C2032x2(interfaceC1765b);
        c2032x2.f8225H = 0;
        c2032x2.f8228Q = Collections.EMPTY_LIST;
        return c2032x2;
    }

    @Override // com.google.protobuf.AbstractC1880k6
    /* JADX INFO: renamed from: J */
    public final C1856i6 mo3851J() {
        C1856i6 c1856i6 = AbstractC2045y3.f8273T;
        c1856i6.mo4132c(C2056z2.class, C2032x2.class);
        return c1856i6;
    }

    /* JADX INFO: renamed from: P */
    public final C1875k1 m4777P() {
        C1875k1 c1875k1 = this.f8346s;
        return c1875k1 == null ? C1875k1.f7694X : c1875k1;
    }

    /* JADX INFO: renamed from: Q */
    public final boolean m4778Q() {
        return (this.f8343d & 4) != 0;
    }

    /* JADX INFO: renamed from: R */
    public final boolean m4779R() {
        return (this.f8343d & 2) != 0;
    }

    @Override // com.google.protobuf.AbstractC1777c, com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: S, reason: merged with bridge method [inline-methods] */
    public final C2032x2 mo3883d() {
        if (this == f8339M) {
            return new C2032x2();
        }
        C2032x2 c2032x2 = new C2032x2();
        c2032x2.m4737k0(this);
        return c2032x2;
    }

    @Override // com.google.protobuf.InterfaceC1882k8, com.google.protobuf.InterfaceC1906m8
    /* JADX INFO: renamed from: a */
    public final AbstractC1777c mo3881a() {
        return f8339M;
    }

    @Override // com.google.protobuf.AbstractC2047y5, com.google.protobuf.InterfaceC1882k8
    /* JADX INFO: renamed from: b */
    public final boolean mo3882b() {
        byte b9 = this.f8342L;
        if (b9 == 1) {
            return true;
        }
        if (b9 == 0) {
            return false;
        }
        if (m4778Q() && !m4777P().mo3882b()) {
            this.f8342L = (byte) 0;
            return false;
        }
        for (int i11 = 0; i11 < this.f8341H.size(); i11++) {
            if (!((C2033x3) this.f8341H.get(i11)).mo3882b()) {
                this.f8342L = (byte) 0;
                return false;
            }
        }
        if (this.f8317c.m4347m()) {
            this.f8342L = (byte) 1;
            return true;
        }
        this.f8342L = (byte) 0;
        return false;
    }

    @Override // com.google.protobuf.AbstractC1777c
    public final boolean equals(Object obj) {
        if (obj != this) {
            if (!(obj instanceof C2056z2)) {
                return super.equals(obj);
            }
            C2056z2 c2056z2 = (C2056z2) obj;
            int i11 = this.f8343d;
            if (((i11 & 1) != 0) != ((c2056z2.f8343d & 1) != 0) || (((i11 & 1) != 0 && this.f8344e != c2056z2.f8344e) || m4779R() != c2056z2.m4779R() || ((m4779R() && this.f8345f != c2056z2.f8345f) || m4778Q() != c2056z2.m4778Q() || ((m4778Q() && !m4777P().equals(c2056z2.m4777P())) || !this.f8341H.equals(c2056z2.f8341H) || !this.f7740b.equals(c2056z2.f7740b) || !this.f8317c.m4342g().equals(c2056z2.f8317c.m4342g()))))) {
                return false;
            }
        }
        return true;
    }

    @Override // com.google.protobuf.AbstractC1880k6, com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: f */
    public final void mo3884f(AbstractC1993u abstractC1993u) {
        InterfaceC2011v5 interfaceC2011v5M4759O = m4759O();
        if ((this.f8343d & 1) != 0) {
            abstractC1993u.mo4587r(33, this.f8344e);
        }
        if ((this.f8343d & 2) != 0) {
            abstractC1993u.mo4595z(34, this.f8345f);
        }
        if ((this.f8343d & 4) != 0) {
            abstractC1993u.mo4571B(35, m4777P());
        }
        for (int i11 = 0; i11 < this.f8341H.size(); i11++) {
            abstractC1993u.mo4571B(999, (InterfaceC1870j8) this.f8341H.get(i11));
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
        int iHashCode = AbstractC2045y3.f8272S.hashCode() + 779;
        if ((this.f8343d & 1) != 0) {
            iHashCode = AbstractC8471a.m17540a(iHashCode, 37, 33, 53) + AbstractC2048y6.m4761b(this.f8344e);
        }
        if (m4779R()) {
            iHashCode = AbstractC8471a.m17540a(iHashCode, 37, 34, 53) + this.f8345f;
        }
        if (m4778Q()) {
            iHashCode = AbstractC8471a.m17540a(iHashCode, 37, 35, 53) + m4777P().hashCode();
        }
        if (this.f8341H.size() > 0) {
            iHashCode = AbstractC8471a.m17540a(iHashCode, 37, 999, 53) + this.f8341H.hashCode();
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
        int iM4635c = (this.f8343d & 1) != 0 ? AbstractC1993u.m4635c(33) : 0;
        if ((this.f8343d & 2) != 0) {
            iM4635c += AbstractC1993u.m4637e(34, this.f8345f);
        }
        if ((this.f8343d & 4) != 0) {
            iM4635c += AbstractC1993u.m4640h(35, m4777P());
        }
        for (int i12 = 0; i12 < this.f8341H.size(); i12++) {
            iM4635c += AbstractC1993u.m4640h(999, (InterfaceC1870j8) this.f8341H.get(i12));
        }
        int iMo3885k = this.f7740b.mo3885k() + this.f8317c.m4345k() + iM4635c;
        this.f7468a = iMo3885k;
        return iMo3885k;
    }

    @Override // com.google.protobuf.AbstractC1777c, com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: q */
    public final InterfaceC1858i8 mo3886q() {
        return f8339M.mo3883d();
    }

    @Override // com.google.protobuf.AbstractC1880k6, com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: v */
    public final InterfaceC2026w8 mo3887v() {
        return f8340Q;
    }

    @Override // com.google.protobuf.InterfaceC1882k8, com.google.protobuf.InterfaceC1906m8
    /* JADX INFO: renamed from: a */
    public final InterfaceC1870j8 mo3881a() {
        return f8339M;
    }
}
