package com.samsung.android.app;

import af.C0254l;
import android.app.ActivityManager;
import android.content.Context;
import android.os.Bundle;
import android.os.Environment;
import android.os.Process;
import android.os.Trace;
import android.provider.Settings;
import androidx.work.WorkerExceptionInfo;
import cg.C1701c;
import ck.C1706a;
import com.samsung.android.app.bixby2.BixbyExecutor;
import com.samsung.android.app.routine.CaptureRoutineActionHandler;
import com.samsung.android.app.routine.CaptureRoutineConditionHandler;
import com.samsung.android.app.routine.CaptureRoutineContract;
import com.samsung.android.app.routine.CaptureToolActionHandler;
import com.samsung.android.app.settings.SamsungCaptureCommandActionHandler;
import com.samsung.android.app.smartcapture.aiassist.repository.image.ImageFileRepository;
import com.samsung.android.app.smartcapture.baseutil.analytics.SmartCaptureSamsungAnalyticsUtils;
import com.samsung.android.app.smartcapture.baseutil.capture.ScreenshotCaptureEventNotifier;
import com.samsung.android.app.smartcapture.baseutil.cloud.scpm.SCPMPolicyRepositoryImpl;
import com.samsung.android.app.smartcapture.baseutil.cloud.scpm.policy.PolicyInfo;
import com.samsung.android.app.smartcapture.baseutil.developermenu.ConfigurationRepository;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import com.samsung.android.app.smartcapture.baseutil.feature.Rune;
import com.samsung.android.app.smartcapture.baseutil.file.FileUtils;
import com.samsung.android.app.smartcapture.baseutil.log.FileLogger;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import com.samsung.android.app.smartcapture.baseutil.log.Logger;
import com.samsung.android.app.smartcapture.baseutil.log.TraceUtils;
import com.samsung.android.app.smartcapture.baseutil.setting.SmartCaptureConstants;
import com.samsung.android.app.smartcapture.baseutil.view.WindowManagerUtils;
import com.samsung.android.app.smartcapture.datastore.Configuration;
import com.samsung.android.app.smartcapture.solution.scheduling.ScreenshotCheckWorker;
import com.samsung.android.sdk.bixby2.state.StateHandler;
import com.samsung.android.sdk.command.CommandSdk;
import com.samsung.android.sdk.routines.p070v3.RoutineSdkProvider;
import com.samsung.android.view.SemWindowManager;
import com.samsung.context.sdk.samsunganalytics.internal.sender.AbstractC3294c;
import g10.C5031p;
import io.reactivex.exceptions.CompositeException;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlinx.coroutines.CoroutineScope;
import lu.C6864m;
import mu.AbstractC7329l;
import mu.C7339v;
import p004a3.AbstractC0073a;
import p008a7.C0130f0;
import p010a9.C0179d;
import p021ay.AbstractC0878d0;
import p021ay.AbstractC0899k0;
import p088d9.C3977g;
import p143f9.C4678k;
import p252jy.C6237f;
import p252jy.ExecutorC6236e;
import p257k3.AbstractC6317a;
import p283ld.C6730c;
import p377pu.C8272a;
import p474u9.AbstractC10217o7;
import p474u9.AbstractC10237q7;
import p522w9.AbstractC10980bb;
import p522w9.AbstractC11267qe;
import p563xu.AbstractC12102j;
import p566xx.AbstractC12165o;
import p566xx.AbstractC12172v;
import p578y9.AbstractC12344cc;
import p606z6.InterfaceC13026b;
import ru.EnumC9174a;
import su.AbstractC9534h;
import su.InterfaceC9530d;
import t00.C9699a;
import tm.C9809a;
import yt.C12892c;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0017\u0018\u0000 \"2\u00020\u00012\u00020\u0002:\u0001\"B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u0017\u0010\t\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0010\u0010\u0004J\u000f\u0010\u0011\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0011\u0010\u0004R\u001a\u0010\u0013\u001a\u00020\u00128\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\"\u0010\u0018\u001a\u00020\u00178\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u0014\u0010!\u001a\u00020\u001e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010 ¨\u0006#"}, m14256d2 = {"Lcom/samsung/android/app/SmartCaptureApplication;", "Landroid/app/Application;", "Lz6/b;", "<init>", "()V", "", "init", "", "canDeletePinFiles", "cleanupGifCacheFromPreviousBoot", "(Z)V", "", "readGifSessionBootCount", "()I", "isGifSessionProcessRunning", "()Z", "setTraceTag", "onCreate", "Lcom/samsung/android/app/smartcapture/baseutil/log/Logger;", "log", "Lcom/samsung/android/app/smartcapture/baseutil/log/Logger;", "getLog", "()Lcom/samsung/android/app/smartcapture/baseutil/log/Logger;", "Lcom/samsung/android/app/smartcapture/aiassist/repository/image/ImageFileRepository;", "imageFileRepository", "Lcom/samsung/android/app/smartcapture/aiassist/repository/image/ImageFileRepository;", "getImageFileRepository", "()Lcom/samsung/android/app/smartcapture/aiassist/repository/image/ImageFileRepository;", "setImageFileRepository", "(Lcom/samsung/android/app/smartcapture/aiassist/repository/image/ImageFileRepository;)V", "Landroidx/work/Configuration;", "getWorkManagerConfiguration", "()Landroidx/work/Configuration;", "workManagerConfiguration", "Companion", "SmartCapture-6.3.51.8_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public class SmartCaptureApplication extends Hilt_SmartCaptureApplication implements InterfaceC13026b {
    public static final int $stable;
    private static final long BOOT_MARKER_RACE_GUARD_MILLIS = 10000;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static final String TAG = "SmartCaptureApplication";
    private static Context appContext;
    public ImageFileRepository imageFileRepository;
    private final Logger log;

    @Metadata(m14255d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\r\u001a\u00020\u000eH\u0002J\u0010\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J\u0010\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u0013H\u0002J\u0010\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\"\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\b\u001a\u0004\u0018\u00010\t@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0015"}, m14256d2 = {"Lcom/samsung/android/app/SmartCaptureApplication$Companion;", "", "<init>", "()V", "TAG", "", "BOOT_MARKER_RACE_GUARD_MILLIS", "", "value", "Landroid/content/Context;", StateHandler.KEY_APP_STATE, StateHandler.ACTION_GET_APP_STATE, "()Landroid/content/Context;", "initRxJavaPlugins", "", "handleRxError", "e", "", "handleMultipleException", "Lio/reactivex/exceptions/CompositeException;", "handleSingleException", "SmartCapture-6.3.51.8_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final void handleMultipleException(CompositeException e2) {
            List<Throwable> list = e2.f26328a;
            AbstractC6405j.m14277e(list, "getExceptions(...)");
            for (Throwable th2 : list) {
                Companion companion = SmartCaptureApplication.INSTANCE;
                AbstractC6405j.m14275c(th2);
                companion.handleSingleException(th2);
            }
        }

        private final void handleRxError(Throwable e2) {
            if (e2 instanceof CompositeException) {
                handleMultipleException((CompositeException) e2);
            } else {
                handleSingleException(e2);
            }
        }

        private final void handleSingleException(Throwable e2) {
            if (((e2 instanceof C12892c) && (e2 = e2.getCause()) == null) || (e2 instanceof IOException) || (e2 instanceof InterruptedException) || (e2 instanceof IllegalArgumentException)) {
                return;
            }
            Log.m6507g(SmartCaptureApplication.TAG, "Undeliverable exception received -> " + e2);
            Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
            if (defaultUncaughtExceptionHandler != null) {
                defaultUncaughtExceptionHandler.uncaughtException(Thread.currentThread(), e2);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void initRxJavaPlugins() {
            AbstractC10980bb.f43758a = new C0254l(10, new C1701c(4));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit initRxJavaPlugins$lambda$0(Throwable th2) {
            Companion companion = SmartCaptureApplication.INSTANCE;
            AbstractC6405j.m14275c(th2);
            companion.handleRxError(th2);
            return Unit.f28134a;
        }

        public final Context getAppContext() {
            return SmartCaptureApplication.appContext;
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: com.samsung.android.app.SmartCaptureApplication$init$4 */
    @Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
    @InterfaceC9530d(m18690c = "com.samsung.android.app.SmartCaptureApplication$init$4", m18691f = "SmartCaptureApplication.kt", m18692l = {117}, m18693m = "invokeSuspend", m18694v = 1)
    public static final class C21134 extends AbstractC9534h implements Function2 {
        final /* synthetic */ CaptureRoutineConditionHandler $routineConditionHandler;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C21134(CaptureRoutineConditionHandler captureRoutineConditionHandler, Continuation<? super C21134> continuation) {
            super(2, continuation);
            this.$routineConditionHandler = captureRoutineConditionHandler;
        }

        @Override // su.AbstractC9527a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SmartCaptureApplication.this.new C21134(this.$routineConditionHandler, continuation);
        }

        @Override // su.AbstractC9527a
        public final Object invokeSuspend(Object obj) {
            EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
            int i11 = this.label;
            if (i11 == 0) {
                AbstractC11267qe.m20542b(obj);
                SCPMPolicyRepositoryImpl.Companion companion = SCPMPolicyRepositoryImpl.f12893b;
                Context applicationContext = SmartCaptureApplication.this.getApplicationContext();
                AbstractC6405j.m14277e(applicationContext, "getApplicationContext(...)");
                companion.getClass();
                SCPMPolicyRepositoryImpl sCPMPolicyRepositoryImpl = new SCPMPolicyRepositoryImpl(applicationContext);
                PolicyInfo policy = PolicyInfo.SOLUTION_CONFIG;
                AbstractC6405j.m14278f(policy, "policy");
                Bundle bundleM6228b = sCPMPolicyRepositoryImpl.m6228b("register_scpm_policy", policy);
                if (bundleM6228b != null) {
                    bundleM6228b.getBoolean("scpm_response");
                }
                Context applicationContext2 = SmartCaptureApplication.this.getApplicationContext();
                AbstractC6405j.m14277e(applicationContext2, "getApplicationContext(...)");
                SCPMPolicyRepositoryImpl sCPMPolicyRepositoryImpl2 = new SCPMPolicyRepositoryImpl(applicationContext2);
                PolicyInfo policy2 = PolicyInfo.REWIND_APP_ALLOWLIST;
                AbstractC6405j.m14278f(policy2, "policy");
                Bundle bundleM6228b2 = sCPMPolicyRepositoryImpl2.m6228b("register_scpm_policy", policy2);
                if (bundleM6228b2 != null) {
                    bundleM6228b2.getBoolean("scpm_response");
                }
                ScreenshotCheckWorker.Companion companion2 = ScreenshotCheckWorker.f16951f;
                Context applicationContext3 = SmartCaptureApplication.this.getApplicationContext();
                AbstractC6405j.m14277e(applicationContext3, "getApplicationContext(...)");
                this.label = 1;
                if (companion2.m8034a(applicationContext3, this) == enumC9174a) {
                    return enumC9174a;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC11267qe.m20542b(obj);
            }
            CaptureRoutineConditionHandler captureRoutineConditionHandler = this.$routineConditionHandler;
            Context applicationContext4 = SmartCaptureApplication.this.getApplicationContext();
            AbstractC6405j.m14277e(applicationContext4, "getApplicationContext(...)");
            captureRoutineConditionHandler.restoreInstanceStates(applicationContext4);
            return Unit.f28134a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C21134) create(coroutineScope, continuation)).invokeSuspend(Unit.f28134a);
        }
    }

    static {
        Companion companion = new Companion(null);
        INSTANCE = companion;
        $stable = 8;
        companion.initRxJavaPlugins();
    }

    public SmartCaptureApplication() {
        Logger.f13199a.getClass();
        this.log = Logger.Companion.m6513b(TAG);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void _get_workManagerConfiguration_$lambda$0(SmartCaptureApplication smartCaptureApplication, WorkerExceptionInfo it) {
        AbstractC6405j.m14278f(it, "it");
        smartCaptureApplication.log.mo6510b("WorkManager: " + it, new Object[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void _get_workManagerConfiguration_$lambda$1(SmartCaptureApplication smartCaptureApplication, WorkerExceptionInfo it) {
        AbstractC6405j.m14278f(it, "it");
        smartCaptureApplication.log.mo6510b("WorkManager: " + it, new Object[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void _get_workManagerConfiguration_$lambda$2(SmartCaptureApplication smartCaptureApplication, Throwable it) {
        AbstractC6405j.m14278f(it, "it");
        smartCaptureApplication.log.mo6510b(AbstractC0073a.m163o("WorkManager: ", it), new Object[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void _get_workManagerConfiguration_$lambda$3(SmartCaptureApplication smartCaptureApplication, Throwable it) {
        AbstractC6405j.m14278f(it, "it");
        smartCaptureApplication.log.mo6510b(AbstractC0073a.m163o("WorkManager: ", it), new Object[0]);
    }

    private final void cleanupGifCacheFromPreviousBoot(boolean canDeletePinFiles) {
        int gifSessionBootCount;
        int i11 = Settings.Global.getInt(getContentResolver(), "boot_count", -1);
        if (i11 == -1 || (gifSessionBootCount = readGifSessionBootCount()) == i11 || isGifSessionProcessRunning()) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - BOOT_MARKER_RACE_GUARD_MILLIS;
        File[] fileArrListFiles = new File(getCacheDir(), Environment.DIRECTORY_PICTURES).listFiles(new C1706a(1));
        File[] fileArrListFiles2 = canDeletePinFiles ? new File(getCacheDir(), "Pin").listFiles() : null;
        if (readGifSessionBootCount() == i11) {
            return;
        }
        this.log.mo6511c(AbstractC6317a.m14163g(gifSessionBootCount, i11, "GIF cache files are from boot ", ", current boot "), new Object[0]);
        FileUtils.m6405g(fileArrListFiles, jCurrentTimeMillis);
        FileUtils.m6405g(fileArrListFiles2, jCurrentTimeMillis);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean cleanupGifCacheFromPreviousBoot$lambda$0(File file) {
        String name = file.getName();
        AbstractC6405j.m14277e(name, "getName(...)");
        if (AbstractC12172v.m21686g(name, ".gif", false)) {
            List<String> SMARTSELECT_IMAGE_NAME_PREFIXES = SmartCaptureConstants.f13409a;
            AbstractC6405j.m14277e(SMARTSELECT_IMAGE_NAME_PREFIXES, "SMARTSELECT_IMAGE_NAME_PREFIXES");
            if (!SMARTSELECT_IMAGE_NAME_PREFIXES.isEmpty()) {
                for (String str : SMARTSELECT_IMAGE_NAME_PREFIXES) {
                    String name2 = file.getName();
                    AbstractC6405j.m14277e(name2, "getName(...)");
                    AbstractC6405j.m14275c(str);
                    if (AbstractC12172v.m21694o(name2, str, false)) {
                        return true;
                    }
                }
            }
            if (AbstractC6405j.m14274b(file.getName(), "copy_gif_file_temp.gif")) {
                return true;
            }
        }
        return false;
    }

    private final void init() {
        String str;
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses;
        Boolean bool;
        boolean z9;
        int i11 = 0;
        try {
            ConfigurationRepository.f12930a.m6271e(this, new C1701c(3));
        } catch (NoClassDefFoundError e2) {
            this.log.mo6510b("Native class loader error in ConfigurationRepository or Rune (ignored in unit tests): " + e2, new Object[0]);
        } catch (UnsatisfiedLinkError e11) {
            this.log.mo6510b("Native class loader error in ConfigurationRepository or Rune (ignored in unit tests): " + e11, new Object[0]);
        }
        if (Rune.f13087t) {
            new BixbyExecutor(this).addActionHandler();
        }
        int i12 = SmartCaptureSamsungAnalyticsUtils.f12842a;
        C4678k c4678k = new C4678k(4);
        c4678k.f22893c = false;
        c4678k.f22894d = -1;
        int i13 = SmartCaptureSamsungAnalyticsUtils.f12842a;
        if (i13 >= 130000) {
            str = "13.0";
        } else if (i13 >= 120500) {
            str = "12.5";
        } else {
            str = i13 >= 110500 ? "11.5" : "10.5";
        }
        c4678k.f22895e = str;
        c4678k.f22893c = true;
        Trace.beginSection("SamsungAnalytics setConfiguration");
        synchronized (C9809a.class) {
            try {
                C9809a c9809a = C9809a.f40243c;
                if (!(c9809a == null || ((C5031p) c9809a.f40245b) == null)) {
                    Context applicationContext = getApplicationContext();
                    C4678k c4678k2 = (C4678k) ((C5031p) C9809a.f40243c.f40245b).f23748d;
                    if (!AbstractC10237q7.m19502e(applicationContext) && c4678k2 == null) {
                        Object obj = ((C5031p) C9809a.f40243c.f40245b).f23749e;
                        AbstractC12344cc.f46649a = -1;
                        AbstractC3294c.f18772b = null;
                        C9809a.f40243c = null;
                    }
                }
                C9809a c9809a2 = C9809a.f40243c;
                if (c9809a2 == null || ((C5031p) c9809a2.f40245b) == null) {
                    C9809a.f40243c = new C9809a(this, c4678k);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        Trace.endSection();
        C6730c c6730c = new C6730c();
        c6730c.m14873a("4092");
        c6730c.m14873a("4093");
        c6730c.m14873a("4094");
        c6730c.m14873a("4199");
        c6730c.m14873a("4095");
        c6730c.m14873a("4200");
        c6730c.m14873a("4191");
        c6730c.m14873a("4194");
        c6730c.m14873a("4197");
        c6730c.m14873a("4198");
        c6730c.m14873a("4202");
        c6730c.m14873a("4201");
        C9809a c9809aM19033y = C9809a.m19033y();
        HashMap map = c6730c.f29317a;
        AbstractC10217o7.m19478d(map.toString());
        HashMap map2 = new HashMap(map);
        c9809aM19033y.getClass();
        try {
            C5031p c5031p = (C5031p) c9809aM19033y.f40245b;
            c5031p.getClass();
            Trace.beginAsyncSection("Tracker registerSettingPref SingleThreadExecutor", 499562429);
            C3977g c3977gM11415i = C3977g.m11415i();
            C9699a c9699a = new C9699a(6, c5031p, map2);
            c3977gM11415i.getClass();
            C3977g.m11414h(c9699a);
            Trace.endAsyncSection("Tracker registerSettingPref SingleThreadExecutor", 499562429);
        } catch (NullPointerException e12) {
            AbstractC10217o7.m19479e(C9809a.class, e12);
        }
        CommandSdk.getInstance().setHandler(new SamsungCaptureCommandActionHandler(this));
        CaptureRoutineConditionHandler captureRoutineConditionHandler = new CaptureRoutineConditionHandler();
        RoutineSdkProvider.getInstance().setHandler(captureRoutineConditionHandler, new CaptureRoutineActionHandler());
        CaptureToolActionHandler captureToolActionHandler = new CaptureToolActionHandler();
        Iterator<T> it = CaptureToolActionHandler.INSTANCE.getSUPPORTED_TAGS().iterator();
        while (it.hasNext()) {
            RoutineSdkProvider.getInstance().setActionHandler((String) it.next(), captureToolActionHandler);
        }
        ScreenshotCaptureEventNotifier.f12882d = new C2115b(i11, captureRoutineConditionHandler, this);
        HashMap map3 = DeviceUtils.f12964a;
        try {
            runningAppProcesses = ((ActivityManager) getSystemService("activity")).getRunningAppProcesses();
        } catch (Exception e13) {
            Log.m6502b("DeviceUtils", e13.toString());
            runningAppProcesses = null;
        }
        if (runningAppProcesses != null && !runningAppProcesses.isEmpty()) {
            int i14 = 0;
            while (true) {
                if (i14 >= runningAppProcesses.size()) {
                    bool = Boolean.FALSE;
                    break;
                }
                int i15 = runningAppProcesses.get(i14).pid;
                String str2 = runningAppProcesses.get(i14).processName;
                if (i15 == Process.myPid() && str2.equals(getPackageName())) {
                    bool = Boolean.TRUE;
                    break;
                }
                i14++;
            }
        } else {
            bool = Boolean.FALSE;
            break;
        }
        Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
        if (bool.booleanValue()) {
            C6237f c6237f = AbstractC0899k0.f3948a;
            AbstractC0878d0.m2345C(AbstractC0878d0.m2361c(ExecutorC6236e.f27668c), null, null, new C21134(captureRoutineConditionHandler, null), 3);
            List listM6766b = WindowManagerUtils.m6766b();
            if (listM6766b == null) {
                this.log.mo6510b("Cannot query visible windows, skip pin file cleanup", new Object[0]);
            } else {
                if (!listM6766b.isEmpty()) {
                    Iterator it2 = listM6766b.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            z9 = false;
                            break;
                        }
                        String name = ((SemWindowManager.VisibleWindowInfo) it2.next()).name;
                        AbstractC6405j.m14277e(name, "name");
                        if (AbstractC12165o.m21672s(name, "SmartSelect/FloatingWindow/", false)) {
                            z9 = true;
                            break;
                        }
                    }
                } else {
                    z9 = false;
                    break;
                }
                if (z9) {
                    this.log.mo6511c("A pin window is active", new Object[0]);
                }
                ref$BooleanRef.f28135a = !z9;
            }
        }
        new C8272a(new C0130f0(this, ref$BooleanRef, bool, 2)).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit init$lambda$0(Configuration configuration) {
        AbstractC6405j.m14278f(configuration, "configuration");
        Rune.f13043a.getClass();
        Rune.f13011K = configuration;
        return Unit.f28134a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void init$lambda$2(CaptureRoutineConditionHandler captureRoutineConditionHandler, SmartCaptureApplication smartCaptureApplication, Context context) {
        AbstractC6405j.m14278f(context, "context");
        if (!captureRoutineConditionHandler.shouldNotifyCaptureEvent()) {
            smartCaptureApplication.log.mo6511c("screenshotTaken condition: notify skipped, no enabled instance", new Object[0]);
        } else {
            smartCaptureApplication.log.mo6511c("screenshotTaken condition: notify", new Object[0]);
            RoutineSdkProvider.getInstance().getConditionStatusManager().notifyConditionChanged(context, CaptureRoutineContract.Condition.SCREENSHOT_TAKEN);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit init$lambda$4(SmartCaptureApplication smartCaptureApplication, Ref$BooleanRef ref$BooleanRef, Boolean bool) {
        FileLogger fileLoggerM6512a = Logger.Companion.m6512a(Logger.f13199a, smartCaptureApplication, "Application");
        ReentrantReadWriteLock reentrantReadWriteLock = fileLoggerM6512a.f13189g;
        ReentrantReadWriteLock.ReadLock lock = reentrantReadWriteLock.readLock();
        int i11 = 0;
        int readHoldCount = reentrantReadWriteLock.getWriteHoldCount() == 0 ? reentrantReadWriteLock.getReadHoldCount() : 0;
        for (int i12 = 0; i12 < readHoldCount; i12++) {
            lock.unlock();
        }
        ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
        writeLock.lock();
        try {
            try {
                long jCurrentTimeMillis = System.currentTimeMillis() - (((long) 604800) * 1000);
                File[] fileArrListFiles = ((File) fileLoggerM6512a.f13190h.getValue()).listFiles(new C1706a(4));
                int i13 = 0;
                for (File file : fileArrListFiles != null ? AbstractC7329l.m15681O(fileArrListFiles) : C7339v.f30921a) {
                    if (file.lastModified() < jCurrentTimeMillis) {
                        if (file.delete()) {
                            i13++;
                            android.util.Log.i("SmartCapture", "FileLogger: Deleted old log file: " + file.getName());
                        } else {
                            android.util.Log.w("SmartCapture", "FileLogger: Failed to delete old log file: " + file.getName());
                        }
                    }
                }
                if (i13 > 0) {
                    android.util.Log.i("SmartCapture", "FileLogger: Cleaned up " + i13 + " old log file(s)");
                }
            } catch (Exception e2) {
                android.util.Log.e("SmartCapture", "FileLogger: Failed to cleanup old logs", e2);
            }
            while (i11 < readHoldCount) {
                lock.lock();
                i11++;
            }
            writeLock.unlock();
            if (ref$BooleanRef.f28135a) {
                smartCaptureApplication.getImageFileRepository().mo6013a();
            }
            if (bool.booleanValue()) {
                smartCaptureApplication.cleanupGifCacheFromPreviousBoot(ref$BooleanRef.f28135a);
            }
            return Unit.f28134a;
        } catch (Throwable th2) {
            while (i11 < readHoldCount) {
                lock.lock();
                i11++;
            }
            writeLock.unlock();
            throw th2;
        }
    }

    private final boolean isGifSessionProcessRunning() {
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses;
        ActivityManager activityManager = (ActivityManager) getSystemService(ActivityManager.class);
        if (activityManager == null || (runningAppProcesses = activityManager.getRunningAppProcesses()) == null || runningAppProcesses.isEmpty()) {
            return false;
        }
        for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
            if (AbstractC6405j.m14274b(runningAppProcessInfo.processName, getPackageName() + ":smartselect")) {
                return true;
            }
            if (AbstractC6405j.m14274b(runningAppProcessInfo.processName, getPackageName() + ":screenWriter")) {
                return true;
            }
        }
        return false;
    }

    private final int readGifSessionBootCount() {
        Object objM20541a;
        try {
            objM20541a = Integer.valueOf(Integer.parseInt(AbstractC12165o.m21669X(AbstractC12102j.m21535e(new File(getCacheDir(), ".gif_session_boot_count"))).toString()));
        } catch (Throwable th2) {
            objM20541a = AbstractC11267qe.m20541a(th2);
        }
        if (objM20541a instanceof C6864m) {
            objM20541a = -1;
        }
        return ((Number) objM20541a).intValue();
    }

    private final void setTraceTag() {
        try {
            Method declaredMethod = Class.forName("android.os.Looper").getDeclaredMethod("setTraceTag", (Class[]) Arrays.copyOf(new Class[]{Long.TYPE}, 1));
            AbstractC6405j.m14277e(declaredMethod, "getDeclaredMethod(...)");
            declaredMethod.invoke(getMainLooper(), 1);
        } catch (Throwable th2) {
            this.log.mo6510b(AbstractC0073a.m163o("setTraceTag - test e = ", th2), new Object[0]);
        }
    }

    public final ImageFileRepository getImageFileRepository() {
        ImageFileRepository imageFileRepository = this.imageFileRepository;
        if (imageFileRepository != null) {
            return imageFileRepository;
        }
        AbstractC6405j.m14283k("imageFileRepository");
        throw null;
    }

    public final Logger getLog() {
        return this.log;
    }

    @Override // p606z6.InterfaceC13026b
    public androidx.work.Configuration getWorkManagerConfiguration() {
        C0179d c0179d = new C0179d(22, false);
        String packageName = getApplicationContext().getPackageName();
        AbstractC6405j.m14277e(packageName, "getPackageName(...)");
        c0179d.f527f = packageName;
        c0179d.f525d = new C2114a(this, 0);
        c0179d.f526e = new C2114a(this, 1);
        c0179d.f523b = new C2114a(this, 2);
        c0179d.f524c = new C2114a(this, 3);
        return new androidx.work.Configuration(c0179d);
    }

    @Override // com.samsung.android.app.Hilt_SmartCaptureApplication, android.app.Application
    public void onCreate() {
        super.onCreate();
        appContext = getApplicationContext();
        setTraceTag();
        TraceUtils.m6516a("applicationInit");
        init();
        TraceUtils.m6517b("applicationInit");
    }

    public final void setImageFileRepository(ImageFileRepository imageFileRepository) {
        AbstractC6405j.m14278f(imageFileRepository, "<set-?>");
        this.imageFileRepository = imageFileRepository;
    }
}
