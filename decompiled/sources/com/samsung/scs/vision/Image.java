package com.samsung.scs.vision;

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
import p291ln.AbstractC6788y;
import p291ln.C6779p;
import p291ln.C6781r;
import p291ln.EnumC6782s;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes2.dex */
public final class Image extends GeneratedMessageV3 {

    /* JADX INFO: renamed from: M */
    public static final Image f18786M;

    /* JADX INFO: renamed from: Q */
    public static final C6779p f18787Q;

    /* JADX INFO: renamed from: H */
    public int f18788H;

    /* JADX INFO: renamed from: L */
    public byte f18789L;

    /* JADX INFO: renamed from: d */
    public int f18790d;

    /* JADX INFO: renamed from: e */
    public int f18791e;

    /* JADX INFO: renamed from: f */
    public Object f18792f;

    /* JADX INFO: renamed from: s */
    public int f18793s;

    static {
        Image image = new Image();
        image.f18791e = 0;
        image.f18793s = 0;
        image.f18788H = 0;
        image.f18789L = (byte) -1;
        f18786M = image;
        f18787Q = new C6779p();
    }

    @Override // com.google.protobuf.AbstractC1777c
    /* JADX INFO: renamed from: A */
    public final AbstractC1752a mo3886q() {
        return f18786M.mo3883d();
    }

    @Override // com.google.protobuf.GeneratedMessageV3
    /* JADX INFO: renamed from: P */
    public final C1964r6 mo3851J() {
        C1964r6 c1964r6 = AbstractC6788y.f29540x;
        c1964r6.m4560d(Image.class, C6781r.class);
        return c1964r6;
    }

    @Override // com.google.protobuf.GeneratedMessageV3
    /* JADX INFO: renamed from: Q */
    public final AbstractC1752a mo3853Q(C2001u7 c2001u7) {
        C6781r c6781r = new C6781r(c2001u7);
        c6781r.f29498s = 0;
        return c6781r;
    }

    /* JADX INFO: renamed from: R */
    public final ByteString m10017R() {
        return this.f18791e == 4 ? (ByteString) this.f18792f : ByteString.f7388b;
    }

    /* JADX INFO: renamed from: S */
    public final String m10018S() {
        Object obj = this.f18791e == 1 ? this.f18792f : "";
        if (obj instanceof String) {
            return (String) obj;
        }
        String strM3836D = ((ByteString) obj).m3836D();
        if (this.f18791e == 1) {
            this.f18792f = strM3836D;
        }
        return strM3836D;
    }

    /* JADX INFO: renamed from: T */
    public final EnumC6782s m10019T() {
        int i11 = this.f18791e;
        if (i11 == 0) {
            return EnumC6782s.TYPE_NOT_SET;
        }
        if (i11 == 1) {
            return EnumC6782s.DATA;
        }
        if (i11 != 4) {
            return null;
        }
        return EnumC6782s.BYTE_DATA;
    }

    /* JADX INFO: renamed from: U */
    public final boolean m10020U() {
        return (this.f18790d & 2) != 0;
    }

    @Override // com.google.protobuf.AbstractC1777c, com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: V, reason: merged with bridge method [inline-methods] */
    public final C6781r mo3883d() {
        if (this == f18786M) {
            return new C6781r();
        }
        C6781r c6781r = new C6781r();
        c6781r.m14968s0(this);
        return c6781r;
    }

    @Override // com.google.protobuf.InterfaceC1882k8, com.google.protobuf.InterfaceC1906m8
    /* JADX INFO: renamed from: a */
    public final AbstractC1777c mo3881a() {
        return f18786M;
    }

    @Override // com.google.protobuf.AbstractC2047y5, com.google.protobuf.InterfaceC1882k8
    /* JADX INFO: renamed from: b */
    public final boolean mo3882b() {
        byte b9 = this.f18789L;
        if (b9 == 1) {
            return true;
        }
        if (b9 == 0) {
            return false;
        }
        this.f18789L = (byte) 1;
        return true;
    }

