package com.google.protobuf;

import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import java.io.Serializable;
import java.util.Collections;
import java.util.List;
import net.zetetic.database.sqlcipher.SQLiteDatabase;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: com.google.protobuf.p2 */
/* JADX INFO: loaded from: classes.dex */
public final class C1936p2 extends AbstractC2047y5 {

    /* JADX INFO: renamed from: s2 */
    public static final C1936p2 f7922s2;

    /* JADX INFO: renamed from: t2 */
    public static final C1900m2 f7923t2;

    /* JADX INFO: renamed from: H */
    public boolean f7924H;

    /* JADX INFO: renamed from: L */
    public boolean f7925L;

    /* JADX INFO: renamed from: M */
    public int f7926M;

    /* JADX INFO: renamed from: Q */
    public volatile Serializable f7927Q;

    /* JADX INFO: renamed from: V1 */
    public boolean f7928V1;

    /* JADX INFO: renamed from: X */
    public boolean f7929X;

    /* JADX INFO: renamed from: Y */
    public boolean f7930Y;

    /* JADX INFO: renamed from: Z */
    public boolean f7931Z;

    /* JADX INFO: renamed from: d */
    public int f7932d;

    /* JADX INFO: renamed from: e */
    public volatile Serializable f7933e;

    /* JADX INFO: renamed from: f */
    public volatile Serializable f7934f;

    /* JADX INFO: renamed from: h2 */
    public boolean f7935h2;

    /* JADX INFO: renamed from: i2 */
    public volatile Serializable f7936i2;

    /* JADX INFO: renamed from: j2 */
    public volatile Serializable f7937j2;

    /* JADX INFO: renamed from: k2 */
    public volatile Serializable f7938k2;

    /* JADX INFO: renamed from: l2 */
    public volatile Serializable f7939l2;

    /* JADX INFO: renamed from: m2 */
    public volatile Serializable f7940m2;

    /* JADX INFO: renamed from: n2 */
    public volatile Serializable f7941n2;

    /* JADX INFO: renamed from: o2 */
    public volatile Serializable f7942o2;

    /* JADX INFO: renamed from: p2 */
    public C1875k1 f7943p2;

    /* JADX INFO: renamed from: q2 */
    public List f7944q2;

    /* JADX INFO: renamed from: r2 */
    public byte f7945r2;

    /* JADX INFO: renamed from: s */
    public boolean f7946s;

    static {
        AbstractC1823f9.m4037a(EnumC1811e9.PUBLIC, C1936p2.class.getName());
        C1936p2 c1936p2 = new C1936p2();
        c1936p2.f7933e = "";
        c1936p2.f7934f = "";
        c1936p2.f7946s = false;
        c1936p2.f7924H = false;
        c1936p2.f7925L = false;
        c1936p2.f7926M = 1;
        c1936p2.f7927Q = "";
        c1936p2.f7929X = false;
        c1936p2.f7930Y = false;
        c1936p2.f7931Z = false;
        c1936p2.f7928V1 = false;
        c1936p2.f7935h2 = true;
        c1936p2.f7936i2 = "";
        c1936p2.f7937j2 = "";
        c1936p2.f7938k2 = "";
        c1936p2.f7939l2 = "";
        c1936p2.f7940m2 = "";
        c1936p2.f7941n2 = "";
        c1936p2.f7942o2 = "";
        c1936p2.f7945r2 = (byte) -1;
        c1936p2.f7933e = "";
        c1936p2.f7934f = "";
        c1936p2.f7926M = 1;
        c1936p2.f7927Q = "";
        c1936p2.f7935h2 = true;
        c1936p2.f7936i2 = "";
        c1936p2.f7937j2 = "";
        c1936p2.f7938k2 = "";
        c1936p2.f7939l2 = "";
        c1936p2.f7940m2 = "";
        c1936p2.f7941n2 = "";
        c1936p2.f7942o2 = "";
        c1936p2.f7944q2 = Collections.EMPTY_LIST;
        f7922s2 = c1936p2;
        f7923t2 = new C1900m2();
    }

    @Override // com.google.protobuf.AbstractC1777c
    /* JADX INFO: renamed from: A */
    public final AbstractC1752a mo3886q() {
        return f7922s2.mo3883d();
    }

