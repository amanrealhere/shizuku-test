package com.samsung.android.app.smartcapture.smartselect;

import af.C0254l;
import af.DialogInterfaceOnClickListenerC0246d;
import android.R;
import android.app.ActivityManager;
import android.app.AlertDialog;
import android.app.KeyguardManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.RectF;
import android.hardware.display.DisplayManager;
import android.net.Uri;
import android.os.Binder;
import android.os.Bundle;
import android.os.Environment;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.Process;
import android.os.RemoteException;
import android.provider.Settings;
import android.telephony.PhoneStateListener;
import android.telephony.TelephonyManager;
import android.text.Html;
import android.util.AtomicFile;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;
import com.samsung.android.app.SemUiSupportService;
import com.samsung.android.app.smartcapture.baseutil.aliveshot.collector.ExtractResultListener;
import com.samsung.android.app.smartcapture.baseutil.aliveshot.collector.HeroBoxHandler;
import com.samsung.android.app.smartcapture.baseutil.aliveshot.constants.AliveShotConstants;
import com.samsung.android.app.smartcapture.baseutil.aliveshot.utils.AliveShotImageUtils;
import com.samsung.android.app.smartcapture.baseutil.analytics.SmartCaptureSamsungAnalyticsUtils;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import com.samsung.android.app.smartcapture.baseutil.device.DexUtils;
import com.samsung.android.app.smartcapture.baseutil.device.ExternalScreenReflectionUtils;
import com.samsung.android.app.smartcapture.baseutil.feature.Rune;
import com.samsung.android.app.smartcapture.baseutil.file.FileUtils;
import com.samsung.android.app.smartcapture.baseutil.image.RectUtils;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import com.samsung.android.app.smartcapture.baseutil.process.ProcessObserverHandler;
import com.samsung.android.app.smartcapture.baseutil.reflections.MultiWindowManagerReflection;
import com.samsung.android.app.smartcapture.baseutil.reflections.ReflectionUtils;
import com.samsung.android.app.smartcapture.baseutil.sep.SemSystemPropertiesWrapper;
import com.samsung.android.app.smartcapture.baseutil.sep.SepWrapper;
import com.samsung.android.app.smartcapture.baseutil.view.WindowManagerUtils;
import com.samsung.android.app.smartcapture.smartselect.SmartClipMainService;
import com.samsung.android.app.smartcapture.smartselect.clip.ClipperRunner;
import com.samsung.android.app.smartcapture.smartselect.env.SmartSelectEnv;
import com.samsung.android.app.smartcapture.smartselect.factory.ClipperFactory;
import com.samsung.android.app.smartcapture.smartselect.factory.ClipperFactoryManager;
import com.samsung.android.app.smartcapture.smartselect.util.SmartClipUtils;
import com.samsung.android.app.smartcapture.smartselect.util.SmartSelectToastManager;
import com.samsung.android.app.smartcapture.smartselect.view.CropView;
import com.samsung.android.app.smartcapture.smartselect.view.CropViewBackKeyListener;
import com.samsung.android.app.smartcapture.smartselect.view.GifResizableCropView;
import com.samsung.android.app.smartcapture.smartselect.view.ResizableCropView;
import com.samsung.android.app.smartcapture.smartselect.view.SelectableCropView;
import com.samsung.android.app.smartcapture.smartselect.view.SelectableModeController;
import com.samsung.android.app.smartcapture.solution.ScreenAiEngine;
import com.samsung.android.app.smartcapture.solution.feature.ScreenAnalysisImpl;
import com.samsung.android.app.smartcapture.solution.feature.context.ScreenAiContext;
import com.samsung.android.app.smartcapture.solution.feature.option.ScreenAiFeature;
import com.samsung.android.app.smartcapture.solution.feature.option.ScreenAiOption;
import com.samsung.android.app.smartcapture.solution.model.OnScreenEntity;
import com.samsung.android.desktopmode.SemDesktopModeManager;
import com.samsung.android.desktopmode.SemDesktopModeState;
import com.samsung.android.lib.episode.EternalContract;
import com.samsung.android.scloud.lib.platform.api.ScpmApiContract;
import com.samsung.android.scs.p069ai.sdkcommon.image.ImageConst;
import com.samsung.android.sdk.SsdkUnsupportedException;
import com.samsung.android.sdk.bixby2.action.ActionHandler;
import com.samsung.android.sdk.cover.Scover;
import com.samsung.android.sdk.cover.ScoverManager;
import com.samsung.android.sdk.cover.ScoverState;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import com.samsung.android.view.SemWindowManager;
import fi.RunnableC4741b;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.AbstractC6405j;
import p221ik.C5681b;
import p221ik.C5682c;
import p221ik.RunnableC5680a;
import p257k3.AbstractC6317a;

/* JADX INFO: loaded from: classes.dex */
public class SmartClipMainService extends SemUiSupportService implements SmartSelectEnv, ProcessObserverHandler.ProcessObserverCallback {

    /* JADX INFO: renamed from: D2 */
    public static final String[] f15702D2 = {"PreviewActivity", "com.samsung.android.app.smartcapture.smartselect.preview.ShapePreviewVisionTextActivity", "com.samsung.android.app.smartcapture.screenwriter.ScreenWriterActivity", "com.samsung.android.app.smartcapture.edge.StarterActivity"};

    /* JADX INFO: renamed from: Q */
    public ScoverManager f15709Q;

    /* JADX INFO: renamed from: V1 */
    public ClipperFactoryManager f15710V1;

    /* JADX INFO: renamed from: X */
    public ScoverManager.StateListener f15711X;

    /* JADX INFO: renamed from: Y */
    public ClipperRunner f15712Y;

    /* JADX INFO: renamed from: Z */
    public SelectableModeController f15713Z;

    /* JADX INFO: renamed from: c */
    public SmartClipUtils.SelectMode f15716c;

    /* JADX INFO: renamed from: i2 */
    public Messenger f15721i2;

    /* JADX INFO: renamed from: j2 */
    public View f15722j2;

    /* JADX INFO: renamed from: k2 */
    public AlertDialog f15723k2;

    /* JADX INFO: renamed from: l2 */
    public AlertDialog f15724l2;

    /* JADX INFO: renamed from: m2 */
    public SmartClipUtils.SmartSelectLaunchMode f15725m2;

    /* JADX INFO: renamed from: n2 */
    public int f15726n2;

    /* JADX INFO: renamed from: p2 */
    public Rect f15728p2;

    /* JADX INFO: renamed from: r2 */
    public Rect f15730r2;

    /* JADX INFO: renamed from: t2 */
    public DisplayManager f15733t2;

    /* JADX INFO: renamed from: u2 */
    public DisplayManager.DisplayListener f15734u2;

    /* JADX INFO: renamed from: w2 */
    public SmartSelectToastManager f15736w2;

    /* JADX INFO: renamed from: a */
    public boolean f15714a = false;

    /* JADX INFO: renamed from: b */
    public Object f15715b = null;

    /* JADX INFO: renamed from: d */
    public boolean f15717d = false;

    /* JADX INFO: renamed from: e */
    public boolean f15718e = false;

    /* JADX INFO: renamed from: f */
    public Context f15719f = getBaseContext();

    /* JADX INFO: renamed from: s */
    public boolean f15731s = false;

    /* JADX INFO: renamed from: H */
    public boolean f15706H = false;

    /* JADX INFO: renamed from: L */
    public final ArrayList f15707L = new ArrayList();

    /* JADX INFO: renamed from: M */
    public boolean f15708M = false;

    /* JADX INFO: renamed from: h2 */
    public final Binder f15720h2 = new Binder();

    /* JADX INFO: renamed from: o2 */
    public boolean f15727o2 = false;

    /* JADX INFO: renamed from: q2 */
    public final ArrayList f15729q2 = new ArrayList();

    /* JADX INFO: renamed from: s2 */
    public int f15732s2 = -1;

    /* JADX INFO: renamed from: v2 */
    public boolean f15735v2 = false;

