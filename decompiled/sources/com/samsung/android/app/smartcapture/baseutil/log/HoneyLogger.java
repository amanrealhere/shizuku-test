package com.samsung.android.app.smartcapture.baseutil.log;

import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0016\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/baseutil/log/HoneyLogger;", "Lcom/samsung/android/app/smartcapture/baseutil/log/LoggerBase;", "baseutil_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public class HoneyLogger extends LoggerBase {
    @Override // com.samsung.android.app.smartcapture.baseutil.log.LoggerBase
    /* JADX INFO: renamed from: f */
    public final void mo6496f(int i11, Exception exc, String msg) {
        AbstractC6405j.m14278f(msg, "msg");
        if (i11 == 1) {
            android.util.Log.e("SmartCapture", msg, exc);
            return;
        }
        if (i11 == 2) {
            android.util.Log.w("SmartCapture", msg, exc);
        } else if (i11 == 3) {
            android.util.Log.i("SmartCapture", msg, exc);
        } else {
            if (i11 != 4) {
                return;
            }
            android.util.Log.d("SmartCapture", msg, exc);
        }
    }
}
