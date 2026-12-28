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
import java.util.Collections;
import java.util.List;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: ln.f */
/* JADX INFO: loaded from: classes2.dex */
public final class C6759f extends GeneratedMessageV3 {

    /* JADX INFO: renamed from: Q */
    public static final C6759f f29396Q;

    /* JADX INFO: renamed from: X */
    public static final C6755d f29397X;

    /* JADX INFO: renamed from: H */
    public int f29398H;

    /* JADX INFO: renamed from: L */
    public List f29399L;

    /* JADX INFO: renamed from: M */
    public byte f29400M;

    /* JADX INFO: renamed from: d */
    public int f29401d;

    /* JADX INFO: renamed from: e */
    public Image f29402e;

    /* JADX INFO: renamed from: f */
    public Image f29403f;

    /* JADX INFO: renamed from: s */
    public volatile String f29404s;

    static {
        C6759f c6759f = new C6759f();
        c6759f.f29404s = "";
        c6759f.f29398H = 0;
        c6759f.f29400M = (byte) -1;
        c6759f.f29404s = "";
        c6759f.f29399L = Collections.EMPTY_LIST;
        f29396Q = c6759f;
        f29397X = new C6755d();
    }

    @Override // com.google.protobuf.AbstractC1777c
    /* JADX INFO: renamed from: A */
    public final AbstractC1752a mo3886q() {
        return f29396Q.mo3883d();
    }

    @Override // com.google.protobuf.GeneratedMessageV3
    /* JADX INFO: renamed from: P */
    public final C1964r6 mo3851J() {
        C1964r6 c1964r6 = AbstractC6788y.f29536t;
        c1964r6.m4560d(C6759f.class, C6757e.class);
        return c1964r6;
    }

    @Override // com.google.protobuf.GeneratedMessageV3
    /* JADX INFO: renamed from: Q */
    public final AbstractC1752a mo3853Q(C2001u7 c2001u7) {
        C6757e c6757e = new C6757e(c2001u7);
        c6757e.f29389X = "";
        c6757e.f29391Z = Collections.EMPTY_LIST;
        return c6757e;
    }

    /* JADX INFO: renamed from: R */
    public final Image m14899R() {
        Image image = this.f29402e;
        return image == null ? Image.f18786M : image;
    }

