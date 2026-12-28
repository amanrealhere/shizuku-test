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

/* JADX INFO: renamed from: ln.o */
/* JADX INFO: loaded from: classes2.dex */
public final class C6777o extends GeneratedMessageV3 {

    /* JADX INFO: renamed from: H */
    public static final C6777o f29480H;

    /* JADX INFO: renamed from: L */
    public static final C6773m f29481L;

    /* JADX INFO: renamed from: d */
    public int f29482d;

    /* JADX INFO: renamed from: e */
    public Image f29483e;

    /* JADX INFO: renamed from: f */
    public volatile String f29484f;

    /* JADX INFO: renamed from: s */
    public byte f29485s;

    static {
        C6777o c6777o = new C6777o();
        c6777o.f29484f = "";
        c6777o.f29485s = (byte) -1;
        c6777o.f29484f = "";
        f29480H = c6777o;
        f29481L = new C6773m();
    }

    @Override // com.google.protobuf.AbstractC1777c
    /* JADX INFO: renamed from: A */
    public final AbstractC1752a mo3886q() {
        return f29480H.mo3883d();
    }

    @Override // com.google.protobuf.GeneratedMessageV3
    /* JADX INFO: renamed from: P */
    public final C1964r6 mo3851J() {
        C1964r6 c1964r6 = AbstractC6788y.f29534r;
        c1964r6.m4560d(C6777o.class, C6775n.class);
        return c1964r6;
    }

    @Override // com.google.protobuf.GeneratedMessageV3
    /* JADX INFO: renamed from: Q */
    public final AbstractC1752a mo3853Q(C2001u7 c2001u7) {
        C6775n c6775n = new C6775n(c2001u7);
        c6775n.f29473M = "";
        return c6775n;
    }

    /* JADX INFO: renamed from: R */
    public final Image m14959R() {
        Image image = this.f29483e;
        return image == null ? Image.f18786M : image;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: S */
    public final String m14960S() {
        String str = this.f29484f;
        if (str != 0) {
            return str;
        }
        String strM3836D = ((ByteString) str).m3836D();
        this.f29484f = strM3836D;
        return strM3836D;
    }

    @Override // com.google.protobuf.AbstractC1777c, com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: T, reason: merged with bridge method [inline-methods] */
    public final C6775n mo3883d() {
        if (this == f29480H) {
            return new C6775n();
        }
        C6775n c6775n = new C6775n();
        c6775n.m14953s0(this);
        return c6775n;
    }

    @Override // com.google.protobuf.InterfaceC1882k8, com.google.protobuf.InterfaceC1906m8
    /* JADX INFO: renamed from: a */
    public final AbstractC1777c mo3881a() {
        return f29480H;
    }

    @Override // com.google.protobuf.AbstractC2047y5, com.google.protobuf.InterfaceC1882k8
    /* JADX INFO: renamed from: b */
    public final boolean mo3882b() {
        byte b9 = this.f29485s;
        if (b9 == 1) {
            return true;
        }
        if (b9 == 0) {
            return false;
        }
        this.f29485s = (byte) 1;
        return true;
    }

    @Override // com.google.protobuf.AbstractC1777c
    public final boolean equals(Object obj) {
        if (obj != this) {
            if (!(obj instanceof C6777o)) {
                return super.equals(obj);
            }
            C6777o c6777o = (C6777o) obj;
            int i11 = this.f29482d;
            if (((i11 & 1) != 0) != ((c6777o.f29482d & 1) != 0) || (((i11 & 1) != 0 && !m14959R().equals(c6777o.m14959R())) || !m14960S().equals(c6777o.m14960S()) || !this.f7740b.equals(c6777o.f7740b))) {
                return false;
            }
        }
        return true;
    }

    @Override // com.google.protobuf.AbstractC1880k6, com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: f */
    public final void mo3884f(AbstractC1993u abstractC1993u) {
        if ((this.f29482d & 1) != 0) {
            abstractC1993u.mo4571B(1, m14959R());
        }
        if (!AbstractC1880k6.m4219K(this.f29484f)) {
            AbstractC1880k6.m4221M(abstractC1993u, 2, this.f29484f);
        }
        this.f7740b.mo3884f(abstractC1993u);
    }

    @Override // com.google.protobuf.AbstractC1777c
    public final int hashCode() {
        int i11 = this.memoizedHashCode;
        if (i11 != 0) {
            return i11;
        }
        int iHashCode = AbstractC6788y.f29533q.hashCode() + 779;
        if ((this.f29482d & 1) != 0) {
            iHashCode = AbstractC8471a.m17540a(iHashCode, 37, 1, 53) + m14959R().hashCode();
        }
        int iHashCode2 = this.f7740b.hashCode() + ((m14960S().hashCode() + AbstractC8471a.m17540a(iHashCode, 37, 2, 53)) * 29);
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
        int iM4640h = (this.f29482d & 1) != 0 ? AbstractC1993u.m4640h(1, m14959R()) : 0;
        if (!AbstractC1880k6.m4219K(this.f29484f)) {
            iM4640h += AbstractC1880k6.m4217F(2, this.f29484f);
        }
        int iMo3885k = this.f7740b.mo3885k() + iM4640h;
        this.f7468a = iMo3885k;
        return iMo3885k;
    }

    @Override // com.google.protobuf.AbstractC1777c, com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: q */
    public final InterfaceC1858i8 mo3886q() {
        return f29480H.mo3883d();
    }

    @Override // com.google.protobuf.AbstractC1880k6, com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: v */
    public final InterfaceC2026w8 mo3887v() {
        return f29481L;
    }

    @Override // com.google.protobuf.InterfaceC1882k8, com.google.protobuf.InterfaceC1906m8
    /* JADX INFO: renamed from: a */
    public final InterfaceC1870j8 mo3881a() {
        return f29480H;
    }
}
