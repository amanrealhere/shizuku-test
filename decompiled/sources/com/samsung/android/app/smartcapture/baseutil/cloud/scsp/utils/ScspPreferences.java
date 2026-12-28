package com.samsung.android.app.smartcapture.baseutil.cloud.scsp.utils;

import android.content.Context;
import android.content.SharedPreferences;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/baseutil/cloud/scsp/utils/ScspPreferences;", "", "<init>", "()V", "baseutil_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class ScspPreferences {

    /* JADX INFO: renamed from: a */
    public static final ScspPreferences f12924a = new ScspPreferences();

    private ScspPreferences() {
    }

    /* JADX INFO: renamed from: a */
    public static String m6257a(Context context, String str, String str2) {
        AbstractC6405j.m14278f(context, "context");
        SharedPreferences sharedPreferences = context.getSharedPreferences("scsp_resource_pref", 0);
        if (sharedPreferences != null) {
            return sharedPreferences.getString(str, str2);
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static void m6258b(Context context, String str, String str2) {
        AbstractC6405j.m14278f(context, "context");
        SharedPreferences sharedPreferences = context.getSharedPreferences("scsp_resource_pref", 0);
        if (sharedPreferences != null) {
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            editorEdit.putString(str, str2);
            editorEdit.apply();
        }
    }
}
