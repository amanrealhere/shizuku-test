package p276l3;

import android.graphics.Color;
import p301m3.AbstractC7140c;

/* JADX INFO: renamed from: l3.a */
/* JADX INFO: loaded from: classes.dex */
public final class C6549a {

    /* JADX INFO: renamed from: a */
    public final float f28677a;

    /* JADX INFO: renamed from: b */
    public final float f28678b;

    /* JADX INFO: renamed from: c */
    public final float f28679c;

    /* JADX INFO: renamed from: d */
    public final float f28680d;

    /* JADX INFO: renamed from: e */
    public final float f28681e;

    /* JADX INFO: renamed from: f */
    public final float f28682f;

    public C6549a(float f11, float f12, float f13, float f14, float f15, float f16) {
        this.f28677a = f11;
        this.f28678b = f12;
        this.f28679c = f13;
        this.f28680d = f14;
        this.f28681e = f15;
        this.f28682f = f16;
    }

    /* JADX INFO: renamed from: a */
    public static C6549a m14596a(int i11) {
        C6560l c6560l = C6560l.f28708k;
        float fM14603f = AbstractC6550b.m14603f(Color.red(i11));
        float fM14603f2 = AbstractC6550b.m14603f(Color.green(i11));
        float fM14603f3 = AbstractC6550b.m14603f(Color.blue(i11));
        float[][] fArr = AbstractC6550b.f28686d;
        float[] fArr2 = fArr[0];
        float f11 = (fArr2[2] * fM14603f3) + (fArr2[1] * fM14603f2) + (fArr2[0] * fM14603f);
        float[] fArr3 = fArr[1];
        float f12 = (fArr3[2] * fM14603f3) + (fArr3[1] * fM14603f2) + (fArr3[0] * fM14603f);
        float[] fArr4 = fArr[2];
        float f13 = (fM14603f3 * fArr4[2]) + (fM14603f2 * fArr4[1]) + (fM14603f * fArr4[0]);
        float[][] fArr5 = AbstractC6550b.f28683a;
        float[] fArr6 = fArr5[0];
        float f14 = (fArr6[2] * f13) + (fArr6[1] * f12) + (fArr6[0] * f11);
        float[] fArr7 = fArr5[1];
        float f15 = (fArr7[2] * f13) + (fArr7[1] * f12) + (fArr7[0] * f11);
        float[] fArr8 = fArr5[2];
        float f16 = (f13 * fArr8[2]) + (f12 * fArr8[1]) + (f11 * fArr8[0]);
        float[] fArr9 = c6560l.f28715g;
        float f17 = c6560l.f28717i;
        float f18 = c6560l.f28712d;
        float f19 = c6560l.f28709a;
        float f21 = fArr9[0] * f14;
        float f22 = fArr9[1] * f15;
        float f23 = fArr9[2] * f16;
        float f24 = c6560l.f28716h;
        float fPow = (float) Math.pow(((double) (Math.abs(f21) * f24)) / 100.0d, 0.42d);
        float fPow2 = (float) Math.pow(((double) (Math.abs(f22) * f24)) / 100.0d, 0.42d);
        float fPow3 = (float) Math.pow(((double) (Math.abs(f23) * f24)) / 100.0d, 0.42d);
        float fSignum = ((Math.signum(f21) * 400.0f) * fPow) / (fPow + 27.13f);
        float fSignum2 = ((Math.signum(f22) * 400.0f) * fPow2) / (fPow2 + 27.13f);
        float fSignum3 = ((Math.signum(f23) * 400.0f) * fPow3) / (fPow3 + 27.13f);
        double d11 = fSignum3;
        float f25 = ((float) (((((double) fSignum2) * (-12.0d)) + (((double) fSignum) * 11.0d)) + d11)) / 11.0f;
        float f26 = ((float) (((double) (fSignum + fSignum2)) - (d11 * 2.0d))) / 9.0f;
        float f27 = fSignum2 * 20.0f;
        float f28 = ((21.0f * fSignum3) + ((fSignum * 20.0f) + f27)) / 20.0f;
        float f29 = (((fSignum * 40.0f) + f27) + fSignum3) / 20.0f;
        float fAtan2 = (((float) Math.atan2(f26, f25)) * 180.0f) / 3.1415927f;
        if (fAtan2 < 0.0f) {
            fAtan2 += 360.0f;
        } else if (fAtan2 >= 360.0f) {
            fAtan2 -= 360.0f;
        }
        float f31 = (3.1415927f * fAtan2) / 180.0f;
        float fPow4 = ((float) Math.pow((f29 * c6560l.f28710b) / f19, c6560l.f28718j * f18)) * 100.0f;
        Math.sqrt(fPow4 / 100.0f);
        float f32 = f19 + 4.0f;
        float fPow5 = ((float) Math.pow(1.64d - Math.pow(0.29d, c6560l.f28714f), 0.73d)) * ((float) Math.pow((((((((float) (Math.cos(((((double) (((double) fAtan2) < 20.14d ? 360.0f + fAtan2 : fAtan2)) * 3.141592653589793d) / 180.0d) + 2.0d) + 3.8d)) * 0.25f) * 3846.1538f) * c6560l.f28713e) * c6560l.f28711c) * ((float) Math.sqrt((f26 * f26) + (f25 * f25)))) / (f28 + 0.305f), 0.9d));
        float fSqrt = fPow5 * ((float) Math.sqrt(((double) fPow4) / 100.0d));
        Math.sqrt((fPow5 * f18) / f32);
        float f33 = (1.7f * fPow4) / ((0.007f * fPow4) + 1.0f);
        float fLog = ((float) Math.log((f17 * fSqrt * 0.0228f) + 1.0f)) * 43.85965f;
        double d12 = f31;
        return new C6549a(fAtan2, fSqrt, fPow4, f33, fLog * ((float) Math.cos(d12)), fLog * ((float) Math.sin(d12)));
    }

