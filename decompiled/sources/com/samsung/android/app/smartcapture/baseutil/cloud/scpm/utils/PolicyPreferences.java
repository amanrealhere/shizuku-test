package com.samsung.android.app.smartcapture.baseutil.cloud.scpm.utils;

import android.content.Context;
import android.content.SharedPreferences;
import com.samsung.android.app.smartcapture.baseutil.cloud.scpm.policy.PolicyInfo;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p474u9.AbstractC10177l0;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/baseutil/cloud/scpm/utils/PolicyPreferences;", "", "<init>", "()V", "baseutil_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class PolicyPreferences {

    /* JADX INFO: renamed from: a */
    public static final PolicyPreferences f12909a = new PolicyPreferences();

    private PolicyPreferences() {
    }

    /* JADX INFO: renamed from: a */
    public static void m6251a(Context context) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("scpm_policy_pref", 0);
        AbstractC6405j.m14275c(sharedPreferences);
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        editorEdit.clear();
        editorEdit.apply();
    }

    /* JADX INFO: renamed from: b */
    public static String m6252b(Context context) {
        return String.valueOf(context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName);
    }

    /* JADX INFO: renamed from: c */
    public static String m6253c(PolicyInfo policyInfo, Context context) {
        AbstractC6405j.m14278f(policyInfo, "policyInfo");
        return AbstractC10177l0.m19442h(context.getFilesDir().getPath(), "/", policyInfo.getFileName());
    }

    /* JADX INFO: renamed from: d */
    public static void m6254d(Context context, Set mutableSet) {
        AbstractC6405j.m14278f(mutableSet, "mutableSet");
        SharedPreferences.Editor editorEdit = context.getSharedPreferences("scpm_policy_pref", 0).edit();
        AbstractC6405j.m14277e(editorEdit, "edit(...)");
        editorEdit.putStringSet("scpm_registered_policies", mutableSet);
        editorEdit.apply();
        editorEdit.commit();
    }
}