    /* JADX INFO: renamed from: x2 */
    public final PhoneStateListener f15737x2 = new PhoneStateListener() { // from class: com.samsung.android.app.smartcapture.smartselect.SmartClipMainService.1
        @Override // android.telephony.PhoneStateListener
        public final void onCallStateChanged(int i11, String str) {
            SmartClipMainService.this.m7627t(i11);
        }
    };

    /* JADX INFO: renamed from: y2 */
    public final PhoneStateListener f15738y2 = new PhoneStateListener() { // from class: com.samsung.android.app.smartcapture.smartselect.SmartClipMainService.2
        @Override // android.telephony.PhoneStateListener
        public final void onCallStateChanged(int i11, String str) {
            SmartClipMainService.this.m7627t(i11);
        }
    };

    /* JADX INFO: renamed from: z2 */
    public final C5681b f15739z2 = new SemDesktopModeManager.DesktopModeListener() { // from class: ik.b
        public final void onDesktopModeStateChanged(SemDesktopModeState semDesktopModeState) {
            SmartClipMainService.m7613f(this.f25825a, semDesktopModeState);
        }
    };

    /* JADX INFO: renamed from: A2 */
    public BroadcastReceiver f15703A2 = new BroadcastReceiver() { // from class: com.samsung.android.app.smartcapture.smartselect.SmartClipMainService.3
        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            String action = intent.getAction();
            String stringExtra = intent.getStringExtra("reason");
            Log.m6504d("SmartClipMainService", "BroadcastReceiver onReceive() : action : " + action + ", reason : " + stringExtra);
            boolean zEquals = "android.intent.action.SCREEN_OFF".equals(action);
            SmartClipMainService smartClipMainService = SmartClipMainService.this;
            if (!zEquals && !"com.samsung.sec.android.clockpackage.alarm.ALARM_ALERT".equals(action) && !"com.samsung.android.app.smartcapture.SMART_SELECT_CROP_MODE_FINISHED".equals(action)) {
                if (!"com.samsung.android.bixby.intent.action.CLIENT_VIEW_STATE_UPDATED".equals(action) || intent.getIntExtra("com.samsung.android.bixby.intent.extra.VIEW_STATE", 0) != 1) {
                    if ("android.intent.action.CLOSE_SYSTEM_DIALOGS".equals(action) || "com.samsung.android.action.START_DOCK_OR_HOME".equals(action)) {
                        boolean zEquals2 = "recentapps".equals(stringExtra);
                        boolean z9 = "homekey".equals(stringExtra) || "com.samsung.android.action.START_DOCK_OR_HOME".equals(action);
                        if (zEquals2 || z9) {
                            AlertDialog alertDialog = smartClipMainService.f15724l2;
                            if (alertDialog != null && alertDialog.isShowing()) {
                                smartClipMainService.f15724l2.dismiss();
                            }
                            SmartClipMainService.m7615h(smartClipMainService, !z9);
                            return;
                        }
                        return;
                    }
                    if ("com.sec.android.intent.action.AIR_BUTTON".equals(action)) {
                        SelectableModeController selectableModeController = smartClipMainService.f15713Z;
                        if ((selectableModeController == null || selectableModeController.f16324Q.getVisibility() != 0) && !smartClipMainService.m7622o()) {
                            return;
                        }
                        boolean booleanExtra = intent.getBooleanExtra("isShow", false);
                        Log.m6504d("SmartClipMainService", "onReceive : Air command visibility changed. Shown=" + booleanExtra);
                        SmartClipMainService.m7615h(smartClipMainService, booleanExtra);
                        return;
                    }
                    if ("com.samsung.settings.action.talkback_toggled".equals(action)) {
                        if (DeviceUtils.m6345v0(context)) {
                            SmartClipMainService.m7615h(smartClipMainService, true);
                            return;
                        }
                        return;
                    }
                    if ("com.samsung.pen.INSERT".equals(action)) {
                        boolean booleanExtra2 = intent.getBooleanExtra("penInsert", false);
                        Log.m6504d("SmartClipMainService", "onReceive, penInsert : " + booleanExtra2);
                        if (isInitialStickyBroadcast() || !booleanExtra2 || smartClipMainService.f15725m2 == SmartClipUtils.SmartSelectLaunchMode.MODE_EDGE) {
                            return;
                        }
                        SmartClipMainService.m7615h(smartClipMainService, false);
                        return;
                    }
                    if (!"com.samsung.keyguard.KEYGUARD_STATE_UPDATE".equals(action)) {
                        if ("android.intent.action.HDMI_PLUGGED".equals(action)) {
                            boolean booleanExtra3 = intent.getBooleanExtra("state", false);
                            boolean zM6360i = DexUtils.m6360i(smartClipMainService.getBaseContext().getDisplay());
                            if (booleanExtra3 || !zM6360i) {
                                return;
                            }
                            SmartClipMainService.m7615h(smartClipMainService, false);
                            return;
                        }
                        return;
                    }
                    boolean booleanExtra4 = intent.getBooleanExtra("showing", false);
                    KeyguardManager keyguardManager = (KeyguardManager) context.getSystemService("keyguard");
                    if (booleanExtra4 && keyguardManager.isDeviceLocked()) {
                        String[] strArr = SmartClipMainService.f15702D2;
                        if (smartClipMainService.m7622o()) {
                            SmartClipMainService.m7615h(smartClipMainService, true);
                            return;
                        }
                        return;
                    }
                    return;
                }
            }
            SmartClipMainService.m7615h(smartClipMainService, true);
        }
    };

    /* JADX INFO: renamed from: B2 */
    public final Handler f15704B2 = new Handler(new Handler.Callback() { // from class: com.samsung.android.app.smartcapture.smartselect.SmartClipMainService.6
        @Override // android.os.Handler.Callback
        public final boolean handleMessage(Message message) {
            int i11 = message.what;
            SmartClipMainService smartClipMainService = SmartClipMainService.this;
            if (i11 != 1) {
                if (i11 == 2) {
                    SmartClipMainService.m7614g(smartClipMainService);
                    return false;
                }
            } else {
                if (smartClipMainService.f15708M) {
                    Log.m6501a("SmartClipMainService", "mHandler finishTiming is delayed.");
                    smartClipMainService.f15708M = false;
                    return false;
                }
                if (!smartClipMainService.f15714a) {
                    Log.m6501a("SmartClipMainService", "Service is already finished, so, ignore this message!");
                    return false;
                }
                Log.m6501a("SmartClipMainService", "Check to terminate smartSelect");
                if (DeviceUtils.m6304b(smartClipMainService.f15719f)) {
                    Log.m6504d("SmartClipMainService", "SmartSelect is terminating due to change top activity");
                    smartClipMainService.f15736w2.m7753b(false);
                    smartClipMainService.stopUiSupportService();
                    smartClipMainService.m7629v(1);
                }
            }
            return false;
        }
    });

    /* JADX INFO: renamed from: C2 */
    public final ExtractResultListener f15705C2 = new C25597();

    /* JADX INFO: renamed from: com.samsung.android.app.smartcapture.smartselect.SmartClipMainService$7 */
    public class C25597 implements ExtractResultListener {
        public C25597() {
        }

        /* JADX INFO: renamed from: a */
        public final void m7633a(Rect rect, ArrayList arrayList) {
            Log.m6504d("SmartClipMainService", "AliveShot_Time: onResult, heroRect is : " + rect);
            SmartClipMainService smartClipMainService = SmartClipMainService.this;
            if (rect != null) {
                Point pointM6192c = AliveShotImageUtils.m6192c(smartClipMainService.f15719f);
                int iHeight = rect.height() * rect.width();
                int i11 = pointM6192c.x * pointM6192c.y;
                Log.m6504d("SmartClipMainService", "AliveShot: onResult, areaRatio:" + (iHeight / i11));
                if (iHeight > ((double) i11) * 0.699999988079071d) {
                    smartClipMainService.f15728p2 = null;
                } else {
                    smartClipMainService.f15728p2 = rect;
                }
            }
            smartClipMainService.f15704B2.sendEmptyMessage(2);
        }
    }

    public class IncomingHandler extends Handler {
        public IncomingHandler() {
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            if (message.what != 1) {
                super.handleMessage(message);
                return;
            }
            Messenger messenger = message.replyTo;
            SmartClipMainService smartClipMainService = SmartClipMainService.this;
            smartClipMainService.f15721i2 = messenger;
            if (!DeviceUtils.m6302a(smartClipMainService.f15719f, new String[]{"PreviewActivity"})) {
                Message messageObtain = Message.obtain();
                messageObtain.what = 2;
                try {
                    smartClipMainService.f15721i2.send(messageObtain);
                    return;
                } catch (RemoteException e2) {
                    Log.m6502b("SmartClipMainService", "SmartClip Messenger:" + e2);
                    return;
                }
            }
            for (Messenger messenger2 : smartClipMainService.f15707L) {
                Message messageObtain2 = Message.obtain();
                messageObtain2.what = 3;
                HashMap map = (HashMap) ((Bundle) message.obj).getSerializable(ActionHandler.PARAMS);
                if (map == null || map.isEmpty()) {
                    throw new IllegalArgumentException("params/type cannot be null or empty.");
                }
                String str = (String) ((List) map.get(ScpmApiContract.Key.PACKAGE_NAME)).get(0);
                if (str == null) {
                    throw new IllegalArgumentException("mandatory param(s) missing.");
                }
                messageObtain2.obj = str;
                try {
                    messenger2.send(messageObtain2);
                } catch (RemoteException e11) {
                    Log.m6502b("SmartClipMainService", "SmartClip Messenger:" + e11);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: c */
    public static void m7610c(SmartClipMainService smartClipMainService) {
        FileOutputStream fileOutputStreamStartWrite;
        int i11 = Settings.Global.getInt(smartClipMainService.getContentResolver(), "boot_count", -1);
        if (i11 == -1) {
            Log.m6502b("SmartClipMainService", "writeSessionBootCountMarker : boot count unavailable");
        } else {
            AtomicFile atomicFile = new AtomicFile(new File(smartClipMainService.getCacheDir(), ".gif_session_boot_count"));
            try {
                fileOutputStreamStartWrite = atomicFile.startWrite();
                try {
                    fileOutputStreamStartWrite.write(String.valueOf(i11).getBytes(StandardCharsets.UTF_8));
                    atomicFile.finishWrite(fileOutputStreamStartWrite);
                } catch (IOException e2) {
                    e = e2;
                    Log.m6502b("SmartClipMainService", "writeSessionBootCountMarker : " + e);
                    if (fileOutputStreamStartWrite != null) {
                        atomicFile.failWrite(fileOutputStreamStartWrite);
                    }
                }
            } catch (IOException e11) {
                e = e11;
                fileOutputStreamStartWrite = null;
            }
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - 60000;
        if (!smartClipMainService.m7624q(":screenWriter")) {
            FileUtils.m6405g(new File(smartClipMainService.getCacheDir(), Environment.DIRECTORY_PICTURES).listFiles(new C5682c()), jCurrentTimeMillis);
        }
        if (smartClipMainService.m7623p() || smartClipMainService.m7624q(":pinui")) {
            return;
        }
        FileUtils.m6405g(new File(smartClipMainService.getCacheDir(), "Pin").listFiles(), jCurrentTimeMillis);
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ void m7611d(SmartClipMainService smartClipMainService) {
        Intent intent = new Intent("android.settings.MANAGE_APP_ALL_FILES_ACCESS_PERMISSION", Uri.parse("package:" + smartClipMainService.f15719f.getPackageName()));
        intent.setFlags(268468224);
        smartClipMainService.f15719f.startActivity(intent);
        smartClipMainService.stopUiSupportService();
    }

    /* JADX INFO: renamed from: f */
    public static /* synthetic */ void m7613f(SmartClipMainService smartClipMainService, SemDesktopModeState semDesktopModeState) {
        Log.m6501a("SmartClipMainService", "onDesktopModeStateChanged(). enabled : " + semDesktopModeState.enabled);
        if (semDesktopModeState.enabled == 4) {
            if (smartClipMainService.m7622o()) {
                ClipperRunner clipperRunner = smartClipMainService.f15712Y;
                if (clipperRunner != null) {
                    clipperRunner.m7634a(false);
                }
            } else {
                smartClipMainService.m7629v(2);
            }
            Log.m6504d("SmartClipMainService", "onDesktopModeStateChanged(): enabled stopUiSupportService");
            smartClipMainService.stopUiSupportService();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: g */
    public static void m7614g(SmartClipMainService smartClipMainService) {
        if (!smartClipMainService.m7625r()) {
            Log.m6504d("SmartClipMainService", "Smart clip service not alive");
            return;
        }
        smartClipMainService.f15710V1 = new ClipperFactoryManager();
        smartClipMainService.f15712Y = new ClipperRunner(smartClipMainService);
        smartClipMainService.m7621n();
        if (smartClipMainService.f15725m2 == SmartClipUtils.SmartSelectLaunchMode.MODE_SPEN) {
            smartClipMainService.f15713Z = new SelectableModeController(smartClipMainService, smartClipMainService, smartClipMainService.f15722j2, new C0254l(29, smartClipMainService));
        }
        FileUtils.m6406h(new File(smartClipMainService.getFilesDir().getAbsolutePath() + File.separator + Environment.DIRECTORY_PICTURES));
    }

    /* JADX INFO: renamed from: h */
    public static void m7615h(SmartClipMainService smartClipMainService, boolean z9) {
        Window window = smartClipMainService.getWindow();
        if (window != null && window.getDecorView().getVisibility() == 0) {
            ClipperRunner clipperRunner = smartClipMainService.f15712Y;
            if (clipperRunner != null) {
                clipperRunner.m7634a(false);
            }
            AlertDialog alertDialog = smartClipMainService.f15723k2;
            if (alertDialog != null && alertDialog.isShowing()) {
                smartClipMainService.f15723k2.hide();
            }
            if (z9) {
                SmartSelectToastManager smartSelectToastManager = smartClipMainService.f15736w2;
                Context context = smartSelectToastManager.f16142a;
                if (smartSelectToastManager.f16143b) {
                    smartSelectToastManager.m7752a();
                    android.util.Log.d("SmartSelectToastManager", "Display cloasing Toast, fromPreview? = false");
                    Toast.makeText(new ContextThemeWrapper(context, R.style.Theme.DeviceDefault.Light), context.getResources().getString(Rune.f13062g0 ? com.samsung.android.app.smartcapture.R.string.ai_select_closed : com.samsung.android.app.smartcapture.R.string.smart_select_closed), 0).show();
                } else {
                    android.util.Log.d("SmartSelectToastManager", "Already showing close Toast = false");
                }
            }
            window.getDecorView().setVisibility(8);
            smartClipMainService.stopUiSupportService();
        }
    }

    @Override // com.samsung.android.app.smartcapture.baseutil.process.ProcessObserverHandler.ProcessObserverCallback
    /* JADX INFO: renamed from: a */
    public final void mo6564a(int i11, int i12) {
        Log.m6504d("SmartClipMainService", "onForegroundActivitiesChanged : pid=" + i11 + " uid=" + i12);
        if (this.f15718e) {
            Log.m6501a("SmartClipMainService", "onForegroundActivitiesChanged : Screenshot's Editor will be handle this");
            return;
        }
        if (!this.f15714a || m7622o()) {
            return;
        }
        String strM6312f = DeviceUtils.m6312f(this.f15719f, i11);
        if (strM6312f != null && strM6312f.equals("com.samsung.android.app.smartcapture:smartselect")) {
            Log.m6501a("SmartClipMainService", "onForegroundActivitiesChanged: top activity's app is SmartSelect.");
            return;
        }
        if (new MultiWindowManagerReflection().m6589r()) {
            Log.m6501a("SmartClipMainService", "onForegroundActivitiesChanged: SmartSelect is in minimized freeform mode");
            return;
        }
        if (this.f15717d && strM6312f != null && strM6312f.equals("com.sec.android.app.launcher")) {
            Log.m6501a("SmartClipMainService", "onForegroundActivitiesChanged: SmartSelect should maintain in recent apps screen");
            return;
        }
        Log.m6501a("SmartClipMainService", "onForegroundActivitiesChanged: check to terminate service");
        if (this.f15704B2.hasMessages(1)) {
            this.f15704B2.removeMessages(1);
        }
        this.f15704B2.sendEmptyMessageDelayed(1, 500L);
    }

    public final WindowManager.LayoutParams createLayoutParams() {
        WindowManager.LayoutParams layoutParamsCreateLayoutParams = super.createLayoutParams();
        layoutParamsCreateLayoutParams.type = DeviceUtils.m6286K("SEM_TYPE_SMART_SELECT");
        layoutParamsCreateLayoutParams.flags |= 1056;
        layoutParamsCreateLayoutParams.semAddExtensionFlags(SpenSettingSelectionInfo.FIND_TYPE_STROKE_BRUSH);
        return layoutParamsCreateLayoutParams;
    }

    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() == 4 && keyEvent.getAction() == 1) {
            Log.m6504d("SmartClipMainService", "dispatchKeyEvent : back key pressed!!");
            if (m7616i()) {
                return true;
            }
            ClipperRunner clipperRunner = this.f15712Y;
            if (clipperRunner != null && clipperRunner.f15762n) {
                this.f15704B2.postDelayed(new RunnableC5680a(this, 2), DeviceUtils.m6302a(this.f15719f, new String[]{"PreviewActivity"}) ? 0L : 200L);
                return true;
            }
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        AlertDialog alertDialog;
        if (motionEvent.getAction() == 1 && (alertDialog = this.f15723k2) != null && alertDialog.isShowing()) {
            WindowManager.LayoutParams attributes = this.f15723k2.getWindow().getAttributes();
            int i11 = attributes.x;
            int i12 = attributes.y;
            if (!new RectF(i11, i12, i11 + attributes.width, i12 + attributes.height).contains(motionEvent.getRawX(), motionEvent.getRawY())) {
                this.f15723k2.dismiss();
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public final Context getApplicationContext() {
        return this.f15731s ? this.f15719f.getApplicationContext() : super.getApplicationContext();
    }

    public final Context getBaseContext() {
        return this.f15731s ? this.f15719f : super.getBaseContext();
    }

    /* JADX INFO: renamed from: i */
    public final boolean m7616i() {
        ClipperRunner clipperRunner = this.f15712Y;
        if (clipperRunner == null || !(clipperRunner.f15754f instanceof CropViewBackKeyListener)) {
            return false;
        }
        Log.m6501a("ClipperRunner", "CropViewBackKeyListener onBackKeyPressed()");
        ((GifResizableCropView) ((CropViewBackKeyListener) clipperRunner.f15754f)).m7765v();
        if (clipperRunner.f15753e == null) {
            return false;
        }
        clipperRunner.m7634a(true);
        return true;
    }

    /* JADX INFO: renamed from: j */
    public final void m7617j() {
        ClipperRunner clipperRunner = this.f15712Y;
        if (clipperRunner != null) {
            clipperRunner.f15762n = false;
            CropView cropView = clipperRunner.f15754f;
            if (cropView.f16146c == null) {
                Log.m6504d("CropView", "SmartSelect's Magnifier didn't set, ignore!");
            } else {
                Log.m6504d("CropView", "Stop SmartSelect's Magnifier");
                cropView.f16146c.mo6528i();
            }
            CropView cropView2 = clipperRunner.f15754f;
            if (cropView2 instanceof SelectableCropView) {
                ((SelectableCropView) cropView2).mo7767c();
                ((SelectableCropView) clipperRunner.f15754f).m7799n();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: k */
    public final void m7618k(int i11) throws Exception {
        this.f15706H = true;
        this.f15719f = getBaseContext();
        TelephonyManager telephonyManager = (TelephonyManager) getSystemService(EternalContract.DEVICE_TYPE_PHONE);
        DisplayManager displayManager = (DisplayManager) getSystemService("display");
        this.f15731s = DexUtils.m6359h(this.f15719f, i11);
        Log.m6504d("SmartClipMainService", "isExternalDexDisplay: " + this.f15731s);
        if (this.f15731s) {
            Context contextCreateWindowContext = this.f15719f.createWindowContext(displayManager.getDisplay(i11), 2440, null);
            this.f15719f = contextCreateWindowContext;
            WindowManager windowManager = (WindowManager) contextCreateWindowContext.getSystemService("window");
            ExternalScreenReflectionUtils.m6369e(this, "mContext", this.f15719f);
            ExternalScreenReflectionUtils.m6369e(this, "mWindowAttributes", createLayoutParams());
            Constructor constructor = ExternalScreenReflectionUtils.m6365a(Context.class);
            Context context = this.f15719f;
            AbstractC6405j.m14278f(constructor, "constructor");
            try {
                Object objNewInstance = constructor.newInstance(context);
                ExternalScreenReflectionUtils.m6367c(objNewInstance, "setWindowManager", new Class[]{WindowManager.class, IBinder.class, String.class}, windowManager, null, null);
                ExternalScreenReflectionUtils.m6367c(objNewInstance, "requestFeature", new Class[]{Integer.TYPE}, 1);
                ((Window) objNewInstance).setCallback(this);
                ExternalScreenReflectionUtils.m6369e(this, "mWindow", objNewInstance);
                ExternalScreenReflectionUtils.m6369e(this, "mWindowManager", windowManager);
                Log.m6504d("SmartClipMainService", "SmartSelect is initialized for External display");
            } catch (Exception e2) {
                e2.printStackTrace();
                throw e2;
            }
        }
        Window window = getWindow();
        if (window == null) {
            return;
        }
        window.setBackgroundDrawableResource(R.color.transparent);
        this.f15736w2 = new SmartSelectToastManager(this.f15719f);
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(this.f15719f, R.style.Theme.DeviceDefault.Light);
        int i12 = com.samsung.android.app.smartcapture.R.string.toast_smart_select_not_usable;
        if (telephonyManager != null) {
            if (telephonyManager.getCallState() == 1) {
                if (Rune.f13062g0) {
                    i12 = com.samsung.android.app.smartcapture.R.string.toast_ai_select_not_usable;
                }
                Toast.makeText(contextThemeWrapper, getResources().getString(i12), 0).show();
                stopUiSupportService();
                return;
            }
            telephonyManager.listen(this.f15737x2, 32);
        }
        TelephonyManager telephonyManager2 = (TelephonyManager) getSystemService("phone2");
        if (telephonyManager2 != null) {
            if (telephonyManager2.getCallState() == 1) {
                if (Rune.f13062g0) {
                    i12 = com.samsung.android.app.smartcapture.R.string.toast_ai_select_not_usable;
                }
                Toast.makeText(contextThemeWrapper, getResources().getString(i12), 0).show();
                stopUiSupportService();
                return;
            }
            telephonyManager2.listen(this.f15738y2, 32);
        }
        SemDesktopModeManager semDesktopModeManager = (SemDesktopModeManager) getSystemService("desktopmode");
        if (semDesktopModeManager != null) {
            Log.m6501a("SmartClipMainService", "SemDesktopModeManager registerListener");
            semDesktopModeManager.registerListener(this.f15739z2);
        }
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.SCREEN_OFF");
        intentFilter.addAction("android.intent.action.CLOSE_SYSTEM_DIALOGS");
        intentFilter.addAction("com.samsung.android.action.START_DOCK_OR_HOME");
        intentFilter.addAction("com.sec.android.intent.action.AIR_BUTTON");
        intentFilter.addAction("com.samsung.pen.INSERT");
        intentFilter.addAction("com.samsung.keyguard.KEYGUARD_STATE_UPDATE");
        intentFilter.addAction("android.intent.action.HDMI_PLUGGED");
        IntentFilter intentFilter2 = new IntentFilter();
        intentFilter2.addAction("com.samsung.settings.action.talkback_toggled");
        intentFilter2.addAction("com.samsung.sec.android.clockpackage.alarm.ALARM_ALERT");
        intentFilter2.addAction("com.samsung.android.bixby.intent.action.CLIENT_VIEW_STATE_UPDATED");
        intentFilter2.addAction("com.samsung.android.spage.action.NOTICE_START_ACTIVITY");
        getBaseContext().registerReceiver(this.f15703A2, intentFilter, 4);
        getBaseContext().registerReceiver(this.f15703A2, intentFilter2, 2);
        getBaseContext().registerReceiver(this.f15703A2, new IntentFilter("com.samsung.android.app.smartcapture.SMART_SELECT_CROP_MODE_FINISHED"), "com.samsung.android.app.smartcapture.SMART_SELECT_CROP_MODE_FINISHED_PERMISSION", null, 4);
        try {
            new Scover().initialize(this);
        } catch (SsdkUnsupportedException | IllegalArgumentException e11) {
            Log.m6502b("SmartClipMainService", e11.toString());
        }
        this.f15709Q = new ScoverManager(this);
        ScoverManager.StateListener stateListener = new ScoverManager.StateListener() { // from class: com.samsung.android.app.smartcapture.smartselect.SmartClipMainService.4
            @Override // com.samsung.android.sdk.cover.ScoverManager.StateListener
            public final void onCoverStateChanged(ScoverState scoverState) {
                if (scoverState.getSwitchState()) {
                    Log.m6504d("SmartClipMainService", "Smart Select Cover state : open ");
                    return;
                }
                StringBuilder sb2 = new StringBuilder("Smart Select Cover state : close, isCropMode() : ");
                SmartClipMainService smartClipMainService = SmartClipMainService.this;
                sb2.append(smartClipMainService.m7622o());
                Log.m6504d("SmartClipMainService", sb2.toString());
                if (smartClipMainService.m7622o()) {
                    smartClipMainService.stopUiSupportService();
                }
            }
        };
        this.f15711X = stateListener;
        this.f15709Q.registerListener(stateListener);
        Log.m6501a("SmartClipMainService", "registerProcessMonitor");
        this.f15715b = ProcessObserverHandler.m6563m(this);
        try {
            ReflectionUtils.m6593b(ReflectionUtils.m6593b(null, "android.app.ActivityManagerNative", "getDefault", new Object[0]), null, "registerProcessObserver", this.f15715b);
        } catch (Exception e12) {
            AbstractC6317a.m14175s(e12, "registerProcessMonitor : failed to invoke registerProcessObserver() method : ", "SmartClipMainService");
        }
        if (DeviceUtils.m6341t0()) {
            this.f15732s2 = DeviceUtils.m6334q(this);
            DisplayManager displayManager2 = (DisplayManager) getSystemService("display");
            this.f15733t2 = displayManager2;
            if (this.f15734u2 == null) {
                DisplayManager.DisplayListener displayListener = new DisplayManager.DisplayListener() { // from class: com.samsung.android.app.smartcapture.smartselect.SmartClipMainService.5
                    @Override // android.hardware.display.DisplayManager.DisplayListener
                    public final void onDisplayAdded(int i13) {
                    }

                    /* JADX WARN: Type inference failed for: r4v1, types: [android.content.Context, com.samsung.android.app.smartcapture.smartselect.SmartClipMainService] */
                    @Override // android.hardware.display.DisplayManager.DisplayListener
                    public final void onDisplayChanged(int i13) {
                        ?? r5 = SmartClipMainService.this;
                        int iM6334q = DeviceUtils.m6334q(r5);
                        Log.m6501a("SmartClipMainService", AbstractC6317a.m14167k("onDisplayChanged: displayId = ", ", lidState = ", " (1:Close, 0:Open)", i13, iM6334q));
                        int i14 = r5.f15732s2;
                        if (i14 == -1 || i14 == iM6334q) {
                            return;
                        }
                        r5.f15732s2 = iM6334q;
                        ClipperRunner clipperRunner = r5.f15712Y;
                        if (clipperRunner != null) {
                            clipperRunner.m7635b();
                        }
                        SmartClipMainService.m7615h(r5, true);
                    }

                    @Override // android.hardware.display.DisplayManager.DisplayListener
                    public final void onDisplayRemoved(int i13) {
                    }
                };
                this.f15734u2 = displayListener;
                if (displayManager2 != null) {
                    displayManager2.registerDisplayListener(displayListener, null);
                }
            }
        }
    }

    /* JADX INFO: renamed from: l */
    public final Window m7619l() {
        return getWindow();
    }

    /* JADX INFO: renamed from: m */
    public final boolean m7620m() {
        Log.m6501a("SmartClipMainService", "getRecentMode mIsRecentMode :" + this.f15717d);
        return this.f15717d;
    }

    /* JADX INFO: renamed from: n */
    public final void m7621n() {
        ClipperFactoryManager clipperFactoryManager = this.f15710V1;
        SmartClipUtils.SelectMode selectMode = this.f15716c;
        SmartClipUtils.SmartSelectLaunchMode smartSelectLaunchMode = this.f15725m2;
        clipperFactoryManager.getClass();
        ClipperFactory clipperFactoryM7652a = ClipperFactoryManager.m7652a(selectMode, smartSelectLaunchMode);
        if (clipperFactoryM7652a != null) {
            ClipperRunner clipperRunner = this.f15712Y;
            clipperRunner.getClass();
            Log.m6501a("ClipperRunner", "setFactory()");
            clipperRunner.f15751c = clipperFactoryM7652a;
            ClipperRunner clipperRunner2 = this.f15712Y;
            clipperRunner2.getClass();
            Log.m6501a("ClipperRunner", "initView()");
            SmartClipMainService smartClipMainService = clipperRunner2.f15750b;
            FrameLayout frameLayout = (FrameLayout) smartClipMainService.getWindow().findViewById(com.samsung.android.app.smartcapture.R.id.crop_view_container);
            clipperRunner2.f15762n = false;
            if (frameLayout.getChildCount() != 0) {
                frameLayout.removeAllViews();
            }
            Log.m6501a("ClipperRunner", "createCropView()");
            CropView cropViewMo7651d = clipperRunner2.f15751c.mo7651d(clipperRunner2.f15749a, smartClipMainService, clipperRunner2.f15765q);
            clipperRunner2.f15754f = cropViewMo7651d;
            frameLayout.addView(cropViewMo7651d);
            if (m7626s(this.f15730r2)) {
                ClipperRunner clipperRunner3 = this.f15712Y;
                Rect rect = this.f15730r2;
                CropView cropView = clipperRunner3.f15754f;
                if (cropView instanceof ResizableCropView) {
                    ((ResizableCropView) cropView).setHeroRect(rect);
                    return;
                }
                return;
            }
            if (m7626s(this.f15728p2)) {
                ClipperRunner clipperRunner4 = this.f15712Y;
                Rect rect2 = this.f15728p2;
                CropView cropView2 = clipperRunner4.f15754f;
                if (cropView2 instanceof ResizableCropView) {
                    ((ResizableCropView) cropView2).setHeroRect(rect2);
                }
            }
        }
    }

    /* JADX INFO: renamed from: o */
    public final boolean m7622o() {
        Window window = getWindow();
        if (window == null) {
            Log.m6501a("SmartClipMainService", "window is null so isCropMOde : false");
            return false;
        }
        if (window.getDecorView().getVisibility() != 0 || DeviceUtils.m6302a(this.f15719f, f15702D2)) {
            return false;
        }
        Log.m6504d("SmartClipMainService", "isCropMode : true");
        return true;
    }

    public final IBinder onBind(Intent intent) {
        return new Messenger(new IncomingHandler()).getBinder();
    }

    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        SelectableModeController selectableModeController = this.f15713Z;
        if (selectableModeController != null) {
            int i11 = selectableModeController.f16341n2;
            int i12 = configuration.orientation;
            if (i11 != i12) {
                selectableModeController.f16341n2 = i12;
                View view = selectableModeController.f16327Y;
                if (view != null) {
                    view.setVisibility(8);
                }
                selectableModeController.m7805f();
                Resources resources = selectableModeController.f16329a.getResources();
                ((LinearLayout.LayoutParams) selectableModeController.f16324Q.getLayoutParams()).width = selectableModeController.f16335h2;
                int dimensionPixelSize = resources.getDimensionPixelSize(com.samsung.android.app.smartcapture.R.dimen.toolbar_buttons_start_margin);
                int dimensionPixelSize2 = resources.getDimensionPixelSize(com.samsung.android.app.smartcapture.R.dimen.smart_select_menu_toolbar_end_margin);
                View viewFindViewById = selectableModeController.f16324Q.findViewById(com.samsung.android.app.smartcapture.R.id.topToolbarMenuContainer);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) viewFindViewById.getLayoutParams();
                int i13 = (selectableModeController.f16335h2 - dimensionPixelSize) - dimensionPixelSize2;
                if (selectableModeController.f16338k2) {
                    i13 /= 5;
                }
                layoutParams.width = i13;
                layoutParams.leftMargin = dimensionPixelSize;
                layoutParams.rightMargin = dimensionPixelSize2;
                viewFindViewById.setLayoutParams(layoutParams);
                View viewFindViewById2 = selectableModeController.f16324Q.findViewById(com.samsung.android.app.smartcapture.R.id.toolbar_background_for_anim);
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) viewFindViewById2.getLayoutParams();
                layoutParams2.width = i13 + dimensionPixelSize + dimensionPixelSize2;
                viewFindViewById2.setLayoutParams(layoutParams2);
            }
        }
    }

    public final void onCreate() {
        super.onCreate();
        new Thread(new RunnableC5680a(this, 0)).start();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void onDestroy() {
        DisplayManager displayManager;
        TelephonyManager telephonyManager;
        Log.m6504d("SmartClipMainService", "onDestroy");
        Log.m6501a("SmartClipMainService", "unregisterProcessMonitor");
        try {
            ReflectionUtils.m6593b(ReflectionUtils.m6593b(null, "android.app.ActivityManagerNative", "getDefault", new Object[0]), null, "unregisterProcessObserver", this.f15715b);
        } catch (Exception e2) {
            AbstractC6317a.m14175s(e2, "unregisterProcessMonitor : failed to invoke unregisterProcessObserver() method : ", "SmartClipMainService");
        }
        if (this.f15737x2 != null) {
            ((TelephonyManager) getSystemService(EternalContract.DEVICE_TYPE_PHONE)).listen(this.f15737x2, 0);
        }
        if (this.f15738y2 != null && (telephonyManager = (TelephonyManager) getSystemService("phone2")) != null) {
            telephonyManager.listen(this.f15738y2, 0);
        }
        this.f15714a = false;
        try {
            if (this.f15703A2 != null) {
                getBaseContext().unregisterReceiver(this.f15703A2);
                this.f15703A2 = null;
            }
        } catch (IllegalArgumentException e11) {
            Log.m6502b("SmartClipMainService", e11.toString());
            this.f15703A2 = null;
        }
        ScoverManager scoverManager = this.f15709Q;
        if (scoverManager != null) {
            scoverManager.unregisterListener(this.f15711X);
        }
        if (DeviceUtils.m6341t0() && (displayManager = this.f15733t2) != null) {
            try {
                displayManager.unregisterDisplayListener(this.f15734u2);
            } catch (IllegalArgumentException e12) {
                Log.m6502b("SmartClipMainService", e12.toString());
            }
        }
        SemDesktopModeManager semDesktopModeManager = (SemDesktopModeManager) getSystemService("desktopmode");
        if (semDesktopModeManager != null) {
            semDesktopModeManager.unregisterListener(this.f15739z2);
        }
        if (!m7623p()) {
            Log.m6504d("SmartClipMainService", "onDestroy isPinServiceAlive false");
            Log.m6501a("SmartClipMainService", "setProcessForeground : ");
            ActivityManager activityManager = (ActivityManager) getApplicationContext().getSystemService("activity");
            HashMap map = DeviceUtils.f12964a;
            SepWrapper.ActivityManager.m6638b(activityManager, this.f15720h2, Process.myPid(), false);
        }
        m7629v(1);
        super.onDestroy();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int onStartCommand(Intent intent, int i11, int i12) throws Exception {
        Log.m6504d("SmartClipMainService", "onStartCommand");
        Log.m6505e(getApplicationContext());
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(getBaseContext(), R.style.Theme.DeviceDefault.Light);
        Bundle extras = intent.getExtras();
        final int i13 = 0;
        if (extras == null) {
            Log.m6507g("SmartClipMainService", "onStartCommand : bundle is null!!");
            if (!this.f15706H) {
                m7618k(0);
                return 2;
            }
        } else {
            int i14 = extras.getInt("displayId", 0);
            this.f15726n2 = i14;
            if (!this.f15706H) {
                m7618k(i14);
            }
            boolean z9 = extras.getBoolean("startFromEdge", false);
            if (m7625r()) {
                Toast.makeText(contextThemeWrapper, getString(Rune.f13062g0 ? com.samsung.android.app.smartcapture.R.string.ai_select_already_open : com.samsung.android.app.smartcapture.R.string.smart_select_already_open), 0).show();
                Log.m6502b("SmartClipMainService", "onStartCommand : The service is already running!, command from edge panel = " + z9);
                return 2;
            }
            KeyguardManager keyguardManager = (KeyguardManager) getApplicationContext().getSystemService("keyguard");
            int i15 = 4;
            if (keyguardManager.isKeyguardLocked() && !keyguardManager.isKeyguardSecure()) {
                Context applicationContext = getApplicationContext();
                HashMap map = DeviceUtils.f12964a;
                Log.m6504d("DeviceUtils", "unlockLockScreen");
                new Handler().postDelayed(new RunnableC4741b(applicationContext, i15), 10L);
            }
            Log.m6501a("SmartClipMainService", "setProcessForeground : ");
            ActivityManager activityManager = (ActivityManager) getApplicationContext().getSystemService("activity");
            HashMap map2 = DeviceUtils.f12964a;
            final int i16 = 1;
            SepWrapper.ActivityManager.m6638b(activityManager, this.f15720h2, Process.myPid(), true);
            String string = extras.getString("select_mode");
            this.f15725m2 = z9 ? SmartClipUtils.SmartSelectLaunchMode.MODE_EDGE : SmartClipUtils.SmartSelectLaunchMode.MODE_SPEN;
            if (extras.containsKey(ImageConst.KEY_BOUNDARY_RECT)) {
                RectF rectF = (RectF) extras.getParcelable(ImageConst.KEY_BOUNDARY_RECT, RectF.class);
                this.f15730r2 = new Rect((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
            }
            if (string != null) {
                SmartClipUtils.SmartSelectLaunchMode smartSelectLaunchMode = this.f15725m2;
                SmartClipUtils.SmartSelectLaunchMode smartSelectLaunchMode2 = SmartClipUtils.SmartSelectLaunchMode.MODE_SPEN;
                if (smartSelectLaunchMode == smartSelectLaunchMode2) {
                    Context context = this.f15719f;
                    if (Settings.Secure.getInt(context.getContentResolver(), "accessibility_display_magnification_enabled", 0) == 1 || Settings.Secure.getInt(context.getContentResolver(), "accessibility_display_magnification_navbar_enabled", 0) == 1 || Settings.Secure.getInt(context.getContentResolver(), "accessibility_magnification_shortcut", 0) != 0) {
                        Log.m6502b("SmartClipMainService", "onStartCommand : Magnification is enabled");
                        Resources resources = getResources();
                        Toast.makeText(contextThemeWrapper, String.format(resources.getString(com.samsung.android.app.smartcapture.R.string.cant_use_ps_while_ps_in_use), resources.getString(Rune.f13062g0 ? com.samsung.android.app.smartcapture.R.string.ai_select : com.samsung.android.app.smartcapture.R.string.smart_select), resources.getString(com.samsung.android.app.smartcapture.R.string.magnification)), 0).show();
                        stopUiSupportService();
                        return 2;
                    }
                }
                if (this.f15725m2 != smartSelectLaunchMode2) {
                    switch (string) {
                        case "RECTANGLE":
                            SmartCaptureSamsungAnalyticsUtils.m6196b("301", "3011", "Rectangle");
                            break;
                        case "GIF":
                            SmartCaptureSamsungAnalyticsUtils.m6196b("301", "3011", "GIF Animation");
                            break;
                        case "PIN":
                            SmartCaptureSamsungAnalyticsUtils.m6196b("301", "3011", "Pin to screen");
                            break;
                        case "OVAL":
                            SmartCaptureSamsungAnalyticsUtils.m6196b("301", "3011", "Oval");
                            break;
                    }
                }
                switch (string) {
                    case "RECTANGLE":
                        this.f15716c = SmartClipUtils.SelectMode.RECTANGLE_MODE;
                        break;
                    case "GIF":
                        if (DexUtils.m6359h(this.f15719f, this.f15726n2)) {
                            getWindow().requestFeature(1);
                            getWindow().getDecorView().setAccessibilityPaneTitle(getString(com.samsung.android.app.smartcapture.R.string.gif_window_title));
                        } else {
                            getWindow().setTitle(getString(com.samsung.android.app.smartcapture.R.string.gif_window_title));
                        }
                        this.f15716c = SmartClipUtils.SelectMode.AGIF_MODE;
                        break;
                    case "PIN":
                        this.f15716c = SmartClipUtils.SelectMode.PIN_MODE;
                        if (extras.getBoolean("isKeyguardLocked")) {
                            new Handler().postDelayed(new RunnableC5680a(this, 1), 300L);
                            break;
                        } else if (m7623p()) {
                            m7632y();
                            return 2;
                        }
                        break;
                    case "OVAL":
                        this.f15716c = SmartClipUtils.SelectMode.OVAL_MODE;
                        break;
                }
                if (SemSystemPropertiesWrapper.m6632a("net.mirrorlink.on").equals("1")) {
                    Log.m6504d("SmartClipMainService", "onStartCommand : Mirrorlink is on");
                    return 2;
                }
                super.onStartCommand(intent, i11, i12);
                Window window = getWindow();
                if (window == null) {
                    return 2;
                }
                if (this.f15725m2 == smartSelectLaunchMode2) {
                    setContentView(com.samsung.android.app.smartcapture.R.layout.smart_select_layout);
                    this.f15722j2 = findViewById(com.samsung.android.app.smartcapture.R.id.smart_select_toolbar_layout);
                    WindowManager windowManager = (WindowManager) this.f15719f.getSystemService("window");
                    WindowManager.LayoutParams attributes = window.getAttributes();
                    window.setAttributes(attributes);
                    int systemUiVisibility = window.getDecorView().getSystemUiVisibility();
                    if (!DeviceUtils.m6321j0(this.f15719f)) {
                        systemUiVisibility |= SpenSettingSelectionInfo.FIND_TYPE_PAINTING;
                    }
                    window.getDecorView().setSystemUiVisibility(systemUiVisibility);
                    try {
                        windowManager.updateViewLayout(window.getDecorView(), attributes);
                    } catch (IllegalArgumentException e2) {
                        Log.m6502b("SmartClipMainService", e2.toString());
                    }
                } else {
                    setContentView(com.samsung.android.app.smartcapture.R.layout.smart_select_edge_layout);
                }
                try {
                    ReflectionUtils.m6593b(window, null, "setDecorFitsSystemWindows", Boolean.FALSE);
                } catch (ClassNotFoundException | IllegalAccessException | NoSuchMethodException | InvocationTargetException e11) {
                    Log.m6504d("SmartClipMainService", e11.getMessage());
                }
                window.getDecorView().setSystemUiVisibility(window.getDecorView().getSystemUiVisibility());
                window.setStatusBarColor(0);
                window.setNavigationBarColor(0);
                if (!FileUtils.m6399a()) {
                    Log.m6502b("SmartClipMainService", "storage is full, service stop");
                    Resources resources2 = getResources();
                    String str = String.format(resources2.getString(com.samsung.android.app.smartcapture.R.string.unable_to_open), resources2.getString(Rune.f13062g0 ? com.samsung.android.app.smartcapture.R.string.ai_select : com.samsung.android.app.smartcapture.R.string.smart_select));
                    AlertDialog.Builder builder = new AlertDialog.Builder(this.f15719f);
                    builder.setTitle(str).setMessage(resources2.getString(com.samsung.android.app.smartcapture.R.string.not_enough_storage)).setPositiveButton(com.samsung.android.app.smartcapture.R.string.ok, (DialogInterface.OnClickListener) null);
                    AlertDialog alertDialogCreate = builder.create();
                    this.f15723k2 = alertDialogCreate;
                    alertDialogCreate.getWindow().setType(DeviceUtils.m6286K("SEM_TYPE_SMART_SELECT"));
                    this.f15723k2.getWindow().setFlags(32, 32);
                    this.f15723k2.show();
                    this.f15723k2.setOnDismissListener(new DialogInterface.OnDismissListener(this) { // from class: ik.d

                        /* JADX INFO: renamed from: b */
                        public final /* synthetic */ SmartClipMainService f25827b;

                        {
                            this.f25827b = this;
                        }

                        @Override // android.content.DialogInterface.OnDismissListener
                        public final void onDismiss(DialogInterface dialogInterface) {
                            int i17 = i13;
                            SmartClipMainService smartClipMainService = this.f25827b;
                            switch (i17) {
                                case 0:
                                    smartClipMainService.stopUiSupportService();
                                    break;
                                default:
                                    smartClipMainService.stopUiSupportService();
                                    break;
                            }
                        }
                    });
                    return 2;
                }
                if (!Environment.isExternalStorageManager()) {
                    window.getDecorView().setVisibility(4);
                    AlertDialog alertDialog = this.f15724l2;
                    if (alertDialog == null || !alertDialog.isShowing()) {
                        ScrollView scrollView = (ScrollView) View.inflate(this.f15719f, com.samsung.android.app.smartcapture.R.layout.special_access_permission_popup, null);
                        AlertDialog.Builder builder2 = new AlertDialog.Builder(this.f15719f, com.samsung.android.app.smartcapture.R.style.DialogAlertTheme);
                        builder2.setView(com.samsung.android.app.smartcapture.R.layout.permission_popup);
                        TextView textView = (TextView) scrollView.findViewById(com.samsung.android.app.smartcapture.R.id.description);
                        Context context2 = this.f15719f;
                        StringBuilder sb2 = new StringBuilder("<B>");
                        Context context3 = this.f15719f;
                        sb2.append(context3.getString(context3.getApplicationInfo().labelRes));
                        sb2.append("</B>");
                        textView.setText(Html.fromHtml(context2.getString(com.samsung.android.app.smartcapture.R.string.special_access_permission_popup_body, sb2.toString())));
                        ((TextView) scrollView.findViewById(com.samsung.android.app.smartcapture.R.id.permission_name)).setText(com.samsung.android.app.smartcapture.R.string.all_files_access_permission);
                        builder2.setView(scrollView);
                        builder2.setPositiveButton(com.samsung.android.app.smartcapture.R.string.settings, new DialogInterfaceOnClickListenerC0246d(i15, this));
                        AlertDialog alertDialogCreate2 = builder2.create();
                        this.f15724l2 = alertDialogCreate2;
                        alertDialogCreate2.getWindow().setType(2008);
                        this.f15724l2.show();
                        this.f15724l2.setOnDismissListener(new DialogInterface.OnDismissListener(this) { // from class: ik.d

                            /* JADX INFO: renamed from: b */
                            public final /* synthetic */ SmartClipMainService f25827b;

                            {
                                this.f25827b = this;
                            }

                            @Override // android.content.DialogInterface.OnDismissListener
                            public final void onDismiss(DialogInterface dialogInterface) {
                                int i17 = i16;
                                SmartClipMainService smartClipMainService = this.f25827b;
                                switch (i17) {
                                    case 0:
                                        smartClipMainService.stopUiSupportService();
                                        break;
                                    default:
                                        smartClipMainService.stopUiSupportService();
                                        break;
                                }
                            }
                        });
                    }
                }
                this.f15714a = true;
                this.f15735v2 = new MultiWindowManagerReflection().m6588q();
                new Thread(new Runnable() { // from class: com.samsung.android.app.smartcapture.smartselect.a
                    @Override // java.lang.Runnable
                    public final void run() {
                        String[] strArr = SmartClipMainService.f15702D2;
                        Rune.f13043a.getClass();
                        boolean zM6389h = Rune.m6389h();
                        SmartClipMainService smartClipMainService = this.f15748a;
                        if (!zM6389h) {
                            Log.m6504d("SmartClipMainService", "Boundary detection not supported");
                            ((SmartClipMainService.C25597) smartClipMainService.f15705C2).m7633a(null, null);
                            return;
                        }
                        Bitmap bitmapM6190a = AliveShotImageUtils.m6190a(smartClipMainService.f15719f);
                        if (bitmapM6190a == null) {
                            Log.m6502b("SmartClipMainService", "Extract boundary : bitmap is null");
                            SmartClipMainService.C25597 c25597 = (SmartClipMainService.C25597) smartClipMainService.f15705C2;
                            c25597.getClass();
                            Log.m6504d("SmartClipMainService", "onError: Let continue without hero rect");
                            SmartClipMainService.this.f15704B2.sendEmptyMessage(2);
                            return;
                        }
                        ScreenAiEngine screenAiEngine = ScreenAiEngine.f16395a;
                        Context context4 = smartClipMainService.f15719f;
                        screenAiEngine.getClass();
                        ScreenAnalysisImpl screenAnalysisImplM7818c = ScreenAiEngine.m7818c(context4);
                        ScreenAiOption screenAiOption = new ScreenAiOption(ScreenAiFeature.BOUNDARY_DETECTION);
                        List<OnScreenEntity> list = (List) screenAnalysisImplM7818c.m7826c(bitmapM6190a, Set.of(screenAiOption), new ScreenAiContext()).get(screenAiOption);
                        if (list != null) {
                            for (OnScreenEntity onScreenEntity : list) {
                                Rect rect = new Rect();
                                RectUtils rectUtils = RectUtils.f13146a;
                                Rect f16738a = onScreenEntity.getF16738a();
                                rectUtils.getClass();
                                RectUtils.m6483c(bitmapM6190a, f16738a).round(rect);
                                smartClipMainService.f15729q2.add(rect);
                            }
                        }
                        HeroBoxHandler heroBoxHandler = new HeroBoxHandler(bitmapM6190a, smartClipMainService.f15729q2);
                        Rect rectM6185b = heroBoxHandler.m6185b();
                        File file = new File(AliveShotConstants.f12833b);
                        if (file.exists() && !file.isDirectory()) {
                            heroBoxHandler.m6184a();
                        }
                        ((SmartClipMainService.C25597) smartClipMainService.f15705C2).m7633a(rectM6185b, smartClipMainService.f15729q2);
                    }
                }).start();
                return 2;
            }
        }
        return 2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: p */
    public final boolean m7623p() {
        List<SemWindowManager.VisibleWindowInfo> listM6766b = WindowManagerUtils.m6766b();
        if (listM6766b == null) {
            return false;
        }
        String packageName = getPackageName();
        for (SemWindowManager.VisibleWindowInfo visibleWindowInfo : listM6766b) {
            if (visibleWindowInfo.name.contains("SmartSelect/FloatingWindow/") && visibleWindowInfo.packageName.equals(packageName)) {
                Log.m6504d("SmartClipMainService", "PinWindow Active: " + visibleWindowInfo.name);
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: q */
    public final boolean m7624q(String str) {
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) getSystemService("activity")).getRunningAppProcesses();
        if (runningAppProcesses == null) {
            return false;
        }
        String str2 = getPackageName() + str;
        Iterator<ActivityManager.RunningAppProcessInfo> it = runningAppProcesses.iterator();
        while (it.hasNext()) {
            if (str2.equals(it.next().processName)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: r */
    public final boolean m7625r() {
        return this.f15714a && getApplicationContext() != null;
    }

    /* JADX INFO: renamed from: s */
    public final boolean m7626s(Rect rect) {
        Point pointM6350y = DeviceUtils.m6350y(this.f15719f);
        return rect != null && rect.left >= 0 && rect.top >= 0 && rect.height() > 0 && rect.width() > 0 && rect.bottom <= pointM6350y.y && rect.right <= pointM6350y.x;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: t */
    public final void m7627t(int i11) {
        Log.m6504d("SmartClipMainService", "onCallStateChanged : callState = " + i11);
        if (i11 == 1) {
            Log.m6501a("SmartClipMainService", "onCallStateChanged : Call is ringing!");
            if (m7622o()) {
                ClipperRunner clipperRunner = this.f15712Y;
                if (clipperRunner != null) {
                    clipperRunner.m7634a(false);
                }
                Toast.makeText(new ContextThemeWrapper(getBaseContext(), R.style.Theme.DeviceDefault.Light), getResources().getString(Rune.f13062g0 ? com.samsung.android.app.smartcapture.R.string.toast_ai_select_not_usable : com.samsung.android.app.smartcapture.R.string.toast_smart_select_not_usable), 0).show();
                stopUiSupportService();
            }
        }
    }

    /* JADX INFO: renamed from: u */
    public final void m7628u() {
        this.f15736w2.m7753b(false);
        ClipperRunner clipperRunner = this.f15712Y;
        if (clipperRunner != null) {
            CropView cropView = clipperRunner.f15754f;
            if (cropView.f16146c == null) {
                Log.m6504d("CropView", "SmartSelect's Magnifier didn't set, ignore!");
            } else {
                Log.m6504d("CropView", "Stop SmartSelect's Magnifier");
                cropView.f16146c.mo6528i();
            }
        }
        stopUiSupportService();
    }

    /* JADX INFO: renamed from: v */
    public final void m7629v(int i11) {
        try {
            ArrayList<Messenger> arrayList = this.f15707L;
            if (arrayList != null) {
                for (Messenger messenger : arrayList) {
                    Message messageObtain = Message.obtain();
                    messageObtain.what = i11;
                    messenger.send(messageObtain);
                }
            }
        } catch (RemoteException e2) {
            Log.m6502b("SmartClipMainService", e2.toString());
        }
    }

    /* JADX INFO: renamed from: w */
    public final void m7630w(boolean z9) {
        Log.m6501a("SmartClipMainService", "setEditMode : " + z9);
        this.f15718e = z9;
    }

    /* JADX INFO: renamed from: x */
    public final void m7631x(boolean z9) {
        Log.m6501a("SmartClipMainService", "setRecentMode : " + z9);
        this.f15717d = z9;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: y */
    public final void m7632y() {
        Toast.makeText(new ContextThemeWrapper(getBaseContext(), R.style.Theme.DeviceDefault.Light), getString(com.samsung.android.app.smartcapture.R.string.remove_pinned_image_and_try_again), 0).show();
        Log.m6502b("SmartClipMainService", "onStartCommand : The Pin service is already running!");
        stopUiSupportService();
    }
}
