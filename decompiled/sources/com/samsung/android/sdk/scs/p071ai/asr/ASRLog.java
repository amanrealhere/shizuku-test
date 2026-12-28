package com.samsung.android.sdk.scs.p071ai.asr;

import android.os.Build;
import com.arcsoft.libarccommon.utils.ArcCommonLog;
import com.samsung.android.sdk.scs.base.utils.Log;
import p474u9.AbstractC10177l0;

/* JADX INFO: loaded from: classes2.dex */
public class ASRLog extends Log {
    public static final boolean isDevelop = !"user".equals(Build.TYPE);

    private static String createMsg(Object[] objArr) {
        if (objArr == null) {
            return "null";
        }
        int length = objArr.length - 1;
        if (length == -1) {
            return "[]";
        }
        int i11 = 0;
        if (length == 0) {
            return String.valueOf(objArr[0]);
        }
        StringBuilder sb2 = new StringBuilder("[");
        while (true) {
            sb2.append(objArr[i11]);
            if (i11 == length) {
                sb2.append(']');
                return sb2.toString();
            }
            sb2.append(ArcCommonLog.TAG_COMMA);
            i11++;
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m8689d(String str, Object... objArr) {
        Log.m9289d(str, createMsg(objArr));
    }

    /* JADX INFO: renamed from: e */
    public static void m8690e(String str, Object... objArr) {
        Log.m9291e(str, createMsg(objArr));
    }

    /* JADX INFO: renamed from: i */
    public static void m8691i(String str, Object... objArr) {
        Log.m9293i(str, createMsg(objArr));
    }

    public static void secure(String str, Object... objArr) {
        if (isDevelop) {
            Log.m9289d(AbstractC10177l0.m19441g(str, "@Dbg"), createMsg(objArr));
        }
    }

    /* JADX INFO: renamed from: w */
    public static void m8692w(String str, Object... objArr) {
        Log.m9294w(str, createMsg(objArr));
    }
}
