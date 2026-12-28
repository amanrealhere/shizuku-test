package androidx.work.impl.background.systemalarm;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import p008a7.C0120a0;
import p606z6.C13066y;

/* JADX INFO: loaded from: classes.dex */
public class RescheduleReceiver extends BroadcastReceiver {

    /* JADX INFO: renamed from: a */
    public static final String f3460a = C13066y.m22548g("RescheduleReceiver");

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        C13066y.m22547e().m22549a(f3460a, "Received intent " + intent);
        try {
            C0120a0 c0120a0M341d = C0120a0.m341d(context);
            BroadcastReceiver.PendingResult pendingResultGoAsync = goAsync();
            c0120a0M341d.getClass();
            synchronized (C0120a0.f312o) {
                try {
                    BroadcastReceiver.PendingResult pendingResult = c0120a0M341d.f321i;
                    if (pendingResult != null) {
                        pendingResult.finish();
                    }
                    c0120a0M341d.f321i = pendingResultGoAsync;
                    if (c0120a0M341d.f320h) {
                        pendingResultGoAsync.finish();
                        c0120a0M341d.f321i = null;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        } catch (IllegalStateException e2) {
            C13066y.m22547e().m22552d(f3460a, "Cannot reschedule jobs. WorkManager needs to be initialized via a ContentProvider#onCreate() or an Application#onCreate().", e2);
        }
    }
}