    @Override // com.google.protobuf.AbstractC1777c
    /* JADX INFO: renamed from: B */
    public final AbstractC1752a mo3850B(InterfaceC1765b interfaceC1765b) {
        C1912n2 c1912n2 = new C1912n2(interfaceC1765b);
        c1912n2.f7856s = "";
        c1912n2.f7836H = "";
        c1912n2.f7841X = 1;
        c1912n2.f7842Y = "";
        c1912n2.f7847j2 = true;
        c1912n2.f7848k2 = "";
        c1912n2.f7849l2 = "";
        c1912n2.f7850m2 = "";
        c1912n2.f7851n2 = "";
        c1912n2.f7852o2 = "";
        c1912n2.f7853p2 = "";
        c1912n2.f7854q2 = "";
        c1912n2.f7858t2 = Collections.EMPTY_LIST;
        return c1912n2;
    }

    @Override // com.google.protobuf.AbstractC1880k6
    /* JADX INFO: renamed from: J */
    public final C1856i6 mo3851J() {
        C1856i6 c1856i6 = AbstractC2045y3.f8255B;
        c1856i6.mo4132c(C1936p2.class, C1912n2.class);
        return c1856i6;
    }

    /* JADX INFO: renamed from: P */
    public final String m4420P() {
        Serializable serializable = this.f7937j2;
        if (serializable instanceof String) {
            return (String) serializable;
        }
        ByteString byteString = (ByteString) serializable;
        String strM3836D = byteString.m3836D();
        if (byteString.mo3845v()) {
            this.f7937j2 = strM3836D;
        }
        return strM3836D;
    }

    /* JADX INFO: renamed from: Q */
    public final C1875k1 m4421Q() {
        C1875k1 c1875k1 = this.f7943p2;
        return c1875k1 == null ? C1875k1.f7694X : c1875k1;
    }

    /* JADX INFO: renamed from: R */
    public final String m4422R() {
        Serializable serializable = this.f7927Q;
        if (serializable instanceof String) {
            return (String) serializable;
        }
        ByteString byteString = (ByteString) serializable;
        String strM3836D = byteString.m3836D();
        if (byteString.mo3845v()) {
            this.f7927Q = strM3836D;
        }
        return strM3836D;
    }

    /* JADX INFO: renamed from: S */
    public final String m4423S() {
        Serializable serializable = this.f7934f;
        if (serializable instanceof String) {
            return (String) serializable;
        }
        ByteString byteString = (ByteString) serializable;
        String strM3836D = byteString.m3836D();
        if (byteString.mo3845v()) {
            this.f7934f = strM3836D;
        }
        return strM3836D;
    }

    /* JADX INFO: renamed from: T */
    public final String m4424T() {
        Serializable serializable = this.f7933e;
        if (serializable instanceof String) {
            return (String) serializable;
        }
        ByteString byteString = (ByteString) serializable;
        String strM3836D = byteString.m3836D();
        if (byteString.mo3845v()) {
            this.f7933e = strM3836D;
        }
        return strM3836D;
    }

    /* JADX INFO: renamed from: U */
    public final String m4425U() {
        Serializable serializable = this.f7936i2;
        if (serializable instanceof String) {
            return (String) serializable;
        }
        ByteString byteString = (ByteString) serializable;
        String strM3836D = byteString.m3836D();
        if (byteString.mo3845v()) {
            this.f7936i2 = strM3836D;
        }
        return strM3836D;
    }

    /* JADX INFO: renamed from: V */
    public final String m4426V() {
        Serializable serializable = this.f7939l2;
        if (serializable instanceof String) {
            return (String) serializable;
        }
        ByteString byteString = (ByteString) serializable;
        String strM3836D = byteString.m3836D();
        if (byteString.mo3845v()) {
            this.f7939l2 = strM3836D;
        }
        return strM3836D;
    }

    /* JADX INFO: renamed from: W */
    public final String m4427W() {
        Serializable serializable = this.f7941n2;
        if (serializable instanceof String) {
            return (String) serializable;
        }
        ByteString byteString = (ByteString) serializable;
        String strM3836D = byteString.m3836D();
        if (byteString.mo3845v()) {
            this.f7941n2 = strM3836D;
        }
        return strM3836D;
    }

