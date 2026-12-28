package com.samsung.android.app.smartcapture.screenwriter.capture;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.view.View;
import android.view.WindowManager;
import android.view.animation.PathInterpolator;
import com.samsung.android.app.smartcapture.baseutil.content.SmartClipDataExtractor;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import com.samsung.android.app.smartcapture.baseutil.feature.Rune;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import com.samsung.android.app.smartcapture.baseutil.reflections.IWindowManager;
import com.samsung.android.app.smartcapture.baseutil.reflections.ServiceManager;
import com.samsung.android.app.smartcapture.baseutil.setting.ScreenshotCaptureSound;
import com.samsung.android.app.smartcapture.baseutil.view.NavigationBarUtils;
import com.samsung.android.app.smartcapture.baseutil.view.StatusBarUtils;
import com.samsung.android.app.smartcapture.screenwriter.ScreenWriterActivity;
import com.samsung.android.app.smartcapture.screenwriter.utils.ScreenWriterUtils;
import java.util.HashMap;
import p008a7.RunnableC0129f;
import p033bk.RunnableC1137a;
import p033bk.RunnableC1138b;

/* JADX INFO: loaded from: classes.dex */
public class GlobalScreenshot {

    /* JADX INFO: renamed from: a */
    public final Context f15394a;

    /* JADX INFO: renamed from: b */
    public final Context f15395b;

    /* JADX INFO: renamed from: c */
    public final WindowManager f15396c;

    /* JADX INFO: renamed from: d */
    public final ScreenshotCaptureSound f15397d;

    /* JADX INFO: renamed from: e */
    public Bitmap f15398e;

    /* JADX INFO: renamed from: f */
    public View f15399f;

    /* JADX INFO: renamed from: m */
    public String f15406m;

    /* JADX INFO: renamed from: n */
    public String f15407n;

    /* JADX INFO: renamed from: p */
    public int f15409p;

    /* JADX INFO: renamed from: q */
    public final int f15410q;

    /* JADX INFO: renamed from: r */
    public final int f15411r;

    /* JADX INFO: renamed from: s */
    public final boolean f15412s;

    /* JADX INFO: renamed from: t */
    public final boolean f15413t;

    /* JADX INFO: renamed from: u */
    public final int f15414u;

    /* JADX INFO: renamed from: w */
    public RunnableC1138b f15416w;

    /* JADX INFO: renamed from: x */
    public RunnableC2532a f15417x;

    /* JADX INFO: renamed from: z */
    public static final PathInterpolator f15393z = new PathInterpolator(0.7f, 0.0f, 0.7f, 1.0f);

    /* JADX INFO: renamed from: A */
    public static final PathInterpolator f15392A = new PathInterpolator(0.33f, 0.0f, 0.3f, 1.0f);

    /* JADX INFO: renamed from: g */
    public boolean f15400g = false;

    /* JADX INFO: renamed from: h */
    public boolean f15401h = false;

    /* JADX INFO: renamed from: i */
    public ServiceConnection f15402i = null;

    /* JADX INFO: renamed from: j */
    public boolean f15403j = false;

    /* JADX INFO: renamed from: k */
    public boolean f15404k = false;

    /* JADX INFO: renamed from: l */
    public String f15405l = null;

    /* JADX INFO: renamed from: o */
    public SmartClipDataExtractor.WebData f15408o = null;

    /* JADX INFO: renamed from: v */
    public final Handler f15415v = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: y */
    public boolean f15418y = false;

    public GlobalScreenshot(Context context) {
        this.f15394a = context;
        ScreenshotCaptureSound screenshotCaptureSound = new ScreenshotCaptureSound(context);
        this.f15397d = screenshotCaptureSound;
        screenshotCaptureSound.m6689a(0);
        Context contextCreateWindowContext = DeviceUtils.m6322k(context, 0).createWindowContext(ScreenWriterUtils.m7586a(), null);
        this.f15395b = contextCreateWindowContext;
        this.f15396c = (WindowManager) contextCreateWindowContext.getSystemService("window");
        this.f15412s = StatusBarUtils.m6749b();
        this.f15413t = NavigationBarUtils.m6740f(contextCreateWindowContext);
        this.f15410q = StatusBarUtils.m6748a(contextCreateWindowContext);
        this.f15411r = NavigationBarUtils.m6735a(contextCreateWindowContext);
        this.f15414u = NavigationBarUtils.m6736b(contextCreateWindowContext);
    }

