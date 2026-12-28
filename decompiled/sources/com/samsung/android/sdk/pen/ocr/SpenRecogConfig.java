package com.samsung.android.sdk.pen.ocr;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Process;
import android.os.SemSystemProperties;
import android.text.TextUtils;
import android.util.Log;

/* JADX INFO: loaded from: classes2.dex */
public class SpenRecogConfig {
    public static final String OCR_RECOGNIZER_CONFIGURATION_KEY_ALLOW_MEMORY_OPTIMIZATION = "allowMemoryOptimization";

    /* JADX INFO: renamed from: OCR_RECOGNIZER_CONFIGURATION_KEY_ALLOW_PREFETCH_MODEL_OPTIMIZATION */
    public static final String f17921x6f9787b2 = "allowPrefetchModelOptimization";
    public static final String OCR_RECOGNIZER_CONFIGURATION_KEY_DEMOIRE = "deMoire";
    public static final String OCR_RECOGNIZER_CONFIGURATION_KEY_SYSTEM_LANGUAGE = "systemLanguage";
    public static final String OCR_RECOGNIZER_CONFIGURATION_VAL_FALSE = "false";
    public static final String OCR_RECOGNIZER_CONFIGURATION_VAL_TRUE = "true";
    private static final String TAG = "SpenRecogConfig";
    private String mLanguage;
    private SpenOrientation mOrientation;

    public SpenRecogConfig() {
        this.mOrientation = SpenOrientation.Rotation_0;
        this.mLanguage = SpenOcrLanguage.ENGLISH.toLanguageCode();
    }

    public static int getOneUIVersion() {
        try {
            String str = SemSystemProperties.get("ro.build.version.oneui");
            if (TextUtils.isEmpty(str)) {
                Log.w(TAG, "Cannot get One UI version!");
                return 0;
            }
            Log.i(TAG, "OneUI = " + str);
            if (str.matches("[0-9]+")) {
                return Integer.parseInt(str);
            }
            return 0;
        } catch (NumberFormatException e2) {
            Log.e(TAG, "Cannot get OneUI : " + e2.getMessage());
            return 0;
        }
    }

    public static int getProcessState(Context context) {
        ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
        int iMyPid = Process.myPid();
        Log.i(TAG, "getProcessState: myPid = " + iMyPid);
        for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : activityManager.getRunningAppProcesses()) {
            if (runningAppProcessInfo.pid == iMyPid) {
                int i11 = runningAppProcessInfo.importance;
                if (i11 == 400) {
                    Log.i(TAG, "getProcessState: Current process is in CACHED state.");
                } else if (i11 == 300) {
                    Log.i(TAG, "getProcessState: Current process is in SERVICE state.");
                } else if (i11 == 200) {
                    Log.i(TAG, "getProcessState: Current process is in VISIBLE state.");
                } else if (i11 == 100) {
                    Log.i(TAG, "getProcessState: Current process is in FOREGROUND state.");
                } else {
                    Log.i(TAG, "getProcessState: Unknown process state.");
                }
                return runningAppProcessInfo.importance;
            }
        }
        return 0;
    }

    public static boolean isCachedStateProcess(Context context) {
        int processState = getProcessState(context);
        Log.i(TAG, "isCachedStateProcess: procState = " + processState);
        return processState == 400;
    }

    public String getLanguage() {
        return this.mLanguage;
    }

    public SpenOrientation getOrientation() {
        return this.mOrientation;
    }

    public void setLanguage(String str) {
        this.mLanguage = str;
    }

    public void setOrientation(SpenOrientation spenOrientation) {
        this.mOrientation = spenOrientation;
    }

    public SpenRecogConfig(String str) {
        this.mOrientation = SpenOrientation.Rotation_0;
        this.mLanguage = str;
    }
}
