package com.google.protobuf;

import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import java.io.Serializable;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: com.google.protobuf.v1 */
/* JADX INFO: loaded from: classes.dex */
public final class C2007v1 extends AbstractC1880k6 {

    /* JADX INFO: renamed from: h2 */
    public static final C2007v1 f8142h2;

    /* JADX INFO: renamed from: i2 */
    public static final C1959r1 f8143i2;

    /* JADX INFO: renamed from: H */
    public volatile Serializable f8144H;

    /* JADX INFO: renamed from: L */
    public volatile Serializable f8145L;

    /* JADX INFO: renamed from: M */
    public volatile Serializable f8146M;

    /* JADX INFO: renamed from: Q */
    public int f8147Q;

    /* JADX INFO: renamed from: V1 */
    public byte f8148V1;

    /* JADX INFO: renamed from: X */
    public volatile Serializable f8149X;

    /* JADX INFO: renamed from: Y */
    public C1852i2 f8150Y;

    /* JADX INFO: renamed from: Z */
    public boolean f8151Z;

    /* JADX INFO: renamed from: c */
    public int f8152c;

    /* JADX INFO: renamed from: d */
    public volatile Serializable f8153d;

    /* JADX INFO: renamed from: e */
    public int f8154e;

    /* JADX INFO: renamed from: f */
    public int f8155f;

    /* JADX INFO: renamed from: s */
    public int f8156s;

    static {
        AbstractC1823f9.m4037a(EnumC1811e9.PUBLIC, C2007v1.class.getName());
        C2007v1 c2007v1 = new C2007v1();
        c2007v1.f8153d = "";
        c2007v1.f8154e = 0;
        c2007v1.f8155f = 1;
        c2007v1.f8156s = 1;
        c2007v1.f8144H = "";
        c2007v1.f8145L = "";
        c2007v1.f8146M = "";
        c2007v1.f8147Q = 0;
        c2007v1.f8149X = "";
        c2007v1.f8151Z = false;
        c2007v1.f8148V1 = (byte) -1;
        c2007v1.f8153d = "";
        c2007v1.f8155f = 1;
        c2007v1.f8156s = 1;
        c2007v1.f8144H = "";
        c2007v1.f8145L = "";
        c2007v1.f8146M = "";
        c2007v1.f8149X = "";
        f8142h2 = c2007v1;
        f8143i2 = new C1959r1();
    }

    @Override // com.google.protobuf.AbstractC1777c
    /* JADX INFO: renamed from: A */
    public final AbstractC1752a mo3886q() {
        return f8142h2.mo3883d();
    }

    @Override // com.google.protobuf.AbstractC1777c
    /* JADX INFO: renamed from: B */
    public final AbstractC1752a mo3850B(InterfaceC1765b interfaceC1765b) {
        C1971s1 c1971s1 = new C1971s1(interfaceC1765b);
        c1971s1.f8063f = "";
        c1971s1.f8054H = 1;
        c1971s1.f8055L = 1;
        c1971s1.f8056M = "";
        c1971s1.f8057Q = "";
        c1971s1.f8059X = "";
        c1971s1.f8061Z = "";
        return c1971s1;
    }

    @Override // com.google.protobuf.AbstractC1880k6
    /* JADX INFO: renamed from: J */
    public final C1856i6 mo3851J() {
        C1856i6 c1856i6 = AbstractC2045y3.f8302n;
        c1856i6.mo4132c(C2007v1.class, C1971s1.class);
        return c1856i6;
    }

    /* JADX INFO: renamed from: N */
    public final String m4680N() {
        Serializable serializable = this.f8146M;
        if (serializable instanceof String) {
            return (String) serializable;
        }
        ByteString byteString = (ByteString) serializable;
        String strM3836D = byteString.m3836D();
        if (byteString.mo3845v()) {
            this.f8146M = strM3836D;
        }
        return strM3836D;
    }

