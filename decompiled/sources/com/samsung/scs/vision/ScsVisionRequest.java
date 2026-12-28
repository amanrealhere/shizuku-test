package com.samsung.scs.vision;

import com.google.protobuf.AbstractC1752a;
import com.google.protobuf.AbstractC1777c;
import com.google.protobuf.AbstractC1993u;
import com.google.protobuf.AbstractC2048y6;
import com.google.protobuf.C1964r6;
import com.google.protobuf.C2001u7;
import com.google.protobuf.GeneratedMessageV3;
import com.google.protobuf.InterfaceC1858i8;
import com.google.protobuf.InterfaceC1870j8;
import com.google.protobuf.InterfaceC2026w8;
import p291ln.AbstractC6788y;
import p291ln.C6752b0;
import p291ln.C6759f;
import p291ln.C6764h0;
import p291ln.C6765i;
import p291ln.C6772l0;
import p291ln.C6777o;
import p291ln.C6778o0;
import p291ln.C6786w;
import p291ln.C6789z;
import p291ln.EnumC6754c0;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes2.dex */
public final class ScsVisionRequest extends GeneratedMessageV3 {

    /* JADX INFO: renamed from: H */
    public static final C6789z f18794H;

    /* JADX INFO: renamed from: s */
    public static final ScsVisionRequest f18795s;

    /* JADX INFO: renamed from: d */
    public int f18796d;

    /* JADX INFO: renamed from: e */
    public Object f18797e;

    /* JADX INFO: renamed from: f */
    public byte f18798f;

    static {
        ScsVisionRequest scsVisionRequest = new ScsVisionRequest();
        scsVisionRequest.f18796d = 0;
        scsVisionRequest.f18798f = (byte) -1;
        f18795s = scsVisionRequest;
        f18794H = new C6789z();
    }

    @Override // com.google.protobuf.AbstractC1777c
    /* JADX INFO: renamed from: A */
    public final AbstractC1752a mo3886q() {
        return f18795s.mo3883d();
    }

    @Override // com.google.protobuf.GeneratedMessageV3
    /* JADX INFO: renamed from: P */
    public final C1964r6 mo3851J() {
        C1964r6 c1964r6 = AbstractC6788y.f29518b;
        c1964r6.m4560d(ScsVisionRequest.class, C6752b0.class);
        return c1964r6;
    }

    @Override // com.google.protobuf.GeneratedMessageV3
    /* JADX INFO: renamed from: Q */
    public final AbstractC1752a mo3853Q(C2001u7 c2001u7) {
        C6752b0 c6752b0 = new C6752b0(c2001u7);
        c6752b0.f29384s = 0;
        return c6752b0;
    }

    /* JADX INFO: renamed from: R */
    public final boolean m10022R() {
        if (this.f18796d == 3) {
            return ((Boolean) this.f18797e).booleanValue();
        }
        return false;
    }

    /* JADX INFO: renamed from: S */
    public final C6759f m10023S() {
        return this.f18796d == 6 ? (C6759f) this.f18797e : C6759f.f29396Q;
    }

    /* JADX INFO: renamed from: T */
    public final C6765i m10024T() {
        return this.f18796d == 1 ? (C6765i) this.f18797e : C6765i.f29436M;
    }

    /* JADX INFO: renamed from: U */
    public final C6777o m10025U() {
        return this.f18796d == 5 ? (C6777o) this.f18797e : C6777o.f29480H;
    }

    /* JADX INFO: renamed from: V */
    public final C6786w m10026V() {
        return this.f18796d == 4 ? (C6786w) this.f18797e : C6786w.f29506Q;
    }

    /* JADX INFO: renamed from: W */
    public final C6764h0 m10027W() {
        return this.f18796d == 10 ? (C6764h0) this.f18797e : C6764h0.f29425Y;
    }

    /* JADX INFO: renamed from: X */
    public final C6772l0 m10028X() {
        return this.f18796d == 11 ? (C6772l0) this.f18797e : C6772l0.f29461X;
    }

