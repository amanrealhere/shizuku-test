package com.samsung.android.sdk.scs.base.utils;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Bundle;
import android.provider.Settings;
import android.text.TextUtils;
import com.samsung.android.scs.p069ai.sdkcommon.feature.FeatureConfig;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes2.dex */
public class FeatureHelper {
    private static final String TAG = "ScsApi@FeatureHelper";

    private static FeatureConfig getFeatureConfig(String str) throws JSONException {
        JSONObject jSONObject = new JSONObject(str);
        String strOptString = jSONObject.optString(FeatureConfig.JSON_KEY_APP_VERSION, "");
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(FeatureConfig.JSON_KEY_FEATURES);
        HashMap map = new HashMap();
        if (jSONObjectOptJSONObject != null) {
            Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                map.put(next, Integer.valueOf(jSONObjectOptJSONObject.optInt(next, 0)));
            }
        }
        return new FeatureConfig(strOptString, map);
    }

    public static int getFeatureVersionFromProvider(Context context, Uri uri, String str) {
        Log.m9289d(TAG, "getFeatureVersionFromProvider()");
        Bundle bundleCall = null;
        try {
            bundleCall = context.getContentResolver().call(uri, "featureSupportRequest", str, (Bundle) null);
        } catch (Exception e2) {
            Log.m9291e(TAG, "checkScsFeature(). " + e2.getMessage());
        }
        if (bundleCall != null) {
            return bundleCall.getInt("constVersion");
        }
        Log.m9291e(TAG, "checkScsFeature(). retBundle == null!!!");
        return -2;
    }

    public static int getFeatureVersionFromSettings(Context context, String str, String str2, String str3) {
        StringBuilder sbM17555p = AbstractC8471a.m17555p("getFeatureVersionFromSettings(), serviceApp : ", str, ", feature : ", str2, ", settingKey : ");
        sbM17555p.append(str3);
        Log.m9289d(TAG, sbM17555p.toString());
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(str, 128);
            try {
                String string = Settings.Global.getString(context.getContentResolver(), str3);
                if (TextUtils.isEmpty(string)) {
                    return -2;
                }
                try {
                    FeatureConfig featureConfig = getFeatureConfig(string);
                    if (packageInfo.versionName.compareTo(featureConfig.getAppVersion()) != 0) {
                        return -2;
                    }
                    Integer orDefault = featureConfig.getFeatures().getOrDefault(str2, -2);
                    int iIntValue = orDefault != null ? orDefault.intValue() : -2;
                    Log.m9289d(TAG, "Get feature version from global settings. feature : " + str2 + ", version : " + iIntValue);
                    return iIntValue;
                } catch (Exception e2) {
                    Log.m9290d(TAG, "Unexpected behaviour when reading global settings", e2);
                    return -2;
                }
            } catch (Exception e11) {
                Log.m9292e(TAG, "Failed to getString from global settings.", e11);
                return -2;
            }
        } catch (PackageManager.NameNotFoundException e12) {
            Log.m9292e(TAG, "Failed to get package info.", e12);
            return -2;
        }
    }
}
