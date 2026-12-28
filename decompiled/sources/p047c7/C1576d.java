package p047c7;

import a10.C0009b;
import ai.C0261d;
import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.net.NetworkRequest;
import android.os.PersistableBundle;
import androidx.work.Configuration;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.background.systemjob.SystemJobService;
import cg.C1700b;
import com.samsung.android.app.C2114a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7329l;
import mu.AbstractC7332o;
import p004a3.AbstractC0073a;
import p008a7.InterfaceC0135i;
import p099dq.C4010a;
import p187h7.C5339h;
import p187h7.C5341j;
import p187h7.C5342k;
import p187h7.C5349r;
import p187h7.C5354w;
import p213i7.CallableC5651e;
import p474u9.AbstractC10319z;
import p522w9.AbstractC11103i1;
import p606z6.C13030d;
import p606z6.C13032e;
import p606z6.C13066y;
import p606z6.EnumC13024a;
import p606z6.EnumC13039h0;
import p606z6.EnumC13047l0;
import p606z6.EnumC13067z;

/* JADX INFO: renamed from: c7.d */
/* JADX INFO: loaded from: classes.dex */
public final class C1576d implements InterfaceC0135i {

    /* JADX INFO: renamed from: f */
    public static final String f6442f = C13066y.m22548g("SystemJobScheduler");

    /* JADX INFO: renamed from: a */
    public final Context f6443a;

    /* JADX INFO: renamed from: b */
    public final JobScheduler f6444b;

    /* JADX INFO: renamed from: c */
    public final C1575c f6445c;

    /* JADX INFO: renamed from: d */
    public final WorkDatabase f6446d;

    /* JADX INFO: renamed from: e */
    public final Configuration f6447e;

    public C1576d(Context context, WorkDatabase workDatabase, Configuration configuration) {
        JobScheduler jobSchedulerM3443b = AbstractC1573a.m3443b(context);
        C1575c c1575c = new C1575c(context, configuration.f3424d, configuration.f3438r);
        this.f6443a = context;
        this.f6444b = jobSchedulerM3443b;
        this.f6445c = c1575c;
        this.f6446d = workDatabase;
        this.f6447e = configuration;
    }

    /* JADX INFO: renamed from: a */
    public static void m3444a(JobScheduler jobScheduler, int i11) {
        try {
            jobScheduler.cancel(i11);
        } catch (Throwable th2) {
            C13066y.m22547e().m22552d(f6442f, String.format(Locale.getDefault(), "Exception while trying to cancel job (%d)", Integer.valueOf(i11)), th2);
        }
    }

