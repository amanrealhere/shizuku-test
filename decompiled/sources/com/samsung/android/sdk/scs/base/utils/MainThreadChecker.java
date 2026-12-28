package com.samsung.android.sdk.scs.base.utils;

import android.os.Looper;

/* JADX INFO: loaded from: classes2.dex */
public class MainThreadChecker {
    public static boolean isMainThread() {
        return Looper.getMainLooper() == Looper.myLooper();
    }
}
