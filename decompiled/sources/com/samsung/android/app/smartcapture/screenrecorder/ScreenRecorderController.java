package com.samsung.android.app.smartcapture.screenrecorder;

import af.DialogInterfaceOnShowListenerC0249g;
import ai.ViewOnClickListenerC0262e;
import android.animation.ValueAnimator;
import android.app.ActivityManager;
import android.app.AppOpsManager;
import android.app.Notification;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.SemTaskChangeCallback;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.database.ContentObserver;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.DrawableContainer;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.hardware.display.DisplayManager;
import android.hardware.input.InputManager;
import android.media.AudioDeviceInfo;
import android.media.AudioManager;
import android.media.AudioRecord;
import android.os.CountDownTimer;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.Process;
import android.os.SystemClock;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.PointerIcon;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.PathInterpolator;
import android.view.animation.ScaleAnimation;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RadioButton;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.widget.SwitchCompat;
import androidx.core.widget.C0332s;
import com.samsung.android.app.SemDualAppManager;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.baseutil.analytics.SmartCaptureSamsungAnalyticsUtils;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import com.samsung.android.app.smartcapture.baseutil.device.DexUtils;
import com.samsung.android.app.smartcapture.baseutil.device.ExternalEventDetector;
import com.samsung.android.app.smartcapture.baseutil.device.TentStateManager;
import com.samsung.android.app.smartcapture.baseutil.feature.Rune;
import com.samsung.android.app.smartcapture.baseutil.image.ImageUtils;
import com.samsung.android.app.smartcapture.baseutil.notification.ScreenRecorderNotification;
import com.samsung.android.app.smartcapture.baseutil.reflections.MultiWindowManagerReflection;
import com.samsung.android.app.smartcapture.baseutil.reflections.ReflectionUtils;
import com.samsung.android.app.smartcapture.baseutil.sep.SemSystemPropertiesWrapper;
import com.samsung.android.app.smartcapture.baseutil.sep.SepWrapper;
import com.samsung.android.app.smartcapture.baseutil.systemservices.SystemInputManager;
import com.samsung.android.app.smartcapture.baseutil.systemservices.SystemNotificationManager;
import com.samsung.android.app.smartcapture.baseutil.user.UserSwitchObserver;
import com.samsung.android.app.smartcapture.baseutil.view.CaptureUtils;
import com.samsung.android.app.smartcapture.screenrecorder.ScreenRecorderController;
import com.samsung.android.app.smartcapture.screenrecorder.partial.PartialAspectRatioTextController;
import com.samsung.android.app.smartcapture.screenrecorder.partial.PartialRecordingController;
import com.samsung.android.app.smartcapture.screenrecorder.partial.PartialResizableCropView;
import com.samsung.android.app.smartcapture.screenrecorder.permission.PermissionManager;
import com.samsung.android.app.smartcapture.screenrecorder.profile.CameraAvailabilityMonitor;
import com.samsung.android.app.smartcapture.screenrecorder.profile.CameraStateListener;
import com.samsung.android.app.smartcapture.screenrecorder.profile.permission.CameraPermissionRequestActivity;
import com.samsung.android.app.smartcapture.screenrecorder.profile.view.camera.FloatingCameraView;
import com.samsung.android.app.smartcapture.screenrecorder.recorder.RecordingAudioManager;
import com.samsung.android.app.smartcapture.screenrecorder.recorder.ScreenRecorder;
import com.samsung.android.app.smartcapture.screenrecorder.recorder.ScreenRecorderContext;
import com.samsung.android.app.smartcapture.screenrecorder.recorder.ScreenRecorderListener;
import com.samsung.android.app.smartcapture.screenrecorder.recorder.core.BaseAudioRecorder;
import com.samsung.android.app.smartcapture.screenrecorder.recorder.core.MP4Recorder;
import com.samsung.android.app.smartcapture.screenrecorder.util.AudioUtil;
import com.samsung.android.app.smartcapture.screenrecorder.util.Booster;
import com.samsung.android.app.smartcapture.screenrecorder.util.ContextUtil;
import com.samsung.android.app.smartcapture.screenrecorder.util.FileSystemUtil;
import com.samsung.android.app.smartcapture.screenrecorder.util.Log;
import com.samsung.android.app.smartcapture.screenrecorder.util.SamsungAnalyticsUtil;
import com.samsung.android.app.smartcapture.screenrecorder.util.ScreenRecorderSharePreference;
import com.samsung.android.app.smartcapture.screenrecorder.util.ScreenRecorderUtils;
import com.samsung.android.app.smartcapture.screenrecorder.view.AnnotationView;
import com.samsung.android.app.smartcapture.screenrecorder.view.AnnotationViewListener;
import com.samsung.android.app.smartcapture.screenrecorder.view.CountdownView;
import com.samsung.android.app.smartcapture.screenrecorder.view.EnhancedRadioButton;
import com.samsung.android.app.smartcapture.screenrecorder.view.FloatingButtonView;
import com.samsung.android.app.smartcapture.screenrecorder.view.FloatingButtonViewListener;
import com.samsung.android.app.smartcapture.screenrecorder.view.RecordedAreaBoundary;
import com.samsung.android.app.smartcapture.toolbar.view.screenrecorder.OutLineTextView;
import com.samsung.android.lib.episode.EternalContract;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.sdk.cover.ScoverState;
import com.samsung.android.sesl.token.SeslTokenTypography;
import com.samsung.android.view.animation.SineIn90;
import java.lang.reflect.InvocationTargetException;
import java.util.HashMap;
import java.util.Timer;
import java.util.TimerTask;
import kotlin.jvm.internal.AbstractC6405j;
import p005a4.C0099k;
import p228j.C5936f;
import p228j.DialogInterfaceC5952n;
import p232j3.C6030g;
import p257k3.AbstractC6317a;
import p261kb.RunnableC6343c;
import p288lj.DialogInterfaceOnCancelListenerC6745f;
import p288lj.DialogInterfaceOnClickListenerC6740a;
import p288lj.RunnableC6743d;
import p436s.C9358a;
import p474u9.AbstractC10177l0;

/* JADX INFO: loaded from: classes.dex */
public class ScreenRecorderController implements FloatingButtonViewListener, AnnotationViewListener, CameraStateListener, UserSwitchObserver.UserSwitchObserverCallback {

    /* JADX INFO: renamed from: u3 */
    public static int f13883u3;

    /* JADX INFO: renamed from: A2 */
    public DisplayManager f13884A2;

    /* JADX INFO: renamed from: B2 */
    public DialogInterfaceC5952n f13885B2;

    /* JADX INFO: renamed from: C2 */
    public DialogInterfaceC5952n f13886C2;

    /* JADX INFO: renamed from: D2 */
    public int f13887D2;

    /* JADX INFO: renamed from: E2 */
    public int f13888E2;

    /* JADX INFO: renamed from: F2 */
    public int f13889F2;

    /* JADX INFO: renamed from: G2 */
    public int f13890G2;

    /* JADX INFO: renamed from: H */
    public PartialRecordingController f13891H;

    /* JADX INFO: renamed from: H2 */
    public boolean f13892H2;

    /* JADX INFO: renamed from: J2 */
    public boolean f13894J2;

    /* JADX INFO: renamed from: L2 */
    public boolean f13897L2;

    /* JADX INFO: renamed from: M */
    public FloatingCameraView f13898M;

    /* JADX INFO: renamed from: N2 */
    public HandlerThread f13900N2;

    /* JADX INFO: renamed from: O2 */
    public Handler f13901O2;

    /* JADX INFO: renamed from: P2 */
    public int f13902P2;

    /* JADX INFO: renamed from: Q2 */
    public boolean f13904Q2;

    /* JADX INFO: renamed from: R2 */
    public boolean f13905R2;

    /* JADX INFO: renamed from: S2 */
    public boolean f13906S2;

    /* JADX INFO: renamed from: V2 */
    public ExternalEventDetector f13910V2;

    /* JADX INFO: renamed from: W2 */
    public C9358a f13911W2;

    /* JADX INFO: renamed from: X2 */
    public SystemInputManager f13913X2;

    /* JADX INFO: renamed from: Y2 */
    public PointerIcon f13915Y2;

    /* JADX INFO: renamed from: Z2 */
    public PointerIcon f13917Z2;

    /* JADX INFO: renamed from: a */
    public ContextThemeWrapper f13918a;

    /* JADX INFO: renamed from: a3 */
    public Bitmap f13919a3;

    /* JADX INFO: renamed from: b */
    public final ScreenRecorderService f13920b;

    /* JADX INFO: renamed from: b3 */
    public boolean f13921b3;

    /* JADX INFO: renamed from: c */
    public String f13922c;

    /* JADX INFO: renamed from: d */
    public AnnotationView f13924d;

    /* JADX INFO: renamed from: e */
    public CountdownView f13926e;

    /* JADX INFO: renamed from: f */
    public FloatingButtonView f13928f;

    /* JADX INFO: renamed from: j2 */
    public CameraAvailabilityMonitor f13935j2;

    /* JADX INFO: renamed from: k2 */
    public ScreenRecorderSharePreference f13937k2;

    /* JADX INFO: renamed from: l2 */
    public RecordingAudioManager f13939l2;

    /* JADX INFO: renamed from: m2 */
    public ScreenRecorder f13941m2;

    /* JADX INFO: renamed from: n3 */
    public BroadcastReceiver f13944n3;

    /* JADX INFO: renamed from: o2 */
    public Handler f13945o2;

    /* JADX INFO: renamed from: o3 */
    public BroadcastReceiver f13946o3;

    /* JADX INFO: renamed from: p2 */
    public int f13947p2;

    /* JADX INFO: renamed from: q2 */
    public int f13949q2;

    /* JADX INFO: renamed from: r2 */
    public int f13951r2;

    /* JADX INFO: renamed from: s */
    public RecordedAreaBoundary f13953s;

    /* JADX INFO: renamed from: s2 */
    public Timer f13954s2;

    /* JADX INFO: renamed from: w2 */
    public C6030g f13960w2;

    /* JADX INFO: renamed from: x2 */
    public Notification f13961x2;

    /* JADX INFO: renamed from: L */
    public int f13896L = 0;

    /* JADX INFO: renamed from: Q */
    public boolean f13903Q = false;

    /* JADX INFO: renamed from: X */
    public boolean f13912X = false;

    /* JADX INFO: renamed from: Y */
    public boolean f13914Y = false;

    /* JADX INFO: renamed from: Z */
    public boolean f13916Z = false;

    /* JADX INFO: renamed from: V1 */
    public boolean f13909V1 = false;

    /* JADX INFO: renamed from: h2 */
    public boolean f13931h2 = false;

    /* JADX INFO: renamed from: i2 */
    public boolean f13933i2 = false;

    /* JADX INFO: renamed from: n2 */
    public long f13943n2 = 0;

    /* JADX INFO: renamed from: t2 */
    public TimerTask f13956t2 = null;

    /* JADX INFO: renamed from: u2 */
    public CountDownTimer f13958u2 = null;

    /* JADX INFO: renamed from: v2 */
    public Booster f13959v2 = null;

    /* JADX INFO: renamed from: y2 */
    public SystemNotificationManager f13962y2 = null;

    /* JADX INFO: renamed from: z2 */
    public int f13963z2 = -1;

    /* JADX INFO: renamed from: I2 */
    public boolean f13893I2 = false;

    /* JADX INFO: renamed from: K2 */
    public int f13895K2 = 1;

    /* JADX INFO: renamed from: M2 */
    public boolean f13899M2 = false;

    /* JADX INFO: renamed from: T2 */
    public boolean f13907T2 = false;

    /* JADX INFO: renamed from: U2 */
    public final RecorderStatusManager f13908U2 = RecorderStatusManager.f13877f;

    /* JADX INFO: renamed from: c3 */
    public boolean f13923c3 = false;

    /* JADX INFO: renamed from: d3 */
    public int f13925d3 = -1;

    /* JADX INFO: renamed from: e3 */
    public final InputManager.SemOnPointerIconChangedListener f13927e3 = new InputManager.SemOnPointerIconChangedListener() { // from class: com.samsung.android.app.smartcapture.screenrecorder.ScreenRecorderController.1
        public final void onPointerIconChanged(int i11, Bitmap bitmap, float f11, float f12) {
            PointerIcon pointerIconM6661a = SepWrapper.PointerIcon.m6661a();
            PointerIcon pointerIcon = ScreenRecorderController.this.f13917Z2;
            if (pointerIcon == null || pointerIcon.equals(pointerIconM6661a)) {
                return;
            }
            ScreenRecorderController screenRecorderController = ScreenRecorderController.this;
            screenRecorderController.f13915Y2 = pointerIconM6661a;
            screenRecorderController.m7027p(false);
            ScreenRecorderController.this.f13928f.m7259w(false);
            ScreenRecorderController.this.f13912X = false;
        }
    };

    /* JADX INFO: renamed from: f3 */
    public final ExternalEventDetector.EventListener f13929f3 = new ExternalEventDetector.EventListener() { // from class: com.samsung.android.app.smartcapture.screenrecorder.ScreenRecorderController.2
        @Override // com.samsung.android.app.smartcapture.baseutil.device.ExternalEventDetector.EventListener
        /* JADX INFO: renamed from: e */
        public final void mo5608e(int i11) {
            Log.m7175a("ScreenRecorderController", "mExternalEventListener, onCallStateChanged : call state is " + i11);
            ScreenRecorderController screenRecorderController = ScreenRecorderController.this;
            if (i11 == 0) {
                screenRecorderController.m7025n(false);
            } else if (i11 == 2) {
                screenRecorderController.m7025n(true);
            }
            if (ScreenRecorderUtils.m7206l() && i11 == 1 && screenRecorderController.m7020i()) {
                screenRecorderController.f13886C2.dismiss();
                screenRecorderController.f13920b.stopSelf();
            }
        }

        @Override // com.samsung.android.app.smartcapture.baseutil.device.ExternalEventDetector.EventListener
        /* JADX INFO: renamed from: j */
        public final void mo5610j(boolean z9) {
            Log.m7178d("ScreenRecorderController", "onOneHandOperationRunningStateChanged : curState = " + z9);
            if (ScreenRecorderUtils.m7203i()) {
                ScreenRecorderController.this.m7013B(RecordingStopReason.ONE_HAND_MODE_SWITCHED);
            }
        }

        @Override // com.samsung.android.app.smartcapture.baseutil.device.ExternalEventDetector.EventListener
        public final void onCoverStateChanged(ScoverState scoverState) {
            if (!scoverState.getSwitchState()) {
                Log.m7178d("ScreenRecorderController", "mExternalEventListener, onCoverStateChanged : stop recording");
                ScreenRecorderController.this.m7013B(RecordingStopReason.SVIEW_COVER_CLOSED);
            }
        }
    };

