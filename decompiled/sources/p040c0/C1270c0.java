package p040c0;

import com.samsung.android.sesl.token.SeslTokenColorPrimitives;

/* JADX INFO: renamed from: c0.c0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1270c0 implements InterfaceC1268b0 {

    /* JADX INFO: renamed from: a */
    public final float f5267a;

    /* JADX INFO: renamed from: b */
    public final C1284j0 f5268b;

    public C1270c0(float f11, float f12) {
        this.f5267a = f12;
        C1284j0 c1284j0 = new C1284j0();
        c1284j0.f5308a = 1.0f;
        double dSqrt = Math.sqrt(50.0d);
        c1284j0.f5309b = dSqrt;
        c1284j0.f5310c = false;
        if (((float) (dSqrt * dSqrt)) <= 0.0f) {
            throw new IllegalArgumentException("Spring stiffness constant must be positive.");
        }
        c1284j0.f5309b = Math.sqrt(f11);
        c1284j0.f5310c = false;
        this.f5268b = c1284j0;
    }

    @Override // p040c0.InterfaceC1268b0
    /* JADX INFO: renamed from: b */
    public final float mo2994b(long j11, float f11, float f12, float f13) {
        C1284j0 c1284j0 = this.f5268b;
        c1284j0.f5308a = f12;
        return Float.intBitsToFloat((int) (c1284j0.m3022a(f11, f13, j11 / 1000000) & SeslTokenColorPrimitives.basic_token_gray_white));
    }

    @Override // p040c0.InterfaceC1268b0
    /* JADX INFO: renamed from: c */
    public final long mo2995c(float f11, float f12, float f13) {
        double dLog;
        long j11;
        double d11;
        double d12 = this.f5268b.f5309b;
        float f14 = this.f5267a;
        float f15 = (f11 - f12) / f14;
        double d13 = (float) (d12 * d12);
        double d14 = 1.0f;
        double d15 = f13 / f14;
        double d16 = f15;
        double dSqrt = Math.sqrt(d13) * d14 * 2.0d;
        double d17 = (dSqrt * dSqrt) - (d13 * 4.0d);
        double d18 = -dSqrt;
        C1305u c1305u = d17 < 0.0d ? new C1305u(0.0d, Math.sqrt(Math.abs(d17))) : new C1305u(Math.sqrt(d17), 0.0d);
        c1305u.f5395a = (c1305u.f5395a + d18) * 0.5d;
        c1305u.f5396b *= 0.5d;
        C1305u c1305u2 = d17 < 0.0d ? new C1305u(0.0d, Math.sqrt(Math.abs(d17))) : new C1305u(Math.sqrt(d17), 0.0d);
        double d19 = -1;
        double d21 = c1305u2.f5395a * d19;
        double d22 = c1305u2.f5396b * d19;
        c1305u2.f5395a = (d21 + d18) * 0.5d;
        c1305u2.f5396b = d22 * 0.5d;
        if (d16 == 0.0d && d15 == 0.0d) {
            j11 = 0;
        } else {
            if (d16 < 0.0d) {
                d15 = -d15;
            }
            double dAbs = Math.abs(d16);
            if (d14 > 1.0d) {
                double d23 = c1305u.f5395a;
                double d24 = c1305u2.f5395a;
                double d25 = (d23 * dAbs) - d15;
                double d26 = d23 - d24;
                double d27 = d25 / d26;
                double d28 = dAbs - d27;
                dLog = Math.log(Math.abs(d14 / d28)) / d23;
                double dLog2 = Math.log(Math.abs(d14 / d27)) / d24;
                if (Double.isInfinite(dLog) || Double.isNaN(dLog)) {
                    dLog = dLog2;
                } else if (!Double.isInfinite(dLog2) && !Double.isNaN(dLog2)) {
                    dLog = Math.max(dLog, dLog2);
                }
                double d29 = d28 * d23;
                double dLog3 = Math.log(d29 / ((-d27) * d24)) / (d24 - d23);
                if (Double.isNaN(dLog3) || dLog3 <= 0.0d) {
                    d11 = -d14;
                } else {
                    if (dLog3 > 0.0d) {
                        if ((-((Math.exp(dLog3 * d24) * d27) + (Math.exp(d23 * dLog3) * d28))) < d14) {
                            if (d27 > 0.0d && d28 < 0.0d) {
                                dLog = 0.0d;
                            }
                            d11 = -d14;
                        }
                    }
                    dLog = Math.log((-((d27 * d24) * d24)) / (d29 * d23)) / d26;
                    d11 = d14;
                }
                double d31 = d27 * d24;
                if (Math.abs((Math.exp(d24 * dLog) * d31) + (Math.exp(d23 * dLog) * d29)) >= 1.0E-4d) {
                    int i11 = 0;
                    double dAbs2 = Double.MAX_VALUE;
                    while (dAbs2 > 0.001d && i11 < 100) {
                        i11++;
                        double d32 = d23 * dLog;
                        double d33 = d24 * dLog;
                        double dExp = dLog - ((((Math.exp(d33) * d27) + (Math.exp(d32) * d28)) + d11) / ((Math.exp(d33) * d31) + (Math.exp(d32) * d29)));
                        dAbs2 = Math.abs(dLog - dExp);
                        dLog = dExp;
                    }
                }
            } else if (d14 < 1.0d) {
                double d34 = c1305u.f5395a;
                double d35 = (d15 - (d34 * dAbs)) / c1305u.f5396b;
                dLog = Math.log(d14 / Math.sqrt((d35 * d35) + (dAbs * dAbs))) / d34;
            } else {
                double d36 = c1305u.f5395a;
                double d37 = d36 * dAbs;
                double d38 = d15 - d37;
                double dLog4 = Math.log(Math.abs(d14 / dAbs)) / d36;
                double dLog5 = Math.log(Math.abs(d14 / d38));
                double dLog6 = dLog5;
                for (int i12 = 0; i12 < 6; i12++) {
                    dLog6 = dLog5 - Math.log(Math.abs(dLog6 / d36));
                }
                double d39 = dLog6 / d36;
                if (Double.isInfinite(dLog4) || Double.isNaN(dLog4)) {
                    dLog4 = d39;
                } else if (!Double.isInfinite(d39) && !Double.isNaN(d39)) {
                    dLog4 = Math.max(dLog4, d39);
                }
                double d41 = (-(d37 + d38)) / (d36 * d38);
                double d42 = d36 * d41;
                double dExp2 = (Math.exp(d42) * d38 * d41) + (Math.exp(d42) * dAbs);
                if (Double.isNaN(d41) || d41 <= 0.0d) {
                    d14 = -d14;
                } else if (d41 <= 0.0d || (-dExp2) >= d14) {
                    dLog4 = (-(2.0d / d36)) - (dAbs / d38);
                } else {
                    d14 = -d14;
                    dLog4 = (d38 >= 0.0d || dAbs <= 0.0d) ? dLog4 : 0.0d;
                }
                int i13 = 0;
                double dAbs3 = Double.MAX_VALUE;
                while (dAbs3 > 0.001d && i13 < 100) {
                    i13++;
                    double d43 = d36 * dLog4;
                    double dExp3 = dLog4 - (((Math.exp(d43) * ((d38 * dLog4) + dAbs)) + d14) / (Math.exp(d43) * (((((double) 1) + d43) * d38) + d37)));
                    dAbs3 = Math.abs(dLog4 - dExp3);
                    dLog4 = dExp3;
                }
                dLog = dLog4;
            }
            j11 = (long) (dLog * 1000.0d);
        }
        return j11 * 1000000;
    }

    @Override // p040c0.InterfaceC1268b0
    /* JADX INFO: renamed from: d */
    public final float mo2996d(float f11, float f12, float f13) {
        return 0.0f;
    }

    @Override // p040c0.InterfaceC1268b0
    /* JADX INFO: renamed from: e */
    public final float mo2997e(long j11, float f11, float f12, float f13) {
        C1284j0 c1284j0 = this.f5268b;
        c1284j0.f5308a = f12;
        return Float.intBitsToFloat((int) (c1284j0.m3022a(f11, f13, j11 / 1000000) >> 32));
    }
}
