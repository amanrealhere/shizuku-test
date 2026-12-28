package com.samsung.android.app.smartcapture.solution.solutionadapter.image.lasso;

import android.graphics.Path;
import android.util.Log;
import bw.C1219i;
import p152fn.C4757a;

/* JADX INFO: loaded from: classes.dex */
public class SPenScrapLibraryWrapper extends BaseLassoEngineWrapper {

    /* JADX INFO: renamed from: a */
    public final C1219i f17058a = new C1219i(2);

    /* JADX INFO: renamed from: a */
    public final Path m8098a(int i11) {
        C1219i c1219i = this.f17058a;
        C4757a c4757aM2927f = c1219i.m2927f(i11);
        if (c4757aM2927f != null) {
            return c1219i.m2928h(c4757aM2927f);
        }
        Log.e("SmartClipLibrary", "Invalid Smart Clip Shape : " + i11);
        return null;
    }
}
