package com.samsung.android.app.smartcapture.aiassist.controller;

import android.content.Context;
import android.widget.Toast;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.baseutil.feature.Rune;
import com.samsung.android.app.smartcapture.baseutil.log.Logger;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p474u9.AbstractC10177l0;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/ToastManager;", "", "Companion", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class ToastManager {

    /* JADX INFO: renamed from: c */
    public static final Companion f10695c = new Companion(0);

    /* JADX INFO: renamed from: d */
    public static ToastManager f10696d;

    /* JADX INFO: renamed from: a */
    public final LoggerBase f10697a;

    /* JADX INFO: renamed from: b */
    public boolean f10698b;

    @Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/ToastManager$Companion;", "", "<init>", "()V", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(int i11) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public static ToastManager m5654a(Context context) {
            AbstractC6405j.m14278f(context, "context");
            ToastManager toastManager = ToastManager.f10696d;
            if (toastManager != null) {
                return toastManager;
            }
            Context applicationContext = context.getApplicationContext();
            AbstractC6405j.m14277e(applicationContext, "getApplicationContext(...)");
            ToastManager toastManager2 = new ToastManager(applicationContext);
            ToastManager.f10695c.getClass();
            ToastManager.f10696d = toastManager2;
            return toastManager2;
        }

        private Companion() {
        }
    }

    public ToastManager(Context context) {
        Logger.f13199a.getClass();
        this.f10697a = Logger.Companion.m6513b("ToastManager");
    }

    /* JADX INFO: renamed from: a */
    public final void m5653a(Context context, String message, boolean z9) {
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(message, "message");
        LoggerBase loggerBase = this.f10697a;
        if (!z9) {
            loggerBase.mo6511c("SmartSelect is closed without showing toast", new Object[0]);
            this.f10698b = true;
        } else {
            if (this.f10698b) {
                loggerBase.mo6511c("Toast is already shown, so ignore closing toast", new Object[0]);
                return;
            }
            this.f10698b = true;
            int i11 = Rune.f13062g0 ? R.string.ai_select_closed : R.string.smart_select_closed;
            if (message.length() == 0) {
                message = AbstractC10177l0.m19439e(context, i11, "getString(...)");
            }
            loggerBase.mo6511c("Toast message was = ".concat(message), new Object[0]);
            Toast.makeText(context, message, 1).show();
        }
    }
}