    /* JADX INFO: renamed from: O */
    public final String m4681O() {
        Serializable serializable = this.f8145L;
        if (serializable instanceof String) {
            return (String) serializable;
        }
        ByteString byteString = (ByteString) serializable;
        String strM3836D = byteString.m3836D();
        if (byteString.mo3845v()) {
            this.f8145L = strM3836D;
        }
        return strM3836D;
    }

    /* JADX INFO: renamed from: P */
    public final String m4682P() {
        Serializable serializable = this.f8149X;
        if (serializable instanceof String) {
            return (String) serializable;
        }
        ByteString byteString = (ByteString) serializable;
        String strM3836D = byteString.m3836D();
        if (byteString.mo3845v()) {
            this.f8149X = strM3836D;
        }
        return strM3836D;
    }

    /* JADX INFO: renamed from: Q */
    public final String m4683Q() {
        Serializable serializable = this.f8153d;
        if (serializable instanceof String) {
            return (String) serializable;
        }
        ByteString byteString = (ByteString) serializable;
        String strM3836D = byteString.m3836D();
        if (byteString.mo3845v()) {
            this.f8153d = strM3836D;
        }
        return strM3836D;
    }

    /* JADX INFO: renamed from: R */
    public final C1852i2 m4684R() {
        C1852i2 c1852i2 = this.f8150Y;
        return c1852i2 == null ? C1852i2.f7627l2 : c1852i2;
    }

    /* JADX INFO: renamed from: S */
    public final String m4685S() {
        Serializable serializable = this.f8144H;
        if (serializable instanceof String) {
            return (String) serializable;
        }
        ByteString byteString = (ByteString) serializable;
        String strM3836D = byteString.m3836D();
        if (byteString.mo3845v()) {
            this.f8144H = strM3836D;
        }
        return strM3836D;
    }

    /* JADX INFO: renamed from: T */
    public final boolean m4686T() {
        return (this.f8152c & 64) != 0;
    }

    /* JADX INFO: renamed from: U */
    public final boolean m4687U() {
        return (this.f8152c & 32) != 0;
    }

    /* JADX INFO: renamed from: V */
    public final boolean m4688V() {
        return (this.f8152c & 256) != 0;
    }

    /* JADX INFO: renamed from: W */
    public final boolean m4689W() {
        return (this.f8152c & 4) != 0;
    }

    /* JADX INFO: renamed from: X */
    public final boolean m4690X() {
        return (this.f8152c & 2) != 0;
    }

    /* JADX INFO: renamed from: Y */
    public final boolean m4691Y() {
        return (this.f8152c & 128) != 0;
    }

    /* JADX INFO: renamed from: Z */
    public final boolean m4692Z() {
        return (this.f8152c & 512) != 0;
    }

    @Override // com.google.protobuf.InterfaceC1882k8, com.google.protobuf.InterfaceC1906m8
    /* JADX INFO: renamed from: a */
    public final AbstractC1777c mo3881a() {
        return f8142h2;
    }

    /* JADX INFO: renamed from: a0 */
    public final boolean m4693a0() {
        return (this.f8152c & SpenSettingSelectionInfo.FIND_TYPE_FORMULA) != 0;
    }

    @Override // com.google.protobuf.InterfaceC1882k8
    /* JADX INFO: renamed from: b */
    public final boolean mo3882b() {
        byte b9 = this.f8148V1;
        if (b9 == 1) {
            return true;
        }
        if (b9 == 0) {
            return false;
        }
        if (!m4692Z() || m4684R().mo3882b()) {
            this.f8148V1 = (byte) 1;
            return true;
        }
        this.f8148V1 = (byte) 0;
        return false;
    }

    /* JADX INFO: renamed from: b0 */
    public final boolean m4694b0() {
        return (this.f8152c & 8) != 0;
    }

    /* JADX INFO: renamed from: c0 */
    public final boolean m4695c0() {
        return (this.f8152c & 16) != 0;
    }

    @Override // com.google.protobuf.AbstractC1777c, com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: d0, reason: merged with bridge method [inline-methods] */
    public final C1971s1 mo3883d() {
        if (this == f8142h2) {
            return new C1971s1();
        }
        C1971s1 c1971s1 = new C1971s1();
        c1971s1.m4597d0(this);
        return c1971s1;
    }

