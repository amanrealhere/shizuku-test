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

/* JADX INFO: renamed from: jn.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C6154c extends GeneratedMessageV3 {

    /* JADX INFO: renamed from: H */
    public static final C6152a f27457H;

    /* JADX INFO: renamed from: s */
    public static final C6154c f27458s;

    /* JADX INFO: renamed from: d */
    public volatile String f27459d;

    /* JADX INFO: renamed from: e */
    public volatile String f27460e;

    /* JADX INFO: renamed from: f */
    public byte f27461f;

    static {
        C6154c c6154c = new C6154c();
        c6154c.f27459d = "";
        c6154c.f27460e = "";
        c6154c.f27461f = (byte) -1;
        c6154c.f27459d = "";
        c6154c.f27460e = "";
        f27458s = c6154c;
        f27457H = new C6152a();
    }

    @Override // com.google.protobuf.AbstractC1777c
    /* JADX INFO: renamed from: A */
    public final AbstractC1752a mo3886q() {
        return f27458s.mo3883d();
    }

    @Override // com.google.protobuf.GeneratedMessageV3
    /* JADX INFO: renamed from: P */
    public final C1964r6 mo3851J() {
        C1964r6 c1964r6 = AbstractC6162k.f27488f;
        c1964r6.m4560d(C6154c.class, C6153b.class);
        return c1964r6;
    }

    @Override // com.google.protobuf.GeneratedMessageV3
    /* JADX INFO: renamed from: Q */
    public final AbstractC1752a mo3853Q(C2001u7 c2001u7) {
        C6153b c6153b = new C6153b(c2001u7);
        c6153b.f27454H = "";
        c6153b.f27455L = "";
        return c6153b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: R */
    public final String m13938R() {
        String str = this.f27459d;
        if (str != 0) {
            return str;
        }
        String strM3836D = ((ByteString) str).m3836D();
        this.f27459d = strM3836D;
        return strM3836D;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: S */
    public final String m13939S() {
        String str = this.f27460e;
        if (str != 0) {
            return str;
        }
        String strM3836D = ((ByteString) str).m3836D();
        this.f27460e = strM3836D;
        return strM3836D;
    }

    @Override // com.google.protobuf.AbstractC1777c, com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: T, reason: merged with bridge method [inline-methods] */
    public final C6153b mo3883d() {
        if (this == f27458s) {
            return new C6153b();
        }
        C6153b c6153b = new C6153b();
        c6153b.m13936r0(this);
        return c6153b;
    }

    @Override // com.google.protobuf.InterfaceC1882k8, com.google.protobuf.InterfaceC1906m8
    /* JADX INFO: renamed from: a */
    public final AbstractC1777c mo3881a() {
        return f27458s;
    }

    @Override // com.google.protobuf.AbstractC2047y5, com.google.protobuf.InterfaceC1882k8
    /* JADX INFO: renamed from: b */
    public final boolean mo3882b() {
        byte b9 = this.f27461f;
        if (b9 == 1) {
            return true;
        }
        if (b9 == 0) {
            return false;
        }
        this.f27461f = (byte) 1;
        return true;
    }

    @Override // com.google.protobuf.AbstractC1777c
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C6154c)) {
            return super.equals(obj);
        }
        C6154c c6154c = (C6154c) obj;
        return m13938R().equals(c6154c.m13938R()) && m13939S().equals(c6154c.m13939S()) && this.f7740b.equals(c6154c.f7740b);
    }

    @Override // com.google.protobuf.AbstractC1880k6, com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: f */
    public final void mo3884f(AbstractC1993u abstractC1993u) {
        if (!AbstractC1880k6.m4219K(this.f27459d)) {
            AbstractC1880k6.m4221M(abstractC1993u, 1, this.f27459d);
        }
        if (!AbstractC1880k6.m4219K(this.f27460e)) {
            AbstractC1880k6.m4221M(abstractC1993u, 2, this.f27460e);
        }
        this.f7740b.mo3884f(abstractC1993u);
    }

    @Override // com.google.protobuf.AbstractC1777c
    public final int hashCode() {
        int i11 = this.memoizedHashCode;
        if (i11 != 0) {
            return i11;
        }
        int iHashCode = this.f7740b.hashCode() + ((m13939S().hashCode() + ((((m13938R().hashCode() + ((((AbstractC6162k.f27487e.hashCode() + 779) * 37) + 1) * 53)) * 37) + 2) * 53)) * 29);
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
        int iM4217F = !AbstractC1880k6.m4219K(this.f27459d) ? AbstractC1880k6.m4217F(1, this.f27459d) : 0;
        if (!AbstractC1880k6.m4219K(this.f27460e)) {
            iM4217F += AbstractC1880k6.m4217F(2, this.f27460e);
        }
        int iMo3885k = this.f7740b.mo3885k() + iM4217F;
        this.f7468a = iMo3885k;
        return iMo3885k;
    }

    @Override // com.google.protobuf.AbstractC1777c, com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: q */
    public final InterfaceC1858i8 mo3886q() {
        return f27458s.mo3883d();
    }

    @Override // com.google.protobuf.AbstractC1880k6, com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: v */
    public final InterfaceC2026w8 mo3887v() {
        return f27457H;
    }

    @Override // com.google.protobuf.InterfaceC1882k8, com.google.protobuf.InterfaceC1906m8
    /* JADX INFO: renamed from: a */
    public final InterfaceC1870j8 mo3881a() {
        return f27458s;
    }
}
