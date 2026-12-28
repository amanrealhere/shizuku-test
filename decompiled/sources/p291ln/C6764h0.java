package p291ln;

import com.google.protobuf.AbstractC1752a;
import com.google.protobuf.AbstractC1777c;
import com.google.protobuf.AbstractC1993u;
import com.google.protobuf.C1964r6;
import com.google.protobuf.C2001u7;
import com.google.protobuf.GeneratedMessageV3;
import com.google.protobuf.InterfaceC1858i8;
import com.google.protobuf.InterfaceC1870j8;
import com.google.protobuf.InterfaceC2026w8;
import com.samsung.scs.vision.Image;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: ln.h0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C6764h0 extends GeneratedMessageV3 {

    /* JADX INFO: renamed from: Y */
    public static final C6764h0 f29425Y;

    /* JADX INFO: renamed from: Z */
    public static final C6760f0 f29426Z;

    /* JADX INFO: renamed from: H */
    public Image f29427H;

    /* JADX INFO: renamed from: L */
    public Image f29428L;

    /* JADX INFO: renamed from: M */
    public int f29429M;

    /* JADX INFO: renamed from: Q */
    public int f29430Q;

    /* JADX INFO: renamed from: X */
    public byte f29431X;

    /* JADX INFO: renamed from: d */
    public int f29432d;

    /* JADX INFO: renamed from: e */
    public Image f29433e;

    /* JADX INFO: renamed from: f */
    public Image f29434f;

    /* JADX INFO: renamed from: s */
    public Image f29435s;

    static {
        C6764h0 c6764h0 = new C6764h0();
        c6764h0.f29429M = 0;
        c6764h0.f29431X = (byte) -1;
        c6764h0.f29430Q = 0;
        f29425Y = c6764h0;
        f29426Z = new C6760f0();
    }

    @Override // com.google.protobuf.AbstractC1777c
    /* JADX INFO: renamed from: A */
    public final AbstractC1752a mo3886q() {
        return f29425Y.mo3883d();
    }

    @Override // com.google.protobuf.GeneratedMessageV3
    /* JADX INFO: renamed from: P */
    public final C1964r6 mo3851J() {
        C1964r6 c1964r6 = AbstractC6788y.f29522f;
        c1964r6.m4560d(C6764h0.class, C6762g0.class);
        return c1964r6;
    }

    @Override // com.google.protobuf.GeneratedMessageV3
    /* JADX INFO: renamed from: Q */
    public final AbstractC1752a mo3853Q(C2001u7 c2001u7) {
        C6762g0 c6762g0 = new C6762g0(c2001u7);
        c6762g0.f29416k2 = 0;
        return c6762g0;
    }

    /* JADX INFO: renamed from: R */
    public final Image m14919R() {
        Image image = this.f29427H;
        return image == null ? Image.f18786M : image;
    }

    /* JADX INFO: renamed from: S */
    public final Image m14920S() {
        Image image = this.f29434f;
        return image == null ? Image.f18786M : image;
    }

    /* JADX INFO: renamed from: T */
    public final Image m14921T() {
        Image image = this.f29435s;
        return image == null ? Image.f18786M : image;
    }

    /* JADX INFO: renamed from: U */
    public final Image m14922U() {
        Image image = this.f29428L;
        return image == null ? Image.f18786M : image;
    }

    /* JADX INFO: renamed from: V */
    public final Image m14923V() {
        Image image = this.f29433e;
        return image == null ? Image.f18786M : image;
    }

    /* JADX INFO: renamed from: W */
    public final boolean m14924W() {
        return (this.f29432d & 8) != 0;
    }

    /* JADX INFO: renamed from: X */
    public final boolean m14925X() {
        return (this.f29432d & 2) != 0;
    }

    /* JADX INFO: renamed from: Y */
    public final boolean m14926Y() {
        return (this.f29432d & 4) != 0;
    }

    /* JADX INFO: renamed from: Z */
    public final boolean m14927Z() {
        return (this.f29432d & 16) != 0;
    }

    @Override // com.google.protobuf.InterfaceC1882k8, com.google.protobuf.InterfaceC1906m8
    /* JADX INFO: renamed from: a */
    public final AbstractC1777c mo3881a() {
        return f29425Y;
    }

    /* JADX INFO: renamed from: a0 */
    public final boolean m14928a0() {
        return (this.f29432d & 32) != 0;
    }

    @Override // com.google.protobuf.AbstractC2047y5, com.google.protobuf.InterfaceC1882k8
    /* JADX INFO: renamed from: b */
    public final boolean mo3882b() {
        byte b9 = this.f29431X;
        if (b9 == 1) {
            return true;
        }
        if (b9 == 0) {
            return false;
        }
        this.f29431X = (byte) 1;
        return true;
    }

    @Override // com.google.protobuf.AbstractC1777c, com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: b0, reason: merged with bridge method [inline-methods] */
    public final C6762g0 mo3883d() {
        if (this == f29425Y) {
            return new C6762g0();
        }
        C6762g0 c6762g0 = new C6762g0();
        c6762g0.m14912w0(this);
        return c6762g0;
    }

    @Override // com.google.protobuf.AbstractC1777c
    public final boolean equals(Object obj) {
        if (obj != this) {
            if (!(obj instanceof C6764h0)) {
                return super.equals(obj);
            }
            C6764h0 c6764h0 = (C6764h0) obj;
            int i11 = this.f29432d;
            if (((i11 & 1) != 0) != ((c6764h0.f29432d & 1) != 0) || (((i11 & 1) != 0 && !m14923V().equals(c6764h0.m14923V())) || m14925X() != c6764h0.m14925X() || ((m14925X() && !m14920S().equals(c6764h0.m14920S())) || m14926Y() != c6764h0.m14926Y() || ((m14926Y() && !m14921T().equals(c6764h0.m14921T())) || m14924W() != c6764h0.m14924W() || ((m14924W() && !m14919R().equals(c6764h0.m14919R())) || m14927Z() != c6764h0.m14927Z() || ((m14927Z() && !m14922U().equals(c6764h0.m14922U())) || m14928a0() != c6764h0.m14928a0() || ((m14928a0() && this.f29429M != c6764h0.f29429M) || this.f29430Q != c6764h0.f29430Q || !this.f7740b.equals(c6764h0.f7740b)))))))) {
                return false;
            }
        }
        return true;
    }

    @Override // com.google.protobuf.AbstractC1880k6, com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: f */
    public final void mo3884f(AbstractC1993u abstractC1993u) {
        if ((this.f29432d & 1) != 0) {
            abstractC1993u.mo4571B(1, m14923V());
        }
        if ((this.f29432d & 2) != 0) {
            abstractC1993u.mo4571B(2, m14920S());
        }
        if ((this.f29432d & 4) != 0) {
            abstractC1993u.mo4571B(3, m14921T());
        }
        if ((this.f29432d & 8) != 0) {
            abstractC1993u.mo4571B(4, m14919R());
        }
        if ((this.f29432d & 32) != 0) {
            abstractC1993u.mo4595z(5, this.f29429M);
        }
        if (this.f29430Q != EnumC6783t.IN_DETAIL.mo3888a()) {
            abstractC1993u.mo4595z(6, this.f29430Q);
        }
        if ((this.f29432d & 16) != 0) {
            abstractC1993u.mo4571B(7, m14922U());
        }
        this.f7740b.mo3884f(abstractC1993u);
    }

    @Override // com.google.protobuf.AbstractC1777c
    public final int hashCode() {
        int i11 = this.memoizedHashCode;
        if (i11 != 0) {
            return i11;
        }
        int iHashCode = AbstractC6788y.f29521e.hashCode() + 779;
        if ((this.f29432d & 1) != 0) {
            iHashCode = AbstractC8471a.m17540a(iHashCode, 37, 1, 53) + m14923V().hashCode();
        }
        if (m14925X()) {
            iHashCode = AbstractC8471a.m17540a(iHashCode, 37, 2, 53) + m14920S().hashCode();
        }
        if (m14926Y()) {
            iHashCode = AbstractC8471a.m17540a(iHashCode, 37, 3, 53) + m14921T().hashCode();
        }
        if (m14924W()) {
            iHashCode = AbstractC8471a.m17540a(iHashCode, 37, 4, 53) + m14919R().hashCode();
        }
        if (m14927Z()) {
            iHashCode = AbstractC8471a.m17540a(iHashCode, 37, 7, 53) + m14922U().hashCode();
        }
        if (m14928a0()) {
            iHashCode = AbstractC8471a.m17540a(iHashCode, 37, 5, 53) + this.f29429M;
        }
        int iHashCode2 = this.f7740b.hashCode() + ((AbstractC8471a.m17540a(iHashCode, 37, 6, 53) + this.f29430Q) * 29);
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
        int iM4640h = (this.f29432d & 1) != 0 ? AbstractC1993u.m4640h(1, m14923V()) : 0;
        if ((this.f29432d & 2) != 0) {
            iM4640h += AbstractC1993u.m4640h(2, m14920S());
        }
        if ((this.f29432d & 4) != 0) {
            iM4640h += AbstractC1993u.m4640h(3, m14921T());
        }
        if ((this.f29432d & 8) != 0) {
            iM4640h += AbstractC1993u.m4640h(4, m14919R());
        }
        if ((this.f29432d & 32) != 0) {
            iM4640h += AbstractC1993u.m4638f(5, this.f29429M);
        }
        if (this.f29430Q != EnumC6783t.IN_DETAIL.mo3888a()) {
            iM4640h += AbstractC1993u.m4637e(6, this.f29430Q);
        }
        if ((this.f29432d & 16) != 0) {
            iM4640h += AbstractC1993u.m4640h(7, m14922U());
        }
        int iMo3885k = this.f7740b.mo3885k() + iM4640h;
        this.f7468a = iMo3885k;
        return iMo3885k;
    }

    @Override // com.google.protobuf.AbstractC1777c, com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: q */
    public final InterfaceC1858i8 mo3886q() {
        return f29425Y.mo3883d();
    }

    @Override // com.google.protobuf.AbstractC1880k6, com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: v */
    public final InterfaceC2026w8 mo3887v() {
        return f29426Z;
    }

    @Override // com.google.protobuf.InterfaceC1882k8, com.google.protobuf.InterfaceC1906m8
    /* JADX INFO: renamed from: a */
    public final InterfaceC1870j8 mo3881a() {
        return f29425Y;
    }
}
