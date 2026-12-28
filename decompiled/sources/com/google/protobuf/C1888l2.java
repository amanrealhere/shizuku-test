package com.google.protobuf;

import java.io.Serializable;
import java.util.Collections;
import java.util.List;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: com.google.protobuf.l2 */
/* JADX INFO: loaded from: classes.dex */
public final class C1888l2 extends AbstractC1880k6 {

    /* JADX INFO: renamed from: j2 */
    public static final C1888l2 f7762j2;

    /* JADX INFO: renamed from: k2 */
    public static final C1864j2 f7763k2;

    /* JADX INFO: renamed from: H */
    public InterfaceC2024w6 f7764H;

    /* JADX INFO: renamed from: L */
    public List f7765L;

    /* JADX INFO: renamed from: M */
    public List f7766M;

    /* JADX INFO: renamed from: Q */
    public List f7767Q;

    /* JADX INFO: renamed from: V1 */
    public volatile Serializable f7768V1;

    /* JADX INFO: renamed from: X */
    public List f7769X;

    /* JADX INFO: renamed from: Y */
    public C1936p2 f7770Y;

    /* JADX INFO: renamed from: Z */
    public C1961r3 f7771Z;

    /* JADX INFO: renamed from: c */
    public int f7772c;

    /* JADX INFO: renamed from: d */
    public volatile Serializable f7773d;

    /* JADX INFO: renamed from: e */
    public volatile Serializable f7774e;

    /* JADX INFO: renamed from: f */
    public C1893l7 f7775f;

    /* JADX INFO: renamed from: h2 */
    public int f7776h2;

    /* JADX INFO: renamed from: i2 */
    public byte f7777i2;

    /* JADX INFO: renamed from: s */
    public InterfaceC2024w6 f7778s;

    static {
        AbstractC1823f9.m4037a(EnumC1811e9.PUBLIC, C1888l2.class.getName());
        C1888l2 c1888l2 = new C1888l2();
        c1888l2.f7773d = "";
        c1888l2.f7774e = "";
        C1893l7 c1893l7 = C1893l7.f7800c;
        c1888l2.f7775f = c1893l7;
        C1976s6 c1976s6 = C1976s6.f8080d;
        c1888l2.f7778s = c1976s6;
        c1888l2.f7764H = c1976s6;
        c1888l2.f7768V1 = "";
        c1888l2.f7776h2 = 0;
        c1888l2.f7777i2 = (byte) -1;
        c1888l2.f7773d = "";
        c1888l2.f7774e = "";
        c1888l2.f7775f = c1893l7;
        c1888l2.f7778s = c1976s6;
        c1888l2.f7764H = c1976s6;
        List list = Collections.EMPTY_LIST;
        c1888l2.f7765L = list;
        c1888l2.f7766M = list;
        c1888l2.f7767Q = list;
        c1888l2.f7769X = list;
        c1888l2.f7768V1 = "";
        c1888l2.f7776h2 = 0;
        f7762j2 = c1888l2;
        f7763k2 = new C1864j2();
    }

    @Override // com.google.protobuf.AbstractC1777c
    /* JADX INFO: renamed from: A */
    public final AbstractC1752a mo3886q() {
        return f7762j2.mo3883d();
    }

    @Override // com.google.protobuf.AbstractC1777c
    /* JADX INFO: renamed from: B */
    public final AbstractC1752a mo3850B(InterfaceC1765b interfaceC1765b) {
        C1876k2 c1876k2 = new C1876k2(interfaceC1765b);
        c1876k2.f7713f = "";
        c1876k2.f7719s = "";
        c1876k2.f7704H = C1893l7.f7800c;
        C1976s6 c1976s6 = C1976s6.f8080d;
        c1876k2.f7705L = c1976s6;
        c1876k2.f7706M = c1976s6;
        List list = Collections.EMPTY_LIST;
        c1876k2.f7707Q = list;
        c1876k2.f7709X = list;
        c1876k2.f7710Y = list;
        c1876k2.f7711Z = list;
        c1876k2.f7717k2 = "";
        c1876k2.f7718l2 = 0;
        return c1876k2;
    }

