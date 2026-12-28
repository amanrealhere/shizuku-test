package com.samsung.android.aidrawing.common.logging;

import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/aidrawing/common/logging/PrintLogger;", "Lcom/samsung/android/aidrawing/common/logging/LoggerBase;", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
final class PrintLogger extends LoggerBase {
    @Override // com.samsung.android.aidrawing.common.logging.LoggerBase
    /* JADX INFO: renamed from: e */
    public final void mo4848e(int i11, String msg, Throwable th2) {
        AbstractC6405j.m14278f(msg, "msg");
        Object obj = th2;
        if (i11 == 1) {
            if (th2 == null) {
                obj = "";
            }
            System.out.println((Object) ("[ERROR] [AiDrawing] " + msg + " " + obj));
            return;
        }
        Object obj2 = th2;
        if (i11 == 2) {
            if (th2 == null) {
                obj2 = "";
            }
            System.out.println((Object) ("[WARN] [AiDrawing] " + msg + " " + obj2));
            return;
        }
        Object obj3 = th2;
        if (i11 == 3) {
            if (th2 == null) {
                obj3 = "";
            }
            System.out.println((Object) ("[INFO] [AiDrawing] " + msg + " " + obj3));
            return;
        }
        Object obj4 = th2;
        if (i11 != 4) {
            return;
        }
        if (th2 == null) {
            obj4 = "";
        }
        System.out.println((Object) ("[DEBUG] [AiDrawing] " + msg + " " + obj4));
    }
}
