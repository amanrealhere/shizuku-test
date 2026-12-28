package com.google.protobuf;

import java.util.Collections;
import java.util.List;
import net.zetetic.database.sqlcipher.SQLiteDatabase;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: com.google.protobuf.f3 */
/* JADX INFO: loaded from: classes.dex */
public final class C1817f3 extends AbstractC2047y5 {

    /* JADX INFO: renamed from: H */
    public static final C1817f3 f7554H;

    /* JADX INFO: renamed from: L */
    public static final C1793d3 f7555L;

    /* JADX INFO: renamed from: d */
    public int f7556d;

    /* JADX INFO: renamed from: e */
    public C1875k1 f7557e;

    /* JADX INFO: renamed from: f */
    public List f7558f;

    /* JADX INFO: renamed from: s */
    public byte f7559s;

    static {
        AbstractC1823f9.m4037a(EnumC1811e9.PUBLIC, C1817f3.class.getName());
        C1817f3 c1817f3 = new C1817f3();
        c1817f3.f7559s = (byte) -1;
        c1817f3.f7558f = Collections.EMPTY_LIST;
        f7554H = c1817f3;
        f7555L = new C1793d3();
    }

    @Override // com.google.protobuf.AbstractC1777c
    /* JADX INFO: renamed from: A */
    public final AbstractC1752a mo3886q() {
        return f7554H.mo3883d();
    }

    @Override // com.google.protobuf.AbstractC1777c
    /* JADX INFO: renamed from: B */
    public final AbstractC1752a mo3850B(InterfaceC1765b interfaceC1765b) {
        C1805e3 c1805e3 = new C1805e3(interfaceC1765b);
        c1805e3.f7548L = Collections.EMPTY_LIST;
        return c1805e3;
    }

    @Override // com.google.protobuf.AbstractC1880k6
    /* JADX INFO: renamed from: J */
    public final C1856i6 mo3851J() {
        C1856i6 c1856i6 = AbstractC2045y3.f8265L;
        c1856i6.mo4132c(C1817f3.class, C1805e3.class);
        return c1856i6;
    }

    /* JADX INFO: renamed from: P */
    public final C1875k1 m4029P() {
        C1875k1 c1875k1 = this.f7557e;
        return c1875k1 == null ? C1875k1.f7694X : c1875k1;
    }

    /* JADX INFO: renamed from: Q */
    public final boolean m4030Q() {
        return (this.f7556d & 1) != 0;
    }

    @Override // com.google.protobuf.AbstractC1777c, com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: R, reason: merged with bridge method [inline-methods] */
    public final C1805e3 mo3883d() {
        if (this == f7554H) {
            return new C1805e3();
        }
        C1805e3 c1805e3 = new C1805e3();
        c1805e3.m4008k0(this);
        return c1805e3;
    }

    @Override // com.google.protobuf.InterfaceC1882k8, com.google.protobuf.InterfaceC1906m8
    /* JADX INFO: renamed from: a */
    public final AbstractC1777c mo3881a() {
        return f7554H;
    }

    @Override // com.google.protobuf.AbstractC2047y5, com.google.protobuf.InterfaceC1882k8
    /* JADX INFO: renamed from: b */
    public final boolean mo3882b() {
        byte b9 = this.f7559s;
        if (b9 == 1) {
            return true;
        }
        if (b9 == 0) {
            return false;
        }
        if (m4030Q() && !m4029P().mo3882b()) {
            this.f7559s = (byte) 0;
            return false;
        }
        for (int i11 = 0; i11 < this.f7558f.size(); i11++) {
            if (!((C2033x3) this.f7558f.get(i11)).mo3882b()) {
                this.f7559s = (byte) 0;
                return false;
            }
        }
        if (this.f8317c.m4347m()) {
            this.f7559s = (byte) 1;
            return true;
        }
        this.f7559s = (byte) 0;
        return false;
    }

    @Override // com.google.protobuf.AbstractC1777c
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C1817f3)) {
            return super.equals(obj);
        }
        C1817f3 c1817f3 = (C1817f3) obj;
        if (m4030Q() != c1817f3.m4030Q()) {
            return false;
        }
        return (!m4030Q() || m4029P().equals(c1817f3.m4029P())) && this.f7558f.equals(c1817f3.f7558f) && this.f7740b.equals(c1817f3.f7740b) && this.f8317c.m4342g().equals(c1817f3.f8317c.m4342g());
    }

    @Override // com.google.protobuf.AbstractC1880k6, com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: f */
    public final void mo3884f(AbstractC1993u abstractC1993u) {
        InterfaceC2011v5 interfaceC2011v5M4759O = m4759O();
        if ((this.f7556d & 1) != 0) {
            abstractC1993u.mo4571B(1, m4029P());
        }
        for (int i11 = 0; i11 < this.f7558f.size(); i11++) {
            abstractC1993u.mo4571B(999, (InterfaceC1870j8) this.f7558f.get(i11));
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
        int iHashCode = AbstractC2045y3.f8264K.hashCode() + 779;
        if (m4030Q()) {
            iHashCode = AbstractC8471a.m17540a(iHashCode, 37, 1, 53) + m4029P().hashCode();
        }
        if (this.f7558f.size() > 0) {
            iHashCode = AbstractC8471a.m17540a(iHashCode, 37, 999, 53) + this.f7558f.hashCode();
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
        int iM4640h = (this.f7556d & 1) != 0 ? AbstractC1993u.m4640h(1, m4029P()) : 0;
        for (int i12 = 0; i12 < this.f7558f.size(); i12++) {
            iM4640h += AbstractC1993u.m4640h(999, (InterfaceC1870j8) this.f7558f.get(i12));
        }
        int iMo3885k = this.f7740b.mo3885k() + this.f8317c.m4345k() + iM4640h;
        this.f7468a = iMo3885k;
        return iMo3885k;
    }

    @Override // com.google.protobuf.AbstractC1777c, com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: q */
    public final InterfaceC1858i8 mo3886q() {
        return f7554H.mo3883d();
    }

    @Override // com.google.protobuf.AbstractC1880k6, com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: v */
    public final InterfaceC2026w8 mo3887v() {
        return f7555L;
    }

    @Override // com.google.protobuf.InterfaceC1882k8, com.google.protobuf.InterfaceC1906m8
    /* JADX INFO: renamed from: a */
    public final InterfaceC1870j8 mo3881a() {
        return f7554H;
    }
}
