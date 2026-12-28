package com.samsung.android.app.smartcapture.solution.scheduling;

import android.content.Intent;
import android.os.IBinder;
import android.os.Process;
import com.samsung.android.app.smartcapture.baseutil.log.Logger;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p305m7.AbstractServiceC7236y;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/scheduling/OnDemandScreenshotWorkerService;", "Lm7/y;", "<init>", "()V", "Companion", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class OnDemandScreenshotWorkerService extends AbstractServiceC7236y {

    /* JADX INFO: renamed from: d */
    public static final Companion f16949d = new Companion(0);

    /* JADX INFO: renamed from: c */
    public final LoggerBase f16950c;

    @Metadata(m14255d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/scheduling/OnDemandScreenshotWorkerService$Companion;", "", "<init>", "()V", "", "TAG", "Ljava/lang/String;", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(int i11) {
            this();
        }

        private Companion() {
        }
    }

    public OnDemandScreenshotWorkerService() {
        Logger.f13199a.getClass();
        this.f16950c = Logger.Companion.m6513b("OnDemandScreenshotWorkerService");
    }

    @Override // p305m7.AbstractServiceC7236y, android.app.Service
    public final IBinder onBind(Intent intent) {
        AbstractC6405j.m14278f(intent, "intent");
        this.f16950c.mo6511c("onBind", new Object[0]);
        return super.onBind(intent);
    }

    @Override // p305m7.AbstractServiceC7236y, android.app.Service
    public final void onCreate() {
        this.f16950c.mo6511c("onCreate", new Object[0]);
        super.onCreate();
    }

    @Override // android.app.Service
    public final void onDestroy() {
        this.f16950c.mo6511c("onDestroy", new Object[0]);
        super.onDestroy();
        Process.killProcess(Process.myPid());
    }

    @Override // android.app.Service
    public final boolean onUnbind(Intent intent) {
        this.f16950c.mo6511c("onUnbind", new Object[0]);
        return super.onUnbind(intent);
    }
}
