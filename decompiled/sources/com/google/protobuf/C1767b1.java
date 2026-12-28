package com.google.protobuf;

import java.util.Collections;
import java.util.List;
import net.zetetic.database.sqlcipher.SQLiteDatabase;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: com.google.protobuf.b1 */
/* JADX INFO: loaded from: classes.dex */
public final class C1767b1 extends AbstractC2047y5 {

    /* JADX INFO: renamed from: M */
    public static final C1767b1 f7426M;

    /* JADX INFO: renamed from: Q */
    public static final C2006v0 f7427Q;

    /* JADX INFO: renamed from: H */
    public int f7428H;

    /* JADX INFO: renamed from: L */
    public byte f7429L;

    /* JADX INFO: renamed from: d */
    public int f7430d;

    /* JADX INFO: renamed from: e */
    public List f7431e;

    /* JADX INFO: renamed from: f */
    public List f7432f;

    /* JADX INFO: renamed from: s */
    public C1875k1 f7433s;

    static {
        AbstractC1823f9.m4037a(EnumC1811e9.PUBLIC, C1767b1.class.getName());
        C1767b1 c1767b1 = new C1767b1();
        c1767b1.f7428H = 1;
        c1767b1.f7429L = (byte) -1;
        List list = Collections.EMPTY_LIST;
        c1767b1.f7431e = list;
        c1767b1.f7432f = list;
        c1767b1.f7428H = 1;
        f7426M = c1767b1;
        f7427Q = new C2006v0();
    }

    @Override // com.google.protobuf.AbstractC1777c
    /* JADX INFO: renamed from: A */
    public final AbstractC1752a mo3886q() {
        return f7426M.mo3883d();
    }

    @Override // com.google.protobuf.AbstractC1777c
    /* JADX INFO: renamed from: B */
    public final AbstractC1752a mo3850B(InterfaceC1765b interfaceC1765b) {
        C2018w0 c2018w0 = new C2018w0(interfaceC1765b);
        List list = Collections.EMPTY_LIST;
        c2018w0.f8184s = list;
        c2018w0.f8179H = list;
        c2018w0.f8182Q = 1;
        return c2018w0;
    }

    @Override // com.google.protobuf.AbstractC1880k6
    /* JADX INFO: renamed from: J */
    public final C1856i6 mo3851J() {
        C1856i6 c1856i6 = AbstractC2045y3.f8298j;
        c1856i6.mo4132c(C1767b1.class, C2018w0.class);
        return c1856i6;
    }

    /* JADX INFO: renamed from: P */
    public final C1875k1 m3925P() {
        C1875k1 c1875k1 = this.f7433s;
        return c1875k1 == null ? C1875k1.f7694X : c1875k1;
    }

    /* JADX INFO: renamed from: Q */
    public final boolean m3926Q() {
        return (this.f7430d & 1) != 0;
    }

    /* JADX INFO: renamed from: R */
    public final boolean m3927R() {
        return (this.f7430d & 2) != 0;
    }

    @Override // com.google.protobuf.AbstractC1777c, com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: S, reason: merged with bridge method [inline-methods] */
    public final C2018w0 mo3883d() {
        if (this == f7426M) {
            return new C2018w0();
        }
        C2018w0 c2018w0 = new C2018w0();
        c2018w0.m4715k0(this);
        return c2018w0;
    }

    @Override // com.google.protobuf.InterfaceC1882k8, com.google.protobuf.InterfaceC1906m8
    /* JADX INFO: renamed from: a */
    public final AbstractC1777c mo3881a() {
        return f7426M;
    }

    @Override // com.google.protobuf.AbstractC2047y5, com.google.protobuf.InterfaceC1882k8
    /* JADX INFO: renamed from: b */
    public final boolean mo3882b() {
        byte b9 = this.f7429L;
        if (b9 == 1) {
            return true;
        }
        if (b9 == 0) {
            return false;
        }
        for (int i11 = 0; i11 < this.f7431e.size(); i11++) {
            if (!((C2033x3) this.f7431e.get(i11)).mo3882b()) {
                this.f7429L = (byte) 0;
                return false;
            }
        }
        if (m3926Q() && !m3925P().mo3882b()) {
            this.f7429L = (byte) 0;
            return false;
        }
        if (this.f8317c.m4347m()) {
            this.f7429L = (byte) 1;
            return true;
        }
        this.f7429L = (byte) 0;
        return false;
    }

