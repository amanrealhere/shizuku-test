package com.google.protobuf;

import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import java.util.Collections;
import java.util.List;
import net.zetetic.database.sqlcipher.SQLiteDatabase;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: com.google.protobuf.i2 */
/* JADX INFO: loaded from: classes.dex */
public final class C1852i2 extends AbstractC2047y5 {

    /* JADX INFO: renamed from: l2 */
    public static final C1852i2 f7627l2;

    /* JADX INFO: renamed from: m2 */
    public static final C2019w1 f7628m2;

    /* JADX INFO: renamed from: H */
    public boolean f7629H;

    /* JADX INFO: renamed from: L */
    public boolean f7630L;

    /* JADX INFO: renamed from: M */
    public boolean f7631M;

    /* JADX INFO: renamed from: Q */
    public boolean f7632Q;

    /* JADX INFO: renamed from: V1 */
    public List f7633V1;

    /* JADX INFO: renamed from: X */
    public boolean f7634X;

    /* JADX INFO: renamed from: Y */
    public int f7635Y;

    /* JADX INFO: renamed from: Z */
    public InterfaceC2024w6 f7636Z;

    /* JADX INFO: renamed from: d */
    public int f7637d;

    /* JADX INFO: renamed from: e */
    public int f7638e;

    /* JADX INFO: renamed from: f */
    public boolean f7639f;

    /* JADX INFO: renamed from: h2 */
    public C1875k1 f7640h2;

    /* JADX INFO: renamed from: i2 */
    public C1804e2 f7641i2;

    /* JADX INFO: renamed from: j2 */
    public List f7642j2;

    /* JADX INFO: renamed from: k2 */
    public byte f7643k2;

    /* JADX INFO: renamed from: s */
    public int f7644s;

    static {
        AbstractC1823f9.m4037a(EnumC1811e9.PUBLIC, C1852i2.class.getName());
        C1852i2 c1852i2 = new C1852i2();
        c1852i2.f7639f = false;
        c1852i2.f7629H = false;
        c1852i2.f7630L = false;
        c1852i2.f7631M = false;
        c1852i2.f7632Q = false;
        c1852i2.f7634X = false;
        c1852i2.f7643k2 = (byte) -1;
        c1852i2.f7638e = 0;
        c1852i2.f7644s = 0;
        c1852i2.f7635Y = 0;
        c1852i2.f7636Z = C1976s6.f8080d;
        List list = Collections.EMPTY_LIST;
        c1852i2.f7633V1 = list;
        c1852i2.f7642j2 = list;
        f7627l2 = c1852i2;
        f7628m2 = new C2019w1();
    }

    @Override // com.google.protobuf.AbstractC1777c
    /* JADX INFO: renamed from: A */
    public final AbstractC1752a mo3886q() {
        return f7627l2.mo3883d();
    }

    @Override // com.google.protobuf.AbstractC1777c
    /* JADX INFO: renamed from: B */
    public final AbstractC1752a mo3850B(InterfaceC1765b interfaceC1765b) {
        C2031x1 c2031x1 = new C2031x1(interfaceC1765b);
        c2031x1.f8224s = 0;
        c2031x1.f8209L = 0;
        c2031x1.f8212V1 = 0;
        c2031x1.f8217h2 = C1976s6.f8080d;
        List list = Collections.EMPTY_LIST;
        c2031x1.f8218i2 = list;
        c2031x1.f8223n2 = list;
        return c2031x1;
    }

    @Override // com.google.protobuf.AbstractC1880k6
    /* JADX INFO: renamed from: J */
    public final C1856i6 mo3851J() {
        C1856i6 c1856i6 = AbstractC2045y3.f8259F;
        c1856i6.mo4132c(C1852i2.class, C2031x1.class);
        return c1856i6;
    }

    /* JADX INFO: renamed from: P */
    public final C1804e2 m4112P() {
        C1804e2 c1804e2 = this.f7641i2;
        return c1804e2 == null ? C1804e2.f7539L : c1804e2;
    }

    /* JADX INFO: renamed from: Q */
    public final C1875k1 m4113Q() {
        C1875k1 c1875k1 = this.f7640h2;
        return c1875k1 == null ? C1875k1.f7694X : c1875k1;
    }

    /* JADX INFO: renamed from: R */
    public final boolean m4114R() {
        return (this.f7637d & 128) != 0;
    }

