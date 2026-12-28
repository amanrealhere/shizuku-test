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

/* JADX INFO: renamed from: ln.l */
/* JADX INFO: loaded from: classes2.dex */
public final class C6771l extends GeneratedMessageV3 {

    /* JADX INFO: renamed from: H */
    public static final C6767j f29456H;

    /* JADX INFO: renamed from: s */
    public static final C6771l f29457s;

    /* JADX INFO: renamed from: d */
    public int f29458d;

    /* JADX INFO: renamed from: e */
    public volatile String f29459e;

    /* JADX INFO: renamed from: f */
    public byte f29460f;

    static {
        C6771l c6771l = new C6771l();
        c6771l.f29458d = 0;
        c6771l.f29459e = "";
        c6771l.f29460f = (byte) -1;
        c6771l.f29458d = 0;
        c6771l.f29459e = "";
        f29457s = c6771l;
        f29456H = new C6767j();
    }

    @Override // com.google.protobuf.AbstractC1777c
    /* JADX INFO: renamed from: A */
    public final AbstractC1752a mo3886q() {
        return f29457s.mo3883d();
    }

    @Override // com.google.protobuf.GeneratedMessageV3
    /* JADX INFO: renamed from: P */
    public final C1964r6 mo3851J() {
        C1964r6 c1964r6 = AbstractC6788y.f29528l;
        c1964r6.m4560d(C6771l.class, C6769k.class);
        return c1964r6;
    }

    @Override // com.google.protobuf.GeneratedMessageV3
    /* JADX INFO: renamed from: Q */
    public final AbstractC1752a mo3853Q(C2001u7 c2001u7) {
        C6769k c6769k = new C6769k(c2001u7);
        c6769k.f29444H = 0;
        c6769k.f29445L = "";
        return c6769k;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: R */
    public final String m14943R() {
        String str = this.f29459e;
        if (str != 0) {
            return str;
        }
        String strM3836D = ((ByteString) str).m3836D();
        this.f29459e = strM3836D;
        return strM3836D;
    }

    @Override // com.google.protobuf.AbstractC1777c, com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: S, reason: merged with bridge method [inline-methods] */
    public final C6769k mo3883d() {
        if (this == f29457s) {
            return new C6769k();
        }
        C6769k c6769k = new C6769k();
        c6769k.m14936r0(this);
        return c6769k;
    }

    @Override // com.google.protobuf.InterfaceC1882k8, com.google.protobuf.InterfaceC1906m8
    /* JADX INFO: renamed from: a */
    public final AbstractC1777c mo3881a() {
        return f29457s;
    }

    @Override // com.google.protobuf.AbstractC2047y5, com.google.protobuf.InterfaceC1882k8
    /* JADX INFO: renamed from: b */
    public final boolean mo3882b() {
        byte b9 = this.f29460f;
        if (b9 == 1) {
            return true;
        }
        if (b9 == 0) {
            return false;
        }
        this.f29460f = (byte) 1;
        return true;
    }

    @Override // com.google.protobuf.AbstractC1777c
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C6771l)) {
            return super.equals(obj);
        }
        C6771l c6771l = (C6771l) obj;
        return this.f29458d == c6771l.f29458d && m14943R().equals(c6771l.m14943R()) && this.f7740b.equals(c6771l.f7740b);
    }

    @Override // com.google.protobuf.AbstractC1880k6, com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: f */
    public final void mo3884f(AbstractC1993u abstractC1993u) {
        if (this.f29458d != EnumC6753c.ADD.mo3888a()) {
            abstractC1993u.mo4595z(1, this.f29458d);
        }
        if (!AbstractC1880k6.m4219K(this.f29459e)) {
            AbstractC1880k6.m4221M(abstractC1993u, 2, this.f29459e);
        }
        this.f7740b.mo3884f(abstractC1993u);
    }

    @Override // com.google.protobuf.AbstractC1777c
    public final int hashCode() {
        int i11 = this.memoizedHashCode;
        if (i11 != 0) {
            return i11;
        }
        int iHashCode = this.f7740b.hashCode() + ((m14943R().hashCode() + ((((((((AbstractC6788y.f29527k.hashCode() + 779) * 37) + 1) * 53) + this.f29458d) * 37) + 2) * 53)) * 29);
        this.memoizedHashCode = iHashCode;
        return iHashCode;
    }

    @Override // com.google.protobuf.AbstractC1880k6, com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: k */
    public final int mo3885k() {
        int i11 = this.f7468a;
        if (i11 != -1) {
            return i11;
        }
        int iM4637e = this.f29458d != EnumC6753c.ADD.mo3888a() ? AbstractC1993u.m4637e(1, this.f29458d) : 0;
        if (!AbstractC1880k6.m4219K(this.f29459e)) {
            iM4637e += AbstractC1880k6.m4217F(2, this.f29459e);
        }
        int iMo3885k = this.f7740b.mo3885k() + iM4637e;
        this.f7468a = iMo3885k;
        return iMo3885k;
    }

    @Override // com.google.protobuf.AbstractC1777c, com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: q */
    public final InterfaceC1858i8 mo3886q() {
        return f29457s.mo3883d();
    }

    @Override // com.google.protobuf.AbstractC1880k6, com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: v */
    public final InterfaceC2026w8 mo3887v() {
        return f29456H;
    }

    @Override // com.google.protobuf.InterfaceC1882k8, com.google.protobuf.InterfaceC1906m8
    /* JADX INFO: renamed from: a */
    public final InterfaceC1870j8 mo3881a() {
        return f29457s;
    }
}
