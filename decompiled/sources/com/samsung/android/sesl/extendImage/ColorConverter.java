package com.samsung.android.sesl.extendImage;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import com.samsung.android.sdk.cover.ScoverState;

/* JADX INFO: loaded from: classes2.dex */
public class ColorConverter {
    private static final double REF_X = 0.95047d;
    private static final double REF_Y = 1.0d;
    private static final double REF_Z = 1.08883d;
    private static final double XYZ_EPSILON = 0.008856d;
    private static final double XYZ_KAPPA = 903.3d;

    public static float acuteAngle(float f11, float f12) {
        float fAbs = Math.abs(f11 - f12);
        return fAbs > 180.0f ? 360.0f - fAbs : fAbs;
    }

    public static double atanApprox(double d11) {
        double dAbs = Math.abs(d11);
        if (dAbs > 1.0d) {
            return Math.copySign(1.5707963267948966d, d11) - atanApprox(1.0d / d11);
        }
        return (0.7853981633974483d * d11) - (((dAbs * 0.0663d) + 0.2447d) * ((dAbs - 1.0d) * d11));
    }

    public static float fastAngleDeg(double d11, double d12) {
        double dAtanApprox;
        double d13;
        double dAtanApprox2;
        if (Math.abs(d11) < 1.0E-9d && Math.abs(d12) < 1.0E-9d) {
            return 0.0f;
        }
        if (Math.abs(d11) < 1.0E-9d) {
            return d12 > 0.0d ? 90.0f : 270.0f;
        }
        if (Math.abs(d12) < 1.0E-9d) {
            return d11 > 0.0d ? 0.0f : 180.0f;
        }
        if (d11 > 0.0d) {
            dAtanApprox2 = atanApprox(d12 / d11);
        } else {
            if (d12 >= 0.0d) {
                dAtanApprox = atanApprox(d12 / d11);
                d13 = 3.141592653589793d;
            } else {
                dAtanApprox = atanApprox(d12 / d11);
                d13 = -3.141592653589793d;
            }
            dAtanApprox2 = dAtanApprox + d13;
        }
        double degrees = Math.toDegrees(dAtanApprox2);
        if (degrees < 0.0d) {
            degrees += 360.0d;
        }
        return (float) degrees;
    }

