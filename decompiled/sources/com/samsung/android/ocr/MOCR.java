package com.samsung.android.ocr;

import android.graphics.Bitmap;
import com.samsung.android.app.sdk.deepsky.contract.search.Contract;
import com.samsung.android.ocr.stride.Stride;
import java.util.Collections;
import java.util.Map;
import java.util.stream.Stream;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public abstract class MOCR {
    private static final String TAG = "MOCR";
    public static final String aarVersion = "1.8.2";
    private static MOCRConstants.MOCREngineType engineType;
    private static volatile MOCR mMOCR;
    protected boolean initialized = false;

    static {
        engineType = MOCRConstants.MOCREngineType.None;
        MOCRLog.m8466i("MOCR", "AAR(1.8.2)");
        try {
            System.loadLibrary("Stride.camera.samsung");
            engineType = MOCRConstants.MOCREngineType.Stride;
        } catch (UnsatisfiedLinkError e2) {
            MOCRLog.m8465e(TAG, "Unable to load STRIDE library. Either device model not supported or no permission to read system lib.");
            engineType = MOCRConstants.MOCREngineType.None;
            e2.printStackTrace();
        }
    }

    public static MOCRResult.Page decode(String str, int i11, int i12) throws JSONException {
        return MOCRCodecUtils.decode(str, i11, i12);
    }

    public static JSONObject decodeJson(String str) throws JSONException {
        return MOCRCodecUtils.decodeJson(str);
    }

    public static String encode(String[] strArr, MOCRResult.Page page, int i11, int i12) {
        return MOCRCodecUtils.encode(strArr, page, i11, i12);
    }

    public static MOCR getInstance() {
        if (mMOCR == null) {
            synchronized (MOCR.class) {
                try {
                    if (mMOCR == null && engineType == MOCRConstants.MOCREngineType.Stride) {
                        mMOCR = Stride.getInstance();
                        MOCRLog.m8466i(TAG, "Selected STRIDE engine lib version: " + mMOCR.getVersion() + " , aar version: 1.8.2");
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return mMOCR;
    }

    public static boolean isFeatureSupported(String str, int i11, int i12, int i13) {
        String version = mMOCR.getVersion();
        int[] array = Stream.of((Object[]) version.split("\\.")).mapToInt(new C2833a()).toArray();
        int i14 = array[0];
        if (i14 >= i11) {
            if (i14 > i11) {
                return true;
            }
            int i15 = array[1];
            if (i15 >= i12 && (i15 > i12 || array[2] >= i13)) {
                return true;
            }
        }
        MOCRLog.m8465e(TAG, str + " unavailable for engine version " + version + ". Please update binary.");
        return false;
    }

    public static boolean isOCRSupport() {
        if (engineType == MOCRConstants.MOCREngineType.None) {
            MOCRLog.m8466i(TAG, "OCR Unsupported");
            return false;
        }
        MOCRLog.m8466i(TAG, "OCR Supported : " + engineType + " AAR version: 1.8.2");
        return true;
    }

    public void cancel() {
        String str = TAG;
        MOCRLog.m8466i(str, Contract.COMMAND_ID_CANCEL);
        if (!this.initialized) {
            MOCRLog.m8466i(str, "cancel :: engine was not initialized");
        } else if (isFeatureSupported(Contract.COMMAND_ID_CANCEL, 1, 19, 9)) {
            mMOCR.requestCancel();
        } else {
            MOCRLog.m8465e(str, "Cancel API unavailable; doing nothing. Please upgrade engine version");
        }
    }

    public abstract int cvtToLang(int i11);

    public abstract void deinit();

    public synchronized void deinitialize() {
        try {
            String str = TAG;
            MOCRLog.m8466i(str, "deinitialize : E");
            if (this.initialized) {
                long jNanoTime = System.nanoTime();
                mMOCR.deinit();
                this.initialized = false;
                MOCRLog.m8466i(str, "deinitialize : X " + ((System.nanoTime() - jNanoTime) / 1000000) + "ms");
            } else {
                MOCRLog.m8466i(str, "deinitialize : X :: engine was not initialized");
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public abstract int detect(byte[] bArr, int i11, int i12, MOCRConstants.MOCRPxlFmt mOCRPxlFmt, MOCRResult.Page page);

    public synchronized int detectOrientation(Bitmap bitmap) {
        int value;
        try {
            String str = TAG;
            MOCRLog.m8466i(str, "process : E" + engineType.toString());
            MOCRLog.m8466i(str, "Image Wd/Ht = " + bitmap.getWidth() + " / " + bitmap.getHeight());
            long jNanoTime = System.nanoTime();
            value = MOCRConstants.MOCRStatus.MOCRModelNotInitError.getValue();
            if (this.initialized) {
                MOCRImage mOCRImageFromBitmap = MOCRImage.fromBitmap(bitmap);
                value = mOCRImageFromBitmap == null ? MOCRConstants.MOCRStatus.MOCRUnsupportedFormat.getValue() : mMOCR.detectOrientation_ARGB(mOCRImageFromBitmap);
            }
            MOCRLog.m8466i(str, "process : X(" + value + ") " + ((System.nanoTime() - jNanoTime) / 1000000) + "ms");
        } catch (Throwable th2) {
            throw th2;
        }
        return value;
    }

    public abstract int detectOrientation_ARGB(MOCRImage mOCRImage);

    public abstract boolean detectText(byte[] bArr, int i11, int i12, MOCRConstants.MOCRPxlFmt mOCRPxlFmt);

    public abstract boolean detectText_ARGB(MOCRImage mOCRImage);

    public synchronized boolean detectText_ARGB_bmp(Bitmap bitmap) {
        boolean zDetectText_ARGB;
        MOCRImage mOCRImageFromBitmap;
        try {
            String str = TAG;
            MOCRLog.m8466i(str, "detectText : E" + engineType.toString());
            MOCRLog.m8466i(str, "Image Wd/Ht = " + bitmap.getWidth() + " / " + bitmap.getHeight());
            long jNanoTime = System.nanoTime();
            zDetectText_ARGB = (!this.initialized || (mOCRImageFromBitmap = MOCRImage.fromBitmap(bitmap)) == null) ? false : mMOCR.detectText_ARGB(mOCRImageFromBitmap);
            MOCRLog.m8466i(str, "detectText : X(" + zDetectText_ARGB + ") " + ((System.nanoTime() - jNanoTime) / 1000000) + "ms");
        } catch (Throwable th2) {
            throw th2;
        }
        return zDetectText_ARGB;
    }

    public synchronized boolean detectText_byteArr(byte[] bArr, int i11, int i12, MOCRConstants.MOCRPxlFmt mOCRPxlFmt) {
        boolean zDetectText;
        try {
            String str = TAG;
            MOCRLog.m8466i(str, "detectText : E" + engineType.toString());
            MOCRLog.m8466i(str, "Image Wd/Ht = " + i11 + " / " + i12);
            long jNanoTime = System.nanoTime();
            zDetectText = this.initialized ? mMOCR.detectText(bArr, i11, i12, mOCRPxlFmt) : false;
            MOCRLog.m8466i(str, "detectText : X(" + zDetectText + ") " + ((System.nanoTime() - jNanoTime) / 1000000) + "ms");
        } catch (Throwable th2) {
            throw th2;
        }
        return zDetectText;
    }

    public abstract int detect_ARGB(MOCRImage mOCRImage, MOCRResult.Page page);

    public int detect_ARGB_bmp(Bitmap bitmap, MOCRResult.Page page) {
        String str = TAG;
        MOCRLog.m8466i(str, "detect : E" + engineType.toString());
        long jNanoTime = System.nanoTime();
        int value = MOCRConstants.MOCRStatus.MOCRModelNotInitError.getValue();
        synchronized (MOCR.class) {
            try {
                if (this.initialized) {
                    MOCRImage mOCRImageFromBitmap = MOCRImage.fromBitmap(bitmap);
                    value = mOCRImageFromBitmap == null ? MOCRConstants.MOCRStatus.MOCRUnsupportedFormat.getValue() : mMOCR.detect_ARGB(mOCRImageFromBitmap, page);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        MOCRLog.m8466i(str, "detect : X(" + value + ") " + ((System.nanoTime() - jNanoTime) / 1000000) + "ms");
        return value;
    }

    public int detect_byteArr(byte[] bArr, int i11, int i12, MOCRConstants.MOCRPxlFmt mOCRPxlFmt, MOCRResult.Page page) {
        String str = TAG;
        MOCRLog.m8466i(str, "detect : E" + engineType.toString());
        long jNanoTime = System.nanoTime();
        int value = MOCRConstants.MOCRStatus.MOCRModelNotInitError.getValue();
        synchronized (MOCR.class) {
            try {
                if (this.initialized) {
                    value = mMOCR.detect(bArr, i11, i12, mOCRPxlFmt, page);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        MOCRLog.m8466i(str, "detect : X(" + value + ") " + ((System.nanoTime() - jNanoTime) / 1000000) + "ms");
        return value;
    }

    public abstract String getBuildType();

    public int getMOCREngineType() {
        return engineType.getValue();
    }

    public abstract String getVersion();

    public abstract int init(String str, int i11);

    public abstract int init(String str, int i11, boolean z9);

    public synchronized int initialize(int i11) {
        int iInit;
        try {
            String str = TAG;
            MOCRLog.m8466i(str, "initialize : E");
            long jNanoTime = System.nanoTime();
            if (this.initialized) {
                MOCRLog.m8466i(str, "Engine already initialized!!");
                iInit = MOCRConstants.MOCRStatus.MOCRActiveEngineError.getValue();
            } else {
                iInit = mMOCR.init(null, cvtToLang(i11));
                if (iInit == MOCRConstants.MOCRStatus.MOCRSuccess.getValue()) {
                    this.initialized = true;
                }
            }
            MOCRLog.m8466i(str, "initialize : X(" + iInit + ") " + ((System.nanoTime() - jNanoTime) / 1000000) + "ms");
        } catch (Throwable th2) {
            throw th2;
        }
        return iInit;
    }

    public synchronized int process(byte[] bArr, int i11, int i12, MOCRConstants.MOCRPxlFmt mOCRPxlFmt, MOCRResult.Page page) {
        int value;
        try {
            String str = TAG;
            MOCRLog.m8466i(str, "process : E" + engineType.toString());
            MOCRLog.m8466i(str, "Image Wd/Ht = " + i11 + " / " + i12);
            long jNanoTime = System.nanoTime();
            value = MOCRConstants.MOCRStatus.MOCRModelNotInitError.getValue();
            if (this.initialized) {
                value = mMOCR.run(bArr, i11, i12, mOCRPxlFmt, page);
            }
            MOCRLog.m8466i(str, "process : X(" + value + ") " + ((System.nanoTime() - jNanoTime) / 1000000) + "ms");
        } catch (Throwable th2) {
            throw th2;
        }
        return value;
    }

    public synchronized int process_ARGB_bmp(Bitmap bitmap, MOCRResult.Page page) {
        return process_ARGB_bmp(bitmap, page, Collections.EMPTY_MAP);
    }

    public abstract void requestCancel();

    public abstract int run(byte[] bArr, int i11, int i12, MOCRConstants.MOCRPxlFmt mOCRPxlFmt, MOCRResult.Page page);

    public abstract int run_ARGB(MOCRImage mOCRImage, MOCRResult.Page page);

    public abstract int run_ARGB(MOCRImage mOCRImage, MOCRResult.Page page, Map<String, Object> map);

    public abstract void set_options(MOCROptions mOCROptions);

    public synchronized int process_ARGB_bmp(Bitmap bitmap, MOCRResult.Page page, Map<String, Object> map) {
        int value;
        try {
            String str = TAG;
            MOCRLog.m8466i(str, "process : E" + engineType.toString());
            MOCRLog.m8466i(str, "Image Wd/Ht = " + bitmap.getWidth() + " / " + bitmap.getHeight());
            long jNanoTime = System.nanoTime();
            value = MOCRConstants.MOCRStatus.MOCRModelNotInitError.getValue();
            if (this.initialized) {
                MOCRImage mOCRImageFromBitmap = MOCRImage.fromBitmap(bitmap);
                if (mOCRImageFromBitmap == null) {
                    value = MOCRConstants.MOCRStatus.MOCRUnsupportedFormat.getValue();
                } else if (map == null || map.isEmpty()) {
                    value = mMOCR.run_ARGB(mOCRImageFromBitmap, page);
                } else if (isFeatureSupported("RecognizeWithOptions", 1, 20, 1)) {
                    value = mMOCR.run_ARGB(mOCRImageFromBitmap, page, map);
                } else {
                    MOCRLog.m8465e(str, "RecognizeWithOptions unavailable; ignoring options");
                    value = mMOCR.run_ARGB(mOCRImageFromBitmap, page);
                }
            }
            MOCRLog.m8466i(str, "process : X(" + value + ") " + ((System.nanoTime() - jNanoTime) / 1000000) + "ms");
        } catch (Throwable th2) {
            throw th2;
        }
        return value;
    }

    public static MOCR getInstance(MOCRConstants.MOCREngineType mOCREngineType) {
        engineType = mOCREngineType;
        if (mOCREngineType == MOCRConstants.MOCREngineType.Stride) {
            try {
                System.loadLibrary("Stride.camera.samsung");
            } catch (UnsatisfiedLinkError e2) {
                engineType = MOCRConstants.MOCREngineType.None;
                e2.printStackTrace();
            }
            mMOCR = Stride.getInstance();
            MOCRLog.m8466i(TAG, "Selected STRIDE engine lib version: " + mMOCR.getVersion() + " , aar version: 1.8.2");
        }
        return mMOCR;
    }

    public synchronized int initialize(String str, int i11) {
        int iInit;
        try {
            String str2 = TAG;
            MOCRLog.m8466i(str2, "initialize with modelPath(" + str + ") : E");
            long jNanoTime = System.nanoTime();
            if (this.initialized) {
                MOCRLog.m8466i(str2, "Engine already initialized!!");
                iInit = MOCRConstants.MOCRStatus.MOCRActiveEngineError.getValue();
            } else {
                iInit = mMOCR.init(str, cvtToLang(i11));
                if (iInit == MOCRConstants.MOCRStatus.MOCRSuccess.getValue()) {
                    this.initialized = true;
                }
            }
            MOCRLog.m8466i(str2, "initialize with modelPath : X " + ((System.nanoTime() - jNanoTime) / 1000000) + "ms");
        } catch (Throwable th2) {
            throw th2;
        }
        return iInit;
    }

    public static MOCR getInstance(MOCROptions mOCROptions) {
        getInstance();
        if (mOCROptions.isForceLang() && !isFeatureSupported("ForceLang_MOCROption", 1, 4, 0)) {
            MOCRLog.m8465e(TAG, "ForceLang Option unavailable for current engine version");
            return mMOCR;
        }
        if (mOCROptions.getLanguageMode() != MOCRConstants.MOCRLanguageMode.Auto.getValue() && !isFeatureSupported("LanguageMode_MOCROption", 1, 6, 9)) {
            MOCRLog.m8465e(TAG, "LanguageMode Option unavailable for current engine version");
            return mMOCR;
        }
        if (mOCROptions.getImageType() != MOCRConstants.MOCRImageType.Generic.getValue() && !isFeatureSupported("ImageType_MOCROption", 1, 6, 9)) {
            MOCRLog.m8465e(TAG, "ImageType Option unavailable for current engine version");
            return mMOCR;
        }
        mMOCR.set_options(mOCROptions);
        return mMOCR;
    }

    public synchronized int initialize() {
        int iInit;
        try {
            String str = TAG;
            MOCRLog.m8466i(str, "initialize without lang : E");
            long jNanoTime = System.nanoTime();
            if (this.initialized) {
                MOCRLog.m8466i(str, "Engine already initialized!!");
                iInit = MOCRConstants.MOCRStatus.MOCRActiveEngineError.getValue();
            } else {
                iInit = mMOCR.init(null, -1);
                if (iInit == MOCRConstants.MOCRStatus.MOCRSuccess.getValue()) {
                    this.initialized = true;
                }
            }
            MOCRLog.m8466i(str, "initialize without lang : X(" + iInit + ") " + ((System.nanoTime() - jNanoTime) / 1000000) + "ms");
        } catch (Throwable th2) {
            throw th2;
        }
        return iInit;
    }

    public synchronized int initialize(boolean z9) {
        int iInit;
        String str = TAG;
        MOCRLog.m8466i(str, "initialize without lang with keepOpen(" + z9 + ") : E");
        if (!z9) {
            return initialize();
        }
        if (!isFeatureSupported("Init_keepOpen", 1, 17, 3)) {
            MOCRLog.m8465e(str, "Init_keepOpen option unavailable; falling back to old API");
            return initialize();
        }
        long jNanoTime = System.nanoTime();
        if (this.initialized) {
            MOCRLog.m8466i(str, "Engine already initialized!!");
            iInit = MOCRConstants.MOCRStatus.MOCRActiveEngineError.getValue();
        } else {
            iInit = mMOCR.init(null, -1, z9);
            if (iInit == MOCRConstants.MOCRStatus.MOCRSuccess.getValue()) {
                this.initialized = true;
            }
        }
        MOCRLog.m8466i(str, "initialize without lang with modelPath : X " + ((System.nanoTime() - jNanoTime) / 1000000) + "ms");
        return iInit;
    }

    public synchronized int initialize(int i11, boolean z9) {
        int iInit;
        String str = TAG;
        MOCRLog.m8466i(str, "initialize with keepOpen(" + z9 + ") : E");
        if (!z9) {
            return initialize(i11);
        }
        if (!isFeatureSupported("Init_keepOpen", 1, 17, 3)) {
            MOCRLog.m8465e(str, "Init_keepOpen option unavailable; falling back to old API");
            return initialize(i11);
        }
        long jNanoTime = System.nanoTime();
        if (this.initialized) {
            MOCRLog.m8466i(str, "Engine already initialized!!");
            iInit = MOCRConstants.MOCRStatus.MOCRActiveEngineError.getValue();
        } else {
            iInit = mMOCR.init(null, cvtToLang(i11), z9);
            if (iInit == MOCRConstants.MOCRStatus.MOCRSuccess.getValue()) {
                this.initialized = true;
            }
        }
        MOCRLog.m8466i(str, "initialize : X(" + iInit + ") " + ((System.nanoTime() - jNanoTime) / 1000000) + "ms");
        return iInit;
    }

    public synchronized int initialize(String str, int i11, boolean z9) {
        int iInit;
        String str2 = TAG;
        MOCRLog.m8466i(str2, "initialize with modelPath(" + str + ") and keepOpen(" + z9 + ") : E");
        if (!z9) {
            return initialize(str, i11);
        }
        if (!isFeatureSupported("Init_keepOpen", 1, 17, 3)) {
            MOCRLog.m8465e(str2, "Init_keepOpen option unavailable; falling back to old API");
            return initialize(str, i11);
        }
        long jNanoTime = System.nanoTime();
        if (this.initialized) {
            MOCRLog.m8466i(str2, "Engine already initialized!!");
            iInit = MOCRConstants.MOCRStatus.MOCRActiveEngineError.getValue();
        } else {
            iInit = mMOCR.init(str, cvtToLang(i11), z9);
            if (iInit == MOCRConstants.MOCRStatus.MOCRSuccess.getValue()) {
                this.initialized = true;
            }
        }
        MOCRLog.m8466i(str2, "initialize with modelPath : X " + ((System.nanoTime() - jNanoTime) / 1000000) + "ms");
        return iInit;
    }
}
