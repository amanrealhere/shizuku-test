package com.samsung.android.lvmmanager.utils;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Environment;
import android.util.Base64;
import com.arcsoft.libarccommon.utils.ArcCommonLog;
import com.google.protobuf.ByteString;
import com.samsung.android.lvmmanager.p065ai.AIDelegate;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.sdk.scs.base.utils.Log;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Locale;
import p257k3.AbstractC6317a;
import p474u9.AbstractC10177l0;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes.dex */
public class Utils {
    private static final Bitmap.CompressFormat COMPRESS_FORMAT = Bitmap.CompressFormat.JPEG;
    public static final int COMPRESS_QUALITY = 100;
    public static final String INPUT_DATA_PROVIDER_PKG_POSTFIX = ".ai.InputDataProvider";
    private static final String TAG = "Utils";
    public static final int TEMP_CPY_COMPRESS_QUALITY = 100;
    public static final String URI_CONTENT_PREFIX = "content://";

    public static String convertBitmapToBase64(Bitmap bitmap) {
        return convertBitmapToBase64(bitmap, 100);
    }

    public static ByteString convertBitmapToByteString(Bitmap bitmap) {
        return convertBitmapToByteString(bitmap, 100);
    }

    public static int[] convertBitmapToIntArray(Bitmap bitmap) {
        int[] iArr = new int[bitmap.getHeight() * bitmap.getWidth()];
        bitmap.getPixels(iArr, 0, bitmap.getWidth(), 0, 0, bitmap.getWidth(), bitmap.getHeight());
        return iArr;
    }

    public static String convertByteStringToBase64(ByteString byteString) {
        return Base64.encodeToString(byteString.m3834B(), 2);
    }

    public static Bitmap decodeBase64(String base64Encoded) {
        return decodeBase64(base64Encoded, 0, 0, false);
    }

