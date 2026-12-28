package com.samsung.android.app.smartcapture.solution.scheduling;

import android.content.Context;
import androidx.work.WorkerParameters;
import androidx.work.multiprocess.RemoteListenableWorker;
import com.samsung.android.app.smartcapture.baseutil.log.FileLogger;
import com.samsung.android.app.smartcapture.baseutil.log.Logger;
import java.util.LinkedHashMap;
import java.util.concurrent.Executor;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC6405j;
import p004a3.AbstractC0073a;
import p021ay.AbstractC0878d0;
import p236j7.C6115i;
import p305m7.AbstractC7230s;
import p522w9.AbstractC11267qe;
import p578y9.AbstractC12365df;
import p606z6.AbstractC13064w;
import p606z6.C13025a0;
import p606z6.C13027b0;
import p606z6.C13038h;
import p606z6.C13063v;
import p606z6.EnumC13048m;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001\bB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\t"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/scheduling/OnDemandScreenshotWorker;", "Landroidx/work/multiprocess/RemoteListenableWorker;", "Landroid/content/Context;", "context", "Landroidx/work/WorkerParameters;", "workerParams", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "Companion", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class OnDemandScreenshotWorker extends RemoteListenableWorker {

    /* JADX INFO: renamed from: g */
    public static final Companion f16944g = new Companion(0);

    /* JADX INFO: renamed from: f */
    public final FileLogger f16945f;

    @Metadata(m14255d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/scheduling/OnDemandScreenshotWorker$Companion;", "", "<init>", "()V", "", "TAG", "Ljava/lang/String;", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(int i11) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public static void m8033a(Context context) {
            AbstractC6405j.m14278f(context, "context");
            C13025a0 c13025a0 = new C13025a0(OnDemandScreenshotWorker.class);
            OnDemandScreenshotWorkerService.f16949d.getClass();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("androidx.work.impl.workers.RemoteListenableWorker.ARGUMENT_PACKAGE_NAME", context.getPackageName());
            linkedHashMap.put("androidx.work.impl.workers.RemoteListenableWorker.ARGUMENT_CLASS_NAME", OnDemandScreenshotWorkerService.class.getName());
            C13038h c13038h = new C13038h(linkedHashMap);
            AbstractC12365df.m21892c(c13038h);
            c13025a0.f48209c.f24774e = c13038h;
            AbstractC7230s.m15537b(context).m15538a("OnDemandScreenshotWorker", EnumC13048m.APPEND_OR_REPLACE, (C13027b0) c13025a0.m22539a());
        }

        private Companion() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OnDemandScreenshotWorker(Context context, WorkerParameters workerParams) {
        super(context, workerParams);
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(workerParams, "workerParams");
        this.f16945f = Logger.Companion.m6512a(Logger.f13199a, context, "OnDemandScreenshotWorker");
    }

    @Override // androidx.work.multiprocess.RemoteListenableWorker
    /* JADX INFO: renamed from: e */
    public final C6115i mo2148e() {
        C6115i c6115i = new C6115i();
        Executor executor = this.f48227b.f3448f;
        AbstractC6405j.m14277e(executor, "getBackgroundExecutor(...)");
        AbstractC0878d0.m2345C(AbstractC0878d0.m2361c(AbstractC0878d0.m2376r(executor)), null, null, new OnDemandScreenshotWorker$startRemoteWork$1(this, c6115i, null), 3);
        return c6115i;
    }

    /* JADX INFO: renamed from: f */
    public final C13063v m8032f() {
        Object objM20541a;
        FileLogger fileLogger = this.f16945f;
        fileLogger.mo6511c("doWork", new Object[0]);
        try {
            Context context = this.f48226a;
            AbstractC6405j.m14277e(context, "getApplicationContext(...)");
            ScreenshotClassifier.m8035a(new ScreenshotClassifier(context), true, true, 0L, 1, 44);
            objM20541a = Unit.f28134a;
        } catch (Throwable th2) {
            objM20541a = AbstractC11267qe.m20541a(th2);
        }
        Throwable thM14262a = Result.m14262a(objM20541a);
        if (thM14262a != null) {
            fileLogger.mo6510b(AbstractC0073a.m163o("doWork failed by ", thM14262a), new Object[0]);
        }
        return AbstractC13064w.m22545b();
    }
}