    @Override // com.google.protobuf.AbstractC1777c
    public final boolean equals(Object obj) {
        if (obj != this) {
            if (!(obj instanceof C2007v1)) {
                return super.equals(obj);
            }
            C2007v1 c2007v1 = (C2007v1) obj;
            int i11 = this.f8152c;
            if (((i11 & 1) != 0) != ((c2007v1.f8152c & 1) != 0) || (((i11 & 1) != 0 && !m4683Q().equals(c2007v1.m4683Q())) || m4690X() != c2007v1.m4690X() || ((m4690X() && this.f8154e != c2007v1.f8154e) || m4689W() != c2007v1.m4689W() || ((m4689W() && this.f8155f != c2007v1.f8155f) || m4694b0() != c2007v1.m4694b0() || ((m4694b0() && this.f8156s != c2007v1.f8156s) || m4695c0() != c2007v1.m4695c0() || ((m4695c0() && !m4685S().equals(c2007v1.m4685S())) || m4687U() != c2007v1.m4687U() || ((m4687U() && !m4681O().equals(c2007v1.m4681O())) || m4686T() != c2007v1.m4686T() || ((m4686T() && !m4680N().equals(c2007v1.m4680N())) || m4691Y() != c2007v1.m4691Y() || ((m4691Y() && this.f8147Q != c2007v1.f8147Q) || m4688V() != c2007v1.m4688V() || ((m4688V() && !m4682P().equals(c2007v1.m4682P())) || m4692Z() != c2007v1.m4692Z() || ((m4692Z() && !m4684R().equals(c2007v1.m4684R())) || m4693a0() != c2007v1.m4693a0() || ((m4693a0() && this.f8151Z != c2007v1.f8151Z) || !this.f7740b.equals(c2007v1.f7740b))))))))))))) {
                return false;
            }
        }
        return true;
    }

    @Override // com.google.protobuf.AbstractC1880k6, com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: f */
    public final void mo3884f(AbstractC1993u abstractC1993u) {
        if ((this.f8152c & 1) != 0) {
            AbstractC1880k6.m4221M(abstractC1993u, 1, this.f8153d);
        }
        if ((this.f8152c & 32) != 0) {
            AbstractC1880k6.m4221M(abstractC1993u, 2, this.f8145L);
        }
        if ((this.f8152c & 2) != 0) {
            abstractC1993u.mo4595z(3, this.f8154e);
        }
        if ((this.f8152c & 4) != 0) {
            abstractC1993u.mo4595z(4, this.f8155f);
        }
        if ((this.f8152c & 8) != 0) {
            abstractC1993u.mo4595z(5, this.f8156s);
        }
        if ((this.f8152c & 16) != 0) {
            AbstractC1880k6.m4221M(abstractC1993u, 6, this.f8144H);
        }
        if ((this.f8152c & 64) != 0) {
            AbstractC1880k6.m4221M(abstractC1993u, 7, this.f8146M);
        }
        if ((this.f8152c & 512) != 0) {
            abstractC1993u.mo4571B(8, m4684R());
        }
        if ((this.f8152c & 128) != 0) {
            abstractC1993u.mo4595z(9, this.f8147Q);
        }
        if ((this.f8152c & 256) != 0) {
            AbstractC1880k6.m4221M(abstractC1993u, 10, this.f8149X);
        }
        if ((this.f8152c & SpenSettingSelectionInfo.FIND_TYPE_FORMULA) != 0) {
            abstractC1993u.mo4587r(17, this.f8151Z);
        }
        this.f7740b.mo3884f(abstractC1993u);
    }

