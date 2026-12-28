package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.util.Base64;
import bw.C1219i;
import java.util.concurrent.Executor;
import p306m8.C7238b;
import p367p5.RunnableC8127c;
import p389q8.C8541b;
import p389q8.C8548i;
import p499v8.RunnableC10722a;
import p608z8.AbstractC13069a;

/* JADX INFO: loaded from: classes.dex */
public class AlarmManagerSchedulerBroadcastReceiver extends BroadcastReceiver {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int f6778a = 0;

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        String queryParameter = intent.getData().getQueryParameter("backendName");
        String queryParameter2 = intent.getData().getQueryParameter("extras");
        int iIntValue = Integer.valueOf(intent.getData().getQueryParameter("priority")).intValue();
        int i11 = intent.getExtras().getInt("attemptNumber");
        C8548i.m17639b(context);
        C7238b c7238bM17636a = C8541b.m17636a();
        if (queryParameter == null) {
            throw new NullPointerException("Null backendName");
        }
        c7238bM17636a.f30697b = queryParameter;
        c7238bM17636a.f30699d = AbstractC13069a.m22556b(iIntValue);
        if (queryParameter2 != null) {
            c7238bM17636a.f30698c = Base64.decode(queryParameter2, 0);
        }
        C1219i c1219i = C8548i.m17638a().f36148d;
        ((Executor) c1219i.f5123f).execute(new RunnableC8127c(c1219i, c7238bM17636a.m15557i(), i11, RunnableC10722a.f42832a));
    }
}
