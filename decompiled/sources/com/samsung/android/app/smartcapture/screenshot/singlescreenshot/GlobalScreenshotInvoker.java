package com.samsung.android.app.smartcapture.screenshot.singlescreenshot;

import android.content.ComponentName;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import com.samsung.android.app.smartcapture.baseutil.log.Assert;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import java.util.ArrayList;
import p004a3.AbstractC0073a;
import p257k3.AbstractC6317a;

/* JADX INFO: loaded from: classes.dex */
class GlobalScreenshotInvoker extends ServiceWrapper {

    /* JADX INFO: renamed from: b */
    public final GlobalScreenshotInterface f15087b;

    /* JADX INFO: renamed from: c */
    public final ArrayList f15088c;

    /* JADX INFO: renamed from: d */
    public final ArrayList f15089d;

    public static class RequestInfo {

        /* JADX INFO: renamed from: a */
        public long f15090a;

        /* JADX INFO: renamed from: b */
        public String f15091b;

        /* JADX INFO: renamed from: c */
        public int f15092c;
    }

    public GlobalScreenshotInvoker(SingleScreenshotService singleScreenshotService) {
        this.f15093a = singleScreenshotService;
        this.f15088c = new ArrayList();
        this.f15089d = new ArrayList();
        this.f15087b = new GlobalScreenshotInterface(singleScreenshotService);
    }

