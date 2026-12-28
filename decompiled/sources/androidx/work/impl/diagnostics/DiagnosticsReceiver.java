package androidx.work.impl.diagnostics;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import androidx.work.impl.workers.DiagnosticsWorker;
import java.util.List;
import mu.AbstractC7333p;
import p008a7.C0120a0;
import p008a7.C0155s;
import p578y9.AbstractC12490kf;
import p606z6.C13025a0;
import p606z6.C13027b0;
import p606z6.C13066y;
import p606z6.EnumC13048m;

/* JADX INFO: loaded from: classes.dex */
public class DiagnosticsReceiver extends BroadcastReceiver {

    /* JADX INFO: renamed from: a */
    public static final String f3466a = C13066y.m22548g("DiagnosticsRcvr");

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if (intent == null) {
            return;
        }
        C13066y c13066yM22547e = C13066y.m22547e();
        String str = f3466a;
        c13066yM22547e.m22549a(str, "Requesting diagnostics");
        try {
            C0120a0 c0120a0M22000a = AbstractC12490kf.m22000a(context);
            List listM15779i = AbstractC7333p.m15779i((C13027b0) new C13025a0(DiagnosticsWorker.class).m22539a());
            if (listM15779i.isEmpty()) {
                throw new IllegalArgumentException("enqueue needs at least one WorkRequest.");
            }
            new C0155s(c0120a0M22000a, null, EnumC13048m.KEEP, listM15779i, null).m383a();
        } catch (IllegalStateException e2) {
            C13066y.m22547e().m22552d(str, "WorkManager is not initialized", e2);
        }
    }
}