    /* JADX INFO: renamed from: b */
    public static C6549a m14597b(float f11, float f12, float f13) {
        C6560l c6560l = C6560l.f28708k;
        float f14 = c6560l.f28712d;
        double d11 = ((double) f11) / 100.0d;
        Math.sqrt(d11);
        float f15 = c6560l.f28709a + 4.0f;
        float f16 = c6560l.f28717i * f12;
        Math.sqrt(((f12 / ((float) Math.sqrt(d11))) * c6560l.f28712d) / f15);
        float f17 = (1.7f * f11) / ((0.007f * f11) + 1.0f);
        float fLog = ((float) Math.log((((double) f16) * 0.0228d) + 1.0d)) * 43.85965f;
        double d12 = (3.1415927f * f13) / 180.0f;
        return new C6549a(f13, f12, f11, f17, fLog * ((float) Math.cos(d12)), fLog * ((float) Math.sin(d12)));
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001f  */
    /* JADX INFO: renamed from: c */
    public final int m14598c(C6560l c6560l) {
        float fSqrt;
        float f11 = this.f28678b;
        double d11 = f11;
        float f12 = this.f28679c;
        if (d11 != 0.0d) {
            double d12 = f12;
            if (d12 == 0.0d) {
                fSqrt = 0.0f;
            } else {
                fSqrt = f11 / ((float) Math.sqrt(d12 / 100.0d));
            }
        } else {
            fSqrt = 0.0f;
        }
        float f13 = c6560l.f28714f;
        float f14 = c6560l.f28716h;
        float fPow = (float) Math.pow(((double) fSqrt) / Math.pow(1.64d - Math.pow(0.29d, f13), 0.73d), 1.1111111111111112d);
        double d13 = (this.f28677a * 3.1415927f) / 180.0f;
        float fCos = ((float) (Math.cos(2.0d + d13) + 3.8d)) * 0.25f;
        float fPow2 = c6560l.f28709a * ((float) Math.pow(((double) f12) / 100.0d, (1.0d / ((double) c6560l.f28712d)) / ((double) c6560l.f28718j)));
        float f15 = fCos * 3846.1538f * c6560l.f28713e * c6560l.f28711c;
        float f16 = fPow2 / c6560l.f28710b;
        float fSin = (float) Math.sin(d13);
        float fCos2 = (float) Math.cos(d13);
        float f17 = (((0.305f + f16) * 23.0f) * fPow) / (((fPow * 108.0f) * fSin) + (((11.0f * fPow) * fCos2) + (f15 * 23.0f)));
        float f18 = fCos2 * f17;
        float f19 = f17 * fSin;
        float f21 = f16 * 460.0f;
        float f22 = ((288.0f * f19) + ((451.0f * f18) + f21)) / 1403.0f;
        float f23 = ((f21 - (891.0f * f18)) - (261.0f * f19)) / 1403.0f;
        float f24 = ((f21 - (f18 * 220.0f)) - (f19 * 6300.0f)) / 1403.0f;
        float f25 = 100.0f / f14;
        float fSignum = Math.signum(f22) * f25 * ((float) Math.pow((float) Math.max(0.0d, (((double) Math.abs(f22)) * 27.13d) / (400.0d - ((double) Math.abs(f22)))), 2.380952380952381d));
        float fSignum2 = Math.signum(f23) * f25 * ((float) Math.pow((float) Math.max(0.0d, (((double) Math.abs(f23)) * 27.13d) / (400.0d - ((double) Math.abs(f23)))), 2.380952380952381d));
        float fSignum3 = Math.signum(f24) * f25 * ((float) Math.pow((float) Math.max(0.0d, (((double) Math.abs(f24)) * 27.13d) / (400.0d - ((double) Math.abs(f24)))), 2.380952380952381d));
        float[] fArr = c6560l.f28715g;
        float f26 = fSignum / fArr[0];
        float f27 = fSignum2 / fArr[1];
        float f28 = fSignum3 / fArr[2];
        float[][] fArr2 = AbstractC6550b.f28684b;
        float[] fArr3 = fArr2[0];
        float f29 = (fArr3[2] * f28) + (fArr3[1] * f27) + (fArr3[0] * f26);
        float[] fArr4 = fArr2[1];
        float f31 = (fArr4[2] * f28) + (fArr4[1] * f27) + (fArr4[0] * f26);
        float[] fArr5 = fArr2[2];
        return AbstractC7140c.m15468b(f29, f31, (f28 * fArr5[2]) + (f27 * fArr5[1]) + (f26 * fArr5[0]));
    }
}
