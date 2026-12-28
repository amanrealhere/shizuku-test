package com.samsung.android.app.smartcapture.baseutil.jobs;

import com.samsung.android.app.smartcapture.baseutil.log.Logger;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlinx.coroutines.Job;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/baseutil/jobs/CancellableJobsUtils;", "", "<init>", "()V", "baseutil_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class CancellableJobsUtils {

    /* JADX INFO: renamed from: a */
    public static final CancellableJobsUtils f13147a = new CancellableJobsUtils();

    /* JADX INFO: renamed from: b */
    public static final LoggerBase f13148b;

    /* JADX INFO: renamed from: c */
    public static final ArrayList f13149c;

    static {
        Logger.f13199a.getClass();
        f13148b = Logger.Companion.m6513b("CancellableJobsUtils");
        f13149c = new ArrayList();
    }

    private CancellableJobsUtils() {
    }

    /* JADX INFO: renamed from: a */
    public static void m6486a() {
        ArrayList<Job> arrayList = f13149c;
        synchronized (arrayList) {
            try {
                if (!arrayList.isEmpty()) {
                    f13148b.m6514d("removeOrCancelAllJobs, " + arrayList.size(), new Object[0]);
                    for (Job job : arrayList) {
                        if (job.mo2415a()) {
                            job.mo2419e(null);
                        }
                    }
                    f13149c.clear();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
