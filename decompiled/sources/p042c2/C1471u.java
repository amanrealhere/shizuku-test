package p042c2;

import android.graphics.Paint;
import com.samsung.android.sesl.token.SeslTokenColorPrimitives;
import kotlin.jvm.functions.Function1;
import p003a2.AbstractC0055s0;
import p003a2.C0040l;
import p003a2.InterfaceC0035i0;
import p004a3.C0080h;
import p008a7.C0138j0;
import p081d2.C3790r;
import p135f1.AbstractC4518k;
import p208i2.C5612i;
import p299m1.AbstractC7044d0;
import p299m1.C7064p;
import p299m1.InterfaceC7062n;
import p364p1.C8100b;
import p403qr.C8626f1;
import p492v0.C10629d;

/* JADX INFO: renamed from: c2.u */
/* JADX INFO: loaded from: classes.dex */
public final class C1471u extends AbstractC1440j1 {

    /* JADX INFO: renamed from: C2 */
    public static final C8626f1 f5943C2;

    /* JADX INFO: renamed from: A2 */
    public final C1488z1 f5944A2;

    /* JADX INFO: renamed from: B2 */
    public C1468t f5945B2;

    static {
        C8626f1 c8626f1M15266e = AbstractC7044d0.m15266e();
        c8626f1M15266e.m17736u(C7064p.f30207d);
        ((Paint) c8626f1M15266e.f36354b).setStrokeWidth(1.0f);
        c8626f1M15266e.m17741z(1);
        f5943C2 = c8626f1M15266e;
    }

    public C1471u(C1433h0 c1433h0) {
        super(c1433h0);
        C1488z1 c1488z1 = new C1488z1();
        c1488z1.f22177d = 0;
        this.f5944A2 = c1488z1;
        c1488z1.f22168H = this;
        this.f5945B2 = c1433h0.f5751c != null ? new C1468t(this) : null;
    }