    /* JADX INFO: renamed from: X */
    public final String m4428X() {
        Serializable serializable = this.f7940m2;
        if (serializable instanceof String) {
            return (String) serializable;
        }
        ByteString byteString = (ByteString) serializable;
        String strM3836D = byteString.m3836D();
        if (byteString.mo3845v()) {
            this.f7940m2 = strM3836D;
        }
        return strM3836D;
    }

    /* JADX INFO: renamed from: Y */
    public final String m4429Y() {
        Serializable serializable = this.f7942o2;
        if (serializable instanceof String) {
            return (String) serializable;
        }
        ByteString byteString = (ByteString) serializable;
        String strM3836D = byteString.m3836D();
        if (byteString.mo3845v()) {
            this.f7942o2 = strM3836D;
        }
        return strM3836D;
    }

    /* JADX INFO: renamed from: Z */
    public final String m4430Z() {
        Serializable serializable = this.f7938k2;
        if (serializable instanceof String) {
            return (String) serializable;
        }
        ByteString byteString = (ByteString) serializable;
        String strM3836D = byteString.m3836D();
        if (byteString.mo3845v()) {
            this.f7938k2 = strM3836D;
        }
        return strM3836D;
    }

    @Override // com.google.protobuf.InterfaceC1882k8, com.google.protobuf.InterfaceC1906m8
    /* JADX INFO: renamed from: a */
    public final AbstractC1777c mo3881a() {
        return f7922s2;
    }

    /* JADX INFO: renamed from: a0 */
    public final boolean m4431a0() {
        return (this.f7932d & SpenSettingSelectionInfo.FIND_TYPE_TABLE) != 0;
    }

    @Override // com.google.protobuf.AbstractC2047y5, com.google.protobuf.InterfaceC1882k8
    /* JADX INFO: renamed from: b */
    public final boolean mo3882b() {
        byte b9 = this.f7945r2;
        if (b9 == 1) {
            return true;
        }
        if (b9 == 0) {
            return false;
        }
        if (m4435e0() && !m4421Q().mo3882b()) {
            this.f7945r2 = (byte) 0;
            return false;
        }
        for (int i11 = 0; i11 < this.f7944q2.size(); i11++) {
            if (!((C2033x3) this.f7944q2.get(i11)).mo3882b()) {
                this.f7945r2 = (byte) 0;
                return false;
            }
        }
        if (this.f8317c.m4347m()) {
            this.f7945r2 = (byte) 1;
            return true;
        }
        this.f7945r2 = (byte) 0;
        return false;
    }

    /* JADX INFO: renamed from: b0 */
    public final boolean m4432b0() {
        return (this.f7932d & 128) != 0;
    }

    /* JADX INFO: renamed from: c0 */
    public final boolean m4433c0() {
        return (this.f7932d & SpenSettingSelectionInfo.FIND_TYPE_PAINTING) != 0;
    }

    /* JADX INFO: renamed from: d0 */
    public final boolean m4434d0() {
        return (this.f7932d & SpenSettingSelectionInfo.FIND_TYPE_FORMULA) != 0;
    }

    /* JADX INFO: renamed from: e0 */
    public final boolean m4435e0() {
        return (this.f7932d & SpenSettingSelectionInfo.FIND_TYPE_PLOT) != 0;
    }

