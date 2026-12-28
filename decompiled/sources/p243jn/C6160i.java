package p243jn;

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
import q00.AbstractC8471a;

/* JADX INFO: renamed from: jn.i */
/* JADX INFO: loaded from: classes2.dex */
public final class C6160i extends GeneratedMessageV3 {

    /* JADX INFO: renamed from: M */
    public static final C6160i f27474M;

    /* JADX INFO: renamed from: Q */
    public static final C6158g f27475Q;

    /* JADX INFO: renamed from: H */
    public volatile String f27476H;

    /* JADX INFO: renamed from: L */
    public byte f27477L;

    /* JADX INFO: renamed from: d */
    public int f27478d;

    /* JADX INFO: renamed from: e */
    public C6154c f27479e;

    /* JADX INFO: renamed from: f */
    public int f27480f;

    /* JADX INFO: renamed from: s */
    public volatile String f27481s;

    static {
        C6160i c6160i = new C6160i();
        c6160i.f27480f = 0;
        c6160i.f27481s = "";
        c6160i.f27476H = "";
        c6160i.f27477L = (byte) -1;
        c6160i.f27481s = "";
        c6160i.f27476H = "";
        f27474M = c6160i;
        f27475Q = new C6158g();
    }

    @Override // com.google.protobuf.AbstractC1777c
    /* JADX INFO: renamed from: A */
    public final AbstractC1752a mo3886q() {
        return f27474M.mo3883d();
    }

    @Override // com.google.protobuf.GeneratedMessageV3
    /* JADX INFO: renamed from: P */
    public final C1964r6 mo3851J() {
        C1964r6 c1964r6 = AbstractC6162k.f27486d;
        c1964r6.m4560d(C6160i.class, C6159h.class);
        return c1964r6;
    }

    @Override // com.google.protobuf.GeneratedMessageV3
    /* JADX INFO: renamed from: Q */
    public final AbstractC1752a mo3853Q(C2001u7 c2001u7) {
        C6159h c6159h = new C6159h(c2001u7);
        c6159h.f27471Q = "";
        c6159h.f27472X = "";
        return c6159h;
    }

    /* JADX INFO: renamed from: R */
    public final C6154c m13949R() {
        C6154c c6154c = this.f27479e;
        return c6154c == null ? C6154c.f27458s : c6154c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: S */
    public final String m13950S() {
        String str = this.f27481s;
        if (str != 0) {
            return str;
        }
        String strM3836D = ((ByteString) str).m3836D();
        this.f27481s = strM3836D;
        return strM3836D;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: T */
    public final String m13951T() {
        String str = this.f27476H;
        if (str != 0) {
            return str;
        }
        String strM3836D = ((ByteString) str).m3836D();
        this.f27476H = strM3836D;
        return strM3836D;
    }

    @Override // com.google.protobuf.AbstractC1777c, com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: U, reason: merged with bridge method [inline-methods] */
    public final C6159h mo3883d() {
        if (this == f27474M) {
            return new C6159h();
        }
        C6159h c6159h = new C6159h();
        c6159h.m13947s0(this);
        return c6159h;
    }

    @Override // com.google.protobuf.InterfaceC1882k8, com.google.protobuf.InterfaceC1906m8
    /* JADX INFO: renamed from: a */
    public final AbstractC1777c mo3881a() {
        return f27474M;
    }

    @Override // com.google.protobuf.AbstractC2047y5, com.google.protobuf.InterfaceC1882k8
    /* JADX INFO: renamed from: b */
    public final boolean mo3882b() {
        byte b9 = this.f27477L;
        if (b9 == 1) {
            return true;
        }
        if (b9 == 0) {
            return false;
        }
        this.f27477L = (byte) 1;
        return true;
    }

    @Override // com.google.protobuf.AbstractC1777c
    public final boolean equals(Object obj) {
        if (obj != this) {
            if (!(obj instanceof C6160i)) {
                return super.equals(obj);
            }
            C6160i c6160i = (C6160i) obj;
            int i11 = this.f27478d;
            if (((i11 & 1) != 0) != ((c6160i.f27478d & 1) != 0) || (((i11 & 1) != 0 && !m13949R().equals(c6160i.m13949R())) || this.f27480f != c6160i.f27480f || !m13950S().equals(c6160i.m13950S()) || !m13951T().equals(c6160i.m13951T()) || !this.f7740b.equals(c6160i.f7740b))) {
                return false;
            }
        }
        return true;
    }

    @Override // com.google.protobuf.AbstractC1880k6, com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: f */
    public final void mo3884f(AbstractC1993u abstractC1993u) {
        if ((this.f27478d & 1) != 0) {
            abstractC1993u.mo4571B(1, m13949R());
        }
        int i11 = this.f27480f;
        if (i11 != 0) {
            abstractC1993u.mo4595z(9, i11);
        }
        if (!AbstractC1880k6.m4219K(this.f27481s)) {
            AbstractC1880k6.m4221M(abstractC1993u, 10, this.f27481s);
        }
        if (!AbstractC1880k6.m4219K(this.f27476H)) {
            AbstractC1880k6.m4221M(abstractC1993u, 11, this.f27476H);
        }
        this.f7740b.mo3884f(abstractC1993u);
    }

    @Override // com.google.protobuf.AbstractC1777c
    public final int hashCode() {
        int i11 = this.memoizedHashCode;
        if (i11 != 0) {
            return i11;
        }
        int iHashCode = AbstractC6162k.f27485c.hashCode() + 779;
        if ((this.f27478d & 1) != 0) {
            iHashCode = AbstractC8471a.m17540a(iHashCode, 37, 1, 53) + m13949R().hashCode();
        }
        int iHashCode2 = this.f7740b.hashCode() + ((m13951T().hashCode() + ((((m13950S().hashCode() + ((((AbstractC8471a.m17540a(iHashCode, 37, 9, 53) + this.f27480f) * 37) + 10) * 53)) * 37) + 11) * 53)) * 29);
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
        int iM4640h = (this.f27478d & 1) != 0 ? AbstractC1993u.m4640h(1, m13949R()) : 0;
        int i12 = this.f27480f;
        if (i12 != 0) {
            iM4640h += AbstractC1993u.m4638f(9, i12);
        }
        if (!AbstractC1880k6.m4219K(this.f27481s)) {
            iM4640h += AbstractC1880k6.m4217F(10, this.f27481s);
        }
        if (!AbstractC1880k6.m4219K(this.f27476H)) {
            iM4640h += AbstractC1880k6.m4217F(11, this.f27476H);
        }
        int iMo3885k = this.f7740b.mo3885k() + iM4640h;
        this.f7468a = iMo3885k;
        return iMo3885k;
    }

    @Override // com.google.protobuf.AbstractC1777c, com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: q */
    public final InterfaceC1858i8 mo3886q() {
        return f27474M.mo3883d();
    }

    @Override // com.google.protobuf.AbstractC1880k6, com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: v */
    public final InterfaceC2026w8 mo3887v() {
        return f27475Q;
    }

    @Override // com.google.protobuf.InterfaceC1882k8, com.google.protobuf.InterfaceC1906m8
    /* JADX INFO: renamed from: a */
    public final InterfaceC1870j8 mo3881a() {
        return f27474M;
    }
}