    /* JADX INFO: renamed from: b */
    public static ArrayList m3445b(Context context, JobScheduler jobScheduler) {
        List<JobInfo> listM3442a = AbstractC1573a.m3442a(jobScheduler);
        if (listM3442a == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(listM3442a.size());
        ComponentName componentName = new ComponentName(context, (Class<?>) SystemJobService.class);
        for (JobInfo jobInfo : listM3442a) {
            if (componentName.equals(jobInfo.getService())) {
                arrayList.add(jobInfo);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: e */
    public static C5342k m3446e(JobInfo jobInfo) {
        PersistableBundle extras = jobInfo.getExtras();
        if (extras == null) {
            return null;
        }
        try {
            if (!extras.containsKey("EXTRA_WORK_SPEC_ID")) {
                return null;
            }
            return new C5342k(extras.getString("EXTRA_WORK_SPEC_ID"), extras.getInt("EXTRA_WORK_SPEC_GENERATION", 0));
        } catch (NullPointerException unused) {
            return null;
        }
    }

    @Override // p008a7.InterfaceC0135i
    /* JADX INFO: renamed from: c */
    public final boolean mo356c() {
        return true;
    }

    @Override // p008a7.InterfaceC0135i
    public final void cancel(String workSpecId) {
        ArrayList arrayList;
        Context context = this.f6443a;
        JobScheduler jobScheduler = this.f6444b;
        ArrayList<JobInfo> arrayListM3445b = m3445b(context, jobScheduler);
        if (arrayListM3445b == null) {
            arrayList = null;
        } else {
            ArrayList arrayList2 = new ArrayList(2);
            for (JobInfo jobInfo : arrayListM3445b) {
                C5342k c5342kM3446e = m3446e(jobInfo);
                if (c5342kM3446e != null && workSpecId.equals(c5342kM3446e.f24739a)) {
                    arrayList2.add(Integer.valueOf(jobInfo.getId()));
                }
            }
            arrayList = arrayList2;
        }
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            m3444a(jobScheduler, ((Integer) it.next()).intValue());
        }
        C5341j c5341jMo2140e = this.f6446d.mo2140e();
        c5341jMo2140e.getClass();
        AbstractC6405j.m14278f(workSpecId, "workSpecId");
        AbstractC10319z.m19575c(c5341jMo2140e.f24737a, false, true, new C1700b(workSpecId, 21));
    }

    @Override // p008a7.InterfaceC0135i
    /* JADX INFO: renamed from: d */
    public final void mo357d(C5349r... c5349rArr) {
        int iIntValue;
        Configuration configuration = this.f6447e;
        WorkDatabase workDatabase = this.f6446d;
        C0009b c0009b = new C0009b(workDatabase);
        for (C5349r c5349r : c5349rArr) {
            workDatabase.beginTransaction();
            try {
                C5354w c5354wMo2143h = workDatabase.mo2143h();
                String str = c5349r.f24770a;
                C5349r c5349rM12828e = c5354wMo2143h.m12828e(str);
                String str2 = f6442f;
                if (c5349rM12828e == null) {
                    C13066y.m22547e().m22554h(str2, "Skipping scheduling " + str + " because it's no longer in the DB");
                    workDatabase.setTransactionSuccessful();
                } else if (c5349rM12828e.f24771b != EnumC13047l0.ENQUEUED) {
                    C13066y.m22547e().m22554h(str2, "Skipping scheduling " + str + " because it is no longer enqueued");
                    workDatabase.setTransactionSuccessful();
                } else {
                    C5342k c5342kM20407a = AbstractC11103i1.m20407a(c5349r);
                    C5339h c5339hM12819a = workDatabase.mo2140e().m12819a(c5342kM20407a);
                    if (c5339hM12819a != null) {
                        iIntValue = c5339hM12819a.f24733c;
                    } else {
                        configuration.getClass();
                        Object objRunInTransaction = ((WorkDatabase) c0009b.f33b).runInTransaction(new CallableC5651e(configuration.f3435o, 0, c0009b));
                        AbstractC6405j.m14277e(objRunInTransaction, "runInTransaction(...)");
                        iIntValue = ((Number) objRunInTransaction).intValue();
                    }
                    if (c5339hM12819a == null) {
                        C5339h c5339h = new C5339h(c5342kM20407a.f24739a, c5342kM20407a.f24740b, iIntValue);
                        C5341j c5341jMo2140e = workDatabase.mo2140e();
                        c5341jMo2140e.getClass();
                        AbstractC10319z.m19575c(c5341jMo2140e.f24737a, false, true, new C0261d(16, c5341jMo2140e, c5339h));
                    }
                    m3447f(c5349r, iIntValue);
                    workDatabase.setTransactionSuccessful();
                }
                workDatabase.endTransaction();
            } catch (Throwable th2) {
                workDatabase.endTransaction();
                throw th2;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: f */
    public final void m3447f(C5349r c5349r, int i11) {
        int i12;
        String strM15727O;
        C1575c c1575c = this.f6445c;
        c1575c.getClass();
        C13032e c13032e = c5349r.f24779j;
        PersistableBundle persistableBundle = new PersistableBundle();
        String str = c5349r.f24770a;
        persistableBundle.putString("EXTRA_WORK_SPEC_ID", str);
        persistableBundle.putInt("EXTRA_WORK_SPEC_GENERATION", c5349r.f24789t);
        persistableBundle.putBoolean("EXTRA_IS_PERIODIC", c5349r.m12822c());
        JobInfo.Builder requiresCharging = new JobInfo.Builder(i11, c1575c.f6439a).setRequiresCharging(c13032e.f48165c);
        boolean z9 = c13032e.f48166d;
        JobInfo.Builder builder = requiresCharging.setRequiresDeviceIdle(z9).setExtras(persistableBundle);
        NetworkRequest networkRequestM22532a = c13032e.m22532a();
        if (networkRequestM22532a != null) {
            AbstractC6405j.m14278f(builder, "builder");
            builder.setRequiredNetwork(networkRequestM22532a);
        } else {
            EnumC13067z enumC13067z = c13032e.f48163a;
            if (enumC13067z == EnumC13067z.TEMPORARILY_UNMETERED) {
                builder.setRequiredNetwork(new NetworkRequest.Builder().addCapability(25).build());
            } else {
                int i13 = AbstractC1574b.f6437a[enumC13067z.ordinal()];
                if (i13 != 1) {
                    i12 = 2;
                    if (i13 == 2) {
                        i12 = 1;
                    } else if (i13 != 3) {
                        i12 = 4;
                        if (i13 == 4) {
                            i12 = 3;
                        } else if (i13 != 5) {
                            C13066y.m22547e().m22549a(C1575c.f6438d, "API version too low. Cannot convert network type value " + enumC13067z);
                            i12 = 1;
                        }
                    }
                } else {
                    i12 = 0;
                }
                builder.setRequiredNetworkType(i12);
            }
        }
        if (!z9) {
            builder.setBackoffCriteria(c5349r.f24782m, c5349r.f24781l == EnumC13024a.LINEAR ? 0 : 1);
        }
        long jM12821a = c5349r.m12821a();
        c1575c.f6440b.getClass();
        long jMax = Math.max(jM12821a - System.currentTimeMillis(), 0L);
        if (jMax > 0) {
            builder.setMinimumLatency(jMax);
        } else if (!c5349r.f24786q && c1575c.f6441c) {
            builder.setImportantWhileForeground(true);
        }
        if (c13032e.m22533b()) {
            for (C13030d c13030d : c13032e.f48171i) {
                builder.addTriggerContentUri(new JobInfo.TriggerContentUri(c13030d.f48160a, c13030d.f48161b ? 1 : 0));
            }
            builder.setTriggerContentUpdateDelay(c13032e.f48169g);
            builder.setTriggerContentMaxDelay(c13032e.f48170h);
        }
        builder.setPersisted(false);
        builder.setRequiresBatteryNotLow(c13032e.f48167e);
        builder.setRequiresStorageNotLow(c13032e.f48168f);
        Object[] objArr = c5349r.f24780k > 0;
        Object[] objArr2 = jMax > 0;
        if (c5349r.f24786q && objArr == false && objArr2 == false) {
            builder.setExpedited(true);
        }
        String str2 = c5349r.f24793x;
        if (str2 != null) {
            builder.setTraceTag(str2);
        }
        JobInfo jobInfoBuild = builder.build();
        String str3 = f6442f;
        C13066y.m22547e().m22549a(str3, "Scheduling work ID " + str + "Job ID " + i11);
        try {
            if (this.f6444b.schedule(jobInfoBuild) == 0) {
                C13066y.m22547e().m22554h(str3, "Unable to schedule work ID " + str);
                if (c5349r.f24786q && c5349r.f24787r == EnumC13039h0.RUN_AS_NON_EXPEDITED_WORK_REQUEST) {
                    c5349r.f24786q = false;
                    C13066y.m22547e().m22549a(str3, "Scheduling a non-expedited job (work ID " + str + ")");
                    m3447f(c5349r, i11);
                }
            }
        } catch (IllegalStateException e2) {
            String str4 = AbstractC1573a.f6436a;
            Context context = this.f6443a;
            AbstractC6405j.m14278f(context, "context");
            WorkDatabase workDatabase = this.f6446d;
            AbstractC6405j.m14278f(workDatabase, "workDatabase");
            Configuration configuration = this.f6447e;
            AbstractC6405j.m14278f(configuration, "configuration");
            int size = ((List) AbstractC10319z.m19575c(workDatabase.mo2143h().f24803a, true, false, new C4010a(12))).size();
            JobScheduler jobSchedulerM3443b = AbstractC1573a.m3443b(context);
            List listM3442a = AbstractC1573a.m3442a(jobSchedulerM3443b);
            if (listM3442a != null) {
                ArrayList arrayListM3445b = m3445b(context, jobSchedulerM3443b);
                int size2 = arrayListM3445b != null ? listM3442a.size() - arrayListM3445b.size() : 0;
                String str5 = size2 == 0 ? null : size2 + " of which are not owned by WorkManager";
                Object systemService = context.getSystemService("jobscheduler");
                AbstractC6405j.m14276d(systemService, "null cannot be cast to non-null type android.app.job.JobScheduler");
                ArrayList arrayListM3445b2 = m3445b(context, (JobScheduler) systemService);
                int size3 = arrayListM3445b2 != null ? arrayListM3445b2.size() : 0;
                strM15727O = AbstractC7332o.m15727O(AbstractC7329l.m15704u(new String[]{listM3442a.size() + " jobs in \"androidx.work.systemjobscheduler\" namespace", str5, size3 != 0 ? size3 + " from WorkManager in the default namespace" : null}), ",\n", null, null, null, 62);
            } else {
                strM15727O = "<faulty JobScheduler failed to getPendingJobs>";
            }
            String strM166r = AbstractC0073a.m166r(AbstractC0073a.m171w("JobScheduler 150 job limit exceeded.\nIn JobScheduler there are ", size, strM15727O, ".\nThere are ", " jobs tracked by WorkManager's database;\nthe Configuration limit is "), configuration.f3437q, '.');
            C13066y.m22547e().m22551c(str3, strM166r);
            IllegalStateException illegalStateException = new IllegalStateException(strM166r, e2);
            C2114a c2114a = configuration.f3429i;
            if (c2114a == null) {
                throw illegalStateException;
            }
            c2114a.accept(illegalStateException);
        } catch (Throwable th2) {
            C13066y.m22547e().m22552d(str3, "Unable to schedule " + c5349r, th2);
        }
    }
}