    /* JADX INFO: renamed from: g3 */
    public final SemTaskChangeCallback f13930g3 = new SemTaskChangeCallback() { // from class: com.samsung.android.app.smartcapture.screenrecorder.ScreenRecorderController.3

        /* JADX INFO: renamed from: a */
        public final MultiWindowManagerReflection f13981a = new MultiWindowManagerReflection();

        public final void onActivityRequestedOrientationChanged(int i11, int i12) {
        }

        public final void onTaskCreated(int i11, ComponentName componentName) {
            if (componentName == null || !"com.android.wm.shell.controlpanel.activity.FlexPanelActivity".equals(componentName.getClassName()) || ScreenRecorderController.this.f13928f == null || !Rune.f13083r) {
                return;
            }
            Log.m7178d("ScreenRecorderController", "flex panel expanded");
            ScreenRecorderController screenRecorderController = ScreenRecorderController.this;
            screenRecorderController.f13928f.f14558k3 = FloatingButtonView.FlexPanelState.EXPANDED;
            ScreenRecorderController.m7011c(screenRecorderController, true);
        }

        public final void onTaskDisplayChanged(int i11, int i12) {
        }

        public final void onTaskMovedToBack(ActivityManager.RunningTaskInfo runningTaskInfo) {
        }

        public final void onTaskMovedToFront(ActivityManager.RunningTaskInfo runningTaskInfo) {
        }

        public final void onTaskRemoved(int i11) {
            if (ScreenRecorderController.this.m7019h() && !ScreenRecorderController.this.m7020i() && !this.f13981a.m6588q()) {
                ScreenRecorderController.this.m7013B(RecordingStopReason.FLEX_PANEL_CLOSED);
                return;
            }
            FloatingButtonView floatingButtonView = ScreenRecorderController.this.f13928f;
            if (floatingButtonView == null || floatingButtonView.f14558k3 != FloatingButtonView.FlexPanelState.EXPANDED || this.f13981a.m6588q() || !Rune.f13083r) {
                return;
            }
            Log.m7178d("ScreenRecorderController", "flex panel collapsed");
            ScreenRecorderController screenRecorderController = ScreenRecorderController.this;
            screenRecorderController.f13928f.f14558k3 = FloatingButtonView.FlexPanelState.COLLAPSED;
            ScreenRecorderController.m7011c(screenRecorderController, false);
        }
    };