    /* JADX INFO: renamed from: S */
    public final Image m14900S() {
        Image image = this.f29403f;
        return image == null ? Image.f18786M : image;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: T */
    public final String m14901T() {
        String str = this.f29404s;
        if (str != 0) {
            return str;
        }
        String strM3836D = ((ByteString) str).m3836D();
        this.f29404s = strM3836D;
        return strM3836D;
    }

    /* JADX INFO: renamed from: U */
    public final boolean m14902U() {
        return (this.f29401d & 2) != 0;
    }

    /* JADX INFO: renamed from: V */
    public final boolean m14903V() {
        return (this.f29401d & 4) != 0;
    }

    /* JADX INFO: renamed from: W */
    public final boolean m14904W() {
        return (this.f29401d & 8) != 0;
    }

    @Override // com.google.protobuf.AbstractC1777c, com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: X, reason: merged with bridge method [inline-methods] */
    public final C6757e mo3883d() {
        if (this == f29396Q) {
            return new C6757e();
        }
        C6757e c6757e = new C6757e();
        c6757e.m14893t0(this);
        return c6757e;
    }

    @Override // com.google.protobuf.InterfaceC1882k8, com.google.protobuf.InterfaceC1906m8
    /* JADX INFO: renamed from: a */
    public final AbstractC1777c mo3881a() {
        return f29396Q;
    }

    @Override // com.google.protobuf.AbstractC2047y5, com.google.protobuf.InterfaceC1882k8
    /* JADX INFO: renamed from: b */
    public final boolean mo3882b() {
        byte b9 = this.f29400M;
        if (b9 == 1) {
            return true;
        }
        if (b9 == 0) {
            return false;
        }
        this.f29400M = (byte) 1;
        return true;
    }

    @Override // com.google.protobuf.AbstractC1777c
    public final boolean equals(Object obj) {
        if (obj != this) {
            if (!(obj instanceof C6759f)) {
                return super.equals(obj);
            }
            C6759f c6759f = (C6759f) obj;
            int i11 = this.f29401d;
            if (((i11 & 1) != 0) != ((c6759f.f29401d & 1) != 0) || (((i11 & 1) != 0 && !m14899R().equals(c6759f.m14899R())) || m14902U() != c6759f.m14902U() || ((m14902U() && !m14900S().equals(c6759f.m14900S())) || m14903V() != c6759f.m14903V() || ((m14903V() && !m14901T().equals(c6759f.m14901T())) || m14904W() != c6759f.m14904W() || ((m14904W() && this.f29398H != c6759f.f29398H) || !this.f29399L.equals(c6759f.f29399L) || !this.f7740b.equals(c6759f.f7740b)))))) {
                return false;
            }
        }
        return true;
    }

    @Override // com.google.protobuf.AbstractC1880k6, com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: f */
    public final void mo3884f(AbstractC1993u abstractC1993u) {
        if ((this.f29401d & 1) != 0) {
            abstractC1993u.mo4571B(1, m14899R());
        }
        if ((this.f29401d & 2) != 0) {
            abstractC1993u.mo4571B(2, m14900S());
        }
        if ((this.f29401d & 4) != 0) {
            AbstractC1880k6.m4221M(abstractC1993u, 3, this.f29404s);
        }
        if ((this.f29401d & 8) != 0) {
            abstractC1993u.mo4595z(4, this.f29398H);
        }
        for (int i11 = 0; i11 < this.f29399L.size(); i11++) {
            abstractC1993u.mo4571B(5, (InterfaceC1870j8) this.f29399L.get(i11));
        }
        this.f7740b.mo3884f(abstractC1993u);
    }

    @Override // com.google.protobuf.AbstractC1777c
    public final int hashCode() {
        int i11 = this.memoizedHashCode;
        if (i11 != 0) {
            return i11;
        }
        int iHashCode = AbstractC6788y.f29535s.hashCode() + 779;
        if ((this.f29401d & 1) != 0) {
            iHashCode = AbstractC8471a.m17540a(iHashCode, 37, 1, 53) + m14899R().hashCode();
        }
        if (m14902U()) {
            iHashCode = AbstractC8471a.m17540a(iHashCode, 37, 2, 53) + m14900S().hashCode();
        }
        if (m14903V()) {
            iHashCode = AbstractC8471a.m17540a(iHashCode, 37, 3, 53) + m14901T().hashCode();
        }
        if (m14904W()) {
            iHashCode = AbstractC8471a.m17540a(iHashCode, 37, 4, 53) + this.f29398H;
        }
        if (this.f29399L.size() > 0) {
            iHashCode = AbstractC8471a.m17540a(iHashCode, 37, 5, 53) + this.f29399L.hashCode();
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
        int iM4640h = (this.f29401d & 1) != 0 ? AbstractC1993u.m4640h(1, m14899R()) : 0;
        if ((this.f29401d & 2) != 0) {
            iM4640h += AbstractC1993u.m4640h(2, m14900S());
        }
        if ((this.f29401d & 4) != 0) {
            iM4640h += AbstractC1880k6.m4217F(3, this.f29404s);
        }
        if ((this.f29401d & 8) != 0) {
            iM4640h += AbstractC1993u.m4638f(4, this.f29398H);
        }
        for (int i12 = 0; i12 < this.f29399L.size(); i12++) {
            iM4640h += AbstractC1993u.m4640h(5, (InterfaceC1870j8) this.f29399L.get(i12));
        }
        int iMo3885k = this.f7740b.mo3885k() + iM4640h;
        this.f7468a = iMo3885k;
        return iMo3885k;
    }

    @Override // com.google.protobuf.AbstractC1777c, com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: q */
    public final InterfaceC1858i8 mo3886q() {
        return f29396Q.mo3883d();
    }

    @Override // com.google.protobuf.AbstractC1880k6, com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: v */
    public final InterfaceC2026w8 mo3887v() {
        return f29397X;
    }

    @Override // com.google.protobuf.InterfaceC1882k8, com.google.protobuf.InterfaceC1906m8
    /* JADX INFO: renamed from: a */
    public final InterfaceC1870j8 mo3881a() {
        return f29396Q;
    }
}
