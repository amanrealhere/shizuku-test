package com.samsung.android.sdk.pen.ocr;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.util.Size;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.UUID;
import p257k3.AbstractC6317a;

/* JADX INFO: loaded from: classes2.dex */
public class SpenMoireDetector {
    private static final int MOIRE_DETECTOR_MAX_HEIGHT = 5000;
    private static final int MOIRE_DETECTOR_MAX_WIDTH = 5000;
    private static final int MOIRE_DETECTOR_MIN_HEIGHT = 384;
    private static final int MOIRE_DETECTOR_MIN_WIDTH = 512;
    private static final String TAG = "SpenMoireDetector";
    private Context mContext;
    private long mNativeHandle = 0;

    public SpenMoireDetector(Context context, SpenIOcrEngine spenIOcrEngine) {
        this.mContext = null;
        loadMoireLibrary(context);
        this.mContext = context;
        long jCurrentThreadTimeMillis = SystemClock.currentThreadTimeMillis();
        initMoireEngineWithCacheFilePath(spenIOcrEngine);
        Log.i(TAG, String.format("[Moire Detection] [mNativeHandle : %s], Init : %dms", Long.toHexString(this.mNativeHandle), Long.valueOf(SystemClock.currentThreadTimeMillis() - jCurrentThreadTimeMillis)));
    }

