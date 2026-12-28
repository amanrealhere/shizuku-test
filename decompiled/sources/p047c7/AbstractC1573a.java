package p047c7;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.Context;
import java.util.List;
import kotlin.jvm.internal.AbstractC6405j;
import p606z6.C13066y;

/* JADX INFO: renamed from: c7.a */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1573a {

    /* JADX INFO: renamed from: a */
    public static final String f6436a;

    static {
        String strM22548g = C13066y.m22548g("SystemJobScheduler");
        AbstractC6405j.m14277e(strM22548g, "tagWithPrefix(...)");
        f6436a = strM22548g;
    }

    /* JADX INFO: renamed from: a */
    public static final List m3442a(JobScheduler jobScheduler) {
        AbstractC6405j.m14278f(jobScheduler, "<this>");
        try {
            List<JobInfo> allPendingJobs = jobScheduler.getAllPendingJobs();
            AbstractC6405j.m14277e(allPendingJobs, "getAllPendingJobs(...)");
            return allPendingJobs;
        } catch (Throwable th2) {
            C13066y.m22547e().m22552d(f6436a, "getAllPendingJobs() is not reliable on this device.", th2);
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public static final JobScheduler m3443b(Context context) {
        AbstractC6405j.m14278f(context, "<this>");
        Object systemService = context.getSystemService("jobscheduler");
        AbstractC6405j.m14276d(systemService, "null cannot be cast to non-null type android.app.job.JobScheduler");
        JobScheduler jobSchedulerForNamespace = ((JobScheduler) systemService).forNamespace("androidx.work.systemjobscheduler");
        AbstractC6405j.m14277e(jobSchedulerForNamespace, "forNamespace(...)");
        return jobSchedulerForNamespace;
    }
}