    @Override // com.google.protobuf.AbstractC1777c
    public final int hashCode() {
        int i11 = this.memoizedHashCode;
        if (i11 != 0) {
            return i11;
        }
        int iHashCode = AbstractC2045y3.f8301m.hashCode() + 779;
        if ((this.f8152c & 1) != 0) {
            iHashCode = AbstractC8471a.m17540a(iHashCode, 37, 1, 53) + m4683Q().hashCode();
        }
        if (m4690X()) {
            iHashCode = AbstractC8471a.m17540a(iHashCode, 37, 3, 53) + this.f8154e;
        }
        if (m4689W()) {
            iHashCode = AbstractC8471a.m17540a(iHashCode, 37, 4, 53) + this.f8155f;
        }
        if (m4694b0()) {
            iHashCode = AbstractC8471a.m17540a(iHashCode, 37, 5, 53) + this.f8156s;
        }
        if (m4695c0()) {
            iHashCode = AbstractC8471a.m17540a(iHashCode, 37, 6, 53) + m4685S().hashCode();
        }
        if (m4687U()) {
            iHashCode = AbstractC8471a.m17540a(iHashCode, 37, 2, 53) + m4681O().hashCode();
        }
        if (m4686T()) {
            iHashCode = AbstractC8471a.m17540a(iHashCode, 37, 7, 53) + m4680N().hashCode();
        }
        if (m4691Y()) {
            iHashCode = AbstractC8471a.m17540a(iHashCode, 37, 9, 53) + this.f8147Q;
        }
        if (m4688V()) {
            iHashCode = AbstractC8471a.m17540a(iHashCode, 37, 10, 53) + m4682P().hashCode();
        }
        if (m4692Z()) {
            iHashCode = AbstractC8471a.m17540a(iHashCode, 37, 8, 53) + m4684R().hashCode();
        }
        if (m4693a0()) {
            iHashCode = AbstractC8471a.m17540a(iHashCode, 37, 17, 53) + AbstractC2048y6.m4761b(this.f8151Z);
        }
        int iHashCode2 = this.f7740b.hashCode() + (iHashCode * 29);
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
        int iM4217F = (this.f8152c & 1) != 0 ? AbstractC1880k6.m4217F(1, this.f8153d) : 0;
        if ((this.f8152c & 32) != 0) {
            iM4217F += AbstractC1880k6.m4217F(2, this.f8145L);
        }
        if ((this.f8152c & 2) != 0) {
            iM4217F += AbstractC1993u.m4638f(3, this.f8154e);
        }
        if ((this.f8152c & 4) != 0) {
            iM4217F += AbstractC1993u.m4637e(4, this.f8155f);
        }
        if ((this.f8152c & 8) != 0) {
            iM4217F += AbstractC1993u.m4637e(5, this.f8156s);
        }
        if ((this.f8152c & 16) != 0) {
            iM4217F += AbstractC1880k6.m4217F(6, this.f8144H);
        }
        if ((this.f8152c & 64) != 0) {
            iM4217F += AbstractC1880k6.m4217F(7, this.f8146M);
        }
        if ((this.f8152c & 512) != 0) {
            iM4217F += AbstractC1993u.m4640h(8, m4684R());
        }
        if ((this.f8152c & 128) != 0) {
            iM4217F += AbstractC1993u.m4638f(9, this.f8147Q);
        }
        if ((this.f8152c & 256) != 0) {
            iM4217F += AbstractC1880k6.m4217F(10, this.f8149X);
        }
        if ((this.f8152c & SpenSettingSelectionInfo.FIND_TYPE_FORMULA) != 0) {
            iM4217F += AbstractC1993u.m4635c(17);
        }
        int iMo3885k = this.f7740b.mo3885k() + iM4217F;
        this.f7468a = iMo3885k;
        return iMo3885k;
    }

    @Override // com.google.protobuf.AbstractC1777c, com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: q */
    public final InterfaceC1858i8 mo3886q() {
        return f8142h2.mo3883d();
    }

    @Override // com.google.protobuf.AbstractC1880k6, com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: v */
    public final InterfaceC2026w8 mo3887v() {
        return f8143i2;
    }

    @Override // com.google.protobuf.InterfaceC1882k8, com.google.protobuf.InterfaceC1906m8
    /* JADX INFO: renamed from: a */
    public final InterfaceC1870j8 mo3881a() {
        return f8142h2;
    }
}