    /* JADX INFO: renamed from: a */
    public static void m7433a(GlobalScreenshotInvoker globalScreenshotInvoker) {
        ArrayList arrayList = globalScreenshotInvoker.f15089d;
        if (arrayList.isEmpty()) {
            Log.m6502b("GlobalScreenshotInvoker", "invokeGlobalScreenshot : GlobalScreenShot finished. But could not find requestInfo!");
        } else {
            RequestInfo requestInfo = (RequestInfo) arrayList.remove(0);
            StringBuilder sbM169u = AbstractC0073a.m169u(System.currentTimeMillis() - requestInfo.f15090a, "invokeGlobalScreenshot : GlobalScreenShot finished. Elapsed=", "  Origin=");
            sbM169u.append(requestInfo.f15091b);
            sbM169u.append("  RemainedReq=");
            sbM169u.append(arrayList.size());
            Log.m6501a("GlobalScreenshotInvoker", sbM169u.toString());
        }
        if (arrayList.size() + globalScreenshotInvoker.f15088c.size() == 0) {
            GlobalScreenshotInterface globalScreenshotInterface = globalScreenshotInvoker.f15087b;
            globalScreenshotInterface.getClass();
            Log.m6501a("GlobalScreenshotInterface", "disconnect");
            if (globalScreenshotInterface.f15083c != null) {
                globalScreenshotInterface.f15081a.unbindService(globalScreenshotInterface.f15082b);
                globalScreenshotInterface.f15083c = null;
                globalScreenshotInterface.f15082b = null;
            }
            globalScreenshotInvoker.f15093a.stopUiSupportService();
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m7434b(RequestInfo requestInfo) {
        final RunnableC2502a runnableC2502a = new RunnableC2502a(this, 1);
        int i11 = requestInfo.f15092c;
        GlobalScreenshotInterface globalScreenshotInterface = this.f15087b;
        globalScreenshotInterface.getClass();
        Log.m6501a("GlobalScreenshotInterface", "invokeGlobalScreenshot : origin=" + i11);
        Assert.m6494b(null, globalScreenshotInterface.f15083c != null);
        Messenger messenger = new Messenger(globalScreenshotInterface.f15083c);
        Message messageObtain = Message.obtain((Handler) null, 1);
        final Looper mainLooper = Looper.getMainLooper();
        messageObtain.replyTo = new Messenger(new Handler(mainLooper) { // from class: com.samsung.android.app.smartcapture.screenshot.singlescreenshot.GlobalScreenshotInterface.2

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ RunnableC2502a f15086a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public HandlerC25012(final Looper mainLooper2) {
                super(mainLooper2);
                runnableC2502a = runnableC2502a;
            }

            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                runnableC2502a.run();
            }
        });
        messageObtain.arg1 = 0;
        messageObtain.arg2 = 0;
        Bundle bundle = new Bundle();
        bundle.putInt("capturedOrigin", i11);
        messageObtain.setData(bundle);
        try {
            messenger.send(messageObtain);
        } catch (RemoteException e2) {
            Log.m6501a("GlobalScreenshotInterface", "invokeGlobalScreenshot : e=" + e2);
        }
        this.f15089d.add(requestInfo);
    }

    /* JADX INFO: renamed from: c */
    public final void m7435c(Intent intent) {
        int iIntValue;
        final GlobalScreenshotInterface globalScreenshotInterface = this.f15087b;
        RequestInfo requestInfo = null;
        if (globalScreenshotInterface.f15082b == null) {
            final RunnableC2502a runnableC2502a = new RunnableC2502a(this, 0);
            Log.m6501a("GlobalScreenshotInterface", "connect");
            ServiceConnection serviceConnection = globalScreenshotInterface.f15082b;
            if (serviceConnection != null) {
                Log.m6502b("GlobalScreenshotInterface", "connect : Connection in progress");
            } else if (globalScreenshotInterface.f15083c != null) {
                Log.m6502b("GlobalScreenshotInterface", "connect : Already connected");
            } else if (serviceConnection != null) {
                Log.m6502b("GlobalScreenshotInterface", "connect : svcConnection is not null!");
            } else {
                globalScreenshotInterface.f15082b = new ServiceConnection() { // from class: com.samsung.android.app.smartcapture.screenshot.singlescreenshot.GlobalScreenshotInterface.1

                    /* JADX INFO: renamed from: a */
                    public final /* synthetic */ RunnableC2502a f15084a;

                    public ServiceConnectionC25001() {
                        runnableC2502a = runnableC2502a;
                    }

                    @Override // android.content.ServiceConnection
                    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
                        Log.m6501a("GlobalScreenshotInterface", "connect : onServiceConnected");
                        GlobalScreenshotInterface.this.f15083c = iBinder;
                        runnableC2502a.run();
                    }

                    @Override // android.content.ServiceConnection
                    public final void onServiceDisconnected(ComponentName componentName) {
                        Log.m6501a("GlobalScreenshotInterface", "connect : onServiceDisconnected");
                    }
                };
                ComponentName componentName = new ComponentName("com.android.systemui", "com.android.systemui.screenshot.TakeScreenshotService");
                Intent intent2 = new Intent();
                intent2.setComponent(componentName);
                try {
                    if (!globalScreenshotInterface.f15081a.bindService(intent2, globalScreenshotInterface.f15082b, 1)) {
                        Log.m6502b("GlobalScreenshotInterface", "connect : Failed to connect the screenshot service");
                        globalScreenshotInterface.f15082b = null;
                    }
                } catch (Exception e2) {
                    AbstractC6317a.m14175s(e2, "exception occurred : ", "GlobalScreenshotInterface");
                }
            }
        }
        RequestInfo requestInfo2 = new RequestInfo();
        requestInfo2.f15090a = System.currentTimeMillis();
        String stringExtra = intent != null ? intent.getStringExtra("origin") : null;
        requestInfo2.f15091b = stringExtra;
        int i11 = 0;
        while (true) {
            if (i11 >= 5) {
                Log.m6502b("GlobalScreenshotInterface", "getOriginId : Unknown origin : " + stringExtra);
                iIntValue = -1;
                break;
            }
            Object[] objArr = GlobalScreenshotInterface.f15080d[i11];
            if (objArr[0].equals(stringExtra)) {
                iIntValue = ((Integer) objArr[1]).intValue();
                break;
            }
            i11++;
        }
        requestInfo2.f15092c = iIntValue;
        Log.m6501a("GlobalScreenshotInvoker", "onStartCommand : Origin=" + requestInfo2.f15091b);
        if (iIntValue == -1) {
            Log.m6502b("GlobalScreenshotInvoker", "onStartCommand : Unknown origin : " + requestInfo2.f15091b);
            requestInfo2 = null;
        }
        ArrayList arrayList = this.f15088c;
        int size = arrayList.size();
        ArrayList arrayList2 = this.f15089d;
        int size2 = arrayList2.size() + size;
        if (size2 >= 3) {
            Log.m6502b("GlobalScreenshotInvoker", "onStartCommand : Too many request! Cnt=" + size2);
        } else {
            requestInfo = requestInfo2;
        }
        if (requestInfo == null) {
            if (size2 == 0) {
                this.f15093a.stopUiSupportService();
            }
        } else {
            if (globalScreenshotInterface.f15083c != null) {
                m7434b(requestInfo);
                return;
            }
            Log.m6501a("GlobalScreenshotInvoker", "onStartCommand : Enqueued to pending list. reqQueueSize=" + arrayList2.size());
            arrayList.add(requestInfo);
        }
    }
}
