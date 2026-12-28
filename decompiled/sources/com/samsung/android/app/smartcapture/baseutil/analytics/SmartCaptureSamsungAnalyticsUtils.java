package com.samsung.android.app.smartcapture.baseutil.analytics;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import com.samsung.android.app.smartcapture.baseutil.sep.SepWrapper$Build$VERSION;
import java.util.HashMap;
import java.util.Map;
import p124en.EnumC4277d;
import p359ow.C8055d;
import p474u9.AbstractC10237q7;
import p528wm.AbstractC11459a;
import q00.AbstractC8471a;
import tm.C9809a;

/* JADX INFO: loaded from: classes.dex */
public abstract class SmartCaptureSamsungAnalyticsUtils {

    /* JADX INFO: renamed from: a */
    public static final int f12842a = SepWrapper$Build$VERSION.m6645a();

    /* JADX INFO: renamed from: a */
    public static void m6195a(String str, String str2) {
        Log.m6504d("SmartCaptureSamsungAnalyticsUtils", "insertEventLog... screenID:" + str + ", eventID:" + str2);
        C9809a c9809aM19033y = C9809a.m19033y();
        C8055d c8055d = new C8055d(12);
        c8055d.m17130P(str);
        c8055d.m17129O(str2);
        c9809aM19033y.m19035B(c8055d.m17138j());
    }

    /* JADX INFO: renamed from: b */
    public static void m6196b(String str, String str2, String str3) {
        HashMap map;
        if (str3 != null) {
            map = new HashMap();
            map.put("det", str3);
        } else {
            map = new HashMap(0);
        }
        m6197c(str, str2, map);
    }

    /* JADX INFO: renamed from: c */
    public static void m6197c(String str, String str2, Map map) {
        StringBuilder sbM17555p = AbstractC8471a.m17555p("insertEventLogWithDetail... screenID:", str, ", eventID:", str2, ", detail:");
        sbM17555p.append(map.toString());
        Log.m6504d("SmartCaptureSamsungAnalyticsUtils", sbM17555p.toString());
        C9809a c9809aM19033y = C9809a.m19033y();
        C8055d c8055d = new C8055d(12);
        c8055d.m17130P(str);
        c8055d.m17129O(str2);
        c8055d.m17128N("cd", AbstractC10237q7.m19503f(AbstractC11459a.m20699b(map), EnumC4277d.TWO_DEPTH));
        c9809aM19033y.m19035B(c8055d.m17138j());
    }

    /* JADX INFO: renamed from: d */
    public static void m6198d(Context context, String str, String str2) {
        Log.m6501a("SmartCaptureSamsungAnalyticsUtils", "insertStatusLogWithDetail... statusID:" + str + ", detail:" + str2);
        SharedPreferences.Editor editorEdit = context.getSharedPreferences("samsung_capture_sa_status_shared_prefs", 0).edit();
        editorEdit.putString(str, str2);
        editorEdit.apply();
    }

    /* JADX INFO: renamed from: e */
    public static void m6199e(Context context, String str, boolean z9) {
        Log.m6501a("SmartCaptureSamsungAnalyticsUtils", "insertStatusLogWithValue... statusID:" + str + ", value:" + z9);
        SharedPreferences.Editor editorEdit = context.getSharedPreferences("samsung_capture_sa_status_shared_prefs", 0).edit();
        editorEdit.putBoolean(str, z9);
        editorEdit.apply();
    }

    /* JADX INFO: renamed from: f */
    public static void m6200f(String str) {
        HashMap map;
        Log.m6504d("SmartCaptureSamsungAnalyticsUtils", "insertScreenLog... screenID:" + str);
        C9809a c9809aM19033y = C9809a.m19033y();
        HashMap map2 = new HashMap();
        if (TextUtils.isEmpty(str)) {
            AbstractC10237q7.m19506i("Failure to set Screen View : Screen name cannot be null.");
        } else {
            map2.put("pn", str);
        }
        if (TextUtils.isEmpty((CharSequence) map2.get("pn"))) {
            AbstractC10237q7.m19506i("Failure to build Log : Screen name cannot be null");
            map = null;
        } else {
            map2.put("t", "pv");
            map2.put("ts", String.valueOf(System.currentTimeMillis()));
            map = new HashMap(map2);
        }
        c9809aM19033y.m19035B(map);
    }
}
