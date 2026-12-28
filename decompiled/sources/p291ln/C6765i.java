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
import java.util.Collections;
import java.util.List;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: ln.i */
/* JADX INFO: loaded from: classes2.dex */
public final class C6765i extends GeneratedMessageV3 {

    /* JADX INFO: renamed from: M */
    public static final C6765i f29436M;

    /* JADX INFO: renamed from: Q */
    public static final C6761g f29437Q;

    /* JADX INFO: renamed from: H */
    public List f29438H;

    /* JADX INFO: renamed from: L */
    public byte f29439L;

    /* JADX INFO: renamed from: d */
    public int f29440d;

    /* JADX INFO: renamed from: e */
    public Image f29441e;

    /* JADX INFO: renamed from: f */
    public Image f29442f;

    /* JADX INFO: renamed from: s */
    public int f29443s;

    static {
        C6765i c6765i = new C6765i();
        c6765i.f29443s = 0;
        c6765i.f29439L = (byte) -1;
        c6765i.f29438H = Collections.EMPTY_LIST;
        f29436M = c6765i;
        f29437Q = new C6761g();
    }

    @Override // com.google.protobuf.AbstractC1777c
    /* JADX INFO: renamed from: A */
    public final AbstractC1752a mo3886q() {
        return f29436M.mo3883d();
    }

    @Override // com.google.protobuf.GeneratedMessageV3
    /* JADX INFO: renamed from: P */
    public final C1964r6 mo3851J() {
        C1964r6 c1964r6 = AbstractC6788y.f29526j;
        c1964r6.m4560d(C6765i.class, C6763h.class);
        return c1964r6;
    }

    @Override // com.google.protobuf.GeneratedMessageV3
    /* JADX INFO: renamed from: Q */
    public final AbstractC1752a mo3853Q(C2001u7 c2001u7) {
        C6763h c6763h = new C6763h(c2001u7);
        c6763h.f29423Y = Collections.EMPTY_LIST;
        return c6763h;
    }

    /* JADX INFO: renamed from: R */
    public final Image m14930R() {
        Image image = this.f29441e;
        return image == null ? Image.f18786M : image;
    }

    /* JADX INFO: renamed from: S */
    public final Image m14931S() {
        Image image = this.f29442f;
        return image == null ? Image.f18786M : image;
    }

    /* JADX INFO: renamed from: T */
    public final boolean m14932T() {
        return (this.f29440d & 2) != 0;
    }

    /* JADX INFO: renamed from: U */
    public final boolean m14933U() {
        return (this.f29440d & 4) != 0;
    }

    @Override // com.google.protobuf.AbstractC1777c, com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: V, reason: merged with bridge method [inline-methods] */
    public final C6763h mo3883d() {
        if (this == f29436M) {
            return new C6763h();
        }
        C6763h c6763h = new C6763h();
        c6763h.m14917t0(this);
        return c6763h;
    }

    @Override // com.google.protobuf.InterfaceC1882k8, com.google.protobuf.InterfaceC1906m8
    /* JADX INFO: renamed from: a */
    public final AbstractC1777c mo3881a() {
        return f29436M;
    }

    @Override // com.google.protobuf.AbstractC2047y5, com.google.protobuf.InterfaceC1882k8
    /* JADX INFO: renamed from: b */
    public final boolean mo3882b() {
        byte b9 = this.f29439L;
        if (b9 == 1) {
            return true;
        }
        if (b9 == 0) {
            return false;
        }
        this.f29439L = (byte) 1;
        return true;
    }

    @Override // com.google.protobuf.AbstractC1777c
    public final boolean equals(Object obj) {
        if (obj != this) {
            if (!(obj instanceof C6765i)) {
                return super.equals(obj);
            }
            C6765i c6765i = (C6765i) obj;
            int i11 = this.f29440d;
            if (((i11 & 1) != 0) != ((c6765i.f29440d & 1) != 0) || (((i11 & 1) != 0 && !m14930R().equals(c6765i.m14930R())) || m14932T() != c6765i.m14932T() || ((m14932T() && !m14931S().equals(c6765i.m14931S())) || m14933U() != c6765i.m14933U() || ((m14933U() && this.f29443s != c6765i.f29443s) || !this.f29438H.equals(c6765i.f29438H) || !this.f7740b.equals(c6765i.f7740b))))) {
                return false;
            }
        }
        return true;
    }

    @Override // com.google.protobuf.AbstractC1880k6, com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: f */
    public final void mo3884f(AbstractC1993u abstractC1993u) {
        if ((this.f29440d & 1) != 0) {
            abstractC1993u.mo4571B(1, m14930R());
        }
        if ((this.f29440d & 2) != 0) {
            abstractC1993u.mo4571B(2, m14931S());
        }
        if ((this.f29440d & 4) != 0) {
            abstractC1993u.mo4595z(3, this.f29443s);
        }
        for (int i11 = 0; i11 < this.f29438H.size(); i11++) {
            abstractC1993u.mo4571B(4, (InterfaceC1870j8) this.f29438H.get(i11));
        }
        this.f7740b.mo3884f(abstractC1993u);
    }

    @Override // com.google.protobuf.AbstractC1777c
    public final int hashCode() {
        int i11 = this.memoizedHashCode;
        if (i11 != 0) {
            return i11;
        }
        int iHashCode = AbstractC6788y.f29525i.hashCode() + 779;
        if ((this.f29440d & 1) != 0) {
            iHashCode = AbstractC8471a.m17540a(iHashCode, 37, 1, 53) + m14930R().hashCode();
        }
        if (m14932T()) {
            iHashCode = AbstractC8471a.m17540a(iHashCode, 37, 2, 53) + m14931S().hashCode();
        }
        if (m14933U()) {
            iHashCode = AbstractC8471a.m17540a(iHashCode, 37, 3, 53) + this.f29443s;
        }
        if (this.f29438H.size() > 0) {
            iHashCode = AbstractC8471a.m17540a(iHashCode, 37, 4, 53) + this.f29438H.hashCode();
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
        int iM4640h = (this.f29440d & 1) != 0 ? AbstractC1993u.m4640h(1, m14930R()) : 0;
        if ((this.f29440d & 2) != 0) {
            iM4640h += AbstractC1993u.m4640h(2, m14931S());
        }
        if ((this.f29440d & 4) != 0) {
            iM4640h += AbstractC1993u.m4638f(3, this.f29443s);
        }
        for (int i12 = 0; i12 < this.f29438H.size(); i12++) {
            iM4640h += AbstractC1993u.m4640h(4, (InterfaceC1870j8) this.f29438H.get(i12));
        }
        int iMo3885k = this.f7740b.mo3885k() + iM4640h;
        this.f7468a = iMo3885k;
        return iMo3885k;
    }

    @Override // com.google.protobuf.AbstractC1777c, com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: q */
    public final InterfaceC1858i8 mo3886q() {
        return f29436M.mo3883d();
    }

    @Override // com.google.protobuf.AbstractC1880k6, com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: v */
    public final InterfaceC2026w8 mo3887v() {
        return f29437Q;
    }

    @Override // com.google.protobuf.InterfaceC1882k8, com.google.protobuf.InterfaceC1906m8
    /* JADX INFO: renamed from: a */
    public final InterfaceC1870j8 mo3881a() {
        return f29436M;
    }
}
