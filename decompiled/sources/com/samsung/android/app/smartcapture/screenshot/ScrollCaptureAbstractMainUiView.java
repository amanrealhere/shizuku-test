package com.samsung.android.app.smartcapture.screenshot;

import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.ServiceConnection;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.Rect;
import android.hardware.display.DisplayManager;
import android.os.AsyncTask;
import android.os.Bundle;
import android.os.Environment;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.os.UserHandle;
import android.provider.Settings;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.arcsoft.libarccommon.utils.ArcCommonLog;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.baseutil.analytics.SmartCaptureSamsungAnalyticsUtils;
import com.samsung.android.app.smartcapture.baseutil.content.SmartClipDataExtractor;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import com.samsung.android.app.smartcapture.baseutil.device.ExternalEventDetector;
import com.samsung.android.app.smartcapture.baseutil.feature.Rune;
import com.samsung.android.app.smartcapture.baseutil.file.FileUtils;
import com.samsung.android.app.smartcapture.baseutil.image.ImageUtils;
import com.samsung.android.app.smartcapture.baseutil.log.Assert;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import com.samsung.android.app.smartcapture.baseutil.scrollcapture.util.SamsungAnalyticsUtils;
import com.samsung.android.app.smartcapture.baseutil.scrollcapture.util.ScrollCaptureUtils;
import com.samsung.android.app.smartcapture.baseutil.scrollcapture.util.SettingManager;
import com.samsung.android.app.smartcapture.baseutil.sep.SepWrapper;
import com.samsung.android.app.smartcapture.baseutil.setting.GlobalScreenshotParams;
import com.samsung.android.app.smartcapture.baseutil.view.RevealImageView;
import com.samsung.android.app.smartcapture.screenshot.debug.ScrollInfoView;
import com.samsung.android.app.smartcapture.screenshot.fragment.ServiceFragment;
import com.samsung.android.app.smartcapture.screenshot.scroll.LongScreenshotValidator;
import com.samsung.android.app.smartcapture.screenshot.scroll.ScrollAreaDetectListener;
import com.samsung.android.app.smartcapture.screenshot.scroll.ScrollCaptureManager;
import com.samsung.android.app.smartcapture.screenshot.scroll.ScrollCaptureManager$estimateScrollArea$1;
import com.samsung.android.app.smartcapture.screenshot.scroll.ScrollableViewDetector;
import com.samsung.android.app.smartcapture.screenshot.scroll.TouchEventInjector;
import com.samsung.android.app.smartcapture.screenshot.scroll.model.ComposeResult;
import com.samsung.android.app.smartcapture.screenshot.scroll.model.DetectionResult;
import com.samsung.android.app.smartcapture.screenshot.scroll.model.RemoteAppViewInfo;
import com.samsung.android.sdk.cover.ScoverState;
import com.samsung.android.sdk.scs.p071ai.visual.c2pa.C2paManifestList;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.jvm.internal.AbstractC6405j;
import p234j5.C6099a;
import p257k3.AbstractC6317a;
import p261kb.RunnableC6343c;
import p303m5.ViewOnKeyListenerC7177i0;
import p474u9.AbstractC10177l0;
import tj.RunnableC9806k;

/* JADX INFO: loaded from: classes.dex */
public abstract class ScrollCaptureAbstractMainUiView extends FrameLayout implements ExternalEventDetector.EventListener {

    /* JADX INFO: renamed from: F2 */
    public static final String f14775F2 = Environment.getExternalStorageDirectory().toString() + "/LongScreenshot";

    /* JADX INFO: renamed from: G2 */
    public static final String[] f14776G2 = {"com.google.android.youtube", "com.facebook.katana", "com.facebook.lite", "com.instagram.android", "com.zhiliaoapp.musically", "com.zhiliaoapp.musically.go", "com.ss.android.ugc.trill", "com.ss.android.ugc.tiktok.lite", "com.tiktok.lite.go", "com.ss.android.ugc.aweme", "com.nhn.android.nmap", "com.nhn.android.blog", "com.sec.android.gallery3d", "net.daum.android.map"};

    /* JADX INFO: renamed from: A2 */
    public DisplayManager f14777A2;

    /* JADX INFO: renamed from: B2 */
    public Bundle f14778B2;

    /* JADX INFO: renamed from: C2 */
    public BroadcastReceiver f14779C2;

    /* JADX INFO: renamed from: D2 */
    public BroadcastReceiver f14780D2;

    /* JADX INFO: renamed from: E2 */
    public final DisplayManager.DisplayListener f14781E2;

    /* JADX INFO: renamed from: H */
    public int f14782H;

    /* JADX INFO: renamed from: L */
    public SmartClipDataExtractor.WebData f14783L;

    /* JADX INFO: renamed from: M */
    public ExtractWebDataAsyncTask f14784M;

    /* JADX INFO: renamed from: Q */
    public RevealImageView f14785Q;

    /* JADX INFO: renamed from: V1 */
    public ScrollCaptureUiAnimation f14786V1;

    /* JADX INFO: renamed from: a */
    public final ScrollCaptureBaseServiceFragment f14787a;

    /* JADX INFO: renamed from: b */
    public ExternalEventDetector f14788b;

    /* JADX INFO: renamed from: c */
    public final Context f14789c;

    /* JADX INFO: renamed from: d */
    public final Handler f14790d;

    /* JADX INFO: renamed from: e */
    public ScrollInfoView f14791e;

    /* JADX INFO: renamed from: f */
    public final ScrollCaptureManager f14792f;

    /* JADX INFO: renamed from: h2 */
    public boolean f14793h2;

    /* JADX INFO: renamed from: i2 */
    public GlobalScreenshotParams f14794i2;

    /* JADX INFO: renamed from: j2 */
    public ArrayList f14795j2;

