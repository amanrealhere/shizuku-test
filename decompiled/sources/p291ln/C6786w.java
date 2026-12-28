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

/* JADX INFO: renamed from: ln.w */
/* JADX INFO: loaded from: classes2.dex */
public final class C6786w extends GeneratedMessageV3 {

    /* JADX INFO: renamed from: Q */
    public static final C6786w f29506Q;

    /* JADX INFO: renamed from: X */
    public static final C6784u f29507X;

    /* JADX INFO: renamed from: H */
    public volatile String f29508H;

    /* JADX INFO: renamed from: L */
    public int f29509L;

    /* JADX INFO: renamed from: M */
    public byte f29510M;

    /* JADX INFO: renamed from: d */
    public int f29511d;

    /* JADX INFO: renamed from: e */
    public Image f29512e;

    /* JADX INFO: renamed from: f */
    public volatile String f29513f;

    /* JADX INFO: renamed from: s */
    public int f29514s;

    static {
        C6786w c6786w = new C6786w();
        c6786w.f29513f = "";
        c6786w.f29514s = 0;
        c6786w.f29508H = "";
        c6786w.f29509L = 0;
        c6786w.f29510M = (byte) -1;
        c6786w.f29513f = "";
        c6786w.f29514s = 0;
        c6786w.f29508H = "";
        f29506Q = c6786w;
        f29507X = new C6784u();
    }

    @Override // com.google.protobuf.AbstractC1777c
    /* JADX INFO: renamed from: A */
    public final AbstractC1752a mo3886q() {
        return f29506Q.mo3883d();
    }

    @Override // com.google.protobuf.GeneratedMessageV3
    /* JADX INFO: renamed from: P */
    public final C1964r6 mo3851J() {
        C1964r6 c1964r6 = AbstractC6788y.f29532p;
        c1964r6.m4560d(C6786w.class, C6785v.class);
        return c1964r6;
    }

    @Override // com.google.protobuf.GeneratedMessageV3
    /* JADX INFO: renamed from: Q */
    public final AbstractC1752a mo3853Q(C2001u7 c2001u7) {
        C6785v c6785v = new C6785v(c2001u7);
        c6785v.f29501M = "";
        c6785v.f29502Q = 0;
        c6785v.f29503X = "";
        return c6785v;
    }

