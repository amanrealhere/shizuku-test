package com.samsung.android.app.smartcapture.pinscreen.observer;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import com.samsung.android.app.smartcapture.pinscreen.controller.PinScreenController;
import com.samsung.android.app.smartcapture.pinscreen.controller.PinUiController;
import com.samsung.android.app.smartcapture.pinscreen.util.PinLogger;
import com.samsung.android.app.smartcapture.pinscreen.util.PinLoggerImpl;
import com.samsung.android.app.smartcapture.pinscreen.util.PinScreenUtils;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC6405j;
import p004a3.AbstractC0073a;
import p127eq.C4291c;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/pinscreen/observer/PinBroadcastReceiver;", "Landroid/content/BroadcastReceiver;", "", "Companion", "pinscreen_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class PinBroadcastReceiver extends BroadcastReceiver {

    /* JADX INFO: renamed from: a */
    public final Context f13791a;

    /* JADX INFO: renamed from: b */
    public final PinScreenController f13792b;

    /* JADX INFO: renamed from: c */
    public final Function0 f13793c;

    /* JADX INFO: renamed from: d */
    public final C4291c f13794d;

    /* JADX INFO: renamed from: e */
    public final PinLoggerImpl f13795e;

    /* JADX INFO: renamed from: f */
    public int f13796f;

    @Metadata(m14255d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\t"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/pinscreen/observer/PinBroadcastReceiver$Companion;", "", "<init>", "()V", "TAG", "", "ACTION_SECURE_FOLDER_TURNED_OFF", "ACTION_ENTER_CONTENTS_TO_WINDOW", "ACTION_DEMO_RESET_START", "pinscreen_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(int i11) {
            this();
        }

        private Companion() {
        }
    }

    static {
        new Companion(0);
    }

    public PinBroadcastReceiver(Context context, PinScreenController pinScreenController, Function0 stopServiceCallback, C4291c c4291c) {
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(stopServiceCallback, "stopServiceCallback");
        this.f13791a = context;
        this.f13792b = pinScreenController;
        this.f13793c = stopServiceCallback;
        this.f13794d = c4291c;
        PinLogger.f13827a.getClass();
        this.f13795e = PinLogger.Companion.m6994a("PinBroadcastReceiver");
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        String action;
        String stringExtra;
        String str = "";
        if (intent == null || (action = intent.getAction()) == null) {
            action = "";
        }
        if (intent != null && (stringExtra = intent.getStringExtra("reason")) != null) {
            str = stringExtra;
        }
        this.f13795e.mo6511c(AbstractC0073a.m162n("onReceive action: ", action, " reason: ", str), new Object[0]);
        if ("com.samsung.android.action.START_DOCK_OR_HOME".equals(action) || ("android.intent.action.CLOSE_SYSTEM_DIALOGS".equals(action) && ("recentapps".equals(str) || "homekey".equals(str)))) {
            this.f13794d.invoke();
            PinScreenUtils.m6996b(this.f13791a);
            return;
        }
        if (("com.samsung.knox.securefolder.INTENT_ACTION_CONTAINER_FINISH".equals(action) && DeviceUtils.m6331o0(this.f13796f)) || "com.samsung.sea.rm.DEMO_RESET_STARTED".equals(action)) {
            this.f13793c.invoke();
            return;
        }
        if ("com.samsung.android.action.ENTER_CONTENTS_TO_WINDOW".equals(action)) {
            HashMap map = this.f13792b.f13597V1;
            if (map == null) {
                AbstractC6405j.m14283k("pinUiControllerMap");
                throw null;
            }
            Iterator it = map.entrySet().iterator();
            while (it.hasNext()) {
                ((PinUiController) ((Map.Entry) it.next()).getValue()).f13617f.f13766r = true;
            }
        }
    }
}