    @Override // com.google.protobuf.AbstractC1777c
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C1767b1)) {
            return super.equals(obj);
        }
        C1767b1 c1767b1 = (C1767b1) obj;
        if (!this.f7431e.equals(c1767b1.f7431e) || !this.f7432f.equals(c1767b1.f7432f) || m3926Q() != c1767b1.m3926Q()) {
            return false;
        }
        if ((!m3926Q() || m3925P().equals(c1767b1.m3925P())) && m3927R() == c1767b1.m3927R()) {
            return (!m3927R() || this.f7428H == c1767b1.f7428H) && this.f7740b.equals(c1767b1.f7740b) && this.f8317c.m4342g().equals(c1767b1.f8317c.m4342g());
        }
        return false;
    }

    @Override // com.google.protobuf.AbstractC1880k6, com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: f */
    public final void mo3884f(AbstractC1993u abstractC1993u) {
        InterfaceC2011v5 interfaceC2011v5M4759O = m4759O();
        for (int i11 = 0; i11 < this.f7432f.size(); i11++) {
            abstractC1993u.mo4571B(2, (InterfaceC1870j8) this.f7432f.get(i11));
        }
        if ((this.f7430d & 2) != 0) {
            abstractC1993u.mo4595z(3, this.f7428H);
        }
        if ((this.f7430d & 1) != 0) {
            abstractC1993u.mo4571B(50, m3925P());
        }
        for (int i12 = 0; i12 < this.f7431e.size(); i12++) {
            abstractC1993u.mo4571B(999, (InterfaceC1870j8) this.f7431e.get(i12));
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
        int iHashCode = AbstractC2045y3.f8296i.hashCode() + 779;
        if (this.f7431e.size() > 0) {
            iHashCode = AbstractC8471a.m17540a(iHashCode, 37, 999, 53) + this.f7431e.hashCode();
        }
        if (this.f7432f.size() > 0) {
            iHashCode = AbstractC8471a.m17540a(iHashCode, 37, 2, 53) + this.f7432f.hashCode();
        }
        if (m3926Q()) {
            iHashCode = AbstractC8471a.m17540a(iHashCode, 37, 50, 53) + m3925P().hashCode();
        }
        if (m3927R()) {
            iHashCode = AbstractC8471a.m17540a(iHashCode, 37, 3, 53) + this.f7428H;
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
        int iM4640h = 0;
        for (int i12 = 0; i12 < this.f7432f.size(); i12++) {
            iM4640h += AbstractC1993u.m4640h(2, (InterfaceC1870j8) this.f7432f.get(i12));
        }
        if ((this.f7430d & 2) != 0) {
            iM4640h += AbstractC1993u.m4637e(3, this.f7428H);
        }
        if ((this.f7430d & 1) != 0) {
            iM4640h += AbstractC1993u.m4640h(50, m3925P());
        }
        for (int i13 = 0; i13 < this.f7431e.size(); i13++) {
            iM4640h += AbstractC1993u.m4640h(999, (InterfaceC1870j8) this.f7431e.get(i13));
        }
        int iMo3885k = this.f7740b.mo3885k() + this.f8317c.m4345k() + iM4640h;
        this.f7468a = iMo3885k;
        return iMo3885k;
    }

    @Override // com.google.protobuf.AbstractC1777c, com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: q */
    public final InterfaceC1858i8 mo3886q() {
        return f7426M.mo3883d();
    }

    @Override // com.google.protobuf.AbstractC1880k6, com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: v */
    public final InterfaceC2026w8 mo3887v() {
        return f7427Q;
    }

    @Override // com.google.protobuf.InterfaceC1882k8, com.google.protobuf.InterfaceC1906m8
    /* JADX INFO: renamed from: a */
    public final InterfaceC1870j8 mo3881a() {
        return f7426M;
    }
}
