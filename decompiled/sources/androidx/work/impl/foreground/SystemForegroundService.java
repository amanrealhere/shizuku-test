package androidx.work.impl.foreground;

import android.app.NotificationManager;
import android.content.Intent;
import android.text.TextUtils;
import androidx.lifecycle.AbstractServiceC0575z;
import java.util.Map;
import java.util.UUID;
import p005a4.RunnableC0089a;
import p008a7.C0120a0;
import p008a7.C0143m;
import p170g7.C5090b;
import p187h7.C5342k;
import p213i7.RunnableC5656j;
import p606z6.C13050n;
import p606z6.C13066y;

/* JADX INFO: loaded from: classes.dex */
public class SystemForegroundService extends AbstractServiceC0575z {

    /* JADX INFO: renamed from: e */
    public static final String f3467e = C13066y.m22548g("SystemFgService");

    /* JADX INFO: renamed from: b */
    public boolean f3468b;

    /* JADX INFO: renamed from: c */
    public C5090b f3469c;

    /* JADX INFO: renamed from: d */
    public NotificationManager f3470d;

    /* JADX INFO: renamed from: a */
    public final void m2147a() {
        this.f3470d = (NotificationManager) getApplicationContext().getSystemService("notification");
        C5090b c5090b = new C5090b(getApplicationContext());
        this.f3469c = c5090b;
        if (c5090b.f23928L != null) {
            C13066y.m22547e().m22551c(C5090b.f23926M, "A callback already exists.");
        } else {
            c5090b.f23928L = this;
        }
    }

    @Override // androidx.lifecycle.AbstractServiceC0575z, android.app.Service
    public final void onCreate() {
        super.onCreate();
        m2147a();
    }

    @Override // androidx.lifecycle.AbstractServiceC0575z, android.app.Service
    public final void onDestroy() {
        super.onDestroy();
        this.f3469c.m12549e();
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i11, int i12) {
        super.onStartCommand(intent, i11, i12);
        boolean z9 = this.f3468b;
        String str = f3467e;
        if (z9) {
            C13066y.m22547e().m22553f(str, "Re-initializing SystemForegroundService after a request to shut-down.");
            this.f3469c.m12549e();
            m2147a();
            this.f3468b = false;
        }
        if (intent == null) {
            return 3;
        }
        C5090b c5090b = this.f3469c;
        c5090b.getClass();
        String str2 = C5090b.f23926M;
        String action = intent.getAction();
        if ("ACTION_START_FOREGROUND".equals(action)) {
            C13066y.m22547e().m22553f(str2, "Started foreground service " + intent);
            c5090b.f23930b.m2228N(new RunnableC0089a(14, c5090b, intent.getStringExtra("KEY_WORKSPEC_ID"), false));
            c5090b.m12548d(intent);
            return 3;
        }
        if ("ACTION_NOTIFY".equals(action)) {
            c5090b.m12548d(intent);
            return 3;
        }
        if ("ACTION_CANCEL_WORK".equals(action)) {
            C13066y.m22547e().m22553f(str2, "Stopping foreground work for " + intent);
            String stringExtra = intent.getStringExtra("KEY_WORKSPEC_ID");
            if (stringExtra == null || TextUtils.isEmpty(stringExtra)) {
                return 3;
            }
            c5090b.f23929a.m344c(UUID.fromString(stringExtra));
            return 3;
        }
        if (!"ACTION_STOP_FOREGROUND".equals(action)) {
            return 3;
        }
        C13066y.m22547e().m22553f(str2, "Stopping foreground service");
        SystemForegroundService systemForegroundService = c5090b.f23928L;
        if (systemForegroundService == null) {
            return 3;
        }
        systemForegroundService.f3468b = true;
        C13066y.m22547e().m22549a(str, "Shutting down.");
        systemForegroundService.stopForeground(true);
        systemForegroundService.stopSelf(i12);
        return 3;
    }

    @Override // android.app.Service
    public final void onTimeout(int i11) {
    }

    public final void onTimeout(int i11, int i12) {
        C5090b c5090b = this.f3469c;
        c5090b.getClass();
        C13066y.m22547e().m22553f(C5090b.f23926M, "Foreground service timed out, FGS type: " + i12);
        for (Map.Entry entry : c5090b.f23933e.entrySet()) {
            if (((C13050n) entry.getValue()).f48205b == i12) {
                C5342k c5342k = (C5342k) entry.getKey();
                C0120a0 c0120a0 = c5090b.f23929a;
                c0120a0.f316d.m2228N(new RunnableC5656j(c0120a0.f318f, new C0143m(c5342k), true, -128));
            }
        }
        SystemForegroundService systemForegroundService = c5090b.f23928L;
        if (systemForegroundService != null) {
            systemForegroundService.f3468b = true;
            C13066y.m22547e().m22549a(f3467e, "Shutting down.");
            systemForegroundService.stopForeground(true);
            systemForegroundService.stopSelf(i11);
        }
    }
}
