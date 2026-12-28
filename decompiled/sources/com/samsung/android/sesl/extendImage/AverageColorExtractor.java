package com.samsung.android.sesl.extendImage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.Log;
import com.samsung.android.sdk.cover.ScoverState;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.OutputStream;
import java.lang.reflect.Array;
import p004a3.AbstractC0073a;

/* JADX INFO: loaded from: classes2.dex */
public class AverageColorExtractor {
    private static final int COLOR_CHANNELS = 3;
    private static final int MAX_SAFE_BITMAP_SIZE = 256;
    private static final String TAG = "AverageColorExtractor";
    private final int[][] mIntegralCount;
    private final int[][][] mIntegralSum;
    private final boolean mIsInitialized;
    private final int mOriginalHeight;
    private final int mOriginalWidth;
    private final int mSampleHeight;
    private final int mSampleWidth;
    private final float mScaleRatio;

    public AverageColorExtractor(Bitmap bitmap) {
        this(bitmap, 256);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x005e  */
    private static Bitmap getBitmapFromDrawable(Drawable drawable, int i11) {
        Bitmap bitmapCreateBitmap;
        Rect bounds = drawable.getBounds();
        int intrinsicWidth = bounds.isEmpty() ? drawable.getIntrinsicWidth() : bounds.width();
        int intrinsicHeight = bounds.isEmpty() ? drawable.getIntrinsicHeight() : bounds.height();
        float f11 = i11 / (intrinsicWidth > intrinsicHeight ? intrinsicWidth : intrinsicHeight);
        int i12 = (int) ((intrinsicWidth * f11) + 0.5f);
        int i13 = (int) ((intrinsicHeight * f11) + 0.5f);
        if (drawable instanceof BitmapDrawable) {
            BitmapDrawable bitmapDrawable = (BitmapDrawable) drawable;
            if (bitmapDrawable.getBitmap() == null || bitmapDrawable.getBitmap().getColorSpace() == null) {
                bitmapCreateBitmap = Bitmap.createBitmap(i12, i13, Bitmap.Config.ARGB_8888);
            } else {
                Bitmap bitmap = bitmapDrawable.getBitmap();
                bitmapCreateBitmap = Bitmap.createBitmap(i12, i13, Bitmap.Config.ARGB_8888, bitmap.hasAlpha(), bitmap.getColorSpace());
            }
        } else {
            bitmapCreateBitmap = Bitmap.createBitmap(i12, i13, Bitmap.Config.ARGB_8888);
        }
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        canvas.scale(f11, f11);
        if (bounds.isEmpty()) {
            drawable.setBounds(0, 0, intrinsicWidth, intrinsicHeight);
        } else {
            canvas.translate(-bounds.left, -bounds.top);
        }
        drawable.draw(canvas);
        return bitmapCreateBitmap;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private boolean initializeIntegralImages(Bitmap bitmap) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int[] iArr = new int[width * height];
        int i11 = 0;
        bitmap.getPixels(iArr, 0, width, 0, 0, width, height);
        Log.i(TAG, "pixel_extraction_complete");
        int[][][] iArr2 = this.mIntegralSum;
        int[][] iArr3 = iArr2[0];
        int i12 = 1;
        int[][] iArr4 = iArr2[1];
        int[][] iArr5 = iArr2[2];
        int[][] iArr6 = this.mIntegralCount;
        int i13 = 0;
        int i14 = 1;
        while (i14 <= height) {
            int[] iArr7 = iArr3[i14];
            int i15 = i14 - 1;
            int[] iArr8 = iArr3[i15];
            int[] iArr9 = iArr4[i14];
            int[] iArr10 = iArr4[i15];
            int[] iArr11 = iArr5[i14];
            int[] iArr12 = iArr5[i15];
            int[] iArr13 = iArr6[i14];
            int[] iArr14 = iArr6[i15];
            int i16 = i11;
            int i17 = i16;
            int i18 = i17;
            int i19 = i18;
            int i21 = i12;
            while (i21 <= width) {
                int i22 = i12;
                int i23 = iArr[i13];
                int[][] iArr15 = iArr6;
                int i24 = ~((((i23 >>> 24) & ScoverState.TYPE_NFC_SMART_COVER) - 1) >> 31);
                int i25 = (i23 >> 16) & ScoverState.TYPE_NFC_SMART_COVER & i24;
                int i26 = (i23 >> 8) & ScoverState.TYPE_NFC_SMART_COVER & i24;
                int i27 = i23 & ScoverState.TYPE_NFC_SMART_COVER & i24;
                int i28 = i25 + iArr8[i21] + i16;
                int i29 = i21 - 1;
                int i31 = i28 - iArr8[i29];
                iArr7[i21] = i31;
                i17 = ((i26 + iArr10[i21]) + i17) - iArr10[i29];
                iArr9[i21] = i17;
                i18 = ((i27 + iArr12[i21]) + i18) - iArr12[i29];
                iArr11[i21] = i18;
                i19 = (((i24 & 1) + iArr14[i21]) + i19) - iArr14[i29];
                iArr13[i21] = i19;
                i21++;
                i13++;
                iArr6 = iArr15;
                i12 = i22;
                i16 = i31;
            }
            i14++;
            i11 = 0;
        }
        boolean z9 = i12;
        Log.i(TAG, "integral_calculation_complete");
        return z9;
    }

    public static AverageColorExtractor load(File file) {
        try {
            FileInputStream fileInputStream = new FileInputStream(file);
            try {
                BufferedInputStream bufferedInputStream = new BufferedInputStream(fileInputStream, SpenSettingSelectionInfo.FIND_TYPE_LINK);
                try {
                    ObjectInputStream objectInputStream = new ObjectInputStream(bufferedInputStream);
                    try {
                        AverageColorExtractor averageColorExtractor = new AverageColorExtractor(objectInputStream.readInt(), objectInputStream.readInt(), objectInputStream.readInt(), objectInputStream.readInt(), objectInputStream.readFloat(), (int[][][]) objectInputStream.readObject());
                        objectInputStream.close();
                        bufferedInputStream.close();
                        fileInputStream.close();
                        return averageColorExtractor;
                    } catch (Throwable th2) {
                        try {
                            objectInputStream.close();
                            throw th2;
                        } catch (Throwable th3) {
                            th2.addSuppressed(th3);
                            throw th2;
                        }
                    }
                } catch (Throwable th4) {
                    try {
                        bufferedInputStream.close();
                        throw th4;
                    } catch (Throwable th5) {
                        th4.addSuppressed(th5);
                        throw th4;
                    }
                }
            } catch (Throwable th6) {
                try {
                    fileInputStream.close();
                    throw th6;
                } catch (Throwable th7) {
                    th6.addSuppressed(th7);
                    throw th6;
                }
            }
        } catch (IOException | ClassCastException | ClassNotFoundException e2) {
            Log.e(TAG, "load failed", e2);
            return null;
        }
    }

    private static float readFloat(InputStream inputStream) throws IOException {
        return Float.intBitsToFloat(readInt(inputStream));
    }

    private static int readInt(InputStream inputStream) throws IOException {
        int i11 = inputStream.read();
        int i12 = inputStream.read();
        int i13 = inputStream.read();
        int i14 = inputStream.read();
        if ((i11 | i12 | i13 | i14) >= 0) {
            return i14 | (i11 << 24) | (i12 << 16) | (i13 << 8);
        }
        throw new EOFException();
    }

    private static void writeFloat(OutputStream outputStream, float f11) throws IOException {
        writeInt(outputStream, Float.floatToIntBits(f11));
    }

    private static void writeInt(OutputStream outputStream, int i11) throws IOException {
        outputStream.write((i11 >>> 24) & ScoverState.TYPE_NFC_SMART_COVER);
        outputStream.write((i11 >>> 16) & ScoverState.TYPE_NFC_SMART_COVER);
        outputStream.write((i11 >>> 8) & ScoverState.TYPE_NFC_SMART_COVER);
        outputStream.write(i11 & ScoverState.TYPE_NFC_SMART_COVER);
    }

    public void cleanup() {
        Log.d(TAG, "cleanup - only Integral Image in use, no bitmaps to recycle");
    }

    public int getAverageColor(Rect rect) {
        return getAverageColor(rect, null);
    }

    public int getAverageColorWithAlpha(Rect rect) {
        int iHeight;
        int i11;
        int i12;
        if (this.mIsInitialized && !rect.isEmpty()) {
            float f11 = this.mScaleRatio;
            int i13 = 1;
            boolean z9 = 1.0f == f11;
            int i14 = rect.left;
            if (!z9) {
                i14 = (int) ((i14 * f11) + 0.5f);
            }
            int i15 = rect.top;
            if (!z9) {
                i15 = (int) ((i15 * f11) + 0.5f);
            }
            int i16 = rect.right;
            if (!z9) {
                i16 = (int) ((i16 * f11) + 0.5f);
            }
            int i17 = z9 ? rect.bottom : (int) ((rect.bottom * f11) + 0.5f);
            if (i14 < 0) {
                i14 = 0;
            }
            int i18 = i14 + 1;
            if (i15 < 0) {
                i15 = 0;
            }
            int i19 = i15 + 1;
            int i21 = this.mSampleWidth;
            if (i16 >= i21) {
                i16 = i21 - 1;
            }
            int i22 = i16 + 1;
            int i23 = this.mSampleHeight;
            if (i17 >= i23) {
                i17 = i23 - 1;
            }
            int i24 = i17 + 1;
            if (i18 < i22 && i19 < i24) {
                int[][][] iArr = this.mIntegralSum;
                int[][] iArr2 = iArr[0];
                int[][] iArr3 = iArr[1];
                int[][] iArr4 = iArr[2];
                int[][] iArr5 = this.mIntegralCount;
                int[] iArr6 = iArr2[i24];
                int i25 = iArr6[i22] - iArr6[i14];
                int[] iArr7 = iArr2[i15];
                int i26 = (i25 - iArr7[i22]) + iArr7[i14];
                int[] iArr8 = iArr3[i24];
                int i27 = iArr8[i22] - iArr8[i14];
                int[] iArr9 = iArr3[i15];
                int i28 = (i27 - iArr9[i22]) + iArr9[i14];
                int[] iArr10 = iArr4[i24];
                int i29 = iArr10[i22] - iArr10[i14];
                int[] iArr11 = iArr4[i15];
                int i31 = (i29 - iArr11[i22]) + iArr11[i14];
                if (iArr5 == null) {
                    iHeight = rect.height() * rect.width();
                } else {
                    int[] iArr12 = iArr5[i24];
                    int i32 = iArr12[i22] - iArr12[i14];
                    int[] iArr13 = iArr5[i15];
                    iHeight = (i32 - iArr13[i22]) + iArr13[i14];
                }
                int i33 = (i24 - i19) * (i22 - i18);
                if (iHeight == 0) {
                    return 0;
                }
                if (iHeight == i33) {
                    i11 = ((i26 / iHeight) << 16) | (-16777216) | ((i28 / iHeight) << 8);
                    i12 = i31 / iHeight;
                } else {
                    int i34 = (int) ((iHeight * 255.0f) / i33);
                    if (i34 > 255) {
                        i13 = 255;
                    } else if (i34 >= 1) {
                        i13 = i34;
                    }
                    i11 = (i13 << 24) | ((i26 / iHeight) << 16) | ((i28 / iHeight) << 8);
                    i12 = i31 / iHeight;
                }
                return i11 | i12;
            }
        }
        return 0;
    }

    public int[] getAverageColors(Rect[] rectArr) {
        int iHeight;
        Rect[] rectArr2 = rectArr;
        if (!this.mIsInitialized || rectArr2 == null || rectArr2.length == 0) {
            return null;
        }
        int[] iArr = new int[rectArr2.length];
        float f11 = this.mScaleRatio;
        boolean z9 = true;
        boolean z11 = 1.0f == f11;
        int[][][] iArr2 = this.mIntegralSum;
        int[][] iArr3 = iArr2[0];
        int[][] iArr4 = iArr2[1];
        int[][] iArr5 = iArr2[2];
        int[][] iArr6 = this.mIntegralCount;
        int i11 = 0;
        while (i11 < rectArr2.length) {
            Rect rect = rectArr2[i11];
            int i12 = rect.left;
            if (!z11) {
                i12 = (int) ((i12 * f11) + 0.5f);
            }
            int i13 = rect.top;
            if (!z11) {
                i13 = (int) ((i13 * f11) + 0.5f);
            }
            int i14 = rect.right;
            if (!z11) {
                i14 = (int) ((i14 * f11) + 0.5f);
            }
            int i15 = z11 ? rect.bottom : (int) ((rect.bottom * f11) + 0.5f);
            if (i12 < 0) {
                i12 = 0;
            }
            int i16 = i12 + 1;
            if (i13 < 0) {
                i13 = 0;
            }
            int i17 = i13 + 1;
            int[] iArr7 = iArr;
            int i18 = this.mSampleWidth;
            if (i14 >= i18) {
                i14 = i18 - 1;
            }
            int i19 = i14 + 1;
            int i21 = this.mSampleHeight;
            if (i15 >= i21) {
                i15 = i21 - 1;
            }
            int i22 = i15 + 1;
            int i23 = -16777216;
            if (i16 < i19 && i17 < i22) {
                if (iArr6 == null) {
                    iHeight = rect.height() * rect.width();
                } else {
                    int[] iArr8 = iArr6[i22];
                    int i24 = iArr8[i19] - iArr8[i12];
                    int[] iArr9 = iArr6[i13];
                    iHeight = (i24 - iArr9[i19]) + iArr9[i12];
                }
                if (iHeight == 0) {
                    i23 = 0;
                } else {
                    int[] iArr10 = iArr3[i22];
                    int i25 = iArr10[i19] - iArr10[i12];
                    int[] iArr11 = iArr3[i13];
                    int i26 = ((((i25 - iArr11[i19]) + iArr11[i12]) / iHeight) << 16) | (-16777216);
                    int[] iArr12 = iArr4[i22];
                    int i27 = iArr12[i19] - iArr12[i12];
                    int[] iArr13 = iArr4[i13];
                    int i28 = i26 | ((((i27 - iArr13[i19]) + iArr13[i12]) / iHeight) << 8);
                    int[] iArr14 = iArr5[i22];
                    int i29 = iArr14[i19] - iArr14[i12];
                    int[] iArr15 = iArr5[i13];
                    i23 = i28 | (((i29 - iArr15[i19]) + iArr15[i12]) / iHeight);
                }
            }
            iArr7[i11] = i23;
            i11++;
            rectArr2 = rectArr;
            z9 = z9;
            iArr = iArr7;
        }
        return iArr;
    }

    public int[][] getAverageRGBColors(Rect[] rectArr) {
        int iHeight;
        Rect[] rectArr2 = rectArr;
        if (!this.mIsInitialized || rectArr2 == null || rectArr2.length == 0) {
            return null;
        }
        char c11 = 2;
        char c12 = 1;
        int i11 = 0;
        int[][] iArr = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, rectArr2.length, 3);
        float f11 = this.mScaleRatio;
        boolean z9 = 1.0f == f11;
        int[][][] iArr2 = this.mIntegralSum;
        int[][] iArr3 = iArr2[0];
        int[][] iArr4 = iArr2[1];
        int[][] iArr5 = iArr2[2];
        int[][] iArr6 = this.mIntegralCount;
        int i12 = 0;
        while (i12 < rectArr2.length) {
            Rect rect = rectArr2[i12];
            int[] iArr7 = iArr[i12];
            char c13 = c11;
            int i13 = rect.left;
            if (!z9) {
                i13 = (int) ((i13 * f11) + 0.5f);
            }
            char c14 = c12;
            int i14 = rect.top;
            if (!z9) {
                i14 = (int) ((i14 * f11) + 0.5f);
            }
            int i15 = i11;
            int i16 = rect.right;
            if (!z9) {
                i16 = (int) ((i16 * f11) + 0.5f);
            }
            int i17 = z9 ? rect.bottom : (int) ((rect.bottom * f11) + 0.5f);
            if (i13 < 0) {
                i13 = i15;
            }
            int i18 = i13 + 1;
            if (i14 < 0) {
                i14 = i15;
            }
            int[][] iArr8 = iArr;
            int i19 = i14 + 1;
            int i21 = i13;
            int i22 = this.mSampleWidth;
            if (i16 >= i22) {
                i16 = i22 - 1;
            }
            int i23 = i16 + 1;
            int i24 = this.mSampleHeight;
            if (i17 >= i24) {
                i17 = i24 - 1;
            }
            int i25 = i17 + 1;
            if (i18 >= i23 || i19 >= i25) {
                iArr7[i15] = i15;
                iArr7[c14] = i15;
                iArr7[c13] = i15;
            } else {
                if (iArr6 == null) {
                    iHeight = rect.height() * rect.width();
                } else {
                    int[] iArr9 = iArr6[i25];
                    int i26 = iArr9[i23] - iArr9[i21];
                    int[] iArr10 = iArr6[i14];
                    iHeight = (i26 - iArr10[i23]) + iArr10[i21];
                }
                if (iHeight == 0) {
                    iArr7[i15] = i15;
                    iArr7[c14] = i15;
                    iArr7[c13] = i15;
                } else {
                    int[] iArr11 = iArr3[i25];
                    int i27 = iArr11[i23] - iArr11[i21];
                    int[] iArr12 = iArr3[i14];
                    iArr7[i15] = ((i27 - iArr12[i23]) + iArr12[i21]) / iHeight;
                    int[] iArr13 = iArr4[i25];
                    int i28 = iArr13[i23] - iArr13[i21];
                    int[] iArr14 = iArr4[i14];
                    iArr7[c14] = ((i28 - iArr14[i23]) + iArr14[i21]) / iHeight;
                    int[] iArr15 = iArr5[i25];
                    int i29 = iArr15[i23] - iArr15[i21];
                    int[] iArr16 = iArr5[i14];
                    iArr7[c13] = ((i29 - iArr16[i23]) + iArr16[i21]) / iHeight;
                }
            }
            i12++;
            rectArr2 = rectArr;
            c11 = c13;
            c12 = c14;
            i11 = i15;
            iArr = iArr8;
        }
        return iArr;
    }

