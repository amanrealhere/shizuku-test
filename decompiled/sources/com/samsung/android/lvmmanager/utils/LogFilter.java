package com.samsung.android.lvmmanager.utils;

import android.util.Log;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public class LogFilter {
    private static final Map<String, String> mFilterRules;

    static {
        HashMap map = new HashMap();
        mFilterRules = map;
        map.put("lvm", "L00");
        map.put("llm", "L01");
        map.put("ai", "L02");
        map.put("gen", "L03");
    }

    private static String applyFilters(String text) {
        if (text == null) {
            return null;
        }
        for (Map.Entry<String, String> entry : mFilterRules.entrySet()) {
            text = Pattern.compile(Pattern.quote(entry.getKey()), 2).matcher(text).replaceAll(entry.getValue());
        }
        return text;
    }

    /* JADX INFO: renamed from: d */
    public static void m8458d(String tag, String message) {
        Log.d(applyFilters(tag), applyFilters(message));
    }

    /* JADX INFO: renamed from: e */
    public static void m8459e(String tag, String message) {
        Log.e(applyFilters(tag), applyFilters(message));
    }

    /* JADX INFO: renamed from: i */
    public static void m8460i(String tag, String message) {
        Log.i(applyFilters(tag), applyFilters(message));
    }

    /* JADX INFO: renamed from: w */
    public static void m8461w(String tag, String message) {
        Log.w(applyFilters(tag), applyFilters(message));
    }
}
