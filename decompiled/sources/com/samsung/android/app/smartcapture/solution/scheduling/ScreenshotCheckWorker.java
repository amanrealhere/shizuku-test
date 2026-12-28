package com.samsung.android.app.smartcapture.solution.scheduling;

import android.content.Context;
import androidx.room.ExecutorC0625a1;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import androidx.work.multiprocess.RemoteWorkManagerClient;
import com.samsung.android.app.smartcapture.baseutil.developermenu.ConfigurationRepository;
import com.samsung.android.app.smartcapture.baseutil.log.FileLogger;
import com.samsung.android.app.smartcapture.baseutil.log.Logger;
import java.time.Duration;
import java.util.Collections;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC6405j;
import p008a7.C0120a0;
import p008a7.C0155s;
import p234j5.C6099a;
import p305m7.AbstractC7230s;
import p522w9.AbstractC11154kf;
import p522w9.AbstractC11267qe;
import p578y9.AbstractC12365df;
import p606z6.AbstractC13064w;
import p606z6.C13025a0;
import p606z6.C13027b0;
import p606z6.C13038h;
import p606z6.C13041i0;
import p606z6.C13043j0;
import p606z6.C13063v;
import p606z6.EnumC13046l;
import p606z6.EnumC13048m;
import ru.EnumC9174a;
import su.AbstractC9529c;
import tm.C9809a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001\bB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\t"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/scheduling/ScreenshotCheckWorker;", "Landroidx/work/Worker;", "Landroid/content/Context;", "context", "Landroidx/work/WorkerParameters;", "workerParams", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "Companion", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class ScreenshotCheckWorker extends Worker {

    /* JADX INFO: renamed from: f */
    public static final Companion f16951f = new Companion(0);

    /* JADX INFO: renamed from: e */
    public final FileLogger f16952e;

    @Metadata(m14255d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006¨\u0006\b"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/scheduling/ScreenshotCheckWorker$Companion;", "", "<init>", "()V", "", "TAG", "Ljava/lang/String;", "UNIQUE_WORK_NAME", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(int i11) {
            this();
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        /* JADX INFO: renamed from: a */
        public final Object m8034a(Context context, AbstractC9529c abstractC9529c) {
            ScreenshotCheckWorker$Companion$registerScreenshotWorker$1 screenshotCheckWorker$Companion$registerScreenshotWorker$1;
            if (abstractC9529c instanceof ScreenshotCheckWorker$Companion$registerScreenshotWorker$1) {
                screenshotCheckWorker$Companion$registerScreenshotWorker$1 = (ScreenshotCheckWorker$Companion$registerScreenshotWorker$1) abstractC9529c;
                int i11 = screenshotCheckWorker$Companion$registerScreenshotWorker$1.f16953H;
                if ((i11 & Integer.MIN_VALUE) != 0) {
                    screenshotCheckWorker$Companion$registerScreenshotWorker$1.f16953H = i11 - Integer.MIN_VALUE;
                } else {
                    screenshotCheckWorker$Companion$registerScreenshotWorker$1 = new ScreenshotCheckWorker$Companion$registerScreenshotWorker$1(this, abstractC9529c);
                }
            } else {
                screenshotCheckWorker$Companion$registerScreenshotWorker$1 = new ScreenshotCheckWorker$Companion$registerScreenshotWorker$1(this, abstractC9529c);
            }
            Object obj = screenshotCheckWorker$Companion$registerScreenshotWorker$1.f16955f;
            EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
            int i12 = screenshotCheckWorker$Companion$registerScreenshotWorker$1.f16953H;
            if (i12 == 0) {
                AbstractC11267qe.m20542b(obj);
                ConfigurationRepository configurationRepository = ConfigurationRepository.f12930a;
                screenshotCheckWorker$Companion$registerScreenshotWorker$1.f16954e = context;
                screenshotCheckWorker$Companion$registerScreenshotWorker$1.f16953H = 1;
                if (configurationRepository.m6270b(screenshotCheckWorker$Companion$registerScreenshotWorker$1) == enumC9174a) {
                    return enumC9174a;
                }
            } else {
                if (i12 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                context = screenshotCheckWorker$Companion$registerScreenshotWorker$1.f16954e;
                AbstractC11267qe.m20542b(obj);
            }
            Duration durationOfMinutes = Duration.ofMinutes(15L);
            AbstractC6405j.m14277e(durationOfMinutes, "ofMinutes(...)");
            C13041i0 c13041i0 = new C13041i0(ScreenshotCheckWorker.class);
            c13041i0.f48209c.m12823d(durationOfMinutes.toMillis());
            ScreenshotWorker.f16959g.getClass();
            C13043j0 c13043j0 = (C13043j0) ((C13041i0) c13041i0.m22541e(ScreenshotWorker.Companion.m8043a())).m22539a();
            AbstractC7230s abstractC7230sM15537b = AbstractC7230s.m15537b(context);
            EnumC13046l enumC13046l = EnumC13046l.CANCEL_AND_REENQUEUE;
            RemoteWorkManagerClient remoteWorkManagerClient = (RemoteWorkManagerClient) abstractC7230sM15537b;
            ExecutorC0625a1 executorC0625a1 = remoteWorkManagerClient.f3482d;
            if (enumC13046l == EnumC13046l.UPDATE) {
                AbstractC11154kf.m20447a(remoteWorkManagerClient.m2150d(new C6099a(6, c13043j0)), RemoteWorkManagerClient.f3478k, executorC0625a1);
            } else {
                C0120a0 c0120a0 = remoteWorkManagerClient.f3481c;
                c0120a0.getClass();
                AbstractC11154kf.m20447a(remoteWorkManagerClient.m2150d(new C9809a(27, new C0155s(c0120a0, "ScreenshotWorker", enumC13046l == EnumC13046l.KEEP ? EnumC13048m.KEEP : EnumC13048m.REPLACE, Collections.singletonList(c13043j0), null))), RemoteWorkManagerClient.f3478k, executorC0625a1);
            }
            return Unit.f28134a;
        }

        private Companion() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScreenshotCheckWorker(Context context, WorkerParameters workerParams) {
        super(context, workerParams);
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(workerParams, "workerParams");
        this.f16952e = Logger.Companion.m6512a(Logger.f13199a, context, "ScreenshotCheckWorker");
    }

    @Override // androidx.work.Worker
    /* JADX INFO: renamed from: e */
    public final C13063v mo2136e() {
        Object objM20541a;
        Context context = this.f48226a;
        FileLogger fileLogger = this.f16952e;
        fileLogger.mo6511c("doWork", new Object[0]);
        try {
            AbstractC6405j.m14277e(context, "getApplicationContext(...)");
            ScreenshotClassifier screenshotClassifier = new ScreenshotClassifier(context);
            objM20541a = Boolean.valueOf(!screenshotClassifier.m8039d(context, screenshotClassifier.m8038c(context), false, 1).isEmpty());
        } catch (Throwable th2) {
            objM20541a = AbstractC11267qe.m20541a(th2);
        }
        Throwable thM14262a = Result.m14262a(objM20541a);
        if (thM14262a != null) {
            fileLogger.mo6510b("pre-check failed by " + thM14262a + ", falling back to ScreenshotWorker", new Object[0]);
            objM20541a = Boolean.TRUE;
        }
        if (((Boolean) objM20541a).booleanValue()) {
            fileLogger.mo6511c("unclassified media exists, enqueueing ScreenshotWorker", new Object[0]);
            ScreenshotWorker.Companion companion = ScreenshotWorker.f16959g;
            AbstractC6405j.m14277e(context, "getApplicationContext(...)");
            companion.getClass();
            C13025a0 c13025a0 = (C13025a0) new C13025a0(ScreenshotWorker.class).m22541e(ScreenshotWorker.Companion.m8043a());
            ScreenshotWorkerService.f16965d.getClass();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("androidx.work.impl.workers.RemoteListenableWorker.ARGUMENT_PACKAGE_NAME", context.getPackageName());
            linkedHashMap.put("androidx.work.impl.workers.RemoteListenableWorker.ARGUMENT_CLASS_NAME", ScreenshotWorkerService.class.getName());
            C13038h c13038h = new C13038h(linkedHashMap);
            AbstractC12365df.m21892c(c13038h);
            c13025a0.f48209c.f24774e = c13038h;
            AbstractC7230s.m15537b(context).m15538a("ScreenshotWorkerOneTime", EnumC13048m.KEEP, (C13027b0) c13025a0.m22539a());
        } else {
            fileLogger.mo6511c("no unclassified media, skipping ScreenshotWorker", new Object[0]);
        }
        return AbstractC13064w.m22545b();
    }
}