    @Override // com.google.protobuf.AbstractC1777c
    public final boolean equals(Object obj) {
        if (obj != this) {
            if (!(obj instanceof C1936p2)) {
                return super.equals(obj);
            }
            C1936p2 c1936p2 = (C1936p2) obj;
            int i11 = this.f7932d;
            if (((i11 & 1) != 0) != ((c1936p2.f7932d & 1) != 0) || (((i11 & 1) != 0 && !m4424T().equals(c1936p2.m4424T())) || m4440j0() != c1936p2.m4440j0() || ((m4440j0() && !m4423S().equals(c1936p2.m4423S())) || m4439i0() != c1936p2.m4439i0() || ((m4439i0() && this.f7946s != c1936p2.f7946s) || m4437g0() != c1936p2.m4437g0() || ((m4437g0() && this.f7924H != c1936p2.f7924H) || m4441k0() != c1936p2.m4441k0() || ((m4441k0() && this.f7925L != c1936p2.f7925L) || m4443m0() != c1936p2.m4443m0() || ((m4443m0() && this.f7926M != c1936p2.f7926M) || m4436f0() != c1936p2.m4436f0() || ((m4436f0() && !m4422R().equals(c1936p2.m4422R())) || m4432b0() != c1936p2.m4432b0() || ((m4432b0() && this.f7929X != c1936p2.f7929X) || m4438h0() != c1936p2.m4438h0() || ((m4438h0() && this.f7930Y != c1936p2.f7930Y) || m4447q0() != c1936p2.m4447q0() || ((m4447q0() && this.f7931Z != c1936p2.f7931Z) || m4434d0() != c1936p2.m4434d0() || ((m4434d0() && this.f7928V1 != c1936p2.f7928V1) || m4431a0() != c1936p2.m4431a0() || ((m4431a0() && this.f7935h2 != c1936p2.f7935h2) || m4442l0() != c1936p2.m4442l0() || ((m4442l0() && !m4425U().equals(c1936p2.m4425U())) || m4433c0() != c1936p2.m4433c0() || ((m4433c0() && !m4420P().equals(c1936p2.m4420P())) || m4449s0() != c1936p2.m4449s0() || ((m4449s0() && !m4430Z().equals(c1936p2.m4430Z())) || m4444n0() != c1936p2.m4444n0() || ((m4444n0() && !m4426V().equals(c1936p2.m4426V())) || m4446p0() != c1936p2.m4446p0() || ((m4446p0() && !m4428X().equals(c1936p2.m4428X())) || m4445o0() != c1936p2.m4445o0() || ((m4445o0() && !m4427W().equals(c1936p2.m4427W())) || m4448r0() != c1936p2.m4448r0() || ((m4448r0() && !m4429Y().equals(c1936p2.m4429Y())) || m4435e0() != c1936p2.m4435e0() || ((m4435e0() && !m4421Q().equals(c1936p2.m4421Q())) || !this.f7944q2.equals(c1936p2.f7944q2) || !this.f7740b.equals(c1936p2.f7740b) || !this.f8317c.m4342g().equals(c1936p2.f8317c.m4342g())))))))))))))))))))))) {
                return false;
            }
        }
        return true;
    }

    @Override // com.google.protobuf.AbstractC1880k6, com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: f */
    public final void mo3884f(AbstractC1993u abstractC1993u) {
        InterfaceC2011v5 interfaceC2011v5M4759O = m4759O();
        if ((this.f7932d & 1) != 0) {
            AbstractC1880k6.m4221M(abstractC1993u, 1, this.f7933e);
        }
        if ((this.f7932d & 2) != 0) {
            AbstractC1880k6.m4221M(abstractC1993u, 8, this.f7934f);
        }
        if ((this.f7932d & 32) != 0) {
            abstractC1993u.mo4595z(9, this.f7926M);
        }
        if ((this.f7932d & 4) != 0) {
            abstractC1993u.mo4587r(10, this.f7946s);
        }
        if ((this.f7932d & 64) != 0) {
            AbstractC1880k6.m4221M(abstractC1993u, 11, this.f7927Q);
        }
        if ((this.f7932d & 128) != 0) {
            abstractC1993u.mo4587r(16, this.f7929X);
        }
        if ((this.f7932d & 256) != 0) {
            abstractC1993u.mo4587r(17, this.f7930Y);
        }
        if ((this.f7932d & 512) != 0) {
            abstractC1993u.mo4587r(18, this.f7931Z);
        }
        if ((this.f7932d & 8) != 0) {
            abstractC1993u.mo4587r(20, this.f7924H);
        }
        if ((this.f7932d & SpenSettingSelectionInfo.FIND_TYPE_FORMULA) != 0) {
            abstractC1993u.mo4587r(23, this.f7928V1);
        }
        if ((this.f7932d & 16) != 0) {
            abstractC1993u.mo4587r(27, this.f7925L);
        }
        if ((this.f7932d & SpenSettingSelectionInfo.FIND_TYPE_TABLE) != 0) {
            abstractC1993u.mo4587r(31, this.f7935h2);
        }
        if ((this.f7932d & SpenSettingSelectionInfo.FIND_TYPE_WEB) != 0) {
            AbstractC1880k6.m4221M(abstractC1993u, 36, this.f7936i2);
        }
        if ((this.f7932d & SpenSettingSelectionInfo.FIND_TYPE_PAINTING) != 0) {
            AbstractC1880k6.m4221M(abstractC1993u, 37, this.f7937j2);
        }
        if ((this.f7932d & 16384) != 0) {
            AbstractC1880k6.m4221M(abstractC1993u, 39, this.f7938k2);
        }
        if ((this.f7932d & SpenSettingSelectionInfo.FIND_TYPE_VIDEO) != 0) {
            AbstractC1880k6.m4221M(abstractC1993u, 40, this.f7939l2);
        }
        if ((this.f7932d & SpenSettingSelectionInfo.FIND_TYPE_LINK) != 0) {
            AbstractC1880k6.m4221M(abstractC1993u, 41, this.f7940m2);
        }
        if ((this.f7932d & SpenSettingSelectionInfo.FIND_TYPE_STROKE_BRUSH) != 0) {
            AbstractC1880k6.m4221M(abstractC1993u, 44, this.f7941n2);
        }
        if ((this.f7932d & SpenSettingSelectionInfo.FIND_TYPE_UNKNOWN) != 0) {
            AbstractC1880k6.m4221M(abstractC1993u, 45, this.f7942o2);
        }
        if ((this.f7932d & SpenSettingSelectionInfo.FIND_TYPE_PLOT) != 0) {
            abstractC1993u.mo4571B(50, m4421Q());
        }
        for (int i11 = 0; i11 < this.f7944q2.size(); i11++) {
            abstractC1993u.mo4571B(999, (InterfaceC1870j8) this.f7944q2.get(i11));
        }
        interfaceC2011v5M4759O.mo4711a(SQLiteDatabase.ENABLE_WRITE_AHEAD_LOGGING, abstractC1993u);
        this.f7740b.mo3884f(abstractC1993u);
    }