    /* JADX INFO: renamed from: h3 */
    public final DisplayManager.DisplayListener f13932h3 = new DisplayManager.DisplayListener() { // from class: com.samsung.android.app.smartcapture.screenrecorder.ScreenRecorderController.4

        /* JADX INFO: renamed from: a */
        public Context f13983a;

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public final void onDisplayAdded(int i11) {
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public final void onDisplayChanged(int i11) {
            InputManager inputManager;
            if (ScreenRecorderUtils.m7200f()) {
                if (this.f13983a == null) {
                    this.f13983a = ContextUtil.m7172a(ScreenRecorderController.this.f13918a, 2038);
                }
                Configuration configuration = this.f13983a.getResources().getConfiguration();
                ScreenRecorderController screenRecorderController = ScreenRecorderController.this;
                int i12 = configuration.uiMode & 48;
                if (i12 != screenRecorderController.f13925d3) {
                    screenRecorderController.f13925d3 = i12;
                    screenRecorderController.m7014C();
                }
                if (DexUtils.m6359h(ScreenRecorderController.this.f13918a, i11)) {
                    ScreenRecorderController screenRecorderController2 = ScreenRecorderController.this;
                    if (screenRecorderController2.f13887D2 == configuration.orientation && screenRecorderController2.f13889F2 == configuration.screenHeightDp && screenRecorderController2.f13890G2 == configuration.screenWidthDp && screenRecorderController2.f13888E2 == configuration.densityDpi) {
                        return;
                    }
                    screenRecorderController2.m7013B(RecordingStopReason.DEX_CONFIG_CHANGED);
                    return;
                }
                return;
            }
            boolean z9 = TentStateManager.m6373a(ScreenRecorderController.this.f13918a).f12988g;
            HashMap map = DeviceUtils.f12964a;
            boolean z11 = Rune.f13071l;
            int iM6649a = -1;
            if ((z11 || Rune.f13067j) && (inputManager = ScreenRecorderController.this.f13913X2.f13419a) != null) {
                iM6649a = SepWrapper.InputManager.m6649a(inputManager);
            }
            StringBuilder sbM8502s = AbstractC2834b.m8502s("onDisplayChanged: displayId = ", ", folderState = ", " (1:Close, 0:Open)Tent mode = ", i11, iM6649a);
            sbM8502s.append(z9);
            Log.m7175a("ScreenRecorderController", sbM8502s.toString());
            if (ScreenRecorderUtils.m7206l()) {
                if (this.f13983a == null) {
                    this.f13983a = ContextUtil.m7173b(ScreenRecorderController.this.f13918a).createWindowContext(2038, null);
                }
                Configuration configuration2 = this.f13983a.getResources().getConfiguration();
                int i13 = configuration2.orientation;
                Log.m7175a("ScreenRecorderController", "onDisplayChanged orientation : ".concat(i13 == 2 ? "LANDSCAPE" : "PORTRAIT"));
                ScreenRecorderController screenRecorderController3 = ScreenRecorderController.this;
                if (screenRecorderController3.f13887D2 != i13) {
                    screenRecorderController3.f13928f.m7237M(false, configuration2);
                    ScreenRecorderController.this.f13928f.m7245i();
                    ScreenRecorderController.this.f13887D2 = i13;
                }
            }
            ScreenRecorderController screenRecorderController4 = ScreenRecorderController.this;
            boolean z12 = screenRecorderController4.f13904Q2;
            if (z9 != z12 && screenRecorderController4.f13963z2 != iM6649a) {
                screenRecorderController4.f13904Q2 = z9;
                screenRecorderController4.f13963z2 = iM6649a;
                return;
            }
            if (i11 >= 1) {
                Log.m7175a("ScreenRecorderController", "onDisplayChanged : screen recording running on cover screen");
                return;
            }
            if (z12 != z9 || screenRecorderController4.f13963z2 != iM6649a) {
                if (screenRecorderController4.f13914Y) {
                    Log.m7175a("ScreenRecorderController", "onDisplayChanged: stopRecording");
                    ScreenRecorderController.this.m7012A(RecordingStopReason.FOLDER_STATE_CHANGED);
                }
                if ((z11 && ScreenRecorderController.this.m7020i()) || ScreenRecorderController.this.f13958u2 != null) {
                    ScreenRecorderController.this.m7013B(RecordingStopReason.FOLDER_STATE_CHANGED);
                }
            }
            ScreenRecorderController screenRecorderController5 = ScreenRecorderController.this;
            screenRecorderController5.f13904Q2 = z9;
            screenRecorderController5.f13963z2 = iM6649a;
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public final void onDisplayRemoved(int i11) {
            if (ScreenRecorderUtils.m7200f()) {
                ScreenRecorderController screenRecorderController = ScreenRecorderController.this;
                if (screenRecorderController.f13918a.getDisplay().getDisplayId() == i11) {
                    Log.m7178d("ScreenRecorderController", "Dex display removed while recording Dex, stop recording");
                    screenRecorderController.m7013B(RecordingStopReason.SCREEN_OFF);
                }
            }
        }
    };

    /* JADX INFO: renamed from: i3 */
    public final ContentObserver f13934i3 = new ContentObserver(new Handler(Looper.getMainLooper())) { // from class: com.samsung.android.app.smartcapture.screenrecorder.ScreenRecorderController.5
        @Override // android.database.ContentObserver
        public final void onChange(boolean z9) {
            ScreenRecorderController screenRecorderController = ScreenRecorderController.this;
            int i11 = Settings.Secure.getInt(screenRecorderController.f13918a.getContentResolver(), "mirror_built_in_display", 0);
            if (ScreenRecorderUtils.m7200f() && i11 == 1) {
                Log.m7178d("ScreenRecorderController", "Dex turned OFF during external dex recording, stop recording");
                screenRecorderController.m7013B(RecordingStopReason.SCREEN_OFF);
            }
        }
    };

    /* JADX INFO: renamed from: j3 */
    public final ContentObserver f13936j3 = new ContentObserver(new Handler()) { // from class: com.samsung.android.app.smartcapture.screenrecorder.ScreenRecorderController.6
        @Override // android.database.ContentObserver
        public final void onChange(boolean z9) {
            ScreenRecorderController screenRecorderController = ScreenRecorderController.this;
            ContextThemeWrapper contextThemeWrapper = screenRecorderController.f13918a;
            if ((DeviceUtils.m6341t0() && contextThemeWrapper != null && SepWrapper.Configuration.m6646a(contextThemeWrapper.getResources().getConfiguration()) == 5) || screenRecorderController.f13928f == null || ScreenRecorderUtils.m7200f()) {
                return;
            }
            if (Settings.System.getInt(screenRecorderController.f13918a.getContentResolver(), "pen_digitizer_enabled", 1) == 0) {
                screenRecorderController.f13894J2 = false;
                if (screenRecorderController.f13912X) {
                    screenRecorderController.m7027p(false);
                    screenRecorderController.f13928f.m7259w(false);
                    screenRecorderController.f13912X = false;
                }
                screenRecorderController.f13928f.m7246j();
                return;
            }
            if (Settings.System.getInt(screenRecorderController.f13918a.getContentResolver(), "pen_hovering_pointer", 1) == 1) {
                screenRecorderController.f13894J2 = true;
                if (screenRecorderController.f13893I2) {
                    return;
                }
                screenRecorderController.f13928f.m7227B();
                return;
            }
            screenRecorderController.f13894J2 = false;
            if (screenRecorderController.f13912X) {
                screenRecorderController.m7027p(false);
                screenRecorderController.f13928f.m7259w(false);
                screenRecorderController.f13912X = false;
            }
            screenRecorderController.f13928f.m7246j();
        }
    };

    /* JADX INFO: renamed from: k3 */
    public final ContentObserver f13938k3 = new ContentObserver(new Handler()) { // from class: com.samsung.android.app.smartcapture.screenrecorder.ScreenRecorderController.7
        @Override // android.database.ContentObserver
        public final void onChange(boolean z9) {
            if (ScreenRecorderUtils.m7206l()) {
                ScreenRecorderController screenRecorderController = ScreenRecorderController.this;
                if (Settings.Secure.getInt(screenRecorderController.f13918a.getContentResolver(), "flashlight_enabled", 0) == 1 && screenRecorderController.m7020i()) {
                    screenRecorderController.f13886C2.dismiss();
                    screenRecorderController.f13920b.stopSelf();
                }
            }
        }
    };

    /* JADX INFO: renamed from: l3 */
    public final PartialRecordingController.PartialAreaButtonClickListener f13940l3 = new PartialRecordingController.PartialAreaButtonClickListener() { // from class: com.samsung.android.app.smartcapture.screenrecorder.ScreenRecorderController.8
        @Override // com.samsung.android.app.smartcapture.screenrecorder.partial.PartialRecordingController.PartialAreaButtonClickListener
        /* JADX INFO: renamed from: a */
        public final void mo7043a() {
            StringBuilder sb2 = new StringBuilder("Rect: ");
            ScreenRecorderController screenRecorderController = ScreenRecorderController.this;
            sb2.append(screenRecorderController.f13891H.m7054c());
            Log.m7178d("ScreenRecorderController", sb2.toString());
            if (screenRecorderController.f13941m2 != null && ScreenRecorderUtils.m7203i()) {
                ScreenRecorder screenRecorder = screenRecorderController.f13941m2;
                screenRecorder.f14243r.set(screenRecorderController.f13891H.m7054c());
            }
            screenRecorderController.f13926e.m7219c();
            screenRecorderController.m7035x();
        }

        @Override // com.samsung.android.app.smartcapture.screenrecorder.partial.PartialRecordingController.PartialAreaButtonClickListener
        /* JADX INFO: renamed from: b */
        public final void mo7044b(boolean z9) {
            ScreenRecorderController.this.m7022k(z9);
        }
    };

    /* JADX INFO: renamed from: m3 */
    public final ContentObserver f13942m3 = new ContentObserver(new Handler(Looper.getMainLooper())) { // from class: com.samsung.android.app.smartcapture.screenrecorder.ScreenRecorderController.9
        @Override // android.database.ContentObserver
        public final void onChange(boolean z9) {
            ScreenRecorderController.this.m7013B(RecordingStopReason.EVENT_ETC);
        }
    };

    /* JADX INFO: renamed from: p3 */
    public int f13948p3 = 0;

    /* JADX INFO: renamed from: q3 */
    public Object f13950q3 = null;

    /* JADX INFO: renamed from: r3 */
    public final PermissionManager.ResultHandler f13952r3 = new PermissionManager.ResultHandler() { // from class: com.samsung.android.app.smartcapture.screenrecorder.ScreenRecorderController.12
        @Override // com.samsung.android.app.smartcapture.screenrecorder.permission.PermissionManager.ResultHandler
        /* JADX INFO: renamed from: a */
        public final void mo7038a(boolean z9, boolean z11) {
            Log.m7175a("ScreenRecorderController", "onPermissionResult mAudioPermissionHandler, hasPermission is " + z9 + "isShownAppInfoSettingPopup is " + z11);
            ScreenRecorderController screenRecorderController = ScreenRecorderController.this;
            if (z9) {
                screenRecorderController.m7016e();
                return;
            }
            Log.m7178d("ScreenRecorderController", "onPermissionResult, RECORD_AUDIO permission is denied");
            if (z11) {
                screenRecorderController.f13918a.sendBroadcast(new Intent("com.samsung.android.app.screenrecorder.off"));
                screenRecorderController.f13920b.stopSelf();
                return;
            }
            ScreenRecorderSharePreference screenRecorderSharePreference = ScreenRecorderSharePreference.f14444c;
            String strM7191d = screenRecorderSharePreference.m7191d(screenRecorderController.f13918a, "record_sound", "media_sound");
            if ("media_sound".equals(strM7191d) || "all_sounds_with_mic".equals(strM7191d)) {
                screenRecorderSharePreference.m7194g(screenRecorderController.f13918a, "record_sound", "mute");
            }
            screenRecorderController.m7016e();
        }
    };

    /* JADX INFO: renamed from: s3 */
    public final CameraAvailabilityMonitor.CameraAvailableListener f13955s3 = new CameraAvailabilityMonitor.CameraAvailableListener() { // from class: com.samsung.android.app.smartcapture.screenrecorder.ScreenRecorderController.16
        @Override // com.samsung.android.app.smartcapture.screenrecorder.profile.CameraAvailabilityMonitor.CameraAvailableListener
        /* JADX INFO: renamed from: a */
        public final void mo7039a(boolean z9) {
            Log.m7178d("ScreenRecorderController", "onCameraAvailable : available = " + z9);
            if (z9) {
                return;
            }
            String strM6632a = SemSystemPropertiesWrapper.m6632a("service.camera.client");
            StringBuilder sb2 = new StringBuilder("onCameraAvailable is false, mIsProfileOn is ");
            ScreenRecorderController screenRecorderController = ScreenRecorderController.this;
            sb2.append(screenRecorderController.f13903Q);
            Log.m7178d("ScreenRecorderController", sb2.toString());
            if (screenRecorderController.f13903Q && !"com.samsung.android.app.smartcapture".equals(strM6632a)) {
                screenRecorderController.m7017f();
                screenRecorderController.f13928f.m7260x(false);
                Toast.makeText(screenRecorderController.f13918a, R.string.selfie_turned_off_to_open_camera, 0).show();
            }
            if (!screenRecorderController.f13914Y || screenRecorderController.f13909V1) {
                return;
            }
            ScreenRecorderUtils.m7208n(screenRecorderController.f13918a, ScreenRecorderUtils.SoundType.RECORDING_START);
        }
    };

    /* JADX INFO: renamed from: t3 */
    public final ScreenRecorderListener f13957t3 = new ScreenRecorderListener() { // from class: com.samsung.android.app.smartcapture.screenrecorder.ScreenRecorderController.19
        @Override // com.samsung.android.app.smartcapture.screenrecorder.recorder.ScreenRecorderListener
        /* JADX INFO: renamed from: a */
        public final void mo7040a(ScreenRecorderContext screenRecorderContext) {
            Log.m7178d("ScreenRecorderController", "onRecorderFinished");
            int i11 = screenRecorderContext.f14246a;
            ScreenRecorderController screenRecorderController = ScreenRecorderController.this;
            if (i11 == -60005) {
                screenRecorderController.m7012A(RecordingStopReason.RECORDING_FILE_DELETED);
                return;
            }
            if (i11 == -60000) {
                screenRecorderController.m7012A(RecordingStopReason.NOT_ENOUGH_STORAGE);
                return;
            }
            if (i11 == -31138) {
                screenRecorderController.m7012A(RecordingStopReason.SYSTEM_AUDIO_IS_NOT_SUPPORTED);
                return;
            }
            if (i11 != 1007) {
                if (i11 == 1008) {
                    screenRecorderController.m7012A(RecordingStopReason.MEDIA_PROJECTION_STOPPED);
                    return;
                }
                if (i11 == 1100) {
                    screenRecorderController.m7012A(RecordingStopReason.CODEC_ERROR);
                    return;
                } else if (i11 != 1101) {
                    switch (i11) {
                    }
                    return;
                } else {
                    screenRecorderController.m7012A(RecordingStopReason.RECLAIMED_ERROR);
                    return;
                }
            }
            screenRecorderController.m7012A(RecordingStopReason.INTERNAL_ERROR);
        }

        @Override // com.samsung.android.app.smartcapture.screenrecorder.recorder.ScreenRecorderListener
        /* JADX INFO: renamed from: b */
        public final void mo7041b() {
            Log.m7178d("ScreenRecorderController", "onRecorderMuxerStarted");
        }

        @Override // com.samsung.android.app.smartcapture.screenrecorder.recorder.ScreenRecorderListener
        /* JADX INFO: renamed from: c */
        public final void mo7042c() {
            ScreenRecorderController.f13883u3 = 0;
            final ScreenRecorderController screenRecorderController = ScreenRecorderController.this;
            screenRecorderController.f13947p2 = 1;
            screenRecorderController.f13943n2 = SystemClock.uptimeMillis();
            new Handler(Looper.getMainLooper()).post(new RunnableC6743d(screenRecorderController, 4));
            Handler handler = new Handler(Looper.getMainLooper()) { // from class: com.samsung.android.app.smartcapture.screenrecorder.ScreenRecorderController.20
                @Override // android.os.Handler
                public final void handleMessage(Message message) {
                    View view;
                    if (message.what == 1) {
                        ScreenRecorderController screenRecorderController2 = ScreenRecorderController.this;
                        if (screenRecorderController2.f13914Y) {
                            if (!screenRecorderController2.f13916Z) {
                                ScreenRecorderController.f13883u3++;
                                if (ScreenRecorderUtils.m7202h()) {
                                    screenRecorderController2.f13928f.m7238N(ScreenRecorderController.f13883u3);
                                } else if (ScreenRecorderUtils.m7203i()) {
                                    screenRecorderController2.f13891H.m7062k(ScreenRecorderController.f13883u3);
                                }
                                C6030g c6030g = screenRecorderController2.f13960w2;
                                String strM7197c = ScreenRecorderUtils.m7197c(ScreenRecorderController.f13883u3);
                                c6030g.getClass();
                                c6030g.f26957f = C6030g.m13846b(strM7197c);
                                Notification notificationM13847a = screenRecorderController2.f13960w2.m13847a();
                                screenRecorderController2.f13961x2 = notificationM13847a;
                                notificationM13847a.extras.putCharSequence("android.substName", screenRecorderController2.f13918a.getResources().getString(R.string.screen_recorder));
                                if (screenRecorderController2.m7018g()) {
                                    SystemNotificationManager systemNotificationManager = screenRecorderController2.f13962y2;
                                    Notification notification = screenRecorderController2.f13961x2;
                                    NotificationManager notificationManager = systemNotificationManager.f13421a;
                                    if (notificationManager != null) {
                                        notificationManager.notify(1332, notification);
                                    }
                                }
                            }
                            int i11 = screenRecorderController2.f13947p2 + 1;
                            screenRecorderController2.f13947p2 = i11;
                            sendEmptyMessageAtTime(1, (((long) i11) * 1000) + screenRecorderController2.f13943n2);
                            if (!ScreenRecorderUtils.m7202h() || (view = screenRecorderController2.f13928f.f14578u2) == null || view.getVisibility() != 0 || screenRecorderController2.f13947p2 - screenRecorderController2.f13949q2 < 3) {
                                return;
                            }
                            screenRecorderController2.f13928f.m7245i();
                        }
                    }
                }
            };
            screenRecorderController.f13945o2 = handler;
            handler.sendEmptyMessageDelayed(1, 1000L);
        }
    };

    /* JADX INFO: renamed from: com.samsung.android.app.smartcapture.screenrecorder.ScreenRecorderController$21 */
    public static /* synthetic */ class C238721 {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f13980a;

        static {
            int[] iArr = new int[RecordingStopReason.values().length];
            f13980a = iArr;
            try {
                iArr[RecordingStopReason.ACTION_STOP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f13980a[RecordingStopReason.EMERGENCY_STATE_CHANGED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f13980a[RecordingStopReason.ACTION_USER_BACKGROUND.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f13980a[RecordingStopReason.EVENT_ETC.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f13980a[RecordingStopReason.DEVICE_LOCKED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f13980a[RecordingStopReason.FOLDER_STATE_CHANGED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f13980a[RecordingStopReason.TENT_MODE_CHANGED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f13980a[RecordingStopReason.DEX_CONFIG_CHANGED.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f13980a[RecordingStopReason.EXIT_FROM_SECURE_FOLDER.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f13980a[RecordingStopReason.USER_SWITCHED.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f13980a[RecordingStopReason.RECLAIMED_ERROR.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f13980a[RecordingStopReason.CODEC_ERROR.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f13980a[RecordingStopReason.TRIM_MEMORY.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f13980a[RecordingStopReason.INTERNAL_ERROR.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f13980a[RecordingStopReason.SYSTEM_AUDIO_IS_NOT_SUPPORTED.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f13980a[RecordingStopReason.NOT_ENOUGH_STORAGE.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f13980a[RecordingStopReason.RECORDING_FILE_DELETED.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f13980a[RecordingStopReason.RECORDING_TIME_TOO_SHORT.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                f13980a[RecordingStopReason.FLEX_PANEL_CLOSED.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                f13980a[RecordingStopReason.MEDIA_PROJECTION_STOPPED.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                f13980a[RecordingStopReason.ONE_HAND_MODE_SWITCHED.ordinal()] = 21;
            } catch (NoSuchFieldError unused21) {
            }
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class RecordingStopReason {
        private static final /* synthetic */ RecordingStopReason[] $VALUES;
        public static final RecordingStopReason ACTION_STOP;
        public static final RecordingStopReason ACTION_USER_BACKGROUND;
        public static final RecordingStopReason CODEC_ERROR;
        public static final RecordingStopReason DEVICE_LOCKED;
        public static final RecordingStopReason DEX_CONFIG_CHANGED;
        public static final RecordingStopReason EMERGENCY_STATE_CHANGED;
        public static final RecordingStopReason EVENT_ETC;
        public static final RecordingStopReason EXIT_FROM_SECURE_FOLDER;
        public static final RecordingStopReason FLEX_PANEL_CLOSED;
        public static final RecordingStopReason FOLDER_STATE_CHANGED;
        public static final RecordingStopReason INTERNAL_ERROR;
        public static final RecordingStopReason MEDIA_PROJECTION_STOPPED;
        public static final RecordingStopReason NOT_ENOUGH_STORAGE;
        public static final RecordingStopReason ONE_HAND_MODE_SWITCHED;
        public static final RecordingStopReason RECLAIMED_ERROR;
        public static final RecordingStopReason RECORDING_FILE_DELETED;
        public static final RecordingStopReason RECORDING_TIME_TOO_SHORT;
        public static final RecordingStopReason SCREEN_OFF;
        public static final RecordingStopReason SVIEW_COVER_CLOSED;
        public static final RecordingStopReason SYSTEM_AUDIO_IS_NOT_SUPPORTED;
        public static final RecordingStopReason TENT_MODE_CHANGED;
        public static final RecordingStopReason TRIM_MEMORY;
        public static final RecordingStopReason USER_SWITCHED;

        static {
            RecordingStopReason recordingStopReason = new RecordingStopReason("ACTION_STOP", 0);
            ACTION_STOP = recordingStopReason;
            RecordingStopReason recordingStopReason2 = new RecordingStopReason("NOT_ENOUGH_STORAGE", 1);
            NOT_ENOUGH_STORAGE = recordingStopReason2;
            RecordingStopReason recordingStopReason3 = new RecordingStopReason("RECORDING_TIME_TOO_SHORT", 2);
            RECORDING_TIME_TOO_SHORT = recordingStopReason3;
            RecordingStopReason recordingStopReason4 = new RecordingStopReason("RECORDING_FILE_DELETED", 3);
            RECORDING_FILE_DELETED = recordingStopReason4;
            RecordingStopReason recordingStopReason5 = new RecordingStopReason("EMERGENCY_STATE_CHANGED", 4);
            EMERGENCY_STATE_CHANGED = recordingStopReason5;
            RecordingStopReason recordingStopReason6 = new RecordingStopReason("ACTION_USER_BACKGROUND", 5);
            ACTION_USER_BACKGROUND = recordingStopReason6;
            RecordingStopReason recordingStopReason7 = new RecordingStopReason("EVENT_ETC", 6);
            EVENT_ETC = recordingStopReason7;
            RecordingStopReason recordingStopReason8 = new RecordingStopReason("SCREEN_OFF", 7);
            SCREEN_OFF = recordingStopReason8;
            RecordingStopReason recordingStopReason9 = new RecordingStopReason("FOLDER_STATE_CHANGED", 8);
            FOLDER_STATE_CHANGED = recordingStopReason9;
            RecordingStopReason recordingStopReason10 = new RecordingStopReason("INTERNAL_ERROR", 9);
            INTERNAL_ERROR = recordingStopReason10;
            RecordingStopReason recordingStopReason11 = new RecordingStopReason("CODEC_ERROR", 10);
            CODEC_ERROR = recordingStopReason11;
            RecordingStopReason recordingStopReason12 = new RecordingStopReason("RECLAIMED_ERROR", 11);
            RECLAIMED_ERROR = recordingStopReason12;
            RecordingStopReason recordingStopReason13 = new RecordingStopReason("SYSTEM_AUDIO_IS_NOT_SUPPORTED", 12);
            SYSTEM_AUDIO_IS_NOT_SUPPORTED = recordingStopReason13;
            RecordingStopReason recordingStopReason14 = new RecordingStopReason("EXIT_FROM_SECURE_FOLDER", 13);
            EXIT_FROM_SECURE_FOLDER = recordingStopReason14;
            RecordingStopReason recordingStopReason15 = new RecordingStopReason("USER_SWITCHED", 14);
            USER_SWITCHED = recordingStopReason15;
            RecordingStopReason recordingStopReason16 = new RecordingStopReason("DEVICE_LOCKED", 15);
            DEVICE_LOCKED = recordingStopReason16;
            RecordingStopReason recordingStopReason17 = new RecordingStopReason("SVIEW_COVER_CLOSED", 16);
            SVIEW_COVER_CLOSED = recordingStopReason17;
            RecordingStopReason recordingStopReason18 = new RecordingStopReason("TRIM_MEMORY", 17);
            TRIM_MEMORY = recordingStopReason18;
            RecordingStopReason recordingStopReason19 = new RecordingStopReason("TENT_MODE_CHANGED", 18);
            TENT_MODE_CHANGED = recordingStopReason19;
            RecordingStopReason recordingStopReason20 = new RecordingStopReason("FLEX_PANEL_CLOSED", 19);
            FLEX_PANEL_CLOSED = recordingStopReason20;
            RecordingStopReason recordingStopReason21 = new RecordingStopReason("MEDIA_PROJECTION_STOPPED", 20);
            MEDIA_PROJECTION_STOPPED = recordingStopReason21;
            RecordingStopReason recordingStopReason22 = new RecordingStopReason("DEX_CONFIG_CHANGED", 21);
            DEX_CONFIG_CHANGED = recordingStopReason22;
            RecordingStopReason recordingStopReason23 = new RecordingStopReason("ONE_HAND_MODE_SWITCHED", 22);
            ONE_HAND_MODE_SWITCHED = recordingStopReason23;
            $VALUES = new RecordingStopReason[]{recordingStopReason, recordingStopReason2, recordingStopReason3, recordingStopReason4, recordingStopReason5, recordingStopReason6, recordingStopReason7, recordingStopReason8, recordingStopReason9, recordingStopReason10, recordingStopReason11, recordingStopReason12, recordingStopReason13, recordingStopReason14, recordingStopReason15, recordingStopReason16, recordingStopReason17, recordingStopReason18, recordingStopReason19, recordingStopReason20, recordingStopReason21, recordingStopReason22, recordingStopReason23};
        }

        public static RecordingStopReason valueOf(String str) {
            return (RecordingStopReason) Enum.valueOf(RecordingStopReason.class, str);
        }

        public static RecordingStopReason[] values() {
            return (RecordingStopReason[]) $VALUES.clone();
        }
    }

    public ScreenRecorderController(ScreenRecorderService screenRecorderService) {
        this.f13920b = screenRecorderService;
        this.f13918a = new ContextThemeWrapper(screenRecorderService.getApplicationContext(), R.style.AppTheme);
    }

    /* JADX INFO: renamed from: a */
    public static void m7010a(ScreenRecorderController screenRecorderController, int i11, int i12, boolean z9) {
        AudioRecord[] audioRecordArr;
        AudioRecord audioRecord;
        screenRecorderController.getClass();
        Log.m7178d("ScreenRecorderController", "processAudioOutputDeviceChangeEvent: audioOutputType is " + i11 + " isPlugged is " + z9);
        if (screenRecorderController.f13939l2 != null) {
            StringBuilder sbM19444j = AbstractC10177l0.m19444j(i11, "SEM_STREAM_DEVICES_CHANGED_ACTION currentAudioOutputType = ", " , before deviceType :");
            sbM19444j.append(screenRecorderController.f13939l2.m7109a());
            Log.m7178d("ScreenRecorderController", sbM19444j.toString());
            RecordingAudioManager recordingAudioManager = screenRecorderController.f13939l2;
            recordingAudioManager.getClass();
            Log.m7178d("RecordingAudioManager", "setAudioOutputType is " + i11);
            recordingAudioManager.f14223a = i11;
            RecordingAudioManager recordingAudioManager2 = screenRecorderController.f13939l2;
            recordingAudioManager2.getClass();
            Log.m7178d("RecordingAudioManager", "setInternalType: internalType is " + i12);
            recordingAudioManager2.f14224b = i12;
        }
        if (screenRecorderController.f13941m2 != null) {
            if (screenRecorderController.f13896L == 4 && AudioUtil.m7168c()) {
                Log.m7178d("ScreenRecorderController", "processAudioOutputDeviceChangeEvent: mAudioSource is " + screenRecorderController.f13896L + " setPreferredDevice!!");
                ScreenRecorder screenRecorder = screenRecorderController.f13941m2;
                screenRecorder.getClass();
                Log.m7175a("ScreenRecorder", "setPreferredDevice: isPlugged is " + z9);
                MP4Recorder mP4Recorder = screenRecorder.f14229d;
                if (mP4Recorder != null) {
                    Log.m7175a("MP4Recorder", "setPreferredDevice: isPlugged is " + z9);
                    if (mP4Recorder.f14361k != z9) {
                        if (!z9) {
                            mP4Recorder.m7148m();
                        }
                        BaseAudioRecorder baseAudioRecorder = mP4Recorder.f14318B;
                        if (baseAudioRecorder != null) {
                            Log.m7175a("BaseAudioRecorder", "setPreferredDevice: isPlugged is " + z9);
                            AudioDeviceInfo audioDeviceInfo = z9 ? null : baseAudioRecorder.f14304u;
                            if (baseAudioRecorder.f14297n && (audioRecordArr = baseAudioRecorder.f14287d) != null && (audioRecord = audioRecordArr[0]) != null) {
                                audioRecord.setPreferredDevice(audioDeviceInfo);
                            }
                        }
                    }
                }
            }
            ScreenRecorder screenRecorder2 = screenRecorderController.f13941m2;
            screenRecorder2.getClass();
            Log.m7175a("ScreenRecorder", "setPlugState: isPlugged is " + z9);
            MP4Recorder mP4Recorder2 = screenRecorder2.f14229d;
            if (mP4Recorder2 != null) {
                Log.m7175a("MP4Recorder", "setPlugState isPlugged:" + z9);
                mP4Recorder2.f14361k = z9;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m7011c(ScreenRecorderController screenRecorderController, boolean z9) {
        if (!z9) {
            if (screenRecorderController.f13894J2) {
                screenRecorderController.f13928f.m7227B();
            }
        } else {
            if (screenRecorderController.f13912X) {
                screenRecorderController.m7027p(false);
                screenRecorderController.f13928f.m7259w(false);
                screenRecorderController.f13912X = false;
            }
            screenRecorderController.f13928f.m7246j();
        }
    }

    /* JADX INFO: renamed from: A */
    public final synchronized void m7012A(RecordingStopReason recordingStopReason) {
        int i11;
        if (!this.f13914Y) {
            Log.m7176b("ScreenRecorderController", "stopRecording : reason is " + recordingStopReason + " but already stopping");
            return;
        }
        Log.m7178d("ScreenRecorderController", "stopRecording : reason is " + recordingStopReason);
        long jUptimeMillis = SystemClock.uptimeMillis();
        if (f13883u3 >= 1 || jUptimeMillis - this.f13943n2 >= 600) {
            i11 = 0;
        } else {
            Log.m7175a("ScreenRecorderController", "stopRecording : Finish time - Init time = " + (jUptimeMillis - this.f13943n2));
            i11 = SeslTokenTypography.FontWeight.basic_token_sys_font_weight_600_semibold;
        }
        if (this.f13912X) {
            m7027p(false);
        }
        if (this.f13905R2 && ((NotificationManager) this.f13918a.getSystemService("notification")).isNotificationPolicyAccessGranted()) {
            m7026o(false);
        }
        m7034w(false);
        this.f13914Y = false;
        new Handler(Looper.getMainLooper()).postDelayed(new RunnableC6343c(4, this, recordingStopReason), i11);
        if (this.f13962y2 != null) {
            this.f13962y2 = null;
        }
    }

    /* JADX INFO: renamed from: B */
    public final void m7013B(RecordingStopReason recordingStopReason) {
        View view;
        CountDownTimer countDownTimer;
        Log.m7178d("ScreenRecorderController", "stopRecordingAccordingToAction, reason is " + recordingStopReason);
        if (this.f13914Y) {
            m7012A(recordingStopReason);
            if (recordingStopReason != RecordingStopReason.SCREEN_OFF) {
                SamsungAnalyticsUtil.m7187c("Etc");
                return;
            } else {
                SamsungAnalyticsUtil.m7187c("Side key");
                return;
            }
        }
        int iM7006a = this.f13908U2.m7006a();
        ScreenRecorderService screenRecorderService = this.f13920b;
        if (iM7006a != 1) {
            DialogInterfaceC5952n dialogInterfaceC5952n = this.f13885B2;
            if (dialogInterfaceC5952n != null && dialogInterfaceC5952n.isShowing()) {
                this.f13885B2.dismiss();
                screenRecorderService.stopSelf();
                return;
            } else if (m7020i()) {
                this.f13886C2.dismiss();
                screenRecorderService.stopSelf();
                return;
            } else if (!PermissionManager.m7067c(this.f13918a)) {
                screenRecorderService.stopSelf();
                return;
            } else {
                PermissionManager.m7065a();
                screenRecorderService.stopSelf();
                return;
            }
        }
        if (!this.f13897L2 && (countDownTimer = this.f13958u2) != null) {
            countDownTimer.cancel();
        }
        CountdownView countdownView = this.f13926e;
        if (countdownView != null) {
            countdownView.m7220d();
        }
        FloatingButtonView floatingButtonView = this.f13928f;
        if (floatingButtonView != null) {
            floatingButtonView.m7252p();
        }
        RecordedAreaBoundary recordedAreaBoundary = this.f13953s;
        if (recordedAreaBoundary != null && (view = recordedAreaBoundary.f14647b) != null) {
            recordedAreaBoundary.f14648c.removeView(view);
        }
        PartialRecordingController partialRecordingController = this.f13891H;
        if (partialRecordingController != null) {
            partialRecordingController.m7057f();
        }
        screenRecorderService.stopSelf();
    }

    /* JADX INFO: renamed from: C */
    public final void m7014C() {
        this.f13928f.m7251o(true);
        PartialRecordingController partialRecordingController = this.f13891H;
        if (partialRecordingController.f14010i) {
            PartialAspectRatioTextController partialAspectRatioTextController = partialRecordingController.f14008g;
            if (partialAspectRatioTextController != null) {
                PartialResizableCropView partialResizableCropViewM7053b = partialRecordingController.m7053b();
                View view = partialAspectRatioTextController.f12871c;
                if (view != null) {
                    partialResizableCropViewM7053b.removeView(view);
                    partialAspectRatioTextController.mo6213c(partialResizableCropViewM7053b);
                }
            }
            PartialResizableCropView partialResizableCropViewM7053b2 = partialRecordingController.m7053b();
            FrameLayout frameLayout = partialResizableCropViewM7053b2.f14043Q;
            LinearLayout linearLayout = partialResizableCropViewM7053b2.f14044V1;
            if (linearLayout == null) {
                AbstractC6405j.m14283k("recordCloseContainer");
                throw null;
            }
            frameLayout.removeView(linearLayout);
            partialRecordingController.m7056e();
            partialRecordingController.m7053b().f14041L.setImageResource(R.drawable.ic_gif_animation_recording);
        }
        FloatingButtonView floatingButtonView = this.f13928f;
        OutLineTextView outLineTextView = floatingButtonView.f14567p2;
        if (outLineTextView != null) {
            outLineTextView.setTextColor(floatingButtonView.f14538a.getResources().getColor(R.color.screen_recorder_floating_record_time_text_color, null));
        }
        RecordedAreaBoundary recordedAreaBoundary = this.f13953s;
        View view2 = recordedAreaBoundary.f14647b;
        if (view2 != null) {
            if (view2 != null) {
                recordedAreaBoundary.f14648c.removeView(view2);
            }
            recordedAreaBoundary.m7265a();
        }
    }

    @Override // com.samsung.android.app.smartcapture.baseutil.user.UserSwitchObserver.UserSwitchObserverCallback
    /* JADX INFO: renamed from: b */
    public final void mo6713b(int i11) {
        Log.m7178d("ScreenRecorderController", "onForegroundProfileSwitch : newProfileId = " + i11);
        if (SemDualAppManager.isDualAppId(i11)) {
            Log.m7178d("ScreenRecorderController", "onForegroundProfileSwitch : isDualAppId is true. so set owner mode");
            i11 = 0;
        }
        if (this.f13902P2 == i11) {
            Log.m7178d("ScreenRecorderController", "onForegroundProfileSwitch : mFocusedUserId and newProfileId is same. do nothing! (dual app case)");
        } else {
            m7013B(RecordingStopReason.USER_SWITCHED);
            SamsungAnalyticsUtil.m7187c("User switched");
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m7015d() throws Exception {
        Log.m7178d("ScreenRecorderController", "checkPreConditions");
        try {
            Bitmap bitmapM6724i = CaptureUtils.m6724i("ScreenRecorderController", this.f13918a, 1.0f, 2038, false);
            ImageUtils imageUtils = ImageUtils.f13144a;
            if (bitmapM6724i == null || bitmapM6724i.getWidth() <= 0 || bitmapM6724i.getHeight() <= 0) {
                m7030s(-50004);
                throw new Exception("Secure layer detected. Screenshot failed");
            }
            if (!bitmapM6724i.isRecycled()) {
                try {
                    bitmapM6724i.recycle();
                } catch (Exception e2) {
                    AbstractC6317a.m14175s(e2, "Exception e : ", ImageUtils.f13145b);
                }
            }
            Log.m7178d("ScreenRecorderController", "[check] battery");
            if (this.f13918a.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"), "permission.ALLOW_BROADCAST", null, 4).getIntExtra("level", -1) <= 5) {
                m7030s(-50000);
                throw new Exception("Low battery");
            }
            Log.m7178d("ScreenRecorderController", "[check] device memory");
            if (FileSystemUtil.m7174a() <= 200) {
                m7030s(-50006);
                throw new Exception("Not enough memory");
            }
            Log.m7178d("ScreenRecorderController", "[check] during call state");
            TelephonyManager telephonyManager = (TelephonyManager) this.f13918a.getSystemService(EternalContract.DEVICE_TYPE_PHONE);
            if (telephonyManager != null && telephonyManager.getCallState() == 2) {
                Log.m7178d("ScreenRecorderUtils", "isDuringCsCallState : call off hook");
                m7025n(true);
            }
            AudioManager audioManager = (AudioManager) this.f13918a.getSystemService("audio");
            if (audioManager != null && audioManager.getMode() == 3) {
                Log.m7178d("ScreenRecorderUtils", "isDuringPsCallState : communication audio mode / VoIP call");
                m7028q(true);
            }
            Log.m7178d("ScreenRecorderController", "[check] dex on pc");
            if (DexUtils.m6355d(this.f13918a) && Settings.System.getInt(this.f13918a.getContentResolver(), "dexonpc_connection_state", 0) == 3) {
                m7030s(-50005);
                throw new Exception("Dex on PC opened");
            }
        } catch (Exception e11) {
            m7030s(-50003);
            Log.m7176b("ScreenRecorderController", "ScreenRecorderError.PRE_SCREENSHOT_FAILED");
            throw e11;
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m7016e() {
        Log.m7178d("ScreenRecorderController", "checkPreConditionsThenStartRecording");
        try {
            m7015d();
            new Handler().post(new RunnableC6743d(this, 6));
        } catch (Exception e2) {
            Log.m7176b("ScreenRecorderController", e2.getMessage());
            this.f13918a.sendBroadcast(new Intent("com.samsung.android.app.screenrecorder.off"));
            this.f13920b.stopSelf();
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m7017f() {
        if (this.f13898M != null) {
            this.f13959v2.m7171b();
            try {
                this.f13898M.m7073c();
            } catch (Exception e2) {
                Log.m7176b("ScreenRecorderController", "hideProfile, Exception occurred : " + e2);
            }
            this.f13903Q = false;
            this.f13909V1 = false;
        }
    }

    /* JADX INFO: renamed from: g */
    public final boolean m7018g() {
        return !this.f13897L2 || this.f13899M2;
    }

    /* JADX INFO: renamed from: h */
    public final boolean m7019h() {
        return this.f13906S2 && this.f13937k2.m7189b(this.f13918a, "record_top_flex_mode", true);
    }

    /* JADX INFO: renamed from: i */
    public final boolean m7020i() {
        DialogInterfaceC5952n dialogInterfaceC5952n = this.f13886C2;
        if (dialogInterfaceC5952n == null) {
            return false;
        }
        return dialogInterfaceC5952n.isShowing();
    }

    /* JADX INFO: renamed from: j */
    public final void m7021j(boolean z9) {
        Log.m7178d("ScreenRecorderController", "onCameraOpen isSuccess is " + z9);
        if (z9) {
            new Handler().postDelayed(new RunnableC6743d(this, 2), 300L);
        } else {
            Log.m7178d("ScreenRecorderController", "onCameraOpen : CameraCaptureSession onConfigureFailed, so hideProfile ");
            new Handler(Looper.getMainLooper()).post(new RunnableC6743d(this, 3));
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m7022k(boolean z9) {
        if (z9) {
            this.f13916Z = true;
            ScreenRecorder screenRecorder = this.f13941m2;
            synchronized (screenRecorder) {
                if (screenRecorder.m7113d() && screenRecorder.f14228c != null && screenRecorder.f14229d != null) {
                    Log.m7175a("ScreenRecorder", "pauseRecorder");
                    screenRecorder.f14229d.m7144i();
                }
            }
            m7029r(3);
            if (m7018g()) {
                int i11 = this.f13895K2;
                this.f13895K2 = i11 + 1;
                if (ScreenRecorderUtils.m7203i()) {
                    SmartCaptureSamsungAnalyticsUtils.m6196b("372", "3712", String.valueOf(i11));
                    return;
                } else {
                    SmartCaptureSamsungAnalyticsUtils.m6196b("370", "3712", String.valueOf(i11));
                    return;
                }
            }
            return;
        }
        if (this.f13897L2 && !this.f13899M2) {
            ScreenRecorderUtils.m7208n(this.f13918a, ScreenRecorderUtils.SoundType.RECORDING_START);
            C6030g c6030g = this.f13960w2;
            c6030g.f26969r.icon = R.drawable.screen_recorder_stat_notify_recording_anim;
            Notification notificationM13847a = c6030g.m13847a();
            this.f13961x2 = notificationM13847a;
            notificationM13847a.extras.putCharSequence("android.substName", this.f13918a.getResources().getString(R.string.screen_recorder));
            SystemNotificationManager systemNotificationManager = this.f13962y2;
            Notification notification = this.f13961x2;
            NotificationManager notificationManager = systemNotificationManager.f13421a;
            if (notificationManager != null) {
                notificationManager.notify(1332, notification);
            }
            this.f13928f.m7232H();
            this.f13941m2.m7116g();
            if (ScreenRecorderUtils.m7203i()) {
                SmartCaptureSamsungAnalyticsUtils.m6200f("372");
            } else {
                SmartCaptureSamsungAnalyticsUtils.m6200f("370");
            }
            this.f13899M2 = true;
        }
        this.f13916Z = false;
        ScreenRecorder screenRecorder2 = this.f13941m2;
        synchronized (screenRecorder2) {
            if (screenRecorder2.m7113d() && screenRecorder2.f14228c != null && screenRecorder2.f14229d != null) {
                Log.m7175a("ScreenRecorder", "resumeRecorder");
                screenRecorder2.f14229d.m7146k();
            }
        }
        m7029r(2);
        if (m7018g()) {
            SystemNotificationManager systemNotificationManager2 = this.f13962y2;
            Notification notification2 = this.f13961x2;
            NotificationManager notificationManager2 = systemNotificationManager2.f13421a;
            if (notificationManager2 != null) {
                notificationManager2.notify(1332, notification2);
            }
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m7023l() {
        Log.m7178d("ScreenRecorderController", "onProfileButtonClick() : ");
        if (this.f13918a.checkSelfPermission("android.permission.CAMERA") == -1) {
            Log.m7175a("ScreenRecorderController", "onProfileButtonClick() : CAMERA permission is not granted");
            Intent intent = new Intent(this.f13918a, (Class<?>) CameraPermissionRequestActivity.class);
            intent.setFlags(268435456);
            this.f13918a.startActivity(intent);
            return;
        }
        if (this.f13903Q) {
            this.f13928f.m7260x(false);
            m7017f();
        } else if (this.f13935j2.m7069a()) {
            Log.m7178d("ScreenRecorderController", "onProfileButtonClick : camera is on.");
            Toast.makeText(this.f13918a, R.string.camera_in_use, 0).show();
        } else {
            this.f13928f.m7260x(true);
            m7031t();
        }
    }

    /* JADX INFO: renamed from: m */
    public final void m7024m(String str) {
        CountDownTimer countDownTimer;
        Log.m7178d("ScreenRecorderController", "setAction");
        if (str != null) {
            Log.m7178d("ScreenRecorderController", "setAction, action is ".concat(str));
            final int i11 = 0;
            final int i12 = 1;
            switch (str) {
                case "com.samsung.android.app.screenrecorder.ACTION_START":
                    Log.m7178d("ScreenRecorderController", "setAction: ACTION_START");
                    if (Settings.canDrawOverlays(this.f13918a)) {
                        m7033v();
                        break;
                    } else {
                        AppOpsManager appOpsManager = (AppOpsManager) this.f13918a.getSystemService("appops");
                        Context contextCreateWindowContext = this.f13918a.createWindowContext(2008, null);
                        if (appOpsManager != null) {
                            int iCheckOpNoThrow = appOpsManager.checkOpNoThrow("android:system_alert_window", Process.myUid(), this.f13918a.getPackageName());
                            Log.m7178d("ScreenRecorderController", "appOps mode = " + iCheckOpNoThrow);
                            if (iCheckOpNoThrow == 1) {
                                C0099k c0099k = new C0099k(contextCreateWindowContext, R.style.RecorderDialogAlertTheme);
                                C5936f c5936f = (C5936f) c0099k.f268c;
                                c5936f.f26597d = c5936f.f26594a.getText(R.string.cannot_record_screen_title);
                                c5936f.f26599f = this.f13918a.getString(R.string.cannot_record_security_policy);
                                c0099k.m329z(R.string.ok, new DialogInterfaceOnClickListenerC6740a(this, i11));
                                DialogInterfaceC5952n dialogInterfaceC5952nM322s = c0099k.m322s();
                                dialogInterfaceC5952nM322s.getWindow().setType(2008);
                                dialogInterfaceC5952nM322s.show();
                                dialogInterfaceC5952nM322s.setOnDismissListener(new DialogInterface.OnDismissListener(this) { // from class: lj.b

                                    /* JADX INFO: renamed from: b */
                                    public final /* synthetic */ ScreenRecorderController f29348b;

                                    {
                                        this.f29348b = this;
                                    }

                                    @Override // android.content.DialogInterface.OnDismissListener
                                    public final void onDismiss(DialogInterface dialogInterface) {
                                        int i13 = i11;
                                        ScreenRecorderController screenRecorderController = this.f29348b;
                                        switch (i13) {
                                            case 0:
                                                screenRecorderController.f13920b.stopSelf();
                                                break;
                                            default:
                                                screenRecorderController.f13920b.stopSelf();
                                                break;
                                        }
                                    }
                                });
                            }
                            break;
                        }
                        Log.m7178d("ScreenRecorderController", "request overlay permission");
                        C0099k c0099k2 = new C0099k(contextCreateWindowContext, R.style.RecorderDialogAlertTheme);
                        C5936f c5936f2 = (C5936f) c0099k2.f268c;
                        c5936f2.f26597d = c5936f2.f26594a.getText(R.string.cannot_record_screen_title);
                        ContextThemeWrapper contextThemeWrapper = this.f13918a;
                        c5936f2.f26599f = contextThemeWrapper.getString(R.string.appear_on_top_permission_popup_body, contextThemeWrapper.getString(R.string.samsung_capture));
                        c0099k2.m329z(R.string.settings, new DialogInterfaceOnClickListenerC6740a(this, i12));
                        DialogInterfaceC5952n dialogInterfaceC5952nM322s2 = c0099k2.m322s();
                        this.f13885B2 = dialogInterfaceC5952nM322s2;
                        dialogInterfaceC5952nM322s2.getWindow().setType(2008);
                        this.f13885B2.show();
                        this.f13885B2.setOnDismissListener(new DialogInterface.OnDismissListener(this) { // from class: lj.b

                            /* JADX INFO: renamed from: b */
                            public final /* synthetic */ ScreenRecorderController f29348b;

                            {
                                this.f29348b = this;
                            }

                            @Override // android.content.DialogInterface.OnDismissListener
                            public final void onDismiss(DialogInterface dialogInterface) {
                                int i13 = i12;
                                ScreenRecorderController screenRecorderController = this.f29348b;
                                switch (i13) {
                                    case 0:
                                        screenRecorderController.f13920b.stopSelf();
                                        break;
                                    default:
                                        screenRecorderController.f13920b.stopSelf();
                                        break;
                                }
                            }
                        });
                        break;
                    }
                    break;
                case "com.samsung.android.app.screenrecorder.ACTION_STOP":
                    Log.m7178d("ScreenRecorderController", "setAction: ACTION_STOP");
                    if (this.f13914Y) {
                        if (DeviceUtils.m6333p0(this.f13918a, "com.samsung.android.app.captureplugin.CapturePlugInService")) {
                            Intent intent = new Intent();
                            intent.setClassName("com.samsung.android.app.captureplugin", "com.samsung.android.app.captureplugin.CapturePlugInService");
                            intent.setAction("com.samsung.android.app.captureplugin.ACTION_HIDE_ANNOTATION_VIEW");
                            this.f13918a.startService(intent);
                        }
                        if (!this.f13907T2) {
                            m7012A(this.f13902P2 == 150 ? RecordingStopReason.EXIT_FROM_SECURE_FOLDER : RecordingStopReason.ACTION_STOP);
                        } else {
                            m7012A(RecordingStopReason.ACTION_STOP);
                        }
                        break;
                    } else {
                        int iM7006a = this.f13908U2.m7006a();
                        ScreenRecorderService screenRecorderService = this.f13920b;
                        if (iM7006a != 1) {
                            DialogInterfaceC5952n dialogInterfaceC5952n = this.f13885B2;
                            if (dialogInterfaceC5952n != null && dialogInterfaceC5952n.isShowing()) {
                                this.f13885B2.dismiss();
                                screenRecorderService.stopSelf();
                            } else if (m7020i()) {
                                this.f13886C2.dismiss();
                                screenRecorderService.stopSelf();
                            } else if (!PermissionManager.m7067c(this.f13918a)) {
                                screenRecorderService.stopSelf();
                            } else {
                                Log.m7178d("ScreenRecorderController", "setAction: PermissionCheckActivity is running");
                                PermissionManager.m7065a();
                                screenRecorderService.stopSelf();
                            }
                        } else {
                            if (!this.f13897L2 && (countDownTimer = this.f13958u2) != null) {
                                countDownTimer.cancel();
                            }
                            CountdownView countdownView = this.f13926e;
                            if (countdownView != null) {
                                countdownView.m7220d();
                            }
                            FloatingButtonView floatingButtonView = this.f13928f;
                            if (floatingButtonView != null) {
                                floatingButtonView.m7252p();
                            }
                            PartialRecordingController partialRecordingController = this.f13891H;
                            if (partialRecordingController != null) {
                                partialRecordingController.m7057f();
                            }
                            screenRecorderService.stopSelf();
                        }
                        break;
                    }
                    break;
                case "com.samsung.android.app.screenrecorder.ACTION_PIP":
                    Log.m7178d("ScreenRecorderController", "setAction: ACTION_PIP");
                    if (this.f13914Y) {
                        m7023l();
                        break;
                    }
                    break;
            }
        }
    }

    /* JADX INFO: renamed from: n */
    public final void m7025n(boolean z9) {
        Log.m7175a("ScreenRecorderController", "setCsCallStateEnabled: callEnabled is " + z9);
        ScreenRecorder screenRecorder = this.f13941m2;
        if (screenRecorder != null) {
            Log.m7175a("ScreenRecorder", "setCsCallStateEnabled: callEnabled is " + z9);
            screenRecorder.f14239n = z9;
            MP4Recorder mP4Recorder = screenRecorder.f14229d;
            if (mP4Recorder != null) {
                Log.m7178d("MP4Recorder", "setCsCallStateEnabled callEnabled:" + z9);
                mP4Recorder.f14329M = z9;
            }
        }
    }

    /* JADX INFO: renamed from: o */
    public final void m7026o(boolean z9) {
        Log.m7178d("ScreenRecorderController", "setDoNotDisturb() " + z9);
        NotificationManager notificationManager = (NotificationManager) this.f13918a.getSystemService("notification");
        if (z9) {
            notificationManager.setInterruptionFilter(2);
        } else {
            notificationManager.setInterruptionFilter(1);
        }
    }

    /* JADX INFO: renamed from: p */
    public final void m7027p(boolean z9) {
        Log.m7175a("ScreenRecorderController", "setPointerIconEnabled : " + z9);
        if (!z9) {
            SepWrapper.PointerIcon.m6662b(this.f13915Y2);
            if (this.f13921b3) {
                SepWrapper.InputManager.m6651c(this.f13913X2.f13419a, this.f13927e3);
                this.f13921b3 = false;
            }
            Bitmap bitmap = this.f13919a3;
            if (bitmap != null) {
                bitmap.recycle();
                return;
            }
            return;
        }
        this.f13915Y2 = SepWrapper.PointerIcon.m6661a();
        Drawable drawable = this.f13918a.getResources().getDrawable(R.drawable.hover_pointer, null);
        this.f13919a3 = Bitmap.createBitmap(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(this.f13919a3);
        drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        drawable.draw(canvas);
        PointerIcon pointerIconCreate = PointerIcon.create(this.f13919a3, 0.0f, 0.0f);
        this.f13917Z2 = pointerIconCreate;
        SepWrapper.PointerIcon.m6662b(pointerIconCreate);
        if (!this.f13917Z2.equals(SepWrapper.PointerIcon.m6661a()) || this.f13921b3) {
            return;
        }
        SepWrapper.InputManager.m6650b(this.f13913X2.f13419a, this.f13927e3);
        this.f13921b3 = true;
    }

    /* JADX INFO: renamed from: q */
    public final void m7028q(boolean z9) {
        Log.m7175a("ScreenRecorderController", "setPsCallStateEnabled: callEnabled is " + z9);
        ScreenRecorder screenRecorder = this.f13941m2;
        if (screenRecorder != null) {
            Log.m7175a("ScreenRecorder", "setPsCallStateEnabled: callEnabled is " + z9);
            screenRecorder.f14240o = z9;
            MP4Recorder mP4Recorder = screenRecorder.f14229d;
            if (mP4Recorder != null) {
                Log.m7178d("MP4Recorder", "setPsCallStateEnabled callEnabled:" + z9);
                mP4Recorder.f14330N = z9;
            }
        }
    }

    /* JADX INFO: renamed from: r */
    public final void m7029r(int i11) {
        ContextThemeWrapper contextThemeWrapper = this.f13918a;
        RecorderStatusManager recorderStatusManager = this.f13908U2;
        recorderStatusManager.getClass();
        Log.m7178d("RecorderStatusManager", "setRecorderStatus() : " + i11);
        recorderStatusManager.f13881d = i11;
        RecorderStatusManager.RecorderStatusManagerListener recorderStatusManagerListener = recorderStatusManager.f13882e;
        if (recorderStatusManagerListener != null) {
            recorderStatusManagerListener.mo7009a(contextThemeWrapper);
        }
    }

    /* JADX INFO: renamed from: s */
    public final void m7030s(int i11) {
        int i12;
        Log.m7178d("ScreenRecorderController", "showErrorToast:" + i11);
        if (i11 != -21138) {
            switch (i11) {
                case -50006:
                    i12 = R.string.cannot_record_not_enough_space;
                    break;
                case -50005:
                    i12 = R.string.cannot_record_while_using_samsung_dex;
                    break;
                case -50004:
                    i12 = R.string.unable_to_record_screen_due_to_security_policy;
                    break;
                default:
                    switch (i11) {
                        case -50002:
                            i12 = R.string.cannot_record_receiving_calls;
                            break;
                        case -50001:
                            i12 = R.string.cannot_record_during_calls;
                            break;
                        case -50000:
                            i12 = R.string.cannot_record_low_battery;
                            break;
                        default:
                            i12 = R.string.cannot_start_record_try_again;
                            break;
                    }
                    break;
            }
        } else {
            i12 = R.string.cannot_record_mic_in_use;
        }
        ContextThemeWrapper contextThemeWrapper = this.f13918a;
        Toast.makeText(contextThemeWrapper, contextThemeWrapper.getResources().getString(i12), 1).show();
    }

    /* JADX INFO: renamed from: t */
    public final void m7031t() {
        if (this.f13898M != null) {
            this.f13959v2.m7170a();
            try {
                this.f13898M.m7074d();
                this.f13898M.m7080j();
            } catch (Exception e2) {
                Log.m7176b("ScreenRecorderController", "showProfile, Exception occurred : " + e2);
            }
            this.f13909V1 = true;
        }
        this.f13933i2 = true;
        SmartCaptureSamsungAnalyticsUtils.m6195a("370", "3702");
    }

    /* JADX INFO: renamed from: u */
    public final void m7032u(RecordingStopReason recordingStopReason) {
        Log.m7178d("ScreenRecorderController", "showRecordingToast reason is " + recordingStopReason);
        String string = this.f13918a.getString(R.string.recording_saved);
        switch (C238721.f13980a[recordingStopReason.ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
                string = this.f13918a.getString(R.string.recording_saved);
                break;
            case 9:
                string = this.f13918a.getString(R.string.recording_saved_in_secure_folder);
                break;
            case 10:
                string = this.f13918a.getString(R.string.user_changed_recording_stopped_and_saved);
                break;
            case 11:
            case 12:
                string = this.f13918a.getString(R.string.not_enough_resources_to_record_video_try_again);
                break;
            case 13:
                string = this.f13918a.getString(R.string.not_enough_memory_to_record_video_and_saved);
                break;
            case 14:
            case 15:
                string = this.f13918a.getString(R.string.cannot_record_screen_title);
                break;
            case 16:
                string = this.f13918a.getString(R.string.not_enough_space_to_continue_recording_video_saved);
                break;
            case 17:
                string = this.f13918a.getString(R.string.recording_stopped_video_file_deleted_or_moved);
                break;
            case 18:
                string = this.f13918a.getString(R.string.no_data_recorded_or_saved);
                break;
            case 19:
                string = this.f13918a.getString(R.string.flex_mode_ended_recording_saved);
                break;
            case 20:
            case 21:
                string = this.f13918a.getString(R.string.recording_stopped_and_saved);
                break;
        }
        HashMap map = DeviceUtils.f12964a;
        if (Rune.f13071l && DeviceUtils.m6334q(this.f13918a) == 0 && !TentStateManager.m6373a(this.f13918a).f12988g) {
            Toast.makeText(this.f13918a.getApplicationContext(), string, 1).show();
            return;
        }
        if (ScreenRecorderUtils.m7200f() || ScreenRecorderUtils.m7206l()) {
            Toast.makeText(this.f13918a, string, 1).show();
            return;
        }
        Toast toastMakeText = Toast.makeText(this.f13918a, string, 1);
        SepWrapper.Toast.m6671a(toastMakeText);
        toastMakeText.show();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:48:0x0231  */
    /* JADX WARN: Code duplicated, block: B:75:0x03c8  */
    /* JADX INFO: renamed from: v */
    public final void m7033v() {
        C0099k c0099k;
        View viewInflate;
        View viewInflate2;
        C0099k c0099k2;
        int i11;
        String str;
        String str2;
        View view;
        C0099k c0099k3;
        Object obj;
        Object obj2;
        RecorderStatusManager recorderStatusManager;
        RadioButton radioButton;
        byte b9;
        boolean z9;
        GradientDrawable gradientDrawable;
        if (DeviceUtils.m6341t0()) {
            this.f13963z2 = DeviceUtils.m6334q(this.f13918a);
            Log.m7178d("ScreenRecorderController", "showSoundSettingSuggestionPopup, folderState = " + this.f13963z2 + " (1:Close, 0:Open)");
        } else {
            Log.m7178d("ScreenRecorderController", "showSoundSettingSuggestionPopup");
        }
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.f13918a);
        if (ScreenRecorderUtils.m7206l()) {
            C0099k c0099k4 = new C0099k(this.f13918a.createWindowContext(2038, null), R.style.RecorderDialogAlertTheme);
            viewInflate2 = layoutInflaterFrom.inflate(R.layout.sub_display_screen_recorder_sound_suggestion, (ViewGroup) null);
            c0099k2 = c0099k4;
        } else {
            boolean zM7200f = ScreenRecorderUtils.m7200f();
            int i12 = R.layout.screen_recorder_sound_suggestion_old;
            if (zM7200f) {
                c0099k = new C0099k(this.f13918a, R.style.RecorderDialogAlertTheme);
                if (Rune.f13006H0) {
                    i12 = R.layout.screen_recorder_sound_suggestion_new;
                }
                viewInflate = layoutInflaterFrom.inflate(i12, (ViewGroup) null);
            } else {
                c0099k = new C0099k(this.f13920b.getBaseContext(), R.style.RecorderDialogAlertTheme);
                if (Rune.f13006H0) {
                    i12 = R.layout.screen_recorder_sound_suggestion_new;
                }
                viewInflate = layoutInflaterFrom.inflate(i12, (ViewGroup) null);
            }
            viewInflate2 = viewInflate;
            c0099k2 = c0099k;
        }
        ((TextView) viewInflate2.findViewById(R.id.sound_suggestion_msg)).setText(this.f13911W2.m18524a(String.format(this.f13918a.getString(DeviceUtils.m6343u0() ? R.string.sound_setting_suggestion_msg_tablet_ps : R.string.sound_setting_suggestion_msg_ps), this.f13918a.getString(R.string.screen_recorder))));
        boolean zM7206l = ScreenRecorderUtils.m7206l();
        RecorderStatusManager recorderStatusManager2 = this.f13908U2;
        if (zM7206l || !Rune.f13006H0) {
            i11 = 2;
            RadioButton radioButton2 = (RadioButton) viewInflate2.findViewById(R.id.sound_suggestion_sound_type_mute_radio);
            RadioButton radioButton3 = (RadioButton) viewInflate2.findViewById(R.id.sound_suggestion_sound_type_media_radio);
            RadioButton radioButton4 = (RadioButton) viewInflate2.findViewById(R.id.sound_suggestion_sound_type_all_radio);
            if (ScreenRecorderUtils.m7206l()) {
                Resources resources = this.f13918a.getResources();
                float f11 = resources.getConfiguration().fontScale;
                TextView textView = (TextView) viewInflate2.findViewById(R.id.sound_suggestion_msg);
                TextView textView2 = (TextView) viewInflate2.findViewById(R.id.sound_suggestion_radio_title);
                RadioButton radioButton5 = (RadioButton) viewInflate2.findViewById(R.id.sound_suggestion_sound_type_mute_radio);
                RadioButton radioButton6 = (RadioButton) viewInflate2.findViewById(R.id.sound_suggestion_sound_type_media_radio);
                c0099k3 = c0099k2;
                RadioButton radioButton7 = (RadioButton) viewInflate2.findViewById(R.id.sound_suggestion_sound_type_all_radio);
                recorderStatusManager = recorderStatusManager2;
                SwitchCompat switchCompat = (SwitchCompat) viewInflate2.findViewById(R.id.screen_recorder_show_taps_switch);
                view = viewInflate2;
                int dimensionPixelOffset = resources.getDimensionPixelOffset(R.dimen.screen_recorder_sound_suggestion_msg_text_size);
                obj2 = "all_sounds_with_mic";
                int dimensionPixelOffset2 = resources.getDimensionPixelOffset(R.dimen.screen_recorder_sound_suggestion_radio_title_text_size);
                obj = "mute";
                str = "media_sound";
                int dimensionPixelOffset3 = resources.getDimensionPixelOffset(R.dimen.screen_recorder_sound_suggestion_radio_text_size);
                str2 = "record_sound";
                int dimensionPixelOffset4 = resources.getDimensionPixelOffset(R.dimen.screen_recorder_sound_suggestion_radio_text_size);
                int dimensionPixelOffset5 = resources.getDimensionPixelOffset(R.dimen.screen_recorder_sound_suggestion_radio_text_size);
                radioButton = radioButton4;
                int dimensionPixelOffset6 = resources.getDimensionPixelOffset(R.dimen.screen_recorder_sound_suggestion_show_taps_text_size);
                if (f11 > 1.3f) {
                    double dCeil = Math.ceil(dimensionPixelOffset / f11);
                    double d11 = 1.3f;
                    textView.setTextSize(0, (float) Math.floor(dCeil * d11));
                    textView2.setTextSize(0, (float) Math.floor(Math.ceil(dimensionPixelOffset2 / f11) * d11));
                    radioButton5.setTextSize(0, (float) Math.floor(Math.ceil(dimensionPixelOffset3 / f11) * d11));
                    radioButton6.setTextSize(0, (float) Math.floor(Math.ceil(dimensionPixelOffset4 / f11) * d11));
                    radioButton7.setTextSize(0, (float) Math.floor(Math.ceil(dimensionPixelOffset5 / f11) * d11));
                    switchCompat.setTextSize(0, (float) Math.floor(Math.ceil(dimensionPixelOffset6 / f11) * d11));
                }
            } else {
                str = "media_sound";
                str2 = "record_sound";
                view = viewInflate2;
                c0099k3 = c0099k2;
                obj = "mute";
                obj2 = "all_sounds_with_mic";
                recorderStatusManager = recorderStatusManager2;
                radioButton = radioButton4;
            }
            View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.samsung.android.app.smartcapture.screenrecorder.ScreenRecorderController.14
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    int id2 = view2.getId();
                    ScreenRecorderController screenRecorderController = ScreenRecorderController.this;
                    if (id2 == R.id.sound_suggestion_sound_type_mute_radio) {
                        screenRecorderController.f13937k2.m7194g(screenRecorderController.f13918a, "record_sound", "mute");
                    } else if (id2 == R.id.sound_suggestion_sound_type_media_radio) {
                        screenRecorderController.f13937k2.m7194g(screenRecorderController.f13918a, "record_sound", "media_sound");
                    } else if (id2 == R.id.sound_suggestion_sound_type_all_radio) {
                        screenRecorderController.f13937k2.m7194g(screenRecorderController.f13918a, "record_sound", "all_sounds_with_mic");
                    }
                }
            };
            radioButton2.setOnClickListener(onClickListener);
            radioButton3.setOnClickListener(onClickListener);
            RadioButton radioButton8 = radioButton;
            radioButton8.setOnClickListener(onClickListener);
            String str3 = str;
            String strM7191d = this.f13937k2.m7191d(this.f13918a, str2, str3);
            strM7191d.getClass();
            switch (strM7191d.hashCode()) {
                case -394058421:
                    if (!strM7191d.equals(obj2)) {
                        b9 = -1;
                    } else {
                        b9 = 0;
                    }
                    break;
                case 3363353:
                    if (!strM7191d.equals(obj)) {
                        b9 = -1;
                    } else {
                        b9 = 1;
                    }
                    break;
                case 5382388:
                    if (!strM7191d.equals(str3)) {
                        b9 = -1;
                    } else {
                        b9 = 2;
                    }
                    break;
                default:
                    b9 = -1;
                    break;
            }
            switch (b9) {
                case 0:
                    z9 = false;
                    radioButton2.setChecked(false);
                    radioButton3.setChecked(false);
                    radioButton8.setChecked(true);
                    break;
                case 1:
                    z9 = false;
                    radioButton2.setChecked(true);
                    radioButton3.setChecked(false);
                    radioButton8.setChecked(false);
                    break;
                case 2:
                    z9 = false;
                    radioButton2.setChecked(false);
                    radioButton3.setChecked(true);
                    radioButton8.setChecked(false);
                    break;
                default:
                    z9 = false;
                    break;
            }
            recorderStatusManager.m7008c(RecorderStatusManager.RecordingType.TYPE_FULLSCREEN);
        } else {
            final EnhancedRadioButton enhancedRadioButton = (EnhancedRadioButton) viewInflate2.findViewById(R.id.radio_button_full_screen);
            final EnhancedRadioButton enhancedRadioButton2 = (EnhancedRadioButton) viewInflate2.findViewById(R.id.radio_button_partial_screen);
            final SwitchCompat switchCompat2 = (SwitchCompat) viewInflate2.findViewById(R.id.screen_recorder_flex_mode_switch);
            i11 = 2;
            Resources resources2 = this.f13918a.getResources();
            if (DeviceUtils.m6298W(this.f13918a)) {
                enhancedRadioButton.setImage(R.drawable.fullscreen_area_radio_image_fold_main);
                enhancedRadioButton.setImageWidth(resources2.getDimensionPixelSize(R.dimen.record_area_radio_image_width_fold_main));
                enhancedRadioButton2.setImageWidth(resources2.getDimensionPixelSize(R.dimen.record_area_radio_image_width_fold_main));
                enhancedRadioButton2.f14486n2.setPadding(resources2.getDimensionPixelSize(R.dimen.partial_screen_radio_image_padding_left_fold_main), resources2.getDimensionPixelSize(R.dimen.partial_screen_radio_image_padding_top), resources2.getDimensionPixelSize(R.dimen.partial_screen_radio_image_padding_right), resources2.getDimensionPixelSize(R.dimen.partial_screen_radio_image_padding_bottom));
            } else if (DeviceUtils.m6343u0() || DeviceUtils.m6291P()) {
                enhancedRadioButton.setImage(R.drawable.fullscreen_area_radio_image_tablet);
                int dimensionPixelSize = resources2.getDimensionPixelSize(R.dimen.record_area_radio_image_width_tablet);
                int dimensionPixelSize2 = resources2.getDimensionPixelSize(R.dimen.record_area_radio_image_height_tablet);
                ImageView imageView = enhancedRadioButton.f14486n2;
                ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
                layoutParams.width = dimensionPixelSize;
                layoutParams.height = dimensionPixelSize2;
                imageView.setLayoutParams(layoutParams);
                enhancedRadioButton2.setImage(R.drawable.partial_area_radio_image_tablet);
                int dimensionPixelSize3 = resources2.getDimensionPixelSize(R.dimen.record_area_radio_image_width_tablet);
                int dimensionPixelSize4 = resources2.getDimensionPixelSize(R.dimen.record_area_radio_image_height_tablet);
                ImageView imageView2 = enhancedRadioButton2.f14486n2;
                ViewGroup.LayoutParams layoutParams2 = imageView2.getLayoutParams();
                layoutParams2.width = dimensionPixelSize3;
                layoutParams2.height = dimensionPixelSize4;
                imageView2.setLayoutParams(layoutParams2);
            } else {
                enhancedRadioButton2.f14486n2.setPadding(resources2.getDimensionPixelSize(R.dimen.partial_screen_radio_image_padding_left), resources2.getDimensionPixelSize(R.dimen.partial_screen_radio_image_padding_top), resources2.getDimensionPixelSize(R.dimen.partial_screen_radio_image_padding_right), resources2.getDimensionPixelSize(R.dimen.partial_screen_radio_image_padding_bottom));
            }
            View.OnClickListener onClickListener2 = new View.OnClickListener() { // from class: com.samsung.android.app.smartcapture.screenrecorder.ScreenRecorderController.15
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    ScreenRecorderController screenRecorderController = ScreenRecorderController.this;
                    RecorderStatusManager recorderStatusManager3 = screenRecorderController.f13908U2;
                    int id2 = view2.getId();
                    SwitchCompat switchCompat3 = switchCompat2;
                    EnhancedRadioButton enhancedRadioButton3 = enhancedRadioButton2;
                    EnhancedRadioButton enhancedRadioButton4 = enhancedRadioButton;
                    if (id2 == R.id.radio_button_full_screen) {
                        recorderStatusManager3.m7008c(RecorderStatusManager.RecordingType.TYPE_FULLSCREEN);
                        screenRecorderController.f13937k2.m7194g(screenRecorderController.f13918a, "record_area", "record_area_full");
                        enhancedRadioButton4.setScreenButtonSelectedState(true);
                        enhancedRadioButton3.setScreenButtonSelectedState(false);
                        switchCompat3.setEnabled(true);
                        SmartCaptureSamsungAnalyticsUtils.m6198d(screenRecorderController.f13918a, "5002", "Full screen");
                        SmartCaptureSamsungAnalyticsUtils.m6196b("500", "5012", "Full screen");
                        return;
                    }
                    if (id2 == R.id.radio_button_partial_screen) {
                        recorderStatusManager3.m7008c(RecorderStatusManager.RecordingType.TYPE_PARTIAL);
                        screenRecorderController.f13937k2.m7194g(screenRecorderController.f13918a, "record_area", "record_area_partial");
                        enhancedRadioButton4.setScreenButtonSelectedState(false);
                        enhancedRadioButton3.setScreenButtonSelectedState(true);
                        switchCompat3.setEnabled(false);
                        SmartCaptureSamsungAnalyticsUtils.m6198d(screenRecorderController.f13918a, "5002", "Partial screen");
                        SmartCaptureSamsungAnalyticsUtils.m6196b("500", "5012", "Partial screen");
                    }
                }
            };
            enhancedRadioButton.setOnClickListener(onClickListener2);
            enhancedRadioButton2.setOnClickListener(onClickListener2);
            String strM7191d2 = this.f13937k2.m7191d(this.f13918a, "record_area", "record_area_full");
            strM7191d2.getClass();
            if (strM7191d2.equals("record_area_full")) {
                enhancedRadioButton.setScreenButtonSelectedState(true);
                recorderStatusManager2.m7008c(RecorderStatusManager.RecordingType.TYPE_FULLSCREEN);
            } else if (strM7191d2.equals("record_area_partial")) {
                enhancedRadioButton2.setScreenButtonSelectedState(true);
                recorderStatusManager2.m7008c(RecorderStatusManager.RecordingType.TYPE_PARTIAL);
                switchCompat2.setEnabled(false);
            }
            EnhancedRadioButton enhancedRadioButton3 = (EnhancedRadioButton) viewInflate2.findViewById(R.id.radio_button_sound_none);
            EnhancedRadioButton enhancedRadioButton4 = (EnhancedRadioButton) viewInflate2.findViewById(R.id.radio_button_sound_media);
            EnhancedRadioButton enhancedRadioButton5 = (EnhancedRadioButton) viewInflate2.findViewById(R.id.radio_button_sound_all);
            ViewOnClickListenerC0262e viewOnClickListenerC0262e = new ViewOnClickListenerC0262e(this, enhancedRadioButton3, enhancedRadioButton4, enhancedRadioButton5, 2);
            enhancedRadioButton3.setOnClickListener(viewOnClickListenerC0262e);
            enhancedRadioButton4.setOnClickListener(viewOnClickListenerC0262e);
            enhancedRadioButton5.setOnClickListener(viewOnClickListenerC0262e);
            String strM7191d3 = this.f13937k2.m7191d(this.f13918a, "record_sound", "media_sound");
            strM7191d3.getClass();
            switch (strM7191d3) {
                case "all_sounds_with_mic":
                    enhancedRadioButton3.setSoundButtonSelectedState(false);
                    enhancedRadioButton4.setSoundButtonSelectedState(false);
                    enhancedRadioButton5.setSoundButtonSelectedState(true);
                    break;
                case "mute":
                    enhancedRadioButton3.setSoundButtonSelectedState(true);
                    enhancedRadioButton4.setSoundButtonSelectedState(false);
                    enhancedRadioButton5.setSoundButtonSelectedState(false);
                    break;
                case "media_sound":
                    enhancedRadioButton3.setSoundButtonSelectedState(false);
                    enhancedRadioButton4.setSoundButtonSelectedState(true);
                    enhancedRadioButton5.setSoundButtonSelectedState(false);
                    break;
            }
            view = viewInflate2;
            c0099k3 = c0099k2;
            z9 = false;
        }
        ScreenRecorderSharePreference screenRecorderSharePreference = ScreenRecorderSharePreference.f14444c;
        boolean zM7189b = screenRecorderSharePreference.m7189b(this.f13918a, "show_taps_and_touches", z9);
        View view2 = view;
        SwitchCompat switchCompat3 = (SwitchCompat) view2.findViewById(R.id.screen_recorder_show_taps_switch);
        if (ScreenRecorderUtils.m7206l()) {
            switchCompat3.setTrackResource(R.drawable.switch_track_drawable);
            int color = this.f13918a.getResources().getColor(R.color.screen_recorder_sound_setting_suggestion_sub_display_color);
            Drawable.ConstantState constantState = switchCompat3.f1142a.getConstantState();
            if (constantState != null) {
                Drawable drawable = ((DrawableContainer.DrawableContainerState) constantState).getChildren()[i11];
                if ((drawable instanceof LayerDrawable) && (gradientDrawable = (GradientDrawable) ((LayerDrawable) drawable).findDrawableByLayerId(R.id.sesl_switch_thumb_on)) != null) {
                    gradientDrawable.setStroke(4, color);
                }
            }
        }
        switchCompat3.setChecked(zM7189b);
        final int i13 = 0;
        switchCompat3.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener(this) { // from class: lj.e

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ ScreenRecorderController f29353b;

            {
                this.f29353b = this;
            }

            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
                switch (i13) {
                    case 0:
                        ScreenRecorderSharePreference screenRecorderSharePreference2 = ScreenRecorderSharePreference.f14444c;
                        ScreenRecorderController screenRecorderController = this.f29353b;
                        screenRecorderSharePreference2.m7192e(screenRecorderController.f13918a, "show_taps_and_touches", z11);
                        SmartCaptureSamsungAnalyticsUtils.m6199e(screenRecorderController.f13918a, "5001", z11);
                        SmartCaptureSamsungAnalyticsUtils.m6196b("500", "5011", z11 ? "1" : "0");
                        break;
                    default:
                        ScreenRecorderSharePreference screenRecorderSharePreference3 = ScreenRecorderSharePreference.f14444c;
                        ScreenRecorderController screenRecorderController2 = this.f29353b;
                        screenRecorderSharePreference3.m7192e(screenRecorderController2.f13918a, "record_top_flex_mode", z11);
                        SmartCaptureSamsungAnalyticsUtils.m6195a("500", "5016");
                        SmartCaptureSamsungAnalyticsUtils.m6199e(screenRecorderController2.f13918a, "5004", z11);
                        break;
                }
            }
        });
        switchCompat3.setAccessibilityDelegate(new View.AccessibilityDelegate() { // from class: com.samsung.android.app.smartcapture.screenrecorder.ScreenRecorderController.13
            @Override // android.view.View.AccessibilityDelegate
            public final void onInitializeAccessibilityNodeInfo(View view3, AccessibilityNodeInfo accessibilityNodeInfo) {
                super.onInitializeAccessibilityNodeInfo(view3, accessibilityNodeInfo);
                accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, ScreenRecorderController.this.f13918a.getResources().getString(R.string.talkback_activate)));
            }
        });
        MultiWindowManagerReflection multiWindowManagerReflection = new MultiWindowManagerReflection();
        if (multiWindowManagerReflection.m6588q()) {
            final int i14 = 1;
            this.f13906S2 = true;
            boolean zM7189b2 = screenRecorderSharePreference.m7189b(this.f13918a, "record_top_flex_mode", true);
            SwitchCompat switchCompat4 = (SwitchCompat) view2.findViewById(R.id.screen_recorder_flex_mode_switch);
            switchCompat4.setVisibility(0);
            switchCompat4.setChecked(zM7189b2);
            switchCompat4.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener(this) { // from class: lj.e

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ ScreenRecorderController f29353b;

                {
                    this.f29353b = this;
                }

                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
                    switch (i14) {
                        case 0:
                            ScreenRecorderSharePreference screenRecorderSharePreference2 = ScreenRecorderSharePreference.f14444c;
                            ScreenRecorderController screenRecorderController = this.f29353b;
                            screenRecorderSharePreference2.m7192e(screenRecorderController.f13918a, "show_taps_and_touches", z11);
                            SmartCaptureSamsungAnalyticsUtils.m6199e(screenRecorderController.f13918a, "5001", z11);
                            SmartCaptureSamsungAnalyticsUtils.m6196b("500", "5011", z11 ? "1" : "0");
                            break;
                        default:
                            ScreenRecorderSharePreference screenRecorderSharePreference3 = ScreenRecorderSharePreference.f14444c;
                            ScreenRecorderController screenRecorderController2 = this.f29353b;
                            screenRecorderSharePreference3.m7192e(screenRecorderController2.f13918a, "record_top_flex_mode", z11);
                            SmartCaptureSamsungAnalyticsUtils.m6195a("500", "5016");
                            SmartCaptureSamsungAnalyticsUtils.m6199e(screenRecorderController2.f13918a, "5004", z11);
                            break;
                    }
                }
            });
        }
        String str4 = String.format(this.f13918a.getString(R.string.sound_setting_suggestion_title_ps), this.f13918a.getString(R.string.screen_recorder));
        String strM18524a = this.f13911W2.m18524a(str4);
        C0099k c0099k5 = c0099k3;
        C5936f c5936f = (C5936f) c0099k5.f268c;
        c5936f.f26597d = strM18524a;
        c5936f.f26609p = view2;
        DialogInterfaceOnClickListenerC6740a dialogInterfaceOnClickListenerC6740a = new DialogInterfaceOnClickListenerC6740a(this, i11);
        c5936f.f26602i = c5936f.f26594a.getText(R.string.cancel);
        c5936f.f26603j = dialogInterfaceOnClickListenerC6740a;
        c0099k5.m329z(R.string.sound_setting_suggestion_btn_start_recording, null);
        DialogInterfaceC5952n dialogInterfaceC5952nM322s = c0099k5.m322s();
        this.f13886C2 = dialogInterfaceC5952nM322s;
        dialogInterfaceC5952nM322s.f26732a.f26679E = true;
        dialogInterfaceC5952nM322s.setOnShowListener(new DialogInterfaceOnShowListenerC0249g(1, this, multiWindowManagerReflection));
        this.f13886C2.getWindow().setType(2038);
        WindowManager.LayoutParams attributes = this.f13886C2.getWindow().getAttributes();
        attributes.setFitInsetsIgnoringVisibility(true);
        this.f13886C2.getWindow().setAttributes(attributes);
        this.f13886C2.show();
        if (ScreenRecorderUtils.m7206l()) {
            DeviceUtils.m6349x0(this.f13918a, this.f13911W2.m18524a(str4));
        }
        this.f13886C2.setOnCancelListener(new DialogInterfaceOnCancelListenerC6745f(this));
    }

    /* JADX INFO: renamed from: w */
    public final void m7034w(boolean z9) {
        Log.m7178d("ScreenRecorderController", "showTapsAndTouches : " + z9);
        try {
            ReflectionUtils.m6593b((InputManager) this.f13918a.getSystemService("input"), null, "setShowAllTouches", Boolean.valueOf(z9));
        } catch (ClassNotFoundException | IllegalAccessException | NoSuchMethodException | InvocationTargetException e2) {
            Log.m7175a("ScreenRecorderController", e2.getMessage());
        }
    }

    /* JADX WARN: Code duplicated, block: B:9:0x003f  */
    /* JADX INFO: renamed from: x */
    public final void m7035x() {
        Log.m7178d("ScreenRecorderController", "startCountDownTimer()");
        if (ScreenRecorderUtils.m7203i()) {
            Rect rectM19436b = AbstractC10177l0.m19436b(this.f13891H.m7053b().getF14037H2());
            Point pointM7218b = this.f13926e.m7218b();
            if (pointM7218b.x >= rectM19436b.width() || pointM7218b.y >= rectM19436b.height()) {
                this.f13926e.m7217a();
            } else {
                this.f13926e.m7221e(rectM19436b.centerX(), rectM19436b.centerY());
            }
        } else {
            this.f13926e.m7217a();
        }
        this.f13951r2 = 300;
        this.f13954s2 = new Timer();
        TimerTask timerTask = new TimerTask() { // from class: com.samsung.android.app.smartcapture.screenrecorder.ScreenRecorderController.17
            @Override // java.util.TimerTask, java.lang.Runnable
            public final void run() {
                ScreenRecorderController screenRecorderController = ScreenRecorderController.this;
                CountdownView countdownView = screenRecorderController.f13926e;
                int i11 = screenRecorderController.f13951r2;
                ProgressBar progressBar = countdownView.f14472f;
                if (progressBar == null) {
                    AbstractC6405j.m14283k("countdownProgressBar");
                    throw null;
                }
                progressBar.setProgress(i11);
                screenRecorderController.f13951r2--;
            }
        };
        this.f13956t2 = timerTask;
        this.f13954s2.schedule(timerTask, 0L, 10L);
        CountDownTimer countDownTimer = new CountDownTimer() { // from class: com.samsung.android.app.smartcapture.screenrecorder.ScreenRecorderController.18
            @Override // android.os.CountDownTimer
            public final void onFinish() {
                ScreenRecorderController screenRecorderController = ScreenRecorderController.this;
                ScreenRecorderUtils.m7208n(screenRecorderController.f13918a, ScreenRecorderUtils.SoundType.RECORDING_START);
                Timer timer = screenRecorderController.f13954s2;
                if (timer != null) {
                    timer.cancel();
                    screenRecorderController.f13954s2 = null;
                }
                TimerTask timerTask2 = screenRecorderController.f13956t2;
                if (timerTask2 != null) {
                    timerTask2.cancel();
                    screenRecorderController.f13956t2 = null;
                }
                CountdownView countdownView = screenRecorderController.f13926e;
                if (countdownView != null) {
                    countdownView.m7220d();
                }
                if (ScreenRecorderUtils.m7202h()) {
                    FloatingButtonView floatingButtonView = screenRecorderController.f13928f;
                    if (!floatingButtonView.f14515K2) {
                        floatingButtonView.m7247k(false);
                    }
                    screenRecorderController.f13928f.m7229D(false);
                } else if (ScreenRecorderUtils.m7203i()) {
                    PartialRecordingController partialRecordingController = screenRecorderController.f13891H;
                    FrameLayout frameLayout = partialRecordingController.m7053b().f14053j2;
                    if (frameLayout == null) {
                        AbstractC6405j.m14283k("recordingToolbarContainer");
                        throw null;
                    }
                    frameLayout.setVisibility(0);
                    partialRecordingController.m7062k(0);
                    partialRecordingController.m7053b().f14036H.setAlpha(1.0f);
                    partialRecordingController.m7061j();
                }
                screenRecorderController.m7036y();
                screenRecorderController.f13958u2 = null;
            }

            @Override // android.os.CountDownTimer
            public final void onTick(long j11) {
                final CountdownView countdownView = ScreenRecorderController.this.f13926e;
                final int i11 = ((int) (j11 / 1000)) + 1;
                if (i11 == 3) {
                    View view = countdownView.f14470d;
                    if (view == null) {
                        AbstractC6405j.m14283k("countdownLayout");
                        throw null;
                    }
                    view.setVisibility(0);
                    ScaleAnimation scaleAnimation = new ScaleAnimation(0.97f, 1.0f, 0.97f, 1.0f, 1, 0.5f, 1, 0.5f);
                    scaleAnimation.setDuration(300L);
                    AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
                    alphaAnimation.setDuration(300L);
                    AnimationSet animationSet = new AnimationSet(true);
                    animationSet.addAnimation(scaleAnimation);
                    animationSet.addAnimation(alphaAnimation);
                    if (ScreenRecorderUtils.m7202h()) {
                        View view2 = countdownView.f14476j;
                        if (view2 == null) {
                            AbstractC6405j.m14283k("backgroundDim");
                            throw null;
                        }
                        view2.setVisibility(0);
                        View view3 = countdownView.f14476j;
                        if (view3 == null) {
                            AbstractC6405j.m14283k("backgroundDim");
                            throw null;
                        }
                        view3.startAnimation(alphaAnimation);
                    }
                    ProgressBar progressBar = countdownView.f14472f;
                    if (progressBar == null) {
                        AbstractC6405j.m14283k("countdownProgressBar");
                        throw null;
                    }
                    progressBar.startAnimation(animationSet);
                    Button button = countdownView.f14474h;
                    if (button == null) {
                        AbstractC6405j.m14283k("skipCountdownButton");
                        throw null;
                    }
                    button.startAnimation(animationSet);
                }
                TextView textView = countdownView.f14471e;
                if (textView == null) {
                    AbstractC6405j.m14283k("countdownText");
                    throw null;
                }
                textView.setText(String.valueOf(i11));
                TextView textView2 = countdownView.f14471e;
                if (textView2 == null) {
                    AbstractC6405j.m14283k("countdownText");
                    throw null;
                }
                textView2.setVisibility(0);
                ScaleAnimation scaleAnimation2 = new ScaleAnimation(1.5f, 1.0f, 1.5f, 1.0f, 1, 0.5f, 1, 0.5f);
                scaleAnimation2.setDuration(500L);
                scaleAnimation2.setFillAfter(false);
                scaleAnimation2.setAnimationListener(new Animation.AnimationListener() { // from class: com.samsung.android.app.smartcapture.screenrecorder.view.CountdownView$startCountDownAnimation$scaleAnimation$1$1
                    @Override // android.view.animation.Animation.AnimationListener
                    public final void onAnimationEnd(Animation animation) {
                        AbstractC6405j.m14278f(animation, "animation");
                        int i12 = CountdownView.f14466q;
                        CountdownView countdownView2 = countdownView;
                        countdownView2.getClass();
                        if (i11 == 1) {
                            AlphaAnimation alphaAnimation2 = new AlphaAnimation(1.0f, 0.0f);
                            alphaAnimation2.setDuration(150L);
                            alphaAnimation2.setStartOffset(350L);
                            View view4 = countdownView2.f14470d;
                            if (view4 != null) {
                                view4.startAnimation(alphaAnimation2);
                                return;
                            } else {
                                AbstractC6405j.m14283k("countdownLayout");
                                throw null;
                            }
                        }
                        ScaleAnimation scaleAnimation3 = new ScaleAnimation(1.0f, 0.9f, 1.0f, 0.9f, 1, 0.5f, 1, 0.5f);
                        scaleAnimation3.setDuration(500L);
                        AlphaAnimation alphaAnimation3 = new AlphaAnimation(1.0f, 0.0f);
                        alphaAnimation3.setDuration(500L);
                        AnimationSet animationSet2 = new AnimationSet(true);
                        animationSet2.addAnimation(scaleAnimation3);
                        animationSet2.addAnimation(alphaAnimation3);
                        animationSet2.setInterpolator(new SineIn90());
                        TextView textView3 = countdownView2.f14471e;
                        if (textView3 != null) {
                            textView3.startAnimation(animationSet2);
                        } else {
                            AbstractC6405j.m14283k("countdownText");
                            throw null;
                        }
                    }

                    @Override // android.view.animation.Animation.AnimationListener
                    public final void onAnimationRepeat(Animation animation) {
                        AbstractC6405j.m14278f(animation, "animation");
                    }

                    @Override // android.view.animation.Animation.AnimationListener
                    public final void onAnimationStart(Animation animation) {
                        AbstractC6405j.m14278f(animation, "animation");
                    }
                });
                AlphaAnimation alphaAnimation2 = new AlphaAnimation(0.0f, 1.0f);
                alphaAnimation2.setDuration(500L);
                AnimationSet animationSet2 = new AnimationSet(false);
                animationSet2.addAnimation(scaleAnimation2);
                animationSet2.addAnimation(alphaAnimation2);
                TextView textView3 = countdownView.f14471e;
                if (textView3 == null) {
                    AbstractC6405j.m14283k("countdownText");
                    throw null;
                }
                textView3.startAnimation(animationSet2);
                ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(50, 0);
                valueAnimatorOfInt.setDuration(500L);
                valueAnimatorOfInt.setInterpolator(new PathInterpolator(0.22f, 0.25f, 0.0f, 1.0f));
                valueAnimatorOfInt.addUpdateListener(new C0332s(16, countdownView));
                valueAnimatorOfInt.start();
            }
        };
        this.f13958u2 = countDownTimer;
        countDownTimer.start();
    }

    /* JADX INFO: renamed from: y */
    public final void m7036y() {
        Log.m7175a("ScreenRecorderController", "startRecording");
        HandlerThread handlerThread = new HandlerThread("ScreenRecorder StartThread");
        this.f13900N2 = handlerThread;
        handlerThread.start();
        Handler handler = new Handler(this.f13900N2.getLooper());
        this.f13901O2 = handler;
        handler.post(new RunnableC6743d(this, 0));
    }

    /* JADX INFO: renamed from: z */
    public final void m7037z() {
        Intent intent = new Intent(this.f13918a, (Class<?>) ScreenRecorderService.class);
        intent.setAction("com.samsung.android.app.screenrecorder.ACTION_STOP");
        intent.putExtra("Way to stop", "Notification");
        ContextThemeWrapper contextThemeWrapper = this.f13918a;
        ScreenRecorderNotification.m6551a(contextThemeWrapper);
        C6030g c6030g = new C6030g(contextThemeWrapper, "CHANNEL_ID_RECORDING_SCREEN");
        c6030g.f26959h = 2;
        c6030g.f26965n = "navigation";
        c6030g.f26969r.icon = m7018g() ? R.drawable.screen_recorder_stat_notify_recording_anim : R.drawable.notify_recording_screen_progress;
        c6030g.f26956e = C6030g.m13846b(ScreenRecorderUtils.m7206l() ? this.f13918a.getResources().getString(R.string.notification_screen_recording) : this.f13918a.getResources().getString(R.string.notification_tap_here_to_stop));
        c6030g.f26957f = C6030g.m13846b(ScreenRecorderUtils.m7197c(0));
        c6030g.f26964m = true;
        c6030g.f26960i = true;
        c6030g.f26962k = "screen_recorder_group_key";
        c6030g.m13848c(2);
        c6030g.m13848c(8);
        this.f13960w2 = c6030g;
        if (!ScreenRecorderUtils.m7206l()) {
            this.f13960w2.f26958g = PendingIntent.getService(this.f13918a, 0, intent, 201326592);
        }
        Notification notificationM13847a = this.f13960w2.m13847a();
        this.f13961x2 = notificationM13847a;
        notificationM13847a.extras.putCharSequence("android.substName", this.f13918a.getResources().getString(R.string.screen_recorder));
        this.f13920b.startForeground(1332, this.f13961x2);
    }
}
