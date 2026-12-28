package com.samsung.android.app.smartcapture.smartselect.preview;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.ServiceConnection;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.database.ContentObserver;
import android.graphics.Bitmap;
import android.graphics.Insets;
import android.graphics.Point;
import android.graphics.Rect;
import android.hardware.display.DisplayManager;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Bundle;
import android.os.Environment;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.provider.Settings;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.samsung.android.app.C2115b;
import com.samsung.android.app.sdk.deepsky.objectcapture.p056ui.ViewOnDragListenerC2158f;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.baseutil.analytics.SmartCaptureSamsungAnalyticsUtils;
import com.samsung.android.app.smartcapture.baseutil.content.SmartClipDataExtractor;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import com.samsung.android.app.smartcapture.baseutil.device.DexUtils;
import com.samsung.android.app.smartcapture.baseutil.feature.FeatureUtils;
import com.samsung.android.app.smartcapture.baseutil.feature.Rune;
import com.samsung.android.app.smartcapture.baseutil.file.FileUtils;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import com.samsung.android.app.smartcapture.baseutil.reflections.MultiWindowManagerReflection;
import com.samsung.android.app.smartcapture.baseutil.sep.SepWrapper;
import com.samsung.android.app.smartcapture.baseutil.setting.SmartCaptureConstants;
import com.samsung.android.app.smartcapture.baseutil.view.DragDropControlUtils;
import com.samsung.android.app.smartcapture.baseutil.view.NavigationBarUtils;
import com.samsung.android.app.smartcapture.baseutil.view.TaskBarUtils;
import com.samsung.android.app.smartcapture.baseutil.view.ViewHelper;
import com.samsung.android.app.smartcapture.smartselect.SmartClipMainService;
import com.samsung.android.app.smartcapture.smartselect.clip.ClipperRunner;
import com.samsung.android.app.smartcapture.smartselect.env.SmartSelectEnv;
import com.samsung.android.app.smartcapture.smartselect.util.SmartClipUtils;
import com.samsung.android.app.smartcapture.smartselect.util.SmartSelectToastManager;
import com.samsung.android.app.smartcapture.smartselect.view.CropView;
import com.samsung.android.app.smartcapture.solution.solutionadapter.vision.deepsky.utils.ObjectCaptureFeature;
import com.samsung.android.app.smartcapture.toolbar.view.ToolbarHelper;
import com.samsung.android.app.smartcapture.toolbar.view.objectdetection.ObjectCaptureHandler;
import com.samsung.android.content.smartclip.SemSmartClipDataRepository;
import com.samsung.android.media.vision.SemSegmentation;
import com.samsung.android.p064ia.support.C2740a;
import com.samsung.android.sesl.visualeffect.utils.DeviceSettingsUtil;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Objects;
import java.util.stream.Stream;
import p006a5.C0112b;
import p006a5.C0113c;
import p257k3.AbstractC6317a;
import p264kj.ViewOnApplyWindowInsetsListenerC6364b;
import p265kk.RunnableC6366b;

/* JADX INFO: loaded from: classes.dex */
public abstract class PreviewActivity extends Activity implements View.OnClickListener {

    /* JADX INFO: renamed from: b3 */
    public static PreviewActivity f15897b3;

    /* JADX INFO: renamed from: c3 */
    public static SmartSelectEnv f15898c3;

    /* JADX INFO: renamed from: d3 */
    public static MessageHandler f15899d3;

    /* JADX INFO: renamed from: C2 */
    public DisplayManager f15902C2;

    /* JADX INFO: renamed from: D2 */
    public DisplayManager.DisplayListener f15903D2;

    /* JADX INFO: renamed from: F2 */
    public boolean f15905F2;

    /* JADX INFO: renamed from: G2 */
    public boolean f15906G2;

    /* JADX INFO: renamed from: H */
    public String f15907H;

    /* JADX INFO: renamed from: L2 */
    public int f15913L2;

    /* JADX INFO: renamed from: M */
    public ProgressBar f15914M;

    /* JADX INFO: renamed from: M2 */
    public DragDropControlUtils f15915M2;

    /* JADX INFO: renamed from: N2 */
    public GestureDetector f15916N2;

    /* JADX INFO: renamed from: P2 */
    public SemSegmentation f15918P2;

    /* JADX INFO: renamed from: Q */
    public FrameLayout f15919Q;

    /* JADX INFO: renamed from: R2 */
    public ObjectCaptureHandler f15921R2;

    /* JADX INFO: renamed from: S2 */
    public FrameLayout f15922S2;

    /* JADX INFO: renamed from: V1 */
    public ImageView f15925V1;

    /* JADX INFO: renamed from: X */
    public View f15928X;

    /* JADX INFO: renamed from: X2 */
    public int f15929X2;

    /* JADX INFO: renamed from: Y */
    public TextView f15930Y;

    /* JADX INFO: renamed from: Z */
    public TextView f15932Z;

    /* JADX INFO: renamed from: a */
    public Context f15934a;

    /* JADX INFO: renamed from: a3 */
    public MultiWindowManagerReflection f15935a3;

    /* JADX INFO: renamed from: b */
    public ContentResolver f15936b;

    /* JADX INFO: renamed from: e */
    public SemSmartClipDataRepository f15939e;

    /* JADX INFO: renamed from: f */
    public SmartClipDataExtractor.WebData f15940f;

    /* JADX INFO: renamed from: h2 */
    public ImageView f15941h2;

    /* JADX INFO: renamed from: i2 */
    public ImageView f15942i2;

    /* JADX INFO: renamed from: j2 */
    public ImageView f15943j2;

    /* JADX INFO: renamed from: k2 */
    public View f15944k2;

    /* JADX INFO: renamed from: l2 */
    public LinearLayout f15945l2;

    /* JADX INFO: renamed from: m2 */
    public ImageView f15946m2;

    /* JADX INFO: renamed from: n2 */
    public ImageView f15947n2;

    /* JADX INFO: renamed from: o2 */
    public LinearLayout f15948o2;

    /* JADX INFO: renamed from: p2 */
    public ImageView f15949p2;

    /* JADX INFO: renamed from: q2 */
    public ImageView f15950q2;

    /* JADX INFO: renamed from: r2 */
    public ImageView f15951r2;

    /* JADX INFO: renamed from: s */
    public String f15952s;

    /* JADX INFO: renamed from: v2 */
    public Messenger f15956v2;

