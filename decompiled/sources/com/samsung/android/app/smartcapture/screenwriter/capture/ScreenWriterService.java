package com.samsung.android.app.smartcapture.screenwriter.capture;

import af.C0254l;
import af.DialogInterfaceOnDismissListenerC0250h;
import android.app.ActivityManager;
import android.app.AlertDialog;
import android.app.Service;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.media.SoundPool;
import android.os.Binder;
import android.os.Environment;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.os.Process;
import android.os.StatFs;
import android.view.ContextThemeWrapper;
import android.view.Display;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.Toast;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.baseutil.content.SmartClipDataExtractor;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import com.samsung.android.app.smartcapture.baseutil.feature.Rune;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import com.samsung.android.app.smartcapture.baseutil.notification.FlashAnnotateNotification;
import com.samsung.android.app.smartcapture.baseutil.reflections.ReflectionUtils;
import com.samsung.android.app.smartcapture.baseutil.sep.SemSystemPropertiesWrapper;
import com.samsung.android.app.smartcapture.baseutil.sep.SepWrapper;
import com.samsung.android.app.smartcapture.baseutil.setting.ScreenshotCaptureSound;
import com.samsung.android.app.smartcapture.baseutil.view.TaskBarUtils;
import com.samsung.android.app.smartcapture.screenwriter.utils.ScreenWriterUtils;
import com.samsung.android.motionphoto.utils.p066ex.Constants;
import java.io.File;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.util.HashMap;
import p033bk.RunnableC1137a;
import p033bk.RunnableC1138b;
import p232j3.C6030g;

/* JADX INFO: loaded from: classes.dex */
public class ScreenWriterService extends Service {

    /* JADX INFO: renamed from: b */
    public GlobalScreenshot f15434b;

    /* JADX INFO: renamed from: c */
    public ServiceHandler f15435c;

    /* JADX INFO: renamed from: e */
    public int f15437e;

    /* JADX INFO: renamed from: a */
    public final Binder f15433a = new Binder();

    /* JADX INFO: renamed from: d */
    public boolean f15436d = false;

    public class ServiceHandler extends Handler {

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int f15438b = 0;