    /* JADX INFO: renamed from: S */
    public final boolean m4115S() {
        return (this.f7637d & 32) != 0;
    }

    /* JADX INFO: renamed from: T */
    public final boolean m4116T() {
        return (this.f7637d & SpenSettingSelectionInfo.FIND_TYPE_FORMULA) != 0;
    }

    /* JADX INFO: renamed from: U */
    public final boolean m4117U() {
        return (this.f7637d & 512) != 0;
    }

    /* JADX INFO: renamed from: V */
    public final boolean m4118V() {
        return (this.f7637d & 4) != 0;
    }

    /* JADX INFO: renamed from: W */
    public final boolean m4119W() {
        return (this.f7637d & 8) != 0;
    }

    /* JADX INFO: renamed from: X */
    public final boolean m4120X() {
        return (this.f7637d & 2) != 0;
    }

    /* JADX INFO: renamed from: Y */
    public final boolean m4121Y() {
        return (this.f7637d & 256) != 0;
    }

    /* JADX INFO: renamed from: Z */
    public final boolean m4122Z() {
        return (this.f7637d & 16) != 0;
    }

    @Override // com.google.protobuf.InterfaceC1882k8, com.google.protobuf.InterfaceC1906m8
    /* JADX INFO: renamed from: a */
    public final AbstractC1777c mo3881a() {
        return f7627l2;
    }

    /* JADX INFO: renamed from: a0 */
    public final boolean m4123a0() {
        return (this.f7637d & 64) != 0;
    }

    @Override // com.google.protobuf.AbstractC2047y5, com.google.protobuf.InterfaceC1882k8
    /* JADX INFO: renamed from: b */
    public final boolean mo3882b() {
        byte b9 = this.f7643k2;
        if (b9 == 1) {
            return true;
        }
        if (b9 == 0) {
            return false;
        }
        if (m4117U() && !m4113Q().mo3882b()) {
            this.f7643k2 = (byte) 0;
            return false;
        }
        for (int i11 = 0; i11 < this.f7642j2.size(); i11++) {
            if (!((C2033x3) this.f7642j2.get(i11)).mo3882b()) {
                this.f7643k2 = (byte) 0;
                return false;
            }
        }
        if (this.f8317c.m4347m()) {
            this.f7643k2 = (byte) 1;
            return true;
        }
        this.f7643k2 = (byte) 0;
        return false;
    }

    @Override // com.google.protobuf.AbstractC1777c, com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: b0, reason: merged with bridge method [inline-methods] */
    public final C2031x1 mo3883d() {
        if (this == f7627l2) {
            return new C2031x1();
        }
        C2031x1 c2031x1 = new C2031x1();
        c2031x1.m4734m0(this);
        return c2031x1;
    }

    @Override // com.google.protobuf.AbstractC1777c
    public final boolean equals(Object obj) {
        if (obj != this) {
            if (!(obj instanceof C1852i2)) {
                return super.equals(obj);
            }
            C1852i2 c1852i2 = (C1852i2) obj;
            int i11 = this.f7637d;
            if (((i11 & 1) != 0) != ((c1852i2.f7637d & 1) != 0) || (((i11 & 1) != 0 && this.f7638e != c1852i2.f7638e) || m4120X() != c1852i2.m4120X() || ((m4120X() && this.f7639f != c1852i2.f7639f) || m4118V() != c1852i2.m4118V() || ((m4118V() && this.f7644s != c1852i2.f7644s) || m4119W() != c1852i2.m4119W() || ((m4119W() && this.f7629H != c1852i2.f7629H) || m4122Z() != c1852i2.m4122Z() || ((m4122Z() && this.f7630L != c1852i2.f7630L) || m4115S() != c1852i2.m4115S() || ((m4115S() && this.f7631M != c1852i2.f7631M) || m4123a0() != c1852i2.m4123a0() || ((m4123a0() && this.f7632Q != c1852i2.f7632Q) || m4114R() != c1852i2.m4114R() || ((m4114R() && this.f7634X != c1852i2.f7634X) || m4121Y() != c1852i2.m4121Y() || ((m4121Y() && this.f7635Y != c1852i2.f7635Y) || !this.f7636Z.equals(c1852i2.f7636Z) || !this.f7633V1.equals(c1852i2.f7633V1) || m4117U() != c1852i2.m4117U() || ((m4117U() && !m4113Q().equals(c1852i2.m4113Q())) || m4116T() != c1852i2.m4116T() || ((m4116T() && !m4112P().equals(c1852i2.m4112P())) || !this.f7642j2.equals(c1852i2.f7642j2) || !this.f7740b.equals(c1852i2.f7740b) || !this.f8317c.m4342g().equals(c1852i2.f8317c.m4342g()))))))))))))) {
                return false;
            }
        }
        return true;
    }

