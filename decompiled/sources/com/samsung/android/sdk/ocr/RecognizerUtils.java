package com.samsung.android.sdk.ocr;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.text.TextUtils;
import android.util.Log;
import com.samsung.android.sdk.pen.ocr.SpenIOcrRecognizer;
import com.samsung.android.sdk.pen.ocr.SpenOcrEngine;
import com.samsung.android.sdk.pen.ocr.SpenOcrLanguage;
import com.samsung.android.sdk.pen.ocr.SpenOcrModelLoaderFactory;

/* JADX INFO: loaded from: classes2.dex */
public class RecognizerUtils {
    private static final String SOCR_PROVIDER_PACKAGE_NAME = "com.samsung.android.sdk.ocr";
    private static final String TAG = "RecognizerUtils";

    private static int getVersionNumberFrom(String str, int i11) {
        if (TextUtils.isEmpty(str)) {
            return i11;
        }
        String[] strArrSplit = str.split("\\.");
        if (strArrSplit.length > 1) {
            return Integer.parseInt(strArrSplit[1]) + (Integer.parseInt(strArrSplit[0]) * 100);
        }
        Log.e(TAG, "Unable to split version name : ".concat(str));
        return i11;
    }

    public static int getVersionOfNativeLibInDevice() {
        SpenOcrEngine spenOcrEngine = new SpenOcrEngine();
        String engineVersion = spenOcrEngine.getEngineVersion();
        Log.i(TAG, "native so version : " + engineVersion);
        int versionNumberFrom = getVersionNumberFrom(engineVersion, 101);
        spenOcrEngine.close();
        Log.i(TAG, "version number = " + versionNumberFrom);
        return versionNumberFrom;
    }

    public static int getVersionOfNativeLibInOneUI41Device(Context context) {
        SpenOcrEngine spenOcrEngine = new SpenOcrEngine(context, SpenOcrModelLoaderFactory.MODEL_LOADER.ONEUI41);
        SpenOcrLanguage spenOcrLanguage = SpenOcrLanguage.ENGLISH;
        int versionNumberFrom = 100;
        if (spenOcrEngine.isSupportedLanguage(spenOcrLanguage)) {
            SpenIOcrRecognizer spenIOcrRecognizerCreateRecognizer = spenOcrEngine.createRecognizer();
            if (spenIOcrRecognizerCreateRecognizer == null) {
                Log.e(TAG, "Fails to create recognizer");
            } else {
                versionNumberFrom = getVersionNumberFrom(spenIOcrRecognizerCreateRecognizer.getVersion(), 100);
                spenIOcrRecognizerCreateRecognizer.close();
            }
        } else {
            Log.w(TAG, "Does not support language(" + spenOcrLanguage.name() + ")");
        }
        spenOcrEngine.close();
        Log.i(TAG, "version number = " + versionNumberFrom);
        return versionNumberFrom;
    }

    public static int getVersionOfNativeLibInServiceProvider(Context context) {
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo("com.samsung.android.sdk.ocr", 128);
            Log.i(TAG, "OCRDataProvider Version = " + packageInfo.versionName + ", Version Code = " + packageInfo.versionCode);
            return getVersionNumberFrom(packageInfo.versionName, 0);
        } catch (PackageManager.NameNotFoundException unused) {
            Log.e(TAG, "OCRDataProvider is not found");
            return 0;
        } catch (Exception e2) {
            Log.e(TAG, e2.getLocalizedMessage());
            return 0;
        }
    }
}
