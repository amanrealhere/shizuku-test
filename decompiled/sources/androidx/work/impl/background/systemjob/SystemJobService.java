package androidx.work.impl.background.systemjob;

import android.app.Application;
import android.app.job.JobParameters;
import android.app.job.JobService;
import android.os.Looper;
import android.os.PersistableBundle;
import aq.C0726b0;
import com.samsung.android.ocr.AbstractC2834b;
import java.util.Arrays;
import java.util.HashMap;
import p001a0.C0002b;
import p004a3.C0080h;
import p008a7.C0120a0;
import p008a7.C0131g;
import p008a7.C0143m;
import p008a7.InterfaceC0121b;
import p008a7.RunnableC0127e;
import p187h7.C5342k;
import p499v8.C10725d;
import p606z6.C13066y;

/* JADX INFO: loaded from: classes.dex */
public class SystemJobService extends JobService implements InterfaceC0121b {

    /* JADX INFO: renamed from: e */
    public static final String f3461e = C13066y.m22548g("SystemJobService");

    /* JADX INFO: renamed from: a */
    public C0120a0 f3462a;

    /* JADX INFO: renamed from: b */
    public final HashMap f3463b = new HashMap();

    /* JADX INFO: renamed from: c */
    public final C0002b f3464c = new C0002b(1);

    /* JADX INFO: renamed from: d */
    public C0080h f3465d;

    /* JADX INFO: renamed from: b */
    public static void m2145b(String str) {
        if (Looper.getMainLooper().getThread() != Thread.currentThread()) {
            throw new IllegalStateException(AbstractC2834b.m8493j("Cannot invoke ", str, " on a background thread"));
        }
    }

    /* JADX INFO: renamed from: c */
    public static C5342k m2146c(JobParameters jobParameters) {
        try {
            PersistableBundle extras = jobParameters.getExtras();
            if (extras == null || !extras.containsKey("EXTRA_WORK_SPEC_ID")) {
                return null;
            }
            return new C5342k(extras.getString("EXTRA_WORK_SPEC_ID"), extras.getInt("EXTRA_WORK_SPEC_GENERATION"));
        } catch (NullPointerException unused) {
            return null;
        }
    }

    @Override // p008a7.InterfaceC0121b
    /* JADX INFO: renamed from: a */
    public final void mo348a(C5342k c5342k, boolean z9) {
        m2145b("onExecuted");
        C13066y.m22547e().m22549a(f3461e, c5342k.f24739a + " executed on JobScheduler");
        JobParameters jobParameters = (JobParameters) this.f3463b.remove(c5342k);
        this.f3464c.m6a(c5342k);
        if (jobParameters != null) {
            jobFinished(jobParameters, z9);
        }
    }

    @Override // android.app.Service
    public final void onCreate() {
        super.onCreate();
        try {
            C0120a0 c0120a0M341d = C0120a0.m341d(getApplicationContext());
            this.f3462a = c0120a0M341d;
            C0131g c0131g = c0120a0M341d.f318f;
            this.f3465d = new C0080h(c0131g, c0120a0M341d.f316d);
            c0131g.m353a(this);
        } catch (IllegalStateException e2) {
            if (!Application.class.equals(getApplication().getClass())) {
                throw new IllegalStateException("WorkManager needs to be initialized via a ContentProvider#onCreate() or an Application#onCreate().", e2);
            }
            C13066y.m22547e().m22554h(f3461e, "Could not find WorkManager instance; this may be because an auto-backup is in progress. Ignoring JobScheduler commands for now. Please make sure that you are initializing WorkManager if you have manually disabled WorkManagerInitializer.");
        }
    }

    @Override // android.app.Service
    public final void onDestroy() {
        super.onDestroy();
        C0120a0 c0120a0 = this.f3462a;
        if (c0120a0 != null) {
            C0131g c0131g = c0120a0.f318f;
            synchronized (c0131g.f363k) {
                c0131g.f362j.remove(this);
            }
        }
    }

    @Override // android.app.job.JobService
    public final boolean onStartJob(JobParameters jobParameters) {
        m2145b("onStartJob");
        C0120a0 c0120a0 = this.f3462a;
        String str = f3461e;
        if (c0120a0 == null) {
            C13066y.m22547e().m22549a(str, "WorkManager is not initialized; requesting retry.");
            jobFinished(jobParameters, true);
            return false;
        }
        C5342k c5342kM2146c = m2146c(jobParameters);
        if (c5342kM2146c == null) {
            C13066y.m22547e().m22551c(str, "WorkSpec id not found!");
            return false;
        }
        HashMap map = this.f3463b;
        if (map.containsKey(c5342kM2146c)) {
            C13066y.m22547e().m22549a(str, "Job is already being executed by SystemJobService: " + c5342kM2146c);
            return false;
        }
        C13066y.m22547e().m22549a(str, "onStartJob for " + c5342kM2146c);
        map.put(c5342kM2146c, jobParameters);
        C10725d c10725d = new C10725d(14);
        if (jobParameters.getTriggeredContentUris() != null) {
            c10725d.f42840c = Arrays.asList(jobParameters.getTriggeredContentUris());
        }
        if (jobParameters.getTriggeredContentAuthorities() != null) {
            c10725d.f42839b = Arrays.asList(jobParameters.getTriggeredContentAuthorities());
        }
        c10725d.f42841d = jobParameters.getNetwork();
        C0080h c0080h = this.f3465d;
        C0143m c0143mM8c = this.f3464c.m8c(c5342kM2146c);
        c0080h.getClass();
        ((C0726b0) c0080h.f203c).m2228N(new RunnableC0127e(c0080h, c0143mM8c, c10725d, 1));
        return true;
    }

    @Override // android.app.job.JobService
    public final boolean onStopJob(JobParameters jobParameters) {
        boolean zContains;
        m2145b("onStopJob");
        if (this.f3462a == null) {
            C13066y.m22547e().m22549a(f3461e, "WorkManager is not initialized; requesting retry.");
            return true;
        }
        C5342k c5342kM2146c = m2146c(jobParameters);
        if (c5342kM2146c == null) {
            C13066y.m22547e().m22551c(f3461e, "WorkSpec id not found!");
            return false;
        }
        C13066y.m22547e().m22549a(f3461e, "onStopJob for " + c5342kM2146c);
        this.f3463b.remove(c5342kM2146c);
        C0143m c0143mM6a = this.f3464c.m6a(c5342kM2146c);
        if (c0143mM6a != null) {
            int stopReason = jobParameters.getStopReason();
            switch (stopReason) {
                case 0:
                case 1:
                case 2:
                case 3:
                case 4:
                case 5:
                case 6:
                case 7:
                case 8:
                case 9:
                case 10:
                case 11:
                case 12:
                case 13:
                case 14:
                case 15:
                    break;
                default:
                    stopReason = -512;
                    break;
            }
            C0080h c0080h = this.f3465d;
            c0080h.getClass();
            c0080h.m265I(c0143mM6a, stopReason);
        }
        C0131g c0131g = this.f3462a.f318f;
        String str = c5342kM2146c.f24739a;
        synchronized (c0131g.f363k) {
            zContains = c0131g.f361i.contains(str);
        }
        return !zContains;
    }
}
