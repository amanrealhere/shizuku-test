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

/* JADX INFO: renamed from: ln.o0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C6778o0 extends GeneratedMessageV3 {

    /* JADX INFO: renamed from: L */
    public static final C6778o0 f29486L;

    /* JADX INFO: renamed from: M */
    public static final C6774m0 f29487M;

    /* JADX INFO: renamed from: H */
    public byte f29488H;

    /* JADX INFO: renamed from: d */
    public int f29489d;

    /* JADX INFO: renamed from: e */
    public Image f29490e;

    /* JADX INFO: renamed from: f */
    public volatile String f29491f;

    /* JADX INFO: renamed from: s */
    public int f29492s;

    static {
        C6778o0 c6778o0 = new C6778o0();
        c6778o0.f29491f = "";
        c6778o0.f29492s = 0;
        c6778o0.f29488H = (byte) -1;
        c6778o0.f29491f = "";
        f29486L = c6778o0;
        f29487M = new C6774m0();
    }

    @Override // com.google.protobuf.AbstractC1777c
    /* JADX INFO: renamed from: A */
    public final AbstractC1752a mo3886q() {
        return f29486L.mo3883d();
    }

    @Override // com.google.protobuf.GeneratedMessageV3
    /* JADX INFO: renamed from: P */
    public final C1964r6 mo3851J() {
        C1964r6 c1964r6 = AbstractC6788y.f29530n;
        c1964r6.m4560d(C6778o0.class, C6776n0.class);
        return c1964r6;
    }

    @Override // com.google.protobuf.GeneratedMessageV3
    /* JADX INFO: renamed from: Q */
    public final AbstractC1752a mo3853Q(C2001u7 c2001u7) {
        C6776n0 c6776n0 = new C6776n0(c2001u7);
        c6776n0.f29477M = "";
        return c6776n0;
    }

    /* JADX INFO: renamed from: R */
    public final Image m14962R() {
        Image image = this.f29490e;
        return image == null ? Image.f18786M : image;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: S */
    public final String m14963S() {
        String str = this.f29491f;
        if (str != 0) {
            return str;
        }
        String strM3836D = ((ByteString) str).m3836D();
        this.f29491f = strM3836D;
        return strM3836D;
    }

    /* JADX INFO: renamed from: T */
    public final boolean m14964T() {
        return (this.f29489d & 2) != 0;
    }

    @Override // com.google.protobuf.AbstractC1777c, com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: U, reason: merged with bridge method [inline-methods] */
    public final C6776n0 mo3883d() {
        if (this == f29486L) {
            return new C6776n0();
        }
        C6776n0 c6776n0 = new C6776n0();
        c6776n0.m14957s0(this);
        return c6776n0;
    }

    @Override // com.google.protobuf.InterfaceC1882k8, com.google.protobuf.InterfaceC1906m8
    /* JADX INFO: renamed from: a */
    public final AbstractC1777c mo3881a() {
        return f29486L;
    }

    @Override // com.google.protobuf.AbstractC2047y5, com.google.protobuf.InterfaceC1882k8
    /* JADX INFO: renamed from: b */
    public final boolean mo3882b() {
        byte b9 = this.f29488H;
        if (b9 == 1) {
            return true;
        }
        if (b9 == 0) {
            return false;
        }
        this.f29488H = (byte) 1;
        return true;
    }

    @Override // com.google.protobuf.AbstractC1777c
    public final boolean equals(Object obj) {
        if (obj != this) {
            if (!(obj instanceof C6778o0)) {
                return super.equals(obj);
            }
            C6778o0 c6778o0 = (C6778o0) obj;
            int i11 = this.f29489d;
            if (((i11 & 1) != 0) != ((c6778o0.f29489d & 1) != 0) || (((i11 & 1) != 0 && !m14962R().equals(c6778o0.m14962R())) || !m14963S().equals(c6778o0.m14963S()) || m14964T() != c6778o0.m14964T() || ((m14964T() && this.f29492s != c6778o0.f29492s) || !this.f7740b.equals(c6778o0.f7740b)))) {
                return false;
            }
        }
        return true;
    }

    @Override // com.google.protobuf.AbstractC1880k6, com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: f */
    public final void mo3884f(AbstractC1993u abstractC1993u) {
        if ((this.f29489d & 1) != 0) {
            abstractC1993u.mo4571B(1, m14962R());
        }
        if (!AbstractC1880k6.m4219K(this.f29491f)) {
            AbstractC1880k6.m4221M(abstractC1993u, 2, this.f29491f);
        }
        if ((this.f29489d & 2) != 0) {
            abstractC1993u.mo4595z(3, this.f29492s);
        }
        this.f7740b.mo3884f(abstractC1993u);
    }

    @Override // com.google.protobuf.AbstractC1777c
    public final int hashCode() {
        int i11 = this.memoizedHashCode;
        if (i11 != 0) {
            return i11;
        }
        int iHashCode = AbstractC6788y.f29529m.hashCode() + 779;
        if ((this.f29489d & 1) != 0) {
            iHashCode = AbstractC8471a.m17540a(iHashCode, 37, 1, 53) + m14962R().hashCode();
        }
        int iHashCode2 = m14963S().hashCode() + AbstractC8471a.m17540a(iHashCode, 37, 2, 53);
        if (m14964T()) {
            iHashCode2 = this.f29492s + AbstractC8471a.m17540a(iHashCode2, 37, 3, 53);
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
        int iM4640h = (this.f29489d & 1) != 0 ? AbstractC1993u.m4640h(1, m14962R()) : 0;
        if (!AbstractC1880k6.m4219K(this.f29491f)) {
            iM4640h += AbstractC1880k6.m4217F(2, this.f29491f);
        }
        if ((this.f29489d & 2) != 0) {
            iM4640h += AbstractC1993u.m4638f(3, this.f29492s);
        }
        int iMo3885k = this.f7740b.mo3885k() + iM4640h;
        this.f7468a = iMo3885k;
        return iMo3885k;
    }

    @Override // com.google.protobuf.AbstractC1777c, com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: q */
    public final InterfaceC1858i8 mo3886q() {
        return f29486L.mo3883d();
    }

    @Override // com.google.protobuf.AbstractC1880k6, com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: v */
    public final InterfaceC2026w8 mo3887v() {
        return f29487M;
    }

    @Override // com.google.protobuf.InterfaceC1882k8, com.google.protobuf.InterfaceC1906m8
    /* JADX INFO: renamed from: a */
    public final InterfaceC1870j8 mo3881a() {
        return f29486L;
    }
}
