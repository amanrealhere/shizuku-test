package com.samsung.android.app.smartcapture.screenwriter;

import android.content.ComponentName;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import com.samsung.android.app.smartcapture.baseutil.log.Log;

/* JADX INFO: renamed from: com.samsung.android.app.smartcapture.screenwriter.a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC2525a implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f15386a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f15387b;

    public /* synthetic */ RunnableC2525a(int i11, Object obj) {
        this.f15386a = i11;
        this.f15387b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i11 = this.f15386a;
        Object obj = this.f15387b;
        switch (i11) {
            case 0:
                final ScreenWriterActivity screenWriterActivity = (ScreenWriterActivity) obj;
                if (screenWriterActivity.f15294M == null) {
                    screenWriterActivity.f15294M = new ServiceConnection() { // from class: com.samsung.android.app.smartcapture.screenwriter.ScreenWriterActivity.10
                        @Override // android.content.ServiceConnection
                        public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
                            ScreenWriterActivity screenWriterActivity2 = ScreenWriterActivity.this;
                            Log.m6504d("ScreenWriterActivity", "connectToScreenshotService onServiceConnected");
                            try {
                                new Messenger(iBinder).send(Message.obtain((Handler) null, 1));
                                ServiceConnection serviceConnection = screenWriterActivity2.f15294M;
                                if (serviceConnection != null) {
                                    screenWriterActivity2.unbindService(serviceConnection);
                                    screenWriterActivity2.f15294M = null;
                                }
                            } catch (RemoteException e2) {
                                Log.m6502b("ScreenWriterActivity", "connectToScreenshotService RemoteException " + e2);
                            }
                        }

                        @Override // android.content.ServiceConnection
                        public final void onServiceDisconnected(ComponentName componentName) {
                            ScreenWriterActivity.this.f15294M = null;
                            Log.m6502b("ScreenWriterActivity", "connectToScreenshotService onServiceDisconnected ");
                        }
                    };
                    Intent intent = new Intent();
                    intent.setClassName(screenWriterActivity, "com.samsung.android.app.smartcapture.screenshot.ScreenshotUiService");
                    screenWriterActivity.bindService(intent, screenWriterActivity.f15294M, 1);
                } else {
                    Log.m6502b("ScreenWriterActivity", "mScrollCaptureServiceConnection :: " + screenWriterActivity.f15294M);
                }
                break;
            case 1:
                ScreenWriterActivity.this.f15324f.m7568i(false);
                break;
            default:
                ScreenWriterActivity screenWriterActivity2 = ScreenWriterActivity.this;
                if (!screenWriterActivity2.f15340n3) {
                    screenWriterActivity2.m7463A();
                } else {
                    Log.m6504d("ScreenWriterActivity", "handleHomeKeyAfterFoldStateChange() : Fold state closed");
                    screenWriterActivity2.f15340n3 = false;
                }
                break;
        }
    }
}