        public ServiceHandler() {
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            Rect rect;
            SmartClipDataExtractor.WebData webDataM6260b;
            if (message.what == 1) {
                ScreenWriterService screenWriterService = ScreenWriterService.this;
                GlobalScreenshot globalScreenshot = screenWriterService.f15434b;
                if (globalScreenshot == null) {
                    Log.m6502b("ScreenWriterService", "handleMessage : screenshot is null");
                    ScreenWriterService.m7515a(screenWriterService);
                    return;
                }
                RunnableC2532a runnableC2532a = new RunnableC2532a(this, globalScreenshot);
                Context context = globalScreenshot.f15395b;
                Context context2 = globalScreenshot.f15394a;
                if (globalScreenshot.f15417x != null || globalScreenshot.f15418y) {
                    Log.m6502b("GlobalScreenshot", "takeScreenshot() ignored : request is already in progress or finished");
                    return;
                }
                globalScreenshot.f15417x = runnableC2532a;
                globalScreenshot.f15403j = false;
                globalScreenshot.f15404k = false;
                globalScreenshot.f15405l = null;
                if (DeviceUtils.m6329n0(context2, "isScreenCaptureEnabled")) {
                    Log.m6504d("GlobalScreenshot", "MDM: Screen Capture Disabled");
                    globalScreenshot.m7512c(true);
                    return;
                }
                File externalStorageDirectory = Environment.getExternalStorageDirectory();
                if (externalStorageDirectory != null) {
                    try {
                        StatFs statFs = new StatFs(externalStorageDirectory.getPath());
                        long availableBlocksLong = statFs.getAvailableBlocksLong() * statFs.getBlockSizeLong();
                        String strM6632a = SemSystemPropertiesWrapper.m6632a("vold.decrypt");
                        if (!"trigger_restart_min_framework".equals(strM6632a) && !"1".equals(strM6632a)) {
                            if (availableBlocksLong < 2097152) {
                                Log.m6502b("GlobalScreenshot", "Memory full state.");
                                RunnableC1138b runnableC1138b = new RunnableC1138b(globalScreenshot, 0);
                                AlertDialog.Builder builder = new AlertDialog.Builder(context2, R.style.DialogAlertTheme);
                                builder.setTitle(R.string.memory_full_dialog_title);
                                builder.setMessage(R.string.memory_full_dialog_msg);
                                builder.setPositiveButton(android.R.string.ok, (DialogInterface.OnClickListener) null);
                                builder.setOnDismissListener(new DialogInterfaceOnDismissListenerC0250h(4, runnableC1138b));
                                AlertDialog alertDialogCreate = builder.create();
                                alertDialogCreate.setCanceledOnTouchOutside(true);
                                alertDialogCreate.getWindow().setType(DeviceUtils.m6286K("SEM_TYPE_SCROLL_CAPTURE"));
                                alertDialogCreate.show();
                                Log.m6504d("GlobalScreenshot", "CapacityState : CAPACITY_ERROR_MEMORY_FULL, so finish application.");
                                return;
                            }
                            View viewInflate = ((LayoutInflater) context2.getSystemService("layout_inflater")).inflate(R.layout.flash_annotate_global_screenshot, (ViewGroup) null);
                            globalScreenshot.f15399f = viewInflate;
                            viewInflate.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: com.samsung.android.app.smartcapture.screenwriter.capture.GlobalScreenshot.1
                                public ViewOnAttachStateChangeListenerC25281() {
                                }

                                @Override // android.view.View.OnAttachStateChangeListener
                                public final void onViewAttachedToWindow(View view) {
                                    Log.m6504d("GlobalScreenshot", "onViewAttachedToWindow");
                                    GlobalScreenshot.this.f15400g = true;
                                }

                                @Override // android.view.View.OnAttachStateChangeListener
                                public final void onViewDetachedFromWindow(View view) {
                                    Log.m6504d("GlobalScreenshot", "onViewDetachedFromWindow");
                                    GlobalScreenshot.this.f15400g = false;
                                }
                            });
                            Rect rectM6336r = DeviceUtils.m6336r(context);
                            Display display = context.getDisplay();
                            globalScreenshot.f15409p = display.getRotation();
                            Log.m6504d("GlobalScreenshot", "displayBounds width : " + rectM6336r.width() + " displayBounds height : " + rectM6336r.height() + " rotation : " + globalScreenshot.f15409p);
                            int iWidth = rectM6336r.width();
                            int iHeight = rectM6336r.height();
                            boolean zM6299X = DeviceUtils.m6299X(context2);
                            StringBuilder sb2 = new StringBuilder("excludeSystemUIRect : ");
                            sb2.append(zM6299X);
                            Log.m6504d("GlobalScreenshot", sb2.toString());
                            if (zM6299X) {
                                int i11 = globalScreenshot.f15412s ? globalScreenshot.f15410q : 0;
                                int i12 = (globalScreenshot.f15413t || TaskBarUtils.m6753d(context)) ? globalScreenshot.f15411r : 0;
                                int i13 = globalScreenshot.f15414u;
                                if (i13 != 0) {
                                    if (i13 != 1) {
                                        if (i13 != 2) {
                                            iHeight = 0;
                                            iWidth = 0;
                                            i11 = 0;
                                            i12 = 0;
                                        } else {
                                            iWidth -= i12;
                                        }
                                    }
                                    rect = new Rect(i12, i11, iWidth, iHeight);
                                } else {
                                    iHeight -= i12;
                                }
                                i12 = 0;
                                rect = new Rect(i12, i11, iWidth, iHeight);
                            } else {
                                rect = new Rect(0, 0, iWidth, iHeight);
                            }
                            Log.m6501a("GlobalScreenshot", "ScreenShot fullScreen");
                            Bitmap bitmapM7513d = globalScreenshot.m7513d(rect, (TaskBarUtils.m6753d(context2) || !DeviceUtils.m6297V(context2)) ? DeviceUtils.m6286K("TYPE_SECURE_SYSTEM_OVERLAY") : 2401, display.getDisplayId());
                            globalScreenshot.f15398e = bitmapM7513d;
                            if (bitmapM7513d == null) {
                                globalScreenshot.f15398e = globalScreenshot.m7513d(rect, 1, display.getDisplayId());
                            }
                            Bitmap bitmap = globalScreenshot.f15398e;
                            if (bitmap == null) {
                                globalScreenshot.m7512c(true);
                                Toast.makeText(new ContextThemeWrapper(context2, android.R.style.Theme.DeviceDefault.Light), context2.getResources().getString(R.string.unable_to_capture_screen), 0).show();
                                return;
                            }
                            globalScreenshot.f15398e = bitmap.copy(Bitmap.Config.ARGB_8888, true);
                            String strM6282G = DeviceUtils.m6282G(context2);
                            globalScreenshot.f15407n = strM6282G;
                            globalScreenshot.f15406m = DeviceUtils.m6281F(context2, strM6282G);
                            String str = globalScreenshot.f15407n;
                            if (str != null) {
                                int i14 = 0;
                                while (true) {
                                    if (i14 >= 3) {
                                        webDataM6260b = null;
                                        break;
                                    } else {
                                        if (SmartClipDataExtractor.f12925a[i14].equals(str)) {
                                            webDataM6260b = SmartClipDataExtractor.m6260b(context, DeviceUtils.m6348x(context), globalScreenshot.f15400g ? globalScreenshot.f15399f.getWindowToken() : null);
                                            break;
                                        }
                                        i14++;
                                    }
                                }
                            } else {
                                webDataM6260b = null;
                                break;
                            }
                            globalScreenshot.f15408o = webDataM6260b;
                            if (DeviceUtils.m6323k0(context2)) {
                                float[] fArrM6338s = DeviceUtils.m6338s(context2);
                                int width = (int) (globalScreenshot.f15398e.getWidth() * fArrM6338s[2]);
                                int height = (int) (globalScreenshot.f15398e.getHeight() * fArrM6338s[2]);
                                Log.m6504d("GlobalScreenshot", "takeScreenshot() OneHand mode - cropWidth=" + width + ", cropHeight=" + height);
                                globalScreenshot.f15398e = Bitmap.createBitmap(globalScreenshot.f15398e, (int) fArrM6338s[0], (int) fArrM6338s[1], width, height);
                            }
                            globalScreenshot.f15398e.setHasAlpha(false);
                            globalScreenshot.f15398e.prepareToDraw();
                            float width2 = globalScreenshot.f15398e.getWidth();
                            float height2 = globalScreenshot.f15398e.getHeight();
                            WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(-1, -1, ScreenWriterUtils.m7586a(), Constants.XMP_RESERVED_SIZE, -3);
                            if (DeviceUtils.m6293R(context2)) {
                                android.util.Log.i("GlobalScreenshot", "createLayoutParams() :: displayCutOut feature is enabled");
                                try {
                                    Field field = layoutParams.getClass().getField("layoutInDisplayCutoutMode");
                                    field.setAccessible(true);
                                    field.setInt(layoutParams, 1);
                                } catch (Exception e2) {
                                    android.util.Log.e("GlobalScreenshot", "Exception occurred while accessing layoutInDisplayCutoutMode, " + e2);
                                }
                            }
                            try {
                                ReflectionUtils.m6593b(layoutParams, null, "setFitInsetsTypes", 0);
                            } catch (ClassNotFoundException | IllegalAccessException | NoSuchMethodException | InvocationTargetException e11) {
                                Log.m6502b("GlobalScreenshot", e11.getMessage());
                            }
                            layoutParams.setTitle("ScreenshotAnimation");
                            globalScreenshot.f15399f.requestFocus();
                            if (!globalScreenshot.f15399f.isAttachedToWindow()) {
                                globalScreenshot.f15396c.addView(globalScreenshot.f15399f, layoutParams);
                            }
                            RunnableC1138b runnableC1138b2 = new RunnableC1138b(globalScreenshot, 1);
                            globalScreenshot.f15416w = runnableC1138b2;
                            globalScreenshot.f15415v.postDelayed(runnableC1138b2, 10000L);
                            View view = globalScreenshot.f15399f;
                            view.post(new RunnableC2532a(globalScreenshot, view, width2, height2));
                            C0254l c0254l = new C0254l(6, globalScreenshot);
                            SaveImageInBackgroundData saveImageInBackgroundData = new SaveImageInBackgroundData();
                            saveImageInBackgroundData.f15426a = context2;
                            saveImageInBackgroundData.f15427b = globalScreenshot.f15398e;
                            saveImageInBackgroundData.f15428c = c0254l;
                            saveImageInBackgroundData.f15431f = globalScreenshot.f15406m;
                            new SaveImageInBackgroundTask(context2).execute(saveImageInBackgroundData);
                            return;
                        }
                        Log.m6502b("GlobalScreenshot", "RamBootMode is enable.");
                    } catch (IllegalArgumentException unused) {
                        Log.m6502b("GlobalScreenshot", "IllegalArgumentException occurred when create StatFs.");
                    }
                } else {
                    Log.m6502b("GlobalScreenshot", "External storage is not available.");
                }
                Log.m6504d("GlobalScreenshot", "CapacityState : CAPACITY_ERROR_UNKNOWN, so finish application.");
                globalScreenshot.m7512c(true);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m7515a(ScreenWriterService screenWriterService) {
        Log.m6501a("ScreenWriterService", "shutdown() lastStartId = " + screenWriterService.f15437e);
        screenWriterService.stopForeground(1);
        screenWriterService.f15436d = false;
        screenWriterService.f15434b = null;
        if (screenWriterService.stopSelfResult(screenWriterService.f15437e)) {
            return;
        }
        Log.m6504d("ScreenWriterService", "shutdown : a newer start is pending, keep running");
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public final void onDestroy() {
        SoundPool soundPool;
        Log.m6501a("ScreenWriterService", "onDestroy()");
        ServiceHandler serviceHandler = this.f15435c;
        if (serviceHandler != null) {
            serviceHandler.removeCallbacksAndMessages(null);
        }
        GlobalScreenshot globalScreenshot = this.f15434b;
        if (globalScreenshot != null) {
            if (!globalScreenshot.f15418y) {
                Log.m6504d("GlobalScreenshot", "cancel()");
                String str = globalScreenshot.f15405l;
                if (str != null) {
                    new Thread(new RunnableC1137a(str)).start();
                }
                globalScreenshot.f15405l = null;
                globalScreenshot.m7512c(false);
            }
            ScreenshotCaptureSound screenshotCaptureSound = globalScreenshot.f15397d;
            if (screenshotCaptureSound != null && (soundPool = screenshotCaptureSound.f13406a) != null) {
                soundPool.release();
                screenshotCaptureSound.f13406a = null;
            }
            this.f15434b = null;
        }
        this.f15436d = false;
        ActivityManager activityManager = (ActivityManager) getApplicationContext().getSystemService("activity");
        HashMap map = DeviceUtils.f12964a;
        SepWrapper.ActivityManager.m6638b(activityManager, this.f15433a, Process.myPid(), false);
        super.onDestroy();
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i11, int i12) {
        Log.m6501a("ScreenWriterService", "onStartCommand() startId = " + i12);
        this.f15437e = i12;
        if (intent != null) {
            ActivityManager activityManager = (ActivityManager) getApplicationContext().getSystemService("activity");
            HashMap map = DeviceUtils.f12964a;
            SepWrapper.ActivityManager.m6638b(activityManager, this.f15433a, Process.myPid(), true);
            Context context = new FlashAnnotateNotification(getApplicationContext()).f13278a;
            C6030g c6030g = new C6030g(context, "samsung_capture");
            c6030g.f26959h = -2;
            c6030g.f26965n = "navigation";
            c6030g.f26969r.icon = R.drawable.stat_sys_capture;
            c6030g.f26956e = C6030g.m13846b(context.getString(R.string.screenshot_notification_title));
            c6030g.f26957f = C6030g.m13846b(context.getString(R.string.screenshot_notification_title));
            c6030g.f26964m = true;
            c6030g.f26962k = "samsung_capture_group_key";
            c6030g.f26970s = true;
            startForeground(5755, c6030g.m13847a());
            if ("com.sec.spen.flashannotate.FLASH_ANNOTATE_ANIMATION_SERVICE".equals(intent.getAction())) {
                if (this.f15436d) {
                    Log.m6507g("ScreenWriterService", "onStartCommand : capture is already in progress, ignore duplicate start");
                    return 2;
                }
                this.f15436d = true;
                this.f15434b = new GlobalScreenshot(getBaseContext());
                if (this.f15435c == null) {
                    this.f15435c = new ServiceHandler();
                }
                boolean z9 = Rune.f13085s;
                Log.m6501a("ScreenWriterService", "onStartCommand : isSupport3DSurfaceTransition is " + z9);
                this.f15435c.sendEmptyMessageDelayed(1, z9 ? 0L : 200L);
            }
        }
        return 2;
    }
}