    @Override // p042c2.AbstractC1440j1
    /* JADX INFO: renamed from: B0 */
    public final AbstractC4518k mo3073B0() {
        return this.f5944A2;
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00a4 A[PHI: r3
      0x00a4: PHI (r3v3 c2.s) = (r3v2 c2.s), (r3v4 c2.s), (r3v4 c2.s), (r3v4 c2.s) binds: [B:29:0x005a, B:35:0x0090, B:37:0x0099, B:40:0x009f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:44:0x00a9 A[LOOP:0: B:28:0x0052->B:44:0x00a9, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:48:0x00ab A[SYNTHETIC] */
    @Override // p042c2.AbstractC1440j1
    /* JADX INFO: renamed from: G0 */
    public final void mo3215G0(C1420d c1420d, long j11, C1465s c1465s, boolean z9, boolean z11) {
        boolean z12;
        boolean z13;
        long j12 = j11;
        C1465s c1465s2 = c1465s;
        int i11 = c1420d.f5700a;
        boolean z14 = false;
        C1433h0 c1433h0 = this.f5812X;
        switch (i11) {
            case 1:
                z12 = true;
                break;
            default:
                C5612i c5612iM3180p = c1433h0.m3180p();
                z12 = !(c5612iM3180p != null && c5612iM3180p.f25617c);
                break;
        }
        if (z12) {
            if (m3230W0(j12)) {
                z13 = z11;
            } else {
                if (z9) {
                    float fM3242s0 = m3242s0(j12, m3210A0());
                    if (!Float.isInfinite(fM3242s0) && !Float.isNaN(fM3242s0)) {
                        z13 = false;
                    }
                }
                z13 = z11;
            }
            z14 = true;
        } else {
            z13 = z11;
        }
        if (z14) {
            int i12 = c1465s2.f5906c;
            C10629d c10629dM3186v = c1433h0.m3186v();
            int i13 = c10629dM3186v.f42457c;
            if (i13 > 0) {
                Object[] objArr = c10629dM3186v.f42455a;
                int i14 = i13 - 1;
                while (true) {
                    C1433h0 c1433h1 = (C1433h0) objArr[i14];
                    if (c1433h1.m3151F()) {
                        switch (c1420d.f5700a) {
                            case 1:
                                c1433h1.m3188x(j12, c1465s2, z9, z13);
                                break;
                            default:
                                C0138j0 c0138j0 = c1433h1.f5763p2;
                                ((AbstractC1440j1) c0138j0.f387d).m3214F0(AbstractC1440j1.f5810z2, ((AbstractC1440j1) c0138j0.f387d).m3247y0(j12), c1465s2, true, z13);
                                c1465s2 = c1465s;
                                break;
                        }
                        long jM3292e = c1465s2.m3292e();
                        if (Float.intBitsToFloat((int) (jM3292e >> 32)) >= 0.0f || ((int) (jM3292e & SeslTokenColorPrimitives.basic_token_gray_white)) == 0) {
                            i14--;
                            if (i14 >= 0) {
                                j12 = j11;
                            }
                        } else if (c1465s2.f5908e) {
                            c1465s2.f5906c = c1465s2.f5907d - 1;
                            i14--;
                            if (i14 >= 0) {
                                j12 = j11;
                            }
                        }
                    } else {
                        i14--;
                        if (i14 >= 0) {
                            j12 = j11;
                        }
                    }
                }
            }
            c1465s2.f5906c = i12;
        }
    }

    @Override // p042c2.AbstractC1440j1
    /* JADX INFO: renamed from: O0 */
    public final void mo3074O0(InterfaceC7062n interfaceC7062n, C8100b c8100b) {
        C1433h0 c1433h0 = this.f5812X;
        InterfaceC1464r1 interfaceC1464r1M3248a = AbstractC1442k0.m3248a(c1433h0);
        C10629d c10629dM3186v = c1433h0.m3186v();
        int i11 = c10629dM3186v.f42457c;
        if (i11 > 0) {
            Object[] objArr = c10629dM3186v.f42455a;
            int i12 = 0;
            do {
                C1433h0 c1433h1 = (C1433h0) objArr[i12];
                if (c1433h1.m3151F()) {
                    c1433h1.m3175j(interfaceC7062n, c8100b);
                }
                i12++;
            } while (i12 < i11);
        }
        if (((C3790r) interfaceC1464r1M3248a).getShowLayoutBounds()) {
            m3244u0(interfaceC7062n, f5943C2);
        }
    }

    @Override // p003a2.InterfaceC0032h0
    /* JADX INFO: renamed from: R */
    public final int mo90R(int i11) {
        C0080h c0080hM3183s = this.f5812X.m3183s();
        InterfaceC0035i0 interfaceC0035i0M257A = c0080hM3183s.m257A();
        C1433h0 c1433h0 = (C1433h0) c0080hM3183s.f202b;
        return interfaceC0035i0M257A.mo99f((AbstractC1440j1) c1433h0.f5763p2.f387d, c1433h0.m3178n(), i11);
    }

    @Override // p003a2.AbstractC0055s0
    /* JADX INFO: renamed from: a0 */
    public final void mo108a0(long j11, float f11, Function1 function1) {
        m3223P0(j11, f11, function1);
        if (this.f5954s) {
            return;
        }
        m3222N0();
        this.f5812X.f5764q2.f5926r.m3280j0();
    }

    @Override // p003a2.InterfaceC0032h0
    /* JADX INFO: renamed from: d */
    public final int mo91d(int i11) {
        C0080h c0080hM3183s = this.f5812X.m3183s();
        InterfaceC0035i0 interfaceC0035i0M257A = c0080hM3183s.m257A();
        C1433h0 c1433h0 = (C1433h0) c0080hM3183s.f202b;
        return interfaceC0035i0M257A.mo100h((AbstractC1440j1) c1433h0.f5763p2.f387d, c1433h0.m3178n(), i11);
    }

    @Override // p042c2.AbstractC1475v0
    /* JADX INFO: renamed from: d0 */
    public final int mo3076d0(C0040l c0040l) {
        C1468t c1468t = this.f5945B2;
        if (c1468t != null) {
            return c1468t.mo3076d0(c0040l);
        }
        C1460q0 c1460q0 = this.f5812X.f5764q2.f5926r;
        C1436i0 c1436i0 = c1460q0.f5885l2;
        if (!c1460q0.f5877X) {
            C1466s0 c1466s0 = c1460q0.f5898x2;
            if (c1466s0.f5911c == EnumC1421d0.Measuring) {
                c1436i0.f5791f = true;
                if (c1436i0.f5787b) {
                    c1466s0.f5913e = true;
                    c1466s0.f5914f = true;
                }
            } else {
                c1436i0.f5792g = true;
            }
        }
        c1460q0.mo3070g().f5949H = true;
        c1460q0.mo3066H();
        c1460q0.mo3070g().f5949H = false;
        Integer num = (Integer) c1436i0.f5794i.get(c0040l);
        if (num != null) {
            return num.intValue();
        }
        return Integer.MIN_VALUE;
    }

    @Override // p003a2.InterfaceC0032h0
    /* JADX INFO: renamed from: w */
    public final int mo92w(int i11) {
        C0080h c0080hM3183s = this.f5812X.m3183s();
        InterfaceC0035i0 interfaceC0035i0M257A = c0080hM3183s.m257A();
        C1433h0 c1433h0 = (C1433h0) c0080hM3183s.f202b;
        return interfaceC0035i0M257A.mo97b((AbstractC1440j1) c1433h0.f5763p2.f387d, c1433h0.m3178n(), i11);
    }

    @Override // p042c2.AbstractC1440j1
    /* JADX INFO: renamed from: w0 */
    public final void mo3077w0() {
        if (this.f5945B2 == null) {
            this.f5945B2 = new C1468t(this);
        }
    }

    @Override // p003a2.InterfaceC0032h0
    /* JADX INFO: renamed from: x */
    public final int mo93x(int i11) {
        C0080h c0080hM3183s = this.f5812X.m3183s();
        InterfaceC0035i0 interfaceC0035i0M257A = c0080hM3183s.m257A();
        C1433h0 c1433h0 = (C1433h0) c0080hM3183s.f202b;
        return interfaceC0035i0M257A.mo98d((AbstractC1440j1) c1433h0.f5763p2.f387d, c1433h0.m3178n(), i11);
    }

    @Override // p003a2.InterfaceC0032h0
    /* JADX INFO: renamed from: z */
    public final AbstractC0055s0 mo94z(long j11) {
        m135c0(j11);
        C1433h0 c1433h0 = this.f5812X;
        C10629d c10629dM3187w = c1433h0.m3187w();
        int i11 = c10629dM3187w.f42457c;
        if (i11 > 0) {
            Object[] objArr = c10629dM3187w.f42455a;
            int i12 = 0;
            do {
                ((C1433h0) objArr[i12]).f5764q2.f5926r.f5875Q = EnumC1427f0.NotUsed;
                i12++;
            } while (i12 < i11);
        }
        m3225R0(c1433h0.f5745V1.mo56a(this, c1433h0.m3178n(), j11));
        m3221M0();
        return this;
    }

    @Override // p042c2.AbstractC1440j1
    /* JADX INFO: renamed from: z0 */
    public final AbstractC1478w0 mo3078z0() {
        return this.f5945B2;
    }
}
