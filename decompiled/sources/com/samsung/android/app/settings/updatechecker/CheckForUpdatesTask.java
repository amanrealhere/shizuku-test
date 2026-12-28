package com.samsung.android.app.settings.updatechecker;

import android.content.ComponentName;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.AsyncTask;
import android.os.IBinder;
import android.text.TextUtils;
import com.samsung.android.app.settings.AboutSamsungCaptureActivity;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import com.samsung.android.deviceidservice.IDeviceIdService;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import p261kb.RunnableC6343c;

/* JADX INFO: loaded from: classes.dex */
public class CheckForUpdatesTask extends AsyncTask<Void, Void, CheckForUpdates.PackageCheckResult> {

    /* JADX INFO: renamed from: a */
    public final AboutSamsungCaptureActivity f10100a;

    /* JADX INFO: renamed from: b */
    public final CheckForUpdates f10101b;

    /* JADX INFO: renamed from: c */
    public String f10102c = "";

    /* JADX INFO: renamed from: d */
    public String f10103d = "NONE";

    /* JADX INFO: renamed from: e */
    public TaskListener f10104e;

    /* JADX INFO: renamed from: f */
    public OaIdSynchronizer f10105f;

    public interface TaskListener {
        /* JADX INFO: renamed from: c */
        void mo5466c();

        /* JADX INFO: renamed from: d */
        void mo5467d();
    }

    public CheckForUpdatesTask(AboutSamsungCaptureActivity aboutSamsungCaptureActivity) {
        this.f10100a = aboutSamsungCaptureActivity;
        if (CheckForUpdates.f10097b == null) {
            CheckForUpdates.f10097b = new CheckForUpdates();
        }
        this.f10101b = CheckForUpdates.f10097b;
    }

    @Override // android.os.AsyncTask
    public final CheckForUpdates.PackageCheckResult doInBackground(Void[] voidArr) {
        boolean zBindService;
        ServiceConnection serviceConnection;
        boolean zIsEmpty = this.f10102c.isEmpty();
        AboutSamsungCaptureActivity aboutSamsungCaptureActivity = this.f10100a;
        if (zIsEmpty) {
            OaIdSynchronizer oaIdSynchronizer = new OaIdSynchronizer(aboutSamsungCaptureActivity);
            this.f10105f = oaIdSynchronizer;
            Log.m6501a("OaIdSynchronizer", "syncOaId");
            if (TextUtils.isEmpty(oaIdSynchronizer.f10111f)) {
                CountDownLatch countDownLatch = new CountDownLatch(1);
                oaIdSynchronizer.f10109d = countDownLatch;
                boolean zAwait = false;
                AtomicBoolean atomicBoolean = new AtomicBoolean(false);
                if (oaIdSynchronizer.f10108c == null) {
                    oaIdSynchronizer.f10108c = new ServiceConnection() { // from class: com.samsung.android.app.settings.updatechecker.OaIdSynchronizer.1

                        /* JADX INFO: renamed from: a */
                        public final /* synthetic */ AtomicBoolean f10112a;

                        public ServiceConnectionC22341() {
                            atomicBoolean = atomicBoolean;
                        }

                        @Override // android.content.ServiceConnection
                        public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
                            atomicBoolean.set(true);
                            IDeviceIdService iDeviceIdServiceAsInterface = IDeviceIdService.Stub.asInterface(iBinder);
                            OaIdSynchronizer oaIdSynchronizer2 = OaIdSynchronizer.this;
                            oaIdSynchronizer2.f10107b = iDeviceIdServiceAsInterface;
                            oaIdSynchronizer2.f10110e = true;
                            CountDownLatch countDownLatch2 = oaIdSynchronizer2.f10109d;
                            Log.m6504d("OaIdSynchronizer", "startRetrieveOaIdWorker");
                            if (oaIdSynchronizer2.f10107b != null) {
                                new Thread(new RunnableC6343c(16, oaIdSynchronizer2, countDownLatch2), "OaIdFetch").start();
                            } else {
                                Log.m6501a("OaIdSynchronizer", "mDeviceIdService is null");
                                countDownLatch2.countDown();
                            }
                        }

                        @Override // android.content.ServiceConnection
                        public final void onServiceDisconnected(ComponentName componentName) {
                            Log.m6501a("OaIdSynchronizer", "onServiceDisconnected");
                            OaIdSynchronizer oaIdSynchronizer2 = OaIdSynchronizer.this;
                            oaIdSynchronizer2.f10107b = null;
                            oaIdSynchronizer2.f10110e = false;
                        }
                    };
                }
                try {
                    Intent intent = new Intent();
                    intent.setClassName("com.samsung.android.deviceidservice", "com.samsung.android.deviceidservice.DeviceIdService");
                    zBindService = aboutSamsungCaptureActivity.bindService(intent, oaIdSynchronizer.f10108c, 1);
                } catch (SecurityException e2) {
                    Log.m6502b("OaIdSynchronizer", "bind failed: " + e2);
                    zBindService = false;
                }
                if (zBindService) {
                    try {
                        zAwait = countDownLatch.await(10000L, TimeUnit.MILLISECONDS);
                    } catch (InterruptedException unused) {
                        Log.m6507g("OaIdSynchronizer", "await interrupted");
                        Thread.currentThread().interrupt();
                    }
                    if (!zAwait && !atomicBoolean.get() && (serviceConnection = oaIdSynchronizer.f10108c) != null) {
                        try {
                            aboutSamsungCaptureActivity.unbindService(serviceConnection);
                        } catch (Exception e11) {
                            Log.m6501a("OaIdSynchronizer", "unbind (timeout before onServiceConnected): " + e11.getMessage());
                        }
                    }
                }
            } else {
                Log.m6501a("OaIdSynchronizer", "syncOaId : OAID is already exist.");
            }
        }
        OaIdSynchronizer oaIdSynchronizer2 = this.f10105f;
        String str = TextUtils.isEmpty(oaIdSynchronizer2.f10111f) ? "" : oaIdSynchronizer2.f10111f;
        this.f10102c = str;
        return this.f10101b.m5536a(aboutSamsungCaptureActivity, str, this.f10103d);
    }

    @Override // android.os.AsyncTask
    public final void onCancelled() {
        super.onCancelled();
    }

    @Override // android.os.AsyncTask
    public final void onPostExecute(CheckForUpdates.PackageCheckResult packageCheckResult) {
        CheckForUpdates.PackageCheckResult packageCheckResult2 = packageCheckResult;
        if (isCancelled()) {
            return;
        }
        TaskListener taskListener = this.f10104e;
        if (taskListener != null) {
            taskListener.mo5466c();
        }
        super.onPostExecute(packageCheckResult2);
    }

    @Override // android.os.AsyncTask
    public final void onPreExecute() {
        if (isCancelled()) {
            return;
        }
        TaskListener taskListener = this.f10104e;
        if (taskListener != null) {
            taskListener.mo5467d();
        }
        super.onPreExecute();
    }
}
