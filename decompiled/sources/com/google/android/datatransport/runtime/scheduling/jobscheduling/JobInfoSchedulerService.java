package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import android.app.job.JobParameters;
import android.app.job.JobService;
import android.util.Base64;
import bw.C1219i;
import java.util.concurrent.Executor;
import p306m8.C7238b;
import p367p5.RunnableC8127c;
import p389q8.C8541b;
import p389q8.C8548i;
import p430rr.RunnableC9043k0;
import p608z8.AbstractC13069a;

/* JADX INFO: loaded from: classes.dex */
public class JobInfoSchedulerService extends JobService {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int f6779a = 0;

    @Override // android.app.job.JobService
    public final boolean onStartJob(JobParameters jobParameters) {
        String string = jobParameters.getExtras().getString("backendName");
        String string2 = jobParameters.getExtras().getString("extras");
        int i11 = jobParameters.getExtras().getInt("priority");
        int i12 = jobParameters.getExtras().getInt("attemptNumber");
        C8548i.m17639b(getApplicationContext());
        C7238b c7238bM17636a = C8541b.m17636a();
        if (string == null) {
            throw new NullPointerException("Null backendName");
        }
        c7238bM17636a.f30697b = string;
        c7238bM17636a.f30699d = AbstractC13069a.m22556b(i11);
        if (string2 != null) {
            c7238bM17636a.f30698c = Base64.decode(string2, 0);
        }
        C1219i c1219i = C8548i.m17638a().f36148d;
        ((Executor) c1219i.f5123f).execute(new RunnableC8127c(c1219i, c7238bM17636a.m15557i(), i12, new RunnableC9043k0(23, this, jobParameters, false)));
        return true;
    }

    @Override // android.app.job.JobService
    public final boolean onStopJob(JobParameters jobParameters) {
        return true;
    }
}
