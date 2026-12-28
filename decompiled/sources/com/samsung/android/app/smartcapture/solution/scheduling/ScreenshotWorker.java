package com.samsung.android.app.smartcapture.solution.scheduling;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.work.WorkerParameters;
import androidx.work.multiprocess.RemoteListenableWorker;
import com.samsung.android.app.smartcapture.baseutil.cloud.scsp.ScspManager;
import com.samsung.android.app.smartcapture.baseutil.developermenu.ConfigurationRepository;
import com.samsung.android.app.smartcapture.baseutil.log.FileLogger;
import com.samsung.android.app.smartcapture.baseutil.log.Logger;
import com.samsung.android.app.smartcapture.datastore.Configuration;
import com.samsung.android.app.smartcapture.solution.provisioning.resource.SolutionResource;
import com.samsung.android.app.smartcapture.solution.provisioning.resource.SolutionResourceKt;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7332o;
import mu.C7339v;
import p004a3.AbstractC0073a;
import p021ay.AbstractC0878d0;
import p213i7.C5652f;
import p236j7.C6115i;
import p522w9.AbstractC11267qe;
import p606z6.AbstractC13064w;
import p606z6.C13032e;
import p606z6.C13063v;
import p606z6.EnumC13067z;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001\bB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\t"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/scheduling/ScreenshotWorker;", "Landroidx/work/multiprocess/RemoteListenableWorker;", "Landroid/content/Context;", "context", "Landroidx/work/WorkerParameters;", "workerParams", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "Companion", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class ScreenshotWorker extends RemoteListenableWorker {

    /* JADX INFO: renamed from: g */
    public static final Companion f16959g = new Companion(0);

    /* JADX INFO: renamed from: h */
    public static final long f16960h = TimeUnit.MINUTES.toMillis(9);

    /* JADX INFO: renamed from: f */
    public final FileLogger f16961f;

    @Metadata(m14255d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u000b8\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u000e\u0010\rR\u0014\u0010\u000f\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\u0006¨\u0006\u0010"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/scheduling/ScreenshotWorker$Companion;", "", "<init>", "()V", "", "TAG", "Ljava/lang/String;", "LATEST_END_TIME", "", "LIMIT_COUNT", "I", "", "LIMIT_TIME", "J", "INTERVAL_MINUTES", "ONE_TIME_WORK_NAME", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(int i11) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public static C13032e m8043a() {
            ConfigurationRepository.f12930a.getClass();
            return ConfigurationRepository.m6266d().m6776Q().m6905w0() ? new C13032e(new C5652f(null), EnumC13067z.NOT_REQUIRED, false, false, false, false, -1L, -1L, AbstractC7332o.m15711A0(new LinkedHashSet())) : new C13032e(new C5652f(null), EnumC13067z.NOT_REQUIRED, true, true, true, true, -1L, -1L, AbstractC7332o.m15711A0(new LinkedHashSet()));
        }

        private Companion() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScreenshotWorker(Context context, WorkerParameters workerParams) {
        super(context, workerParams);
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(workerParams, "workerParams");
        this.f16961f = Logger.Companion.m6512a(Logger.f13199a, context, "ScreenshotWorker");
    }

    @Override // androidx.work.multiprocess.RemoteListenableWorker
    /* JADX INFO: renamed from: e */
    public final C6115i mo2148e() {
        C6115i c6115i = new C6115i();
        Executor executor = this.f48227b.f3448f;
        AbstractC6405j.m14277e(executor, "getBackgroundExecutor(...)");
        AbstractC0878d0.m2345C(AbstractC0878d0.m2361c(AbstractC0878d0.m2376r(executor)), null, null, new ScreenshotWorker$startRemoteWork$1(this, c6115i, null), 3);
        return c6115i;
    }

    /* JADX INFO: renamed from: f */
    public final C13063v m8041f() {
        Object objM20541a;
        FileLogger fileLogger = this.f16961f;
        fileLogger.mo6511c("doWork", new Object[0]);
        ConfigurationRepository.f12930a.getClass();
        Configuration.ScreenAiEngineConfiguration screenAiEngineConfigurationM6776Q = ConfigurationRepository.m6266d().m6776Q();
        Context context = this.f48226a;
        SharedPreferences sharedPreferences = context.getSharedPreferences("ScreenshotWorker", 0);
        if (screenAiEngineConfigurationM6776Q.m6905w0()) {
            AbstractC6405j.m14275c(sharedPreferences);
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            editorEdit.remove("latest_end_time");
            editorEdit.commit();
        }
        if (System.currentTimeMillis() >= TimeUnit.MINUTES.toMillis(15L) + sharedPreferences.getLong("latest_end_time", 0L)) {
            try {
                m8042g();
                ScreenshotClassifier.m8035a(new ScreenshotClassifier(context), screenAiEngineConfigurationM6776Q.m6905w0(), screenAiEngineConfigurationM6776Q.m6905w0(), f16960h, 30, 32);
                objM20541a = Unit.f28134a;
            } catch (Throwable th2) {
                objM20541a = AbstractC11267qe.m20541a(th2);
            }
            Throwable thM14262a = Result.m14262a(objM20541a);
            if (thM14262a != null) {
                fileLogger.mo6510b(AbstractC0073a.m163o("doWork failed by ", thM14262a), new Object[0]);
            }
            SharedPreferences.Editor editorEdit2 = sharedPreferences.edit();
            editorEdit2.putLong("latest_end_time", System.currentTimeMillis());
            editorEdit2.commit();
        } else {
            fileLogger.mo6511c("doWork skipped because of last time was too recent.", new Object[0]);
        }
        return AbstractC13064w.m22545b();
    }

    /* JADX INFO: renamed from: g */
    public final void m8042g() {
        List listM8022a;
        ConfigurationRepository.f12930a.getClass();
        if (ConfigurationRepository.m6266d().m6776Q().m6895M0() == Configuration.SmallVisionLanguageModel.TINY_CLIP) {
            EnumEntries enumEntriesM8015b = SolutionResource.m8015b();
            ArrayList arrayList = new ArrayList();
            for (Object obj : enumEntriesM8015b) {
                if (((SolutionResource) obj) == SolutionResource.MULTIMODAL_EMBEDDING_TEXT_RESOURCE) {
                    arrayList.add(obj);
                }
            }
            listM8022a = SolutionResourceKt.m8022a(arrayList);
        } else {
            listM8022a = C7339v.f30921a;
        }
        ScspManager scspManager = ScspManager.f12910a;
        Context context = this.f48226a;
        AbstractC6405j.m14277e(context, "getApplicationContext(...)");
        scspManager.getClass();
        ScspManager.m6255a(context, listM8022a);
    }
}
