package com.samsung.android.app.smartcapture.screenrecorder.recorder;

import android.content.Context;
import android.os.HandlerThread;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import p375pj.RunnableC8230a;

/* JADX INFO: loaded from: classes.dex */
public class FileNameMaker {

    /* JADX INFO: renamed from: h */
    public static final ArrayList f14209h = new ArrayList(List.of("System UI"));

    /* JADX INFO: renamed from: a */
    public final Context f14210a;

    /* JADX INFO: renamed from: b */
    public String f14211b;

    /* JADX INFO: renamed from: f */
    public HandlerThread f14215f;

    /* JADX INFO: renamed from: c */
    public int f14212c = 0;

    /* JADX INFO: renamed from: d */
    public final HashMap f14213d = new HashMap();

    /* JADX INFO: renamed from: e */
    public final ScheduledExecutorService f14214e = Executors.newSingleThreadScheduledExecutor();

    /* JADX INFO: renamed from: g */
    public final RunnableC8230a f14216g = new RunnableC8230a(this, 1);

    public FileNameMaker(Context context) {
        this.f14210a = context;
    }
}
