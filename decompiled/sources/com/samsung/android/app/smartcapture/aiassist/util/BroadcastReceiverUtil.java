package com.samsung.android.app.smartcapture.aiassist.util;

import android.content.Context;
import android.hardware.display.DisplayManager;
import com.samsung.android.app.smartcapture.aiassist.controller.AiAssistSmartSelectActivity;
import com.samsung.android.app.smartcapture.aiassist.receiver.LangPackDownloadReceiver;
import com.samsung.android.app.smartcapture.aiassist.receiver.SmartSelectCloseReceiver;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import com.samsung.android.app.smartcapture.baseutil.log.Logger;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/util/BroadcastReceiverUtil;", "", "<init>", "()V", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class BroadcastReceiverUtil {

    /* JADX INFO: renamed from: a */
    public static final BroadcastReceiverUtil f12421a = new BroadcastReceiverUtil();

    /* JADX INFO: renamed from: b */
    public static final LoggerBase f12422b;

    static {
        Logger.f13199a.getClass();
        f12422b = Logger.Companion.m6513b("BroadcastReceiverUtil");
    }

    private BroadcastReceiverUtil() {
    }

    /* JADX INFO: renamed from: a */
    public static void m6072a(Context context, DisplayManager.DisplayListener displayListener) {
        AbstractC6405j.m14278f(displayListener, "displayListener");
        if (DeviceUtils.m6341t0()) {
            f12422b.m6514d("registerDisplayListener for foldable dual display", new Object[0]);
            Object systemService = context.getSystemService("display");
            AbstractC6405j.m14276d(systemService, "null cannot be cast to non-null type android.hardware.display.DisplayManager");
            ((DisplayManager) systemService).registerDisplayListener(displayListener, null);
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m6073b(Context context, DisplayManager.DisplayListener displayListener) {
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(displayListener, "displayListener");
        if (DeviceUtils.m6341t0()) {
            Object systemService = context.getSystemService("display");
            AbstractC6405j.m14276d(systemService, "null cannot be cast to non-null type android.hardware.display.DisplayManager");
            ((DisplayManager) systemService).unregisterDisplayListener(displayListener);
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m6074c(AiAssistSmartSelectActivity context, DisplayManager.DisplayListener displayListener, SmartSelectCloseReceiver smartSelectCloseReceiver, LangPackDownloadReceiver langPackDownloadReceiver) {
        LoggerBase loggerBase = f12422b;
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(displayListener, "displayListener");
        AbstractC6405j.m14278f(smartSelectCloseReceiver, "smartSelectCloseReceiver");
        AbstractC6405j.m14278f(langPackDownloadReceiver, "langPackDownloadReceiver");
        m6073b(context, displayListener);
        try {
            context.unregisterReceiver(smartSelectCloseReceiver);
        } catch (IllegalArgumentException unused) {
            loggerBase.m6514d("IllegalArgumentException is occurred during unregister smartSelectCloseReceiver.", new Object[0]);
        }
        try {
            context.unregisterReceiver(langPackDownloadReceiver);
        } catch (IllegalArgumentException unused2) {
            loggerBase.m6514d("IllegalArgumentException is occurred during unregister languagePackDownloadReceiver.", new Object[0]);
        }
    }
}
