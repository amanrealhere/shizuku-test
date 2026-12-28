package com.samsung.android.app.smartcapture.baseutil.reflections;

import android.os.IBinder;

/* JADX INFO: loaded from: classes.dex */
public abstract class ServiceManager {
    /* JADX INFO: renamed from: a */
    public static IBinder m6595a() {
        return (IBinder) MethodReflector.m6576a("android.os.ServiceManager", "getService", new Class[]{String.class}, "window");
    }
}
