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
import p291ln.C6749a;
import p291ln.C6751b;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes2.dex */
public final class DataResponse extends GeneratedMessageV3 {

    /* JADX INFO: renamed from: M */
    public static final DataResponse f18778M;

    /* JADX INFO: renamed from: Q */
    public static final C6749a f18779Q;

    /* JADX INFO: renamed from: H */
    public volatile String f18780H;

    /* JADX INFO: renamed from: L */
    public byte f18781L;

    /* JADX INFO: renamed from: d */
    public int f18782d;

    /* JADX INFO: renamed from: e */
    public Image f18783e;

    /* JADX INFO: renamed from: f */
    public Image f18784f;

    /* JADX INFO: renamed from: s */
    public int f18785s;

    static {
        DataResponse dataResponse = new DataResponse();
        dataResponse.f18785s = 0;
        dataResponse.f18780H = "";
        dataResponse.f18781L = (byte) -1;
        dataResponse.f18780H = "";
        f18778M = dataResponse;
        f18779Q = new C6749a();
    }

    @Override // com.google.protobuf.AbstractC1777c
    /* JADX INFO: renamed from: A */
    public final AbstractC1752a mo3886q() {
        return f18778M.mo3883d();
    }

    @Override // com.google.protobuf.GeneratedMessageV3
    /* JADX INFO: renamed from: P */
    public final C1964r6 mo3851J() {
        C1964r6 c1964r6 = AbstractC6788y.f29538v;
        c1964r6.m4560d(DataResponse.class, C6751b.class);
        return c1964r6;
    }

    @Override // com.google.protobuf.GeneratedMessageV3
    /* JADX INFO: renamed from: Q */
    public final AbstractC1752a mo3853Q(C2001u7 c2001u7) {
        C6751b c6751b = new C6751b(c2001u7);
        c6751b.f29374Y = "";
        return c6751b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: R */
    public final String m10010R() {
        String str = this.f18780H;
        if (str != 0) {
            return str;
        }
        String strM3836D = ((ByteString) str).m3836D();
        this.f18780H = strM3836D;
        return strM3836D;
    }

    /* JADX INFO: renamed from: S */
    public final Image m10011S() {
        Image image = this.f18784f;
        return image == null ? Image.f18786M : image;
    }

    /* JADX INFO: renamed from: T */
    public final Image m10012T() {
        Image image = this.f18783e;
        return image == null ? Image.f18786M : image;
    }

    /* JADX INFO: renamed from: U */
    public final boolean m10013U() {
        return (this.f18782d & 8) != 0;
    }

    /* JADX INFO: renamed from: V */
    public final boolean m10014V() {
        return (this.f18782d & 4) != 0;
    }

    /* JADX INFO: renamed from: W */
    public final boolean m10015W() {
        return (this.f18782d & 2) != 0;
    }

    @Override // com.google.protobuf.AbstractC1777c, com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: X, reason: merged with bridge method [inline-methods] */
    public final C6751b mo3883d() {
        if (this == f18778M) {
            return new C6751b();
        }
        C6751b c6751b = new C6751b();
        c6751b.m14877t0(this);
        return c6751b;
    }

    @Override // com.google.protobuf.InterfaceC1882k8, com.google.protobuf.InterfaceC1906m8
    /* JADX INFO: renamed from: a */
    public final AbstractC1777c mo3881a() {
        return f18778M;
    }

    @Override // com.google.protobuf.AbstractC2047y5, com.google.protobuf.InterfaceC1882k8
    /* JADX INFO: renamed from: b */
    public final boolean mo3882b() {
        byte b9 = this.f18781L;
        if (b9 == 1) {
            return true;
        }
        if (b9 == 0) {
            return false;
        }
        this.f18781L = (byte) 1;
        return true;
    }

    @Override // com.google.protobuf.AbstractC1777c
    public final boolean equals(Object obj) {
        if (obj != this) {
            if (!(obj instanceof DataResponse)) {
                return super.equals(obj);
            }
            DataResponse dataResponse = (DataResponse) obj;
            int i11 = this.f18782d;
            if (((i11 & 1) != 0) != ((dataResponse.f18782d & 1) != 0) || (((i11 & 1) != 0 && !m10012T().equals(dataResponse.m10012T())) || m10015W() != dataResponse.m10015W() || ((m10015W() && !m10011S().equals(dataResponse.m10011S())) || m10014V() != dataResponse.m10014V() || ((m10014V() && this.f18785s != dataResponse.f18785s) || m10013U() != dataResponse.m10013U() || ((m10013U() && !m10010R().equals(dataResponse.m10010R())) || !this.f7740b.equals(dataResponse.f7740b)))))) {
                return false;
            }
        }
        return true;
    }

    @Override // com.google.protobuf.AbstractC1880k6, com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: f */
    public final void mo3884f(AbstractC1993u abstractC1993u) {
        if ((this.f18782d & 1) != 0) {
            abstractC1993u.mo4571B(1, m10012T());
        }
        if ((this.f18782d & 4) != 0) {
            abstractC1993u.mo4595z(2, this.f18785s);
        }
        if ((this.f18782d & 2) != 0) {
            abstractC1993u.mo4571B(3, m10011S());
        }
        if ((this.f18782d & 8) != 0) {
            AbstractC1880k6.m4221M(abstractC1993u, 10, this.f18780H);
        }
        this.f7740b.mo3884f(abstractC1993u);
    }

    @Override // com.google.protobuf.AbstractC1777c
    public final int hashCode() {
        int i11 = this.memoizedHashCode;
        if (i11 != 0) {
            return i11;
        }
        int iHashCode = AbstractC6788y.f29537u.hashCode() + 779;
        if ((this.f18782d & 1) != 0) {
            iHashCode = AbstractC8471a.m17540a(iHashCode, 37, 1, 53) + m10012T().hashCode();
        }
        if (m10015W()) {
            iHashCode = AbstractC8471a.m17540a(iHashCode, 37, 3, 53) + m10011S().hashCode();
        }
        if (m10014V()) {
            iHashCode = AbstractC8471a.m17540a(iHashCode, 37, 2, 53) + this.f18785s;
        }
        if (m10013U()) {
            iHashCode = AbstractC8471a.m17540a(iHashCode, 37, 10, 53) + m10010R().hashCode();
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
        int iM4640h = (this.f18782d & 1) != 0 ? AbstractC1993u.m4640h(1, m10012T()) : 0;
        if ((this.f18782d & 4) != 0) {
            iM4640h += AbstractC1993u.m4638f(2, this.f18785s);
        }
        if ((this.f18782d & 2) != 0) {
            iM4640h += AbstractC1993u.m4640h(3, m10011S());
        }
        if ((this.f18782d & 8) != 0) {
            iM4640h += AbstractC1880k6.m4217F(10, this.f18780H);
        }
        int iMo3885k = this.f7740b.mo3885k() + iM4640h;
        this.f7468a = iMo3885k;
        return iMo3885k;
    }

    @Override // com.google.protobuf.AbstractC1777c, com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: q */
    public final InterfaceC1858i8 mo3886q() {
        return f18778M.mo3883d();
    }

    @Override // com.google.protobuf.AbstractC1880k6, com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: v */
    public final InterfaceC2026w8 mo3887v() {
        return f18779Q;
    }

    @Override // com.google.protobuf.InterfaceC1882k8, com.google.protobuf.InterfaceC1906m8
    /* JADX INFO: renamed from: a */
    public final InterfaceC1870j8 mo3881a() {
        return f18778M;
    }
}