    public static byte[] decodeBase64ToArgbByteArray(String base64Encoded) {
        byte[] bArrDecode = Base64.decode(base64Encoded, 0);
        Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length);
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(bitmapDecodeByteArray.getByteCount());
        bitmapDecodeByteArray.copyPixelsToBuffer(byteBufferAllocate);
        byte[] bArrArray = byteBufferAllocate.array();
        safeRecycle(bitmapDecodeByteArray);
        return bArrArray;
    }

    public static byte[] decodeBase64ToByteArray(String base64) {
        return Base64.decode(base64, 0);
    }

    public static byte[] decodeByteStringToByteArray(ByteString byteString) {
        return byteString.m3834B();
    }

    public static Uri getTemporaryFileUri(Context context, Bitmap bitmap, int targetWidth, int targetHeight, boolean needResize, String fileName) {
        if (bitmap.isRecycled()) {
            LogFilter.m8461w(TAG, "@getTemporaryFileUri bitmap is recycled");
            return null;
        }
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(new File(context.getFilesDir(), fileName));
            try {
                if (needResize) {
                    Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, targetWidth, targetHeight, true);
                    bitmapCreateScaledBitmap.compress(Bitmap.CompressFormat.JPEG, 100, fileOutputStream);
                    if (bitmap != bitmapCreateScaledBitmap) {
                        bitmapCreateScaledBitmap.recycle();
                    }
                } else {
                    bitmap.compress(Bitmap.CompressFormat.JPEG, 100, fileOutputStream);
                }
                fileOutputStream.flush();
                fileOutputStream.close();
                return Uri.parse(URI_CONTENT_PREFIX + context.getPackageName() + ".ai.InputDataProvider/" + fileName);
            } catch (Throwable th2) {
                try {
                    fileOutputStream.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
                throw th2;
            }
        } catch (FileNotFoundException e2) {
            throw new RuntimeException(e2);
        } catch (IOException e11) {
            throw new RuntimeException(e11);
        }
    }

    public static void imgSave(Bitmap bitmap, String fileName) {
        File file = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES), "peTest");
        if (!file.exists() && !file.mkdirs()) {
            LogFilter.m8459e(TAG, "@imgSave, failed to make testDir");
            return;
        }
        File file2 = new File(file, AbstractC10177l0.m19441g(fileName, ".jpg"));
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file2);
            try {
                bitmap.compress(Bitmap.CompressFormat.JPEG, 100, fileOutputStream);
                LogFilter.m8458d(TAG, "@imgSave, file save compelete, " + file2.getPath());
                fileOutputStream.close();
            } catch (Throwable th2) {
                try {
                    fileOutputStream.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
                throw th2;
            }
        } catch (FileNotFoundException e2) {
            throw new RuntimeException(e2);
        } catch (IOException e11) {
            throw new RuntimeException(e11);
        }
    }

    public static void printSize(String tag, String caller, String bitmapName, Bitmap bitmap, ByteString byteString, int compressRatio) {
        Locale locale = Locale.US;
        int height = bitmap.getHeight() * bitmap.getWidth();
        int width = bitmap.getWidth();
        int height2 = bitmap.getHeight();
        int size = byteString.size();
        StringBuilder sbM17555p = AbstractC8471a.m17555p(Log.TAG_SEPARATOR, caller, ArcCommonLog.TAG_COMMA, bitmapName, " bitmap size: ");
        AbstractC6317a.m14178v(sbM17555p, height, " bytes, ", width, " x ");
        AbstractC6317a.m14178v(sbM17555p, height2, ", transfer size: ", size, " bytes, jpeg compress ratio: ");
        sbM17555p.append(compressRatio);
        LogFilter.m8460i(tag, sbM17555p.toString());
    }

    public static void safeRecycle(Bitmap recyclingTarget, Bitmap original) {
        if (recyclingTarget == null) {
            LogFilter.m8460i(TAG, "@safeRecycle, recyclingTarget is null");
            return;
        }
        if (original == null) {
            LogFilter.m8460i(TAG, "@safeRecycle, original bitmap is null");
            return;
        }
        if (recyclingTarget == original) {
            LogFilter.m8460i(TAG, "@safeRecycle, recyclingTarget equals original");
        } else if (recyclingTarget.isRecycled()) {
            LogFilter.m8460i(TAG, "@safeRecycle, recyclingTarget is already recycled");
        } else {
            LogFilter.m8460i(TAG, "@safeRecycle, try to recycle recyclingTarget");
            recyclingTarget.recycle();
        }
    }

    public static void sendErrorCallback(String tag, AIDelegate.Callback callback, AIDelegate.ERROR_TYPE errorType, String errorMessage, String errorCode) {
        LogFilter.m8459e(tag, "@sendErrorCallback, " + errorMessage + ". " + errorCode);
        callback.onResponse(AIDelegate.Callback.RESULT_CODE.ERROR, AIDelegate.ResponseResult.makeError(errorType, errorMessage, errorCode));
    }

    public static Bitmap setZeroOutsideRect(Bitmap input, Rect innerRect) {
        LogFilter.m8460i(TAG, "@setZeroOutsideRect, " + input.getConfig());
        Locale locale = Locale.US;
        int i11 = innerRect.left;
        int i12 = innerRect.top;
        int i13 = innerRect.right;
        int i14 = innerRect.bottom;
        int width = input.getWidth();
        int height = input.getHeight();
        StringBuilder sbM8502s = AbstractC2834b.m8502s("@setZeroOutsideRect, rect ", " ", " ", i11, i12);
        AbstractC6317a.m14178v(sbM8502s, i13, " ", i14, ", bitmap ");
        sbM8502s.append(width);
        sbM8502s.append(" ");
        sbM8502s.append(height);
        LogFilter.m8460i(TAG, sbM8502s.toString());
        if (input.getConfig() == Bitmap.Config.ALPHA_8) {
            return setZeroOutsideRectAlpha8(input, innerRect);
        }
        if (input.getConfig() == Bitmap.Config.ARGB_8888) {
            return setZeroOutsideRectARGB8888(input, innerRect);
        }
        LogFilter.m8460i(TAG, "@setZeroOutsideRect, not supported input type " + input.getConfig());
        return input;
    }

    private static Bitmap setZeroOutsideRectARGB8888(Bitmap argb8888, Rect innerRect) {
        Bitmap bitmapCopy = argb8888.copy(argb8888.getConfig(), true);
        int width = bitmapCopy.getWidth();
        int height = bitmapCopy.getHeight();
        int[] iArr = new int[width * height];
        bitmapCopy.getPixels(iArr, 0, width, 0, 0, width, height);
        for (int i11 = 0; i11 < height; i11++) {
            for (int i12 = 0; i12 < width; i12++) {
                if (!innerRect.contains(i12, i11)) {
                    iArr[(i11 * width) + i12] = -16777216;
                }
            }
        }
        bitmapCopy.setPixels(iArr, 0, width, 0, 0, width, height);
        return bitmapCopy;
    }

    private static Bitmap setZeroOutsideRectAlpha8(Bitmap alpha8, Rect innerRect) {
        Bitmap bitmapCopy = alpha8.copy(alpha8.getConfig(), true);
        int width = bitmapCopy.getWidth();
        int height = bitmapCopy.getHeight();
        int[] iArr = new int[width * height];
        bitmapCopy.getPixels(iArr, 0, width, 0, 0, width, height);
        for (int i11 = 0; i11 < height; i11++) {
            for (int i12 = 0; i12 < width; i12++) {
                if (!innerRect.contains(i12, i11)) {
                    iArr[(i11 * width) + i12] = 0;
                }
            }
        }
        bitmapCopy.setPixels(iArr, 0, width, 0, 0, width, height);
        return bitmapCopy;
    }

    public static void txtSave(String content, String fileName) {
        File file = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES), "peTest");
        if (!file.exists() && !file.mkdirs()) {
            LogFilter.m8459e(TAG, "@imgSave, failed to make testDir");
            return;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(1500, 300, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Paint paint = new Paint();
        paint.setColor(-65536);
        paint.setTextSize(15.0f);
        canvas.drawText(content, 50.0f, 50.0f, paint);
        File file2 = new File(file, AbstractC10177l0.m19441g(fileName, ".jpg"));
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file2);
            try {
                bitmapCreateBitmap.compress(Bitmap.CompressFormat.JPEG, 100, fileOutputStream);
                LogFilter.m8458d(TAG, "@imgSave, file save compelete, " + file2.getPath());
                fileOutputStream.close();
            } catch (Throwable th2) {
                try {
                    fileOutputStream.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
                throw th2;
            }
        } catch (FileNotFoundException e2) {
            throw new RuntimeException(e2);
        } catch (IOException e11) {
            throw new RuntimeException(e11);
        }
    }

    public static String convertBitmapToBase64(Bitmap bitmap, int quality) {
        return convertBitmapToBase64(bitmap, bitmap.getWidth(), bitmap.getHeight(), false, quality);
    }

    public static ByteString convertBitmapToByteString(Bitmap bitmap, int quality) {
        LogFilter.m8460i(TAG, "@convertBitmapToByteString, quality : " + quality);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        bitmap.compress(COMPRESS_FORMAT, quality, byteArrayOutputStream);
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        if (byteArray == null) {
            LogFilter.m8459e(TAG, "@convertBitmapToByteString, bytes is null");
            return null;
        }
        LogFilter.m8460i(TAG, "@convertBitmapToByteString, bytes.length : " + byteArray.length);
        return ByteString.m3832l(0, byteArray.length, byteArray);
    }

    public static Bitmap decodeBase64(String base64Encoded, int targetWidth, int targetHeight, boolean needResize) {
        if (needResize) {
            byte[] bArrDecode = Base64.decode(base64Encoded, 0);
            return Bitmap.createScaledBitmap(BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length), targetWidth, targetHeight, true);
        }
        byte[] bArrDecode2 = Base64.decode(base64Encoded, 0);
        return BitmapFactory.decodeByteArray(bArrDecode2, 0, bArrDecode2.length);
    }

    public static String convertBitmapToBase64(Bitmap bitmap, int targetWidth, int targetHeight, boolean needResize, int quality) {
        Bitmap bitmapCreateScaledBitmap;
        LogFilter.m8460i(TAG, "@convertBitmapToBase64, quality : " + quality);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        if (needResize) {
            bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, targetWidth, targetHeight, true);
            bitmapCreateScaledBitmap.compress(Bitmap.CompressFormat.JPEG, quality, byteArrayOutputStream);
        } else {
            bitmap.compress(Bitmap.CompressFormat.JPEG, quality, byteArrayOutputStream);
            bitmapCreateScaledBitmap = null;
        }
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        if (byteArray != null) {
            LogFilter.m8460i(TAG, "@convertBitmapToBase64, bytes.length : " + byteArray.length);
        }
        if (needResize && bitmapCreateScaledBitmap != null && bitmapCreateScaledBitmap != bitmap && !bitmapCreateScaledBitmap.isRecycled()) {
            bitmapCreateScaledBitmap.recycle();
        }
        return Base64.encodeToString(byteArray, 2);
    }

    public static void safeRecycle(Bitmap recyclingTarget) {
        if (recyclingTarget == null) {
            LogFilter.m8460i(TAG, "@safeRecycle, recyclingTarget is null");
        } else if (recyclingTarget.isRecycled()) {
            LogFilter.m8460i(TAG, "@safeRecycle, recyclingTarget is already recycled");
        } else {
            LogFilter.m8460i(TAG, "@safeRecycle, try to recycle recyclingTarget");
            recyclingTarget.recycle();
        }
    }
}