    /* JADX INFO: renamed from: R */
    public final Image m14974R() {
        Image image = this.f29512e;
        return image == null ? Image.f18786M : image;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: S */
    public final String m14975S() {
        String str = this.f29508H;
        if (str != 0) {
            return str;
        }
        String strM3836D = ((ByteString) str).m3836D();
        this.f29508H = strM3836D;
        return strM3836D;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: T */
    public final String m14976T() {
        String str = this.f29513f;
        if (str != 0) {
            return str;
        }
        String strM3836D = ((ByteString) str).m3836D();
        this.f29513f = strM3836D;
        return strM3836D;
    }

    /* JADX INFO: renamed from: U */
    public final boolean m14977U() {
        return (this.f29511d & 2) != 0;
    }

    /* JADX INFO: renamed from: V */
    public final boolean m14978V() {
        return (this.f29511d & 4) != 0;
    }

    @Override // com.google.protobuf.AbstractC1777c, com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: W, reason: merged with bridge method [inline-methods] */
    public final C6785v mo3883d() {
        if (this == f29506Q) {
            return new C6785v();
        }
        C6785v c6785v = new C6785v();
        c6785v.m14972s0(this);
        return c6785v;
    }

    @Override // com.google.protobuf.InterfaceC1882k8, com.google.protobuf.InterfaceC1906m8
    /* JADX INFO: renamed from: a */
    public final AbstractC1777c mo3881a() {
        return f29506Q;
    }

    @Override // com.google.protobuf.AbstractC2047y5, com.google.protobuf.InterfaceC1882k8
    /* JADX INFO: renamed from: b */
    public final boolean mo3882b() {
        byte b9 = this.f29510M;
        if (b9 == 1) {
            return true;
        }
        if (b9 == 0) {
            return false;
        }
        this.f29510M = (byte) 1;
        return true;
    }

    @Override // com.google.protobuf.AbstractC1777c
    public final boolean equals(Object obj) {
        if (obj != this) {
            if (!(obj instanceof C6786w)) {
                return super.equals(obj);
            }
            C6786w c6786w = (C6786w) obj;
            int i11 = this.f29511d;
            if (((i11 & 1) != 0) != ((c6786w.f29511d & 1) != 0) || (((i11 & 1) != 0 && !m14974R().equals(c6786w.m14974R())) || !m14976T().equals(c6786w.m14976T()) || this.f29514s != c6786w.f29514s || m14977U() != c6786w.m14977U() || ((m14977U() && !m14975S().equals(c6786w.m14975S())) || m14978V() != c6786w.m14978V() || ((m14978V() && this.f29509L != c6786w.f29509L) || !this.f7740b.equals(c6786w.f7740b))))) {
                return false;
            }
        }
        return true;
    }

    @Override // com.google.protobuf.AbstractC1880k6, com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: f */
    public final void mo3884f(AbstractC1993u abstractC1993u) {
        if ((this.f29511d & 1) != 0) {
            abstractC1993u.mo4571B(1, m14974R());
        }
        if (!AbstractC1880k6.m4219K(this.f29513f)) {
            AbstractC1880k6.m4221M(abstractC1993u, 2, this.f29513f);
        }
        if ((this.f29511d & 2) != 0) {
            AbstractC1880k6.m4221M(abstractC1993u, 3, this.f29508H);
        }
        if ((this.f29511d & 4) != 0) {
            abstractC1993u.mo4595z(4, this.f29509L);
        }
        if (this.f29514s != EnumC6766i0.STRONG.mo3888a()) {
            abstractC1993u.mo4595z(5, this.f29514s);
        }
        this.f7740b.mo3884f(abstractC1993u);
    }

    @Override // com.google.protobuf.AbstractC1777c
    public final int hashCode() {
        int i11 = this.memoizedHashCode;
        if (i11 != 0) {
            return i11;
        }
        int iHashCode = AbstractC6788y.f29531o.hashCode() + 779;
        if ((this.f29511d & 1) != 0) {
            iHashCode = AbstractC8471a.m17540a(iHashCode, 37, 1, 53) + m14974R().hashCode();
        }
        int iHashCode2 = ((((m14976T().hashCode() + AbstractC8471a.m17540a(iHashCode, 37, 2, 53)) * 37) + 5) * 53) + this.f29514s;
        if (m14977U()) {
            iHashCode2 = m14975S().hashCode() + AbstractC8471a.m17540a(iHashCode2, 37, 3, 53);
        }
        if (m14978V()) {
            iHashCode2 = this.f29509L + AbstractC8471a.m17540a(iHashCode2, 37, 4, 53);
        }
        int iHashCode3 = this.f7740b.hashCode() + (iHashCode2 * 29);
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
        int iM4640h = (this.f29511d & 1) != 0 ? AbstractC1993u.m4640h(1, m14974R()) : 0;
        if (!AbstractC1880k6.m4219K(this.f29513f)) {
            iM4640h += AbstractC1880k6.m4217F(2, this.f29513f);
        }
        if ((this.f29511d & 2) != 0) {
            iM4640h += AbstractC1880k6.m4217F(3, this.f29508H);
        }
        if ((this.f29511d & 4) != 0) {
            iM4640h += AbstractC1993u.m4638f(4, this.f29509L);
        }
        if (this.f29514s != EnumC6766i0.STRONG.mo3888a()) {
            iM4640h += AbstractC1993u.m4637e(5, this.f29514s);
        }
        int iMo3885k = this.f7740b.mo3885k() + iM4640h;
        this.f7468a = iMo3885k;
        return iMo3885k;
    }

    @Override // com.google.protobuf.AbstractC1777c, com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: q */
    public final InterfaceC1858i8 mo3886q() {
        return f29506Q.mo3883d();
    }

    @Override // com.google.protobuf.AbstractC1880k6, com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: v */
    public final InterfaceC2026w8 mo3887v() {
        return f29507X;
    }

    @Override // com.google.protobuf.InterfaceC1882k8, com.google.protobuf.InterfaceC1906m8
    /* JADX INFO: renamed from: a */
    public final InterfaceC1870j8 mo3881a() {
        return f29506Q;
    }
}
