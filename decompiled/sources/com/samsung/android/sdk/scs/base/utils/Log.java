package com.samsung.android.sdk.scs.base.utils;

import p474u9.AbstractC10177l0;

/* JADX INFO: loaded from: classes2.dex */
public class Log {
    public static final String TAG_PREFIX = "ScsApi@";
    public static final String TAG_SEPARATOR = "@";

    private static String concatPrefixTag(String str) {
        return TAG_PREFIX.concat(filterPrefixTag(str));
    }

    /* JADX INFO: renamed from: d */
    public static void m9289d(String str, String str2) {
        android.util.Log.d(concatPrefixTag(str), str2);
    }

    /* JADX INFO: renamed from: e */
    public static void m9291e(String str, String str2) {
        android.util.Log.e(concatPrefixTag(str), str2);
    }

    private static String filterPrefixTag(String str) {
        return str == null ? "" : str.replace(TAG_PREFIX, "");
    }

    /* JADX INFO: renamed from: i */
    public static void m9293i(String str, String str2) {
        android.util.Log.i(concatPrefixTag(str), str2);
    }

    public static void objectInfo(String str, String str2, Object... objArr) {
        if (objArr == null || objArr.length == 0) {
            return;
        }
        if (str2 == null) {
            str2 = "";
        }
        StringBuilder sb2 = new StringBuilder(str2);
        for (Object obj : objArr) {
            if (obj != null) {
                String simpleName = obj.getClass().getSimpleName();
                String hexString = Integer.toHexString(obj.hashCode());
                if (sb2.length() > 0) {
                    sb2.append(" >> ");
                }
                AbstractC10177l0.m19458x(sb2, simpleName, TAG_SEPARATOR, hexString);
            }
        }
        m9293i(str, sb2.toString());
    }

    /* JADX INFO: renamed from: w */
    public static void m9294w(String str, String str2) {
        android.util.Log.w(concatPrefixTag(str), str2);
    }

    /* JADX INFO: renamed from: d */
    public static void m9290d(String str, String str2, Throwable th2) {
        android.util.Log.d(concatPrefixTag(str), str2, th2);
    }

    /* JADX INFO: renamed from: e */
    public static void m9292e(String str, String str2, Throwable th2) {
        android.util.Log.e(concatPrefixTag(str), str2, th2);
    }

    /* JADX INFO: renamed from: w */
    public static void m9295w(String str, String str2, Throwable th2) {
        android.util.Log.w(concatPrefixTag(str), str2, th2);
    }
}
