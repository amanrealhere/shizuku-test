package p301m3;

import android.graphics.Path;
import android.util.Log;
import com.samsung.android.app.smartcapture.datastore.Configuration;
import com.samsung.android.motionphoto.utils.p066ex.HeicXMPComposer;
import com.samsung.android.ocr.MOCRLang;
import p522w9.AbstractC11041ef;

/* JADX INFO: renamed from: m3.f */
/* JADX INFO: loaded from: classes.dex */
public final class C7143f {

    /* JADX INFO: renamed from: a */
    public char f30405a;

    /* JADX INFO: renamed from: b */
    public final float[] f30406b;

    public C7143f(char c11, float[] fArr) {
        this.f30405a = c11;
        this.f30406b = fArr;
    }

    /* JADX INFO: renamed from: a */
    public static void m15480a(Path path, float f11, float f12, float f13, float f14, float f15, float f16, float f17, boolean z9, boolean z11) {
        double d11;
        double d12;
        double radians = Math.toRadians(f17);
        double dCos = Math.cos(radians);
        double dSin = Math.sin(radians);
        double d13 = f11;
        double d14 = f12;
        double d15 = f15;
        double d16 = ((d14 * dSin) + (d13 * dCos)) / d15;
        double d17 = f16;
        double d18 = ((d14 * dCos) + (((double) (-f11)) * dSin)) / d17;
        double d19 = f14;
        double d21 = ((d19 * dSin) + (((double) f13) * dCos)) / d15;
        double d22 = ((d19 * dCos) + (((double) (-f13)) * dSin)) / d17;
        double d23 = d16 - d21;
        double d24 = d18 - d22;
        double d25 = (d16 + d21) / 2.0d;
        double d26 = (d18 + d22) / 2.0d;
        double d27 = (d24 * d24) + (d23 * d23);
        if (d27 == 0.0d) {
            Log.w("PathParser", " Points are coincident");
            return;
        }
        double d28 = (1.0d / d27) - 0.25d;
        if (d28 < 0.0d) {
            Log.w("PathParser", "Points are too far apart " + d27);
            float fSqrt = (float) (Math.sqrt(d27) / 1.99999d);
            m15480a(path, f11, f12, f13, f14, f15 * fSqrt, fSqrt * f16, f17, z9, z11);
            return;
        }
        double dSqrt = Math.sqrt(d28);
        double d29 = dSqrt * d23;
        double d31 = dSqrt * d24;
        if (z9 == z11) {
            d11 = d25 - d31;
            d12 = d26 + d29;
        } else {
            d11 = d25 + d31;
            d12 = d26 - d29;
        }
        double dAtan2 = Math.atan2(d18 - d12, d16 - d11);
        double dAtan3 = Math.atan2(d22 - d12, d21 - d11) - dAtan2;
        if (z11 != (dAtan3 >= 0.0d)) {
            dAtan3 = dAtan3 > 0.0d ? dAtan3 - 6.283185307179586d : dAtan3 + 6.283185307179586d;
        }
        double d32 = d11 * d15;
        double d33 = d12 * d17;
        double d34 = (d32 * dCos) - (d33 * dSin);
        double d35 = (d33 * dCos) + (d32 * dSin);
        int iCeil = (int) Math.ceil(Math.abs((dAtan3 * 4.0d) / 3.141592653589793d));
        double dCos2 = Math.cos(radians);
        double dSin2 = Math.sin(radians);
        double dCos3 = Math.cos(dAtan2);
        double dSin3 = Math.sin(dAtan2);
        double d36 = -d15;
        double d37 = d36 * dCos2;
        double d38 = d17 * dSin2;
        double d39 = (d37 * dSin3) - (d38 * dCos3);
        double d41 = d36 * dSin2;
        double d42 = d17 * dCos2;
        double d43 = dAtan3 / ((double) iCeil);
        double d44 = (dCos3 * d42) + (dSin3 * d41);
        double d45 = d13;
        double d46 = d14;
        int i11 = 0;
        double d47 = dAtan2;
        while (i11 < iCeil) {
            double d48 = d47 + d43;
            double dSin4 = Math.sin(d48);
            double dCos4 = Math.cos(d48);
            int i12 = iCeil;
            double d49 = (((d15 * dCos2) * dCos4) + d34) - (d38 * dSin4);
            double d51 = (d42 * dSin4) + (d15 * dSin2 * dCos4) + d35;
            double d52 = (d37 * dSin4) - (d38 * dCos4);
            double d53 = (dCos4 * d42) + (dSin4 * d41);
            double d54 = d48 - d47;
            double dTan = Math.tan(d54 / 2.0d);
            double dSqrt2 = ((Math.sqrt(((dTan * 3.0d) * dTan) + 4.0d) - 1.0d) * Math.sin(d54)) / 3.0d;
            path.rLineTo(0.0f, 0.0f);
            path.cubicTo((float) ((d39 * dSqrt2) + d45), (float) ((d44 * dSqrt2) + d46), (float) (d49 - (dSqrt2 * d52)), (float) (d51 - (dSqrt2 * d53)), (float) d49, (float) d51);
            i11++;
            d46 = d51;
            dCos2 = dCos2;
            d41 = d41;
            d47 = d48;
            d44 = d53;
            d45 = d49;
            iCeil = i12;
            d39 = d52;
            d43 = d43;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: b */
    public static void m15481b(C7143f[] c7143fArr, Path path) {
        int i11;
        float f11;
        float f12;
        float f13;
        float f14;
        float f15;
        float f16;
        float f17;
        float f18;
        float f19;
        float f21;
        C7143f[] c7143fArr2 = c7143fArr;
        float[] fArr = new float[6];
        int length = c7143fArr2.length;
        int i12 = 0;
        int i13 = 0;
        char c11 = 'm';
        while (i13 < length) {
            C7143f c7143f = c7143fArr2[i13];
            char c12 = c7143f.f30405a;
            float[] fArr2 = c7143f.f30406b;
            float f22 = fArr[i12];
            float f23 = fArr[1];
            float f24 = fArr[2];
            float f25 = fArr[3];
            float f26 = fArr[4];
            int i14 = i12;
            float f27 = fArr[5];
            switch (c12) {
                case 'A':
                case 'a':
                    i11 = 7;
                    break;
                case HeicXMPComposer.HEIC_SEF_XMP_PADDING /* 67 */:
                case 'c':
                    i11 = 6;
                    break;
                case Configuration.ScreenAiEngineConfiguration.TABLESOLUTION_FIELD_NUMBER /* 72 */:
                case 'V':
                case Configuration.ScreenAiEngineConfiguration.FORCEAFTERONEUI95_FIELD_NUMBER /* 104 */:
                case 'v':
                    i11 = 1;
                    break;
                case 'Q':
                case 'S':
                case 'q':
                case 's':
                    i11 = 4;
                    break;
                case MOCRLang.DEVANAGARI /* 90 */:
                case 'z':
                    path.close();
                    path.moveTo(f26, f27);
                    f22 = f26;
                    f24 = f22;
                    f23 = f27;
                    f25 = f23;
                default:
                    i11 = 2;
                    break;
            }
            float f28 = f26;
            float f29 = f27;
            float f31 = f22;
            float f32 = f23;
            int i15 = i14;
            while (i15 < fArr2.length) {
                if (c12 == 'A') {
                    fArr2 = fArr2;
                    i15 = i15;
                    c7143f = c7143f;
                    float f33 = f32;
                    i13 = i13;
                    int i16 = i15 + 5;
                    int i17 = i15 + 6;
                    m15480a(path, f31, f33, fArr2[i16], fArr2[i17], fArr2[i15], fArr2[i15 + 1], fArr2[i15 + 2], fArr2[i15 + 3] != 0.0f ? 1 : i14, fArr2[i15 + 4] != 0.0f ? 1 : i14);
                    f24 = fArr2[i16];
                    f11 = fArr2[i17];
                    f25 = f11;
                    f12 = f24;
                } else if (c12 == 'C') {
                    fArr2 = fArr2;
                    i15 = i15;
                    i13 = i13;
                    c7143f = c7143f;
                    int i18 = i15 + 2;
                    int i19 = i15 + 3;
                    int i21 = i15 + 4;
                    int i22 = i15 + 5;
                    path.cubicTo(fArr2[i15], fArr2[i15 + 1], fArr2[i18], fArr2[i19], fArr2[i21], fArr2[i22]);
                    float f34 = fArr2[i21];
                    float f35 = fArr2[i22];
                    f24 = fArr2[i18];
                    f25 = fArr2[i19];
                    f11 = f35;
                    f12 = f34;
                } else if (c12 == 'H') {
                    fArr2 = fArr2;
                    i15 = i15;
                    c7143f = c7143f;
                    f11 = f32;
                    i13 = i13;
                    path.lineTo(fArr2[i15], f11);
                    f12 = fArr2[i15];
                } else if (c12 == 'Q') {
                    fArr2 = fArr2;
                    i15 = i15;
                    i13 = i13;
                    c7143f = c7143f;
                    int i23 = i15 + 1;
                    int i24 = i15 + 2;
                    int i25 = i15 + 3;
                    path.quadTo(fArr2[i15], fArr2[i23], fArr2[i24], fArr2[i25]);
                    float f36 = fArr2[i15];
                    float f37 = fArr2[i23];
                    float f38 = fArr2[i24];
                    float f39 = fArr2[i25];
                    f24 = f36;
                    f25 = f37;
                    f12 = f38;
                    f11 = f39;
                } else if (c12 == 'V') {
                    fArr2 = fArr2;
                    i15 = i15;
                    i13 = i13;
                    c7143f = c7143f;
                    f12 = f31;
                    path.lineTo(f12, fArr2[i15]);
                    f11 = fArr2[i15];
                } else if (c12 != 'a') {
                    if (c12 == 'c') {
                        fArr2 = fArr2;
                        i15 = i15;
                        int i26 = i15 + 2;
                        int i27 = i15 + 3;
                        int i28 = i15 + 4;
                        int i29 = i15 + 5;
                        path.rCubicTo(fArr2[i15], fArr2[i15 + 1], fArr2[i26], fArr2[i27], fArr2[i28], fArr2[i29]);
                        float f41 = fArr2[i26] + f31;
                        float f42 = fArr2[i27] + f32;
                        f31 += fArr2[i28];
                        f32 += fArr2[i29];
                        f24 = f41;
                        f25 = f42;
                    } else if (c12 != 'h') {
                        if (c12 != 'q') {
                            if (c12 != 'v') {
                                if (c12 == 'L') {
                                    fArr2 = fArr2;
                                    i15 = i15;
                                    int i31 = i15 + 1;
                                    path.lineTo(fArr2[i15], fArr2[i31]);
                                    f12 = fArr2[i15];
                                    f11 = fArr2[i31];
                                } else if (c12 == 'M') {
                                    fArr2 = fArr2;
                                    i15 = i15;
                                    f12 = fArr2[i15];
                                    f11 = fArr2[i15 + 1];
                                    if (i15 > 0) {
                                        path.lineTo(f12, f11);
                                    } else {
                                        path.moveTo(f12, f11);
                                        f28 = f12;
                                        f29 = f11;
                                    }
                                } else if (c12 == 'S') {
                                    fArr2 = fArr2;
                                    i15 = i15;
                                    if (c11 == 'c' || c11 == 's' || c11 == 'C' || c11 == 'S') {
                                        f31 = (f31 * 2.0f) - f24;
                                        f32 = (f32 * 2.0f) - f25;
                                    }
                                    float f43 = f31;
                                    float f44 = f32;
                                    int i32 = i15 + 1;
                                    int i33 = i15 + 2;
                                    int i34 = i15 + 3;
                                    path.cubicTo(f43, f44, fArr2[i15], fArr2[i32], fArr2[i33], fArr2[i34]);
                                    f24 = fArr2[i15];
                                    f25 = fArr2[i32];
                                    f12 = fArr2[i33];
                                    f11 = fArr2[i34];
                                } else if (c12 == 'T') {
                                    fArr2 = fArr2;
                                    i15 = i15;
                                    if (c11 == 'q' || c11 == 't' || c11 == 'Q' || c11 == 'T') {
                                        f31 = (f31 * 2.0f) - f24;
                                        f32 = (f32 * 2.0f) - f25;
                                    }
                                    int i35 = i15 + 1;
                                    path.quadTo(f31, f32, fArr2[i15], fArr2[i35]);
                                    f12 = fArr2[i15];
                                    f11 = fArr2[i35];
                                    c7143f = c7143f;
                                    f24 = f31;
                                    f25 = f32;
                                } else if (c12 == 'l') {
                                    fArr2 = fArr2;
                                    i15 = i15;
                                    int i36 = i15 + 1;
                                    path.rLineTo(fArr2[i15], fArr2[i36]);
                                    f31 += fArr2[i15];
                                    f16 = fArr2[i36];
                                } else if (c12 == 'm') {
                                    fArr2 = fArr2;
                                    i15 = i15;
                                    float f45 = fArr2[i15];
                                    f31 += f45;
                                    float f46 = fArr2[i15 + 1];
                                    f32 += f46;
                                    if (i15 > 0) {
                                        path.rLineTo(f45, f46);
                                    } else {
                                        path.rMoveTo(f45, f46);
                                        c7143f = c7143f;
                                        f12 = f31;
                                        f28 = f12;
                                        f11 = f32;
                                        f29 = f11;
                                    }
                                } else if (c12 != 's') {
                                    if (c12 != 't') {
                                        f12 = f31;
                                    } else {
                                        if (c11 == 'q' || c11 == 't' || c11 == 'Q' || c11 == 'T') {
                                            f19 = f31 - f24;
                                            f21 = f32 - f25;
                                        } else {
                                            f21 = 0.0f;
                                            f19 = 0.0f;
                                        }
                                        int i37 = i15 + 1;
                                        path.rQuadTo(f19, f21, fArr2[i15], fArr2[i37]);
                                        float f47 = f19 + f31;
                                        float f48 = f21 + f32;
                                        float f49 = f31 + fArr2[i15];
                                        f32 += fArr2[i37];
                                        f25 = f48;
                                        f12 = f49;
                                        f24 = f47;
                                    }
                                    f11 = f32;
                                } else {
                                    if (c11 == 'c' || c11 == 's' || c11 == 'C' || c11 == 'S') {
                                        f17 = f32 - f25;
                                        f18 = f31 - f24;
                                    } else {
                                        f18 = 0.0f;
                                        f17 = 0.0f;
                                    }
                                    int i38 = i15;
                                    int i39 = i38 + 1;
                                    int i41 = i38 + 2;
                                    int i42 = i38 + 3;
                                    fArr2 = fArr2;
                                    i15 = i38;
                                    path.rCubicTo(f18, f17, fArr2[i38], fArr2[i39], fArr2[i41], fArr2[i42]);
                                    f13 = fArr2[i15] + f31;
                                    f14 = fArr2[i39] + f32;
                                    f31 += fArr2[i41];
                                    f15 = fArr2[i42];
                                }
                                c7143f = c7143f;
                            } else {
                                fArr2 = fArr2;
                                i15 = i15;
                                path.rLineTo(0.0f, fArr2[i15]);
                                f16 = fArr2[i15];
                            }
                            f32 += f16;
                        } else {
                            fArr2 = fArr2;
                            i15 = i15;
                            int i43 = i15 + 1;
                            int i44 = i15 + 2;
                            int i45 = i15 + 3;
                            path.rQuadTo(fArr2[i15], fArr2[i43], fArr2[i44], fArr2[i45]);
                            f13 = fArr2[i15] + f31;
                            f14 = fArr2[i43] + f32;
                            f31 += fArr2[i44];
                            f15 = fArr2[i45];
                        }
                        f32 += f15;
                        f24 = f13;
                        f25 = f14;
                    } else {
                        fArr2 = fArr2;
                        i15 = i15;
                        path.rLineTo(fArr2[i15], 0.0f);
                        f31 += fArr2[i15];
                    }
                    c7143f = c7143f;
                    f12 = f31;
                    f11 = f32;
                } else {
                    fArr2 = fArr2;
                    i15 = i15;
                    int i46 = i15 + 5;
                    float f51 = fArr2[i46] + f31;
                    int i47 = i15 + 6;
                    float f52 = fArr2[i47] + f32;
                    c7143f = c7143f;
                    float f53 = f31;
                    float f54 = f32;
                    i13 = i13;
                    m15480a(path, f53, f54, f51, f52, fArr2[i15], fArr2[i15 + 1], fArr2[i15 + 2], fArr2[i15 + 3] != 0.0f ? 1 : i14, fArr2[i15 + 4] != 0.0f ? 1 : i14);
                    f12 = f53 + fArr2[i46];
                    f11 = f54 + fArr2[i47];
                    f24 = f12;
                    f25 = f11;
                }
                i15 += i11;
                path = path;
                c7143f = c7143f;
                c12 = c12;
                i13 = i13;
                f31 = f12;
                f32 = f11;
                c11 = c12;
                fArr2 = fArr2;
            }
            fArr[i14] = f31;
            fArr[1] = f32;
            fArr[2] = f24;
            fArr[3] = f25;
            fArr[4] = f28;
            fArr[5] = f29;
            c11 = c7143f.f30405a;
            i13++;
            c7143fArr2 = c7143fArr;
            i12 = i14;
        }
    }

    public C7143f(C7143f c7143f) {
        this.f30405a = c7143f.f30405a;
        float[] fArr = c7143f.f30406b;
        this.f30406b = AbstractC11041ef.m20371a(fArr.length, fArr);
    }
}
