package com.samsung.android.app.smartcapture.pinscreen.pin;

import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Configuration;
import android.hardware.display.DisplayManager;
import android.net.Uri;
import android.os.Binder;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.os.Process;
import android.os.RemoteException;
import android.provider.Settings;
import android.view.Display;
import android.view.MotionEvent;
import android.view.View;
import android.view.Window;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.widget.Toast;
import com.samsung.android.app.SemUiSupportService;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import com.samsung.android.app.smartcapture.baseutil.device.ExternalScreenReflectionUtils;
import com.samsung.android.app.smartcapture.baseutil.file.FileUtils;
import com.samsung.android.app.smartcapture.baseutil.reflections.ReflectionViewContainer;
import com.samsung.android.app.smartcapture.baseutil.sep.SepWrapper;
import com.samsung.android.app.smartcapture.baseutil.user.UserSwitchUtils;
import com.samsung.android.app.smartcapture.baseutil.view.NavigationBarUtils;
import com.samsung.android.app.smartcapture.pinscreen.controller.PinScreenController;
import com.samsung.android.app.smartcapture.pinscreen.controller.PinUiController;
import com.samsung.android.app.smartcapture.pinscreen.observer.DisplayStateManager;
import com.samsung.android.app.smartcapture.pinscreen.observer.DisplayStateManager$register$1;
import com.samsung.android.app.smartcapture.pinscreen.observer.FontChangeObserver;
import com.samsung.android.app.smartcapture.pinscreen.observer.PinBroadcastReceiver;
import com.samsung.android.app.smartcapture.pinscreen.util.DisplayInfo;
import com.samsung.android.app.smartcapture.pinscreen.util.PinLogger;
import com.samsung.android.app.smartcapture.pinscreen.util.PinLoggerImpl;
import com.samsung.android.app.smartcapture.pinscreen.util.PinScreenUtils;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.scloud.lib.platform.api.ScpmApiContract;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import fj.RunnableC4750h;
import java.io.File;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p004a3.AbstractC0073a;
import p196hj.C5427a;
import p474u9.AbstractC10177l0;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0006"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/pinscreen/pin/PinUiService;", "Lcom/samsung/android/app/SemUiSupportService;", "<init>", "()V", "IncomingHandler", "Companion", "pinscreen_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class PinUiService extends SemUiSupportService {

    /* JADX INFO: renamed from: H */
    public final C5427a f13797H;

    /* JADX INFO: renamed from: L */
    public final C5427a f13798L;

    /* JADX INFO: renamed from: a */
    public final PinLoggerImpl f13799a;

    /* JADX INFO: renamed from: b */
    public Context f13800b;

    /* JADX INFO: renamed from: c */
    public Binder f13801c;

    /* JADX INFO: renamed from: d */
    public PinScreenController f13802d;

    /* JADX INFO: renamed from: e */
    public Messenger f13803e;

    /* JADX INFO: renamed from: f */
    public int f13804f;

    /* JADX INFO: renamed from: s */
    public int f13805s;

    @Metadata(m14255d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000¨\u0006\b"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/pinscreen/pin/PinUiService$Companion;", "", "<init>", "()V", "TAG", "", "SEM_TYPE_SYSTEM_DIALOG", "", "pinscreen_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(int i11) {
            this();
        }

        private Companion() {
        }
    }

    @Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/pinscreen/pin/PinUiService$IncomingHandler;", "Landroid/os/Handler;", "pinscreen_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class IncomingHandler extends Handler {

        /* JADX INFO: renamed from: a */
        public final PinLoggerImpl f13806a;

        /* JADX INFO: renamed from: b */
        public final WeakReference f13807b;

        public IncomingHandler(PinUiService pinUiService) {
            super(Looper.getMainLooper());
            PinLogger.f13827a.getClass();
            this.f13806a = PinLogger.Companion.m6994a("IncomingHandler");
            this.f13807b = new WeakReference(pinUiService);
        }

        @Override // android.os.Handler
        public final void handleMessage(Message msg) {
            AbstractC6405j.m14278f(msg, "msg");
            Object obj = this.f13807b.get();
            AbstractC6405j.m14275c(obj);
            PinUiService pinUiService = (PinUiService) obj;
            int i11 = msg.what;
            PinLoggerImpl pinLoggerImpl = this.f13806a;
            if (i11 == 1) {
                pinLoggerImpl.m6514d("handleMessage MSG_SET_MESSENGER", new Object[0]);
                Messenger replyTo = msg.replyTo;
                AbstractC6405j.m14277e(replyTo, "replyTo");
                pinUiService.f13803e = replyTo;
                removeCallbacksAndMessages(null);
                return;
            }
            if (i11 != 3) {
                pinLoggerImpl.m6514d(AbstractC8471a.m17545f(i11, "handleMessage: "), new Object[0]);
                return;
            }
            pinLoggerImpl.m6514d("handleMessage MSG_SEND_CURRENT_AND_MAX_NUMBER_OF_PINS", new Object[0]);
            PinScreenController pinScreenController = pinUiService.f13802d;
            if (pinScreenController == null) {
                AbstractC6405j.m14283k("pinScreenController");
                throw null;
            }
            HashMap map = pinScreenController.f13597V1;
            if (map == null) {
                AbstractC6405j.m14283k("pinUiControllerMap");
                throw null;
            }
            int size = map.size();
            PinScreenController pinScreenController2 = pinUiService.f13802d;
            if (pinScreenController2 == null) {
                AbstractC6405j.m14283k("pinScreenController");
                throw null;
            }
            try {
                msg.replyTo.send(Message.obtain(null, 3, size, pinScreenController2.m6962a()));
            } catch (RemoteException e2) {
                pinLoggerImpl.mo6510b("send MSG_SEND_CURRENT_AND_MAX_NUMBER_OF_PINS RemoteException occurred: ", e2);
            }
        }
    }

    static {
        new Companion(0);
    }

    public PinUiService() {
        PinLogger.f13827a.getClass();
        this.f13799a = PinLogger.Companion.m6994a("PinUiService");
        this.f13804f = -1;
        this.f13797H = new C5427a(this, 0);
        this.f13798L = new C5427a(this, 1);
    }

    /* JADX INFO: renamed from: a */
    public static void m6989a(PinUiService pinUiService) {
        pinUiService.stopUiSupportService();
    }

    /* JADX INFO: renamed from: b */
    public final void m6990b(boolean z9) {
        this.f13799a.m6514d(AbstractC0073a.m164p("setProcessForeground: ", z9), new Object[0]);
        Context applicationContext = getApplicationContext();
        Object systemService = applicationContext != null ? applicationContext.getSystemService("activity") : null;
        AbstractC6405j.m14276d(systemService, "null cannot be cast to non-null type android.app.ActivityManager");
        ActivityManager activityManager = (ActivityManager) systemService;
        Binder binder = this.f13801c;
        if (binder != null) {
            activityManager.semSetProcessImportant(binder, Process.myPid(), z9);
        } else {
            AbstractC6405j.m14283k("foregroundToken");
            throw null;
        }
    }

    public final WindowManager.LayoutParams createLayoutParams() {
        this.f13799a.m6514d("createLayoutParams", new Object[0]);
        WindowManager.LayoutParams layoutParamsCreateLayoutParams = super.createLayoutParams();
        AbstractC6405j.m14277e(layoutParamsCreateLayoutParams, "createLayoutParams(...)");
        layoutParamsCreateLayoutParams.x = 0;
        layoutParamsCreateLayoutParams.y = 0;
        layoutParamsCreateLayoutParams.width = -1;
        layoutParamsCreateLayoutParams.height = -1;
        layoutParamsCreateLayoutParams.type = 2412;
        layoutParamsCreateLayoutParams.flags = (layoutParamsCreateLayoutParams.flags | (-2122316792)) & (-513);
        layoutParamsCreateLayoutParams.gravity = 8388659;
        layoutParamsCreateLayoutParams.semAddExtensionFlags(131136);
        PinLoggerImpl pinLoggerImpl = PinScreenUtils.f13830a;
        layoutParamsCreateLayoutParams.setTitle("SmartSelect/FloatingWindow/" + SepWrapper.UserHandle.m6672a());
        layoutParamsCreateLayoutParams.layoutInDisplayCutoutMode = 1;
        layoutParamsCreateLayoutParams.setFitInsetsTypes(0);
        return layoutParamsCreateLayoutParams;
    }

    public final boolean dispatchTouchEvent(MotionEvent event) {
        AbstractC6405j.m14278f(event, "event");
        PinScreenController pinScreenController = this.f13802d;
        if (pinScreenController == null) {
            AbstractC6405j.m14283k("pinScreenController");
            throw null;
        }
        PinScreenController.f13591i2 = false;
        if (event.getAction() == 4) {
            if (NavigationBarUtils.m6738d(pinScreenController.f13601a)) {
                new Handler(Looper.getMainLooper()).postDelayed(new RunnableC4750h(1, pinScreenController), 500L);
            } else {
                pinScreenController.m6965e();
            }
        }
        return super.dispatchTouchEvent(event);
    }

    public final Context getApplicationContext() {
        if (this.f13804f == -1) {
            return super.getApplicationContext();
        }
        Context context = this.f13800b;
        if (context != null) {
            return context.getApplicationContext();
        }
        AbstractC6405j.m14283k("displayContext");
        throw null;
    }

    public final Context getBaseContext() {
        if (this.f13804f == -1) {
            return super.getBaseContext();
        }
        Context context = this.f13800b;
        if (context != null) {
            return context;
        }
        AbstractC6405j.m14283k("displayContext");
        throw null;
    }

    public final IBinder onBind(Intent intent) {
        AbstractC6405j.m14278f(intent, "intent");
        IBinder binder = new Messenger(new IncomingHandler(this)).getBinder();
        AbstractC6405j.m14277e(binder, "getBinder(...)");
        return binder;
    }

    public final void onConfigurationChanged(Configuration newConfig) {
        AbstractC6405j.m14278f(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        PinScreenController pinScreenController = this.f13802d;
        if (pinScreenController == null) {
            AbstractC6405j.m14283k("pinScreenController");
            throw null;
        }
        PinLoggerImpl pinLoggerImpl = pinScreenController.f13606f;
        int i11 = newConfig.orientation;
        int i12 = newConfig.densityDpi;
        int i13 = pinScreenController.f13595M;
        boolean z9 = PinScreenController.f13592j2;
        StringBuilder sbM8502s = AbstractC2834b.m8502s("newConfig orientation: ", " densityDpi: ", " mLastDensityDpi: ", i11, i12);
        sbM8502s.append(i13);
        sbM8502s.append(" skipUpdatePinUiControllerMap: ");
        sbM8502s.append(z9);
        pinLoggerImpl.m6514d(sbM8502s.toString(), new Object[0]);
        if (PinScreenController.f13592j2) {
            return;
        }
        int i14 = pinScreenController.f13595M;
        int i15 = newConfig.densityDpi;
        if (i14 != i15) {
            pinScreenController.f13595M = i15;
            if ((newConfig.uiMode & 15) == 2) {
                return;
            }
            pinScreenController.m6966f();
            return;
        }
        DisplayInfo.Companion companion = DisplayInfo.f13817g;
        Context context = pinScreenController.f13601a;
        int i16 = pinScreenController.f13603c;
        companion.getClass();
        AbstractC6405j.m14278f(context, "context");
        DisplayInfo.f13820j = new DisplayInfo(context, i16 == -1 ? null : context.getDisplay());
        HashMap map = pinScreenController.f13597V1;
        if (map == null) {
            AbstractC6405j.m14283k("pinUiControllerMap");
            throw null;
        }
        Iterator it = map.entrySet().iterator();
        while (it.hasNext()) {
            ((PinUiController) ((Map.Entry) it.next()).getValue()).m6973f(newConfig);
        }
    }

    public final void onCreate() {
        this.f13799a.m6514d("onCreate", new Object[0]);
        super.onCreate();
        Context context = getContext();
        AbstractC6405j.m14277e(context, "getContext(...)");
        this.f13800b = context;
        this.f13801c = new Binder();
    }

    public final void onDestroy() {
        this.f13799a.m6514d("onDestroy", new Object[0]);
        PinScreenController pinScreenController = this.f13802d;
        if (pinScreenController != null) {
            pinScreenController.f13606f.m6514d("onDestroy", new Object[0]);
            PinScreenController.f13592j2 = false;
            String strM19442h = AbstractC10177l0.m19442h(pinScreenController.f13601a.getFilesDir().getAbsolutePath(), File.separator, "Pin");
            if (FileUtils.m6414p(strM19442h)) {
                FileUtils.m6406h(new File(strM19442h));
            }
            HashMap map = pinScreenController.f13597V1;
            if (map == null) {
                AbstractC6405j.m14283k("pinUiControllerMap");
                throw null;
            }
            for (Map.Entry entry : map.entrySet()) {
                ((PinUiController) entry.getValue()).f13616e.m6953i(4);
                FileUtils.m6404f(((PinUiController) entry.getValue()).f13614c.f13768a);
            }
            HashMap map2 = pinScreenController.f13597V1;
            if (map2 == null) {
                AbstractC6405j.m14283k("pinUiControllerMap");
                throw null;
            }
            map2.clear();
            DisplayInfo.f13817g.getClass();
            DisplayInfo.f13820j = null;
            PinBroadcastReceiver pinBroadcastReceiver = pinScreenController.f13596Q;
            pinBroadcastReceiver.f13795e.mo6511c(ScpmApiContract.Method.UNREGISTER, new Object[0]);
            pinBroadcastReceiver.f13791a.unregisterReceiver(pinBroadcastReceiver);
            FontChangeObserver fontChangeObserver = pinScreenController.f13598X;
            fontChangeObserver.f13789c.mo6511c(ScpmApiContract.Method.UNREGISTER, new Object[0]);
            fontChangeObserver.f13787a.getContentResolver().unregisterContentObserver(fontChangeObserver);
            DisplayStateManager displayStateManager = pinScreenController.f13599Y;
            PinLoggerImpl pinLoggerImpl = displayStateManager.f13783d;
            pinLoggerImpl.mo6511c(ScpmApiContract.Method.UNREGISTER, new Object[0]);
            try {
                DisplayManager displayManager = displayStateManager.f13784e;
                if (displayManager == null) {
                    AbstractC6405j.m14283k("displayManager");
                    throw null;
                }
                DisplayStateManager$register$1 displayStateManager$register$1 = displayStateManager.f13785f;
                if (displayStateManager$register$1 == null) {
                    AbstractC6405j.m14283k("displayListener");
                    throw null;
                }
                displayManager.unregisterDisplayListener(displayStateManager$register$1);
                UserSwitchUtils.m6715b(pinScreenController.f13608s);
            } catch (IllegalArgumentException e2) {
                pinLoggerImpl.mo6510b("unregisterDisplayListener " + e2, new Object[0]);
            }
        }
        m6990b(false);
        super.onDestroy();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v1, types: [android.hardware.display.DisplayManager$DisplayListener, com.samsung.android.app.smartcapture.pinscreen.observer.DisplayStateManager$register$1] */
    public final int onStartCommand(Intent intent, int i11, int i12) throws Exception {
        int i13;
        Display display;
        AbstractC6405j.m14278f(intent, "intent");
        int i14 = 0;
        this.f13799a.m6514d("onStartCommand", new Object[0]);
        Bundle extras = intent.getExtras();
        if (extras == null) {
            extras = new Bundle();
        }
        int i15 = 2;
        if (this.f13802d != null) {
            Bundle extras2 = intent.getExtras();
            int i16 = extras2 != null ? extras2.getInt("displayId", 0) : 0;
            if (this.f13805s == i16) {
                PinScreenController pinScreenController = this.f13802d;
                if (pinScreenController != null) {
                    pinScreenController.m6963c(extras);
                    return 2;
                }
                AbstractC6405j.m14283k("pinScreenController");
                throw null;
            }
            Context context = this.f13800b;
            if (context == null) {
                AbstractC6405j.m14283k("displayContext");
                throw null;
            }
            if (context.getDisplay().getDisplayId() != i16) {
                Object systemService = getSystemService("display");
                AbstractC6405j.m14276d(systemService, "null cannot be cast to non-null type android.hardware.display.DisplayManager");
                Display[] displays = ((DisplayManager) systemService).getDisplays();
                AbstractC6405j.m14277e(displays, "getDisplays(...)");
                int length = displays.length;
                while (true) {
                    if (i14 >= length) {
                        display = null;
                        break;
                    }
                    display = displays[i14];
                    if (display.getDisplayId() == i16) {
                        break;
                    }
                    i14++;
                }
                if (display != null) {
                    Toast.makeText(createDisplayContext(display), getContext().getResources().getString(R.string.remove_pinned_image_and_try_again), 1).show();
                    return 2;
                }
            }
            Context context2 = this.f13800b;
            if (context2 != null) {
                Toast.makeText(context2, getContext().getResources().getString(R.string.remove_pinned_image_and_try_again), 1).show();
                return 2;
            }
            AbstractC6405j.m14283k("displayContext");
            throw null;
        }
        Bundle extras3 = intent.getExtras();
        if (extras3 != null) {
            int i17 = extras3.getInt("displayId", 0);
            this.f13799a.mo6511c(AbstractC8471a.m17545f(i17, "setDisplayContext displayId: "), new Object[0]);
            Object systemService2 = getSystemService("display");
            AbstractC6405j.m14276d(systemService2, "null cannot be cast to non-null type android.hardware.display.DisplayManager");
            Display[] displays2 = ((DisplayManager) systemService2).getDisplays();
            this.f13804f = -1;
            AbstractC6405j.m14275c(displays2);
            int length2 = displays2.length;
            int i18 = 0;
            while (true) {
                if (i18 >= length2) {
                    i13 = i15;
                    break;
                }
                Display display2 = displays2[i18];
                i13 = i15;
                if (display2.getDisplayId() == i17 && (display2.getFlags() & SpenSettingSelectionInfo.FIND_TYPE_STROKE_BRUSH) != 0) {
                    this.f13804f = i17;
                    Context context3 = this.f13800b;
                    if (context3 == null) {
                        AbstractC6405j.m14283k("displayContext");
                        throw null;
                    }
                    Context contextCreateDisplayContext = context3.createDisplayContext(display2);
                    AbstractC6405j.m14277e(contextCreateDisplayContext, "createDisplayContext(...)");
                    this.f13800b = contextCreateDisplayContext;
                    Object systemService3 = contextCreateDisplayContext.getSystemService("window");
                    AbstractC6405j.m14276d(systemService3, "null cannot be cast to non-null type android.view.WindowManager");
                    WindowManager windowManager = (WindowManager) systemService3;
                    Context context4 = this.f13800b;
                    if (context4 == null) {
                        AbstractC6405j.m14283k("displayContext");
                        throw null;
                    }
                    ExternalScreenReflectionUtils.m6369e(this, "mContext", context4);
                    ExternalScreenReflectionUtils.m6369e(this, "mWindowAttributes", createLayoutParams());
                    Constructor constructorM6365a = ExternalScreenReflectionUtils.m6365a(Context.class);
                    AbstractC6405j.m14275c(constructorM6365a);
                    Context context5 = this.f13800b;
                    if (context5 == null) {
                        AbstractC6405j.m14283k("displayContext");
                        throw null;
                    }
                    try {
                        Object objNewInstance = constructorM6365a.newInstance(context5);
                        AbstractC6405j.m14276d(objNewInstance, "null cannot be cast to non-null type java.lang.Object");
                        ExternalScreenReflectionUtils.m6367c(objNewInstance, "setWindowManager", new Class[]{WindowManager.class, IBinder.class, String.class}, windowManager, null, null);
                        Class cls = Integer.TYPE;
                        AbstractC6405j.m14275c(cls);
                        ExternalScreenReflectionUtils.m6367c(objNewInstance, "requestFeature", new Class[]{cls}, 1);
                        ((Window) objNewInstance).setCallback(this);
                        ExternalScreenReflectionUtils.m6369e(this, "mWindow", objNewInstance);
                        ExternalScreenReflectionUtils.m6369e(this, "mWindowManager", windowManager);
                        this.f13799a.mo6511c(AbstractC8471a.m17545f(display2.getDisplayId(), "Pin window is initialized for external display id: "), new Object[0]);
                        break;
                    } catch (Exception e2) {
                        e2.printStackTrace();
                        throw e2;
                    }
                }
                i18++;
                i15 = i13;
            }
            this.f13805s = i17;
        } else {
            i13 = 2;
        }
        if (getWindow() == null) {
            this.f13799a.mo6510b("window is null", new Object[0]);
        }
        Window window = getWindow();
        if (window == null) {
            return i13;
        }
        window.requestFeature(1);
        window.setBackgroundDrawableResource(android.R.color.transparent);
        window.setStatusBarColor(0);
        View decorView = window.getDecorView();
        AbstractC6405j.m14277e(decorView, "getDecorView(...)");
        decorView.setOnApplyWindowInsetsListener(new View.OnApplyWindowInsetsListener() { // from class: com.samsung.android.app.smartcapture.pinscreen.pin.PinUiService$setOnApplyWindowInsetsListener$1
            @Override // android.view.View.OnApplyWindowInsetsListener
            public final WindowInsets onApplyWindowInsets(View v5, WindowInsets insets) {
                AbstractC6405j.m14278f(v5, "v");
                AbstractC6405j.m14278f(insets, "insets");
                return insets;
            }
        });
        Context context6 = this.f13800b;
        if (context6 == null) {
            AbstractC6405j.m14283k("displayContext");
            throw null;
        }
        int i19 = this.f13804f;
        PinScreenController pinScreenController2 = new PinScreenController(context6, window, i19, this.f13797H, this.f13798L);
        PinBroadcastReceiver pinBroadcastReceiver = pinScreenController2.f13596Q;
        Context context7 = pinBroadcastReceiver.f13791a;
        int iM6330o = DeviceUtils.m6330o(context7);
        pinBroadcastReceiver.f13796f = iM6330o;
        pinBroadcastReceiver.f13795e.mo6511c(AbstractC8471a.m17545f(iM6330o, "register focusedUserId: "), new Object[0]);
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.samsung.android.action.START_DOCK_OR_HOME");
        intentFilter.addAction("android.intent.action.CLOSE_SYSTEM_DIALOGS");
        intentFilter.addAction("com.samsung.knox.securefolder.INTENT_ACTION_CONTAINER_FINISH");
        intentFilter.addAction("com.samsung.sea.rm.DEMO_RESET_STARTED");
        intentFilter.addAction("com.samsung.android.action.ENTER_CONTENTS_TO_WINDOW");
        context7.registerReceiver(pinBroadcastReceiver, intentFilter, 4);
        FontChangeObserver fontChangeObserver = pinScreenController2.f13598X;
        Context context8 = fontChangeObserver.f13787a;
        int i21 = Settings.Global.getInt(context8.getContentResolver(), "flip_font_style", 0);
        fontChangeObserver.f13790d = i21;
        fontChangeObserver.f13789c.mo6511c(AbstractC8471a.m17545f(i21, "register settingsFontStyle: "), new Object[0]);
        context8.getContentResolver().registerContentObserver(Uri.parse("content://settings/global/flip_font_style"), false, fontChangeObserver);
        final DisplayStateManager displayStateManager = pinScreenController2.f13599Y;
        displayStateManager.f13783d.mo6511c(ScpmApiContract.Method.REGISTER, new Object[0]);
        Object systemService4 = displayStateManager.f13780a.getSystemService("display");
        AbstractC6405j.m14276d(systemService4, "null cannot be cast to non-null type android.hardware.display.DisplayManager");
        DisplayManager displayManager = (DisplayManager) systemService4;
        displayStateManager.f13784e = displayManager;
        ?? r11 = new DisplayManager.DisplayListener() { // from class: com.samsung.android.app.smartcapture.pinscreen.observer.DisplayStateManager$register$1
            @Override // android.hardware.display.DisplayManager.DisplayListener
            public final void onDisplayAdded(int i22) {
            }

            @Override // android.hardware.display.DisplayManager.DisplayListener
            public final void onDisplayChanged(int i22) {
                displayStateManager.f13783d.mo6511c(AbstractC8471a.m17545f(i22, "onDisplayChanged displayId: "), new Object[0]);
            }

            @Override // android.hardware.display.DisplayManager.DisplayListener
            public final void onDisplayRemoved(int i22) {
                DisplayStateManager displayStateManager2 = displayStateManager;
                displayStateManager2.f13783d.mo6511c(AbstractC8471a.m17545f(i22, "onDisplayRemoved displayId: "), new Object[0]);
                if (i22 == displayStateManager2.f13781b) {
                    displayStateManager2.f13783d.mo6511c("onDisplayRemoved external display is removed", new Object[0]);
                    displayStateManager2.f13782c.invoke();
                }
            }
        };
        displayStateManager.f13785f = r11;
        displayManager.registerDisplayListener(r11, null);
        UserSwitchUtils.m6714a(pinScreenController2.f13608s);
        pinScreenController2.f13597V1 = new HashMap(0);
        DisplayInfo.f13817g.getClass();
        if (DisplayInfo.f13820j == null) {
            DisplayInfo.f13820j = new DisplayInfo(context6, i19 != -1 ? context6.getDisplay() : null);
        }
        ReflectionViewContainer.m6594a().m6602h(window.getDecorView().getViewTreeObserver(), pinScreenController2.f13607h2.f13334c);
        this.f13802d = pinScreenController2;
        if (!pinScreenController2.m6963c(extras)) {
            this.f13797H.invoke();
            return i13;
        }
        m6990b(true);
        super.onStartCommand(intent, i11, i12);
        return i13;
    }
}
