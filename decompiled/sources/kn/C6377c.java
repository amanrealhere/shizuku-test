package kn;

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

/* JADX INFO: renamed from: kn.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C6377c extends GeneratedMessageV3 {

    /* JADX INFO: renamed from: f */
    public static final C6377c f28106f;

    /* JADX INFO: renamed from: s */
    public static final C6375a f28107s;

    /* JADX INFO: renamed from: d */
    public volatile String f28108d;

    /* JADX INFO: renamed from: e */
    public byte f28109e;

    static {
        C6377c c6377c = new C6377c();
        c6377c.f28108d = "";
        c6377c.f28109e = (byte) -1;
        c6377c.f28108d = "";
        f28106f = c6377c;
        f28107s = new C6375a();
    }

    @Override // com.google.protobuf.AbstractC1777c
    /* JADX INFO: renamed from: A */
    public final AbstractC1752a mo3886q() {
        return f28106f.mo3883d();
    }

    @Override // com.google.protobuf.GeneratedMessageV3
    /* JADX INFO: renamed from: P */
    public final C1964r6 mo3851J() {
        C1964r6 c1964r6 = AbstractC6382h.f28124b;
        c1964r6.m4560d(C6377c.class, C6376b.class);
        return c1964r6;
    }

    @Override // com.google.protobuf.GeneratedMessageV3
    /* JADX INFO: renamed from: Q */
    public final AbstractC1752a mo3853Q(C2001u7 c2001u7) {
        C6376b c6376b = new C6376b(c2001u7);
        c6376b.f28104H = "";
        return c6376b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: R */
    public final String m14231R() {
        String str = this.f28108d;
        if (str != 0) {
            return str;
        }
        String strM3836D = ((ByteString) str).m3836D();
        this.f28108d = strM3836D;
        return strM3836D;
    }

    @Override // com.google.protobuf.AbstractC1777c, com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: S, reason: merged with bridge method [inline-methods] */
    public final C6376b mo3883d() {
        if (this == f28106f) {
            return new C6376b();
        }
        C6376b c6376b = new C6376b();
        c6376b.m14229r0(this);
        return c6376b;
    }

    @Override // com.google.protobuf.InterfaceC1882k8, com.google.protobuf.InterfaceC1906m8
    /* JADX INFO: renamed from: a */
    public final AbstractC1777c mo3881a() {
        return f28106f;
    }

    @Override // com.google.protobuf.AbstractC2047y5, com.google.protobuf.InterfaceC1882k8
    /* JADX INFO: renamed from: b */
    public final boolean mo3882b() {
        byte b9 = this.f28109e;
        if (b9 == 1) {
            return true;
        }
        if (b9 == 0) {
            return false;
        }
        this.f28109e = (byte) 1;
        return true;
    }

    @Override // com.google.protobuf.AbstractC1777c
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C6377c)) {
            return super.equals(obj);
        }
        C6377c c6377c = (C6377c) obj;
        return m14231R().equals(c6377c.m14231R()) && this.f7740b.equals(c6377c.f7740b);
    }

    @Override // com.google.protobuf.AbstractC1880k6, com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: f */
    public final void mo3884f(AbstractC1993u abstractC1993u) {
        if (!AbstractC1880k6.m4219K(this.f28108d)) {
            AbstractC1880k6.m4221M(abstractC1993u, 1, this.f28108d);
        }
        this.f7740b.mo3884f(abstractC1993u);
    }

    @Override // com.google.protobuf.AbstractC1777c
    public final int hashCode() {
        int i11 = this.memoizedHashCode;
        if (i11 != 0) {
            return i11;
        }
        int iHashCode = this.f7740b.hashCode() + ((m14231R().hashCode() + ((((AbstractC6382h.f28123a.hashCode() + 779) * 37) + 1) * 53)) * 29);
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
        int iMo3885k = this.f7740b.mo3885k() + (!AbstractC1880k6.m4219K(this.f28108d) ? AbstractC1880k6.m4217F(1, this.f28108d) : 0);
        this.f7468a = iMo3885k;
        return iMo3885k;
    }

    @Override // com.google.protobuf.AbstractC1777c, com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: q */
    public final InterfaceC1858i8 mo3886q() {
        return f28106f.mo3883d();
    }

    @Override // com.google.protobuf.AbstractC1880k6, com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: v */
    public final InterfaceC2026w8 mo3887v() {
        return f28107s;
    }

    @Override // com.google.protobuf.InterfaceC1882k8, com.google.protobuf.InterfaceC1906m8
    /* JADX INFO: renamed from: a */
    public final InterfaceC1870j8 mo3881a() {
        return f28106f;
    }
}
