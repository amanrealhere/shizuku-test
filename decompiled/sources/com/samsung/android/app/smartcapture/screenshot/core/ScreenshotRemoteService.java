package com.samsung.android.app.smartcapture.screenshot.core;

import android.app.Notification;
import android.app.NotificationManager;
import android.app.Service;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.media.MediaScannerConnection;
import android.net.Uri;
import android.os.Bundle;
import android.os.Environment;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.text.TextUtils;
import au.C0784d;
import au.EnumC0781a;
import com.samsung.android.app.C2115b;
import com.samsung.android.app.smartcapture.baseutil.analytics.SamsungAnalyticsUtils;
import com.samsung.android.app.smartcapture.baseutil.analytics.SmartCaptureSamsungAnalyticsUtils;
import com.samsung.android.app.smartcapture.baseutil.content.SmartClipDataExtractor;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import com.samsung.android.app.smartcapture.baseutil.feature.Rune;
import com.samsung.android.app.smartcapture.baseutil.file.MediaSaveUtil;
import com.samsung.android.app.smartcapture.baseutil.file.MediaUtils;
import com.samsung.android.app.smartcapture.baseutil.image.C2paEmbedder;
import com.samsung.android.app.smartcapture.baseutil.image.C2paProvenance;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import com.samsung.android.app.smartcapture.baseutil.notification.BaseNotification;
import com.samsung.android.app.smartcapture.baseutil.notification.ScreenshotNotification;
import com.samsung.android.app.smartcapture.baseutil.scrollcapture.util.GlobalScreenshotFileManager;
import com.samsung.android.app.smartcapture.baseutil.sep.SepWrapper;
import com.samsung.android.app.smartcapture.baseutil.setting.GlobalScreenshotParams;
import com.samsung.android.app.smartcapture.baseutil.view.CaptureUtils;
import com.samsung.android.app.smartcapture.screenshot.ScreenshotUiService;
import com.samsung.android.app.smartcapture.screenshot.ServiceFragmentForScreenWrite;
import com.samsung.android.app.smartcapture.screenshot.core.ScreenshotRemoteService;
import com.samsung.android.app.smartcapture.screenshot.fragment.ServiceFragment;
import com.samsung.android.app.smartcapture.screenshot.lib.IScreenshotService;
import com.samsung.android.app.smartcapture.screenshot.scroll.ScrollCaptureManager;
import com.samsung.android.app.smartcapture.screenshot.singlescreenshot.GlobalScreenshotInterface;
import cu.C3563b;
import java.util.ArrayList;
import java.util.HashMap;
import mh.RunnableC7272e;
import p037bu.AbstractC1204b;
import p103du.RunnableC4038a;
import p115e8.C4208e;
import p248ju.AbstractC6197f;
import p312n1.C7441d;
import p522w9.AbstractC10980bb;
import p530wt.AbstractC11520f;
import p562xt.InterfaceC12092a;
import p578y9.AbstractC12471je;
import p621zt.InterfaceC13183a;

/* JADX INFO: loaded from: classes.dex */
public class ScreenshotRemoteService extends Service {

    /* JADX INFO: renamed from: f */
    public static final /* synthetic */ int f14858f = 0;

    /* JADX INFO: renamed from: b */
    public GlobalScreenshotFileManager f14860b;

    /* JADX INFO: renamed from: a */
    public final Handler f14859a = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: c */
    public boolean f14861c = false;

    /* JADX INFO: renamed from: d */
    public int f14862d = 0;

