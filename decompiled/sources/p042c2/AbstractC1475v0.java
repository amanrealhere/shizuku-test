package p042c2;

import com.samsung.android.sesl.token.SeslTokenColorPrimitives;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7329l;
import p003a2.AbstractC0055s0;
import p003a2.C0026f0;
import p003a2.C0040l;
import p003a2.InterfaceC0037j0;
import p003a2.InterfaceC0039k0;
import p003a2.InterfaceC0052r;
import p040c0.C1275f;
import p081d2.C3790r;
import p578y9.AbstractC12687ve;
import p600z.AbstractC12934d0;
import p600z.C12953t;

/* JADX INFO: renamed from: c2.v0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1475v0 extends AbstractC0055s0 implements InterfaceC1418c1, InterfaceC0039k0 {

    /* JADX INFO: renamed from: H */
    public boolean f5949H;

    /* JADX INFO: renamed from: L */
    public final C0026f0 f5950L = new C0026f0(0, this);

    /* JADX INFO: renamed from: M */
    public C12953t f5951M;

    /* JADX INFO: renamed from: Q */
    public C12953t f5952Q;

    /* JADX INFO: renamed from: f */
    public boolean f5953f;

    /* JADX INFO: renamed from: s */
    public boolean f5954s;

    /* JADX INFO: renamed from: n0 */
    public static void m3313n0(AbstractC1440j1 abstractC1440j1) {
        C1436i0 c1436i0;
        AbstractC1440j1 abstractC1440j2 = abstractC1440j1.f5813Y;
        C1433h0 c1433h0 = abstractC1440j1.f5812X;
        if (!AbstractC6405j.m14274b(abstractC1440j2 != null ? abstractC1440j2.f5812X : null, c1433h0)) {
            c1433h0.f5764q2.f5926r.f5885l2.m3196f();
            return;
        }
        InterfaceC1408a interfaceC1408aMo3071i = c1433h0.f5764q2.f5926r.mo3071i();
        if (interfaceC1408aMo3071i == null || (c1436i0 = ((C1460q0) interfaceC1408aMo3071i).f5885l2) == null) {
            return;
        }
        c1436i0.m3196f();
    }

    @Override // p003a2.InterfaceC0042m
    /* JADX INFO: renamed from: M */
    public boolean mo111M() {
        return false;
    }

    @Override // p042c2.InterfaceC1418c1
    /* JADX INFO: renamed from: O */
    public final void mo3105O(boolean z9) {
        this.f5953f = z9;
    }

    @Override // p003a2.AbstractC0055s0
    /* JADX INFO: renamed from: S */
    public final int mo107S(C0040l c0040l) {
        int iMo3076d0;
        if (mo3233i0() && (iMo3076d0 = mo3076d0(c0040l)) != Integer.MIN_VALUE) {
            return iMo3076d0 + ((int) (this.f108e & SeslTokenColorPrimitives.basic_token_gray_white));
        }
        return Integer.MIN_VALUE;
    }

    /* JADX INFO: renamed from: d0 */
    public abstract int mo3076d0(C0040l c0040l);

    /* JADX INFO: renamed from: f0 */
    public final void m3314f0(C1476v1 c1476v1) {
        long j11;
        long j12;
        long j13;
        Object obj;
        Object obj2;
        Object obj3;
        AbstractC1475v0 abstractC1475v0Mo3236l0;
        C1470t1 snapshotObserver;
        Object[] objArr;
        float[] fArr;
        long[] jArr;
        long[] jArr2;
        long j14;
        int i11;
        int i12;
        float f11;
        int i13;
        int i14;
        int i15;
        if (this.f5949H || c1476v1.f5955a.mo103c() == null) {
            return;
        }
        C12953t c12953t = this.f5952Q;
        if (c12953t == null) {
            c12953t = new C12953t();
            this.f5952Q = c12953t;
        }
        C12953t c12953t2 = this.f5951M;
        if (c12953t2 == null) {
            c12953t2 = new C12953t();
            this.f5951M = c12953t2;
        }
        Object[] objArr2 = c12953t2.f47902b;
        float[] fArr2 = c12953t2.f47903c;
        long[] jArr3 = c12953t2.f47901a;
        int length = jArr3.length - 2;
        int i16 = 8;
        if (length >= 0) {
            int i17 = 0;
            j11 = 255;
            j12 = 128;
            while (true) {
                long j15 = jArr3[i17];
                j13 = -9187201950435737472L;
                if ((((~j15) << 7) & j15 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i18 = 8 - ((~(i17 - length)) >>> 31);
                    int i19 = 0;
                    while (i19 < i18) {
                        if ((j15 & 255) < 128) {
                            int i21 = (i17 << 3) + i19;
                            Object obj4 = objArr2[i21];
                            float f12 = fArr2[i21];
                            int iHashCode = (obj4 != null ? obj4.hashCode() : 0) * (-862048943);
                            int i22 = iHashCode ^ (iHashCode << 16);
                            int i23 = i22 >>> 7;
                            int i24 = i22 & 127;
                            int i25 = c12953t.f47904d;
                            int i26 = i23 & i25;
                            int i27 = 0;
                            while (true) {
                                long[] jArr4 = c12953t.f47901a;
                                int i28 = i26 >> 3;
                                int i29 = (i26 & 7) << 3;
                                long j16 = jArr4[i28] >>> i29;
                                long j17 = jArr4[i28 + 1] << (64 - i29);
                                jArr2 = jArr3;
                                long j18 = j16 | (j17 & ((-i29) >> 63));
                                j14 = j15;
                                long j19 = i24;
                                long j21 = j18 ^ (j19 * 72340172838076673L);
                                long j22 = (j21 - 72340172838076673L) & (~j21) & (-9187201950435737472L);
                                while (j22 != 0) {
                                    int iNumberOfTrailingZeros = (i26 + (Long.numberOfTrailingZeros(j22) >> 3)) & i25;
                                    int i31 = i24;
                                    if (AbstractC6405j.m14274b(c12953t.f47902b[iNumberOfTrailingZeros], obj4)) {
                                        f11 = f12;
                                        i13 = iNumberOfTrailingZeros;
                                        i11 = i19;
                                        break;
                                    }
                                    j22 &= j22 - 1;
                                    i24 = i31;
                                }
                                int i32 = i24;
                                if ((j18 & ((~j18) << 6) & (-9187201950435737472L)) != 0) {
                                    int iM22471b = c12953t.m22471b(i23);
                                    if (c12953t.f47906f != 0 || ((c12953t.f47901a[iM22471b >> 3] >> ((iM22471b & 7) << 3)) & 255) == 254) {
                                        i11 = i19;
                                        f11 = f12;
                                    } else {
                                        int i33 = c12953t.f47904d;
                                        if (i33 <= 8 || Long.compareUnsigned(((long) c12953t.f47905e) * 32, ((long) i33) * 25) > 0) {
                                            i11 = i19;
                                            f11 = f12;
                                            int iM22420b = AbstractC12934d0.m22420b(c12953t.f47904d);
                                            long[] jArr5 = c12953t.f47901a;
                                            Object[] objArr3 = c12953t.f47902b;
                                            float[] fArr3 = c12953t.f47903c;
                                            int i34 = c12953t.f47904d;
                                            c12953t.m22473d(iM22420b);
                                            long[] jArr6 = c12953t.f47901a;
                                            Object[] objArr4 = c12953t.f47902b;
                                            float[] fArr4 = c12953t.f47903c;
                                            int i35 = c12953t.f47904d;
                                            int i36 = 0;
                                            while (i36 < i34) {
                                                if (((jArr5[i36 >> 3] >> ((i36 & 7) << 3)) & 255) < 128) {
                                                    Object obj5 = objArr3[i36];
                                                    int iHashCode2 = (obj5 != null ? obj5.hashCode() : 0) * (-862048943);
                                                    int i37 = iHashCode2 ^ (iHashCode2 << 16);
                                                    i14 = i36;
                                                    int iM22471b2 = c12953t.m22471b(i37 >>> 7);
                                                    int i38 = iM22471b2 >> 3;
                                                    int i39 = (iM22471b2 & 7) << 3;
                                                    long j23 = (jArr6[i38] & (~(255 << i39))) | (((long) (i37 & 127)) << i39);
                                                    jArr6[i38] = j23;
                                                    jArr6[(((iM22471b2 - 7) & i35) + (i35 & 7)) >> 3] = j23;
                                                    objArr4[iM22471b2] = obj5;
                                                    fArr4[iM22471b2] = fArr3[i14];
                                                } else {
                                                    i14 = i36;
                                                }
                                                i36 = i14 + 1;
                                                jArr5 = jArr5;
                                            }
                                        } else {
                                            long[] jArr7 = c12953t.f47901a;
                                            int i41 = c12953t.f47904d;
                                            Object[] objArr5 = c12953t.f47902b;
                                            float[] fArr5 = c12953t.f47903c;
                                            int i42 = 0;
                                            for (int i43 = (i41 + 7) >> 3; i42 < i43; i43 = i43) {
                                                float[] fArr6 = fArr5;
                                                long j24 = jArr7[i42] & (-9187201950435737472L);
                                                jArr7[i42] = (-72340172838076674L) & ((~j24) + (j24 >>> 7));
                                                i42++;
                                                i19 = i19;
                                                f12 = f12;
                                                fArr5 = fArr6;
                                            }
                                            float[] fArr7 = fArr5;
                                            i11 = i19;
                                            f11 = f12;
                                            int iM15707x = AbstractC7329l.m15707x(jArr7);
                                            int i44 = iM15707x - 1;
                                            jArr7[i44] = (jArr7[i44] & 72057594037927935L) | (-72057594037927936L);
                                            jArr7[iM15707x] = jArr7[0];
                                            int i45 = 0;
                                            while (i45 != i41) {
                                                int i46 = i45 >> 3;
                                                int i47 = (i45 & 7) << 3;
                                                long j25 = (jArr7[i46] >> i47) & 255;
                                                if (j25 != 128 && j25 == 254) {
                                                    Object obj6 = objArr5[i45];
                                                    int iHashCode3 = (obj6 != null ? obj6.hashCode() : 0) * (-862048943);
                                                    int i48 = iHashCode3 ^ (iHashCode3 << 16);
                                                    int i49 = i48 >>> 7;
                                                    int iM22471b3 = c12953t.m22471b(i49);
                                                    int i51 = i49 & i41;
                                                    int i52 = i41;
                                                    if (((iM22471b3 - i51) & i41) / 8 == ((i45 - i51) & i52) / 8) {
                                                        jArr7[i46] = (jArr7[i46] & (~(255 << i47))) | (((long) (i48 & 127)) << i47);
                                                        jArr7[jArr7.length - 1] = (jArr7[0] & 72057594037927935L) | Long.MIN_VALUE;
                                                        i45++;
                                                    } else {
                                                        int i53 = i45;
                                                        int i54 = iM22471b3 >> 3;
                                                        long j26 = jArr7[i54];
                                                        int i55 = (iM22471b3 & 7) << 3;
                                                        if (((j26 >> i55) & 255) == 128) {
                                                            jArr7[i54] = (j26 & (~(255 << i55))) | (((long) (i48 & 127)) << i55);
                                                            jArr7[i46] = (jArr7[i46] & (~(255 << i47))) | (128 << i47);
                                                            objArr5[iM22471b3] = objArr5[i53];
                                                            objArr5[i53] = null;
                                                            fArr7[iM22471b3] = fArr7[i53];
                                                            fArr7[i53] = 0.0f;
                                                            i15 = i53;
                                                        } else {
                                                            jArr7[i54] = (((long) (i48 & 127)) << i55) | (j26 & (~(255 << i55)));
                                                            Object obj7 = objArr5[iM22471b3];
                                                            objArr5[iM22471b3] = objArr5[i53];
                                                            objArr5[i53] = obj7;
                                                            float f13 = fArr7[iM22471b3];
                                                            fArr7[iM22471b3] = fArr7[i53];
                                                            fArr7[i53] = f13;
                                                            i15 = i53 - 1;
                                                        }
                                                        jArr7[jArr7.length - 1] = (jArr7[0] & 72057594037927935L) | Long.MIN_VALUE;
                                                        i45 = i15 + 1;
                                                    }
                                                    i41 = i52;
                                                } else {
                                                    i45++;
                                                }
                                            }
                                            c12953t.f47906f = AbstractC12934d0.m22419a(c12953t.f47904d) - c12953t.f47905e;
                                        }
                                        iM22471b = c12953t.m22471b(i23);
                                    }
                                    c12953t.f47905e++;
                                    int i56 = c12953t.f47906f;
                                    long[] jArr8 = c12953t.f47901a;
                                    int i57 = iM22471b >> 3;
                                    long j27 = jArr8[i57];
                                    int i58 = (iM22471b & 7) << 3;
                                    c12953t.f47906f = i56 - (((j27 >> i58) & 255) != 128 ? 0 : 1);
                                    int i59 = c12953t.f47904d;
                                    long j28 = ((~(255 << i58)) & j27) | (j19 << i58);
                                    jArr8[i57] = j28;
                                    jArr8[(((iM22471b - 7) & i59) + (i59 & 7)) >> 3] = j28;
                                    i13 = ~iM22471b;
                                    break;
                                }
                                i27 += 8;
                                i26 = (i26 + i27) & i25;
                                jArr3 = jArr2;
                                j15 = j14;
                                i24 = i32;
                            }
                            if (i13 < 0) {
                                i13 = ~i13;
                            }
                            c12953t.f47902b[i13] = obj4;
                            c12953t.f47903c[i13] = f11;
                            i12 = 8;
                        } else {
                            jArr2 = jArr3;
                            j14 = j15;
                            i11 = i19;
                            i12 = i16;
                        }
                        j15 = j14 >> i12;
                        i19 = i11 + 1;
                        i16 = i12;
                        fArr2 = fArr2;
                        objArr2 = objArr2;
                        jArr3 = jArr2;
                    }
                    objArr = objArr2;
                    fArr = fArr2;
                    jArr = jArr3;
                    obj = null;
                    if (i18 != i16) {
                        break;
                    }
                } else {
                    objArr = objArr2;
                    fArr = fArr2;
                    jArr = jArr3;
                    obj = null;
                }
                if (i17 == length) {
                    break;
                }
                i17++;
                fArr2 = fArr;
                objArr2 = objArr;
                jArr3 = jArr;
                i16 = 8;
            }
        } else {
            j11 = 255;
            j12 = 128;
            j13 = -9187201950435737472L;
            obj = null;
        }
        c12953t2.m22470a();
        InterfaceC1464r1 interfaceC1464r1 = mo3234j0().f5742L;
        if (interfaceC1464r1 != null && (snapshotObserver = ((C3790r) interfaceC1464r1).getSnapshotObserver()) != null) {
            snapshotObserver.m3304a(c1476v1, C1423e.f5715d, new C1275f(3, c1476v1, this));
        }
        Object[] objArr6 = c12953t2.f47902b;
        long[] jArr9 = c12953t2.f47901a;
        int length2 = jArr9.length - 2;
        if (length2 >= 0) {
            int i60 = 0;
            while (true) {
                long j29 = jArr9[i60];
                if ((((~j29) << 7) & j29 & j13) != j13) {
                    int i61 = 8 - ((~(i60 - length2)) >>> 31);
                    int i62 = 0;
                    while (i62 < i61) {
                        if ((j29 & j11) >= j12) {
                            obj3 = obj;
                        } else {
                            if (objArr6[(i60 << 3) + i62] != null) {
                                throw new ClassCastException();
                            }
                            obj3 = obj;
                            if (c12953t.m22472c(obj3) < 0 && (abstractC1475v0Mo3236l0 = mo3236l0()) != null) {
                                do {
                                    C12953t c12953t3 = abstractC1475v0Mo3236l0.f5951M;
                                    if (c12953t3 != null && c12953t3.m22472c(obj3) >= 0) {
                                        break;
                                    } else {
                                        abstractC1475v0Mo3236l0 = abstractC1475v0Mo3236l0.mo3236l0();
                                    }
                                } while (abstractC1475v0Mo3236l0 != null);
                            }
                        }
                        j29 >>= 8;
                        i62++;
                        obj = obj3;
                    }
                    obj2 = obj;
                    if (i61 != 8) {
                        break;
                    }
                } else {
                    obj2 = obj;
                }
                if (i60 == length2) {
                    break;
                }
                i60++;
                obj = obj2;
            }
        }
        c12953t.m22470a();
    }

    /* JADX INFO: renamed from: g0 */
    public abstract AbstractC1475v0 mo3231g0();

    /* JADX INFO: renamed from: h0 */
    public abstract InterfaceC0052r mo3232h0();

    /* JADX INFO: renamed from: i0 */
    public abstract boolean mo3233i0();

    /* JADX INFO: renamed from: j0 */
    public abstract C1433h0 mo3234j0();

    /* JADX INFO: renamed from: k0 */
    public abstract InterfaceC0037j0 mo3235k0();

    /* JADX INFO: renamed from: l0 */
    public abstract AbstractC1475v0 mo3236l0();

    /* JADX INFO: renamed from: m0 */
    public abstract long mo3237m0();

    @Override // p003a2.InterfaceC0039k0
    /* JADX INFO: renamed from: n */
    public final InterfaceC0037j0 mo110n(int i11, int i12, Map map, Function1 function1) {
        if ((i11 & (-16777216)) == 0 && ((-16777216) & i12) == 0) {
            return new C1469t0(i11, i12, map, function1, this);
        }
        AbstractC12687ve.m22203b("Size(" + i11 + " x " + i12 + ") is out of range. Each dimension must be between 0 and 16777215.");
        throw null;
    }

    /* JADX INFO: renamed from: o0 */
    public abstract void mo3238o0();
}
