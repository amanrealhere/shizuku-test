package com.samsung.android.app.smartcapture.baseutil.log;

import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/baseutil/log/PrintLogger;", "Lcom/samsung/android/app/smartcapture/baseutil/log/LoggerBase;", "baseutil_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
final class PrintLogger extends LoggerBase {
    @Override // com.samsung.android.app.smartcapture.baseutil.log.LoggerBase
    /* JADX INFO: renamed from: f */
    public final void mo6496f(int i11, Exception exc, String msg) {
        AbstractC6405j.m14278f(msg, "msg");
        Object obj = exc;
        if (i11 == 1) {
            if (exc == null) {
                obj = "";
            }
            System.out.println((Object) ("[ERROR] [SmartCapture] " + msg + " " + obj));
            return;
        }
        Object obj2 = exc;
        if (i11 == 2) {
            if (exc == null) {
                obj2 = "";
            }
            System.out.println((Object) ("[WARN] [SmartCapture] " + msg + " " + obj2));
            return;
        }
        Object obj3 = exc;
        if (i11 == 3) {
            if (exc == null) {
                obj3 = "";
            }
            System.out.println((Object) ("[INFO] [SmartCapture] " + msg + " " + obj3));
            return;
        }
        Object obj4 = exc;
        if (i11 != 4) {
            return;
        }
        if (exc == null) {
            obj4 = "";
        }
        System.out.println((Object) ("[DEBUG] [SmartCapture] " + msg + " " + obj4));
    }
}
