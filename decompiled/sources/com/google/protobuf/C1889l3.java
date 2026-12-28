package com.google.protobuf;

import java.util.Collections;
import java.util.List;
import net.zetetic.database.sqlcipher.SQLiteDatabase;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: com.google.protobuf.l3 */
/* JADX INFO: loaded from: classes.dex */
public final class C1889l3 extends AbstractC2047y5 {

    /* JADX INFO: renamed from: L */
    public static final C1889l3 f7779L;

    /* JADX INFO: renamed from: M */
    public static final C1865j3 f7780M;

    /* JADX INFO: renamed from: H */
    public byte f7781H;

    /* JADX INFO: renamed from: d */
    public int f7782d;

    /* JADX INFO: renamed from: e */
    public C1875k1 f7783e;

    /* JADX INFO: renamed from: f */
    public boolean f7784f;

    /* JADX INFO: renamed from: s */
    public List f7785s;

    static {
        AbstractC1823f9.m4037a(EnumC1811e9.PUBLIC, C1889l3.class.getName());
        C1889l3 c1889l3 = new C1889l3();
        c1889l3.f7784f = false;
        c1889l3.f7781H = (byte) -1;
        c1889l3.f7785s = Collections.EMPTY_LIST;
        f7779L = c1889l3;
        f7780M = new C1865j3();
    }

    @Override // com.google.protobuf.AbstractC1777c
    /* JADX INFO: renamed from: A */
    public final AbstractC1752a mo3886q() {
        return f7779L.mo3883d();
    }

    @Override // com.google.protobuf.AbstractC1777c
    /* JADX INFO: renamed from: B */
    public final AbstractC1752a mo3850B(InterfaceC1765b interfaceC1765b) {
        C1877k3 c1877k3 = new C1877k3(interfaceC1765b);
        c1877k3.f7722M = Collections.EMPTY_LIST;
        return c1877k3;
    }

    @Override // com.google.protobuf.AbstractC1880k6
    /* JADX INFO: renamed from: J */
    public final C1856i6 mo3851J() {
        C1856i6 c1856i6 = AbstractC2045y3.f8271R;
        c1856i6.mo4132c(C1889l3.class, C1877k3.class);
        return c1856i6;
    }

    /* JADX INFO: renamed from: P */
    public final C1875k1 m4256P() {
        C1875k1 c1875k1 = this.f7783e;
        return c1875k1 == null ? C1875k1.f7694X : c1875k1;
    }

    /* JADX INFO: renamed from: Q */
    public final boolean m4257Q() {
        return (this.f7782d & 2) != 0;
    }

    /* JADX INFO: renamed from: R */
    public final boolean m4258R() {
        return (this.f7782d & 1) != 0;
    }

    @Override // com.google.protobuf.AbstractC1777c, com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: S, reason: merged with bridge method [inline-methods] */
    public final C1877k3 mo3883d() {
        if (this == f7779L) {
            return new C1877k3();
        }
        C1877k3 c1877k3 = new C1877k3();
        c1877k3.m4192k0(this);
        return c1877k3;
    }

    @Override // com.google.protobuf.InterfaceC1882k8, com.google.protobuf.InterfaceC1906m8
    /* JADX INFO: renamed from: a */
    public final AbstractC1777c mo3881a() {
        return f7779L;
    }

    @Override // com.google.protobuf.AbstractC2047y5, com.google.protobuf.InterfaceC1882k8
    /* JADX INFO: renamed from: b */
    public final boolean mo3882b() {
        byte b9 = this.f7781H;
        if (b9 == 1) {
            return true;
        }
        if (b9 == 0) {
            return false;
        }
        if (m4258R() && !m4256P().mo3882b()) {
            this.f7781H = (byte) 0;
            return false;
        }
        for (int i11 = 0; i11 < this.f7785s.size(); i11++) {
            if (!((C2033x3) this.f7785s.get(i11)).mo3882b()) {
                this.f7781H = (byte) 0;
                return false;
            }
        }
        if (this.f8317c.m4347m()) {
            this.f7781H = (byte) 1;
            return true;
        }
        this.f7781H = (byte) 0;
        return false;
    }

    @Override // com.google.protobuf.AbstractC1777c
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C1889l3)) {
            return super.equals(obj);
        }
        C1889l3 c1889l3 = (C1889l3) obj;
        if (m4258R() != c1889l3.m4258R()) {
            return false;
        }
        if ((!m4258R() || m4256P().equals(c1889l3.m4256P())) && m4257Q() == c1889l3.m4257Q()) {
            return (!m4257Q() || this.f7784f == c1889l3.f7784f) && this.f7785s.equals(c1889l3.f7785s) && this.f7740b.equals(c1889l3.f7740b) && this.f8317c.m4342g().equals(c1889l3.f8317c.m4342g());
        }
        return false;
    }

    @Override // com.google.protobuf.AbstractC1880k6, com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: f */
    public final void mo3884f(AbstractC1993u abstractC1993u) {
        InterfaceC2011v5 interfaceC2011v5M4759O = m4759O();
        if ((this.f7782d & 2) != 0) {
            abstractC1993u.mo4587r(33, this.f7784f);
        }
        if ((this.f7782d & 1) != 0) {
            abstractC1993u.mo4571B(34, m4256P());
        }
        for (int i11 = 0; i11 < this.f7785s.size(); i11++) {
            abstractC1993u.mo4571B(999, (InterfaceC1870j8) this.f7785s.get(i11));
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
        int iHashCode = AbstractC2045y3.f8270Q.hashCode() + 779;
        if (m4258R()) {
            iHashCode = AbstractC8471a.m17540a(iHashCode, 37, 34, 53) + m4256P().hashCode();
        }
        if (m4257Q()) {
            iHashCode = AbstractC8471a.m17540a(iHashCode, 37, 33, 53) + AbstractC2048y6.m4761b(this.f7784f);
        }
        if (this.f7785s.size() > 0) {
            iHashCode = AbstractC8471a.m17540a(iHashCode, 37, 999, 53) + this.f7785s.hashCode();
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
        int iM4635c = (this.f7782d & 2) != 0 ? AbstractC1993u.m4635c(33) : 0;
        if ((this.f7782d & 1) != 0) {
            iM4635c += AbstractC1993u.m4640h(34, m4256P());
        }
        for (int i12 = 0; i12 < this.f7785s.size(); i12++) {
            iM4635c += AbstractC1993u.m4640h(999, (InterfaceC1870j8) this.f7785s.get(i12));
        }
        int iMo3885k = this.f7740b.mo3885k() + this.f8317c.m4345k() + iM4635c;
        this.f7468a = iMo3885k;
        return iMo3885k;
    }

    @Override // com.google.protobuf.AbstractC1777c, com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: q */
    public final InterfaceC1858i8 mo3886q() {
        return f7779L.mo3883d();
    }

    @Override // com.google.protobuf.AbstractC1880k6, com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: v */
    public final InterfaceC2026w8 mo3887v() {
        return f7780M;
    }

    @Override // com.google.protobuf.InterfaceC1882k8, com.google.protobuf.InterfaceC1906m8
    /* JADX INFO: renamed from: a */
    public final InterfaceC1870j8 mo3881a() {
        return f7779L;
    }
}
