package com.samsung.android.app.smartcapture.baseutil.sep;

import android.content.ContentResolver;
import android.provider.Settings;

/* JADX INFO: loaded from: classes.dex */
public abstract class SepWrapper$Settings$System {
    /* JADX INFO: renamed from: a */
    public static int m6665a(ContentResolver contentResolver, String str, int i11) {
        return Settings.System.semGetIntForUser(contentResolver, str, i11, 0);
    }
}