    @Override // com.google.protobuf.AbstractC1777c
    public final boolean equals(Object obj) {
        int i11;
        if (obj != this) {
            if (!(obj instanceof Image)) {
                return super.equals(obj);
            }
            Image image = (Image) obj;
            int i12 = this.f18790d;
            if (((i12 & 1) != 0) != ((image.f18790d & 1) != 0) || (((i12 & 1) != 0 && this.f18793s != image.f18793s) || m10020U() != image.m10020U() || ((m10020U() && this.f18788H != image.f18788H) || !m10019T().equals(image.m10019T()) || ((i11 = this.f18791e) == 1 ? !m10018S().equals(image.m10018S()) : !(i11 != 4 || m10017R().equals(image.m10017R()))) || !this.f7740b.equals(image.f7740b)))) {
                return false;
            }
        }
        return true;
    }

    @Override // com.google.protobuf.AbstractC1880k6, com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: f */
    public final void mo3884f(AbstractC1993u abstractC1993u) {
        if (this.f18791e == 1) {
            AbstractC1880k6.m4221M(abstractC1993u, 1, this.f18792f);
        }
        if ((this.f18790d & 1) != 0) {
            abstractC1993u.mo4595z(2, this.f18793s);
        }
        if ((this.f18790d & 2) != 0) {
            abstractC1993u.mo4595z(3, this.f18788H);
        }
        if (this.f18791e == 4) {
            abstractC1993u.mo4589t(4, (ByteString) this.f18792f);
        }
        this.f7740b.mo3884f(abstractC1993u);
    }

    @Override // com.google.protobuf.AbstractC1777c
    public final int hashCode() {
        int iM17540a;
        int iHashCode;
        int i11 = this.memoizedHashCode;
        if (i11 != 0) {
            return i11;
        }
        int iHashCode2 = AbstractC6788y.f29539w.hashCode() + 779;
        if ((this.f18790d & 1) != 0) {
            iHashCode2 = AbstractC8471a.m17540a(iHashCode2, 37, 2, 53) + this.f18793s;
        }
        if (m10020U()) {
            iHashCode2 = AbstractC8471a.m17540a(iHashCode2, 37, 3, 53) + this.f18788H;
        }
        int i12 = this.f18791e;
        if (i12 != 1) {
            if (i12 == 4) {
                iM17540a = AbstractC8471a.m17540a(iHashCode2, 37, 4, 53);
                iHashCode = m10017R().hashCode();
            }
            int iHashCode3 = this.f7740b.hashCode() + (iHashCode2 * 29);
            this.memoizedHashCode = iHashCode3;
            return iHashCode3;
        }
        iM17540a = AbstractC8471a.m17540a(iHashCode2, 37, 1, 53);
        iHashCode = m10018S().hashCode();
        iHashCode2 = iM17540a + iHashCode;
        int iHashCode4 = this.f7740b.hashCode() + (iHashCode2 * 29);
        this.memoizedHashCode = iHashCode4;
        return iHashCode4;
    }

    @Override // com.google.protobuf.AbstractC1880k6, com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: k */
    public final int mo3885k() {
        int i11 = this.f7468a;
        if (i11 != -1) {
            return i11;
        }
        int iM4217F = this.f18791e == 1 ? AbstractC1880k6.m4217F(1, this.f18792f) : 0;
        if ((1 & this.f18790d) != 0) {
            iM4217F += AbstractC1993u.m4638f(2, this.f18793s);
        }
        if ((this.f18790d & 2) != 0) {
            iM4217F += AbstractC1993u.m4638f(3, this.f18788H);
        }
        if (this.f18791e == 4) {
            iM4217F += AbstractC1993u.m4636d(4, (ByteString) this.f18792f);
        }
        int iMo3885k = this.f7740b.mo3885k() + iM4217F;
        this.f7468a = iMo3885k;
        return iMo3885k;
    }

    @Override // com.google.protobuf.AbstractC1777c, com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: q */
    public final InterfaceC1858i8 mo3886q() {
        return f18786M.mo3883d();
    }

    @Override // com.google.protobuf.AbstractC1880k6, com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: v */
    public final InterfaceC2026w8 mo3887v() {
        return f18787Q;
    }

    @Override // com.google.protobuf.InterfaceC1882k8, com.google.protobuf.InterfaceC1906m8
    /* JADX INFO: renamed from: a */
    public final InterfaceC1870j8 mo3881a() {
        return f18786M;
    }
}
