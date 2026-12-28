package p213i7;

import android.app.ActivityManager;
import android.app.ApplicationExitInfo;
import android.app.PendingIntent;
import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.database.sqlite.SQLiteAccessPermException;
import android.database.sqlite.SQLiteCantOpenDatabaseException;
import android.database.sqlite.SQLiteConstraintException;
import android.database.sqlite.SQLiteDatabaseCorruptException;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.database.sqlite.SQLiteDiskIOException;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteFullException;
import android.database.sqlite.SQLiteTableLockedException;
import android.os.UserManager;
import android.text.TextUtils;
import android.util.Log;
import androidx.room.AbstractC0669p0;
import androidx.work.Configuration;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.utils.ForceStopRunnable$BroadcastReceiver;
import com.samsung.android.app.C2114a;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import p008a7.AbstractC0141l;
import p008a7.C0120a0;
import p047c7.AbstractC1573a;
import p047c7.C1576d;
import p099dq.C4010a;
import p187h7.C5335d;
import p187h7.C5342k;
import p187h7.C5346o;
import p187h7.C5349r;
import p187h7.C5354w;
import p403qr.C8642l;
import p474u9.AbstractC10319z;
import p606z6.C13066y;
import p606z6.EnumC13047l0;

/* JADX INFO: renamed from: i7.d */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC5650d implements Runnable {

    /* JADX INFO: renamed from: e */
    public static final String f25745e = C13066y.m22548g("ForceStopRunnable");

    /* JADX INFO: renamed from: f */
    public static final long f25746f = TimeUnit.DAYS.toMillis(3650);

    /* JADX INFO: renamed from: a */
    public final Context f25747a;

    /* JADX INFO: renamed from: b */
    public final C0120a0 f25748b;

    /* JADX INFO: renamed from: c */
    public final C8642l f25749c;

    /* JADX INFO: renamed from: d */
    public int f25750d = 0;

    public RunnableC5650d(Context context, C0120a0 c0120a0) {
        this.f25747a = context.getApplicationContext();
        this.f25748b = c0120a0;
        this.f25749c = c0120a0.f319g;
    }

    /* JADX INFO: renamed from: a */
    public final void m13175a() {
        boolean z9;
        C8642l c8642l = this.f25749c;
        C0120a0 c0120a0 = this.f25748b;
        WorkDatabase workDatabase = c0120a0.f315c;
        Configuration configuration = c0120a0.f314b;
        C8642l c8642l2 = c0120a0.f319g;
        WorkDatabase workDatabase2 = c0120a0.f315c;
        String str = C1576d.f6442f;
        Context context = this.f25747a;
        JobScheduler jobSchedulerM3443b = AbstractC1573a.m3443b(context);
        ArrayList<JobInfo> arrayListM3445b = C1576d.m3445b(context, jobSchedulerM3443b);
        List list = (List) AbstractC10319z.m19575c(workDatabase.mo2140e().f24737a, true, false, new C4010a(10));
        HashSet hashSet = new HashSet(arrayListM3445b != null ? arrayListM3445b.size() : 0);
        if (arrayListM3445b != null && !arrayListM3445b.isEmpty()) {
            for (JobInfo jobInfo : arrayListM3445b) {
                C5342k c5342kM3446e = C1576d.m3446e(jobInfo);
                if (c5342kM3446e != null) {
                    hashSet.add(c5342kM3446e.f24739a);
                } else {
                    C1576d.m3444a(jobSchedulerM3443b, jobInfo.getId());
                }
            }
        }
        Iterator it = list.iterator();
        while (true) {
            if (it.hasNext()) {
                if (!hashSet.contains((String) it.next())) {
                    C13066y.m22547e().m22549a(C1576d.f6442f, "Reconciling jobs");
                    z9 = true;
                    break;
                }
            } else {
                z9 = false;
                break;
            }
        }
        if (z9) {
            workDatabase.beginTransaction();
            try {
                C5354w c5354wMo2143h = workDatabase.mo2143h();
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    c5354wMo2143h.m12830g(-1L, (String) it2.next());
                }
                workDatabase.setTransactionSuccessful();
                workDatabase.endTransaction();
            } catch (Throwable th2) {
                workDatabase.endTransaction();
                throw th2;
            }
        }
        C5354w c5354wMo2143h2 = workDatabase2.mo2143h();
        C5346o c5346oMo2142g = workDatabase2.mo2142g();
        workDatabase2.beginTransaction();
        try {
            List<C5349r> list2 = (List) AbstractC10319z.m19575c(c5354wMo2143h2.f24803a, true, false, new C4010a(13));
            boolean z11 = (list2 == null || list2.isEmpty()) ? false : true;
            if (z11) {
                for (C5349r c5349r : list2) {
                    EnumC13047l0 enumC13047l0 = EnumC13047l0.ENQUEUED;
                    String str2 = c5349r.f24770a;
                    c5354wMo2143h2.m12833j(enumC13047l0, str2);
                    c5354wMo2143h2.m12834k(-512, str2);
                    c5354wMo2143h2.m12830g(-1L, str2);
                }
            }
            AbstractC10319z.m19575c(c5346oMo2142g.f24747a, false, true, new C4010a(11));
            workDatabase2.setTransactionSuccessful();
            workDatabase2.endTransaction();
            boolean z12 = z11 || z9;
            Long lM12815a = ((WorkDatabase) c8642l2.f36396b).mo2138c().m12815a("reschedule_needed");
            String str3 = f25745e;
            if (lM12815a != null && lM12815a.longValue() == 1) {
                C13066y.m22547e().m22549a(str3, "Rescheduling Workers.");
                c0120a0.m346g();
                c8642l2.getClass();
                ((WorkDatabase) c8642l2.f36396b).mo2138c().m12816b(new C5335d("reschedule_needed", 0L));
                return;
            }
            try {
                Intent intent = new Intent();
                intent.setComponent(new ComponentName(context, (Class<?>) ForceStopRunnable$BroadcastReceiver.class));
                intent.setAction("ACTION_FORCE_STOP_RESCHEDULE");
                PendingIntent broadcast = PendingIntent.getBroadcast(context, -1, intent, 570425344);
                if (broadcast != null) {
                    broadcast.cancel();
                }
                List<ApplicationExitInfo> historicalProcessExitReasons = ((ActivityManager) context.getSystemService("activity")).getHistoricalProcessExitReasons(null, 0, 0);
                if (historicalProcessExitReasons != null && !historicalProcessExitReasons.isEmpty()) {
                    Long lM12815a2 = ((WorkDatabase) c8642l.f36396b).mo2138c().m12815a("last_force_stop_ms");
                    long jLongValue = lM12815a2 != null ? lM12815a2.longValue() : 0L;
                    for (int i11 = 0; i11 < historicalProcessExitReasons.size(); i11++) {
                        ApplicationExitInfo applicationExitInfo = historicalProcessExitReasons.get(i11);
                        if (applicationExitInfo.getReason() == 10 && applicationExitInfo.getTimestamp() >= jLongValue) {
                            C13066y.m22547e().m22549a(str3, "Application was force-stopped, rescheduling.");
                            c0120a0.m346g();
                            configuration.f3424d.getClass();
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            c8642l.getClass();
                            ((WorkDatabase) c8642l.f36396b).mo2138c().m12816b(new C5335d("last_force_stop_ms", Long.valueOf(jCurrentTimeMillis)));
                            return;
                        }
                    }
                }
                if (z12) {
                    C13066y.m22547e().m22549a(str3, "Found unfinished work, scheduling it.");
                    AbstractC0141l.m372b(configuration, workDatabase2, c0120a0.f317e);
                }
            } catch (IllegalArgumentException | SecurityException e2) {
                if (C13066y.m22547e().f48232a <= 5) {
                    Log.w(str3, "Ignoring exception", e2);
                }
            }
        } catch (Throwable th3) {
            workDatabase2.endTransaction();
            throw th3;
        }
    }

    /* JADX INFO: renamed from: b */
    public final boolean m13176b() {
        Configuration configuration = this.f25748b.f314b;
        boolean zIsEmpty = TextUtils.isEmpty(configuration.f3432l);
        String str = f25745e;
        if (zIsEmpty) {
            C13066y.m22547e().m22549a(str, "The default process name was not specified.");
            return true;
        }
        boolean zM13184a = AbstractC5655i.m13184a(this.f25747a, configuration);
        C13066y.m22547e().m22549a(str, "Is default app process = " + zM13184a);
        return zM13184a;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Context context = this.f25747a;
        String str = f25745e;
        C0120a0 c0120a0 = this.f25748b;
        try {
            if (!m13176b()) {
                c0120a0.m345f();
                return;
            }
            while (true) {
                try {
                    AbstractC0669p0.m2087a(context);
                    C13066y.m22547e().m22549a(str, "Performing cleanup operations.");
                    try {
                        m13175a();
                        break;
                    } catch (SQLiteAccessPermException | SQLiteCantOpenDatabaseException | SQLiteConstraintException | SQLiteDatabaseCorruptException | SQLiteDatabaseLockedException | SQLiteDiskIOException | SQLiteFullException | SQLiteTableLockedException e2) {
                        int i11 = this.f25750d + 1;
                        this.f25750d = i11;
                        if (i11 >= 3) {
                            String str2 = ((UserManager) context.getSystemService(UserManager.class)).isUserUnlocked() ? "The file system on the device is in a bad state. WorkManager cannot access the app's internal data store." : "WorkManager can't be accessed from direct boot, because credential encrypted storage isn't accessible.\nDon't access or initialise WorkManager from directAware components. See https://developer.android.com/training/articles/direct-boot";
                            C13066y.m22547e().m22552d(str, str2, e2);
                            IllegalStateException illegalStateException = new IllegalStateException(str2, e2);
                            C2114a c2114a = c0120a0.f314b.f3428h;
                            if (c2114a == null) {
                                throw illegalStateException;
                            }
                            C13066y.m22547e().m22550b(str, "Routing exception to the specified exception handler", illegalStateException);
                            c2114a.accept(illegalStateException);
                            break;
                        }
                        C13066y.m22547e().m22550b(str, "Retrying after " + (((long) i11) * 300), e2);
                        try {
                            Thread.sleep(((long) this.f25750d) * 300);
                        } catch (InterruptedException unused) {
                        }
                    }
                } catch (SQLiteException e11) {
                    C13066y.m22547e().m22551c(str, "Unexpected SQLite exception during migrations");
                    IllegalStateException illegalStateException2 = new IllegalStateException("Unexpected SQLite exception during migrations", e11);
                    C2114a c2114a2 = c0120a0.f314b.f3428h;
                    if (c2114a2 == null) {
                        throw illegalStateException2;
                    }
                    c2114a2.accept(illegalStateException2);
                }
            }
            c0120a0.m345f();
        } catch (Throwable th2) {
            c0120a0.m345f();
            throw th2;
        }
    }
}