    public long getMemoryUsage() {
        int i11 = this.mSampleHeight;
        int i12 = this.mSampleWidth;
        return (((long) (i11 + 1)) * ((long) (i12 + 1)) * 4) + (((long) (i11 + 1)) * 3 * ((long) (i12 + 1)) * 4);
    }

    public float getOpacityRatio(Rect rect) {
        int iHeight;
        if (this.mIsInitialized && !rect.isEmpty()) {
            float f11 = this.mScaleRatio;
            int i11 = (int) ((rect.left * f11) + 0.5f);
            int i12 = (int) ((rect.top * f11) + 0.5f);
            int i13 = (int) ((rect.right * f11) + 0.5f);
            int i14 = (int) ((rect.bottom * f11) + 0.5f);
            if (i11 < 0) {
                i11 = 0;
            }
            int i15 = i11 + 1;
            if (i12 < 0) {
                i12 = 0;
            }
            int i16 = i12 + 1;
            int i17 = this.mSampleWidth;
            if (i13 >= i17) {
                i13 = i17 - 1;
            }
            int i18 = i13 + 1;
            int i19 = this.mSampleHeight;
            if (i14 >= i19) {
                i14 = i19 - 1;
            }
            int i21 = i14 + 1;
            if (i15 < i18 && i16 < i21) {
                int[][] iArr = this.mIntegralCount;
                if (iArr == null) {
                    iHeight = rect.height() * rect.width();
                } else {
                    int[] iArr2 = iArr[i21];
                    int i22 = iArr2[i18] - iArr2[i11];
                    int[] iArr3 = iArr[i12];
                    iHeight = (i22 - iArr3[i18]) + iArr3[i11];
                }
                int i23 = (i21 - i16) * (i18 - i15);
                if (i23 > 0) {
                    return iHeight / i23;
                }
            }
        }
        return 0.0f;
    }

