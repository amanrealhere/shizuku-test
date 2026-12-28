package p291ln;

import com.google.protobuf.AbstractC1752a;
import com.google.protobuf.AbstractC1777c;
import com.google.protobuf.AbstractC1880k6;
import com.google.protobuf.AbstractC1993u;
import com.google.protobuf.ByteString;
import com.google.protobuf.C1964r6;
import com.google.protobuf.C2001u7;
import com.google.protobuf.GeneratedMessageV3;
import com.google.protobuf.InterfaceC1858i8;
import com.google.protobuf.InterfaceC1870j8;
import com.google.protobuf.InterfaceC2026w8;
import com.samsung.scs.vision.Image;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: ln.l0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C6772l0 extends GeneratedMessageV3 {

    /* JADX INFO: renamed from: X */
    public static final C6772l0 f29461X;

    /* JADX INFO: renamed from: Y */
    public static final C6768j0 f29462Y;

    /* JADX INFO: renamed from: H */
    public volatile String f29463H;

    /* JADX INFO: renamed from: L */
    public int f29464L;

    /* JADX INFO: renamed from: M */
    public int f29465M;

    /* JADX INFO: renamed from: Q */
    public byte f29466Q;

    /* JADX INFO: renamed from: d */
    public int f29467d;

    /* JADX INFO: renamed from: e */
    public Image f29468e;

    /* JADX INFO: renamed from: f */
    public Image f29469f;

    /* JADX INFO: renamed from: s */
    public int f29470s;

    static {
        C6772l0 c6772l0 = new C6772l0();
        c6772l0.f29470s = 0;
        c6772l0.f29463H = "";
        c6772l0.f29464L = 0;
        c6772l0.f29465M = 0;
        c6772l0.f29466Q = (byte) -1;
        c6772l0.f29470s = 0;
        c6772l0.f29463H = "";
        c6772l0.f29465M = 0;
        f29461X = c6772l0;
        f29462Y = new C6768j0();
    }

    @Override // com.google.protobuf.AbstractC1777c
    /* JADX INFO: renamed from: A */
    public final AbstractC1752a mo3886q() {
        return f29461X.mo3883d();
    }

    @Override // com.google.protobuf.GeneratedMessageV3
    /* JADX INFO: renamed from: P */
    public final C1964r6 mo3851J() {
        C1964r6 c1964r6 = AbstractC6788y.f29520d;
        c1964r6.m4560d(C6772l0.class, C6770k0.class);
        return c1964r6;
    }

    @Override // com.google.protobuf.GeneratedMessageV3
    /* JADX INFO: renamed from: Q */
    public final AbstractC1752a mo3853Q(C2001u7 c2001u7) {
        C6770k0 c6770k0 = new C6770k0(c2001u7);
        c6770k0.f29452X = 0;
        c6770k0.f29453Y = "";
        c6770k0.f29451V1 = 0;
        return c6770k0;
    }

    /* JADX INFO: renamed from: R */
    public final Image m14945R() {
        Image image = this.f29469f;
        return image == null ? Image.f18786M : image;
    }

    /* JADX INFO: renamed from: S */
    public final Image m14946S() {
        Image image = this.f29468e;
        return image == null ? Image.f18786M : image;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: T */
    public final String m14947T() {
        String str = this.f29463H;
        if (str != 0) {
            return str;
        }
        String strM3836D = ((ByteString) str).m3836D();
        this.f29463H = strM3836D;
        return strM3836D;
    }

    /* JADX INFO: renamed from: U */
    public final boolean m14948U() {
        return (this.f29467d & 2) != 0;
    }

    /* JADX INFO: renamed from: V */
    public final boolean m14949V() {
        return (this.f29467d & 4) != 0;
    }

    @Override // com.google.protobuf.AbstractC1777c, com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: W, reason: merged with bridge method [inline-methods] */
    public final C6770k0 mo3883d() {
        if (this == f29461X) {
            return new C6770k0();
        }
        C6770k0 c6770k0 = new C6770k0();
        c6770k0.m14941t0(this);
        return c6770k0;
    }

    @Override // com.google.protobuf.InterfaceC1882k8, com.google.protobuf.InterfaceC1906m8
    /* JADX INFO: renamed from: a */
    public final AbstractC1777c mo3881a() {
        return f29461X;
    }

    @Override // com.google.protobuf.AbstractC2047y5, com.google.protobuf.InterfaceC1882k8
    /* JADX INFO: renamed from: b */
    public final boolean mo3882b() {
        byte b9 = this.f29466Q;
        if (b9 == 1) {
            return true;
        }
        if (b9 == 0) {
            return false;
        }
        this.f29466Q = (byte) 1;
        return true;
    }

    @Override // com.google.protobuf.AbstractC1777c
    public final boolean equals(Object obj) {
        if (obj != this) {
            if (!(obj instanceof C6772l0)) {
                return super.equals(obj);
            }
            C6772l0 c6772l0 = (C6772l0) obj;
            int i11 = this.f29467d;
            if (((i11 & 1) != 0) != ((c6772l0.f29467d & 1) != 0) || (((i11 & 1) != 0 && !m14946S().equals(c6772l0.m14946S())) || m14948U() != c6772l0.m14948U() || ((m14948U() && !m14945R().equals(c6772l0.m14945R())) || this.f29470s != c6772l0.f29470s || !m14947T().equals(c6772l0.m14947T()) || m14949V() != c6772l0.m14949V() || ((m14949V() && this.f29464L != c6772l0.f29464L) || this.f29465M != c6772l0.f29465M || !this.f7740b.equals(c6772l0.f7740b))))) {
                return false;
            }
        }
        return true;
    }

    @Override // com.google.protobuf.AbstractC1880k6, com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: f */
    public final void mo3884f(AbstractC1993u abstractC1993u) {
        if ((this.f29467d & 1) != 0) {
            abstractC1993u.mo4571B(1, m14946S());
        }
        if (!AbstractC1880k6.m4219K(this.f29463H)) {
            AbstractC1880k6.m4221M(abstractC1993u, 2, this.f29463H);
        }
        if ((this.f29467d & 2) != 0) {
            abstractC1993u.mo4571B(3, m14945R());
        }
        if ((this.f29467d & 4) != 0) {
            abstractC1993u.mo4595z(5, this.f29464L);
        }
        if (this.f29465M != EnumC6783t.IN_DETAIL.mo3888a()) {
            abstractC1993u.mo4595z(6, this.f29465M);
        }
        if (this.f29470s != EnumC6766i0.STRONG.mo3888a()) {
            abstractC1993u.mo4595z(7, this.f29470s);
        }
        this.f7740b.mo3884f(abstractC1993u);
    }

    @Override // com.google.protobuf.AbstractC1777c
    public final int hashCode() {
        int i11 = this.memoizedHashCode;
        if (i11 != 0) {
            return i11;
        }
        int iHashCode = AbstractC6788y.f29519c.hashCode() + 779;
        if ((this.f29467d & 1) != 0) {
            iHashCode = AbstractC8471a.m17540a(iHashCode, 37, 1, 53) + m14946S().hashCode();
        }
        if (m14948U()) {
            iHashCode = AbstractC8471a.m17540a(iHashCode, 37, 3, 53) + m14945R().hashCode();
        }
        int iHashCode2 = m14947T().hashCode() + ((((AbstractC8471a.m17540a(iHashCode, 37, 7, 53) + this.f29470s) * 37) + 2) * 53);
        if (m14949V()) {
            iHashCode2 = this.f29464L + AbstractC8471a.m17540a(iHashCode2, 37, 5, 53);
        }
        int iHashCode3 = this.f7740b.hashCode() + ((AbstractC8471a.m17540a(iHashCode2, 37, 6, 53) + this.f29465M) * 29);
        this.memoizedHashCode = iHashCode3;
        return iHashCode3;
    }

    @Override // com.google.protobuf.AbstractC1880k6, com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: k */
    public final int mo3885k() {
        int i11 = this.f7468a;
        if (i11 != -1) {
            return i11;
        }
        int iM4640h = (this.f29467d & 1) != 0 ? AbstractC1993u.m4640h(1, m14946S()) : 0;
        if (!AbstractC1880k6.m4219K(this.f29463H)) {
            iM4640h += AbstractC1880k6.m4217F(2, this.f29463H);
        }
        if ((this.f29467d & 2) != 0) {
            iM4640h += AbstractC1993u.m4640h(3, m14945R());
        }
        if ((this.f29467d & 4) != 0) {
            iM4640h += AbstractC1993u.m4638f(5, this.f29464L);
        }
        if (this.f29465M != EnumC6783t.IN_DETAIL.mo3888a()) {
            iM4640h += AbstractC1993u.m4637e(6, this.f29465M);
        }
        if (this.f29470s != EnumC6766i0.STRONG.mo3888a()) {
            iM4640h += AbstractC1993u.m4637e(7, this.f29470s);
        }
        int iMo3885k = this.f7740b.mo3885k() + iM4640h;
        this.f7468a = iMo3885k;
        return iMo3885k;
    }

    @Override // com.google.protobuf.AbstractC1777c, com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: q */
    public final InterfaceC1858i8 mo3886q() {
        return f29461X.mo3883d();
    }

    @Override // com.google.protobuf.AbstractC1880k6, com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: v */
    public final InterfaceC2026w8 mo3887v() {
        return f29462Y;
    }

    @Override // com.google.protobuf.InterfaceC1882k8, com.google.protobuf.InterfaceC1906m8
    /* JADX INFO: renamed from: a */
    public final InterfaceC1870j8 mo3881a() {
        return f29461X;
    }
}