    public static Bitmap getDebugColorGrid(int[] iArr) {
        float f11 = Resources.getSystem().getDisplayMetrics().density;
        int iMax = Math.max(20, Math.round(80.0f * f11));
        int iMax2 = Math.max(16, Math.round(40.0f * f11));
        int iMax3 = Math.max(1, Math.round(4.0f * f11));
        int length = iArr.length;
        int i11 = (length + 11) / 12;
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap((iMax3 * 13) + (iMax * 12), ((i11 + 1) * iMax3) + (iMax2 * i11), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        canvas.drawColor(-12303292);
        Paint paint = new Paint(1);
        Paint paint2 = new Paint(1);
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeWidth(Math.max(1.0f, f11));
        Paint paint3 = new Paint(1);
        paint3.setTypeface(Typeface.MONOSPACE);
        paint3.setTextAlign(Paint.Align.LEFT);
        paint3.setTextSize(Math.min(iMax2, iMax) * 0.3f);
        Rect rect = new Rect();
        int i12 = 0;
        while (i12 < length) {
            int i13 = ((iMax + iMax3) * (i12 % 12)) + iMax3;
            int i14 = ((iMax2 + iMax3) * (i12 / 12)) + iMax3;
            RectF rectF = new RectF(i13, i14, i13 + iMax, i14 + iMax2);
            int i15 = iArr[i12];
            paint.setColor(i15);
            float fMin = Math.min(iMax, iMax2) * 0.2f;
            canvas.drawRoundRect(rectF, fMin, fMin, paint);
            paint2.setColor(855638016);
            canvas.drawRoundRect(rectF, fMin, fMin, paint2);
            String str = String.format("#%08X", Integer.valueOf(i15));
            int i16 = iMax2;
            int i17 = iMax3;
            paint3.setColor((((i15 >>> 24) & ScoverState.TYPE_NFC_SMART_COVER) < 160 || (((double) (i15 & ScoverState.TYPE_NFC_SMART_COVER)) * 0.114d) + ((((double) ((i15 >>> 8) & ScoverState.TYPE_NFC_SMART_COVER)) * 0.587d) + (((double) ((i15 >>> 16) & ScoverState.TYPE_NFC_SMART_COVER)) * 0.299d)) < 140.0d) ? -1 : -16777216);
            paint3.getTextBounds(str, 0, str.length(), rect);
            float f12 = iMax * 0.9f;
            if (rect.width() > f12) {
                paint3.setTextSize(paint3.getTextSize() * (f12 / rect.width()));
                paint3.getTextBounds(str, 0, str.length(), rect);
            }
            float fCenterX = (rectF.centerX() - (rect.width() / 2.0f)) - rect.left;
            Paint.FontMetrics fontMetrics = paint3.getFontMetrics();
            canvas.drawText(str, fCenterX, (((fontMetrics.descent - fontMetrics.ascent) / 2.0f) - fontMetrics.descent) + rectF.centerY(), paint3);
            i12++;
            iMax2 = i16;
            iMax3 = i17;
        }
        return bitmapCreateBitmap;
    }

    public static double[] getLABFastRGB(int i11) {
        return getLABFastRGB((i11 >>> 16) & ScoverState.TYPE_NFC_SMART_COVER, (i11 >>> 8) & ScoverState.TYPE_NFC_SMART_COVER, i11 & ScoverState.TYPE_NFC_SMART_COVER);
    }

    public static double getLABSaturation(double d11, double d12) {
        return Math.sqrt((d12 * d12) + (d11 * d11)) / 128.0d;
    }

    public static int getRGBFromLAB(double[] dArr) {
        return getRGBFromLAB(dArr[0], dArr[1], dArr[2]);
    }

    public static String toHexString(int[] iArr) {
        if (iArr == null) {
            return null;
        }
        StringBuilder sb2 = new StringBuilder();
        for (int i11 = 0; i11 < iArr.length; i11++) {
            sb2.append("[");
            sb2.append(i11);
            sb2.append("] #");
            sb2.append(Integer.toHexString(iArr[i11]));
        }
        return sb2.toString();
    }

    public static double[] getLABFastRGB(int i11, double[] dArr) {
        return getLABFastRGB((i11 >>> 16) & ScoverState.TYPE_NFC_SMART_COVER, (i11 >>> 8) & ScoverState.TYPE_NFC_SMART_COVER, i11 & ScoverState.TYPE_NFC_SMART_COVER, dArr);
    }

    public static int getRGBFromLAB(double d11, double d12, double d13) {
        double d14 = (d11 + 16.0d) / 116.0d;
        double d15 = (d12 / 500.0d) + d14;
        double d16 = d14 - (d13 / 200.0d);
        double d17 = d15 * d15 * d15;
        double d18 = d14 * d14 * d14;
        double d19 = d16 * d16 * d16;
        if (d17 <= XYZ_EPSILON) {
            d17 = ((d15 * 116.0d) - 16.0d) / XYZ_KAPPA;
        }
        if (d11 <= 8.0d) {
            d18 = d11 / XYZ_KAPPA;
        }
        if (d19 <= XYZ_EPSILON) {
            d19 = ((d16 * 116.0d) - 16.0d) / XYZ_KAPPA;
        }
        double d21 = d17 * REF_X;
        double d22 = d18 * 1.0d;
        double d23 = d19 * REF_Z;
        double d24 = ((-0.4985314d) * d23) + ((-1.5371385d) * d22) + (3.2404542d * d21);
        double d25 = (0.041556d * d23) + (1.8760108d * d22) + ((-0.969266d) * d21);
        double d26 = (d23 * 1.0572252d) + (d22 * (-0.2040259d)) + (d21 * 0.0556434d);
        return ((int) ((Math.max(0.0d, Math.min(1.0d, d26 > 0.0031308d ? (Math.pow(d26, 0.4166666666666667d) * 1.055d) - 0.055d : d26 * 12.92d)) * 255.0d) + 0.5d)) | (((int) ((Math.max(0.0d, Math.min(1.0d, d24 > 0.0031308d ? (Math.pow(d24, 0.4166666666666667d) * 1.055d) - 0.055d : d24 * 12.92d)) * 255.0d) + 0.5d)) << 16) | (-16777216) | (((int) ((Math.max(0.0d, Math.min(1.0d, d25 > 0.0031308d ? (Math.pow(d25, 0.4166666666666667d) * 1.055d) - 0.055d : d25 * 12.92d)) * 255.0d) + 0.5d)) << 8);
    }

    public static double[] getLABFastRGB(int i11, int i12, int i13) {
        return getLABFastRGB(i11, i12, i13, null);
    }

    public static double[] getLABFastRGB(int i11, int i12, int i13, double[] dArr) {
        double d11 = ((double) i11) / 255.0d;
        double d12 = ((double) i12) / 255.0d;
        double d13 = ((double) i13) / 255.0d;
        double dPow = d11 > 0.04045d ? Math.pow((d11 + 0.055d) / 1.055d, 2.4d) : d11 / 12.92d;
        double dPow2 = d12 > 0.04045d ? Math.pow((d12 + 0.055d) / 1.055d, 2.4d) : d12 / 12.92d;
        double dPow3 = d13 > 0.04045d ? Math.pow((d13 + 0.055d) / 1.055d, 2.4d) : d13 / 12.92d;
        double d14 = ((0.1804375d * dPow3) + ((0.3575761d * dPow2) + (0.4124564d * dPow))) / REF_X;
        double d15 = ((0.072175d * dPow3) + ((0.7151522d * dPow2) + (0.2126729d * dPow))) / 1.0d;
        double d16 = ((dPow3 * 0.9503041d) + ((dPow2 * 0.119192d) + (dPow * 0.0193339d))) / REF_Z;
        double d17 = d15 <= 0.9999d ? d15 : 1.0d;
        double dCbrt = d14 > XYZ_EPSILON ? Math.cbrt(d14) : ((d14 * XYZ_KAPPA) + 16.0d) / 116.0d;
        double dCbrt2 = d17 > XYZ_EPSILON ? Math.cbrt(d17) : ((d17 * XYZ_KAPPA) + 16.0d) / 116.0d;
        double d18 = (116.0d * dCbrt2) - 16.0d;
        double d19 = (dCbrt - dCbrt2) * 500.0d;
        double dCbrt3 = (dCbrt2 - (d16 > XYZ_EPSILON ? Math.cbrt(d16) : ((d16 * XYZ_KAPPA) + 16.0d) / 116.0d)) * 200.0d;
        if (dArr == null) {
            return new double[]{d18, d19, dCbrt3};
        }
        dArr[0] = d18;
        dArr[1] = d19;
        dArr[2] = dCbrt3;
        return dArr;
    }
}