    public int getOpaquePixelCount(Rect rect) {
        if (this.mIsInitialized && !rect.isEmpty()) {
            float f11 = this.mScaleRatio;
            int i11 = (int) ((rect.left * f11) + 0.5f);
            int i12 = (int) ((rect.top * f11) + 0.5f);
            int i13 = (int) ((rect.right * f11) + 0.5f);
            int i14 = (int) ((rect.bottom * f11) + 0.5f);
            if (i11 < 0) {
                i11 = 0;
            }
            int i15 = i11 + 1;
            if (i12 < 0) {
                i12 = 0;
            }
            int i16 = i12 + 1;
            int i17 = this.mSampleWidth;
            if (i13 >= i17) {
                i13 = i17 - 1;
            }
            int i18 = i13 + 1;
            int i19 = this.mSampleHeight;
            if (i14 >= i19) {
                i14 = i19 - 1;
            }
            int i21 = i14 + 1;
            if (i15 < i18 && i16 < i21) {
                int[][] iArr = this.mIntegralCount;
                if (iArr == null) {
                    return rect.height() * rect.width();
                }
                int[] iArr2 = iArr[i21];
                int i22 = iArr2[i18] - iArr2[i11];
                int[] iArr3 = iArr[i12];
                return (i22 - iArr3[i18]) + iArr3[i11];
            }
        }
        return 0;
    }

