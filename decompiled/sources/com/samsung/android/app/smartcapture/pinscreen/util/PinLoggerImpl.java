package com.samsung.android.app.smartcapture.pinscreen.util;

import android.util.Log;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/pinscreen/util/PinLoggerImpl;", "Lcom/samsung/android/app/smartcapture/baseutil/log/LoggerBase;", "pinscreen_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class PinLoggerImpl extends LoggerBase {

    /* JADX INFO: renamed from: d */
    public final String f13828d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PinLoggerImpl(String tag) {
        super(4, tag);
        AbstractC6405j.m14278f(tag, "tag");
        this.f13828d = "SmartCapture@Pin";
    }

    @Override // com.samsung.android.app.smartcapture.baseutil.log.LoggerBase
    /* JADX INFO: renamed from: f */
    public final void mo6496f(int i11, Exception exc, String msg) {
        AbstractC6405j.m14278f(msg, "msg");
        String str = this.f13828d;
        if (i11 == 1) {
            Log.e(str, msg, exc);
            return;
        }
        if (i11 == 2) {
            Log.w(str, msg, exc);
        } else if (i11 == 3) {
            Log.i(str, msg, exc);
        } else {
            if (i11 != 4) {
                return;
            }
            Log.d(str, msg, exc);
        }
    }
}