    /* JADX INFO: renamed from: f0 */
    public final boolean m4436f0() {
        return (this.f7932d & 64) != 0;
    }

    /* JADX INFO: renamed from: g0 */
    public final boolean m4437g0() {
        return (this.f7932d & 8) != 0;
    }

    /* JADX INFO: renamed from: h0 */
    public final boolean m4438h0() {
        return (this.f7932d & 256) != 0;
    }

    @Override // com.google.protobuf.AbstractC1777c
    public final int hashCode() {
        int i11 = this.memoizedHashCode;
        if (i11 != 0) {
            return i11;
        }
        int iHashCode = AbstractC2045y3.f8254A.hashCode() + 779;
        if ((this.f7932d & 1) != 0) {
            iHashCode = AbstractC8471a.m17540a(iHashCode, 37, 1, 53) + m4424T().hashCode();
        }
        if (m4440j0()) {
            iHashCode = AbstractC8471a.m17540a(iHashCode, 37, 8, 53) + m4423S().hashCode();
        }
        if (m4439i0()) {
            iHashCode = AbstractC8471a.m17540a(iHashCode, 37, 10, 53) + AbstractC2048y6.m4761b(this.f7946s);
        }
        if (m4437g0()) {
            iHashCode = AbstractC8471a.m17540a(iHashCode, 37, 20, 53) + AbstractC2048y6.m4761b(this.f7924H);
        }
        if (m4441k0()) {
            iHashCode = AbstractC8471a.m17540a(iHashCode, 37, 27, 53) + AbstractC2048y6.m4761b(this.f7925L);
        }
        if (m4443m0()) {
            iHashCode = AbstractC8471a.m17540a(iHashCode, 37, 9, 53) + this.f7926M;
        }
        if (m4436f0()) {
            iHashCode = AbstractC8471a.m17540a(iHashCode, 37, 11, 53) + m4422R().hashCode();
        }
        if (m4432b0()) {
            iHashCode = AbstractC8471a.m17540a(iHashCode, 37, 16, 53) + AbstractC2048y6.m4761b(this.f7929X);
        }
        if (m4438h0()) {
            iHashCode = AbstractC8471a.m17540a(iHashCode, 37, 17, 53) + AbstractC2048y6.m4761b(this.f7930Y);
        }
        if (m4447q0()) {
            iHashCode = AbstractC8471a.m17540a(iHashCode, 37, 18, 53) + AbstractC2048y6.m4761b(this.f7931Z);
        }
        if (m4434d0()) {
            iHashCode = AbstractC8471a.m17540a(iHashCode, 37, 23, 53) + AbstractC2048y6.m4761b(this.f7928V1);
        }
        if (m4431a0()) {
            iHashCode = AbstractC8471a.m17540a(iHashCode, 37, 31, 53) + AbstractC2048y6.m4761b(this.f7935h2);
        }
        if (m4442l0()) {
            iHashCode = AbstractC8471a.m17540a(iHashCode, 37, 36, 53) + m4425U().hashCode();
        }
        if (m4433c0()) {
            iHashCode = AbstractC8471a.m17540a(iHashCode, 37, 37, 53) + m4420P().hashCode();
        }
        if (m4449s0()) {
            iHashCode = AbstractC8471a.m17540a(iHashCode, 37, 39, 53) + m4430Z().hashCode();
        }
        if (m4444n0()) {
            iHashCode = AbstractC8471a.m17540a(iHashCode, 37, 40, 53) + m4426V().hashCode();
        }
        if (m4446p0()) {
            iHashCode = AbstractC8471a.m17540a(iHashCode, 37, 41, 53) + m4428X().hashCode();
        }
        if (m4445o0()) {
            iHashCode = AbstractC8471a.m17540a(iHashCode, 37, 44, 53) + m4427W().hashCode();
        }
        if (m4448r0()) {
            iHashCode = AbstractC8471a.m17540a(iHashCode, 37, 45, 53) + m4429Y().hashCode();
        }
        if (m4435e0()) {
            iHashCode = AbstractC8471a.m17540a(iHashCode, 37, 50, 53) + m4421Q().hashCode();
        }
        if (this.f7944q2.size() > 0) {
            iHashCode = AbstractC8471a.m17540a(iHashCode, 37, 999, 53) + this.f7944q2.hashCode();
        }
        int iHashCode2 = this.f7740b.hashCode() + (AbstractC1777c.m3953z(iHashCode, this.f8317c.m4342g()) * 29);
        this.memoizedHashCode = iHashCode2;
        return iHashCode2;
    }

