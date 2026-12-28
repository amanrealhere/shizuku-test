package p243jn;

import com.google.protobuf.AbstractC1752a;
import com.google.protobuf.AbstractC1777c;
import com.google.protobuf.AbstractC1993u;
import com.google.protobuf.C1964r6;
import com.google.protobuf.C2001u7;
import com.google.protobuf.GeneratedMessageV3;
import com.google.protobuf.InterfaceC1858i8;
import com.google.protobuf.InterfaceC1870j8;
import com.google.protobuf.InterfaceC2026w8;

/* JADX INFO: renamed from: jn.f */
/* JADX INFO: loaded from: classes2.dex */
public final class C6157f extends GeneratedMessageV3 {

    /* JADX INFO: renamed from: f */
    public static final C6157f f27464f;

    /* JADX INFO: renamed from: s */
    public static final C6155d f27465s;

    /* JADX INFO: renamed from: d */
    public int f27466d;

    /* JADX INFO: renamed from: e */
    public byte f27467e;

    static {
        C6157f c6157f = new C6157f();
        c6157f.f27466d = 0;
        c6157f.f27467e = (byte) -1;
        f27464f = c6157f;
        f27465s = new C6155d();
    }

    @Override // com.google.protobuf.AbstractC1777c
    /* JADX INFO: renamed from: A */
    public final AbstractC1752a mo3886q() {
        return f27464f.mo3883d();
    }

    @Override // com.google.protobuf.GeneratedMessageV3
    /* JADX INFO: renamed from: P */
    public final C1964r6 mo3851J() {
        C1964r6 c1964r6 = AbstractC6162k.f27484b;
        c1964r6.m4560d(C6157f.class, C6156e.class);
        return c1964r6;
    }

    @Override // com.google.protobuf.GeneratedMessageV3
    /* JADX INFO: renamed from: Q */
    public final AbstractC1752a mo3853Q(C2001u7 c2001u7) {
        return new C6156e(c2001u7);
    }

    @Override // com.google.protobuf.AbstractC1777c, com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: R, reason: merged with bridge method [inline-methods] */
    public final C6156e mo3883d() {
        if (this == f27464f) {
            return new C6156e(null);
        }
        C6156e c6156e = new C6156e(null);
        c6156e.m13942r0(this);
        return c6156e;
    }

    @Override // com.google.protobuf.InterfaceC1882k8, com.google.protobuf.InterfaceC1906m8
    /* JADX INFO: renamed from: a */
    public final AbstractC1777c mo3881a() {
        return f27464f;
    }

    @Override // com.google.protobuf.AbstractC2047y5, com.google.protobuf.InterfaceC1882k8
    /* JADX INFO: renamed from: b */
    public final boolean mo3882b() {
        byte b9 = this.f27467e;
        if (b9 == 1) {
            return true;
        }
        if (b9 == 0) {
            return false;
        }
        this.f27467e = (byte) 1;
        return true;
    }

    @Override // com.google.protobuf.AbstractC1777c
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C6157f)) {
            return super.equals(obj);
        }
        C6157f c6157f = (C6157f) obj;
        return this.f27466d == c6157f.f27466d && this.f7740b.equals(c6157f.f7740b);
    }

    @Override // com.google.protobuf.AbstractC1880k6, com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: f */
    public final void mo3884f(AbstractC1993u abstractC1993u) {
        int i11 = this.f27466d;
        if (i11 != 0) {
            abstractC1993u.mo4595z(1, i11);
        }
        this.f7740b.mo3884f(abstractC1993u);
    }

    @Override // com.google.protobuf.AbstractC1777c
    public final int hashCode() {
        int i11 = this.memoizedHashCode;
        if (i11 != 0) {
            return i11;
        }
        int iHashCode = this.f7740b.hashCode() + ((((((AbstractC6162k.f27483a.hashCode() + 779) * 37) + 1) * 53) + this.f27466d) * 29);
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
        int i12 = this.f27466d;
        int iMo3885k = this.f7740b.mo3885k() + (i12 != 0 ? AbstractC1993u.m4638f(1, i12) : 0);
        this.f7468a = iMo3885k;
        return iMo3885k;
    }

    @Override // com.google.protobuf.AbstractC1777c, com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: q */
    public final InterfaceC1858i8 mo3886q() {
        return f27464f.mo3883d();
    }

    @Override // com.google.protobuf.AbstractC1880k6, com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: v */
    public final InterfaceC2026w8 mo3887v() {
        return f27465s;
    }

    @Override // com.google.protobuf.InterfaceC1882k8, com.google.protobuf.InterfaceC1906m8
    /* JADX INFO: renamed from: a */
    public final InterfaceC1870j8 mo3881a() {
        return f27464f;
    }
}