    /* JADX INFO: renamed from: w2 */
    public ServiceConnection f15957w2;

    /* JADX INFO: renamed from: x2 */
    public boolean f15958x2;

    /* JADX INFO: renamed from: c */
    public Rect f15937c = null;

    /* JADX INFO: renamed from: d */
    public Rect f15938d = new Rect();

    /* JADX INFO: renamed from: L */
    public ArrayList f15912L = null;

    /* JADX INFO: renamed from: s2 */
    public boolean f15953s2 = false;

    /* JADX INFO: renamed from: t2 */
    public boolean f15954t2 = false;

    /* JADX INFO: renamed from: u2 */
    public final Handler f15955u2 = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: y2 */
    public boolean f15959y2 = false;

    /* JADX INFO: renamed from: z2 */
    public boolean f15960z2 = false;

    /* JADX INFO: renamed from: A2 */
    public boolean f15900A2 = true;

    /* JADX INFO: renamed from: B2 */
    public int f15901B2 = -1;

    /* JADX INFO: renamed from: E2 */
    public boolean f15904E2 = false;

    /* JADX INFO: renamed from: H2 */
    public int f15908H2 = 0;

    /* JADX INFO: renamed from: I2 */
    public String f15909I2 = "303";

    /* JADX INFO: renamed from: J2 */
    public boolean f15910J2 = false;

    /* JADX INFO: renamed from: K2 */
    public boolean f15911K2 = false;

    /* JADX INFO: renamed from: O2 */
    public boolean f15917O2 = false;

    /* JADX INFO: renamed from: Q2 */
    public ArrayList f15920Q2 = new ArrayList();

