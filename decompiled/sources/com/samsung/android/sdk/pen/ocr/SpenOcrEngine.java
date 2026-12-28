package com.samsung.android.sdk.pen.ocr;

import android.content.Context;
import android.content.pm.PackageManager;
import android.util.Log;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.sdk.ocr.OCRException;

/* JADX INFO: loaded from: classes2.dex */
public class SpenOcrEngine implements SpenIOcrEngine {
    private static final String TAG = "SpenOcrEngine";
    private static boolean mSOCRSupport = false;
    private SpenIOcrModelLoader mModelLoader;
    protected SpenIOcrModelManager mModelManager;
    private long mNativeHandle;

    public SpenOcrEngine(Context context, SpenOcrModelLoaderFactory.MODEL_LOADER model_loader) {
        this.mModelManager = null;
        this.mModelLoader = null;
        if (!mSOCRSupport) {
            mSOCRSupport = loadOcrLibrary(context);
        }
        long jNative_init = Native_init();
        this.mNativeHandle = jNative_init;
        if (jNative_init == 0) {
            Log.e(TAG, "SpenOcrEngine::SpenOcrEngine() Failed! (mNativeHandle == 0)");
            throw new OCRException.InitializationFailedException("Fail to create SpenOcrEngine : mNativeHandle == 0");
        }
        Log.i(TAG, "SpenOcrEngine is created! [mNativeHandle : " + Long.toHexString(this.mNativeHandle) + "] [whichModelLoader :" + model_loader + "]");
        SpenOcrModelManager spenOcrModelManager = new SpenOcrModelManager(Native_createModelManager(this.mNativeHandle));
        this.mModelManager = spenOcrModelManager;
        SpenIOcrModelLoader spenIOcrModelLoaderCreateModelLoader = SpenOcrModelLoaderFactory.createModelLoader(context, spenOcrModelManager, model_loader);
        this.mModelLoader = spenIOcrModelLoaderCreateModelLoader;
        if (spenIOcrModelLoaderCreateModelLoader.loadCommonDB()) {
            return;
        }
        Log.w(TAG, "SpenOcrEngine:: Cannot load common DB!");
        if (SpenRecogConfig.getOneUIVersion() < 80500) {
            Log.w(TAG, "SpenOcrEngine:: This device needs to be update of OCRDataProvider");
            return;
        }
        if (SpenRecogConfig.isCachedStateProcess(context.getApplicationContext())) {
            Log.i(TAG, "SpenOcrEngine:: This process is cached state!");
        }
        Log.w(TAG, "SpenOcrEngine:: Do not throw exception temporarily because of Sync transaction while frozen");
    }

    private static boolean isProviderAvailable(Context context) {
        try {
            Log.i(TAG, "OCRDataProvider Version = " + context.getPackageManager().getPackageInfo("com.samsung.android.sdk.ocr", 128).versionName);
            return true;
        } catch (PackageManager.NameNotFoundException unused) {
            Log.e(TAG, "OCRDataProvider is not found");
            return false;
        } catch (Exception e2) {
            Log.e(TAG, e2.getLocalizedMessage());
            return false;
        }
    }

    public static boolean isSupported(Context context) {
        if (!isProviderAvailable(context)) {
            Log.w(TAG, "SOCR is not supported: OCR provider does not exist.");
            return false;
        }
        boolean zLoadOcrLibrary = loadOcrLibrary(context);
        mSOCRSupport = zLoadOcrLibrary;
        if (!zLoadOcrLibrary) {
            Log.e(TAG, "SOCR is not supported: so library does not exist.");
        }
        return mSOCRSupport;
    }

    private static boolean loadOcrLibrary(Context context) {
        SpenLibraryLoader.LibType libType = SpenLibraryLoader.LibType.OCR;
        if (SpenLibraryLoader.loadRemoteLibrary(context, libType)) {
            Log.i(TAG, "loadOcrLibrary : Complete to load remote library!");
            return true;
        }
        Log.i(TAG, "loadOcrLibrary : Cannot load remote library, so load local or system library");
        try {
            System.loadLibrary(SpenLibraryLoader.getMainLibName(libType));
            return true;
        } catch (UnsatisfiedLinkError e2) {
            Log.e(TAG, "loadOcrLibrary : SOCR is not supported: " + e2.getLocalizedMessage());
            return false;
        }
    }