    /* JADX WARN: Code duplicated, block: B:38:0x008b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public static void copyAssetFile(Context context, String str, String str2) {
        File file = new File(getDirectoryPath(str) + "/" + str2);
        if (file.exists()) {
            Log.i(TAG, "Old TF-Model is deleted? " + file.delete());
        }
        try {
            InputStream inputStreamOpen = context.getAssets().open(str2);
            try {
                byte[] bArr = new byte[inputStreamOpen.available()];
                FileOutputStream fileOutputStream = new FileOutputStream(new File(str + "/" + str2));
                while (true) {
                    try {
                        int i11 = inputStreamOpen.read(bArr);
                        if (i11 == -1) {
                            fileOutputStream.close();
                            Log.e(TAG, "New TF-Model is installed.");
                            inputStreamOpen.close();
                            return;
                        }
                        fileOutputStream.write(bArr, 0, i11);
                    } catch (Throwable th2) {
                        try {
                            fileOutputStream.close();
                        } catch (Throwable th3) {
                            th2.addSuppressed(th3);
                        }
                        throw th2;
                    }
                    if (inputStreamOpen != null) {
                        try {
                            inputStreamOpen.close();
                        } catch (Throwable th4) {
                            th.addSuppressed(th4);
                        }
                    }
                    throw th;
                }
            } catch (Throwable th5) {
                if (inputStreamOpen != null) {
                    inputStreamOpen.close();
                }
                throw th5;
            }
        } catch (IOException e2) {
            e2.printStackTrace();
        }
    }

    public static native void deinitMoireEngine(long j11);

    public static String getDirectoryPath(String str) {
        String strSubstring = str.substring(0, str.lastIndexOf("/") + 1);
        return strSubstring.substring(strSubstring.length() - 1, strSubstring.length()).equals("/") ? AbstractC6317a.m14162f(1, 0, strSubstring) : strSubstring;
    }

    private boolean hasMoire(Bitmap bitmap) {
        int width;
        int height;
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(bitmap.getByteCount());
        bitmap.copyPixelsToBuffer(byteBufferAllocate);
        byte[] bArrArray = byteBufferAllocate.array();
        long jCurrentThreadTimeMillis = SystemClock.currentThreadTimeMillis();
        boolean z9 = 1 == processMoireDetection(this.mNativeHandle, bArrArray, bitmap.getWidth(), bitmap.getHeight());
        long jCurrentThreadTimeMillis2 = SystemClock.currentThreadTimeMillis();
        Size imageResolution = getImageResolution(bitmap);
        if (imageResolution != null) {
            width = imageResolution.getWidth();
            height = imageResolution.getHeight();
        } else {
            width = -1;
            height = -1;
        }
        Log.i(TAG, String.format("[Moire Detection] Resolution : %d x %d", Integer.valueOf(width), Integer.valueOf(height)));
        Log.i(TAG, "[Moire Detection] Result     : ".concat(z9 ? "Positive (Moire)" : "Negative"));
        Log.i(TAG, String.format("[Moire Detection] Processing : %dms", Long.valueOf(jCurrentThreadTimeMillis2 - jCurrentThreadTimeMillis)));
        return z9;
    }

    public static native long initMoireEngine(String str);

    private synchronized void initMoireEngineWithCacheFilePath(SpenIOcrEngine spenIOcrEngine) {
        String cachedDBFilePath = spenIOcrEngine.getCachedDBFilePath(this.mContext, "moire_".concat(String.valueOf(UUID.randomUUID().toString().replace("-", ""))), SpenOcrDataProviderContract.ASSETS_MODEL_MOIRE_DETECTOR, SpenDBType.MoireDetector);
        if (TextUtils.isEmpty(cachedDBFilePath)) {
            Log.e(TAG, "Moire DB path is not valid!");
        } else {
            this.mNativeHandle = initMoireEngine(cachedDBFilePath);
            spenIOcrEngine.releaseCachedDBFilePath(this.mContext, cachedDBFilePath);
        }
    }

    private void loadMoireLibrary(Context context) {
        SpenLibraryLoader.LibType libType = SpenLibraryLoader.LibType.Moire;
        if (SpenLibraryLoader.loadRemoteLibrary(context, libType)) {
            Log.i(TAG, "loadMoireLibrary : Complete to load remote library!");
            return;
        }
        Log.i(TAG, "loadMoireLibrary : Cannot load remote library, so load local or system library");
        try {
            System.loadLibrary(SpenLibraryLoader.getMainLibName(libType));
        } catch (UnsatisfiedLinkError e2) {
            Log.e(TAG, "loadMoireLibrary : Moire is not supported: " + e2.getLocalizedMessage());
        }
    }

    public static native int processMoireDetection(long j11, byte[] bArr, int i11, int i12);

    public void close() {
        if (this.mNativeHandle == 0) {
            return;
        }
        long jCurrentThreadTimeMillis = SystemClock.currentThreadTimeMillis();
        deinitMoireEngine(this.mNativeHandle);
        long jCurrentThreadTimeMillis2 = SystemClock.currentThreadTimeMillis();
        this.mNativeHandle = 0L;
        Log.i(TAG, String.format("[Moire Detection] Release : %dms", Long.valueOf(jCurrentThreadTimeMillis2 - jCurrentThreadTimeMillis)));
    }

    public boolean detectMoire(Bitmap bitmap) {
        int i11;
        int i12;
        int i13 = 0;
        if (this.mNativeHandle == 0 || bitmap == null) {
            Log.e(TAG, "[Moire Detection] detectMoire(Bitmap bitmap) Failed! (mNativeHandle == 0 || bitmap == null)");
            return false;
        }
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        Log.d(TAG, String.format("[Moire Detection] detectMoire (w[%d] x h[%d])", Integer.valueOf(width), Integer.valueOf(height)));
        if (width < 512 || height < MOIRE_DETECTOR_MIN_HEIGHT) {
            Log.w(TAG, String.format("[Moire Detection] detectMoire(Bitmap bitmap) Skipped! (w[%d] x h[%d] is shorter than the min size.)", Integer.valueOf(width), Integer.valueOf(height)));
            return false;
        }
        if (width > 5000) {
            i12 = (width - 5000) / 2;
            i11 = 5000;
        } else {
            i11 = width;
            i12 = 0;
        }
        if (height > 5000) {
            i13 = (height - 5000) / 2;
            height = 5000;
        }
        if (i12 == 0 && i13 == 0) {
            Log.i(TAG, String.format("[Moire Detection] detectMoire (mNativeHandle : [%x])", Long.valueOf(this.mNativeHandle)));
            return hasMoire(bitmap);
        }
        Log.i(TAG, String.format("[Moire Detection] detectMoire with cropped bitmap (mNativeHandle : [%x])", Long.valueOf(this.mNativeHandle)));
        long jCurrentThreadTimeMillis = SystemClock.currentThreadTimeMillis();
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap, i12, i13, i11, height);
        Log.d(TAG, String.format("[Moire Detection] Crop time (Bitmap.createBitmap()) %dms", Long.valueOf(SystemClock.currentThreadTimeMillis() - jCurrentThreadTimeMillis)));
        boolean zHasMoire = hasMoire(bitmapCreateBitmap);
        bitmapCreateBitmap.recycle();
        return zHasMoire;
    }

    public void finalize() throws Throwable {
        super.finalize();
        close();
    }

    public Size getImageResolution(Bitmap bitmap) {
        if (bitmap != null) {
            return new Size(bitmap.getWidth(), bitmap.getHeight());
        }
        return null;
    }
}
