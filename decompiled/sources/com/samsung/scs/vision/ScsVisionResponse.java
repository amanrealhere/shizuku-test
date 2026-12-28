package com.samsung.scs.vision;

import com.google.protobuf.AbstractC1752a;
import com.google.protobuf.AbstractC1777c;
import com.google.protobuf.AbstractC1993u;
import com.google.protobuf.C1964r6;
import com.google.protobuf.C2001u7;
import com.google.protobuf.GeneratedMessageV3;
import com.google.protobuf.InterfaceC1858i8;
import com.google.protobuf.InterfaceC1870j8;
import com.google.protobuf.InterfaceC2026w8;
import p291ln.AbstractC6788y;
import p291ln.C6756d0;
import p291ln.C6758e0;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes2.dex */
public final class ScsVisionResponse extends GeneratedMessageV3 {

    /* JADX INFO: renamed from: H */
    public static final C6756d0 f18799H;

    /* JADX INFO: renamed from: s */
    public static final ScsVisionResponse f18800s;

    /* JADX INFO: renamed from: d */
    public int f18801d;

    /* JADX INFO: renamed from: e */
    public DataResponse f18802e;

    /* JADX INFO: renamed from: f */
    public byte f18803f;

    static {
        ScsVisionResponse scsVisionResponse = new ScsVisionResponse();
        scsVisionResponse.f18803f = (byte) -1;
        f18800s = scsVisionResponse;
        f18799H = new C6756d0();
    }

    @Override // com.google.protobuf.AbstractC1777c
    /* JADX INFO: renamed from: A */
    public final AbstractC1752a mo3886q() {
        return f18800s.mo3883d();
    }

    @Override // com.google.protobuf.GeneratedMessageV3
    /* JADX INFO: renamed from: P */
    public final C1964r6 mo3851J() {
        C1964r6 c1964r6 = AbstractC6788y.f29524h;
        c1964r6.m4560d(ScsVisionResponse.class, C6758e0.class);
        return c1964r6;
    }

    @Override // com.google.protobuf.GeneratedMessageV3
    /* JADX INFO: renamed from: Q */
    public final AbstractC1752a mo3853Q(C2001u7 c2001u7) {
        return new C6758e0(c2001u7);
    }

    /* JADX INFO: renamed from: R */
    public final DataResponse m10032R() {
        DataResponse dataResponse = this.f18802e;
        return dataResponse == null ? DataResponse.f18778M : dataResponse;
    }

    @Override // com.google.protobuf.AbstractC1777c, com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: S, reason: merged with bridge method [inline-methods] */
    public final C6758e0 mo3883d() {
        if (this == f18800s) {
            return new C6758e0();
        }
        C6758e0 c6758e0 = new C6758e0();
        c6758e0.m14897s0(this);
        return c6758e0;
    }

    @Override // com.google.protobuf.InterfaceC1882k8, com.google.protobuf.InterfaceC1906m8
    /* JADX INFO: renamed from: a */
    public final AbstractC1777c mo3881a() {
        return f18800s;
    }

    @Override // com.google.protobuf.AbstractC2047y5, com.google.protobuf.InterfaceC1882k8
    /* JADX INFO: renamed from: b */
    public final boolean mo3882b() {
        byte b9 = this.f18803f;
        if (b9 == 1) {
            return true;
        }
        if (b9 == 0) {
            return false;
        }
        this.f18803f = (byte) 1;
        return true;
    }

    @Override // com.google.protobuf.AbstractC1777c
    public final boolean equals(Object obj) {
        if (obj != this) {
            if (!(obj instanceof ScsVisionResponse)) {
                return super.equals(obj);
            }
            ScsVisionResponse scsVisionResponse = (ScsVisionResponse) obj;
            int i11 = this.f18801d;
            if (((i11 & 1) != 0) != ((scsVisionResponse.f18801d & 1) != 0) || (((i11 & 1) != 0 && !m10032R().equals(scsVisionResponse.m10032R())) || !this.f7740b.equals(scsVisionResponse.f7740b))) {
                return false;
            }
        }
        return true;
    }

    @Override // com.google.protobuf.AbstractC1880k6, com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: f */
    public final void mo3884f(AbstractC1993u abstractC1993u) {
        if ((this.f18801d & 1) != 0) {
            abstractC1993u.mo4571B(1, m10032R());
        }
        this.f7740b.mo3884f(abstractC1993u);
    }

    @Override // com.google.protobuf.AbstractC1777c
    public final int hashCode() {
        int i11 = this.memoizedHashCode;
        if (i11 != 0) {
            return i11;
        }
        int iHashCode = AbstractC6788y.f29523g.hashCode() + 779;
        if ((this.f18801d & 1) != 0) {
            iHashCode = AbstractC8471a.m17540a(iHashCode, 37, 1, 53) + m10032R().hashCode();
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
        int iMo3885k = this.f7740b.mo3885k() + ((this.f18801d & 1) != 0 ? AbstractC1993u.m4640h(1, m10032R()) : 0);
        this.f7468a = iMo3885k;
        return iMo3885k;
    }

    @Override // com.google.protobuf.AbstractC1777c, com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: q */
    public final InterfaceC1858i8 mo3886q() {
        return f18800s.mo3883d();
    }

    @Override // com.google.protobuf.AbstractC1880k6, com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: v */
    public final InterfaceC2026w8 mo3887v() {
        return f18799H;
    }

    @Override // com.google.protobuf.InterfaceC1882k8, com.google.protobuf.InterfaceC1906m8
    /* JADX INFO: renamed from: a */
    public final InterfaceC1870j8 mo3881a() {
        return f18800s;
    }
}
