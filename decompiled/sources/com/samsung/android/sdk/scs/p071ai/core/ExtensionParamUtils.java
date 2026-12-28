package com.samsung.android.sdk.scs.p071ai.core;

import android.graphics.Bitmap;
import android.os.Bundle;
import com.samsung.android.core.p063ai.sdkcommon.ExtensionConst;
import com.samsung.android.sdk.scs.base.utils.Log;

/* JADX INFO: loaded from: classes2.dex */
class ExtensionParamUtils {
    private static final String TAG = "ExtensionParamUtils";

    private static Bitmap asSharedCompat(Bitmap bitmap) {
        if (!bitmap.isMutable()) {
            return bitmap;
        }
        Bitmap.Config config = bitmap.getConfig();
        if (config == null) {
            config = Bitmap.Config.ARGB_8888;
        }
        return bitmap.copy(config, false);
    }

    public static String getBundleFeature(Bundle bundle) {
        return bundle.getString(ExtensionConst.KEY_PARAM_FEATURE);
    }

    public static void setBundleFeature(Bundle bundle, String str) {
        bundle.putString(ExtensionConst.KEY_PARAM_FEATURE, str);
    }

    public static void setBundleInputArg(Bundle bundle, String str) {
        bundle.putString(ExtensionConst.KEY_PARAM_INPUT_ARG, str);
    }

    public static void setBundleTaskId(Bundle bundle, String str) {
        bundle.putString("taskId", str);
    }

    public static void transformBitmapsInBundle(Bundle bundle) {
        for (String str : bundle.keySet()) {
            Object obj = bundle.get(str);
            if (obj instanceof Bitmap) {
                try {
                    bundle.putParcelable(str, ((Bitmap) obj).asShared());
                } catch (Exception e2) {
                    Log.m9292e(TAG, "Failed to create shared Bitmap", e2);
                }
            }
        }
    }
}