    /* JADX INFO: renamed from: k2 */
    public ArrayList f14796k2;

    /* JADX INFO: renamed from: l2 */
    public String f14797l2;

    /* JADX INFO: renamed from: m2 */
    public boolean f14798m2;

    /* JADX INFO: renamed from: n2 */
    public boolean f14799n2;

    /* JADX INFO: renamed from: o2 */
    public int f14800o2;

    /* JADX INFO: renamed from: p2 */
    public boolean f14801p2;

    /* JADX INFO: renamed from: q2 */
    public boolean f14802q2;

    /* JADX INFO: renamed from: r2 */
    public ServiceConnection f14803r2;

    /* JADX INFO: renamed from: s */
    public boolean f14804s;

    /* JADX INFO: renamed from: s2 */
    public boolean f14805s2;

    /* JADX INFO: renamed from: t2 */
    public boolean f14806t2;

    /* JADX INFO: renamed from: u2 */
    public String f14807u2;

    /* JADX INFO: renamed from: v2 */
    public Runnable f14808v2;

    /* JADX INFO: renamed from: w2 */
    public boolean f14809w2;

    /* JADX INFO: renamed from: x2 */
    public boolean f14810x2;

    /* JADX INFO: renamed from: y2 */
    public boolean f14811y2;

    /* JADX INFO: renamed from: z2 */
    public int f14812z2;

