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

/* JADX INFO: renamed from: kn.f */
/* JADX INFO: loaded from: classes2.dex */
public final class C6380f extends GeneratedMessageV3 {

    /* JADX INFO: renamed from: L */
    public static final C6380f f28115L;

    /* JADX INFO: renamed from: M */
    public static final C6378d f28116M;

    /* JADX INFO: renamed from: H */
    public byte f28117H;

    /* JADX INFO: renamed from: d */
    public volatile String f28118d;

    /* JADX INFO: renamed from: e */
    public volatile String f28119e;

    /* JADX INFO: renamed from: f */
    public volatile String f28120f;

    /* JADX INFO: renamed from: s */
    public volatile String f28121s;

    static {
        C6380f c6380f = new C6380f();
        c6380f.f28118d = "";
        c6380f.f28119e = "";
        c6380f.f28120f = "";
        c6380f.f28121s = "";
        c6380f.f28117H = (byte) -1;
        c6380f.f28118d = "";
        c6380f.f28119e = "";
        c6380f.f28120f = "";
        c6380f.f28121s = "";
        f28115L = c6380f;
        f28116M = new C6378d();
    }

    @Override // com.google.protobuf.AbstractC1777c
    /* JADX INFO: renamed from: A */
    public final AbstractC1752a mo3886q() {
        return f28115L.mo3883d();
    }

    @Override // com.google.protobuf.GeneratedMessageV3
    /* JADX INFO: renamed from: P */
    public final C1964r6 mo3851J() {
        C1964r6 c1964r6 = AbstractC6382h.f28126d;
        c1964r6.m4560d(C6380f.class, C6379e.class);
        return c1964r6;
    }

    @Override // com.google.protobuf.GeneratedMessageV3
    /* JADX INFO: renamed from: Q */
    public final AbstractC1752a mo3853Q(C2001u7 c2001u7) {
        C6379e c6379e = new C6379e(c2001u7);
        c6379e.f28110H = "";
        c6379e.f28111L = "";
        c6379e.f28112M = "";
        c6379e.f28113Q = "";
        return c6379e;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: R */
    public final String m14236R() {
        String str = this.f28118d;
        if (str != 0) {
            return str;
        }
        String strM3836D = ((ByteString) str).m3836D();
        this.f28118d = strM3836D;
        return strM3836D;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: S */
    public final String m14237S() {
        String str = this.f28119e;
        if (str != 0) {
            return str;
        }
        String strM3836D = ((ByteString) str).m3836D();
        this.f28119e = strM3836D;
        return strM3836D;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: T */
    public final String m14238T() {
        String str = this.f28120f;
        if (str != 0) {
            return str;
        }
        String strM3836D = ((ByteString) str).m3836D();
        this.f28120f = strM3836D;
        return strM3836D;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: U */
    public final String m14239U() {
        String str = this.f28121s;
        if (str != 0) {
            return str;
        }
        String strM3836D = ((ByteString) str).m3836D();
        this.f28121s = strM3836D;
        return strM3836D;
    }

    @Override // com.google.protobuf.AbstractC1777c, com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: V, reason: merged with bridge method [inline-methods] */
    public final C6379e mo3883d() {
        if (this == f28115L) {
            return new C6379e();
        }
        C6379e c6379e = new C6379e();
        c6379e.m14234r0(this);
        return c6379e;
    }

    @Override // com.google.protobuf.InterfaceC1882k8, com.google.protobuf.InterfaceC1906m8
    /* JADX INFO: renamed from: a */
    public final AbstractC1777c mo3881a() {
        return f28115L;
    }

    @Override // com.google.protobuf.AbstractC2047y5, com.google.protobuf.InterfaceC1882k8
    /* JADX INFO: renamed from: b */
    public final boolean mo3882b() {
        byte b9 = this.f28117H;
        if (b9 == 1) {
            return true;
        }
        if (b9 == 0) {
            return false;
        }
        this.f28117H = (byte) 1;
        return true;
    }

    @Override // com.google.protobuf.AbstractC1777c
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C6380f)) {
            return super.equals(obj);
        }
        C6380f c6380f = (C6380f) obj;
        return m14236R().equals(c6380f.m14236R()) && m14237S().equals(c6380f.m14237S()) && m14238T().equals(c6380f.m14238T()) && m14239U().equals(c6380f.m14239U()) && this.f7740b.equals(c6380f.f7740b);
    }

    @Override // com.google.protobuf.AbstractC1880k6, com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: f */
    public final void mo3884f(AbstractC1993u abstractC1993u) {
        if (!AbstractC1880k6.m4219K(this.f28118d)) {
            AbstractC1880k6.m4221M(abstractC1993u, 1, this.f28118d);
        }
        if (!AbstractC1880k6.m4219K(this.f28119e)) {
            AbstractC1880k6.m4221M(abstractC1993u, 2, this.f28119e);
        }
        if (!AbstractC1880k6.m4219K(this.f28120f)) {
            AbstractC1880k6.m4221M(abstractC1993u, 3, this.f28120f);
        }
        if (!AbstractC1880k6.m4219K(this.f28121s)) {
            AbstractC1880k6.m4221M(abstractC1993u, 4, this.f28121s);
        }
        this.f7740b.mo3884f(abstractC1993u);
    }

    @Override // com.google.protobuf.AbstractC1777c
    public final int hashCode() {
        int i11 = this.memoizedHashCode;
        if (i11 != 0) {
            return i11;
        }
        int iHashCode = this.f7740b.hashCode() + ((m14239U().hashCode() + ((((m14238T().hashCode() + ((((m14237S().hashCode() + ((((m14236R().hashCode() + ((((AbstractC6382h.f28125c.hashCode() + 779) * 37) + 1) * 53)) * 37) + 2) * 53)) * 37) + 3) * 53)) * 37) + 4) * 53)) * 29);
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
        int iM4217F = !AbstractC1880k6.m4219K(this.f28118d) ? AbstractC1880k6.m4217F(1, this.f28118d) : 0;
        if (!AbstractC1880k6.m4219K(this.f28119e)) {
            iM4217F += AbstractC1880k6.m4217F(2, this.f28119e);
        }
        if (!AbstractC1880k6.m4219K(this.f28120f)) {
            iM4217F += AbstractC1880k6.m4217F(3, this.f28120f);
        }
        if (!AbstractC1880k6.m4219K(this.f28121s)) {
            iM4217F += AbstractC1880k6.m4217F(4, this.f28121s);
        }
        int iMo3885k = this.f7740b.mo3885k() + iM4217F;
        this.f7468a = iMo3885k;
        return iMo3885k;
    }

    @Override // com.google.protobuf.AbstractC1777c, com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: q */
    public final InterfaceC1858i8 mo3886q() {
        return f28115L.mo3883d();
    }

    @Override // com.google.protobuf.AbstractC1880k6, com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: v */
    public final InterfaceC2026w8 mo3887v() {
        return f28116M;
    }

    @Override // com.google.protobuf.InterfaceC1882k8, com.google.protobuf.InterfaceC1906m8
    /* JADX INFO: renamed from: a */
    public final InterfaceC1870j8 mo3881a() {
        return f28115L;
    }
}
