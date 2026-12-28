package com.samsung.android.sdk.routines.p070v3.data;

/* JADX INFO: loaded from: classes2.dex */
public final class ActionProgress {
    public final Integer percent;
    public final String status;

    public ActionProgress(int percent, String status) {
        if (percent < 0 || percent > 100) {
            throw new IllegalArgumentException("percent must be between 0 and 100");
        }
        this.percent = Integer.valueOf(percent);
        this.status = status;
    }

    public static ActionProgress indeterminate(String status) {
        return new ActionProgress(status);
    }

    public ActionProgress(String str) {
        this.percent = null;
        this.status = str;
    }
}