    /* JADX INFO: renamed from: e */
    public final IScreenshotService.Stub f14863e = new IScreenshotService.Stub() { // from class: com.samsung.android.app.smartcapture.screenshot.core.ScreenshotRemoteService.1
        @Override // com.samsung.android.app.smartcapture.screenshot.lib.IScreenshotService
        /* JADX INFO: renamed from: D */
        public final void mo7355D(final long j11, final String str, final Bundle bundle) {
            Log.m6504d("ScreenshotRemoteService", "binder_onGlobalScreenshotFinished");
            ScreenshotRemoteService.this.f14859a.post(new Runnable() { // from class: com.samsung.android.app.smartcapture.screenshot.core.ScreenshotRemoteService.1.3
                @Override // java.lang.Runnable
                public final void run() {
                    final ScreenshotRemoteService screenshotRemoteService = ScreenshotRemoteService.this;
                    int i11 = ScreenshotRemoteService.f14858f;
                    StringBuilder sb2 = new StringBuilder("onGlobalScreenshotFinished : TrId = ");
                    long j12 = j11;
                    sb2.append(j12);
                    Log.m6504d("ScreenshotRemoteService", sb2.toString());
                    if (Environment.isExternalStorageManager()) {
                        GlobalScreenshotFileManager.ScreenshotFileState screenshotFileStateM6608b = screenshotRemoteService.f14860b.m6608b(j12);
                        String str2 = str;
                        if (screenshotFileStateM6608b == null) {
                            Log.m6502b("ScreenshotRemoteService", "onGlobalScreenshotFinished : Could not find file state! File = " + str2);
                            return;
                        }
                        screenshotFileStateM6608b.f13366b = str2;
                        screenshotFileStateM6608b.f13369e = true;
                        screenshotRemoteService.f14860b.m6613h(screenshotFileStateM6608b);
                        ArrayList<CharSequence> arrayList = new ArrayList<>();
                        Bundle bundle2 = bundle;
                        if (bundle2 != null) {
                            arrayList = bundle2.getCharSequenceArrayList("notifiedApps");
                        }
                        ArrayList<CharSequence> arrayList2 = arrayList;
                        final String str3 = screenshotFileStateM6608b.f13366b;
                        if (str3 != null) {
                            if (screenshotFileStateM6608b.f13367c) {
                                Log.m6504d("ScreenshotRemoteService", "onGlobalScreenshotFinished : Deleting " + screenshotFileStateM6608b.f13366b);
                                screenshotRemoteService.f14860b.m6607a(screenshotRemoteService, j12);
                            } else {
                                C4208e c4208e = new C4208e(8, new C2115b(17, str3, screenshotRemoteService));
                                AbstractC11520f abstractC11520f = AbstractC6197f.f27540b;
                                AbstractC1204b.m2909a(abstractC11520f, "scheduler is null");
                                C3563b c3563b = new C3563b(new C7441d(20), new C7441d(19));
                                try {
                                    RunnableC4038a runnableC4038a = new RunnableC4038a(c3563b, c4208e);
                                    c3563b.mo10785b(runnableC4038a);
                                    InterfaceC12092a interfaceC12092aM20732b = abstractC11520f.m20732b(runnableC4038a);
                                    C0784d c0784d = runnableC4038a.f20895b;
                                    c0784d.getClass();
                                    EnumC0781a.m2310b(c0784d, interfaceC12092aM20732b);
                                    final boolean z9 = screenshotFileStateM6608b.f13368d;
                                    C4208e c4208e2 = new C4208e(8, new InterfaceC13183a() { // from class: uj.a
                                        /* JADX WARN: Type inference failed for: r1v2, types: [uj.b] */
                                        @Override // p621zt.InterfaceC13183a, p324nn.InterfaceC7564b
                                        public final void run() {
                                            String strM6282G;
                                            int i12 = ScreenshotRemoteService.f14858f;
                                            final Context context = screenshotRemoteService;
                                            final String str4 = str3;
                                            SmartClipDataExtractor.WebData webDataM6262d = SmartClipDataExtractor.m6262d(context, str4);
                                            final String str5 = webDataM6262d != null ? webDataM6262d.f12926a : null;
                                            if (webDataM6262d == null || (strM6282G = webDataM6262d.f12927b) == null) {
                                                strM6282G = DeviceUtils.m6282G(context);
                                            }
                                            final String str6 = strM6282G;
                                            C2paProvenance c2paProvenance = C2paProvenance.SCREENSHOT;
                                            final ScreenshotRemoteService screenshotRemoteService2 = screenshotRemoteService;
                                            final boolean z11 = z9;
                                            C2paEmbedder.m6451g(context, str4, c2paProvenance, new Runnable() { // from class: uj.b
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    int i13 = ScreenshotRemoteService.f14858f;
                                                    final String str7 = str4;
                                                    final ScreenshotRemoteService screenshotRemoteService3 = screenshotRemoteService2;
                                                    final Context context2 = context;
                                                    final String str8 = str5;
                                                    final String str9 = str6;
                                                    MediaScannerConnection.scanFile(context2, new String[]{str7}, null, new MediaScannerConnection.OnScanCompletedListener(screenshotRemoteService3, context2, str7, str8, str9) { // from class: uj.c

                                                        /* JADX INFO: renamed from: a */
                                                        public final /* synthetic */ Context f41598a;

                                                        /* JADX INFO: renamed from: b */
                                                        public final /* synthetic */ String f41599b;

                                                        /* JADX INFO: renamed from: c */
                                                        public final /* synthetic */ String f41600c;

                                                        /* JADX INFO: renamed from: d */
                                                        public final /* synthetic */ String f41601d;

                                                        {
                                                            this.f41598a = context2;
                                                            this.f41599b = str7;
                                                            this.f41600c = str8;
                                                            this.f41601d = str9;
                                                        }

                                                        @Override // android.media.MediaScannerConnection.OnScanCompletedListener
                                                        public final void onScanCompleted(String str10, Uri uri) {
                                                            int i14 = ScreenshotRemoteService.f14858f;
                                                            String str11 = MediaSaveUtil.f13104a;
                                                            Context context3 = this.f41598a;
                                                            String str12 = this.f41599b;
                                                            MediaSaveUtil.m6429l(context3, MediaUtils.m6432b(context3, str12), str12);
                                                            for (int i15 = 0; i15 < 3; i15++) {
                                                                if (i15 > 0) {
                                                                    try {
                                                                        Thread.sleep(300L);
                                                                    } catch (InterruptedException unused) {
                                                                        Thread.currentThread().interrupt();
                                                                        return;
                                                                    }
                                                                }
                                                                Uri uri2 = MediaUtils.f13108a;
                                                                String str13 = this.f41600c;
                                                                String str14 = this.f41601d;
                                                                if (str13 != null || str14 != null) {
                                                                    long jM6433c = MediaUtils.m6433c(context3, str12);
                                                                    if (jM6433c == -1) {
                                                                        Log.m6502b("MediaUtils", "updateCapturedUrlAndApp : not yet saved");
                                                                    } else {
                                                                        ContentValues contentValues = new ContentValues();
                                                                        if (str13 != null) {
                                                                            contentValues.put("captured_url", str13);
                                                                        }
                                                                        if (str14 != null) {
                                                                            contentValues.put("captured_app", str14);
                                                                        }
                                                                        context3.getContentResolver().update(Uri.parse("content://secmedia/images/media/" + jM6433c), contentValues, null);
                                                                        Log.m6504d("MediaUtils", "captured url/app restored on id=" + jM6433c + " :: " + str14);
                                                                    }
                                                                }
                                                                SmartClipDataExtractor.WebData webDataM6262d2 = SmartClipDataExtractor.m6262d(context3, str12);
                                                                if (webDataM6262d2 != null && ((str13 == null || str13.equals(webDataM6262d2.f12926a)) && (str14 == null || str14.equals(webDataM6262d2.f12927b)))) {
                                                                    return;
                                                                }
                                                            }
                                                            Log.m6502b("ScreenshotRemoteService", "restoreCapturedProvenance : captured url/app did not stick after 3 attempts");
                                                        }
                                                    });
                                                    if (z11) {
                                                        CaptureUtils.m6722g(context2, str7, true);
                                                    }
                                                }
                                            });
                                        }
                                    });
                                    C3563b c3563b2 = new C3563b(new C7441d(21), new C7441d(19));
                                    try {
                                        RunnableC4038a runnableC4038a2 = new RunnableC4038a(c3563b2, c4208e2);
                                        c3563b2.mo10785b(runnableC4038a2);
                                        InterfaceC12092a interfaceC12092aM20732b2 = abstractC11520f.m20732b(runnableC4038a2);
                                        C0784d c0784d2 = runnableC4038a2.f20895b;
                                        c0784d2.getClass();
                                        EnumC0781a.m2310b(c0784d2, interfaceC12092aM20732b2);
                                        new ScreenshotNotification(screenshotRemoteService).m6547c(null, MediaUtils.m6431a(screenshotFileStateM6608b.f13366b), screenshotFileStateM6608b.f13366b, 5758, false, arrayList2);
                                    } catch (NullPointerException e2) {
                                        throw e2;
                                    } catch (Throwable th2) {
                                        AbstractC12471je.m21986a(th2);
                                        AbstractC10980bb.m20340b(th2);
                                        NullPointerException nullPointerException = new NullPointerException("Actually not, but can't pass out an exception otherwise...");
                                        nullPointerException.initCause(th2);
                                        throw nullPointerException;
                                    }
                                } catch (NullPointerException e11) {
                                    throw e11;
                                } catch (Throwable th3) {
                                    AbstractC12471je.m21986a(th3);
                                    AbstractC10980bb.m20340b(th3);
                                    NullPointerException nullPointerException2 = new NullPointerException("Actually not, but can't pass out an exception otherwise...");
                                    nullPointerException2.initCause(th3);
                                    throw nullPointerException2;
                                }
                            }
                        }
                    } else {
                        Log.m6502b("ScreenshotRemoteService", "All files access permission not allowed");
                    }
                    Log.m6501a("ScreenshotRemoteService", "onGlobalScreenshotFinished: isCapturedOnDesktop=" + screenshotRemoteService.f14861c + " displayId=" + screenshotRemoteService.f14862d);
                }
            });
        }