    @Override // com.google.protobuf.AbstractC1880k6
    /* JADX INFO: renamed from: J */
    public final C1856i6 mo3851J() {
        C1856i6 c1856i6 = AbstractC2045y3.f8282b;
        c1856i6.mo4132c(C1888l2.class, C1876k2.class);
        return c1856i6;
    }

    /* JADX INFO: renamed from: N */
    public final String m4245N() {
        Serializable serializable = this.f7773d;
        if (serializable instanceof String) {
            return (String) serializable;
        }
        ByteString byteString = (ByteString) serializable;
        String strM3836D = byteString.m3836D();
        if (byteString.mo3845v()) {
            this.f7773d = strM3836D;
        }
        return strM3836D;
    }

    /* JADX INFO: renamed from: O */
    public final C1936p2 m4246O() {
        C1936p2 c1936p2 = this.f7770Y;
        return c1936p2 == null ? C1936p2.f7922s2 : c1936p2;
    }

    /* JADX INFO: renamed from: P */
    public final String m4247P() {
        Serializable serializable = this.f7774e;
        if (serializable instanceof String) {
            return (String) serializable;
        }
        ByteString byteString = (ByteString) serializable;
        String strM3836D = byteString.m3836D();
        if (byteString.mo3845v()) {
            this.f7774e = strM3836D;
        }
        return strM3836D;
    }

    /* JADX INFO: renamed from: Q */
    public final C1961r3 m4248Q() {
        C1961r3 c1961r3 = this.f7771Z;
        return c1961r3 == null ? C1961r3.f8040e : c1961r3;
    }

    /* JADX INFO: renamed from: R */
    public final String m4249R() {
        Serializable serializable = this.f7768V1;
        if (serializable instanceof String) {
            return (String) serializable;
        }
        ByteString byteString = (ByteString) serializable;
        String strM3836D = byteString.m3836D();
        if (byteString.mo3845v()) {
            this.f7768V1 = strM3836D;
        }
        return strM3836D;
    }

    /* JADX INFO: renamed from: S */
    public final boolean m4250S() {
        return (this.f7772c & 32) != 0;
    }

    /* JADX INFO: renamed from: T */
    public final boolean m4251T() {
        return (this.f7772c & 4) != 0;
    }

    /* JADX INFO: renamed from: U */
    public final boolean m4252U() {
        return (this.f7772c & 2) != 0;
    }

    /* JADX INFO: renamed from: V */
    public final boolean m4253V() {
        return (this.f7772c & 8) != 0;
    }

    /* JADX INFO: renamed from: W */
    public final boolean m4254W() {
        return (this.f7772c & 16) != 0;
    }

    @Override // com.google.protobuf.AbstractC1777c, com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: X, reason: merged with bridge method [inline-methods] */
    public final C1876k2 mo3883d() {
        if (this == f7762j2) {
            return new C1876k2();
        }
        C1876k2 c1876k2 = new C1876k2();
        c1876k2.m4189h0(this);
        return c1876k2;
    }

    @Override // com.google.protobuf.InterfaceC1882k8, com.google.protobuf.InterfaceC1906m8
    /* JADX INFO: renamed from: a */
    public final AbstractC1777c mo3881a() {
        return f7762j2;
    }