    /* JADX INFO: renamed from: com.samsung.android.app.smartcapture.screenshot.ScrollCaptureAbstractMainUiView$2 */
    public class C24822 extends BroadcastReceiver {
        public C24822() {
        }

        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            boolean zM7376b;
            if ("com.android.systemui.screenshot.scroll.action.LONG_SCREENSHOT_IMAGE_FILE_READY".equals(intent.getAction())) {
                Log.m6504d("ScrollCaptureAbstractMainUiView", "Long screenshot received from remote request");
                String str = ScrollCaptureAbstractMainUiView.f14775F2;
                ScrollCaptureAbstractMainUiView scrollCaptureAbstractMainUiView = ScrollCaptureAbstractMainUiView.this;
                LongScreenshotValidator longScreenshotValidator = new LongScreenshotValidator(scrollCaptureAbstractMainUiView.f14789c);
                String previousImageFilePath = scrollCaptureAbstractMainUiView.getPreviousImageFilePath();
                String longScreenshotFilePath = scrollCaptureAbstractMainUiView.f14807u2;
                AbstractC6405j.m14278f(longScreenshotFilePath, "longScreenshotFilePath");
                Bitmap bitmapM6472i = ImageUtils.m6472i(longScreenshotFilePath);
                boolean z9 = false;
                if (bitmapM6472i == null) {
                    Log.m6502b("LongScreenshotValidator", "validate: Failed to load long screenshot image");
                } else {
                    try {
                        if (previousImageFilePath != null) {
                            bitmapM6472i = ImageUtils.m6472i(previousImageFilePath);
                            if (bitmapM6472i != null) {
                                Log.m6504d("LongScreenshotValidator", "previousBitmap: " + bitmapM6472i.getWidth() + ArcCommonLog.TAG_COMMA + bitmapM6472i.getHeight());
                                Log.m6504d("LongScreenshotValidator", "longScreenshotBitmap: " + bitmapM6472i.getWidth() + ArcCommonLog.TAG_COMMA + bitmapM6472i.getHeight());
                                if (bitmapM6472i.getWidth() == bitmapM6472i.getWidth()) {
                                    zM7376b = longScreenshotValidator.m7376b(bitmapM6472i, bitmapM6472i);
                                    if (!zM7376b) {
                                        Log.m6502b("LongScreenshotValidator", "validate: Insufficient overlapping area detected");
                                    }
                                } else {
                                    zM7376b = true;
                                }
                                if (!bitmapM6472i.isRecycled() && !bitmapM6472i.isRecycled()) {
                                    boolean z11 = ((float) bitmapM6472i.getWidth()) >= ((float) bitmapM6472i.getWidth()) * 0.9f;
                                    boolean z12 = ((float) bitmapM6472i.getHeight()) >= ((float) bitmapM6472i.getHeight()) * 0.9f;
                                    if (z11 && z12 && LongScreenshotValidator.m7374a(bitmapM6472i)) {
                                        Log.m6502b("LongScreenshotValidator", "validate: Image has large full-width black band (invalid long screenshot)");
                                        bitmapM6472i.recycle();
                                    }
                                }
                                bitmapM6472i.recycle();
                                if (LongScreenshotValidator.m7375c(bitmapM6472i) || zM7376b) {
                                    Log.m6504d("LongScreenshotValidator", "validate: Image validation passed");
                                    bitmapM6472i.recycle();
                                    z9 = true;
                                } else {
                                    Log.m6502b("LongScreenshotValidator", "validate: Image is mostly black screen");
                                }
                            } else {
                                Log.m6507g("LongScreenshotValidator", "validate: Failed to load previous image, skipping size validation");
                            }
                            bitmapM6472i.recycle();
                        } else {
                            Log.m6507g("LongScreenshotValidator", "validate: Previous image path not available, skipping size validation");
                        }
                        zM7376b = true;
                        if (LongScreenshotValidator.m7375c(bitmapM6472i)) {
                        }
                        Log.m6504d("LongScreenshotValidator", "validate: Image validation passed");
                        bitmapM6472i.recycle();
                        z9 = true;
                    } catch (Throwable th2) {
                        throw th2;
                    } finally {
                        bitmapM6472i.recycle();
                    }
                }
                scrollCaptureAbstractMainUiView.f14806t2 = z9;
                scrollCaptureAbstractMainUiView.f14790d.postDelayed(new RunnableC2492d(2, this), 2500L);
            }
        }
    }

    /* JADX INFO: renamed from: com.samsung.android.app.smartcapture.screenshot.ScrollCaptureAbstractMainUiView$4 */
    class RunnableC24844 implements Runnable {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ boolean f14816a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ Bitmap f14817b;

        public RunnableC24844(boolean z9, Bitmap bitmap) {
            this.f14816a = z9;
            this.f14817b = bitmap;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ScrollCaptureManager scrollCaptureManager = ScrollCaptureAbstractMainUiView.this.f14792f;
            boolean z9 = this.f14816a;
            Bitmap bitmap = this.f14817b;
            if (z9) {
                scrollCaptureManager.m7405r(bitmap, new ScrollCaptureManager.OnScrollFinishListener() { // from class: com.samsung.android.app.smartcapture.screenshot.ScrollCaptureAbstractMainUiView.4.1
                    @Override // com.samsung.android.app.smartcapture.screenshot.scroll.ScrollCaptureManager.OnScrollFinishListener
                    /* JADX INFO: renamed from: a */
                    public final void mo7342a(ComposeResult composeResult) {
                        ScrollCaptureAbstractMainUiView scrollCaptureAbstractMainUiView = ScrollCaptureAbstractMainUiView.this;
                        if (!scrollCaptureAbstractMainUiView.f14787a.m7366c()) {
                            Log.m6502b("ScrollCaptureAbstractMainUiView", "onScrollFinished : Service is not available");
                            return;
                        }
                        scrollCaptureAbstractMainUiView.mo7288i(composeResult);
                        if (composeResult == ComposeResult.SUCCESS) {
                            scrollCaptureAbstractMainUiView.mo7289n(this);
                        }
                    }
                });
            } else {
                scrollCaptureManager.m7405r(bitmap, new ScrollCaptureManager.OnScrollFinishListener() { // from class: com.samsung.android.app.smartcapture.screenshot.f
                    @Override // com.samsung.android.app.smartcapture.screenshot.scroll.ScrollCaptureManager.OnScrollFinishListener
                    /* JADX INFO: renamed from: a */
                    public final void mo7342a(ComposeResult composeResult) {
                        ScrollCaptureAbstractMainUiView scrollCaptureAbstractMainUiView = ScrollCaptureAbstractMainUiView.this;
                        if (!scrollCaptureAbstractMainUiView.f14787a.m7366c()) {
                            Log.m6502b("ScrollCaptureAbstractMainUiView", "onScrollFinished : Service is not available");
                            return;
                        }
                        if (scrollCaptureAbstractMainUiView.f14801p2) {
                            Log.m6502b("ScrollCaptureAbstractMainUiView", "onScrollFinished : already UI close requested");
                            return;
                        }
                        if (composeResult == ComposeResult.NO_OVERLAPPED_AREA || composeResult == ComposeResult.SAME_IMAGE || composeResult == ComposeResult.SUCCESS) {
                            scrollCaptureAbstractMainUiView.mo7293x();
                        }
                        scrollCaptureAbstractMainUiView.mo7288i(composeResult);
                        scrollCaptureAbstractMainUiView.mo7292w();
                    }
                });
            }
        }
    }

    /* JADX INFO: renamed from: com.samsung.android.app.smartcapture.screenshot.ScrollCaptureAbstractMainUiView$5 */
    class ServiceConnectionC24855 implements ServiceConnection {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ UserHandle f14820a;

        /* JADX INFO: renamed from: com.samsung.android.app.smartcapture.screenshot.ScrollCaptureAbstractMainUiView$5$1, reason: invalid class name */
        class AnonymousClass1 extends Handler {
            public AnonymousClass1() {
            }

            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                ScrollCaptureAbstractMainUiView scrollCaptureAbstractMainUiView = ScrollCaptureAbstractMainUiView.this;
                int i11 = message.what;
                if (i11 == 210) {
                    Log.m6504d("ScrollCaptureAbstractMainUiView", "Scrollable target window found. Waiting for long screenshot file to be ready...");
                    scrollCaptureAbstractMainUiView.f14809w2 = true;
                } else {
                    if (i11 != 211) {
                        return;
                    }
                    Log.m6502b("ScrollCaptureAbstractMainUiView", "No scrollable target window found!!");
                    scrollCaptureAbstractMainUiView.f14809w2 = true;
                    scrollCaptureAbstractMainUiView.f14790d.postDelayed(new RunnableC2492d(3, this), 2500L);
                }
            }
        }

        public ServiceConnectionC24855(UserHandle userHandle) {
            this.f14820a = userHandle;
        }

        @Override // android.content.ServiceConnection
        public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            Log.m6504d("ScrollCaptureAbstractMainUiView", "Remote screenshot service connected for scroll capture request");
            ScrollCaptureAbstractMainUiView scrollCaptureAbstractMainUiView = ScrollCaptureAbstractMainUiView.this;
            if (scrollCaptureAbstractMainUiView.f14810x2) {
                Log.m6502b("ScrollCaptureAbstractMainUiView", "Scroll capture request already sent. Ignore reconnection");
                return;
            }
            scrollCaptureAbstractMainUiView.f14810x2 = true;
            Message messageObtain = Message.obtain();
            messageObtain.what = 200;
            messageObtain.replyTo = new Messenger(new AnonymousClass1());
            Bundle bundle = new Bundle();
            bundle.putParcelable("userHandle", this.f14820a);
            bundle.putInt("captureType", scrollCaptureAbstractMainUiView.f14794i2.f13388b);
            bundle.putSerializable("requestId", scrollCaptureAbstractMainUiView.f14794i2.f13395i);
            bundle.putString("imageFilePathToSave", scrollCaptureAbstractMainUiView.f14807u2);
            messageObtain.setData(bundle);
            try {
                new Messenger(iBinder).send(messageObtain);
            } catch (RemoteException e2) {
                throw new RuntimeException(e2);
            }
        }

        @Override // android.content.ServiceConnection
        public final void onServiceDisconnected(ComponentName componentName) {
            ScrollCaptureAbstractMainUiView scrollCaptureAbstractMainUiView = ScrollCaptureAbstractMainUiView.this;
            if (scrollCaptureAbstractMainUiView.f14811y2) {
                return;
            }
            Log.m6502b("ScrollCaptureAbstractMainUiView", "Remote screenshot service disconnected during scroll capture request");
            scrollCaptureAbstractMainUiView.m7331f();
        }
    }

    public ScrollCaptureAbstractMainUiView(Context context, ScrollCaptureBaseServiceFragment scrollCaptureBaseServiceFragment, Intent intent) {
        super(context);
        Handler handler = new Handler();
        this.f14790d = handler;
        this.f14804s = false;
        this.f14782H = 0;
        this.f14783L = null;
        this.f14793h2 = true;
        this.f14794i2 = null;
        this.f14797l2 = "";
        this.f14798m2 = false;
        this.f14799n2 = false;
        this.f14800o2 = 0;
        this.f14801p2 = false;
        this.f14802q2 = false;
        this.f14805s2 = false;
        this.f14806t2 = false;
        this.f14809w2 = false;
        this.f14810x2 = false;
        this.f14811y2 = false;
        this.f14812z2 = -1;
        this.f14778B2 = null;
        this.f14779C2 = new BroadcastReceiver() { // from class: com.samsung.android.app.smartcapture.screenshot.ScrollCaptureAbstractMainUiView.1
            @Override // android.content.BroadcastReceiver
            public final void onReceive(Context context2, Intent intent2) {
                String action = intent2.getAction();
                Log.m6504d("ScrollCaptureAbstractMainUiView", "BroadcastReceiver onReceiver() - action: " + action);
                boolean zEquals = "android.intent.action.CLOSE_SYSTEM_DIALOGS".equals(action);
                String stringExtra = intent2.getStringExtra("reason");
                boolean zEquals2 = "android.intent.action.SCREEN_OFF".equals(action);
                ScrollCaptureAbstractMainUiView scrollCaptureAbstractMainUiView = ScrollCaptureAbstractMainUiView.this;
                if (zEquals2 || zEquals || "com.samsung.android.action.START_DOCK_OR_HOME".equals(action) || "com.android.server.smartclip.GAC_RAKEINSERVICE".equals(action) || "com.samsung.android.launcher.TASKBAR_PERFORMED".equals(action) || "android.intent.action.QUICKMEMO_LAUNCH".equals(action) || "com.samsung.sec.android.clockpackage.alarm.ALARM_ALERT".equals(action)) {
                    if (zEquals && stringExtra == null && scrollCaptureAbstractMainUiView.f14802q2) {
                        return;
                    }
                    scrollCaptureAbstractMainUiView.mo7287d();
                    if (scrollCaptureAbstractMainUiView.m7330c(false)) {
                        scrollCaptureAbstractMainUiView.setUiVisibility(false);
                        if ("com.samsung.android.action.START_DOCK_OR_HOME".equals(action) || (zEquals && "homekey".equals(stringExtra))) {
                            HashMap map = SamsungAnalyticsUtils.f13370a;
                            SmartCaptureSamsungAnalyticsUtils.m6196b("340", "3408", "Home");
                            return;
                        } else {
                            if (zEquals && "recentapps".equals(stringExtra)) {
                                HashMap map2 = SamsungAnalyticsUtils.f13370a;
                                SmartCaptureSamsungAnalyticsUtils.m6196b("340", "3408", "Recent");
                                return;
                            }
                            return;
                        }
                    }
                    return;
                }
                if (!"com.samsung.intent.action.EMERGENCY_STATE_CHANGED".equals(action)) {
                    if ("com.samsung.systemui.statusbar.EXPANDED".equals(action) || "com.samsung.systemui.statusbar.COLLAPSED".equals(action)) {
                        Log.m6504d("ScrollCaptureAbstractMainUiView", "Status bar expanded/collapsed. Closing scrollCapture toolbar and guide pop-up");
                        scrollCaptureAbstractMainUiView.mo7287d();
                        if (scrollCaptureAbstractMainUiView.f14787a.m7366c()) {
                            scrollCaptureAbstractMainUiView.m7330c(true);
                            return;
                        }
                        return;
                    }
                    return;
                }
                Log.m6504d("ScrollCaptureAbstractMainUiView", "emergency state changed (reason = " + stringExtra + ")");
                if (stringExtra != null) {
                    if (stringExtra.equals(String.valueOf(2)) || stringExtra.equals(String.valueOf(4))) {
                        scrollCaptureAbstractMainUiView.f14793h2 = false;
                    }
                }
            }
        };
        this.f14780D2 = new C24822();
        this.f14781E2 = new DisplayManager.DisplayListener() { // from class: com.samsung.android.app.smartcapture.screenshot.ScrollCaptureAbstractMainUiView.3
            @Override // android.hardware.display.DisplayManager.DisplayListener
            public final void onDisplayAdded(int i11) {
            }

            @Override // android.hardware.display.DisplayManager.DisplayListener
            public final void onDisplayChanged(int i11) {
                ScrollCaptureAbstractMainUiView scrollCaptureAbstractMainUiView = ScrollCaptureAbstractMainUiView.this;
                int iM6334q = DeviceUtils.m6334q(scrollCaptureAbstractMainUiView.f14789c);
                Log.m6504d("ScrollCaptureAbstractMainUiView", AbstractC6317a.m14167k("onDisplayChanged: displayId = ", ", lidState = ", " (1:Close, 0:Open)", i11, iM6334q));
                int i12 = scrollCaptureAbstractMainUiView.f14812z2;
                if (i12 == -1 || i12 == iM6334q) {
                    return;
                }
                scrollCaptureAbstractMainUiView.f14812z2 = iM6334q;
                Log.m6504d("ScrollCaptureAbstractMainUiView", "onDisplayChanged : closeUi");
                scrollCaptureAbstractMainUiView.m7330c(false);
            }

            @Override // android.hardware.display.DisplayManager.DisplayListener
            public final void onDisplayRemoved(int i11) {
            }
        };
        this.f14789c = context;
        this.f14787a = scrollCaptureBaseServiceFragment;
        handler.post(new RunnableC6343c(23, this, intent));
        this.f14792f = scrollCaptureBaseServiceFragment.f14823i;
    }

    /* JADX INFO: renamed from: a */
    public final void m7329a(String str) {
        if (this.f14791e != null) {
            this.f14790d.post(new RunnableC6343c(22, this, str));
        }
    }

    /* JADX INFO: renamed from: b */
    public abstract ScrollInfoView mo7286b();

    /* JADX INFO: renamed from: c */
    public final boolean m7330c(boolean z9) {
        Log.m6504d("ScrollCaptureAbstractMainUiView", "closeUi : Play anim = " + z9);
        if (this.f14779C2 != null) {
            try {
                try {
                    getContext().unregisterReceiver(this.f14779C2);
                } catch (IllegalArgumentException e2) {
                    Log.m6502b("ScrollCaptureAbstractMainUiView", "Receiver not registered " + e2);
                }
                this.f14779C2 = null;
            } catch (Throwable th2) {
                this.f14779C2 = null;
                throw th2;
            }
        }
        if (Rune.f12993B && this.f14800o2 == 1) {
            Settings.Global.putInt(getContext().getContentResolver(), "sem_support_scroll_filter", 1);
        }
        if (this.f14801p2) {
            Log.m6502b("ScrollCaptureAbstractMainUiView", "closeUi : Already UI close requested");
            return false;
        }
        this.f14801p2 = true;
        ScrollCaptureManager scrollCaptureManager = this.f14792f;
        if (scrollCaptureManager != null) {
            scrollCaptureManager.f14948A = true;
            this.f14792f.f14949B = true;
        }
        if (!mo7290o(z9)) {
            this.f14787a.m7368f();
        }
        return true;
    }

    /* JADX INFO: renamed from: d */
    public abstract void mo7287d();

    @Override // com.samsung.android.app.smartcapture.baseutil.device.ExternalEventDetector.EventListener
    /* JADX INFO: renamed from: e */
    public final void mo5608e(int i11) {
        Log.m6504d("ScrollCaptureAbstractMainUiView", "onCallStateChanged : callState = " + i11);
        if (i11 == 1 && m7330c(false)) {
            setUiVisibility(false);
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m7331f() {
        if (this.f14811y2) {
            return;
        }
        this.f14811y2 = true;
        setProgressVisibility(false);
        ServiceConnection serviceConnection = this.f14803r2;
        if (serviceConnection != null) {
            this.f14789c.unbindService(serviceConnection);
            this.f14803r2 = null;
        }
        if (this.f14780D2 != null) {
            try {
                try {
                    getContext().unregisterReceiver(this.f14780D2);
                } catch (IllegalArgumentException e2) {
                    Log.m6502b("ScrollCaptureAbstractMainUiView", "Receiver not registered " + e2);
                }
                this.f14780D2 = null;
            } catch (Throwable th2) {
                this.f14780D2 = null;
                throw th2;
            }
        }
        this.f14808v2.run();
    }

    /* JADX INFO: renamed from: g */
    public final void m7332g(ScrollAreaDetectListener scrollAreaDetectListener) {
        this.f14804s = true;
        ImageView imageView = (ImageView) findViewById(R.id.blind_image);
        ScrollCaptureManager scrollCaptureManager = this.f14792f;
        synchronized (scrollCaptureManager) {
            try {
                Rect rectM6618c = ScrollCaptureUtils.m6618c(imageView);
                scrollCaptureManager.f14954a.mo6511c("estimateScrollArea : Blind rect=" + rectM6618c, new Object[0]);
                if (rectM6618c.width() == 0 || rectM6618c.height() == 0) {
                    scrollCaptureManager.f14954a.mo6510b("estimateScrollArea : It seems that the blind view is not layouted.", new Object[0]);
                    rectM6618c = null;
                }
                scrollCaptureManager.m7406s(imageView, scrollCaptureManager.m7392e(rectM6618c));
                ScrollCaptureUtils.m6620e(scrollCaptureManager.f14971r, new ScrollCaptureManager$estimateScrollArea$1(scrollCaptureManager, scrollCaptureManager.m7391d(), scrollAreaDetectListener, imageView));
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public ServiceFragment getFragment() {
        return this.f14787a;
    }

    public String getPreviousImageFilePath() {
        return null;
    }

    public ScrollCaptureManager getScrollCaptureManager() {
        return this.f14787a.f14823i;
    }

    public Bitmap getScrollCapturedBitmap() {
        Bitmap bitmapM7381e;
        if (!m7334k()) {
            Log.m6502b("ScrollCaptureAbstractMainUiView", "getScrollCapturedBitmap : No scroll captured bitmap");
            return null;
        }
        if (this.f14805s2) {
            return ImageUtils.m6472i(this.f14807u2);
        }
        ScrollCaptureManager scrollCaptureManager = this.f14792f;
        synchronized (scrollCaptureManager) {
            bitmapM7381e = scrollCaptureManager.f14956c.m7381e();
        }
        return bitmapM7381e;
    }

    /* JADX INFO: renamed from: h */
    public final void m7333h() {
        if (this.f14783L != null) {
            Log.m6501a("ScrollCaptureAbstractMainUiView", "extractWebData : Web data already exists!!");
            return;
        }
        ExtractWebDataAsyncTask extractWebDataAsyncTask = this.f14784M;
        if (extractWebDataAsyncTask != null && extractWebDataAsyncTask.getStatus() == AsyncTask.Status.RUNNING) {
            Log.m6501a("ScrollCaptureAbstractMainUiView", "extractWebData : mExtractWebDataAsyncTask is running");
            return;
        }
        Context context = getContext();
        ExtractWebDataAsyncTask extractWebDataAsyncTask2 = new ExtractWebDataAsyncTask(context, DeviceUtils.m6348x(context), getWindowToken());
        this.f14784M = extractWebDataAsyncTask2;
        extractWebDataAsyncTask2.f14696d = new C6099a(21, this);
        extractWebDataAsyncTask2.execute(new Void[0]);
    }

    /* JADX INFO: renamed from: i */
    public abstract void mo7288i(ComposeResult composeResult);

    @Override // com.samsung.android.app.smartcapture.baseutil.device.ExternalEventDetector.EventListener
    /* JADX INFO: renamed from: j */
    public final void mo5610j(boolean z9) {
        Log.m6504d("ScrollCaptureAbstractMainUiView", "onOneHandOperationRunningStateChanged : isRunning = " + z9);
        if (z9) {
            this.f14793h2 = false;
            setScrollButtonEnabled(false);
        } else {
            this.f14790d.postDelayed(new RunnableC9806k(this, 0), 100L);
        }
    }

    /* JADX INFO: renamed from: k */
    public final synchronized boolean m7334k() {
        Rect rect;
        boolean z9;
        try {
            ScrollCaptureManager scrollCaptureManager = this.f14792f;
            synchronized (scrollCaptureManager) {
                rect = scrollCaptureManager.f14968o;
            }
            z9 = true;
            if (rect == null || this.f14792f.m7396i() <= 1) {
                if (!this.f14806t2) {
                    z9 = false;
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return z9;
    }

    /* JADX INFO: renamed from: l */
    public final boolean m7335l() {
        GlobalScreenshotParams globalScreenshotParams = this.f14794i2;
        return globalScreenshotParams != null && globalScreenshotParams.f13388b == 101;
    }

    /* JADX INFO: renamed from: m */
    public final boolean m7336m() {
        GlobalScreenshotParams globalScreenshotParams = this.f14794i2;
        if (globalScreenshotParams == null) {
            return false;
        }
        int i11 = globalScreenshotParams.f13388b;
        return i11 == 2 || i11 == 100;
    }

    /* JADX INFO: renamed from: n */
    public abstract void mo7289n(ScrollCaptureManager.OnScrollFinishListener onScrollFinishListener);

    /* JADX INFO: renamed from: o */
    public abstract boolean mo7290o(boolean z9);

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        Log.m6504d("ScrollCaptureAbstractMainUiView", "onAttachedToWindow");
        super.onAttachedToWindow();
        if (Rune.f12993B) {
            int i11 = Settings.Global.getInt(getContext().getContentResolver(), "sem_support_scroll_filter", 1);
            this.f14800o2 = i11;
            if (i11 == 1) {
                Settings.Global.putInt(getContext().getContentResolver(), "sem_support_scroll_filter", 0);
            }
        }
        if (getChildCount() == 0) {
            Log.m6502b("ScrollCaptureAbstractMainUiView", "onAttachedToWindow : onAttachedToWindow() should be called after inflate child views!");
            throw new IllegalStateException("onAttachedToWindow() should be called after inflate child views!");
        }
        ScrollCaptureManager scrollCaptureManager = getScrollCaptureManager();
        ArrayList arrayList = ScrollCaptureUtils.f13371a;
        Context context = this.f14789c;
        PackageManager packageManager = context.getPackageManager();
        boolean zHasSystemFeature = packageManager != null ? packageManager.hasSystemFeature("com.samsung.android.app.scrollcapture.DEBUG") : false;
        if (!zHasSystemFeature) {
            String str = (String) SettingManager.m6622b(context).f13381b.get("enableDebugMode");
            zHasSystemFeature = str == null ? false : Boolean.valueOf(str).booleanValue();
        }
        if (zHasSystemFeature) {
            this.f14791e = mo7286b();
        }
        setFocusableInTouchMode(true);
        View decorView = getRootView();
        ScrollInfoView scrollInfoView = this.f14791e;
        scrollCaptureManager.getClass();
        AbstractC6405j.m14278f(decorView, "decorView");
        scrollCaptureManager.f14971r = decorView;
        IBinder windowToken = decorView.getWindowToken();
        scrollCaptureManager.f14972s = windowToken;
        scrollCaptureManager.f14973t = scrollInfoView;
        Context context2 = scrollCaptureManager.f14966m;
        if (context2 != null) {
            TouchEventInjector.f15034f.getClass();
            scrollCaptureManager.f14955b = TouchEventInjector.Companion.m7429a(context2, windowToken);
        }
        ExternalEventDetector externalEventDetector = new ExternalEventDetector(getContext());
        this.f14788b = externalEventDetector;
        externalEventDetector.m6363a(this);
        if (DeviceUtils.m6341t0()) {
            this.f14812z2 = DeviceUtils.m6334q(context);
            DisplayManager displayManager = (DisplayManager) context.getSystemService("display");
            this.f14777A2 = displayManager;
            if (displayManager != null) {
                displayManager.registerDisplayListener(this.f14781E2, null);
            }
        }
        boolean zM7388c = ScrollCaptureManager.m7388c(getContext(), getWindowToken());
        this.f14786V1 = new ScrollCaptureUiAnimation();
        if (!zM7388c) {
            Log.m6504d("ScrollCaptureAbstractMainUiView", "!canScrollCapture");
            this.f14793h2 = false;
        }
        if (DeviceUtils.m6323k0(getContext())) {
            Log.m6502b("ScrollCaptureAbstractMainUiView", "onAttachedToWindow : One hand operation is enabled");
            this.f14793h2 = false;
        }
    }

    @Override // com.samsung.android.app.smartcapture.baseutil.device.ExternalEventDetector.EventListener
    public final void onCoverStateChanged(ScoverState scoverState) {
        if (scoverState.getSwitchState()) {
            Log.m6504d("ScrollCaptureAbstractMainUiView", "onCoverStateChanged : open");
        } else {
            Log.m6504d("ScrollCaptureAbstractMainUiView", "onCoverStateChanged : close");
            m7330c(false);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        DisplayManager displayManager;
        Log.m6504d("ScrollCaptureAbstractMainUiView", "onDetachedFromWindow");
        if (this.f14779C2 != null) {
            try {
                try {
                    getContext().unregisterReceiver(this.f14779C2);
                } catch (IllegalArgumentException e2) {
                    Log.m6502b("ScrollCaptureAbstractMainUiView", "Receiver not registered " + e2);
                }
                this.f14779C2 = null;
            } catch (Throwable th2) {
                this.f14779C2 = null;
                throw th2;
            }
        }
        ExternalEventDetector externalEventDetector = this.f14788b;
        if (externalEventDetector != null) {
            externalEventDetector.m6364b(this);
        }
        if (DeviceUtils.m6341t0() && (displayManager = this.f14777A2) != null) {
            try {
                displayManager.unregisterDisplayListener(this.f14781E2);
            } catch (IllegalArgumentException e11) {
                Log.m6502b("ScrollCaptureAbstractMainUiView", e11.toString());
            }
        }
        super.onDetachedFromWindow();
    }

    /* JADX INFO: renamed from: p */
    public void mo7291p(Intent intent) {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.SCREEN_OFF");
        intentFilter.addAction("android.intent.action.CLOSE_SYSTEM_DIALOGS");
        intentFilter.addAction("com.samsung.android.action.START_DOCK_OR_HOME");
        intentFilter.addAction("android.intent.action.QUICKMEMO_LAUNCH");
        intentFilter.addAction("com.samsung.pen.INSERT");
        intentFilter.addAction("com.samsung.intent.action.EMERGENCY_STATE_CHANGED");
        intentFilter.addAction("com.samsung.android.launcher.TASKBAR_PERFORMED");
        IntentFilter intentFilter2 = new IntentFilter();
        intentFilter2.addAction("com.android.server.smartclip.GAC_RAKEINSERVICE");
        intentFilter2.addAction("com.sec.android.intent.action.AIR_BUTTON");
        intentFilter2.addAction("com.samsung.sec.android.clockpackage.alarm.ALARM_ALERT");
        intentFilter2.addAction("com.samsung.systemui.statusbar.EXPANDED");
        intentFilter2.addAction("com.samsung.systemui.statusbar.COLLAPSED");
        getContext().registerReceiver(this.f14779C2, intentFilter, 4);
        getContext().registerReceiver(this.f14779C2, intentFilter2, 2);
        if (intent != null) {
            Bundle bundleExtra = intent.getBundleExtra("globalScreenshotParams");
            this.f14778B2 = bundleExtra;
            this.f14794i2 = GlobalScreenshotParams.m6680a(bundleExtra);
        }
    }

    /* JADX INFO: renamed from: q */
    public void mo7310q() {
    }

    /* JADX INFO: renamed from: r */
    public final void m7337r(DetectionResult detectionResult) {
        RemoteAppViewInfo remoteAppViewInfo = detectionResult.f15046d;
        Rect rect = detectionResult.f15043a;
        int i11 = remoteAppViewInfo != null ? remoteAppViewInfo.f15060a : 0;
        Log.m6504d("ScrollCaptureAbstractMainUiView", "onScrollAreaDetected : Detected scroll area = " + rect + " Hash=@" + Integer.toHexString(i11).toUpperCase());
        int i12 = detectionResult.f15044b;
        this.f14782H = i12;
        String str = C2paManifestList.UNKNOWN_VALUE;
        if (i12 == 0) {
            str = "ERROR";
        } else if (i12 == 1) {
            str = "BY_DRAG";
        } else if (i12 == 2) {
            str = "BY_VIEW_POS";
        } else if (i12 == 3) {
            str = "BY_WEB_VIEW";
        }
        m7329a("Detected scroll area = " + detectionResult.f15043a);
        m7329a("Detection type = ".concat(str));
        if (remoteAppViewInfo != null) {
            m7329a("Hash = @" + Integer.toHexString(i11).toUpperCase() + " Rect = " + remoteAppViewInfo.f15061b);
            Iterator it = remoteAppViewInfo.f15062c.iterator();
            while (it.hasNext()) {
                m7329a("  + " + ((String) it.next()));
            }
            ScrollableViewDetector.f15023d.m7424a(this.f14789c);
            this.f14799n2 = ScrollableViewDetector.m7420e(remoteAppViewInfo);
        }
        ScrollInfoView scrollInfoView = this.f14791e;
        if (scrollInfoView != null) {
            int i13 = getScrollCaptureManager().f14957d;
            scrollInfoView.f14885b = rect;
            scrollInfoView.f14886c = i13;
            if (rect != null) {
                View viewFindViewById = scrollInfoView.findViewById(R.id.log_scroller);
                viewFindViewById.setLeft(rect.left + i13 + 10);
                viewFindViewById.setTop(rect.top + 10);
                viewFindViewById.setRight((rect.right - i13) - 10);
                viewFindViewById.setBottom(rect.bottom - 10);
            }
            scrollInfoView.invalidate();
            if (remoteAppViewInfo != null) {
                this.f14791e.setScrollTargetViewRect(remoteAppViewInfo.f15061b);
            }
        }
        Context context = getContext();
        ScrollCaptureManager.f14940G.getClass();
        Point point = new Point((int) (DeviceUtils.m6350y(context).x * 0.55f), ScrollCaptureManager.f14942I);
        if (rect != null) {
            if (rect.width() < point.x || rect.height() < point.y) {
                ScrollCaptureManager scrollCaptureManager = this.f14792f;
                synchronized (scrollCaptureManager) {
                    scrollCaptureManager.f14968o = null;
                }
                Log.m6502b("ScrollCaptureAbstractMainUiView", "onAttachedToWindow : Detected area is smaller tha min scrollable size!");
                m7329a("Detected area is smaller than min scrollable size!");
            }
        }
    }

    /* JADX INFO: renamed from: s */
    public final void m7338s(View view) {
        Log.m6501a("ScrollCaptureAbstractMainUiView", "requestFocusToToolbar");
        view.setFocusableInTouchMode(true);
        view.setFocusable(true);
        view.requestFocus();
        view.setOnKeyListener(new ViewOnKeyListenerC7177i0(1, this));
    }

    public void setAnimationRunning(boolean z9) {
        this.f14802q2 = z9;
    }

    public void setProgressVisibility(boolean z9) {
        Log.m6501a("ScrollCaptureAbstractMainUiView", "setProgressVisibility : " + z9);
        findViewById(R.id.progress_container).setVisibility(z9 ? 0 : 8);
    }

    public void setScrollButtonEnabled(boolean z9) {
    }

    public void setUiVisibility(boolean z9) {
        ScrollCaptureBaseServiceFragment scrollCaptureBaseServiceFragment = this.f14787a;
        Assert.m6495c(scrollCaptureBaseServiceFragment.f14894b);
        scrollCaptureBaseServiceFragment.f14894b.setVisibility(z9 ? 0 : 8);
    }

    /* JADX INFO: renamed from: t */
    public final void m7339t(Runnable runnable) {
        Log.m6504d("ScrollCaptureAbstractMainUiView", "requestRemoteScrollCaptureResult()");
        this.f14805s2 = true;
        this.f14810x2 = false;
        this.f14811y2 = false;
        String str = f14775F2;
        File file = new File(str);
        FileUtils.m6406h(file);
        if (!file.exists() && !file.mkdirs()) {
            Log.m6502b("ScrollCaptureAbstractMainUiView", "Failed to create long screenshot temp folder");
        }
        this.f14807u2 = AbstractC10177l0.m19441g(str, "/long_screenshot.jpg");
        this.f14808v2 = runnable;
        getContext().registerReceiver(this.f14780D2, new IntentFilter("com.android.systemui.screenshot.scroll.action.LONG_SCREENSHOT_IMAGE_FILE_READY"), 2);
        this.f14787a.m7370h();
        Intent intent = new Intent();
        intent.setComponent(new ComponentName("com.android.systemui", "com.android.systemui.screenshot.TakeScreenshotService"));
        Context context = this.f14789c;
        UserHandle userHandleM6673b = SepWrapper.UserHandle.m6673b(DeviceUtils.m6330o(context));
        ServiceConnectionC24855 serviceConnectionC24855 = new ServiceConnectionC24855(userHandleM6673b);
        this.f14803r2 = serviceConnectionC24855;
        try {
            context.bindServiceAsUser(intent, serviceConnectionC24855, 1, userHandleM6673b);
        } catch (SecurityException e2) {
            Log.m6502b("ScrollCaptureAbstractMainUiView", "Failed to bind to remote screenshot service : " + e2);
            context.unbindService(this.f14803r2);
            this.f14803r2 = null;
        }
        this.f14790d.postDelayed(new RunnableC9806k(this, 1), 3000L);
    }

    /* JADX INFO: renamed from: u */
    public final void m7340u(Bitmap bitmap, boolean z9) {
        Log.m6504d("ScrollCaptureAbstractMainUiView", "scrollOnePageAndCompose : Long press = " + z9);
        if (this.f14801p2) {
            Log.m6502b("ScrollCaptureAbstractMainUiView", "scrollOnePageAndCompose : already UI close requested");
        } else {
            new Thread(new RunnableC24844(z9, bitmap)).start();
        }
    }

    /* JADX INFO: renamed from: v */
    public final boolean m7341v(int i11) {
        if (Rune.f13000E0) {
            String strM6280E = this.f14797l2;
            if (strM6280E == null || strM6280E.isEmpty()) {
                strM6280E = DeviceUtils.m6280E(this.f14789c);
                if (strM6280E != null && strM6280E.contains("/")) {
                    strM6280E = strM6280E.split("/")[0];
                }
            } else if (strM6280E.contains("/")) {
                strM6280E = strM6280E.split("/")[0];
            }
            if (strM6280E != null && !strM6280E.isEmpty()) {
                for (String str : f14776G2) {
                    if (str.equals(strM6280E)) {
                        Log.m6502b("ScrollCaptureAbstractMainUiView", "isSupportLongScreenshot: Package " + strM6280E + " is not supported for long screenshot");
                        return false;
                    }
                }
            }
            if (this.f14799n2) {
                Log.m6507g("ScrollCaptureAbstractMainUiView", "Capturing long screenshot won't work on browser view");
                return false;
            }
            if (i11 == 0) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: w */
    public abstract void mo7292w();

    /* JADX INFO: renamed from: x */
    public abstract void mo7293x();
}