    /* JADX INFO: renamed from: a */
    public final void m7510a(String str) {
        if (this.f15418y) {
            return;
        }
        Log.m6502b("GlobalScreenshot", "abort : ".concat(str));
        String str2 = this.f15405l;
        if (str2 != null) {
            new Thread(new RunnableC1137a(str2)).start();
        }
        this.f15405l = null;
        m7512c(true);
    }

    /* JADX INFO: renamed from: b */
    public final void m7511b() {
        if (this.f15418y) {
            Log.m6504d("GlobalScreenshot", "doFinish() request is already finished");
            return;
        }
        if (this.f15402i != null) {
            Log.m6504d("GlobalScreenshot", "doFinish() mConnection = " + this.f15402i);
            return;
        }
        Log.m6504d("GlobalScreenshot", "doFinish() mAniFinished : " + this.f15404k + ", mSaveFinished : " + this.f15403j);
        if (this.f15404k && this.f15403j) {
            this.f15402i = new ServiceConnection() { // from class: com.samsung.android.app.smartcapture.screenwriter.capture.GlobalScreenshot.2
                @Override // android.content.ServiceConnection
                public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
                    boolean z9;
                    Log.m6504d("GlobalScreenshot", "doFinish() onServiceConnected");
                    GlobalScreenshot globalScreenshot = GlobalScreenshot.this;
                    if (globalScreenshot.f15418y) {
                        globalScreenshot.m7514e();
                        return;
                    }
                    try {
                        Messenger messenger = new Messenger(iBinder);
                        Message messageObtain = Message.obtain((Handler) null, 2);
                        Bundle bundle = new Bundle();
                        bundle.putBinder("skipWindowToken", globalScreenshot.f15400g ? globalScreenshot.f15399f.getWindowToken() : null);
                        messageObtain.setData(bundle);
                        messageObtain.replyTo = new Messenger(new Handler(Looper.getMainLooper()) { // from class: com.samsung.android.app.smartcapture.screenwriter.capture.GlobalScreenshot.2.1
                            @Override // android.os.Handler
                            public final void handleMessage(Message message) {
                                GlobalScreenshot globalScreenshot2 = GlobalScreenshot.this;
                                if (globalScreenshot2.f15418y) {
                                    Log.m6504d("GlobalScreenshot", "doFinish() reply arrived after completion, ignore");
                                    return;
                                }
                                globalScreenshot2.f15401h = ((Boolean) message.obj).booleanValue();
                                String str = globalScreenshot2.f15405l;
                                Context context = globalScreenshot2.f15394a;
                                Intent intent = new Intent(context, (Class<?>) ScreenWriterActivity.class);
                                intent.setFlags(335609856);
                                intent.putExtra("from", "flashannotatesvc");
                                intent.putExtra("savepath", str);
                                intent.putExtra("canScrollCapture", globalScreenshot2.f15401h);
                                Rect rectM6336r = DeviceUtils.m6336r(context);
                                intent.putExtra("thumbnailBounds", rectM6336r);
                                intent.putExtra("windowSize", rectM6336r);
                                String str2 = globalScreenshot2.f15407n;
                                if (str2 != null) {
                                    intent.putExtra("backgroundPackage", str2);
                                }
                                if (globalScreenshot2.f15408o != null) {
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putParcelable("webData", globalScreenshot2.f15408o);
                                    intent.putExtra("webData", bundle2);
                                }
                                Bundle bundle3 = new Bundle();
                                bundle3.putInt("rotation", globalScreenshot2.f15409p);
                                bundle3.putBoolean("statusBarVisible", globalScreenshot2.f15412s);
                                bundle3.putBoolean("navigationBarVisible", globalScreenshot2.f15413t);
                                bundle3.putInt("statusBarHeight", globalScreenshot2.f15410q);
                                bundle3.putInt("navigationBarHeight", globalScreenshot2.f15411r);
                                intent.putExtra("globalScreenshotParams", bundle3);
                                Log.m6504d("GlobalScreenshot", "start FlashAnnotateActivity() imagePath = " + str + ", canScrollCapture = " + globalScreenshot2.f15401h);
                                try {
                                    context.startActivity(intent);
                                } finally {
                                    globalScreenshot2.m7512c(true);
                                }
                            }
                        });
                        messenger.send(messageObtain);
                        z9 = true;
                    } catch (RemoteException e2) {
                        Log.m6502b("GlobalScreenshot", "doFinish RemoteException " + e2);
                        z9 = false;
                    }
                    globalScreenshot.m7514e();
                    if (z9) {
                        return;
                    }
                    globalScreenshot.m7510a("canScrollCapture request failed");
                }

                @Override // android.content.ServiceConnection
                public final void onServiceDisconnected(ComponentName componentName) {
                    Log.m6504d("GlobalScreenshot", "doFinish() onServiceDisconnected");
                    GlobalScreenshot.this.f15402i = null;
                }
            };
            Intent intent = new Intent();
            Context context = this.f15394a;
            intent.setClassName(context, "com.samsung.android.app.smartcapture.screenshot.ScreenshotUiService");
            if (context.bindService(intent, this.f15402i, 1)) {
                return;
            }
            m7514e();
            m7510a("bindService failed");
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m7512c(boolean z9) {
        if (this.f15418y) {
            return;
        }
        this.f15418y = true;
        RunnableC1138b runnableC1138b = this.f15416w;
        if (runnableC1138b != null) {
            this.f15415v.removeCallbacks(runnableC1138b);
            this.f15416w = null;
        }
        m7514e();
        View view = this.f15399f;
        if (view != null) {
            this.f15399f = null;
            view.post(new RunnableC0129f(7, this, view));
        }
        RunnableC2532a runnableC2532a = this.f15417x;
        this.f15417x = null;
        if (!z9 || runnableC2532a == null) {
            return;
        }
        runnableC2532a.run();
    }

    /* JADX INFO: renamed from: d */
    public final Bitmap m7513d(Rect rect, int i11, int i12) {
        Bitmap bitmapM6574c;
        HashMap map = DeviceUtils.f12964a;
        boolean z9 = Rune.f13075n;
        int iM6324l = 0;
        Context context = this.f15394a;
        boolean z11 = z9 && DeviceUtils.m6295T(context);
        if (z11) {
            Log.m6504d("GlobalScreenshot", "Edge Device and Edge is Activated");
            iM6324l = DeviceUtils.m6324l(context);
            DeviceUtils.m6347w0(context, 100);
        }
        try {
            Thread.sleep(100L);
        } catch (InterruptedException unused) {
            Log.m6502b("GlobalScreenshot", "InterruptedException occurred");
        }
        try {
            bitmapM6574c = IWindowManager.Stub.m6575a(ServiceManager.m6595a()).m6574c(i12, i11, false, rect, rect.width(), rect.height());
        } catch (Exception e2) {
            android.util.Log.e("GlobalScreenshot", "semSetProcessForeground : e = " + e2);
            bitmapM6574c = null;
        }
        if (z11) {
            Log.m6504d("GlobalScreenshot", "Reset edge to previous value : " + iM6324l);
            DeviceUtils.m6347w0(context, iM6324l);
        }
        return bitmapM6574c;
    }

    /* JADX INFO: renamed from: e */
    public final void m7514e() {
        ServiceConnection serviceConnection = this.f15402i;
        if (serviceConnection == null) {
            return;
        }
        try {
            this.f15394a.unbindService(serviceConnection);
        } catch (IllegalArgumentException e2) {
            Log.m6502b("GlobalScreenshot", "unbindScreenshotUiService : " + e2);
        }
        this.f15402i = null;
    }
}
