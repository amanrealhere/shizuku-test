package com.samsung.android.app.smartcapture.screenrecorder.util;

import android.content.Context;
import android.content.SharedPreferences;
import android.provider.Settings;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import com.samsung.android.app.smartcapture.baseutil.sep.SepWrapper;
import java.util.ArrayList;
import java.util.HashMap;
import org.json.JSONArray;
import org.json.JSONException;
import pg.SharedPreferencesOnSharedPreferenceChangeListenerC8227d;

/* JADX INFO: loaded from: classes.dex */
public class ScreenRecorderSharePreference {

    /* JADX INFO: renamed from: c */
    public static final ScreenRecorderSharePreference f14444c = new ScreenRecorderSharePreference();

    /* JADX INFO: renamed from: d */
    public static final String f14445d = "screenrecorder_preferences";

    /* JADX INFO: renamed from: a */
    public SharedPreferencesOnSharedPreferenceChangeListenerC8227d f14446a;

    /* JADX INFO: renamed from: b */
    public final Object f14447b = new Object();

    /* JADX INFO: renamed from: a */
    public final ArrayList m7188a(Context context, String str) {
        String strM7191d = m7191d(context, str, null);
        ArrayList arrayList = new ArrayList();
        if (strM7191d != null) {
            try {
                JSONArray jSONArray = new JSONArray(strM7191d);
                for (int i11 = 0; i11 < jSONArray.length(); i11++) {
                    arrayList.add(jSONArray.optString(i11));
                }
            } catch (JSONException e2) {
                Log.m7176b("ScreenRecorderSharePreference", "Exception e : " + e2);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m7189b(Context context, String str, boolean z9) {
        boolean z11;
        synchronized (this.f14447b) {
            try {
                try {
                    z11 = context.getSharedPreferences(f14445d, 4).getBoolean(str, z9);
                } catch (Exception e2) {
                    Log.m7176b("ScreenRecorderSharePreference", "loadBooleanState, Exception occurred : " + e2);
                    return z9;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return z11;
    }

    /* JADX INFO: renamed from: c */
    public final int m7190c(Context context, int i11, String str) {
        int i12;
        synchronized (this.f14447b) {
            try {
                try {
                    i12 = context.getSharedPreferences(f14445d, 4).getInt(str, i11);
                } catch (Exception e2) {
                    Log.m7176b("ScreenRecorderSharePreference", "loadIntState, Exception occurred : " + e2);
                    return i11;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return i12;
    }

    /* JADX INFO: renamed from: d */
    public final String m7191d(Context context, String str, String str2) {
        String string;
        synchronized (this.f14447b) {
            try {
                if ("video_quality".equals(str)) {
                    HashMap map = DeviceUtils.f12964a;
                    int iM6672a = SepWrapper.UserHandle.m6672a();
                    if ((iM6672a >= 150 && iM6672a <= 160) && (string = Settings.Global.getString(context.getContentResolver(), "video_quality")) != null && !string.isEmpty()) {
                        return string;
                    }
                }
                return context.getSharedPreferences(f14445d, 4).getString(str, str2);
            } catch (Exception e2) {
                Log.m7176b("ScreenRecorderSharePreference", "loadStringState, Exception occurred : " + e2);
                return str2;
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m7192e(Context context, String str, boolean z9) {
        synchronized (this.f14447b) {
            try {
                SharedPreferences.Editor editorEdit = context.getSharedPreferences(f14445d, 4).edit();
                editorEdit.putBoolean(str, z9);
                editorEdit.apply();
            } catch (Exception e2) {
                Log.m7176b("ScreenRecorderSharePreference", "saveBooleanState, Exception occurred : " + e2);
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m7193f(Context context, int i11, String str) {
        synchronized (this.f14447b) {
            try {
                SharedPreferences.Editor editorEdit = context.getSharedPreferences(f14445d, 4).edit();
                editorEdit.putInt(str, i11);
                editorEdit.apply();
            } catch (Exception e2) {
                Log.m7176b("ScreenRecorderSharePreference", "saveIntState, Exception occurred : " + e2);
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m7194g(Context context, String str, String str2) {
        synchronized (this.f14447b) {
            try {
                try {
                    if ("video_quality".equals(str)) {
                        HashMap map = DeviceUtils.f12964a;
                        if (SepWrapper.UserHandle.m6672a() == 0) {
                            Settings.Global.putString(context.getContentResolver(), "video_quality", str2);
                        }
                    }
                    SharedPreferences.Editor editorEdit = context.getSharedPreferences(f14445d, 4).edit();
                    editorEdit.putString(str, str2);
                    editorEdit.apply();
                } catch (Exception e2) {
                    Log.m7176b("ScreenRecorderSharePreference", "loadBooleanState, Exception occurred : " + e2);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
