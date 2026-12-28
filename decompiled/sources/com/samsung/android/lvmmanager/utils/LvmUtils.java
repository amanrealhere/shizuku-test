package com.samsung.android.lvmmanager.utils;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import com.arcsoft.libarccommon.utils.ArcCommonLog;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.sdk.cover.ScoverState;
import java.nio.ByteBuffer;
import java.util.Locale;
import srib.aivs.lvmpm.LVMUtilityInterface;

/* JADX INFO: loaded from: classes.dex */
public class LvmUtils {
    public static final int MASK_FREE_ZONE = -8355712;
    public static final int PATCHING_BUFFER_ZONE_PIXEL_DEFAULT = 15;
    public static final float PATCHING_BUFFER_ZONE_PIXEL_SCALE = 0.009765625f;
    private static final String TAG = "LvmUtils";

    public static byte[] convertBitmapToARGB8888(Bitmap bitmap) {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(bitmap.getByteCount());
        bitmap.copyPixelsToBuffer(byteBufferAllocate);
        return byteBufferAllocate.array();
    }

    public static byte[] convertBitmapToAlpha8(Bitmap bitmap) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int i11 = width * height;
        int[] iArr = new int[i11];
        byte[] bArr = new byte[i11];
        bitmap.getPixels(iArr, 0, width, 0, 0, width, height);
        for (int i12 = 0; i12 < i11; i12++) {
            if (iArr[i12] != -1) {
                bArr[i12] = 0;
            } else {
                bArr[i12] = -1;
            }
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ALPHA_8);
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        bitmapCreateBitmap.copyPixelsFromBuffer(byteBufferWrap);
        return byteBufferWrap.array();
    }

    public static byte[] convertBitmapToAlpha8_128version(Bitmap bitmap) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int i11 = width * height;
        int[] iArr = new int[i11];
        byte[] bArr = new byte[i11];
        bitmap.getPixels(iArr, 0, width, 0, 0, width, height);
        for (int i12 = 0; i12 < i11; i12++) {
            int iRed = Color.red(iArr[i12]);
            if (iRed >= 64 && iRed < 192) {
                bArr[i12] = -1;
            } else if (iArr[i12] != -1) {
                bArr[i12] = 0;
            } else {
                bArr[i12] = -1;
            }
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ALPHA_8);
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        bitmapCreateBitmap.copyPixelsFromBuffer(byteBufferWrap);
        return byteBufferWrap.array();
    }

    public static byte[] convertBitmapToRBG8888(Bitmap bitmap) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int i11 = width * height;
        int[] iArr = new int[i11];
        bitmap.getPixels(iArr, 0, width, 0, 0, width, height);
        byte[] bArr = new byte[i11 * 3];
        int i12 = 0;
        for (int i13 = 0; i13 < i11; i13++) {
            int i14 = iArr[i13];
            bArr[i12] = (byte) ((i14 >> 16) & ScoverState.TYPE_NFC_SMART_COVER);
            int i15 = i12 + 2;
            bArr[i12 + 1] = (byte) ((i14 >> 8) & ScoverState.TYPE_NFC_SMART_COVER);
            i12 += 3;
            bArr[i15] = (byte) (i14 & ScoverState.TYPE_NFC_SMART_COVER);
        }
        return bArr;
    }

    private static int getBufferZoneLength(int width, int height) {
        if (width > height) {
            return (int) Math.ceil(width * 0.009765625f);
        }
        int iCeil = (int) Math.ceil(height * 0.009765625f);
        Locale locale = Locale.US;
        StringBuilder sbM8502s = AbstractC2834b.m8502s("@getBufferZoneLength, buffer zone len of ", ArcCommonLog.TAG_COMMA, " : ", width, height);
        sbM8502s.append(iCeil);
        LogFilter.m8460i(TAG, sbM8502s.toString());
        return iCeil;
    }

    public static int getCropMargin(int w3, int h11) {
        if (w3 >= 0 && h11 >= 0) {
            return (int) (Math.sqrt(w3 * h11) * 0.30000001192092896d);
        }
        LogFilter.m8459e(TAG, "@getCropMargin width or height is less than 0");
        return 0;
    }

    public static Bitmap imagePatching(Bitmap input, Bitmap predict, Bitmap mask) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        LVMUtilityInterface lVMUtilityInterface = new LVMUtilityInterface();
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(input.getWidth(), input.getHeight(), Bitmap.Config.ARGB_8888);
        lVMUtilityInterface.m18670a(input, predict, mask, bitmapCreateBitmap, getBufferZoneLength(input.getWidth(), input.getHeight()));
        LogFilter.m8460i(TAG, "@imagePatching, patching time ms " + (System.currentTimeMillis() - jCurrentTimeMillis));
        return bitmapCreateBitmap;
    }

    public static boolean isHumanSeg(Bitmap inputBitmap) {
        return new LVMUtilityInterface().m18673d(inputBitmap.getHeight(), inputBitmap.getWidth(), convertBitmapToRBG8888(inputBitmap));
    }

    public static Bitmap mirrorFill(Bitmap inputBitmap, Rect innerRect) {
        int i11 = innerRect.left;
        int i12 = innerRect.top;
        return mirrorPadding(Bitmap.createBitmap(inputBitmap, i11, i12, innerRect.right - i11, innerRect.bottom - i12, new Matrix(), true), new Rect(innerRect.left, innerRect.top, inputBitmap.getWidth() - innerRect.right, inputBitmap.getHeight() - innerRect.bottom));
    }

    private static Bitmap mirrorPadding(Bitmap originalBitmap, Rect rect) {
        Paint paint;
        float f11;
        Canvas canvas;
        Bitmap bitmap;
        Matrix matrix;
        float f12;
        Paint paint2;
        int i11 = rect.top;
        int i12 = rect.bottom;
        int i13 = rect.left;
        int i14 = rect.right;
        int width = originalBitmap.getWidth();
        int height = originalBitmap.getHeight();
        int i15 = width + i13;
        int i16 = height + i11;
        int i17 = i16 + i12;
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i15 + i14, i17, Bitmap.Config.ARGB_8888);
        Canvas canvas2 = new Canvas(bitmapCreateBitmap);
        canvas2.drawBitmap(originalBitmap, (Rect) null, new Rect(i13, i11, i15, i16), (Paint) null);
        Matrix matrix2 = new Matrix();
        matrix2.preScale(1.0f, -1.0f);
        if (i11 > 0) {
            f11 = 0.0f;
            paint = null;
            canvas2.drawBitmap(Bitmap.createBitmap(originalBitmap, 0, 0, width, i11, matrix2, true), i13, 0.0f, (Paint) null);
        } else {
            paint = null;
            f11 = 0.0f;
        }
        matrix2.reset();
        matrix2.preScale(1.0f, -1.0f);
        if (i12 > 0) {
            canvas = canvas2;
            Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(originalBitmap, 0, height - i12, width, i12, matrix2, true);
            matrix2 = matrix2;
            canvas.drawBitmap(bitmapCreateBitmap2, i13, i16, paint);
        } else {
            canvas = canvas2;
        }
        matrix2.reset();
        matrix2.preScale(-1.0f, 1.0f);
        if (i13 > 0) {
            f12 = f11;
            bitmap = bitmapCreateBitmap;
            matrix = matrix2;
            paint2 = paint;
            canvas.drawBitmap(Bitmap.createBitmap(bitmap, i13, 0, i13, i17, matrix, true), f12, f12, paint2);
        } else {
            bitmap = bitmapCreateBitmap;
            matrix = matrix2;
            f12 = f11;
            paint2 = paint;
        }
        matrix.reset();
        matrix.preScale(-1.0f, 1.0f);
        if (i14 > 0) {
            canvas.drawBitmap(Bitmap.createBitmap(bitmap, i15 - i14, 0, i14, i17, matrix, true), i15, f12, paint2);
        }
        return bitmap;
    }

    public static boolean preFaceFilter(Bitmap input, Bitmap mask) {
        LogFilter.m8460i(TAG, "@preFaceFilter");
        return new LVMUtilityInterface().m18674e(convertBitmapToRBG8888(input), convertBitmapToAlpha8(mask), input.getHeight(), input.getWidth());
    }

    public static boolean preFaceFilterAdaptiveMask(Bitmap input, Bitmap mask) {
        LVMUtilityInterface lVMUtilityInterface = new LVMUtilityInterface();
        if (input.getWidth() != mask.getWidth() || input.getHeight() != mask.getHeight()) {
            LogFilter.m8460i(TAG, "@preFaceFilterAdaptiveMaskmask and input size is not same");
            return false;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean zM18671b = lVMUtilityInterface.m18671b(input, mask, input.getHeight(), input.getWidth());
        LogFilter.m8460i(TAG, "@preFaceFilterAdaptiveMask total time for preFaceFilter_AI_DRAW is" + (System.currentTimeMillis() - jCurrentTimeMillis));
        if (zM18671b) {
            LogFilter.m8460i(TAG, "@preFaceFilterAdaptiveMask image is unblocked by preFaceFilter_AI_DRAW");
            return zM18671b;
        }
        LogFilter.m8460i(TAG, "@preFaceFilterAdaptiveMask image is blocked by preFaceFilter_AI_DRAW");
        return zM18671b;
    }

    public static int getCropMargin(int w3, int h11, float marginFactor) {
        if (w3 >= 0 && h11 >= 0) {
            return (int) (Math.sqrt(w3 * h11) * ((double) marginFactor));
        }
        LogFilter.m8459e(TAG, "@getCropMargin width or height is less than 0");
        return 0;
    }
}
