package com.samsung.android.app.smartcapture.baseutil.setting;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public abstract class SettingsLargeScreenModeHelper {
    /* JADX INFO: renamed from: a */
    public static int m6694a(Context context) {
        int i11 = context.getResources().getConfiguration().screenWidthDp;
        return (int) ((i11 > 840 ? (i11 - 840) / 2 : 10) * context.getResources().getDisplayMetrics().density);
    }
}