        @Override // com.samsung.android.app.smartcapture.screenshot.lib.IScreenshotService
        /* JADX INFO: renamed from: E */
        public final void mo7356E(Bundle bundle, String str) {
            Log.m6504d("ScreenshotRemoteService", "binder_onStartCapture");
            ScreenshotRemoteService.this.f14859a.post(new Runnable(str, bundle) { // from class: com.samsung.android.app.smartcapture.screenshot.core.ScreenshotRemoteService.1.1

                /* JADX INFO: renamed from: a */
                public final /* synthetic */ String f14865a;

                @Override // java.lang.Runnable
                public final void run() {
                    ScreenshotRemoteService screenshotRemoteService = ScreenshotRemoteService.this;
                    int i11 = ScreenshotRemoteService.f14858f;
                    screenshotRemoteService.m7354b(this.f14865a, -1L, null, null);
                }
            });
        }

        @Override // com.samsung.android.app.smartcapture.screenshot.lib.IScreenshotService
        /* JADX INFO: renamed from: d */
        public final boolean mo7357d() {
            return ScreenshotRemoteService.m7353a();
        }

        @Override // com.samsung.android.app.smartcapture.screenshot.lib.IScreenshotService
        /* JADX INFO: renamed from: l */
        public final void mo7358l(final long j11, final String str, final Bundle bundle) {
            Log.m6504d("ScreenshotRemoteService", "binder_onGlobalScreenshotStarted");
            ScreenshotRemoteService.this.f14859a.post(new Runnable() { // from class: com.samsung.android.app.smartcapture.screenshot.core.ScreenshotRemoteService.1.2
                @Override // java.lang.Runnable
                public final void run() {
                    int i11;
                    ScreenshotRemoteService screenshotRemoteService = ScreenshotRemoteService.this;
                    int i12 = ScreenshotRemoteService.f14858f;
                    StringBuilder sb2 = new StringBuilder("onGlobalScreenshotStarted : TrId = ");
                    long j12 = j11;
                    sb2.append(j12);
                    Log.m6504d("ScreenshotRemoteService", sb2.toString());
                    GlobalScreenshotFileManager globalScreenshotFileManager = screenshotRemoteService.f14860b;
                    ArrayList arrayList = globalScreenshotFileManager.f13362a;
                    String str2 = str;
                    GlobalScreenshotFileManager.ScreenshotFileState screenshotFileState = new GlobalScreenshotFileManager.ScreenshotFileState(j12, str2);
                    while (true) {
                        if (arrayList.size() < 5) {
                            break;
                        } else {
                            arrayList.remove(0);
                        }
                    }
                    arrayList.add(screenshotFileState);
                    globalScreenshotFileManager.m6611f();
                    GlobalScreenshotFileManager.ScreenshotFileState screenshotFileState2 = new GlobalScreenshotFileManager.ScreenshotFileState(screenshotFileState);
                    String strM6282G = DeviceUtils.m6282G(screenshotRemoteService);
                    HashMap map = SamsungAnalyticsUtils.f12841a;
                    SmartCaptureSamsungAnalyticsUtils.m6196b("900", "9002", strM6282G);
                    Bundle bundle2 = bundle;
                    GlobalScreenshotParams globalScreenshotParamsM6680a = GlobalScreenshotParams.m6680a(bundle2);
                    if (ScreenshotRemoteService.m7353a()) {
                        Log.m6504d("ScreenshotRemoteService", "onGlobalScreenshotStarted : Ui is already alive.");
                        screenshotFileState2.f13368d = true;
                        screenshotRemoteService.f14860b.m6613h(screenshotFileState2);
                        if (globalScreenshotParamsM6680a == null || globalScreenshotParamsM6680a.f13393g == null) {
                            return;
                        }
                        new Handler(Looper.getMainLooper()).post(new RunnableC7272e(29, globalScreenshotParamsM6680a));
                        return;
                    }
                    if (bundle2 != null) {
                        i11 = bundle2.getInt("originId", -1);
                        Log.m6501a("ScreenshotRemoteService", "onGlobalScreenshotStarted : Trigger = " + i11);
                    } else {
                        i11 = -1;
                    }
                    String str3 = null;
                    if (i11 != -1) {
                        int i13 = 0;
                        while (true) {
                            if (i13 >= 5) {
                                Log.m6502b("GlobalScreenshotInterface", "getOriginString : Unknown originId : " + i11);
                                break;
                            } else {
                                Object[][] objArr = GlobalScreenshotInterface.f15080d;
                                if (((Integer) objArr[i13][1]).intValue() == i11) {
                                    str3 = (String) objArr[i13][0];
                                    break;
                                }
                                i13++;
                            }
                        }
                    }
                    if (bundle2 != null) {
                        int i14 = bundle2.getInt("captureDisplay", 0);
                        screenshotRemoteService.f14862d = i14;
                        if (Rune.f13092v0) {
                            screenshotRemoteService.f14861c = i14 > 1;
                        } else {
                            screenshotRemoteService.f14861c = i14 == 2;
                        }
                        Log.m6501a("ScreenshotRemoteService", "onGlobalScreenshotStarted: isCapturedOnDesktop=" + screenshotRemoteService.f14861c + " displayId=" + screenshotRemoteService.f14862d);
                    }
                    screenshotRemoteService.m7354b(str3, j12, str2, globalScreenshotParamsM6680a);
                }
            });
        }