    /* JADX INFO: renamed from: T2 */
    public final Handler f15923T2 = new Handler() { // from class: com.samsung.android.app.smartcapture.smartselect.preview.PreviewActivity.1
        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            super.handleMessage(message);
            removeMessages(0);
            PreviewActivity.this.f15959y2 = false;
        }
    };

    /* JADX INFO: renamed from: U2 */
    public final ViewOnDragListenerC2158f f15924U2 = new ViewOnDragListenerC2158f(4, this);

    /* JADX INFO: renamed from: V2 */
    public final ContentObserver f15926V2 = new ContentObserver(new Handler()) { // from class: com.samsung.android.app.smartcapture.smartselect.preview.PreviewActivity.2
        @Override // android.database.ContentObserver
        public final void onChange(boolean z9) {
            PreviewActivity previewActivity = PreviewActivity.this;
            int i11 = Settings.Global.getInt(previewActivity.f15936b, "flip_font_style", 0);
            if (i11 < 0 || i11 == previewActivity.f15908H2) {
                return;
            }
            ((SmartClipMainService) PreviewActivity.f15898c3).f15736w2.m7753b(true);
            ((SmartClipMainService) PreviewActivity.f15898c3).m7628u();
            previewActivity.m7691g(true);
        }
    };

    /* JADX INFO: renamed from: W2 */
    public final ContentObserver f15927W2 = new ContentObserver(new Handler()) { // from class: com.samsung.android.app.smartcapture.smartselect.preview.PreviewActivity.3
        @Override // android.database.ContentObserver
        public final void onChange(boolean z9) {
            ((SmartClipMainService) PreviewActivity.f15898c3).m7628u();
            PreviewActivity.this.m7691g(true);
        }
    };

    /* JADX INFO: renamed from: Y2 */
    public final BroadcastReceiver f15931Y2 = new BroadcastReceiver() { // from class: com.samsung.android.app.smartcapture.smartselect.preview.PreviewActivity.5
        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            String action = intent.getAction();
            String stringExtra = intent.getStringExtra("reason");
            Log.m6504d("PreviewActivity", "onReceive (System) : Action = " + action + ", Reason = " + stringExtra);
            boolean zEquals = "com.samsung.android.action.START_DOCK_OR_HOME".equals(action);
            PreviewActivity previewActivity = PreviewActivity.this;
            if (zEquals) {
                if (previewActivity.f15911K2) {
                    return;
                }
                Log.m6504d("PreviewActivity", "onReceive(): Home key pressed");
                previewActivity.f15911K2 = true;
                previewActivity.m7690e();
                return;
            }
            if ("android.intent.action.SCREEN_OFF".equals(action)) {
                if (!previewActivity.m7692j() || previewActivity.f15960z2) {
                    return;
                }
                previewActivity.m7690e();
                return;
            }
            if (!"android.intent.action.CLOSE_SYSTEM_DIALOGS".equals(action)) {
                if ("android.intent.action.USER_PRESENT".equals(action) && previewActivity.f15904E2 && previewActivity.f15901B2 == 1) {
                    Log.m6504d("PreviewActivity", "action user present (keyguard is gone)");
                    previewActivity.m7690e();
                    return;
                }
                return;
            }
            if ("recentapps".equals(stringExtra)) {
                Log.m6504d("PreviewActivity", "onReceive : setRecentMode true");
                if (((SmartClipMainService) PreviewActivity.f15898c3).m7620m()) {
                    return;
                }
                ((SmartClipMainService) PreviewActivity.f15898c3).m7631x(true);
                return;
            }
            if ("homekey".equals(stringExtra)) {
                if (previewActivity.f15904E2) {
                    Log.m6504d("PreviewActivity", "onReceive() : Fold state closed");
                    if (previewActivity.m7692j() && !previewActivity.f15960z2) {
                        previewActivity.m7690e();
                    }
                    previewActivity.f15904E2 = false;
                    return;
                }
                if (previewActivity.f15911K2) {
                    return;
                }
                Log.m6504d("PreviewActivity", "onReceive(): Home key pressed");
                previewActivity.f15911K2 = true;
                previewActivity.m7690e();
            }
        }
    };

    /* JADX INFO: renamed from: Z2 */
    public final BroadcastReceiver f15933Z2 = new BroadcastReceiver() { // from class: com.samsung.android.app.smartcapture.smartselect.preview.PreviewActivity.6
        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            String action = intent.getAction();
            Log.m6504d("PreviewActivity", "onReceive (Local) : Action = " + action);
            if ("com.sec.android.app.smartclipservice.EXECUTION_RESULT".equals(action)) {
                if (intent.getBooleanExtra("isPreventDisplayToast", false)) {
                    Log.m6501a("PreviewActivity", "Because of shared or save operation from Screen Writer, SmartSelect needn't display toast.");
                    PreviewActivity.m7688c();
                }
                ((SmartClipMainService) PreviewActivity.f15898c3).m7630w(false);
                ((SmartClipMainService) PreviewActivity.f15898c3).m7628u();
                PreviewActivity previewActivity = PreviewActivity.this;
                previewActivity.finish();
                previewActivity.overridePendingTransition(0, 0);
                Log.m6504d("PreviewActivity", "FA send BR, activity finish");
            }
        }
    };

    public class GestureListener extends GestureDetector.SimpleOnGestureListener {
        public GestureListener() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public final void onLongPress(MotionEvent motionEvent) {
            PreviewActivity previewActivity = PreviewActivity.this;
            if (previewActivity.f15900A2) {
                return;
            }
            Log.m6504d("PreviewActivity", "onLongPress Confirmed");
            previewActivity.mo7682x();
        }
    }

    public static class IncomingHandler extends Handler {

        /* JADX INFO: renamed from: a */
        public final WeakReference f15969a;

        public IncomingHandler(PreviewActivity previewActivity) {
            this.f15969a = new WeakReference(previewActivity);
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            PreviewActivity previewActivity = (PreviewActivity) this.f15969a.get();
            int i11 = message.what;
            if (i11 == 2) {
                Log.m6501a("PreviewActivity", "handleMessage(): MSG_NOTIFY_UI_VISIBLE");
                ((SmartClipMainService) PreviewActivity.f15898c3).m7628u();
                previewActivity.finish();
                previewActivity.overridePendingTransition(0, 0);
                removeCallbacksAndMessages(null);
                return;
            }
            if (i11 != 3) {
                Log.m6501a("PreviewActivity", "handleMessage(): " + message.what);
            } else {
                Log.m6501a("PreviewActivity", "handleMessage(): MSG_SEND_CURRENT_AND_MAX_NUMBER_OF_PINS, CurPin = " + message.arg1 + ", MaxPin = " + message.arg2);
                previewActivity.mo7674k(message.arg1, message.arg2);
            }
        }
    }

    public class MessageHandler extends Handler {
        public MessageHandler() {
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            int i11 = message.what;
            PreviewActivity previewActivity = PreviewActivity.this;
            if (i11 == 1) {
                previewActivity.finish();
                previewActivity.overridePendingTransition(0, 0);
                return;
            }
            if (i11 == 2) {
                removeMessages(2);
                previewActivity.m7695q(Boolean.FALSE);
            } else if (i11 != 3) {
                if (i11 != 4) {
                    return;
                }
                previewActivity.mo7671f();
            } else {
                String str = (String) message.obj;
                PreviewActivity previewActivity2 = PreviewActivity.f15897b3;
                previewActivity.mo7676n(new C2115b(6, previewActivity, str));
            }
        }
    }

    public interface PostExecutor {
        /* JADX INFO: renamed from: a */
        void mo5191a();
    }

    public class PrepareShareAndPostExecute extends AsyncTask<Void, Void, Void> {

        /* JADX INFO: renamed from: a */
        public final PostExecutor f15971a;

        /* JADX INFO: renamed from: b */
        public Bitmap f15972b;

        public PrepareShareAndPostExecute(PostExecutor postExecutor) {
            this.f15971a = postExecutor;
        }

        @Override // android.os.AsyncTask
        public final Void doInBackground(Void[] voidArr) {
            Bitmap bitmap = this.f15972b;
            PreviewActivity previewActivity = PreviewActivity.this;
            if (bitmap == null) {
                previewActivity.mo7677o();
                return null;
            }
            previewActivity.mo7694p(bitmap);
            return null;
        }

        @Override // android.os.AsyncTask
        public final void onCancelled() {
            PreviewActivity.this.m7699z();
            super.onCancelled();
        }

        @Override // android.os.AsyncTask
        public final void onPostExecute(Void r5) {
            this.f15971a.mo5191a();
            super.onPostExecute(r5);
        }

        @Override // android.os.AsyncTask
        public final void onPreExecute() {
            PreviewActivity.this.f15914M.setVisibility(0);
            super.onPreExecute();
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m7688c() {
        Log.m6501a("PreviewActivity", "Disable closing toast from other function");
        SmartSelectToastManager smartSelectToastManager = ((SmartClipMainService) f15898c3).f15736w2;
        if (smartSelectToastManager != null) {
            smartSelectToastManager.m7752a();
        }
    }

    /* JADX INFO: renamed from: A */
    public void mo7665A(WindowInsets windowInsets) {
        int i11;
        int i12;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f15919Q.getLayoutParams();
        Insets insetsIgnoringVisibility = windowInsets.getInsetsIgnoringVisibility(WindowInsets.Type.displayCutout());
        Rect rect = new Rect(insetsIgnoringVisibility.left, insetsIgnoringVisibility.top, insetsIgnoringVisibility.right, insetsIgnoringVisibility.bottom);
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) findViewById(R.id.preview_container).getLayoutParams();
        if (windowInsets.getDisplayCutout() != null) {
            i11 = rect.left;
            i12 = rect.right;
        } else {
            i11 = 0;
            i12 = 0;
        }
        if (isInMultiWindowMode()) {
            layoutParams2.leftMargin = rect.left;
            layoutParams2.rightMargin = rect.right;
            layoutParams.leftMargin = i11;
            layoutParams.rightMargin = i12;
            return;
        }
        layoutParams2.leftMargin = 0;
        layoutParams2.rightMargin = 0;
        Rect rect2 = new Rect(rect);
        this.f15938d = rect2;
        if (rect2.left != 0) {
            this.f15929X2 = 0;
        } else if (rect2.top != 0) {
            this.f15929X2 = 1;
        } else if (rect2.right != 0) {
            this.f15929X2 = 2;
        } else if (rect2.bottom != 0) {
            this.f15929X2 = 3;
        } else {
            this.f15929X2 = -1;
        }
        int iM6735a = NavigationBarUtils.m6735a(this.f15934a);
        if (NavigationBarUtils.m6738d(this.f15934a)) {
            int i13 = DeviceUtils.m6284I(this.f15934a, WindowInsets.Type.navigationBars(), false).bottom;
            if (i13 > 0) {
                iM6735a = i13;
            }
            if (getResources().getConfiguration().orientation == 1) {
                iM6735a = this.f15934a.getResources().getDimensionPixelSize(R.dimen.gesture_navigation_bar_bottom_margin);
            }
            if (TaskBarUtils.m6753d(this.f15934a)) {
                this.f15938d.bottom = Math.max(i13, TaskBarUtils.m6750a(this.f15934a));
            } else {
                this.f15938d.bottom = iM6735a;
            }
        } else if (NavigationBarUtils.m6737c(this.f15934a) || !TaskBarUtils.m6752c(this.f15934a)) {
            int iM6736b = NavigationBarUtils.m6736b(this.f15934a);
            if (iM6736b == 0) {
                this.f15938d.bottom = iM6735a;
            } else if (iM6736b == 1) {
                this.f15938d.left = iM6735a;
            } else if (iM6736b == 2) {
                this.f15938d.right = iM6735a;
            }
        } else {
            this.f15938d.bottom = TaskBarUtils.m6750a(this.f15934a);
        }
        if (DeviceUtils.m6287L(this.f15934a)) {
            int iM6340t = DeviceUtils.m6340t(this.f15934a);
            if (DeviceUtils.m6294S(this.f15934a)) {
                this.f15938d.right = iM6340t;
            } else {
                this.f15938d.left = iM6340t;
            }
        }
        Rect rect3 = this.f15938d;
        layoutParams.leftMargin = rect3.left;
        layoutParams.rightMargin = rect3.right;
        layoutParams.bottomMargin = rect3.bottom;
        this.f15919Q.setLayoutParams(layoutParams);
    }

    /* JADX INFO: renamed from: a */
    public final void m7689a() {
        Intent intent = new Intent();
        intent.setClassName(this.f15934a.getPackageName(), "com.samsung.android.app.smartcapture.pinscreen.pin.PinUiService");
        ServiceConnection serviceConnection = new ServiceConnection() { // from class: com.samsung.android.app.smartcapture.smartselect.preview.PreviewActivity.7
            @Override // android.content.ServiceConnection
            public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
                Log.m6504d("PreviewActivity", "onPinServiceConnected");
                Messenger messenger = new Messenger(iBinder);
                PreviewActivity previewActivity = PreviewActivity.this;
                previewActivity.f15956v2 = messenger;
                Message messageObtain = Message.obtain();
                messageObtain.what = 1;
                messageObtain.replyTo = new Messenger(new IncomingHandler(previewActivity));
                try {
                    previewActivity.f15956v2.send(messageObtain);
                } catch (RemoteException e2) {
                    Log.m6502b("PreviewActivity", e2.toString());
                }
                previewActivity.f15958x2 = true;
            }

            @Override // android.content.ServiceConnection
            public final void onServiceDisconnected(ComponentName componentName) {
                PreviewActivity previewActivity = PreviewActivity.this;
                previewActivity.f15958x2 = false;
                previewActivity.f15956v2 = null;
                Log.m6504d("PreviewActivity", "onPinServiceDisconnected");
            }
        };
        this.f15957w2 = serviceConnection;
        Context context = this.f15934a;
        int iM6330o = DeviceUtils.m6330o(context);
        Log.m6501a("PreviewActivity", "focusedUserId : " + iM6330o);
        SepWrapper.Context.m6647a(context, intent, serviceConnection, SepWrapper.UserHandle.m6673b(iM6330o));
    }

    /* JADX INFO: renamed from: b */
    public abstract void mo7669b();

    /* JADX INFO: renamed from: d */
    public abstract void mo7670d();

    /* JADX INFO: renamed from: e */
    public final void m7690e() {
        ((SmartClipMainService) f15898c3).m7631x(false);
        ((SmartClipMainService) f15898c3).f15736w2.m7753b(true);
        ((SmartClipMainService) f15898c3).m7628u();
        m7691g(true);
    }

    /* JADX INFO: renamed from: f */
    public abstract void mo7671f();

    /* JADX INFO: renamed from: g */
    public final void m7691g(boolean z9) {
        this.f15955u2.postDelayed(new RunnableC6366b(this, 1), z9 ? 330 : 0);
    }

    /* JADX INFO: renamed from: h */
    public abstract float mo7672h();

    /* JADX INFO: renamed from: i */
    public abstract float mo7673i();

    /* JADX INFO: renamed from: j */
    public final boolean m7692j() {
        if (this.f15959y2) {
            return false;
        }
        this.f15959y2 = true;
        this.f15923T2.sendEmptyMessageDelayed(0, 500L);
        return true;
    }

    /* JADX INFO: renamed from: k */
    public abstract void mo7674k(int i11, int i12);

    /* JADX INFO: renamed from: l */
    public final boolean m7693l() {
        this.f15935a3 = new MultiWindowManagerReflection();
        SmartSelectToastManager smartSelectToastManager = ((SmartClipMainService) f15898c3).f15736w2;
        if (smartSelectToastManager != null) {
            smartSelectToastManager.m7752a();
        }
        return mo7675m();
    }

    /* JADX INFO: renamed from: m */
    public abstract boolean mo7675m();

    /* JADX INFO: renamed from: n */
    public abstract void mo7676n(C2115b c2115b);

    /* JADX INFO: renamed from: o */
    public abstract void mo7677o();

    @Override // android.app.Activity
    public final void onActivityResult(int i11, int i12, Intent intent) {
        if ((i11 == 1 || i11 == 2) && i12 == -1) {
            Log.m6501a("PreviewActivity", "Screenshot Editor (called by SmartSelect) was terminated!");
            ((SmartClipMainService) f15898c3).m7630w(false);
        }
        super.onActivityResult(i11, i12, intent);
    }

    public void onClick(View view) {
        int id2 = view.getId();
        if (id2 == R.id.tool_button_drawing || id2 == R.id.capture_ai_edit_button) {
            Log.m6504d("PreviewActivity", "onClick : drawing");
            String str = this.f15909I2;
            if ("303".equals(str)) {
                SmartCaptureSamsungAnalyticsUtils.m6195a(str, "3035");
            } else if ("307".equals(str)) {
                SmartCaptureSamsungAnalyticsUtils.m6195a(str, "3071");
            }
            mo7670d();
            this.f15960z2 = true;
            mo7679s(null);
            return;
        }
        if (id2 == R.id.tool_button_share || id2 == R.id.capture_ai_share_button) {
            Log.m6504d("PreviewActivity", "onClick : share");
            String str2 = this.f15909I2;
            if ("307".equals(str2)) {
                SmartCaptureSamsungAnalyticsUtils.m6195a(str2, "3074");
            }
            mo7681v();
            mo7679s(null);
            return;
        }
        if (id2 == R.id.tool_button_save || id2 == R.id.capture_ai_save_button) {
            Log.m6504d("PreviewActivity", "onClick : save");
            View viewFindViewById = findViewById(R.id.progress_dialog);
            if (viewFindViewById != null) {
                viewFindViewById.setVisibility(0);
            }
            String str3 = this.f15909I2;
            if ("303".equals(str3)) {
                SmartCaptureSamsungAnalyticsUtils.m6195a(str3, "3038");
            } else if ("307".equals(str3)) {
                SmartCaptureSamsungAnalyticsUtils.m6195a(str3, "3075");
            }
            m7695q(Boolean.FALSE);
            mo7679s(null);
        }
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        Point pointM6350y = DeviceUtils.m6350y(this.f15934a);
        View viewFindViewById = findViewById(R.id.smart_select_bottom_menu_container);
        int iM8322a = ToolbarHelper.m8322a(this.f15934a, pointM6350y);
        viewFindViewById.getLayoutParams().width = iM8322a;
        findViewById(R.id.smart_select_auto_shape_toolbar).getLayoutParams().width = iM8322a;
        super.onConfigurationChanged(configuration);
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        Log.m6504d("PreviewActivity", "onCreate()");
        super.onCreate(bundle);
        this.f15934a = getApplicationContext();
        SmartSelectEnv smartSelectEnv = f15898c3;
        int i11 = 0;
        int i12 = smartSelectEnv != null ? ((SmartClipMainService) smartSelectEnv).f15726n2 : 0;
        this.f15913L2 = i12;
        if (i12 > 0) {
            Log.m6504d("PreviewActivity", "DisplayId: " + this.f15913L2);
            Context contextM6352a = DexUtils.m6352a(this.f15934a, this.f15913L2);
            if (contextM6352a != null) {
                this.f15934a = contextM6352a;
            }
        }
        this.f15936b = getContentResolver();
        setContentView(R.layout.smart_select_preview_layout);
        if (f15898c3 == null) {
            Log.m6504d("PreviewActivity", "onCreate() mSmartSelectEnv is null!! finish preview activity");
            finish();
            return;
        }
        Log.m6501a("PreviewActivity", "init()");
        Bundle extras = getIntent().getExtras();
        if (extras == null) {
            Log.m6501a("PreviewActivity", "init() bundle is null. finish");
            finish();
        } else {
            Rect rect = (Rect) extras.getParcelable("cropRect");
            if (rect != null) {
                this.f15937c = rect;
            }
            this.f15900A2 = extras.getBoolean("isFullScreenActivity");
            SemSmartClipDataRepository parcelable = extras.getParcelable("repository");
            this.f15939e = parcelable;
            if (parcelable == null) {
                Log.m6504d("PreviewActivity", "Repository is null!");
            }
            SmartClipDataExtractor.WebData webData = (SmartClipDataExtractor.WebData) extras.getParcelable("webData");
            this.f15940f = webData;
            if (webData == null) {
                Log.m6504d("PreviewActivity", "WebData is null!");
            }
            this.f15952s = null;
            String string = extras.getString("savedFilePath");
            if (string == null) {
                Log.m6504d("PreviewActivity", "savedFilePath is null, ignore");
            } else if (FileUtils.m6415q(new File(getFilesDir(), Environment.DIRECTORY_PICTURES), string) || FileUtils.m6415q(new File(getCacheDir(), Environment.DIRECTORY_PICTURES), string)) {
                Stream stream = SmartCaptureConstants.f13409a.stream();
                String name = new File(string).getName();
                Objects.requireNonNull(name);
                if (stream.noneMatch(new C2740a(8, name))) {
                    Log.m6502b("PreviewActivity", "savedFilePath has unintended prefix, ignore");
                } else {
                    this.f15952s = string;
                    ArrayList parcelableArrayList = extras.getParcelableArrayList("cropPointList");
                    this.f15912L = parcelableArrayList;
                    if (parcelableArrayList != null) {
                        Log.m6504d("PreviewActivity", "mCropPointList.size() : " + this.f15912L.size());
                    }
                    ArrayList arrayList = this.f15912L;
                    if (arrayList == null || !arrayList.isEmpty()) {
                        ArrayList arrayList2 = this.f15912L;
                        if (arrayList2 == null || !arrayList2.contains(null)) {
                            Rect rect2 = this.f15937c;
                            if (rect2 == null || rect2.isEmpty()) {
                                Log.m6502b("PreviewActivity", "Crop rect was null or empty, ignore");
                            } else {
                                if (((SmartClipMainService) f15898c3).f15716c != SmartClipUtils.SelectMode.AGIF_MODE) {
                                    this.f15907H = this.f15952s.replace(Rune.f13062g0 ? "AISelect" : "SmartSelect", "FullScreenshot");
                                }
                                String str = this.f15907H;
                                if (str != null && !this.f15952s.equals(str)) {
                                    new Thread(new RunnableC6366b(this, i11)).start();
                                }
                                this.f15953s2 = extras.getBoolean("isSupportAutoSelect", false);
                                this.f15954t2 = extras.getBoolean("mIsClearCropViewWhenBackPressed", false);
                                Point pointM6350y = (Point) extras.getParcelable("targetWindowSize");
                                if (pointM6350y == null) {
                                    pointM6350y = DeviceUtils.m6350y(this.f15934a);
                                }
                                View viewFindViewById = findViewById(R.id.smart_select_bottom_menu_container);
                                int iM8322a = ToolbarHelper.m8322a(this.f15934a, pointM6350y);
                                viewFindViewById.getLayoutParams().width = iM8322a;
                                findViewById(R.id.smart_select_auto_shape_toolbar).getLayoutParams().width = iM8322a;
                                this.f15944k2 = findViewById(R.id.smart_select_bottom_menu);
                                Resources resources = this.f15934a.getResources();
                                ViewHelper.m6761h(this.f15944k2, resources.getDimensionPixelSize(R.dimen.stand_alone_capture_shape_radius), resources.getColor(R.color.capture_standalone_background, null), ((SmartClipMainService) f15898c3).f15735v2);
                                this.f15945l2 = (LinearLayout) this.f15944k2.findViewById(R.id.smart_select_preview_auto_shape_layout);
                                ImageView imageView = (ImageView) this.f15944k2.findViewById(R.id.smart_select_preview_auto_shape_button);
                                this.f15946m2 = imageView;
                                imageView.setOnClickListener(this);
                                this.f15946m2.setTooltipText(getString(R.string.toolbar_menu_auto_select));
                                View viewFindViewById2 = findViewById(R.id.smart_select_auto_shape_toolbar);
                                this.f15928X = viewFindViewById2;
                                ViewHelper.m6761h(viewFindViewById2, resources.getDimensionPixelSize(R.dimen.stand_alone_capture_shape_radius), resources.getColor(R.color.capture_standalone_background, null), ((SmartClipMainService) f15898c3).f15735v2);
                                FrameLayout frameLayout = (FrameLayout) findViewById(R.id.preview_toolbar_container);
                                this.f15919Q = frameLayout;
                                frameLayout.setOnApplyWindowInsetsListener(new ViewOnApplyWindowInsetsListenerC6364b(1 == true ? 1 : 0, this));
                                TextView textView = (TextView) this.f15928X.findViewById(R.id.autoSelectBackBtn);
                                this.f15930Y = textView;
                                if (this.f15954t2) {
                                    textView.setOnClickListener(this);
                                }
                                SepWrapper.TextView.m6669a(this.f15930Y, resources.getColor(R.color.highlight_button_text_color, null));
                                TextView textView2 = (TextView) this.f15928X.findViewById(R.id.autoSelectDoneBtn);
                                this.f15932Z = textView2;
                                textView2.setOnClickListener(this);
                                float f11 = Settings.System.getFloat(this.f15934a.getContentResolver(), "font_scale", 1.0f);
                                float dimensionPixelSize = this.f15934a.getResources().getDimensionPixelSize(R.dimen.smart_select_text_size);
                                float f12 = (dimensionPixelSize / f11) * 1.1f;
                                if (f11 > 1.1f) {
                                    this.f15930Y.setTextSize(0, f12);
                                    this.f15932Z.setTextSize(0, f12);
                                } else {
                                    this.f15930Y.setTextSize(0, dimensionPixelSize);
                                    this.f15932Z.setTextSize(0, dimensionPixelSize);
                                }
                                SepWrapper.TextView.m6669a(this.f15932Z, resources.getColor(R.color.highlight_button_text_color, null));
                                ImageView imageView2 = (ImageView) this.f15928X.findViewById(R.id.smart_select_auto_shape_add_selected_shape);
                                this.f15925V1 = imageView2;
                                imageView2.setTooltipText(getString(R.string.add_btn));
                                this.f15925V1.setOnClickListener(this);
                                ImageView imageView3 = (ImageView) this.f15928X.findViewById(R.id.smart_select_auto_shape_remove_selected_shape);
                                this.f15941h2 = imageView3;
                                imageView3.setTooltipText(getString(R.string.remove_btn));
                                this.f15941h2.setOnClickListener(this);
                                ImageView imageView4 = (ImageView) this.f15928X.findViewById(R.id.smart_select_auto_shape_undo_selected_shape);
                                this.f15942i2 = imageView4;
                                imageView4.setTooltipText(getString(R.string.undo_btn));
                                this.f15942i2.setOnClickListener(this);
                                ImageView imageView5 = (ImageView) this.f15928X.findViewById(R.id.smart_select_auto_shape_redo_selected_shape);
                                this.f15943j2 = imageView5;
                                imageView5.setTooltipText(getString(R.string.redo_btn));
                                this.f15943j2.setOnClickListener(this);
                                ImageView imageView6 = (ImageView) this.f15944k2.findViewById(R.id.tool_button_drawing);
                                this.f15947n2 = imageView6;
                                imageView6.setTooltipText(getString(R.string.drawing));
                                this.f15947n2.setOnClickListener(this);
                                this.f15948o2 = (LinearLayout) this.f15944k2.findViewById(R.id.bottom_menu_extract_text_layout);
                                ImageView imageView7 = (ImageView) this.f15944k2.findViewById(R.id.tool_button_extract_text);
                                this.f15949p2 = imageView7;
                                imageView7.setTooltipText(getString(R.string.toolbar_menu_extract_text));
                                this.f15949p2.setOnClickListener(this);
                                if (FeatureUtils.m6381e(this.f15934a)) {
                                    this.f15948o2.setVisibility(8);
                                }
                                ImageView imageView8 = (ImageView) this.f15944k2.findViewById(R.id.tool_button_share);
                                this.f15950q2 = imageView8;
                                imageView8.setTooltipText(getString(R.string.share));
                                this.f15950q2.setOnClickListener(this);
                                ImageView imageView9 = (ImageView) this.f15944k2.findViewById(R.id.tool_button_save);
                                this.f15951r2 = imageView9;
                                imageView9.setTooltipText(getString(R.string.preview_save));
                                this.f15951r2.setOnClickListener(this);
                                this.f15914M = (ProgressBar) findViewById(R.id.loading_image);
                                IntentFilter intentFilter = new IntentFilter();
                                intentFilter.addAction("android.intent.action.SCREEN_OFF");
                                intentFilter.addAction("android.intent.action.CLOSE_SYSTEM_DIALOGS");
                                intentFilter.addAction("com.samsung.android.action.START_DOCK_OR_HOME");
                                if (DeviceUtils.m6341t0()) {
                                    intentFilter.addAction("android.intent.action.USER_PRESENT");
                                }
                                registerReceiver(this.f15931Y2, intentFilter, 4);
                                C0113c c0113cM332a = C0113c.m332a(this);
                                BroadcastReceiver broadcastReceiver = this.f15933Z2;
                                IntentFilter intentFilter2 = new IntentFilter("com.sec.android.app.smartclipservice.EXECUTION_RESULT");
                                synchronized (c0113cM332a.f299b) {
                                    try {
                                        C0112b c0112b = new C0112b(intentFilter2, broadcastReceiver);
                                        ArrayList arrayList3 = (ArrayList) c0113cM332a.f299b.get(broadcastReceiver);
                                        if (arrayList3 == null) {
                                            arrayList3 = new ArrayList(1);
                                            c0113cM332a.f299b.put(broadcastReceiver, arrayList3);
                                        }
                                        arrayList3.add(c0112b);
                                        for (int i13 = 0; i13 < intentFilter2.countActions(); i13++) {
                                            String action = intentFilter2.getAction(i13);
                                            ArrayList arrayList4 = (ArrayList) c0113cM332a.f300c.get(action);
                                            if (arrayList4 == null) {
                                                arrayList4 = new ArrayList(1);
                                                c0113cM332a.f300c.put(action, arrayList4);
                                            }
                                            arrayList4.add(c0112b);
                                        }
                                    } catch (Throwable th2) {
                                        throw th2;
                                    }
                                }
                                this.f15934a.sendBroadcast(new Intent("com.android.server.smartclip.GAC_SELECTED"));
                                this.f15934a.sendBroadcast(new Intent("com.samsung.android.bixby.intent.action.CLOSE_BIXBY_VOICE"));
                                if (DexUtils.m6361j(this.f15934a)) {
                                    Log.m6504d("PreviewActivity", "Preview Activity should not support minimize pop up case when device is in dex mode");
                                } else {
                                    this.f15934a.sendBroadcast(new Intent("com.samsung.android.multiwindow.MINIMIZE_ALL"));
                                }
                                this.f15934a.sendBroadcast(new Intent("android.intent.action.CLOSE_SYSTEM_DIALOGS"));
                                this.f15936b.registerContentObserver(Uri.parse("content://settings/global/flip_font_style"), false, this.f15926V2);
                                this.f15936b.registerContentObserver(Uri.parse("content://settings/secure/sem_perfomance_mode"), false, this.f15927W2);
                                this.f15908H2 = Settings.Global.getInt(this.f15936b, "flip_font_style", 0);
                                this.f15906G2 = Settings.System.getInt(this.f15936b, DeviceSettingsUtil.REDUCE_ANIMATION, 0) == 0;
                                if (DeviceUtils.m6341t0() || DeviceUtils.m6343u0()) {
                                    this.f15901B2 = DeviceUtils.m6334q(this.f15934a);
                                    this.f15905F2 = DeviceUtils.m6287L(this.f15934a);
                                    DisplayManager displayManager = (DisplayManager) this.f15934a.getSystemService("display");
                                    this.f15902C2 = displayManager;
                                    DisplayManager.DisplayListener displayListener = new DisplayManager.DisplayListener() { // from class: com.samsung.android.app.smartcapture.smartselect.preview.PreviewActivity.4
                                        @Override // android.hardware.display.DisplayManager.DisplayListener
                                        public final void onDisplayAdded(int i14) {
                                        }

                                        @Override // android.hardware.display.DisplayManager.DisplayListener
                                        public final void onDisplayChanged(int i14) {
                                            boolean zM6341t0 = DeviceUtils.m6341t0();
                                            PreviewActivity previewActivity = PreviewActivity.this;
                                            if (zM6341t0) {
                                                int iM6334q = DeviceUtils.m6334q(previewActivity.f15934a);
                                                Log.m6504d("PreviewActivity", AbstractC6317a.m14167k("onDisplayChanged: displayId = ", ", lidState = ", " (1:Close, 0:Open)", i14, iM6334q));
                                                int i15 = previewActivity.f15901B2;
                                                if (i15 != -1 && i15 != iM6334q) {
                                                    previewActivity.f15901B2 = iM6334q;
                                                    previewActivity.f15904E2 = true;
                                                }
                                            }
                                            if (previewActivity.f15905F2 != DeviceUtils.m6287L(previewActivity.f15934a)) {
                                                previewActivity.f15905F2 = DeviceUtils.m6287L(previewActivity.f15934a);
                                                Configuration configuration = previewActivity.f15934a.getResources().getConfiguration();
                                                if (configuration.orientation == 2) {
                                                    previewActivity.onConfigurationChanged(configuration);
                                                }
                                            }
                                        }

                                        @Override // android.hardware.display.DisplayManager.DisplayListener
                                        public final void onDisplayRemoved(int i14) {
                                        }
                                    };
                                    this.f15903D2 = displayListener;
                                    displayManager.registerDisplayListener(displayListener, null);
                                }
                                this.f15916N2 = new GestureDetector(this.f15934a, new GestureListener());
                                this.f15922S2 = (FrameLayout) findViewById(R.id.objectCaptureLayout);
                                FrameLayout frameLayout2 = (FrameLayout) findViewById(R.id.objectCaptureResultLayout);
                                this.f15921R2 = new ObjectCaptureHandler(this.f15934a, this.f15922S2, frameLayout2, (ImageView) findViewById(R.id.loading_icon));
                                if (ObjectCaptureFeature.m8288a(this.f15934a)) {
                                    this.f15922S2.setVisibility(0);
                                    this.f15921R2.m8330h(this, frameLayout2);
                                    this.f15921R2.m8325a(this);
                                }
                                this.f15921R2.f17751n.f17771a = new RunnableC6366b(this, 2);
                            }
                        } else {
                            Log.m6502b("PreviewActivity", "unintended crop list item, ignore");
                        }
                    } else {
                        Log.m6504d("PreviewActivity", "crop list is empty, ignore");
                    }
                    Log.m6507g("PreviewActivity", "Crop list failed, ignore");
                    finish();
                }
            } else {
                Log.m6502b("PreviewActivity", "savedFilePath is unintended dirs, ignore");
            }
            Log.m6507g("PreviewActivity", "File verification failed, ignore");
            finish();
        }
        f15897b3 = this;
        f15899d3 = new MessageHandler();
        ((SmartClipMainService) f15898c3).f15707L.add(new Messenger(f15899d3));
        getWindow().addFlags(512);
    }

    @Override // android.app.Activity
    public void onDestroy() {
        DisplayManager displayManager;
        Log.m6504d("PreviewActivity", "onDestroy() called, isFinishedByBackOrEscapeButton = " + this.f15910J2 + " , isFinishing = " + isFinishing());
        BroadcastReceiver broadcastReceiver = this.f15931Y2;
        if (broadcastReceiver != null) {
            try {
                unregisterReceiver(broadcastReceiver);
            } catch (IllegalArgumentException e2) {
                Log.m6502b("PreviewActivity", e2.toString());
            }
        }
        BroadcastReceiver broadcastReceiver2 = this.f15933Z2;
        if (broadcastReceiver2 != null) {
            try {
                C0113c.m332a(this).m333b(broadcastReceiver2);
            } catch (IllegalArgumentException e11) {
                Log.m6502b("PreviewActivity", e11.toString());
            }
        }
        if ((DeviceUtils.m6341t0() || DeviceUtils.m6343u0()) && (displayManager = this.f15902C2) != null) {
            try {
                displayManager.unregisterDisplayListener(this.f15903D2);
            } catch (IllegalArgumentException e12) {
                Log.m6502b("PreviewActivity", e12.toString());
            }
        }
        ContentObserver contentObserver = this.f15926V2;
        if (contentObserver != null) {
            this.f15936b.unregisterContentObserver(contentObserver);
            this.f15936b.unregisterContentObserver(this.f15927W2);
        }
        if (this.f15958x2) {
            this.f15934a.unbindService(this.f15957w2);
            this.f15958x2 = false;
        }
        mo7669b();
        if (f15898c3 != null && !this.f15910J2 && isFinishing()) {
            Log.m6501a("PreviewActivity", "SmartSelect is destroyed without back key pressed. So, request service to stop");
            ((SmartClipMainService) f15898c3).m7628u();
        }
        super.onDestroy();
    }

    @Override // android.app.Activity
    public void onMultiWindowModeChanged(boolean z9, Configuration configuration) {
        super.onMultiWindowModeChanged(z9, configuration);
        this.f15900A2 = !z9;
    }

    @Override // android.app.Activity
    public void onPause() {
        ClipperRunner clipperRunner;
        Log.m6504d("PreviewActivity", "onPause()");
        SmartSelectEnv smartSelectEnv = f15898c3;
        if (smartSelectEnv != null && (clipperRunner = ((SmartClipMainService) smartSelectEnv).f15712Y) != null) {
            CropView cropView = clipperRunner.f15754f;
            if (cropView.f16146c == null) {
                Log.m6504d("CropView", "SmartSelect's Magnifier didn't set, ignore!");
            } else {
                Log.m6504d("CropView", "Stop SmartSelect's Magnifier");
                cropView.f16146c.mo6528i();
            }
        }
        super.onPause();
    }

    @Override // android.app.Activity
    public final void onRestoreInstanceState(Bundle bundle) {
        super.onRestoreInstanceState(bundle);
        this.f15904E2 = bundle.getBoolean("isFoldStateChange");
    }

    @Override // android.app.Activity
    public void onResume() {
        Log.m6504d("PreviewActivity", "onResume()");
        this.f15960z2 = false;
        mo7679s(this);
        overridePendingTransition(0, 0);
        SmartSelectEnv smartSelectEnv = f15898c3;
        if (smartSelectEnv != null) {
            ((SmartClipMainService) smartSelectEnv).m7631x(false);
        }
        super.onResume();
    }

    @Override // android.app.Activity
    public final void onSaveInstanceState(Bundle bundle) {
        bundle.putBoolean("isFoldStateChange", this.f15904E2);
        super.onSaveInstanceState(bundle);
    }

    @Override // android.app.Activity
    public final void onStop() {
        Log.m6504d("PreviewActivity", "onStop()");
        super.onStop();
    }

    /* JADX INFO: renamed from: p */
    public void mo7694p(Bitmap bitmap) {
    }

    /* JADX INFO: renamed from: q */
    public final void m7695q(Boolean bool) {
        SmartSelectToastManager smartSelectToastManager = ((SmartClipMainService) f15898c3).f15736w2;
        if (smartSelectToastManager != null) {
            smartSelectToastManager.m7752a();
        }
        mo7678r(bool);
    }

    /* JADX INFO: renamed from: r */
    public abstract void mo7678r(Boolean bool);

    /* JADX INFO: renamed from: s */
    public void mo7679s(PreviewActivity previewActivity) {
        this.f15951r2.setOnClickListener(previewActivity);
        this.f15950q2.setOnClickListener(previewActivity);
        this.f15947n2.setOnClickListener(previewActivity);
    }

    /* JADX INFO: renamed from: t */
    public abstract void mo7680t();

    /* JADX INFO: renamed from: u */
    public final void m7696u(String str) {
        Log.m6504d("PreviewActivity", "setSharedComponent()");
        String str2 = this.f15909I2;
        if ("303".equals(str2)) {
            SmartCaptureSamsungAnalyticsUtils.m6196b(str2, "3036", str);
        } else if ("307".equals(str2)) {
            SmartCaptureSamsungAnalyticsUtils.m6196b(str2, "3074", str);
        }
    }

    /* JADX INFO: renamed from: v */
    public abstract void mo7681v();

    /* JADX INFO: renamed from: w */
    public void mo7697w(Bitmap bitmap) {
    }

    /* JADX INFO: renamed from: x */
    public abstract void mo7682x();

    /* JADX INFO: renamed from: y */
    public final void m7698y(String str, float f11, boolean z9) {
        Bundle bundle = new Bundle();
        Intent intent = new Intent();
        bundle.putParcelable("cropRect", this.f15937c);
        bundle.putParcelable("repository", this.f15939e);
        bundle.putInt("displayId", this.f15934a.getDisplay().getDisplayId());
        intent.putExtra("savedFilePath", str);
        boolean z11 = true;
        intent.putExtra("fromPreview", true);
        intent.putExtra("topApplication", FileUtils.m6417s(this.f15952s));
        intent.putExtra("resizeScaleRate", f11);
        intent.putExtra("isGif", z9);
        intent.putExtra("webData", this.f15940f);
        if (!new MultiWindowManagerReflection().m6590t() && !MultiWindowManagerReflection.m6580s()) {
            z11 = false;
        }
        intent.putExtra("isMultiWindow", z11);
        intent.putExtra("startX", mo7672h());
        intent.putExtra("startY", mo7673i());
        intent.putExtras(bundle);
        intent.setClassName(this.f15934a.getPackageName(), "com.samsung.android.app.smartcapture.pinscreen.pin.PinUiService");
        Context context = this.f15934a;
        int iM6330o = DeviceUtils.m6330o(context);
        Log.m6501a("PreviewActivity", "focusedUserId : " + iM6330o);
        SepWrapper.Context.m6648b(context, intent, SepWrapper.UserHandle.m6673b(iM6330o));
    }

    /* JADX INFO: renamed from: z */
    public final void m7699z() {
        this.f15914M.setVisibility(8);
    }
}
