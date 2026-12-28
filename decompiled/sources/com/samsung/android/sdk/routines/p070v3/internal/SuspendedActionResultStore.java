package com.samsung.android.sdk.routines.p070v3.internal;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import com.samsung.android.sdk.routines.p070v3.data.ActionProgress;

/* JADX INFO: loaded from: classes2.dex */
final class SuspendedActionResultStore {
    /* JADX INFO: renamed from: a */
    public static synchronized void m8654a(Context context, long j11, ActionProgress actionProgress) {
        try {
            String str = j11 + ".";
            SharedPreferences.Editor editorPutBoolean = context.getSharedPreferences("routine_sdk_suspended_action_results", 0).edit().putBoolean(str + "progress_present", true);
            if (actionProgress.percent == null) {
                editorPutBoolean.remove(str + "progress_percent");
            } else {
                editorPutBoolean.putInt(str + "progress_percent", actionProgress.percent.intValue());
            }
            if (actionProgress.status == null) {
                editorPutBoolean.remove(str + "progress_status");
            } else {
                editorPutBoolean.putString(str + "progress_status", actionProgress.status);
            }
            editorPutBoolean.apply();
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: b */
    public static synchronized Bundle m8655b(Context context, long j11) {
        try {
            String str = j11 + ".";
            SharedPreferences sharedPreferences = context.getSharedPreferences("routine_sdk_suspended_action_results", 0);
            if (!sharedPreferences.getBoolean(str + "progress_present", false)) {
                return null;
            }
            Bundle bundle = new Bundle();
            bundle.putLong(ExtraKey.INSTANCE_ID.getValue(), j11);
            if (sharedPreferences.contains(str + "progress_percent")) {
                bundle.putInt("progress_percent", sharedPreferences.getInt(str + "progress_percent", 0));
            }
            if (!sharedPreferences.contains(str + "progress_status")) {
                return bundle;
            }
            bundle.putString("progress_status", sharedPreferences.getString(str + "progress_status", null));
            return bundle;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: c */
    public static synchronized void m8656c(Context context, long j11) {
        String str = j11 + ".";
        context.getSharedPreferences("routine_sdk_suspended_action_results", 0).edit().remove(str + "present").remove(str + ExtraKey.RESULT_INT.getValue()).remove(str + ExtraKey.RESULT_TYPE.getValue()).remove(str + ExtraKey.OUTPUT_PARAMS.getValue()).remove(str + ExtraKey.ERROR_MESSAGE.getValue()).remove(str + "progress_present").remove(str + "progress_percent").remove(str + "progress_status").apply();
    }

    /* JADX INFO: renamed from: a */
    public static synchronized Bundle m8653a(Context context, long j11) {
        try {
            String str = j11 + ".";
            SharedPreferences sharedPreferences = context.getSharedPreferences("routine_sdk_suspended_action_results", 0);
            if (!sharedPreferences.getBoolean(str + "present", false)) {
                return null;
            }
            Bundle bundle = new Bundle();
            bundle.putLong(ExtraKey.INSTANCE_ID.getValue(), j11);
            ExtraKey extraKey = ExtraKey.RESULT_INT;
            bundle.putInt(extraKey.getValue(), sharedPreferences.getInt(str + extraKey.getValue(), 0));
            ExtraKey extraKey2 = ExtraKey.RESULT_TYPE;
            bundle.putInt(extraKey2.getValue(), sharedPreferences.getInt(str + extraKey2.getValue(), 0));
            StringBuilder sb2 = new StringBuilder();
            sb2.append(str);
            ExtraKey extraKey3 = ExtraKey.OUTPUT_PARAMS;
            sb2.append(extraKey3.getValue());
            if (sharedPreferences.contains(sb2.toString())) {
                bundle.putString(extraKey3.getValue(), sharedPreferences.getString(str + extraKey3.getValue(), null));
            }
            StringBuilder sb3 = new StringBuilder();
            sb3.append(str);
            ExtraKey extraKey4 = ExtraKey.ERROR_MESSAGE;
            sb3.append(extraKey4.getValue());
            if (!sharedPreferences.contains(sb3.toString())) {
                return bundle;
            }
            bundle.putString(extraKey4.getValue(), sharedPreferences.getString(str + extraKey4.getValue(), null));
            return bundle;
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