        @Override // com.samsung.android.app.smartcapture.screenshot.lib.IScreenshotService
        /* JADX INFO: renamed from: n */
        public final boolean mo7359n(IBinder iBinder) {
            int i11 = ScreenshotRemoteService.f14858f;
            ScreenshotRemoteService screenshotRemoteService = ScreenshotRemoteService.this;
            screenshotRemoteService.getClass();
            boolean zM7388c = ScrollCaptureManager.m7388c(screenshotRemoteService, iBinder);
            StringBuilder sb2 = new StringBuilder("canScrollCapture : HaveWindowToken = ");
            sb2.append(iBinder != null);
            sb2.append(" / result = ");
            sb2.append(zM7388c);
            Log.m6504d("ScreenshotRemoteService", sb2.toString());
            return zM7388c;
        }

        @Override // com.samsung.android.app.smartcapture.screenshot.lib.IScreenshotService
        /* JADX INFO: renamed from: o */
        public final void mo7360o(final int i11, final Notification notification) {
            Log.m6504d("ScreenshotRemoteService", "binder_registerNotification");
            ScreenshotRemoteService.this.f14859a.post(new Runnable() { // from class: com.samsung.android.app.smartcapture.screenshot.core.ScreenshotRemoteService.1.5
                @Override // java.lang.Runnable
                public final void run() {
                    ScreenshotRemoteService screenshotRemoteService = ScreenshotRemoteService.this;
                    int i12 = ScreenshotRemoteService.f14858f;
                    Log.m6504d("ScreenshotRemoteService", "registerNotification : notiId = " + i11);
                    ((NotificationManager) new ScreenshotNotification(screenshotRemoteService).f13278a.getSystemService("notification")).notify(5758, notification);
                    Log.m6501a("ScreenshotRemoteService", "registerNotification : isCapturedOnDesktop is " + screenshotRemoteService.f14861c);
                }
            });
        }

