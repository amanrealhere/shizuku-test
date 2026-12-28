package p040c0;

import com.arcsoft.libarccommon.utils.ArcCommonLog;
import com.samsung.android.sesl.token.SeslTokenColorPrimitives;
import p004a3.AbstractC0073a;
import p299m1.AbstractC7044d0;
import p578y9.AbstractC12667uc;
import p600z.C12939g;

/* JADX INFO: renamed from: c0.v */
/* JADX INFO: loaded from: classes.dex */
public final class C1307v implements InterfaceC1313y {

    /* JADX INFO: renamed from: a */
    public final float f5406a;

    /* JADX INFO: renamed from: b */
    public final float f5407b;

    /* JADX INFO: renamed from: c */
    public final float f5408c;

    /* JADX INFO: renamed from: d */
    public final float f5409d;

    /* JADX INFO: renamed from: e */
    public final float f5410e;

    /* JADX INFO: renamed from: f */
    public final float f5411f;

    public C1307v(float f11, float f12, float f13, float f14) {
        int iM15283w;
        this.f5406a = f11;
        this.f5407b = f12;
        this.f5408c = f13;
        this.f5409d = f14;
        if (!((Float.isNaN(f11) || Float.isNaN(f12) || Float.isNaN(f13) || Float.isNaN(f14)) ? false : true)) {
            StringBuilder sbM172x = AbstractC0073a.m172x("Parameters to CubicBezierEasing cannot be NaN. Actual parameters are: ", ArcCommonLog.TAG_COMMA, ArcCommonLog.TAG_COMMA, f11, f12);
            sbM172x.append(f13);
            sbM172x.append(ArcCommonLog.TAG_COMMA);
            sbM172x.append(f14);
            sbM172x.append('.');
            throw new IllegalArgumentException(sbM172x.toString());
        }
        float[] fArr = new float[5];
        float f15 = (f12 - 0.0f) * 3.0f;
        float f16 = (f14 - f12) * 3.0f;
        float f17 = (1.0f - f14) * 3.0f;
        double d11 = f15;
        double d12 = f16;
        double d13 = f17;
        double d14 = d12 * 2.0d;
        double d15 = (d11 - d14) + d13;
        if (d15 == 0.0d) {
            iM15283w = d12 == d13 ? 0 : AbstractC7044d0.m15283w((float) ((d14 - d13) / (d14 - (d13 * 2.0d))), 0, fArr);
        } else {
            double d16 = -Math.sqrt((d12 * d12) - (d13 * d11));
            double d17 = (-d11) + d12;
            int iM15283w2 = AbstractC7044d0.m15283w((float) ((-(d16 + d17)) / d15), 0, fArr);
            int iM15283w3 = AbstractC7044d0.m15283w((float) ((d16 - d17) / d15), iM15283w2, fArr) + iM15283w2;
            if (iM15283w3 > 1) {
                float f18 = fArr[0];
                float f19 = fArr[1];
                if (f18 > f19) {
                    fArr[0] = f19;
                    fArr[1] = f18;
                } else if (f18 == f19) {
                    iM15283w = iM15283w3 - 1;
                }
                iM15283w = iM15283w3;
            } else {
                iM15283w = iM15283w3;
            }
        }
        float f21 = (f16 - f15) * 2.0f;
        int iM15283w4 = AbstractC7044d0.m15283w((-f21) / (((f17 - f16) * 2.0f) - f21), iM15283w, fArr) + iM15283w;
        float fMin = Math.min(0.0f, 1.0f);
        float fMax = Math.max(0.0f, 1.0f);
        for (int i11 = 0; i11 < iM15283w4; i11++) {
            float f22 = fArr[i11];
            float f23 = (((((((((f12 - f14) * 3.0f) + 1.0f) - 0.0f) * f22) + (((f14 - (f12 * 2.0f)) + 0.0f) * 3.0f)) * f22) + f15) * f22) + 0.0f;
            fMin = Math.min(fMin, f23);
            fMax = Math.max(fMax, f23);
        }
        long jM22436a = C12939g.m22436a(fMin, fMax);
        this.f5410e = Float.intBitsToFloat((int) (jM22436a >> 32));
        this.f5411f = Float.intBitsToFloat((int) (jM22436a & SeslTokenColorPrimitives.basic_token_gray_white));
    }