    public int getOriginalHeight() {
        return this.mOriginalHeight;
    }

    public int getOriginalWidth() {
        return this.mOriginalWidth;
    }

    public int getSampleHeight() {
        return this.mSampleHeight;
    }

    public int getSampleWidth() {
        return this.mSampleWidth;
    }

    public float getScaleRatio() {
        return this.mScaleRatio;
    }

    public void printStats() {
        long memoryUsage = getMemoryUsage();
        double d11 = memoryUsage / 1048576.0d;
        int i11 = this.mOriginalWidth;
        long j11 = ((long) i11) * ((long) this.mOriginalHeight);
        Log.i(TAG, String.format("Stats: %dx%d->%dx%d (%.1f%% pixels, ratio=%.3f) Memory=%.1fMB (%,d bytes)", Integer.valueOf(i11), Integer.valueOf(this.mOriginalHeight), Integer.valueOf(this.mSampleWidth), Integer.valueOf(this.mSampleHeight), Double.valueOf((j11 > 0 ? (((long) this.mSampleWidth) * ((long) this.mSampleHeight)) / j11 : 1.0d) * 100.0d), Float.valueOf(this.mScaleRatio), Double.valueOf(d11), Long.valueOf(memoryUsage)));
    }

    public boolean save(File file) {
        long jNanoTime = System.nanoTime();
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            try {
                BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(fileOutputStream, SpenSettingSelectionInfo.FIND_TYPE_LINK);
                try {
                    ObjectOutputStream objectOutputStream = new ObjectOutputStream(bufferedOutputStream);
                    try {
                        objectOutputStream.writeInt(this.mOriginalWidth);
                        objectOutputStream.writeInt(this.mOriginalHeight);
                        objectOutputStream.writeInt(this.mSampleWidth);
                        objectOutputStream.writeInt(this.mSampleHeight);
                        objectOutputStream.writeFloat(this.mScaleRatio);
                        objectOutputStream.writeObject(this.mIntegralSum);
                        objectOutputStream.close();
                        bufferedOutputStream.close();
                        fileOutputStream.close();
                        long jNanoTime2 = System.nanoTime() - jNanoTime;
                        long length = file.length();
                        StringBuilder sbM169u = AbstractC0073a.m169u(jNanoTime2, "save: took", " size: ");
                        sbM169u.append(length);
                        Log.i(TAG, sbM169u.toString());
                        return true;
                    } catch (Throwable th2) {
                        try {
                            objectOutputStream.close();
                        } catch (Throwable th3) {
                            th2.addSuppressed(th3);
                        }
                        throw th2;
                    }
                } catch (Throwable th4) {
                    try {
                        bufferedOutputStream.close();
                    } catch (Throwable th5) {
                        th4.addSuppressed(th5);
                    }
                    throw th4;
                }
            } catch (Throwable th6) {
                try {
                    fileOutputStream.close();
                } catch (Throwable th7) {
                    th6.addSuppressed(th7);
                }
                throw th6;
            }
        } catch (IOException e2) {
            Log.e(TAG, "save failed", e2);
            return false;
        }
    }

    public AverageColorExtractor(Drawable drawable) {
        this(drawable, 256);
    }

    public int getAverageColor(Rect rect, int[] iArr) {
        int iHeight;
        if (this.mIsInitialized && !rect.isEmpty()) {
            float f11 = this.mScaleRatio;
            boolean z9 = 1.0f == f11;
            int i11 = rect.left;
            if (!z9) {
                i11 = (int) ((i11 * f11) - 0.5f);
            }
            int i12 = rect.top;
            if (!z9) {
                i12 = (int) ((i12 * f11) - 0.5f);
            }
            int i13 = rect.right;
            if (!z9) {
                i13 = (int) ((i13 * f11) + 0.5f);
            }
            int i14 = z9 ? rect.bottom : (int) ((rect.bottom * f11) + 0.5f);
            if (i11 < 0) {
                i11 = 0;
            }
            int i15 = i11 + 1;
            if (i12 < 0) {
                i12 = 0;
            }
            int i16 = i12 + 1;
            int i17 = this.mSampleWidth;
            if (i13 >= i17) {
                i13 = i17 - 1;
            }
            int i18 = i13 + 1;
            int i19 = this.mSampleHeight;
            if (i14 >= i19) {
                i14 = i19 - 1;
            }
            int i21 = i14 + 1;
            if (i15 < i18 && i16 < i21) {
                int[][][] iArr2 = this.mIntegralSum;
                int[][] iArr3 = iArr2[0];
                int[][] iArr4 = iArr2[1];
                int[][] iArr5 = iArr2[2];
                int[][] iArr6 = this.mIntegralCount;
                int[] iArr7 = iArr3[i21];
                int i22 = iArr7[i18] - iArr7[i11];
                int[] iArr8 = iArr3[i12];
                int i23 = (i22 - iArr8[i18]) + iArr8[i11];
                int[] iArr9 = iArr4[i21];
                int i24 = iArr9[i18] - iArr9[i11];
                int[] iArr10 = iArr4[i12];
                int i25 = (i24 - iArr10[i18]) + iArr10[i11];
                int[] iArr11 = iArr5[i21];
                int i26 = iArr11[i18] - iArr11[i11];
                int[] iArr12 = iArr5[i12];
                int i27 = (i26 - iArr12[i18]) + iArr12[i11];
                if (iArr6 == null) {
                    iHeight = rect.height() * rect.width();
                } else {
                    int[] iArr13 = iArr6[i21];
                    int i28 = iArr13[i18] - iArr13[i11];
                    int[] iArr14 = iArr6[i12];
                    iHeight = (i28 - iArr14[i18]) + iArr14[i11];
                }
                if (iHeight == 0) {
                    return 0;
                }
                int i29 = i23 / iHeight;
                int i31 = i25 / iHeight;
                int i32 = i27 / iHeight;
                if (iArr != null) {
                    iArr[0] = i29;
                    iArr[1] = i31;
                    iArr[2] = i32;
                }
                return (i29 << 16) | (-16777216) | (i31 << 8) | i32;
            }
        }
        return -16777216;
    }

    public AverageColorExtractor(Drawable drawable, int i11) {
        this(getBitmapFromDrawable(drawable, i11), i11, true);
    }

    public AverageColorExtractor(Bitmap bitmap, int i11) {
        this(bitmap, i11, false);
    }

    private AverageColorExtractor(Bitmap bitmap, int i11, boolean z9) {
        Bitmap bitmapCreateScaledBitmap;
        long jNanoTime = System.nanoTime();
        i11 = i11 > 256 ? 256 : i11;
        if (bitmap != null) {
            int width = bitmap.getWidth();
            this.mOriginalWidth = width;
            int height = bitmap.getHeight();
            this.mOriginalHeight = height;
            Log.i(TAG, "validation_complete");
            int i12 = width > height ? width : height;
            if (i12 > 256) {
                float f11 = i11 / i12;
                this.mScaleRatio = f11;
                int i13 = (int) ((width * f11) + 0.5f);
                this.mSampleWidth = i13;
                int i14 = (int) ((height * f11) + 0.5f);
                this.mSampleHeight = i14;
                Log.i(TAG, "scaling_preparation_complete");
                bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, i13, i14, true);
                Log.i(TAG, "bitmap_scaling_complete ".concat(String.format("Bitmap scaled from %dx%d to %dx%d (scale ratio: %.3f)", Integer.valueOf(width), Integer.valueOf(height), Integer.valueOf(i13), Integer.valueOf(i14), Float.valueOf(f11))));
            } else {
                this.mScaleRatio = 1.0f;
                this.mSampleWidth = width;
                this.mSampleHeight = height;
                Log.d(TAG, String.format("Bitmap used as-is: %dx%d", Integer.valueOf(width), Integer.valueOf(height)));
                bitmapCreateScaledBitmap = bitmap;
            }
            int[] iArr = {3, this.mSampleHeight + 1, this.mSampleWidth + 1};
            Class cls = Integer.TYPE;
            this.mIntegralSum = (int[][][]) Array.newInstance((Class<?>) cls, iArr);
            this.mIntegralCount = (int[][]) Array.newInstance((Class<?>) cls, this.mSampleHeight + 1, this.mSampleWidth + 1);
            Log.i(TAG, "integral_array_init_complete");
            this.mIsInitialized = initializeIntegralImages(bitmapCreateScaledBitmap);
            if (z9 || (bitmapCreateScaledBitmap != bitmap && !bitmapCreateScaledBitmap.isRecycled())) {
                bitmapCreateScaledBitmap.recycle();
                Log.d(TAG, "Working bitmap recycled after Integral Image creation");
            }
            Log.i(TAG, "AverageColorExtractor: took" + (System.nanoTime() - jNanoTime) + "ns " + width + "x" + height + " -> " + this.mSampleWidth + "x" + this.mSampleHeight);
            printStats();
            return;
        }
        throw new IllegalArgumentException("Bitmap cannot be null");
    }

    private AverageColorExtractor(int i11, int i12, int i13, int i14, float f11, int[][][] iArr, int[][] iArr2) {
        this.mOriginalWidth = i11;
        this.mOriginalHeight = i12;
        this.mSampleWidth = i13;
        this.mSampleHeight = i14;
        this.mScaleRatio = f11;
        this.mIntegralSum = iArr;
        this.mIntegralCount = iArr2;
        this.mIsInitialized = true;
    }

    private AverageColorExtractor(int i11, int i12, int i13, int i14, float f11, int[][][] iArr) {
        this.mOriginalWidth = i11;
        this.mOriginalHeight = i12;
        this.mSampleWidth = i13;
        this.mSampleHeight = i14;
        this.mScaleRatio = f11;
        this.mIntegralSum = iArr;
        this.mIntegralCount = null;
        this.mIsInitialized = true;
    }
}