    /* JADX INFO: renamed from: Y */
    public final EnumC6754c0 m10029Y() {
        int i11 = this.f18796d;
        if (i11 == 10) {
            return EnumC6754c0.SKETCH_GUIDED_EDITING;
        }
        if (i11 == 11) {
            return EnumC6754c0.SKETCH_TO_IMAGE;
        }
        switch (i11) {
            case 0:
                return EnumC6754c0.TYPE_NOT_SET;
            case 1:
                return EnumC6754c0.EDITING;
            case 2:
                return EnumC6754c0.UPSCALING;
            case 3:
                return EnumC6754c0.CANCEL;
            case 4:
                return EnumC6754c0.SCRIBBLING;
            case 5:
                return EnumC6754c0.PORTRAIT;
            case 6:
                return EnumC6754c0.DRAWING;
            default:
                return null;
        }
    }

    /* JADX INFO: renamed from: Z */
    public final C6778o0 m10030Z() {
        return this.f18796d == 2 ? (C6778o0) this.f18797e : C6778o0.f29486L;
    }

    @Override // com.google.protobuf.InterfaceC1882k8, com.google.protobuf.InterfaceC1906m8
    /* JADX INFO: renamed from: a */
    public final AbstractC1777c mo3881a() {
        return f18795s;
    }

    @Override // com.google.protobuf.AbstractC1777c, com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: a0, reason: merged with bridge method [inline-methods] */
    public final C6752b0 mo3883d() {
        if (this == f18795s) {
            return new C6752b0();
        }
        C6752b0 c6752b0 = new C6752b0();
        c6752b0.m14889z0(this);
        return c6752b0;
    }

    @Override // com.google.protobuf.AbstractC2047y5, com.google.protobuf.InterfaceC1882k8
    /* JADX INFO: renamed from: b */
    public final boolean mo3882b() {
        byte b9 = this.f18798f;
        if (b9 == 1) {
            return true;
        }
        if (b9 == 0) {
            return false;
        }
        this.f18798f = (byte) 1;
        return true;
    }

