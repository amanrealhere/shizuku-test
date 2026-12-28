package p023b0;

import com.samsung.android.ocr.AbstractC2834b;
import p522w9.AbstractC11346v1;

/* JADX INFO: renamed from: b0.b */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0958b {

    /* JADX INFO: renamed from: a */
    public static final float[] f4032a;

    static {
        float f11;
        float f12;
        float f13;
        float f14;
        float f15;
        float f16;
        float f17;
        float f18;
        float f19;
        float[] fArr = new float[101];
        f4032a = fArr;
        float[] fArr2 = new float[101];
        float f21 = 0.0f;
        int i11 = 0;
        float f22 = 0.0f;
        while (true) {
            float f23 = 1.0f;
            if (i11 >= 100) {
                fArr2[100] = 1.0f;
                fArr[100] = 1.0f;
                return;
            }
            float f24 = i11 / 100;
            float f25 = 1.0f;
            while (true) {
                f11 = ((f25 - f21) / 2.0f) + f21;
                f12 = f23 - f11;
                f13 = f11 * 3.0f * f12;
                f14 = f11 * f11 * f11;
                float f26 = (((f11 * 0.35000002f) + (f12 * 0.175f)) * f13) + f14;
                f15 = f23;
                if (Math.abs(f26 - f24) < 1.0E-5d) {
                    break;
                }
                if (f26 > f24) {
                    f25 = f11;
                } else {
                    f21 = f11;
                }
                f23 = f15;
            }
            float f27 = 0.5f;
            fArr[i11] = (((f12 * 0.5f) + f11) * f13) + f14;
            float f28 = f15;
            while (true) {
                f16 = ((f28 - f22) / 2.0f) + f22;
                f17 = f15 - f16;
                f18 = f16 * 3.0f * f17;
                f19 = f16 * f16 * f16;
                float f29 = (((f17 * f27) + f16) * f18) + f19;
                float f31 = f28;
                if (Math.abs(f29 - f24) >= 1.0E-5d) {
                    if (f29 > f24) {
                        f28 = f16;
                    } else {
                        f22 = f16;
                        f28 = f31;
                    }
                    f27 = 0.5f;
                }
            }
            fArr2[i11] = (((f16 * 0.35000002f) + (f17 * 0.175f)) * f18) + f19;
            i11++;
        }
    }

    /* JADX INFO: renamed from: a */
    public static C0957a m2501a(float f11) {
        float f12 = 0.0f;
        float f13 = 1.0f;
        float fM20595b = AbstractC11346v1.m20595b(f11, 0.0f, 1.0f);
        float f14 = 100;
        int i11 = (int) (f14 * fM20595b);
        if (i11 < 100) {
            float f15 = i11 / f14;
            int i12 = i11 + 1;
            float f16 = i12 / f14;
            float[] fArr = f4032a;
            float f17 = fArr[i11];
            float f18 = (fArr[i12] - f17) / (f16 - f15);
            float fM8484a = AbstractC2834b.m8484a(fM20595b, f15, f18, f17);
            f12 = f18;
            f13 = fM8484a;
        }
        return new C0957a(f13, f12);
    }
}