    /* JADX INFO: renamed from: i0 */
    public final boolean m4439i0() {
        return (this.f7932d & 4) != 0;
    }

    /* JADX INFO: renamed from: j0 */
    public final boolean m4440j0() {
        return (this.f7932d & 2) != 0;
    }

    @Override // com.google.protobuf.AbstractC1880k6, com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: k */
    public final int mo3885k() {
        int i11 = this.f7468a;
        if (i11 != -1) {
            return i11;
        }
        int iM4217F = (this.f7932d & 1) != 0 ? AbstractC1880k6.m4217F(1, this.f7933e) : 0;
        if ((this.f7932d & 2) != 0) {
            iM4217F += AbstractC1880k6.m4217F(8, this.f7934f);
        }
        if ((this.f7932d & 32) != 0) {
            iM4217F += AbstractC1993u.m4637e(9, this.f7926M);
        }
        if ((this.f7932d & 4) != 0) {
            iM4217F += AbstractC1993u.m4635c(10);
        }
        if ((this.f7932d & 64) != 0) {
            iM4217F += AbstractC1880k6.m4217F(11, this.f7927Q);
        }
        if ((this.f7932d & 128) != 0) {
            iM4217F += AbstractC1993u.m4635c(16);
        }
        if ((this.f7932d & 256) != 0) {
            iM4217F += AbstractC1993u.m4635c(17);
        }
        if ((this.f7932d & 512) != 0) {
            iM4217F += AbstractC1993u.m4635c(18);
        }
        if ((this.f7932d & 8) != 0) {
            iM4217F += AbstractC1993u.m4635c(20);
        }
        if ((this.f7932d & SpenSettingSelectionInfo.FIND_TYPE_FORMULA) != 0) {
            iM4217F += AbstractC1993u.m4635c(23);
        }
        if ((this.f7932d & 16) != 0) {
            iM4217F += AbstractC1993u.m4635c(27);
        }
        if ((this.f7932d & SpenSettingSelectionInfo.FIND_TYPE_TABLE) != 0) {
            iM4217F += AbstractC1993u.m4635c(31);
        }
        if ((this.f7932d & SpenSettingSelectionInfo.FIND_TYPE_WEB) != 0) {
            iM4217F += AbstractC1880k6.m4217F(36, this.f7936i2);
        }
        if ((this.f7932d & SpenSettingSelectionInfo.FIND_TYPE_PAINTING) != 0) {
            iM4217F += AbstractC1880k6.m4217F(37, this.f7937j2);
        }
        if ((this.f7932d & 16384) != 0) {
            iM4217F += AbstractC1880k6.m4217F(39, this.f7938k2);
        }
        if ((this.f7932d & SpenSettingSelectionInfo.FIND_TYPE_VIDEO) != 0) {
            iM4217F += AbstractC1880k6.m4217F(40, this.f7939l2);
        }
        if ((this.f7932d & SpenSettingSelectionInfo.FIND_TYPE_LINK) != 0) {
            iM4217F += AbstractC1880k6.m4217F(41, this.f7940m2);
        }
        if ((this.f7932d & SpenSettingSelectionInfo.FIND_TYPE_STROKE_BRUSH) != 0) {
            iM4217F += AbstractC1880k6.m4217F(44, this.f7941n2);
        }
        if ((this.f7932d & SpenSettingSelectionInfo.FIND_TYPE_UNKNOWN) != 0) {
            iM4217F += AbstractC1880k6.m4217F(45, this.f7942o2);
        }
        if ((this.f7932d & SpenSettingSelectionInfo.FIND_TYPE_PLOT) != 0) {
            iM4217F += AbstractC1993u.m4640h(50, m4421Q());
        }
        for (int i12 = 0; i12 < this.f7944q2.size(); i12++) {
            iM4217F += AbstractC1993u.m4640h(999, (InterfaceC1870j8) this.f7944q2.get(i12));
        }
        int iMo3885k = this.f7740b.mo3885k() + this.f8317c.m4345k() + iM4217F;
        this.f7468a = iMo3885k;
        return iMo3885k;
    }