    @Override // com.google.protobuf.InterfaceC1882k8
    /* JADX INFO: renamed from: b */
    public final boolean mo3882b() {
        byte b9 = this.f7777i2;
        if (b9 == 1) {
            return true;
        }
        if (b9 == 0) {
            return false;
        }
        for (int i11 = 0; i11 < this.f7765L.size(); i11++) {
            if (!((C1802e0) this.f7765L.get(i11)).mo3882b()) {
                this.f7777i2 = (byte) 0;
                return false;
            }
        }
        for (int i12 = 0; i12 < this.f7766M.size(); i12++) {
            if (!((C1886l0) this.f7766M.get(i12)).mo3882b()) {
                this.f7777i2 = (byte) 0;
                return false;
            }
        }
        for (int i13 = 0; i13 < this.f7767Q.size(); i13++) {
            if (!((C1853i3) this.f7767Q.get(i13)).mo3882b()) {
                this.f7777i2 = (byte) 0;
                return false;
            }
        }
        for (int i14 = 0; i14 < this.f7769X.size(); i14++) {
            if (!((C2007v1) this.f7769X.get(i14)).mo3882b()) {
                this.f7777i2 = (byte) 0;
                return false;
            }
        }
        if (!m4251T() || m4246O().mo3882b()) {
            this.f7777i2 = (byte) 1;
            return true;
        }
        this.f7777i2 = (byte) 0;
        return false;
    }

