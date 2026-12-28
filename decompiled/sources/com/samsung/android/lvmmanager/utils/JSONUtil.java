package com.samsung.android.lvmmanager.utils;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class JSONUtil {
    public static JSONObject getJsonObject(String jsonString) {
        try {
            return new JSONObject(jsonString);
        } catch (Exception unused) {
            return null;
        }
    }

    public static long getLongFromJson(JSONObject jsonObject, String key) {
        if (jsonObject != null) {
            return jsonObject.optLong(key, 0L);
        }
        return 0L;
    }
}
