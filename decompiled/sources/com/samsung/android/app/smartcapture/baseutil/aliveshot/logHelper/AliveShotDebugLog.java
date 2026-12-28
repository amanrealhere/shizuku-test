package com.samsung.android.app.smartcapture.baseutil.aliveshot.logHelper;

import com.samsung.android.app.smartcapture.baseutil.aliveshot.constants.AliveShotConstants;
import java.io.File;
import p004a3.AbstractC0073a;

/* JADX INFO: loaded from: classes.dex */
public abstract class AliveShotDebugLog {
    /* JADX INFO: renamed from: a */
    public static void m6189a(String str, String str2) {
        File file = new File(AliveShotConstants.f12833b);
        if (!file.exists() || file.isDirectory()) {
            return;
        }
        AbstractC0073a.m145A("d: ", str2, str);
    }
}
