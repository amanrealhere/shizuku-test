package com.samsung.android.aidrawing.common.utils;

import android.os.Handler;
import com.samsung.android.aidrawing.common.flow.FlowFactory;
import com.samsung.android.aidrawing.common.flow.share.FlowEvent;
import com.samsung.android.aidrawing.common.flow.share.SharedFlowDelegate;
import com.samsung.android.aidrawing.common.logging.Logger;
import com.samsung.android.aidrawing.common.logging.LoggerBase;
import com.samsung.android.view.SemWindowManager;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p004a3.AbstractC0073a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/aidrawing/common/utils/FoldStateWatcher;", "", "<init>", "()V", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class FoldStateWatcher {

    /* JADX INFO: renamed from: a */
    public static final FoldStateWatcher f8722a = new FoldStateWatcher();

    /* JADX INFO: renamed from: b */
    public static final LoggerBase f8723b;

    /* JADX INFO: renamed from: c */
    public static String f8724c;

    /* JADX INFO: renamed from: d */
    public static boolean f8725d;

    /* JADX INFO: renamed from: e */
    public static final FoldStateWatcher$foldStateListener$1 f8726e;

    /* JADX WARN: Type inference failed for: r0v5, types: [com.samsung.android.aidrawing.common.utils.FoldStateWatcher$foldStateListener$1] */
    static {
        Logger.f8663a.getClass();
        f8723b = Logger.Companion.m4849a("FoldStateWatcher");
        f8724c = "Initialized";
        f8726e = new SemWindowManager.FoldStateListener() { // from class: com.samsung.android.aidrawing.common.utils.FoldStateWatcher$foldStateListener$1
            public final void onFoldStateChanged(boolean z9) {
                FoldStateWatcher.f8723b.m4853d(AbstractC0073a.m164p("onFoldStateChanged - isFolded:", z9), new Object[0]);
                FlowFactory.f8474a.getClass();
                FlowFactory.f8475b.f8631P.m4835p(z9);
                if (AbstractC6405j.m14274b(FoldStateWatcher.f8724c, "Initialized")) {
                    FoldStateWatcher.f8724c = String.valueOf(z9);
                    return;
                }
                FoldStateWatcher.f8724c = String.valueOf(z9);
                SharedFlowDelegate sharedFlowDelegate = FlowFactory.f8476c;
                sharedFlowDelegate.f8552d.m4809a(FlowEvent.FinishDrawingPad.f8488a, "");
                sharedFlowDelegate.f8552d.m4809a(FlowEvent.KillProcess.f8498a, "");
            }

            public final void onTableModeChanged(boolean z9) {
            }
        };
    }

    private FoldStateWatcher() {
    }

    /* JADX INFO: renamed from: a */
    public static void m4898a() {
        if (f8725d) {
            return;
        }
        SemWindowManager.getInstance().registerFoldStateListener(f8726e, (Handler) null);
        f8725d = true;
    }
}