        @Override // com.samsung.android.app.smartcapture.screenshot.lib.IScreenshotService
        /* JADX INFO: renamed from: r */
        public final void mo7361r(final String str) {
            Log.m6504d("ScreenshotRemoteService", "binder_setCustomSettingFilePath");
            ScreenshotRemoteService.this.f14859a.post(new Runnable() { // from class: com.samsung.android.app.smartcapture.screenshot.core.ScreenshotRemoteService.1.4
                @Override // java.lang.Runnable
                public final void run() {
                    ScreenshotRemoteService screenshotRemoteService = ScreenshotRemoteService.this;
                    int i11 = ScreenshotRemoteService.f14858f;
                    StringBuilder sb2 = new StringBuilder("setCustomSettingFilePath : ");
                    String str2 = str;
                    sb2.append(str2);
                    Log.m6501a("ScreenshotRemoteService", sb2.toString());
                    SharedPreferences.Editor editorEdit = screenshotRemoteService.getSharedPreferences("custom_settings", 0).edit();
                    if (TextUtils.isEmpty(str2)) {
                        editorEdit.remove("customSettingFilePathName");
                    } else {
                        editorEdit.putString("customSettingFilePathName", str2);
                    }
                    editorEdit.apply();
                }
            });
        }

        @Override // com.samsung.android.app.smartcapture.screenshot.lib.IScreenshotService
        /* JADX INFO: renamed from: y */
        public final void mo7362y(final int i11) {
            Log.m6504d("ScreenshotRemoteService", "binder_cancelNotification");
            ScreenshotRemoteService.this.f14859a.post(new Runnable() { // from class: com.samsung.android.app.smartcapture.screenshot.core.ScreenshotRemoteService.1.6
                @Override // java.lang.Runnable
                public final void run() {
                    ScreenshotRemoteService screenshotRemoteService = ScreenshotRemoteService.this;
                    int i12 = ScreenshotRemoteService.f14858f;
                    screenshotRemoteService.getClass();
                    Log.m6504d("ScreenshotRemoteService", "cancelNotification : notiId = " + i11);
                    BaseNotification.m6546b(screenshotRemoteService);
                }
            });
        }
    };

    /* JADX INFO: renamed from: a */
    public static boolean m7353a() {
        ServiceFragment.FragmentDecorView fragmentDecorView;
        ScreenshotUiService screenshotUiService = ScreenshotUiService.f14762X;
        boolean z9 = false;
        if (screenshotUiService != null) {
            for (ServiceFragment serviceFragment : screenshotUiService.f14768c.m7373a(ServiceFragmentForScreenWrite.class)) {
                if (serviceFragment.getClass().getName().equals(ServiceFragmentForScreenWrite.class.getName()) && serviceFragment.m7366c() && (fragmentDecorView = serviceFragment.f14894b) != null && fragmentDecorView.isAttachedToWindow() && serviceFragment.f14894b.getVisibility() == 0) {
                    z9 = true;
                    break;
                }
            }
        }
        Log.m6504d("ScreenshotRemoteService", "isUiActivated : Result = " + z9);
        return z9;
    }

    /* JADX INFO: renamed from: b */
    public final void m7354b(String str, long j11, String str2, GlobalScreenshotParams globalScreenshotParams) {
        Intent intent = new Intent();
        intent.setClass(this, ScreenshotUiService.class);
        intent.putExtra("origin", str);
        intent.putExtra("capturedFilePath", str2);
        if (globalScreenshotParams != null) {
            intent.putExtra("globalScreenshotParams", globalScreenshotParams.m6688i());
        }
        if (j11 != -1) {
            intent.putExtra("transactionId", j11);
        }
        startService(intent);
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        HashMap map = DeviceUtils.f12964a;
        if (DeviceUtils.m6335q0(this, SepWrapper.UserHandle.m6672a())) {
            return this.f14863e;
        }
        Log.m6504d("ScreenshotRemoteService", "onBind : setupWizardNotCompleted. return null");
        stopSelf();
        return null;
    }

    @Override // android.app.Service
    public final void onCreate() {
        super.onCreate();
        Log.m6504d("ScreenshotRemoteService", "onCreate");
        this.f14860b = GlobalScreenshotFileManager.m6606d(this);
    }

    @Override // android.app.Service
    public final void onDestroy() {
        Log.m6504d("ScreenshotRemoteService", "onDestroy");
        super.onDestroy();
    }
}
