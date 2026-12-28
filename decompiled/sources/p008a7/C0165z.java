package p008a7;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.Context;
import androidx.work.impl.WorkDatabase;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC6405j;
import p047c7.AbstractC1573a;
import p047c7.C1576d;
import p099dq.C4010a;
import p474u9.AbstractC10319z;

/* JADX INFO: renamed from: a7.z */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0165z implements Function0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f469a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C0120a0 f470b;

    public /* synthetic */ C0165z(C0120a0 c0120a0, int i11) {
        this.f469a = i11;
        this.f470b = c0120a0;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i11 = this.f469a;
        Unit unit = Unit.f28134a;
        C0120a0 c0120a0 = this.f470b;
        switch (i11) {
            case 0:
                WorkDatabase workDatabase = c0120a0.f315c;
                Context context = c0120a0.f313a;
                String str = C1576d.f6442f;
                AbstractC1573a.m3443b(context).cancelAll();
                JobScheduler jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
                ArrayList arrayListM3445b = C1576d.m3445b(context, jobScheduler);
                if (arrayListM3445b != null && !arrayListM3445b.isEmpty()) {
                    Iterator it = arrayListM3445b.iterator();
                    while (it.hasNext()) {
                        C1576d.m3444a(jobScheduler, ((JobInfo) it.next()).getId());
                    }
                }
                ((Number) AbstractC10319z.m19575c(workDatabase.mo2143h().f24803a, false, true, new C4010a(19))).intValue();
                AbstractC0141l.m372b(c0120a0.f314b, workDatabase, c0120a0.f317e);
                break;
            default:
                WorkDatabase workDatabase2 = c0120a0.f315c;
                AbstractC6405j.m14277e(workDatabase2, "getWorkDatabase(...)");
                workDatabase2.runInTransaction(new RunnableC0129f(24, workDatabase2, c0120a0));
                break;
        }
        return unit;
    }
}
