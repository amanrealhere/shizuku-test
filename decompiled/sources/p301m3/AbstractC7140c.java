package p301m3;

import android.graphics.Color;
import com.samsung.android.sdk.cover.ScoverState;
import com.samsung.android.sdk.routines.p070v3.data.result.CustomCodeBase;

/* JADX INFO: renamed from: m3.c */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC7140c {

    /* JADX INFO: renamed from: a */
    public static final ThreadLocal f30398a = new ThreadLocal();

    /* JADX INFO: renamed from: a */
    public static void m15467a(int i11, int i12, int i13, float[] fArr) {
        float f11;
        float fAbs;
        float f12 = i11 / 255.0f;
        float f13 = i12 / 255.0f;
        float f14 = i13 / 255.0f;
        float fMax = Math.max(f12, Math.max(f13, f14));
        float fMin = Math.min(f12, Math.min(f13, f14));
        float f15 = fMax - fMin;
        float f16 = (fMax + fMin) / 2.0f;
        if (fMax == fMin) {
            f11 = 0.0f;
            fAbs = 0.0f;
        } else {
            if (fMax == f12) {
                f11 = ((f13 - f14) / f15) % 6.0f;
            } else {
                f11 = fMax == f13 ? ((f14 - f12) / f15) + 2.0f : 4.0f + ((f12 - f13) / f15);
            }
            fAbs = f15 / (1.0f - Math.abs((2.0f * f16) - 1.0f));
        }
        float f17 = (f11 * 60.0f) % 360.0f;
        if (f17 < 0.0f) {
            f17 += 360.0f;
        }
        fArr[0] = f17 < 0.0f ? 0.0f : Math.min(f17, 360.0f);
        fArr[1] = fAbs < 0.0f ? 0.0f : Math.min(fAbs, 1.0f);
        fArr[2] = f16 >= 0.0f ? Math.min(f16, 1.0f) : 0.0f;
    }

    /* JADX INFO: renamed from: b */
    public static int m15468b(double d11, double d12, double d13) {
        double d14 = (((-0.4986d) * d13) + (((-1.5372d) * d12) + (3.2406d * d11))) / 100.0d;
        double d15 = ((0.0415d * d13) + ((1.8758d * d12) + ((-0.9689d) * d11))) / 100.0d;
        double d16 = ((1.057d * d13) + (((-0.204d) * d12) + (0.0557d * d11))) / 100.0d;
        double dPow = d14 > 0.0031308d ? (Math.pow(d14, 0.4166666666666667d) * 1.055d) - 0.055d : d14 * 12.92d;
        double dPow2 = d15 > 0.0031308d ? (Math.pow(d15, 0.4166666666666667d) * 1.055d) - 0.055d : d15 * 12.92d;
        double dPow3 = d16 > 0.0031308d ? (Math.pow(d16, 0.4166666666666667d) * 1.055d) - 0.055d : d16 * 12.92d;
        int iRound = (int) Math.round(dPow * 255.0d);
        int iMin = iRound < 0 ? 0 : Math.min(iRound, ScoverState.TYPE_NFC_SMART_COVER);
        int iRound2 = (int) Math.round(dPow2 * 255.0d);
        int iMin2 = iRound2 < 0 ? 0 : Math.min(iRound2, ScoverState.TYPE_NFC_SMART_COVER);
        int iRound3 = (int) Math.round(dPow3 * 255.0d);
        return Color.rgb(iMin, iMin2, iRound3 >= 0 ? Math.min(iRound3, ScoverState.TYPE_NFC_SMART_COVER) : 0);
    }

    /* JADX INFO: renamed from: c */
    public static int m15469c(float f11, int i11, int i12) {
        float f12 = 1.0f - f11;
        return Color.argb((int) ((Color.alpha(i12) * f11) + (Color.alpha(i11) * f12)), (int) ((Color.red(i12) * f11) + (Color.red(i11) * f12)), (int) ((Color.green(i12) * f11) + (Color.green(i11) * f12)), (int) ((Color.blue(i12) * f11) + (Color.blue(i11) * f12)));
    }

    /* JADX INFO: renamed from: d */
    public static double m15470d(int i11, int i12) {
        if (Color.alpha(i12) != 255) {
            throw new IllegalArgumentException("background can not be translucent: #" + Integer.toHexString(i12));
        }
        if (Color.alpha(i11) < 255) {
            i11 = m15473g(i11, i12);
        }
        double dM15471e = m15471e(i11) + 0.05d;
        double dM15471e2 = m15471e(i12) + 0.05d;
        return Math.max(dM15471e, dM15471e2) / Math.min(dM15471e, dM15471e2);
    }

    /* JADX INFO: renamed from: e */
    public static double m15471e(int i11) {
        ThreadLocal threadLocal = f30398a;
        double[] dArr = (double[]) threadLocal.get();
        if (dArr == null) {
            dArr = new double[3];
            threadLocal.set(dArr);
        }
        int iRed = Color.red(i11);
        int iGreen = Color.green(i11);
        int iBlue = Color.blue(i11);
        if (dArr.length != 3) {
            throw new IllegalArgumentException("outXyz must have a length of 3.");
        }
        double d11 = ((double) iRed) / 255.0d;
        double dPow = d11 < 0.04045d ? d11 / 12.92d : Math.pow((d11 + 0.055d) / 1.055d, 2.4d);
        double d12 = ((double) iGreen) / 255.0d;
        double dPow2 = d12 < 0.04045d ? d12 / 12.92d : Math.pow((d12 + 0.055d) / 1.055d, 2.4d);
        double d13 = ((double) iBlue) / 255.0d;
        double dPow3 = d13 < 0.04045d ? d13 / 12.92d : Math.pow((d13 + 0.055d) / 1.055d, 2.4d);
        dArr[0] = ((0.1805d * dPow3) + (0.3576d * dPow2) + (0.4124d * dPow)) * 100.0d;
        double d14 = ((0.0722d * dPow3) + (0.7152d * dPow2) + (0.2126d * dPow)) * 100.0d;
        dArr[1] = d14;
        dArr[2] = ((dPow3 * 0.9505d) + (dPow2 * 0.1192d) + (dPow * 0.0193d)) * 100.0d;
        return d14 / 100.0d;
    }

    /* JADX INFO: renamed from: f */
    public static int m15472f(float f11, int i11, int i12) {
        int iAlpha = Color.alpha(i12);
        int i13 = ScoverState.TYPE_NFC_SMART_COVER;
        if (iAlpha != 255) {
            throw new IllegalArgumentException("background can not be translucent: #" + Integer.toHexString(i12));
        }
        double d11 = f11;
        if (m15470d(m15475i(i11, ScoverState.TYPE_NFC_SMART_COVER), i12) < d11) {
            return -1;
        }
        int i14 = 0;
        for (int i15 = 0; i15 <= 10 && i13 - i14 > 1; i15++) {
            int i16 = (i14 + i13) / 2;
            if (m15470d(m15475i(i11, i16), i12) < d11) {
                i14 = i16;
            } else {
                i13 = i16;
            }
        }
        return i13;
    }

    /* JADX INFO: renamed from: g */
    public static int m15473g(int i11, int i12) {
        int iAlpha = Color.alpha(i12);
        int iAlpha2 = Color.alpha(i11);
        int i13 = 255 - (((255 - iAlpha2) * (255 - iAlpha)) / ScoverState.TYPE_NFC_SMART_COVER);
        return Color.argb(i13, m15474h(Color.red(i11), iAlpha2, Color.red(i12), iAlpha, i13), m15474h(Color.green(i11), iAlpha2, Color.green(i12), iAlpha, i13), m15474h(Color.blue(i11), iAlpha2, Color.blue(i12), iAlpha, i13));
    }

    /* JADX INFO: renamed from: h */
    public static int m15474h(int i11, int i12, int i13, int i14, int i15) {
        if (i15 == 0) {
            return 0;
        }
        return (((255 - i12) * (i13 * i14)) + ((i11 * ScoverState.TYPE_NFC_SMART_COVER) * i12)) / (i15 * ScoverState.TYPE_NFC_SMART_COVER);
    }

    /* JADX INFO: renamed from: i */
    public static int m15475i(int i11, int i12) {
        if (i12 < 0 || i12 > 255) {
            throw new IllegalArgumentException("alpha must be between 0 and 255.");
        }
        return (i11 & CustomCodeBase.CUSTOM_CODE_VALUE_MASK) | (i12 << 24);
    }
}