    @Override // com.google.protobuf.AbstractC1777c
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ScsVisionRequest)) {
            return super.equals(obj);
        }
        ScsVisionRequest scsVisionRequest = (ScsVisionRequest) obj;
        if (!m10029Y().equals(scsVisionRequest.m10029Y())) {
            return false;
        }
        int i11 = this.f18796d;
        if (i11 != 10) {
            if (i11 != 11) {
                switch (i11) {
                    case 1:
                        if (!m10024T().equals(scsVisionRequest.m10024T())) {
                            return false;
                        }
                        break;
                    case 2:
                        if (!m10030Z().equals(scsVisionRequest.m10030Z())) {
                            return false;
                        }
                        break;
                    case 3:
                        if (m10022R() != scsVisionRequest.m10022R()) {
                            return false;
                        }
                        break;
                    case 4:
                        if (!m10026V().equals(scsVisionRequest.m10026V())) {
                            return false;
                        }
                        break;
                    case 5:
                        if (!m10025U().equals(scsVisionRequest.m10025U())) {
                            return false;
                        }
                        break;
                    case 6:
                        if (!m10023S().equals(scsVisionRequest.m10023S())) {
                            return false;
                        }
                        break;
                }
            } else if (!m10028X().equals(scsVisionRequest.m10028X())) {
                return false;
            }
        } else if (!m10027W().equals(scsVisionRequest.m10027W())) {
            return false;
        }
        return this.f7740b.equals(scsVisionRequest.f7740b);
    }

    @Override // com.google.protobuf.AbstractC1880k6, com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: f */
    public final void mo3884f(AbstractC1993u abstractC1993u) {
        if (this.f18796d == 1) {
            abstractC1993u.mo4571B(1, (C6765i) this.f18797e);
        }
        if (this.f18796d == 2) {
            abstractC1993u.mo4571B(2, (C6778o0) this.f18797e);
        }
        if (this.f18796d == 3) {
            abstractC1993u.mo4587r(3, ((Boolean) this.f18797e).booleanValue());
        }
        if (this.f18796d == 4) {
            abstractC1993u.mo4571B(4, (C6786w) this.f18797e);
        }
        if (this.f18796d == 5) {
            abstractC1993u.mo4571B(5, (C6777o) this.f18797e);
        }
        if (this.f18796d == 6) {
            abstractC1993u.mo4571B(6, (C6759f) this.f18797e);
        }
        if (this.f18796d == 10) {
            abstractC1993u.mo4571B(10, (C6764h0) this.f18797e);
        }
        if (this.f18796d == 11) {
            abstractC1993u.mo4571B(11, (C6772l0) this.f18797e);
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
        int iHashCode2 = AbstractC6788y.f29517a.hashCode() + 779;
        int i12 = this.f18796d;
        if (i12 == 10) {
            iM17540a = AbstractC8471a.m17540a(iHashCode2, 37, 10, 53);
            iHashCode = m10027W().hashCode();
        } else if (i12 != 11) {
            switch (i12) {
                case 1:
                    iM17540a = AbstractC8471a.m17540a(iHashCode2, 37, 1, 53);
                    iHashCode = m10024T().hashCode();
                    break;
                case 2:
                    iM17540a = AbstractC8471a.m17540a(iHashCode2, 37, 2, 53);
                    iHashCode = m10030Z().hashCode();
                    break;
                case 3:
                    iM17540a = AbstractC8471a.m17540a(iHashCode2, 37, 3, 53);
                    iHashCode = AbstractC2048y6.m4761b(m10022R());
                    break;
                case 4:
                    iM17540a = AbstractC8471a.m17540a(iHashCode2, 37, 4, 53);
                    iHashCode = m10026V().hashCode();
                    break;
                case 5:
                    iM17540a = AbstractC8471a.m17540a(iHashCode2, 37, 5, 53);
                    iHashCode = m10025U().hashCode();
                    break;
                case 6:
                    iM17540a = AbstractC8471a.m17540a(iHashCode2, 37, 6, 53);
                    iHashCode = m10023S().hashCode();
                    break;
            }
        } else {
            iM17540a = AbstractC8471a.m17540a(iHashCode2, 37, 11, 53);
            iHashCode = m10028X().hashCode();
        }
        iHashCode2 = iM17540a + iHashCode;
        int iHashCode3 = this.f7740b.hashCode() + (iHashCode2 * 29);
        this.memoizedHashCode = iHashCode3;
        return iHashCode3;
    }

    @Override // com.google.protobuf.AbstractC1880k6, com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: k */
    public final int mo3885k() {
        int i11 = this.f7468a;
        if (i11 != -1) {
            return i11;
        }
        int iM4640h = this.f18796d == 1 ? AbstractC1993u.m4640h(1, (C6765i) this.f18797e) : 0;
        if (this.f18796d == 2) {
            iM4640h += AbstractC1993u.m4640h(2, (C6778o0) this.f18797e);
        }
        if (this.f18796d == 3) {
            ((Boolean) this.f18797e).getClass();
            iM4640h += AbstractC1993u.m4635c(3);
        }
        if (this.f18796d == 4) {
            iM4640h += AbstractC1993u.m4640h(4, (C6786w) this.f18797e);
        }
        if (this.f18796d == 5) {
            iM4640h += AbstractC1993u.m4640h(5, (C6777o) this.f18797e);
        }
        if (this.f18796d == 6) {
            iM4640h += AbstractC1993u.m4640h(6, (C6759f) this.f18797e);
        }
        if (this.f18796d == 10) {
            iM4640h += AbstractC1993u.m4640h(10, (C6764h0) this.f18797e);
        }
        if (this.f18796d == 11) {
            iM4640h += AbstractC1993u.m4640h(11, (C6772l0) this.f18797e);
        }
        int iMo3885k = this.f7740b.mo3885k() + iM4640h;
        this.f7468a = iMo3885k;
        return iMo3885k;
    }

    @Override // com.google.protobuf.AbstractC1777c, com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: q */
    public final InterfaceC1858i8 mo3886q() {
        return f18795s.mo3883d();
    }

    @Override // com.google.protobuf.AbstractC1880k6, com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: v */
    public final InterfaceC2026w8 mo3887v() {
        return f18794H;
    }

    @Override // com.google.protobuf.InterfaceC1882k8, com.google.protobuf.InterfaceC1906m8
    /* JADX INFO: renamed from: a */
    public final InterfaceC1870j8 mo3881a() {
        return f18795s;
    }
}