    /* JADX INFO: renamed from: k0 */
    public final boolean m4441k0() {
        return (this.f7932d & 16) != 0;
    }

    /* JADX INFO: renamed from: l0 */
    public final boolean m4442l0() {
        return (this.f7932d & SpenSettingSelectionInfo.FIND_TYPE_WEB) != 0;
    }

    /* JADX INFO: renamed from: m0 */
    public final boolean m4443m0() {
        return (this.f7932d & 32) != 0;
    }

    /* JADX INFO: renamed from: n0 */
    public final boolean m4444n0() {
        return (this.f7932d & SpenSettingSelectionInfo.FIND_TYPE_VIDEO) != 0;
    }

    /* JADX INFO: renamed from: o0 */
    public final boolean m4445o0() {
        return (this.f7932d & SpenSettingSelectionInfo.FIND_TYPE_STROKE_BRUSH) != 0;
    }

    /* JADX INFO: renamed from: p0 */
    public final boolean m4446p0() {
        return (this.f7932d & SpenSettingSelectionInfo.FIND_TYPE_LINK) != 0;
    }

    @Override // com.google.protobuf.AbstractC1777c, com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: q */
    public final InterfaceC1858i8 mo3886q() {
        return f7922s2.mo3883d();
    }

    /* JADX INFO: renamed from: q0 */
    public final boolean m4447q0() {
        return (this.f7932d & 512) != 0;
    }

    /* JADX INFO: renamed from: r0 */
    public final boolean m4448r0() {
        return (this.f7932d & SpenSettingSelectionInfo.FIND_TYPE_UNKNOWN) != 0;
    }

    /* JADX INFO: renamed from: s0 */
    public final boolean m4449s0() {
        return (this.f7932d & 16384) != 0;
    }

    @Override // com.google.protobuf.AbstractC1777c, com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: t0, reason: merged with bridge method [inline-methods] */
    public final C1912n2 mo3883d() {
        if (this == f7922s2) {
            return new C1912n2();
        }
        C1912n2 c1912n2 = new C1912n2();
        c1912n2.m4323k0(this);
        return c1912n2;
    }

    @Override // com.google.protobuf.AbstractC1880k6, com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: v */
    public final InterfaceC2026w8 mo3887v() {
        return f7923t2;
    }

    @Override // com.google.protobuf.InterfaceC1882k8, com.google.protobuf.InterfaceC1906m8
    /* JADX INFO: renamed from: a */
    public final InterfaceC1870j8 mo3881a() {
        return f7922s2;
    }
}