    @Override // com.google.protobuf.AbstractC1777c
    public final boolean equals(Object obj) {
        if (obj != this) {
            if (!(obj instanceof C1888l2)) {
                return super.equals(obj);
            }
            C1888l2 c1888l2 = (C1888l2) obj;
            int i11 = this.f7772c;
            if (((i11 & 1) != 0) == ((c1888l2.f7772c & 1) != 0) && (((i11 & 1) == 0 || m4245N().equals(c1888l2.m4245N())) && m4252U() == c1888l2.m4252U() && ((!m4252U() || m4247P().equals(c1888l2.m4247P())) && this.f7775f.equals(c1888l2.f7775f)))) {
                if (((C1976s6) this.f7778s).equals(c1888l2.f7778s)) {
                    if (((C1976s6) this.f7764H).equals(c1888l2.f7764H) && this.f7765L.equals(c1888l2.f7765L) && this.f7766M.equals(c1888l2.f7766M) && this.f7767Q.equals(c1888l2.f7767Q) && this.f7769X.equals(c1888l2.f7769X) && m4251T() == c1888l2.m4251T() && ((!m4251T() || m4246O().equals(c1888l2.m4246O())) && m4253V() == c1888l2.m4253V() && ((!m4253V() || m4248Q().equals(c1888l2.m4248Q())) && m4254W() == c1888l2.m4254W() && ((!m4254W() || m4249R().equals(c1888l2.m4249R())) && m4250S() == c1888l2.m4250S() && ((!m4250S() || this.f7776h2 == c1888l2.f7776h2) && this.f7740b.equals(c1888l2.f7740b)))))) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    @Override // com.google.protobuf.AbstractC1880k6, com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: f */
    public final void mo3884f(AbstractC1993u abstractC1993u) {
        if ((this.f7772c & 1) != 0) {
            AbstractC1880k6.m4221M(abstractC1993u, 1, this.f7773d);
        }
        if ((this.f7772c & 2) != 0) {
            AbstractC1880k6.m4221M(abstractC1993u, 2, this.f7774e);
        }
        int i11 = 0;
        for (int i12 = 0; i12 < this.f7775f.f7801b.size(); i12++) {
            AbstractC1880k6.m4221M(abstractC1993u, 3, this.f7775f.f7801b.get(i12));
        }
        for (int i13 = 0; i13 < this.f7765L.size(); i13++) {
            abstractC1993u.mo4571B(4, (InterfaceC1870j8) this.f7765L.get(i13));
        }
        for (int i14 = 0; i14 < this.f7766M.size(); i14++) {
            abstractC1993u.mo4571B(5, (InterfaceC1870j8) this.f7766M.get(i14));
        }
        for (int i15 = 0; i15 < this.f7767Q.size(); i15++) {
            abstractC1993u.mo4571B(6, (InterfaceC1870j8) this.f7767Q.get(i15));
        }
        for (int i16 = 0; i16 < this.f7769X.size(); i16++) {
            abstractC1993u.mo4571B(7, (InterfaceC1870j8) this.f7769X.get(i16));
        }
        if ((this.f7772c & 4) != 0) {
            abstractC1993u.mo4571B(8, m4246O());
        }
        if ((this.f7772c & 8) != 0) {
            abstractC1993u.mo4571B(9, m4248Q());
        }
        int i17 = 0;
        while (true) {
            C1976s6 c1976s6 = (C1976s6) this.f7778s;
            if (i17 >= c1976s6.f8082c) {
                break;
            }
            abstractC1993u.mo4595z(10, c1976s6.m4608k(i17));
            i17++;
        }
        while (true) {
            C1976s6 c1976s7 = (C1976s6) this.f7764H;
            if (i11 >= c1976s7.f8082c) {
                break;
            }
            abstractC1993u.mo4595z(11, c1976s7.m4608k(i11));
            i11++;
        }
        if ((this.f7772c & 16) != 0) {
            AbstractC1880k6.m4221M(abstractC1993u, 12, this.f7768V1);
        }
        if ((this.f7772c & 32) != 0) {
            abstractC1993u.mo4595z(14, this.f7776h2);
        }
        this.f7740b.mo3884f(abstractC1993u);
    }

    @Override // com.google.protobuf.AbstractC1777c
    public final int hashCode() {
        int i11 = this.memoizedHashCode;
        if (i11 != 0) {
            return i11;
        }
        int iHashCode = AbstractC2045y3.f8280a.hashCode() + 779;
        if ((this.f7772c & 1) != 0) {
            iHashCode = AbstractC8471a.m17540a(iHashCode, 37, 1, 53) + m4245N().hashCode();
        }
        if (m4252U()) {
            iHashCode = AbstractC8471a.m17540a(iHashCode, 37, 2, 53) + m4247P().hashCode();
        }
        if (this.f7775f.f7801b.size() > 0) {
            iHashCode = AbstractC8471a.m17540a(iHashCode, 37, 3, 53) + this.f7775f.hashCode();
        }
        if (((C1976s6) this.f7778s).size() > 0) {
            iHashCode = AbstractC8471a.m17540a(iHashCode, 37, 10, 53) + ((C1976s6) this.f7778s).hashCode();
        }
        InterfaceC2024w6 interfaceC2024w6 = this.f7764H;
        if (((C1976s6) interfaceC2024w6).f8082c > 0) {
            iHashCode = AbstractC8471a.m17540a(iHashCode, 37, 11, 53) + ((C1976s6) interfaceC2024w6).hashCode();
        }
        if (this.f7765L.size() > 0) {
            iHashCode = AbstractC8471a.m17540a(iHashCode, 37, 4, 53) + this.f7765L.hashCode();
        }
        if (this.f7766M.size() > 0) {
            iHashCode = AbstractC8471a.m17540a(iHashCode, 37, 5, 53) + this.f7766M.hashCode();
        }
        if (this.f7767Q.size() > 0) {
            iHashCode = AbstractC8471a.m17540a(iHashCode, 37, 6, 53) + this.f7767Q.hashCode();
        }
        if (this.f7769X.size() > 0) {
            iHashCode = AbstractC8471a.m17540a(iHashCode, 37, 7, 53) + this.f7769X.hashCode();
        }
        if (m4251T()) {
            iHashCode = AbstractC8471a.m17540a(iHashCode, 37, 8, 53) + m4246O().hashCode();
        }
        if (m4253V()) {
            iHashCode = AbstractC8471a.m17540a(iHashCode, 37, 9, 53) + m4248Q().hashCode();
        }
        if (m4254W()) {
            iHashCode = AbstractC8471a.m17540a(iHashCode, 37, 12, 53) + m4249R().hashCode();
        }
        if (m4250S()) {
            iHashCode = AbstractC8471a.m17540a(iHashCode, 37, 14, 53) + this.f7776h2;
        }
        int iHashCode2 = this.f7740b.hashCode() + (iHashCode * 29);
        this.memoizedHashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.google.protobuf.AbstractC1880k6, com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: k */
    public final int mo3885k() {
        int i11;
        int i12;
        int i13 = this.f7468a;
        if (i13 != -1) {
            return i13;
        }
        int i14 = 0;
        int iM4217F = (this.f7772c & 1) != 0 ? AbstractC1880k6.m4217F(1, this.f7773d) : 0;
        if ((this.f7772c & 2) != 0) {
            iM4217F += AbstractC1880k6.m4217F(2, this.f7774e);
        }
        int iM4218G = 0;
        for (int i15 = 0; i15 < this.f7775f.f7801b.size(); i15++) {
            iM4218G += AbstractC1880k6.m4218G(this.f7775f.f7801b.get(i15));
        }
        int size = this.f7775f.f7801b.size() + iM4217F + iM4218G;
        for (int i16 = 0; i16 < this.f7765L.size(); i16++) {
            size += AbstractC1993u.m4640h(4, (InterfaceC1870j8) this.f7765L.get(i16));
        }
        for (int i17 = 0; i17 < this.f7766M.size(); i17++) {
            size += AbstractC1993u.m4640h(5, (InterfaceC1870j8) this.f7766M.get(i17));
        }
        for (int i18 = 0; i18 < this.f7767Q.size(); i18++) {
            size += AbstractC1993u.m4640h(6, (InterfaceC1870j8) this.f7767Q.get(i18));
        }
        for (int i19 = 0; i19 < this.f7769X.size(); i19++) {
            size += AbstractC1993u.m4640h(7, (InterfaceC1870j8) this.f7769X.get(i19));
        }
        if ((this.f7772c & 4) != 0) {
            size += AbstractC1993u.m4640h(8, m4246O());
        }
        if ((this.f7772c & 8) != 0) {
            size += AbstractC1993u.m4640h(9, m4248Q());
        }
        int i21 = 0;
        int iM4646n = 0;
        while (true) {
            C1976s6 c1976s6 = (C1976s6) this.f7778s;
            i11 = c1976s6.f8082c;
            if (i21 >= i11) {
                break;
            }
            iM4646n += AbstractC1993u.m4646n(c1976s6.m4608k(i21));
            i21++;
        }
        int i22 = size + iM4646n + i11;
        int iM4646n2 = 0;
        while (true) {
            C1976s6 c1976s7 = (C1976s6) this.f7764H;
            i12 = c1976s7.f8082c;
            if (i14 >= i12) {
                break;
            }
            iM4646n2 += AbstractC1993u.m4646n(c1976s7.m4608k(i14));
            i14++;
        }
        int iM4637e = i22 + iM4646n2 + i12;
        if ((this.f7772c & 16) != 0) {
            iM4637e += AbstractC1880k6.m4217F(12, this.f7768V1);
        }
        if ((this.f7772c & 32) != 0) {
            iM4637e += AbstractC1993u.m4637e(14, this.f7776h2);
        }
        int iMo3885k = this.f7740b.mo3885k() + iM4637e;
        this.f7468a = iMo3885k;
        return iMo3885k;
    }

    @Override // com.google.protobuf.AbstractC1777c, com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: q */
    public final InterfaceC1858i8 mo3886q() {
        return f7762j2.mo3883d();
    }

    @Override // com.google.protobuf.AbstractC1880k6, com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: v */
    public final InterfaceC2026w8 mo3887v() {
        return f7763k2;
    }

    @Override // com.google.protobuf.InterfaceC1882k8, com.google.protobuf.InterfaceC1906m8
    /* JADX INFO: renamed from: a */
    public final InterfaceC1870j8 mo3881a() {
        return f7762j2;
    }
}