    @Override // com.google.protobuf.AbstractC1880k6, com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: f */
    public final void mo3884f(AbstractC1993u abstractC1993u) {
        InterfaceC2011v5 interfaceC2011v5M4759O = m4759O();
        if ((this.f7637d & 1) != 0) {
            abstractC1993u.mo4595z(1, this.f7638e);
        }
        if ((this.f7637d & 2) != 0) {
            abstractC1993u.mo4587r(2, this.f7639f);
        }
        if ((this.f7637d & 32) != 0) {
            abstractC1993u.mo4587r(3, this.f7631M);
        }
        if ((this.f7637d & 8) != 0) {
            abstractC1993u.mo4587r(5, this.f7629H);
        }
        if ((this.f7637d & 4) != 0) {
            abstractC1993u.mo4595z(6, this.f7644s);
        }
        if ((this.f7637d & 64) != 0) {
            abstractC1993u.mo4587r(10, this.f7632Q);
        }
        if ((this.f7637d & 16) != 0) {
            abstractC1993u.mo4587r(15, this.f7630L);
        }
        if ((this.f7637d & 128) != 0) {
            abstractC1993u.mo4587r(16, this.f7634X);
        }
        if ((this.f7637d & 256) != 0) {
            abstractC1993u.mo4595z(17, this.f7635Y);
        }
        int i11 = 0;
        while (true) {
            C1976s6 c1976s6 = (C1976s6) this.f7636Z;
            if (i11 >= c1976s6.f8082c) {
                break;
            }
            abstractC1993u.mo4595z(19, c1976s6.m4608k(i11));
            i11++;
        }
        for (int i12 = 0; i12 < this.f7633V1.size(); i12++) {
            abstractC1993u.mo4571B(20, (InterfaceC1870j8) this.f7633V1.get(i12));
        }
        if ((this.f7637d & 512) != 0) {
            abstractC1993u.mo4571B(21, m4113Q());
        }
        if ((this.f7637d & SpenSettingSelectionInfo.FIND_TYPE_FORMULA) != 0) {
            abstractC1993u.mo4571B(22, m4112P());
        }
        for (int i13 = 0; i13 < this.f7642j2.size(); i13++) {
            abstractC1993u.mo4571B(999, (InterfaceC1870j8) this.f7642j2.get(i13));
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
        int iHashCode = AbstractC2045y3.f8258E.hashCode() + 779;
        if ((this.f7637d & 1) != 0) {
            iHashCode = AbstractC8471a.m17540a(iHashCode, 37, 1, 53) + this.f7638e;
        }
        if (m4120X()) {
            iHashCode = AbstractC8471a.m17540a(iHashCode, 37, 2, 53) + AbstractC2048y6.m4761b(this.f7639f);
        }
        if (m4118V()) {
            iHashCode = AbstractC8471a.m17540a(iHashCode, 37, 6, 53) + this.f7644s;
        }
        if (m4119W()) {
            iHashCode = AbstractC8471a.m17540a(iHashCode, 37, 5, 53) + AbstractC2048y6.m4761b(this.f7629H);
        }
        if (m4122Z()) {
            iHashCode = AbstractC8471a.m17540a(iHashCode, 37, 15, 53) + AbstractC2048y6.m4761b(this.f7630L);
        }
        if (m4115S()) {
            iHashCode = AbstractC8471a.m17540a(iHashCode, 37, 3, 53) + AbstractC2048y6.m4761b(this.f7631M);
        }
        if (m4123a0()) {
            iHashCode = AbstractC8471a.m17540a(iHashCode, 37, 10, 53) + AbstractC2048y6.m4761b(this.f7632Q);
        }
        if (m4114R()) {
            iHashCode = AbstractC8471a.m17540a(iHashCode, 37, 16, 53) + AbstractC2048y6.m4761b(this.f7634X);
        }
        if (m4121Y()) {
            iHashCode = AbstractC8471a.m17540a(iHashCode, 37, 17, 53) + this.f7635Y;
        }
        InterfaceC2024w6 interfaceC2024w6 = this.f7636Z;
        if (((C1976s6) interfaceC2024w6).f8082c > 0) {
            iHashCode = AbstractC8471a.m17540a(iHashCode, 37, 19, 53) + interfaceC2024w6.hashCode();
        }
        if (this.f7633V1.size() > 0) {
            iHashCode = AbstractC8471a.m17540a(iHashCode, 37, 20, 53) + this.f7633V1.hashCode();
        }
        if (m4117U()) {
            iHashCode = AbstractC8471a.m17540a(iHashCode, 37, 21, 53) + m4113Q().hashCode();
        }
        if (m4116T()) {
            iHashCode = AbstractC8471a.m17540a(iHashCode, 37, 22, 53) + m4112P().hashCode();
        }
        if (this.f7642j2.size() > 0) {
            iHashCode = AbstractC8471a.m17540a(iHashCode, 37, 999, 53) + this.f7642j2.hashCode();
        }
        int iHashCode2 = this.f7740b.hashCode() + (AbstractC1777c.m3953z(iHashCode, this.f8317c.m4342g()) * 29);
        this.memoizedHashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.google.protobuf.AbstractC1880k6, com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: k */
    public final int mo3885k() {
        int i11;
        int i12 = this.f7468a;
        if (i12 != -1) {
            return i12;
        }
        int iM4637e = (this.f7637d & 1) != 0 ? AbstractC1993u.m4637e(1, this.f7638e) : 0;
        if ((this.f7637d & 2) != 0) {
            iM4637e += AbstractC1993u.m4635c(2);
        }
        if ((this.f7637d & 32) != 0) {
            iM4637e += AbstractC1993u.m4635c(3);
        }
        if ((this.f7637d & 8) != 0) {
            iM4637e += AbstractC1993u.m4635c(5);
        }
        if ((this.f7637d & 4) != 0) {
            iM4637e += AbstractC1993u.m4637e(6, this.f7644s);
        }
        if ((this.f7637d & 64) != 0) {
            iM4637e += AbstractC1993u.m4635c(10);
        }
        if ((this.f7637d & 16) != 0) {
            iM4637e += AbstractC1993u.m4635c(15);
        }
        if ((this.f7637d & 128) != 0) {
            iM4637e += AbstractC1993u.m4635c(16);
        }
        if ((this.f7637d & 256) != 0) {
            iM4637e += AbstractC1993u.m4637e(17, this.f7635Y);
        }
        int i13 = 0;
        int iM4646n = 0;
        while (true) {
            C1976s6 c1976s6 = (C1976s6) this.f7636Z;
            i11 = c1976s6.f8082c;
            if (i13 >= i11) {
                break;
            }
            iM4646n += AbstractC1993u.m4646n(c1976s6.m4608k(i13));
            i13++;
        }
        int iM4640h = (i11 * 2) + iM4637e + iM4646n;
        for (int i14 = 0; i14 < this.f7633V1.size(); i14++) {
            iM4640h += AbstractC1993u.m4640h(20, (InterfaceC1870j8) this.f7633V1.get(i14));
        }
        if ((this.f7637d & 512) != 0) {
            iM4640h += AbstractC1993u.m4640h(21, m4113Q());
        }
        if ((this.f7637d & SpenSettingSelectionInfo.FIND_TYPE_FORMULA) != 0) {
            iM4640h += AbstractC1993u.m4640h(22, m4112P());
        }
        for (int i15 = 0; i15 < this.f7642j2.size(); i15++) {
            iM4640h += AbstractC1993u.m4640h(999, (InterfaceC1870j8) this.f7642j2.get(i15));
        }
        int iMo3885k = this.f7740b.mo3885k() + this.f8317c.m4345k() + iM4640h;
        this.f7468a = iMo3885k;
        return iMo3885k;
    }

    @Override // com.google.protobuf.AbstractC1777c, com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: q */
    public final InterfaceC1858i8 mo3886q() {
        return f7627l2.mo3883d();
    }

    @Override // com.google.protobuf.AbstractC1880k6, com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: v */
    public final InterfaceC2026w8 mo3887v() {
        return f7628m2;
    }

    @Override // com.google.protobuf.InterfaceC1882k8, com.google.protobuf.InterfaceC1906m8
    /* JADX INFO: renamed from: a */
    public final InterfaceC1870j8 mo3881a() {
        return f7627l2;
    }
}