    /* JADX WARN: Code duplicated, block: B:17:0x007c  */
    /* JADX WARN: Code duplicated, block: B:22:0x0088  */
    /* JADX WARN: Code duplicated, block: B:28:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:36:0x00bc A[PHI: r4
      0x00bc: PHI (r4v25 float) = (r4v15 float), (r4v20 float), (r4v33 float) binds: [B:67:0x014b, B:81:0x017a, B:35:0x00ba] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:60:0x013a  */
    /* JADX WARN: Code duplicated, block: B:74:0x0169  */
    /* JADX WARN: Code duplicated, block: B:99:0x01b8  */
    @Override // p040c0.InterfaceC1313y
    /* JADX INFO: renamed from: a */
    public final float mo2584a(float f11) {
        float fM22181a;
        float fCos;
        if (f11 <= 0.0f || f11 >= 1.0f) {
            return f11;
        }
        float f12 = 0.0f - f11;
        float f13 = this.f5406a;
        float f14 = f13 - f11;
        float f15 = this.f5408c;
        float f16 = f15 - f11;
        double d11 = f12;
        double d12 = ((d11 - (((double) f14) * 2.0d)) + ((double) f16)) * 3.0d;
        double d13 = ((double) (f14 - f12)) * 3.0d;
        double d14 = (((double) (f14 - f16)) * 3.0d) + ((double) (-f12)) + ((double) (1.0f - f11));
        if (Math.abs(d14 - 0.0d) >= 1.0E-7d) {
            double d15 = d12 / d14;
            double d16 = d13 / d14;
            double d17 = d11 / d14;
            double d18 = ((d16 * 3.0d) - (d15 * d15)) / 9.0d;
            double d19 = ((d17 * 27.0d) + ((((2.0d * d15) * d15) * d15) - ((9.0d * d15) * d16))) / 54.0d;
            double d21 = d18 * d18 * d18;
            double d22 = (d19 * d19) + d21;
            double d23 = d15 / 3.0d;
            if (d22 < 0.0d) {
                double dSqrt = Math.sqrt(-d21);
                double d24 = (-d19) / dSqrt;
                if (d24 < -1.0d) {
                    d24 = -1.0d;
                }
                if (d24 > 1.0d) {
                    d24 = 1.0d;
                }
                double dAcos = Math.acos(d24);
                double dM22181a = AbstractC12667uc.m22181a((float) dSqrt) * 2.0f;
                fCos = (float) ((Math.cos(dAcos / 3.0d) * dM22181a) - d23);
                if (fCos < 0.0f) {
                    if (fCos >= -8.34465E-7f) {
                        fCos = 0.0f;
                    } else {
                        fCos = Float.NaN;
                    }
                } else if (fCos > 1.0f) {
                    if (fCos <= 1.0000008f) {
                        fCos = 1.0f;
                    } else {
                        fCos = Float.NaN;
                    }
                }
                if (Float.isNaN(fCos)) {
                    fCos = (float) ((Math.cos((6.283185307179586d + dAcos) / 3.0d) * dM22181a) - d23);
                    if (fCos < 0.0f) {
                        if (fCos >= -8.34465E-7f) {
                            fCos = 0.0f;
                        } else {
                            fCos = Float.NaN;
                        }
                    } else if (fCos > 1.0f) {
                        if (fCos <= 1.0000008f) {
                            fCos = 1.0f;
                        } else {
                            fCos = Float.NaN;
                        }
                    }
                    if (Float.isNaN(fCos)) {
                        fM22181a = (float) ((Math.cos((dAcos + 12.566370614359172d) / 3.0d) * dM22181a) - d23);
                        if (fM22181a < 0.0f) {
                            if (fM22181a >= -8.34465E-7f) {
                                fM22181a = 0.0f;
                            }
                        } else if (fM22181a > 1.0f) {
                            if (fM22181a <= 1.0000008f) {
                                fM22181a = 1.0f;
                            }
                        }
                        fM22181a = Float.NaN;
                    } else {
                        fM22181a = fCos;
                    }
                } else {
                    fM22181a = fCos;
                }
            } else if (d22 == 0.0d) {
                float f17 = -AbstractC12667uc.m22181a((float) d19);
                float f18 = (float) d23;
                float f19 = (f17 * 2.0f) - f18;
                if (f19 < 0.0f) {
                    if (f19 >= -8.34465E-7f) {
                        f19 = 0.0f;
                    } else {
                        f19 = Float.NaN;
                    }
                } else if (f19 > 1.0f) {
                    if (f19 <= 1.0000008f) {
                        f19 = 1.0f;
                    } else {
                        f19 = Float.NaN;
                    }
                }
                if (Float.isNaN(f19)) {
                    fM22181a = (-f17) - f18;
                    if (fM22181a < 0.0f) {
                        if (fM22181a >= -8.34465E-7f) {
                            fM22181a = 0.0f;
                        }
                    } else if (fM22181a > 1.0f) {
                        if (fM22181a <= 1.0000008f) {
                            fM22181a = 1.0f;
                        }
                    }
                    fM22181a = Float.NaN;
                } else {
                    fM22181a = f19;
                }
            } else {
                double dSqrt2 = Math.sqrt(d22);
                fM22181a = (float) (((double) (AbstractC12667uc.m22181a((float) ((-d19) + dSqrt2)) - AbstractC12667uc.m22181a((float) (d19 + dSqrt2)))) - d23);
                if (fM22181a < 0.0f) {
                    if (fM22181a >= -8.34465E-7f) {
                        fM22181a = 0.0f;
                    }
                } else if (fM22181a > 1.0f) {
                    if (fM22181a <= 1.0000008f) {
                        fM22181a = 1.0f;
                    }
                }
                fM22181a = Float.NaN;
            }
        } else if (Math.abs(d12 - 0.0d) >= 1.0E-7d) {
            double dSqrt3 = Math.sqrt((d13 * d13) - ((4.0d * d12) * d11));
            double d25 = d12 * 2.0d;
            fCos = (float) ((dSqrt3 - d13) / d25);
            if (fCos < 0.0f) {
                if (fCos >= -8.34465E-7f) {
                    fCos = 0.0f;
                } else {
                    fCos = Float.NaN;
                }
            } else if (fCos > 1.0f) {
                if (fCos <= 1.0000008f) {
                    fCos = 1.0f;
                } else {
                    fCos = Float.NaN;
                }
            }
            if (Float.isNaN(fCos)) {
                fM22181a = (float) (((-d13) - dSqrt3) / d25);
                if (fM22181a < 0.0f) {
                    if (fM22181a >= -8.34465E-7f) {
                        fM22181a = 0.0f;
                    }
                } else if (fM22181a > 1.0f) {
                    if (fM22181a <= 1.0000008f) {
                        fM22181a = 1.0f;
                    }
                }
                fM22181a = Float.NaN;
            } else {
                fM22181a = fCos;
            }
        } else if (Math.abs(d13 - 0.0d) < 1.0E-7d) {
            fM22181a = Float.NaN;
        } else {
            fM22181a = (float) ((-d11) / d13);
            if (fM22181a < 0.0f) {
                if (fM22181a >= -8.34465E-7f) {
                    fM22181a = 0.0f;
                }
            } else if (fM22181a > 1.0f) {
                if (fM22181a <= 1.0000008f) {
                    fM22181a = 1.0f;
                }
            }
            fM22181a = Float.NaN;
        }
        boolean zIsNaN = Float.isNaN(fM22181a);
        float f21 = this.f5409d;
        float f22 = this.f5407b;
        if (!zIsNaN) {
            float f23 = ((((((f22 - f21) + 0.33333334f) * fM22181a) + (f21 - (2.0f * f22))) * fM22181a) + f22) * 3.0f * fM22181a;
            float f24 = this.f5410e;
            if (f23 < f24) {
                f23 = f24;
            }
            float f25 = this.f5411f;
            return f23 > f25 ? f25 : f23;
        }
        throw new IllegalArgumentException("The cubic curve with parameters (" + f13 + ArcCommonLog.TAG_COMMA + f22 + ArcCommonLog.TAG_COMMA + f15 + ArcCommonLog.TAG_COMMA + f21 + ") has no solution at " + f11);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C1307v)) {
            return false;
        }
        C1307v c1307v = (C1307v) obj;
        return this.f5406a == c1307v.f5406a && this.f5407b == c1307v.f5407b && this.f5408c == c1307v.f5408c && this.f5409d == c1307v.f5409d;
    }

    public final int hashCode() {
        return Float.hashCode(this.f5409d) + AbstractC0073a.m149a(this.f5408c, AbstractC0073a.m149a(this.f5407b, Float.hashCode(this.f5406a) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("CubicBezierEasing(a=");
        sb2.append(this.f5406a);
        sb2.append(", b=");
        sb2.append(this.f5407b);
        sb2.append(", c=");
        sb2.append(this.f5408c);
        sb2.append(", d=");
        return AbstractC0073a.m165q(sb2, this.f5409d, ')');
    }
}
