package com.samsung.android.app.settings.updatechecker;

import android.content.Context;
import android.content.ServiceConnection;
import com.samsung.android.app.settings.AboutSamsungCaptureActivity;
import com.samsung.android.deviceidservice.IDeviceIdService;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: loaded from: classes.dex */
public class OaIdSynchronizer {

    /* JADX INFO: renamed from: a */
    public final Context f10106a;

    /* JADX INFO: renamed from: b */
    public IDeviceIdService f10107b;

    /* JADX INFO: renamed from: c */
    public ServiceConnection f10108c;

    /* JADX INFO: renamed from: d */
    public CountDownLatch f10109d;

    /* JADX INFO: renamed from: e */
    public boolean f10110e = false;

    /* JADX INFO: renamed from: f */
    public String f10111f = "";

    public OaIdSynchronizer(AboutSamsungCaptureActivity aboutSamsungCaptureActivity) {
        this.f10106a = aboutSamsungCaptureActivity;
    }
}