    public native long Native_createModelManager(long j11);

    public native long Native_createRecognizer(long j11);

    public native long Native_createTypeClassifier(long j11);

    public native void Native_finalize(long j11);

    public native String Native_getEngineVersion(long j11);

    public native long Native_init();

    @Override // com.samsung.android.sdk.pen.ocr.SpenIOcrEngine
    public void close() {
        SpenIOcrModelLoader spenIOcrModelLoader = this.mModelLoader;
        if (spenIOcrModelLoader != null) {
            spenIOcrModelLoader.close();
        }
        SpenIOcrModelManager spenIOcrModelManager = this.mModelManager;
        if (spenIOcrModelManager != null) {
            spenIOcrModelManager.close();
            this.mModelManager = null;
        }
        long j11 = this.mNativeHandle;
        if (j11 != 0) {
            Native_finalize(j11);
        }
        this.mNativeHandle = 0L;
    }

    @Override // com.samsung.android.sdk.pen.ocr.SpenIOcrEngine
    public SpenIOcrRecognizer createRecognizer() {
        try {
            long j11 = this.mNativeHandle;
            if (j11 != 0) {
                return new SpenOcrRecognizer(Native_createRecognizer(j11));
            }
            Log.e(TAG, "SpenOcrEngine::createRecognizer() Failed! (mNativeHandle == 0)");
            return null;
        } catch (UnsatisfiedLinkError unused) {
            Log.e(TAG, "SpenOcrEngine::createRecognizer() Failed! (UnsatisfiedLinkError)");
            return null;
        }
    }

    @Override // com.samsung.android.sdk.pen.ocr.SpenIOcrEngine
    public SpenITypeClassifier createTypeClassifier() {
        long j11 = this.mNativeHandle;
        if (j11 != 0) {
            return new SpenTypeClassifier(Native_createTypeClassifier(j11));
        }
        Log.e(TAG, "SpenOcrEngine::createTypeClassifier() Failed! (mNativeHandle == 0)");
        return null;
    }

    public void finalize() throws Throwable {
        super.finalize();
        close();
    }

    @Override // com.samsung.android.sdk.pen.ocr.SpenIOcrEngine
    public String getCachedDBFilePath(Context context, String str, String str2, SpenDBType spenDBType) {
        return this.mModelLoader.getCachedDBFilePath(context, str, str2, spenDBType);
    }

    public String getEngineVersion() {
        long j11 = this.mNativeHandle;
        if (j11 != 0) {
            return Native_getEngineVersion(j11);
        }
        Log.e(TAG, "SpenOcrEngine::getEngineVersion() Failed! (mNativeHandle == 0)");
        return "";
    }

    @Override // com.samsung.android.sdk.pen.ocr.SpenIOcrEngine
    public boolean isSupportedLanguage(SpenOcrLanguage spenOcrLanguage) {
        if (spenOcrLanguage == SpenOcrLanguage.AUTO) {
            return true;
        }
        return this.mModelLoader.getSupportedLanguages().contains(spenOcrLanguage.toLanguageCode());
    }

    @Override // com.samsung.android.sdk.pen.ocr.SpenIOcrEngine
    public boolean loadLanguageDB(String str) {
        StringBuilder sbM8501r = AbstractC2834b.m8501r("SpenOcrEngine loadLanguageDB(", str, ") [mNativeHandle : ");
        sbM8501r.append(Long.toHexString(this.mNativeHandle));
        sbM8501r.append("]");
        Log.i(TAG, sbM8501r.toString());
        return this.mModelLoader.loadLanguageDB(str);
    }

    @Override // com.samsung.android.sdk.pen.ocr.SpenIOcrEngine
    public void releaseCachedDBFilePath(Context context, String str) {
        this.mModelLoader.releaseCachedDBFilePath(context, str);
    }

    public SpenOcrEngine() {
        this.mModelManager = null;
        this.mModelLoader = null;
        long jNative_init = Native_init();
        this.mNativeHandle = jNative_init;
        if (jNative_init == 0) {
            Log.e(TAG, "SpenOcrEngine::SpenOcrEngine() Failed! (mNativeHandle == 0)");
        }
    }
}
