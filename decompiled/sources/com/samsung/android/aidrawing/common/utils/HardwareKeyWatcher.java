package com.samsung.android.aidrawing.common.utils;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.samsung.android.aidrawing.application.DrawingActivity;
import com.samsung.android.aidrawing.common.logging.Logger;
import com.samsung.android.aidrawing.common.logging.LoggerBase;
import com.samsung.android.aidrawing.view.rootview.RootViewHardwareListener;
import com.samsung.android.aidrawing.view.rootview.RootViewHardwareListener$hardwareKeyWatcher$1$1;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p004a3.AbstractC0073a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, m14256d2 = {"Lcom/samsung/android/aidrawing/common/utils/HardwareKeyWatcher;", "", "InnerReceiver", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class HardwareKeyWatcher {

    /* JADX INFO: renamed from: a */
    public final DrawingActivity f8727a;

    /* JADX INFO: renamed from: b */
    public final LoggerBase f8728b;

    /* JADX INFO: renamed from: c */
    public final IntentFilter f8729c;

    /* JADX INFO: renamed from: d */
    public RootViewHardwareListener$hardwareKeyWatcher$1$1 f8730d;

    /* JADX INFO: renamed from: e */
    public InnerReceiver f8731e;

    /* JADX INFO: renamed from: f */
    public boolean f8732f;

    @Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0080\u0004\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/aidrawing/common/utils/HardwareKeyWatcher$InnerReceiver;", "Landroid/content/BroadcastReceiver;", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public final class InnerReceiver extends BroadcastReceiver {

        /* JADX INFO: renamed from: a */
        public final String f8733a = "reason";

        /* JADX INFO: renamed from: b */
        public final String f8734b = "recentapps";

        /* JADX INFO: renamed from: c */
        public final String f8735c = "homekey";

        public InnerReceiver() {
        }

        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) throws IOException {
            AbstractC6405j.m14278f(context, "context");
            AbstractC6405j.m14278f(intent, "intent");
            String action = intent.getAction();
            if (AbstractC6405j.m14274b(action, "android.intent.action.CLOSE_SYSTEM_DIALOGS")) {
                String stringExtra = intent.getStringExtra(this.f8733a);
                HardwareKeyWatcher hardwareKeyWatcher = HardwareKeyWatcher.this;
                hardwareKeyWatcher.f8728b.m4850a(AbstractC0073a.m162n("HardwareKeyWatcher action:", action, ", reason:", stringExtra), new Object[0]);
                RootViewHardwareListener$hardwareKeyWatcher$1$1 rootViewHardwareListener$hardwareKeyWatcher$1$1 = hardwareKeyWatcher.f8730d;
                if (rootViewHardwareListener$hardwareKeyWatcher$1$1 != null) {
                    RootViewHardwareListener rootViewHardwareListener = rootViewHardwareListener$hardwareKeyWatcher$1$1.f9770a;
                    if (AbstractC6405j.m14274b(stringExtra, this.f8735c)) {
                        rootViewHardwareListener.f9768a.m4853d("onHomePressed()", new Object[0]);
                    } else if (AbstractC6405j.m14274b(stringExtra, this.f8734b)) {
                        rootViewHardwareListener.f9768a.m4853d("onRecentAppsPressed", new Object[0]);
                    }
                }
            }
        }
    }

    public HardwareKeyWatcher(DrawingActivity drawingActivity) {
        this.f8727a = drawingActivity;
        Logger.f8663a.getClass();
        this.f8728b = Logger.Companion.m4849a("HardwareKeyWatcher");
        IntentFilter intentFilter = new IntentFilter("android.intent.action.CLOSE_SYSTEM_DIALOGS");
        intentFilter.setPriority(1000);
        this.f8729c = intentFilter;
    }
}
