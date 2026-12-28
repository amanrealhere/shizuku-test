package com.samsung.android.app.smartcapture.baseutil.sep;

import android.content.Context;
import android.os.Bundle;
import com.samsung.android.knox.SemPersonaManager;

/* JADX INFO: loaded from: classes.dex */
public abstract class SemPersonaManagerWrapper {
    /* JADX INFO: renamed from: a */
    public static Bundle m6631a(Context context) {
        return SemPersonaManager.getKnoxInfoForApp(context);
    }
}
