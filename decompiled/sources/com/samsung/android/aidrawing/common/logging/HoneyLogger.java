package com.samsung.android.aidrawing.common.logging;

import android.util.Log;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0016\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/aidrawing/common/logging/HoneyLogger;", "Lcom/samsung/android/aidrawing/common/logging/LoggerBase;", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public class HoneyLogger extends LoggerBase {
    @Override // com.samsung.android.aidrawing.common.logging.LoggerBase
    /* JADX INFO: renamed from: e */
    public final void mo4848e(int i11, String msg, Throwable th2) {
        AbstractC6405j.m14278f(msg, "msg");
        if (i11 == 1) {
            Log.e("AiDrawing", msg, th2);
            return;
        }
        if (i11 == 2) {
            Log.w("AiDrawing", msg, th2);
        } else if (i11 == 3) {
            Log.i("AiDrawing", msg, th2);
        } else {
            if (i11 != 4) {
                return;
            }
            Log.d("AiDrawing", msg, th2);
        }
    }
}
