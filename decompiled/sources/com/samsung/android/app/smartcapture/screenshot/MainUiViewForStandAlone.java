package com.samsung.android.app.smartcapture.screenshot;

import android.animation.ValueAnimator;
import android.app.ActivityManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.ColorSpace;
import android.graphics.Point;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.provider.Settings;
import android.util.DisplayMetrics;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityManager;
import android.view.animation.AlphaAnimation;
import android.view.animation.PathInterpolator;
import android.view.animation.ScaleAnimation;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.core.widget.RunnableC0315g;
import bh.ViewOnClickListenerC1132b;
import com.samsung.android.app.C2115b;
import com.samsung.android.app.sdk.deepsky.objectcapture.p056ui.C2157e;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.baseutil.analytics.SmartCaptureSamsungAnalyticsUtils;
import com.samsung.android.app.smartcapture.baseutil.captureplugin.CapturePluginManager;
import com.samsung.android.app.smartcapture.baseutil.developermenu.ConfigurationRepository;
import com.samsung.android.app.smartcapture.baseutil.device.AnimationUtils;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import com.samsung.android.app.smartcapture.baseutil.device.DexUtils;
import com.samsung.android.app.smartcapture.baseutil.feature.FeatureUtils;
import com.samsung.android.app.smartcapture.baseutil.feature.Rune;
import com.samsung.android.app.smartcapture.baseutil.file.FileUtils;
import com.samsung.android.app.smartcapture.baseutil.file.MediaUtils;
import com.samsung.android.app.smartcapture.baseutil.image.FileSaveTask;
import com.samsung.android.app.smartcapture.baseutil.image.ImageFileManager;
import com.samsung.android.app.smartcapture.baseutil.image.ImageUtils;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import com.samsung.android.app.smartcapture.baseutil.notification.BaseNotification;
import com.samsung.android.app.smartcapture.baseutil.notification.ScreenshotNotification;
import com.samsung.android.app.smartcapture.baseutil.pkg.PackageUtils;
import com.samsung.android.app.smartcapture.baseutil.reflections.MultiWindowManagerReflection;
import com.samsung.android.app.smartcapture.baseutil.scrollcapture.util.GlobalScreenshotFileManager;
import com.samsung.android.app.smartcapture.baseutil.scrollcapture.util.SamsungAnalyticsUtils;
import com.samsung.android.app.smartcapture.baseutil.sep.SepWrapper;
import com.samsung.android.app.smartcapture.baseutil.setting.GlobalScreenshotParams;
import com.samsung.android.app.smartcapture.baseutil.view.CaptureUtils;
import com.samsung.android.app.smartcapture.baseutil.view.CustomToast;
import com.samsung.android.app.smartcapture.baseutil.view.NavigationBarUtils;
import com.samsung.android.app.smartcapture.baseutil.view.RevealImageView;
import com.samsung.android.app.smartcapture.baseutil.view.StatusBarUtils;
import com.samsung.android.app.smartcapture.baseutil.view.ViewHelper;
import com.samsung.android.app.smartcapture.screenshot.assistcontent.AssistContentUpdater;
import com.samsung.android.app.smartcapture.screenshot.debug.ScrollInfoView;
import com.samsung.android.app.smartcapture.screenshot.fragment.ServiceFragment;
import com.samsung.android.app.smartcapture.screenshot.scroll.ScrollAreaDetectListener;
import com.samsung.android.app.smartcapture.screenshot.scroll.ScrollCaptureComposer;
import com.samsung.android.app.smartcapture.screenshot.scroll.ScrollCaptureManager;
import com.samsung.android.app.smartcapture.screenshot.scroll.ScrollableViewDetector;
import com.samsung.android.app.smartcapture.screenshot.scroll.model.ComposeResult;
import com.samsung.android.app.smartcapture.screenshot.scroll.model.DetectionResult;
import com.samsung.android.app.smartcapture.screenshot.scroll.model.ScrollInfo;
import com.samsung.android.app.smartcapture.screenshot.tagservice.TagServiceController;
import com.samsung.android.app.smartcapture.screenshot.textextraction.ScreenAiDelegate;
import com.samsung.android.app.smartcapture.screenshot.textextraction.TextExtractionTaskExecutor;
import com.samsung.android.app.smartcapture.screenshot.toolbar.ImagePreparer;
import com.samsung.android.app.smartcapture.screenshot.toolbar.OnToolbarButtonClickListener;
import com.samsung.android.app.smartcapture.screenshot.toolbar.OnToolbarOperateListener;
import com.samsung.android.app.smartcapture.screenshot.toolbar.ToolbarAnimator;
import com.samsung.android.app.smartcapture.screenshot.toolbar.VisionTextBackgroundView;
import com.samsung.android.app.smartcapture.screenshot.toolbar.controller.ScreenshotToolbarContainerController;
import com.samsung.android.app.smartcapture.solution.scheduling.OnDemandScreenshotWorker;
import com.samsung.android.app.smartcapture.toolbar.view.ToolbarHelper;
import com.samsung.android.livetranslation.text.RunnableC2794a;
import com.samsung.android.sdk.scs.p071ai.translation.C3058g;
import com.samsung.android.sesl.token.SeslTokenTypography;
import com.samsung.android.sesl.visualeffect.utils.DeviceSettingsUtil;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.internal.AbstractC6405j;
import kotlinx.coroutines.Job;
import p012ab.C0201m;
import p012ab.ViewOnTouchListenerC0203o;
import p242jj.RunnableC6151c;
import p257k3.AbstractC6317a;
import p261kb.RunnableC6343c;
import p264kj.ViewOnTouchListenerC6363a;
import p265kk.C6365a;
import p303m5.ViewOnKeyListenerC7177i0;
import p474u9.AbstractC10177l0;
import p578y9.AbstractC12634sf;
import p587yj.C12810b;
import p610zc.C13113q;
import p615zj.ViewOnClickListenerC13142a;
import tj.C9800e;
import tj.C9804i;
import tj.C9808m;
import tj.RunnableC9803h;

/* JADX INFO: loaded from: classes.dex */
public class MainUiViewForStandAlone extends ScrollCaptureAbstractMainUiView {

    /* JADX INFO: renamed from: b3 */
    public static final /* synthetic */ int f14724b3 = 0;

    /* JADX INFO: renamed from: H2 */
    public ImageFileManager f14725H2;

    /* JADX INFO: renamed from: I2 */
    public GlobalScreenshotFileManager f14726I2;

    /* JADX INFO: renamed from: J2 */
    public long f14727J2;

    /* JADX INFO: renamed from: K2 */
    public ToastManager f14728K2;

    /* JADX INFO: renamed from: L2 */
    public String f14729L2;

    /* JADX INFO: renamed from: M2 */
    public ImagePreparer f14730M2;

    /* JADX INFO: renamed from: N2 */
    public boolean f14731N2;

    /* JADX INFO: renamed from: O2 */
    public ScreenshotToolbarContainerController f14732O2;

    /* JADX INFO: renamed from: P2 */
    public MainUiScrollTips f14733P2;

    /* JADX INFO: renamed from: Q2 */
    public ScreenAiDelegate f14734Q2;

    /* JADX INFO: renamed from: R2 */
    public MultiWindowManagerReflection f14735R2;

    /* JADX INFO: renamed from: S2 */
    public int f14736S2;

    /* JADX INFO: renamed from: T2 */
    public boolean f14737T2;

    /* JADX INFO: renamed from: U2 */
    public boolean f14738U2;

    /* JADX INFO: renamed from: V2 */
    public String f14739V2;

    /* JADX INFO: renamed from: W2 */
    public final C9800e f14740W2;

    /* JADX INFO: renamed from: X2 */
    public final RunnableC9803h f14741X2;

    /* JADX INFO: renamed from: Y2 */
    public long f14742Y2;

    /* JADX INFO: renamed from: Z2 */
    public final OnToolbarButtonClickListener f14743Z2;

    /* JADX INFO: renamed from: a3 */
    public final TagServiceController f14744a3;

    /* JADX INFO: renamed from: com.samsung.android.app.smartcapture.screenshot.MainUiViewForStandAlone$1 */
    class C24761 implements OnToolbarOperateListener {
        public C24761() {
        }

        @Override // com.samsung.android.app.smartcapture.screenshot.toolbar.OnToolbarOperateListener
        /* JADX INFO: renamed from: a */
        public final boolean mo7311a(boolean z9) {
            return MainUiViewForStandAlone.this.m7330c(z9);
        }

        @Override // com.samsung.android.app.smartcapture.screenshot.toolbar.OnToolbarOperateListener
        /* JADX INFO: renamed from: b */
        public final void mo7312b() {
            int i11 = MainUiViewForStandAlone.f14724b3;
            MainUiViewForStandAlone.this.m7298A();
        }

        @Override // com.samsung.android.app.smartcapture.screenshot.toolbar.OnToolbarOperateListener
        /* JADX INFO: renamed from: c */
        public final Bitmap mo7313c() {
            return MainUiViewForStandAlone.this.getScrollCapturedBitmap();
        }

        @Override // com.samsung.android.app.smartcapture.screenshot.toolbar.OnToolbarOperateListener
        /* JADX INFO: renamed from: d */
        public final boolean mo7314d() {
            return MainUiViewForStandAlone.this.m7334k();
        }

        @Override // com.samsung.android.app.smartcapture.screenshot.toolbar.OnToolbarOperateListener
        /* JADX INFO: renamed from: e */
        public final void mo7315e(int i11) {
            MainUiViewForStandAlone.this.m7300C(i11);
        }

        @Override // com.samsung.android.app.smartcapture.screenshot.toolbar.OnToolbarOperateListener
        /* JADX INFO: renamed from: f */
        public final void mo7316f() {
            MainUiViewForStandAlone mainUiViewForStandAlone = MainUiViewForStandAlone.this;
            Context context = mainUiViewForStandAlone.getContext();
            ServiceFragment.FragmentDecorView fragmentDecorView = mainUiViewForStandAlone.getFragment().f14894b;
            HashMap map = DeviceUtils.f12964a;
            Log.m6504d("DeviceUtils", "lockScreenOrientation()");
            if (fragmentDecorView == null) {
                Log.m6502b("DeviceUtils", "lockScreenOrientation : view is null");
                return;
            }
            try {
                WindowManager windowManager = (WindowManager) context.getSystemService("window");
                WindowManager.LayoutParams layoutParams = (WindowManager.LayoutParams) fragmentDecorView.getLayoutParams();
                layoutParams.screenOrientation = 14;
                windowManager.updateViewLayout(fragmentDecorView, layoutParams);
            } catch (Exception e2) {
                AbstractC6317a.m14175s(e2, "lockScreenOrientation : e=", "DeviceUtils");
            }
            Log.m6504d("DeviceUtils", "lockScreenOrientation complete");
        }

        @Override // com.samsung.android.app.smartcapture.screenshot.toolbar.OnToolbarOperateListener
        /* JADX INFO: renamed from: g */
        public final void mo7317g(final boolean z9) {
            StringBuilder sb2 = new StringBuilder("startScroll :: mIsScrollAreaDetectionExecuted : ");
            MainUiViewForStandAlone mainUiViewForStandAlone = MainUiViewForStandAlone.this;
            sb2.append(mainUiViewForStandAlone.f14804s);
            Log.m6504d("MainUiViewForStandAlone", sb2.toString());
            if (mainUiViewForStandAlone.f14804s) {
                mainUiViewForStandAlone.setScrollButtonEnabled(false);
                mainUiViewForStandAlone.m7340u(null, z9);
            } else {
                mainUiViewForStandAlone.setScrollButtonEnabled(false);
                mainUiViewForStandAlone.m7333h();
                mainUiViewForStandAlone.m7332g(new ScrollAreaDetectListener() { // from class: com.samsung.android.app.smartcapture.screenshot.e
                    @Override // com.samsung.android.app.smartcapture.screenshot.scroll.ScrollAreaDetectListener
                    /* JADX INFO: renamed from: f */
                    public final void mo7364f(DetectionResult detectionResult) {
                        Rect rect;
                        MainUiViewForStandAlone.C24761 c24761 = this.f14889a;
                        boolean z11 = z9;
                        MainUiViewForStandAlone mainUiViewForStandAlone2 = MainUiViewForStandAlone.this;
                        mainUiViewForStandAlone2.m7337r(detectionResult);
                        Bitmap bitmap = detectionResult.f15048f;
                        boolean z12 = detectionResult.f15049g;
                        ScrollCaptureManager scrollCaptureManager = mainUiViewForStandAlone2.f14792f;
                        synchronized (scrollCaptureManager) {
                            rect = scrollCaptureManager.f14968o;
                        }
                        if (rect != null) {
                            mainUiViewForStandAlone2.m7340u(bitmap, z11);
                            return;
                        }
                        if (z12 && mainUiViewForStandAlone2.m7341v(detectionResult.f15044b)) {
                            mainUiViewForStandAlone2.m7339t(new RunnableC2492d(1, c24761));
                            return;
                        }
                        if (z12 || detectionResult.f15050h) {
                            mainUiViewForStandAlone2.m7308K(R.string.scroll_capture_not_available);
                        }
                        mainUiViewForStandAlone2.m7340u(bitmap, z11);
                    }
                });
            }
        }

        @Override // com.samsung.android.app.smartcapture.screenshot.toolbar.OnToolbarOperateListener
        /* JADX INFO: renamed from: h */
        public final void mo7318h() {
            int i11 = MainUiViewForStandAlone.f14724b3;
            Log.m6504d("MainUiViewForStandAlone", "cancelUiAutoCloseTimer");
            MainUiViewForStandAlone mainUiViewForStandAlone = MainUiViewForStandAlone.this;
            mainUiViewForStandAlone.f14790d.removeCallbacks(mainUiViewForStandAlone.f14741X2);
        }

        @Override // com.samsung.android.app.smartcapture.screenshot.toolbar.OnToolbarOperateListener
        public final void onKeyUp(int i11, KeyEvent keyEvent) {
            MainUiViewForStandAlone.this.onKeyUp(i11, keyEvent);
        }
    }

    public MainUiViewForStandAlone(Context context, ServiceFragmentForStandAlone serviceFragmentForStandAlone, Intent intent) {
        super(context, serviceFragmentForStandAlone, intent);
        this.f14730M2 = null;
        this.f14731N2 = true;
        this.f14736S2 = 0;
        ConfigurationRepository.f12930a.getClass();
        ConfigurationRepository.m6266d().m6776Q();
        this.f14740W2 = new C9800e(1, this);
        this.f14741X2 = new RunnableC9803h(this, 7);
        this.f14743Z2 = new OnToolbarButtonClickListener() { // from class: com.samsung.android.app.smartcapture.screenshot.MainUiViewForStandAlone.4
            @Override // com.samsung.android.app.smartcapture.screenshot.toolbar.OnToolbarButtonClickListener
            /* JADX INFO: renamed from: a */
            public final void mo7319a(Bitmap bitmap) {
                int i11 = MainUiViewForStandAlone.f14724b3;
                Log.m6504d("MainUiViewForStandAlone", "onClickHashTag");
                HashMap map = SamsungAnalyticsUtils.f13370a;
                SmartCaptureSamsungAnalyticsUtils.m6195a("340", "3404");
                MainUiViewForStandAlone mainUiViewForStandAlone = MainUiViewForStandAlone.this;
                if (mainUiViewForStandAlone.m7307J()) {
                    mainUiViewForStandAlone.setProgressVisibility(true);
                }
                mainUiViewForStandAlone.m7298A();
                mainUiViewForStandAlone.f14730M2.m7446a(bitmap, new C9804i(mainUiViewForStandAlone, 0), mainUiViewForStandAlone.f14783L);
            }

            @Override // com.samsung.android.app.smartcapture.screenshot.toolbar.OnToolbarButtonClickListener
            /* JADX INFO: renamed from: b */
            public final void mo7320b(Bitmap bitmap, Rect rect) {
                HashMap map = SamsungAnalyticsUtils.f13370a;
                SmartCaptureSamsungAnalyticsUtils.m6195a("340", "3403");
                Log.m6504d("MainUiViewForStandAlone", "AliveShot_Time: onClickButton");
                int i11 = MainUiViewForStandAlone.f14724b3;
                Log.m6504d("MainUiViewForStandAlone", "onClickEditButton  : isDrawClicked, windowCueIndex : " + rect);
                MainUiViewForStandAlone mainUiViewForStandAlone = MainUiViewForStandAlone.this;
                if (mainUiViewForStandAlone.f14801p2) {
                    Log.m6504d("MainUiViewForStandAlone", "isUiCloseRequested = true");
                    return;
                }
                mainUiViewForStandAlone.m7298A();
                if (mainUiViewForStandAlone.m7307J()) {
                    mainUiViewForStandAlone.setProgressVisibility(true);
                }
                mainUiViewForStandAlone.findViewById(R.id.blind_image).setVisibility(8);
                View viewFindViewById = mainUiViewForStandAlone.findViewById(R.id.scroll_capture_action_button_stand_alone_container);
                mainUiViewForStandAlone.f14732O2.m7454d(false);
                mainUiViewForStandAlone.f14730M2.m7446a(bitmap, new C3058g(mainUiViewForStandAlone, rect, viewFindViewById, 8), mainUiViewForStandAlone.f14783L);
            }

            @Override // com.samsung.android.app.smartcapture.screenshot.toolbar.OnToolbarButtonClickListener
            /* JADX INFO: renamed from: c */
            public final void mo7321c(Bitmap bitmap) {
                int i11 = MainUiViewForStandAlone.f14724b3;
                Log.m6504d("MainUiViewForStandAlone", "onClickShare");
                HashMap map = SamsungAnalyticsUtils.f13370a;
                SmartCaptureSamsungAnalyticsUtils.m6195a("340", "3405");
                MainUiViewForStandAlone mainUiViewForStandAlone = MainUiViewForStandAlone.this;
                if (mainUiViewForStandAlone.m7307J()) {
                    mainUiViewForStandAlone.setProgressVisibility(true);
                }
                mainUiViewForStandAlone.m7298A();
                mainUiViewForStandAlone.f14730M2.m7446a(bitmap, new C9804i(mainUiViewForStandAlone, 3), mainUiViewForStandAlone.f14783L);
            }

            @Override // com.samsung.android.app.smartcapture.screenshot.toolbar.OnToolbarButtonClickListener
            /* JADX INFO: renamed from: d */
            public final void mo7322d() {
                Log.m6504d("MainUiViewForStandAlone", "onClick : delete captured image " + MainUiViewForStandAlone.this.f14729L2);
                MainUiViewForStandAlone mainUiViewForStandAlone = MainUiViewForStandAlone.this;
                FileUtils.m6407i(mainUiViewForStandAlone.f14789c, mainUiViewForStandAlone.f14729L2);
                BaseNotification.m6546b(MainUiViewForStandAlone.this.f14789c);
                ScrollCaptureManager scrollCaptureManager = MainUiViewForStandAlone.this.f14792f;
                synchronized (scrollCaptureManager) {
                    ScrollCaptureComposer scrollCaptureComposer = scrollCaptureManager.f14956c;
                    scrollCaptureComposer.f14927f = null;
                    scrollCaptureComposer.f14931j = 0;
                }
                Toast.makeText(MainUiViewForStandAlone.this.f14789c, R.string.plugin_delete_screenshot, 0).show();
                MainUiViewForStandAlone.this.m7330c(true);
            }

            @Override // com.samsung.android.app.smartcapture.screenshot.toolbar.OnToolbarButtonClickListener
            /* JADX INFO: renamed from: e */
            public final void mo7323e(Bitmap bitmap) {
                int i11 = MainUiViewForStandAlone.f14724b3;
                Log.m6504d("MainUiViewForStandAlone", "onClickThumbnail");
                HashMap map = SamsungAnalyticsUtils.f13370a;
                SmartCaptureSamsungAnalyticsUtils.m6195a("340", "3401");
                MainUiViewForStandAlone mainUiViewForStandAlone = MainUiViewForStandAlone.this;
                if (mainUiViewForStandAlone.m7307J()) {
                    mainUiViewForStandAlone.setProgressVisibility(true);
                }
                mainUiViewForStandAlone.m7298A();
                mainUiViewForStandAlone.f14730M2.m7446a(bitmap, new C9804i(mainUiViewForStandAlone, 2), mainUiViewForStandAlone.f14783L);
            }

            @Override // com.samsung.android.app.smartcapture.screenshot.toolbar.OnToolbarButtonClickListener
            /* JADX INFO: renamed from: f */
            public final void mo7324f(Bitmap bitmap) {
                int i11 = MainUiViewForStandAlone.f14724b3;
                Log.m6504d("MainUiViewForStandAlone", "onClickSmartSelect");
                HashMap map = SamsungAnalyticsUtils.f13370a;
                SmartCaptureSamsungAnalyticsUtils.m6195a("340", "3414");
                MainUiViewForStandAlone mainUiViewForStandAlone = MainUiViewForStandAlone.this;
                int i12 = 1;
                if (mainUiViewForStandAlone.m7307J()) {
                    mainUiViewForStandAlone.setProgressVisibility(true);
                }
                mainUiViewForStandAlone.m7298A();
                mainUiViewForStandAlone.f14730M2.m7446a(bitmap, new C9804i(mainUiViewForStandAlone, i12), mainUiViewForStandAlone.f14783L);
            }
        };
        this.f14744a3 = new TagServiceController();
    }

    private long getInitialTextButtonDelay() {
        return m7306I() ? 400L : 0L;
    }

    private long getInitialToolbarDelay() {
        return m7306I() ? 100L : 0L;
    }

    public static void setLaunchOverFocusedTask(Intent intent) {
        int iIntValue = ((Integer) new MultiWindowManagerReflection().m6583j().first).intValue();
        if (iIntValue != -10000) {
            SepWrapper.Intent.m6653a(iIntValue, intent);
        }
    }

    /* JADX INFO: renamed from: y */
    public static void m7296y(MainUiViewForStandAlone mainUiViewForStandAlone, Bitmap bitmap) {
        mainUiViewForStandAlone.f14732O2.m7458h(bitmap, mainUiViewForStandAlone.m7305H(), mainUiViewForStandAlone.getInitialToolbarDelay(), false);
    }

    /* JADX INFO: renamed from: z */
    public static void m7297z(MainUiViewForStandAlone mainUiViewForStandAlone) {
        if (mainUiViewForStandAlone.f14734Q2.f15113f) {
            return;
        }
        mainUiViewForStandAlone.f14738U2 = false;
        if (mainUiViewForStandAlone.f14742Y2 != 0) {
            long jCurrentTimeMillis = System.currentTimeMillis() - mainUiViewForStandAlone.f14742Y2;
            if (jCurrentTimeMillis + 5000 > 3500) {
                Log.m6504d("MainUiViewForStandAlone", "Restart AutoUiCloseTimer. elapsedTime=" + jCurrentTimeMillis);
                Log.m6501a("MainUiViewForStandAlone", "Add extra time to close");
                Handler handler = mainUiViewForStandAlone.f14790d;
                RunnableC9803h runnableC9803h = mainUiViewForStandAlone.f14741X2;
                handler.removeCallbacks(runnableC9803h);
                handler.postDelayed(runnableC9803h, 5000L);
            }
        }
        ScreenshotToolbarContainerController screenshotToolbarContainerController = mainUiViewForStandAlone.f14732O2;
        long initialTextButtonDelay = mainUiViewForStandAlone.getInitialTextButtonDelay();
        RunnableC9803h runnableC9803h2 = new RunnableC9803h(mainUiViewForStandAlone, 2);
        screenshotToolbarContainerController.f15258v.setVisibility(0);
        View viewFindViewById = screenshotToolbarContainerController.f15258v.findViewById(R.id.vision_text_button);
        VisionTextBackgroundView visionTextBackgroundView = (VisionTextBackgroundView) screenshotToolbarContainerController.f15258v.findViewById(R.id.vision_text_button_gradient);
        visionTextBackgroundView.setVisibility(0);
        PathInterpolator pathInterpolator = new PathInterpolator(0.17f, 0.89f, 0.32f, 1.1f);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setStartDelay(initialTextButtonDelay);
        valueAnimatorOfFloat.setDuration(350L);
        valueAnimatorOfFloat.setInterpolator(pathInterpolator);
        valueAnimatorOfFloat.addUpdateListener(new C0201m(10, visionTextBackgroundView, visionTextBackgroundView));
        valueAnimatorOfFloat.start();
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat2.setStartDelay(initialTextButtonDelay);
        valueAnimatorOfFloat2.setDuration(350L);
        valueAnimatorOfFloat2.setInterpolator(pathInterpolator);
        valueAnimatorOfFloat2.addUpdateListener(new C12810b(visionTextBackgroundView, 3));
        valueAnimatorOfFloat2.start();
        ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat3.setStartDelay(initialTextButtonDelay);
        valueAnimatorOfFloat3.setDuration(350L);
        valueAnimatorOfFloat3.setInterpolator(pathInterpolator);
        valueAnimatorOfFloat3.addUpdateListener(new C12810b(visionTextBackgroundView, 4));
        valueAnimatorOfFloat3.start();
        ValueAnimator valueAnimatorOfFloat4 = ValueAnimator.ofFloat(0.0f, 0.5f);
        valueAnimatorOfFloat4.setStartDelay(initialTextButtonDelay);
        valueAnimatorOfFloat4.setDuration(350L);
        valueAnimatorOfFloat4.setInterpolator(pathInterpolator);
        valueAnimatorOfFloat4.addUpdateListener(new C12810b(visionTextBackgroundView, 5));
        valueAnimatorOfFloat4.start();
        ValueAnimator valueAnimatorOfFloat5 = ValueAnimator.ofFloat(0.0f, 0.3f);
        valueAnimatorOfFloat5.setStartDelay(initialTextButtonDelay);
        valueAnimatorOfFloat5.setDuration(350L);
        valueAnimatorOfFloat5.setInterpolator(pathInterpolator);
        valueAnimatorOfFloat5.addUpdateListener(new C12810b(visionTextBackgroundView, 6));
        valueAnimatorOfFloat5.start();
        ValueAnimator valueAnimatorOfFloat6 = ValueAnimator.ofFloat(0.0f, 4.0f);
        valueAnimatorOfFloat6.setStartDelay(initialTextButtonDelay);
        valueAnimatorOfFloat6.setDuration(350L);
        valueAnimatorOfFloat6.setInterpolator(pathInterpolator);
        valueAnimatorOfFloat6.addUpdateListener(new C12810b(visionTextBackgroundView, 7));
        valueAnimatorOfFloat6.start();
        ViewHelper.m6754a(viewFindViewById);
        Context context = screenshotToolbarContainerController.f15237a;
        Resources resources = context.getResources();
        ViewHelper.m6760g(viewFindViewById, resources.getDimension(R.dimen.vision_text_button_radius), resources.getColor(R.color.capture_standalone_background, null));
        ImageView imageView = (ImageView) screenshotToolbarContainerController.f15252p.findViewById(R.id.vision_text_icon);
        ToolbarAnimator.m7448a(new View[]{imageView}, 350L, initialTextButtonDelay, new PathInterpolator(0.17f, 0.89f, 0.32f, 1.1f), new C9808m(20), new C9808m(20));
        if (screenshotToolbarContainerController.f15241e) {
            viewFindViewById.setTooltipText(context.getString(R.string.vision_text_extract_text));
        }
        ScaleAnimation scaleAnimationM6758e = ViewHelper.m6758e(initialTextButtonDelay);
        AnimationUtils.f12963a.getClass();
        if (Settings.Global.getInt(context.getContentResolver(), DeviceSettingsUtil.REDUCE_ANIMATION, 0) == 1) {
            imageView.setAlpha(1.0f);
        } else {
            viewFindViewById.startAnimation(scaleAnimationM6758e);
        }
        screenshotToolbarContainerController.f15258v.findViewById(R.id.vision_text_button).setOnClickListener(new ViewOnClickListenerC1132b(14, screenshotToolbarContainerController, runnableC9803h2));
    }

    /* JADX INFO: renamed from: A */
    public final void m7298A() {
        if (!FeatureUtils.m6381e(this.f14789c) || this.f14734Q2 == null) {
            return;
        }
        Log.m6504d("MainUiViewForStandAlone", "Cancel TextExtraction");
        ScreenAiDelegate screenAiDelegate = this.f14734Q2;
        screenAiDelegate.getClass();
        Log.m6504d("ScreenAiDelegate", "cancel called");
        TextExtractionTaskExecutor.TextExtractionTask textExtractionTask = screenAiDelegate.f15112e;
        if (textExtractionTask != null) {
            TextExtractionTaskExecutor.f15175a.getClass();
            AtomicReference atomicReference = TextExtractionTaskExecutor.f15177c;
            TextExtractionTaskExecutor.TextExtractionTask textExtractionTask2 = (TextExtractionTaskExecutor.TextExtractionTask) atomicReference.get();
            if (AbstractC6405j.m14274b(textExtractionTask2 != null ? textExtractionTask2.f15181c : null, textExtractionTask.f15181c)) {
                Log.m6504d("TextExtractionTaskExecutor", "cancel current job");
                Job job = (Job) TextExtractionTaskExecutor.f15176b.getAndSet(null);
                if (job != null) {
                    job.mo2419e(null);
                }
                atomicReference.set(null);
            }
            screenAiDelegate.f15112e = null;
        }
        screenAiDelegate.f15113f = true;
    }

    /* JADX INFO: renamed from: B */
    public final void m7299B(GlobalScreenshotFileManager.ScreenshotFileState screenshotFileState) {
        int i11;
        boolean zM7334k = m7334k();
        Log.m6504d("MainUiViewForStandAlone", "onGlobalScreenshotFileSaveCompleted : Scroll captured = " + zM7334k);
        this.f14732O2.f15230A = Boolean.TRUE;
        if (zM7334k) {
            return;
        }
        String filePath = screenshotFileState.f13366b;
        AssistContentUpdater.f14853a.getClass();
        Context context = this.f14789c;
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(filePath, "filePath");
        int i12 = 0;
        SharedPreferences sharedPreferences = context.getSharedPreferences("updateId", 0);
        String string = sharedPreferences.getString(filePath, null);
        if (string != null) {
            Log.m6501a("AssistContentUpdater", "Update url after file saving completed");
            MediaUtils.m6439i(context, filePath, string);
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            editorEdit.remove(filePath);
            editorEdit.apply();
        }
        try {
            BitmapFactory.Options options = new BitmapFactory.Options();
            if (!m7336m()) {
                ArrayList arrayList = this.f14795j2;
                i11 = arrayList != null && arrayList.size() > 1 ? 1 : 4;
            }
            options.inSampleSize = i11;
            Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(screenshotFileState.f13366b, options);
            if (bitmapDecodeFile == null) {
                File file = new File(screenshotFileState.f13366b);
                long length = file.exists() ? file.length() : -1L;
                m7330c(false);
                Log.m6502b("MainUiViewForStandAlone", "onGlobalScreenshotFileSaveCompleted : screenshot bitmap is null. path=" + screenshotFileState.f13366b + ", Size = " + length);
                return;
            }
            ColorSpace colorSpace = bitmapDecodeFile.getColorSpace();
            if (colorSpace != null) {
                this.f14736S2 = colorSpace.getId();
                Log.m6504d("MainUiViewForStandAlone", "ColorSpace: " + colorSpace.getName() + " : " + this.f14736S2);
            }
            if (this.f14739V2 == null) {
                new Handler(Looper.getMainLooper()).postDelayed(new RunnableC6343c(20, this, bitmapDecodeFile), 200L);
            }
            if (m7336m()) {
                Log.m6504d("MainUiViewForStandAlone", "onGlobalScreenshotFileSaveCompleted : isPartialCaptureMode");
                ImageView imageView = (ImageView) findViewById(R.id.partial_image);
                ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
                layoutParams.width = bitmapDecodeFile.getWidth();
                layoutParams.height = bitmapDecodeFile.getHeight();
                imageView.setLayoutParams(layoutParams);
                imageView.setImageBitmap(bitmapDecodeFile);
                this.f14732O2.getClass();
                ImageView imageView2 = (ImageView) findViewById(R.id.partial_image);
                AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
                alphaAnimation.setDuration(267L);
                imageView2.startAnimation(alphaAnimation);
            }
            if (this.f14783L == null) {
                new Thread(new RunnableC6343c(21, this, screenshotFileState)).start();
            }
            if (FeatureUtils.m6381e(context)) {
                this.f14734Q2 = new ScreenAiDelegate(context, screenshotFileState.f13366b, (m7336m() || m7335l()) ? false : true);
                Uri uriM6432b = MediaUtils.m6432b(context, screenshotFileState.f13366b);
                this.f14734Q2.m7438a(uriM6432b, new RunnableC9803h(this, i12), new C2157e(15, this, uriM6432b), new C2157e(16, this, screenshotFileState));
            } else {
                Log.m6504d("MainUiViewForStandAlone", "TextExtraction is not supported");
            }
            if (this.f14739V2 != null) {
                Log.m6501a("MainUiViewForStandAlone", "onGlobalScreenshotFileSaveCompleted : mToolbarClickedView :: " + this.f14732O2.f15231B);
                ScreenshotToolbarContainerController screenshotToolbarContainerController = this.f14732O2;
                int i13 = screenshotToolbarContainerController.f15231B;
                if (i13 != -1) {
                    screenshotToolbarContainerController.m7453c(i13);
                }
            }
        } catch (OutOfMemoryError e2) {
            Log.m6502b("MainUiViewForStandAlone", "onGlobalScreenshotFileSaveCompleted : OutOfMemoryError occurred " + e2);
        }
    }

    /* JADX INFO: renamed from: C */
    public final void m7300C(int i11) {
        Handler handler = this.f14790d;
        RunnableC9803h runnableC9803h = this.f14741X2;
        handler.removeCallbacks(runnableC9803h);
        int recommendedTimeoutMillis = this.f14737T2 ? 5500 : 3500;
        HashMap map = DeviceUtils.f12964a;
        AccessibilityManager accessibilityManager = (AccessibilityManager) this.f14789c.getSystemService("accessibility");
        if (accessibilityManager == null) {
            Log.m6502b("DeviceUtils", "getRecommendedTimeout : Failed to acquire Accessibility service!");
        } else {
            recommendedTimeoutMillis = accessibilityManager.getRecommendedTimeoutMillis(recommendedTimeoutMillis, 4);
        }
        this.f14742Y2 = System.currentTimeMillis();
        handler.postDelayed(runnableC9803h, i11 + recommendedTimeoutMillis);
    }

    /* JADX INFO: renamed from: D */
    public final void m7301D(Bitmap bitmap, String str) {
        Log.m6504d("MainUiViewForStandAlone", "registerNotification : Notification file path = " + str);
        new ScreenshotNotification(this.f14789c).m6547c(bitmap, MediaUtils.m6431a(str), str, 5758, true, new ArrayList());
    }

    /* JADX INFO: renamed from: E */
    public final void m7302E() {
        CapturePluginManager.f12885a.getClass();
        Context context = this.f14789c;
        if (CapturePluginManager.m6222b(context, "doNotCopyImageToClipboard")) {
            Log.m6504d("MainUiViewForStandAlone", "Do not copy to clipboard is enabled");
            return;
        }
        if (this.f14731N2) {
            ArrayList arrayList = this.f14725H2.f13143a;
            FileSaveTask fileSaveTask = arrayList.isEmpty() ? null : (FileSaveTask) arrayList.get(0);
            if (fileSaveTask != null) {
                CaptureUtils.m6722g(context, fileSaveTask.getF14700h(), true);
            } else {
                Log.m6504d("MainUiViewForStandAlone", "saveToClipboard : lastTask is null");
            }
            this.f14731N2 = false;
        }
    }

    /* JADX INFO: renamed from: F */
    public final boolean m7303F(Runnable runnable) {
        if (m7334k()) {
            ArrayList arrayList = this.f14725H2.f13143a;
            FileSaveTask fileSaveTask = arrayList.isEmpty() ? null : (FileSaveTask) arrayList.get(0);
            if (fileSaveTask == null || (fileSaveTask instanceof GlobalScreenshotTask)) {
                Log.m6504d("MainUiViewForStandAlone", "saveUpdatedImageFile : Writing unsaved scroll captured image...");
                Bitmap scrollCapturedBitmap = getScrollCapturedBitmap();
                if (!this.f14806t2 || scrollCapturedBitmap.getHeight() >= DeviceUtils.m6350y(this.f14789c).y * 0.4f) {
                    this.f14730M2.m7446a(scrollCapturedBitmap, new C2115b(15, this, runnable), this.f14783L);
                    return true;
                }
                Log.m6502b("MainUiViewForStandAlone", "Scroll captured image height is too small");
                return false;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: G */
    public final void m7304G() {
        int iM7396i;
        ScrollCaptureManager scrollCaptureManager = this.f14792f;
        if (scrollCaptureManager == null || (iM7396i = scrollCaptureManager.m7396i()) < 2) {
            return;
        }
        HashMap map = SamsungAnalyticsUtils.f13370a;
        SmartCaptureSamsungAnalyticsUtils.m6196b("340", "3402", String.valueOf(iM7396i - 1));
        SmartCaptureSamsungAnalyticsUtils.m6196b("340", "3411", scrollCaptureManager.m7398k());
    }

    /* JADX INFO: renamed from: H */
    public final boolean m7305H() {
        ArrayList arrayList;
        boolean z9 = this.f14735R2.m6590t() && (arrayList = this.f14795j2) != null && arrayList.size() > 1;
        IBinder windowToken = getWindowToken();
        ScrollCaptureManager.f14940G.getClass();
        Context context = this.f14789c;
        AbstractC6405j.m14278f(context, "context");
        ScrollInfo scrollInfoM7423d = ScrollableViewDetector.f15023d.m7424a(context).m7423d(windowToken, true);
        Rect rect = scrollInfoM7423d != null ? scrollInfoM7423d.f15070d : null;
        boolean zContains = rect != null ? rect.contains(DeviceUtils.m6348x(context)) : false;
        Log.m6504d("ScrollCaptureAbstractMainUiView", "isMultiWindowInFocus() : mMultiWindowPackages = " + this.f14796k2 + ", mCurrentFocusedPackage = " + this.f14797l2 + ", isFullScreenViewOnTop = " + zContains);
        boolean z11 = this.f14796k2.contains(this.f14797l2) && !zContains;
        boolean z12 = m7336m() || m7335l();
        Log.m6504d("MainUiViewForStandAlone", "shouldAnimateToolbarForMultiWindow() : isInSplitWindow = " + z9 + ", isSplitScreenAppInFocus = " + z11 + ", isPartialWindowCaptureMode = " + z12);
        return z9 && z11 && !z12;
    }

    /* JADX INFO: renamed from: I */
    public final boolean m7306I() {
        boolean z9 = getContext().getSharedPreferences("smart_capture_guided_tour_popup", 0).getBoolean("doNotShowAgainPopup", false);
        Context context = this.f14789c;
        boolean z11 = DexUtils.m6361j(context) && !DexUtils.m6356e(context);
        Log.m6504d("ScrollCaptureAbstractMainUiView", "guide popup displayed = " + z9 + ", externalDexMode = " + z11);
        return (z9 || z11) ? false : true;
    }

    /* JADX INFO: renamed from: J */
    public final boolean m7307J() {
        return m7334k() && ImageUtils.m6478o(this.f14789c);
    }

    /* JADX INFO: renamed from: K */
    public final void m7308K(int i11) {
        Resources resources = getResources();
        CustomToast.m6728a(this, resources.getString(i11), resources.getDimensionPixelSize(R.dimen.custom_toast_bottom_margin) + ((resources.getConfiguration().orientation == 1 && NavigationBarUtils.m6738d(this.f14789c)) ? resources.getDimensionPixelSize(R.dimen.toast_margin_bottom) : 0));
    }

    /* JADX INFO: renamed from: L */
    public final void m7309L() {
        Bitmap bitmapM6472i;
        int dimensionPixelSize = getContext().getResources().getDimensionPixelSize(R.dimen.stand_alone_thumbnail_width);
        if (m7334k()) {
            ScrollCaptureManager scrollCaptureManager = this.f14792f;
            synchronized (scrollCaptureManager) {
                bitmapM6472i = scrollCaptureManager.f14956c.m7383g(dimensionPixelSize);
            }
        } else {
            bitmapM6472i = ImageUtils.m6472i(this.f14729L2);
        }
        if (bitmapM6472i != null) {
            RevealImageView revealImageView = (RevealImageView) findViewById(R.id.thumb_animation_view);
            ScrollCaptureUiAnimation scrollCaptureUiAnimation = this.f14786V1;
            ScreenshotToolbarContainerController screenshotToolbarContainerController = this.f14732O2;
            int i11 = screenshotToolbarContainerController.f15247k.y;
            boolean z9 = screenshotToolbarContainerController.f15242f;
            boolean z11 = !this.f14798m2;
            scrollCaptureUiAnimation.getClass();
            ScrollCaptureUiAnimation.m7349c(revealImageView, bitmapM6472i, i11, z9, z11);
        }
    }

    @Override // com.samsung.android.app.smartcapture.screenshot.ScrollCaptureAbstractMainUiView
    /* JADX INFO: renamed from: b */
    public final ScrollInfoView mo7286b() {
        FrameLayout frameLayout = (FrameLayout) findViewById(R.id.screenshot_layout);
        ScrollInfoView scrollInfoView = new ScrollInfoView(frameLayout.getContext());
        frameLayout.addView(scrollInfoView, 0, new FrameLayout.LayoutParams(-1, -1));
        ScrollCaptureManager scrollCaptureManager = this.f14792f;
        m7329a("Scroll ratio = " + scrollCaptureManager.f14959f + "\n Image buffer size = " + ((scrollCaptureManager.f14958e / SpenSettingSelectionInfo.FIND_TYPE_FORMULA) / SpenSettingSelectionInfo.FIND_TYPE_FORMULA) + "MB\n Show hidden UI = " + scrollCaptureManager.f14960g + "\n Scale level 1 = " + scrollCaptureManager.f14961h + "x\n Scale level 2 = " + scrollCaptureManager.f14962i + "x\n");
        return scrollInfoView;
    }

    @Override // com.samsung.android.app.smartcapture.screenshot.ScrollCaptureAbstractMainUiView
    /* JADX INFO: renamed from: d */
    public final void mo7287d() {
        this.f14732O2.m7451a();
    }

    @Override // com.samsung.android.app.smartcapture.screenshot.ScrollCaptureAbstractMainUiView
    public String getPreviousImageFilePath() {
        return this.f14729L2;
    }

    @Override // com.samsung.android.app.smartcapture.screenshot.ScrollCaptureAbstractMainUiView
    /* JADX INFO: renamed from: i */
    public final void mo7288i(ComposeResult composeResult) {
        if (composeResult == ComposeResult.CAPTURE_FAILED) {
            m7308K(R.string.scroll_capture_not_available);
            this.f14793h2 = false;
            setScrollButtonEnabled(false);
        } else if (composeResult == ComposeResult.COMPOSING_BUFFER_FULL) {
            m7308K(R.string.scroll_capture_size_full);
            this.f14793h2 = false;
            setScrollButtonEnabled(false);
        } else if (composeResult == ComposeResult.NO_OVERLAPPED_AREA) {
            if (this.f14792f.m7396i() == 1) {
                if (m7341v(this.f14782H)) {
                    m7339t(new RunnableC9803h(this, 3));
                } else {
                    m7308K(R.string.scroll_capture_not_available);
                }
            }
            this.f14793h2 = false;
            setScrollButtonEnabled(false);
        } else if (composeResult == ComposeResult.SAME_IMAGE) {
            this.f14793h2 = false;
            setScrollButtonEnabled(false);
        } else if (composeResult == ComposeResult.SUCCESS) {
            setScrollButtonEnabled(true);
        } else {
            Log.m6502b("MainUiViewForStandAlone", "handleComposeResult : Unhandled error :" + composeResult);
        }
        m7300C(SeslTokenTypography.FontWeight.basic_token_sys_font_weight_400_regular);
    }

    @Override // com.samsung.android.app.smartcapture.screenshot.ScrollCaptureAbstractMainUiView
    /* JADX INFO: renamed from: n */
    public final void mo7289n(ScrollCaptureManager.OnScrollFinishListener onScrollFinishListener) {
        m7309L();
        if (this.f14732O2.f15254r.isPressed()) {
            new Thread(new RunnableC6343c(19, this, onScrollFinishListener)).start();
        }
    }

    @Override // com.samsung.android.app.smartcapture.screenshot.ScrollCaptureAbstractMainUiView
    /* JADX INFO: renamed from: o */
    public final boolean mo7290o(boolean z9) {
        RunnableC2492d runnableC2492d = new RunnableC2492d(0, this);
        if (this.f14805s2) {
            return false;
        }
        if (m7303F(new RunnableC6151c(this, z9, runnableC2492d))) {
            return true;
        }
        m7302E();
        m7304G();
        OnDemandScreenshotWorker.f16944g.getClass();
        OnDemandScreenshotWorker.Companion.m8033a(this.f14789c);
        if (!z9) {
            return false;
        }
        runnableC2492d.run();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0485  */
    /* JADX WARN: Code duplicated, block: B:101:0x049e  */
    /* JADX WARN: Code duplicated, block: B:104:0x04a7  */
    /* JADX WARN: Code duplicated, block: B:106:0x04ba  */
    /* JADX WARN: Code duplicated, block: B:112:0x04db  */
    /* JADX WARN: Code duplicated, block: B:115:0x052f  */
    /* JADX WARN: Code duplicated, block: B:117:0x053a  */
    /* JADX WARN: Code duplicated, block: B:124:0x0568  */
    /* JADX WARN: Code duplicated, block: B:127:0x059d  */
    /* JADX WARN: Code duplicated, block: B:129:0x05a7  */
    /* JADX WARN: Code duplicated, block: B:133:0x05af  */
    /* JADX WARN: Code duplicated, block: B:135:0x05b8  */
    /* JADX WARN: Code duplicated, block: B:138:0x05cd  */
    /* JADX WARN: Code duplicated, block: B:140:0x05d3  */
    /* JADX WARN: Code duplicated, block: B:143:0x05e5  */
    /* JADX WARN: Code duplicated, block: B:144:0x05ee  */
    /* JADX WARN: Code duplicated, block: B:146:0x0605  */
    /* JADX WARN: Code duplicated, block: B:149:0x060f  */
    /* JADX WARN: Code duplicated, block: B:151:0x066e  */
    /* JADX WARN: Code duplicated, block: B:152:0x0675  */
    /* JADX WARN: Code duplicated, block: B:154:0x0686  */
    /* JADX WARN: Code duplicated, block: B:161:0x06db A[Catch: OutOfMemoryError -> 0x06e0, TryCatch #0 {OutOfMemoryError -> 0x06e0, blocks: (B:159:0x06c1, B:161:0x06db, B:164:0x06e2), top: B:180:0x06c1 }] */
    /* JADX WARN: Code duplicated, block: B:164:0x06e2 A[Catch: OutOfMemoryError -> 0x06e0, TRY_LEAVE, TryCatch #0 {OutOfMemoryError -> 0x06e0, blocks: (B:159:0x06c1, B:161:0x06db, B:164:0x06e2), top: B:180:0x06c1 }] */
    /* JADX WARN: Code duplicated, block: B:170:0x0706  */
    /* JADX WARN: Code duplicated, block: B:182:0x06a3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:186:0x05a9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:64:0x0357  */
    /* JADX WARN: Code duplicated, block: B:67:0x0373  */
    /* JADX WARN: Code duplicated, block: B:70:0x0391  */
    /* JADX WARN: Code duplicated, block: B:71:0x03aa  */
    /* JADX WARN: Code duplicated, block: B:73:0x03b0  */
    /* JADX WARN: Code duplicated, block: B:74:0x03b4  */
    /* JADX WARN: Code duplicated, block: B:76:0x03b9  */
    /* JADX WARN: Code duplicated, block: B:79:0x03d2  */
    /* JADX WARN: Code duplicated, block: B:81:0x03e6  */
    /* JADX WARN: Code duplicated, block: B:85:0x0406  */
    /* JADX WARN: Code duplicated, block: B:87:0x041a  */
    /* JADX WARN: Code duplicated, block: B:91:0x0443  */
    /* JADX WARN: Code duplicated, block: B:92:0x0455  */
    /* JADX WARN: Code duplicated, block: B:97:0x0472  */
    @Override // com.samsung.android.app.smartcapture.screenshot.ScrollCaptureAbstractMainUiView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        String str;
        String str2;
        ScreenshotToolbarContainerController screenshotToolbarContainerController;
        boolean z9;
        boolean z11;
        MainUiViewForStandAlone mainUiViewForStandAlone;
        boolean z12;
        boolean z13;
        View viewFindViewById;
        View viewFindViewById2;
        View viewFindViewById3;
        String str3;
        int i11;
        ScreenshotToolbarContainerController screenshotToolbarContainerController2;
        MainUiViewForStandAlone mainUiViewForStandAlone2;
        View viewFindViewById4;
        Resources resources;
        int paddingBottom;
        int dimensionPixelSize;
        Resources resources2;
        int dimensionPixelSize2;
        int dimensionPixelSize3;
        int iM14160d;
        ScreenshotToolbarContainerController screenshotToolbarContainerController3;
        boolean zM7306I;
        Context context;
        Resources resources3;
        boolean z14;
        ViewGroup viewGroup;
        int childCount;
        int i12;
        int i13;
        int dimensionPixelSize4;
        int i14;
        int i15;
        int paddingStart;
        Point pointM6342u;
        Resources resources4;
        ViewStub viewStub;
        View view;
        float f11;
        float dimensionPixelSize5;
        TextView textView;
        String str4;
        Bitmap bitmapDecodeFile;
        long j11;
        GlobalScreenshotFileManager.ScreenshotFileState screenshotFileStateM6608b;
        View viewFindViewById5;
        View viewFindViewById6;
        if (!this.f14787a.m7366c()) {
            Log.m6502b("MainUiViewForStandAlone", "onAttachedToWindow : Fragment is not alive!");
            return;
        }
        if (Rune.f13000E0 && this.f14805s2) {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inPreferredConfig = Bitmap.Config.ARGB_8888;
            Bitmap bitmapDecodeFile2 = BitmapFactory.decodeFile(this.f14729L2, options);
            if (bitmapDecodeFile2 == null) {
                m7330c(false);
                return;
            } else {
                this.f14732O2.m7458h(bitmapDecodeFile2, false, 0L, true);
                return;
            }
        }
        Context context2 = this.f14789c;
        addView(LayoutInflater.from(context2).inflate(R.layout.scroll_capture_main_stand_alone, (ViewGroup) null), new FrameLayout.LayoutParams(-1, -1));
        super.onAttachedToWindow();
        this.f14728K2 = new ToastManager(context2);
        this.f14798m2 = true;
        GlobalScreenshotParams globalScreenshotParams = this.f14794i2;
        boolean zM6362k = DexUtils.m6362k(context2, globalScreenshotParams != null && globalScreenshotParams.m6685f());
        this.f14737T2 = zM6362k;
        this.f14732O2.f15239c = zM6362k;
        setDescendantFocusability(SpenSettingSelectionInfo.FIND_TYPE_UNKNOWN);
        if (m7336m()) {
            Log.m6502b("MainUiViewForStandAlone", "onAttachedToWindow : Partial Capture");
            this.f14793h2 = false;
        }
        if (this.f14737T2) {
            Log.m6502b("MainUiViewForStandAlone", "onAttachedToWindow : Desktop mode enabled");
            this.f14793h2 = false;
        }
        Log.m6504d("MainUiViewForStandAlone", "onAttachedToWindow : Scroll capture button visibility " + this.f14793h2);
        boolean z15 = this.f14793h2;
        this.f14733P2 = new MainUiScrollTips(context2, z15);
        ScreenshotToolbarContainerController screenshotToolbarContainerController4 = this.f14732O2;
        screenshotToolbarContainerController4.f15262z = this.f14786V1;
        screenshotToolbarContainerController4.f15232C = this.f14743Z2;
        boolean zM7336m = m7336m();
        Context context3 = screenshotToolbarContainerController4.f15237a;
        Resources resources5 = context3.getResources();
        Rect rectM6283H = DeviceUtils.m6283H(screenshotToolbarContainerController4.m7452b());
        Point point = new Point(rectM6283H.width(), rectM6283H.height());
        screenshotToolbarContainerController4.f15243g = ToolbarHelper.m8322a(context3, point);
        MainUiViewForStandAlone mainUiViewForStandAlone3 = screenshotToolbarContainerController4.f15252p;
        View viewFindViewById7 = mainUiViewForStandAlone3.findViewById(R.id.scroll_capture_action_button_stand_alone_container);
        if (screenshotToolbarContainerController4.f15239c) {
            Log.m6504d("ScreenshotToolbarContainerController", "onAttachedToWindow : Desktop mode enabled");
            screenshotToolbarContainerController4.f15243g = resources5.getDimensionPixelSize(R.dimen.stand_alone_main_toolbar_width_for_desktop_mode);
        }
        viewFindViewById7.getLayoutParams().width = 0;
        screenshotToolbarContainerController4.f15245i = resources5.getDimensionPixelSize(R.dimen.stand_alone_thumbnail_width);
        screenshotToolbarContainerController4.f15246j = resources5.getDimensionPixelOffset(R.dimen.stand_alone_thumbnail_toolbar_start_margin);
        int i16 = 2;
        screenshotToolbarContainerController4.f15244h = (point.x - screenshotToolbarContainerController4.f15243g) / 2;
        screenshotToolbarContainerController4.f15242f = ((screenshotToolbarContainerController4.f15244h - screenshotToolbarContainerController4.f15245i) - screenshotToolbarContainerController4.f15246j) - resources5.getDimensionPixelOffset(R.dimen.stand_alone_thumbnail_toolbar_gap) >= 0;
        boolean zM6556b = PackageUtils.m6556b(context3, "com.samsung.android.service.tagservice");
        Log.m6501a("ScreenshotToolbarContainerController", "isTagServiceAvailable : " + zM6556b);
        screenshotToolbarContainerController4.f15259w = (RevealImageView) mainUiViewForStandAlone3.findViewById(R.id.thumb_animation_view);
        if (Rune.f13053d0) {
            screenshotToolbarContainerController4.f15257u = (MultiWindowAnimationLayout) mainUiViewForStandAlone3.findViewById(R.id.split_animation_border_effect);
        } else {
            screenshotToolbarContainerController4.f15257u = (MultiWindowAnimationLayout) mainUiViewForStandAlone3.findViewById(R.id.window_cue_animation_view);
        }
        View viewFindViewById8 = mainUiViewForStandAlone3.findViewById(R.id.scroll_capture_action_button_stand_alone_container);
        screenshotToolbarContainerController4.f15253q = viewFindViewById8;
        screenshotToolbarContainerController4.f15254r = viewFindViewById8.findViewById(R.id.tool_button_scroll);
        screenshotToolbarContainerController4.f15255s = (ImageView) screenshotToolbarContainerController4.f15253q.findViewById(R.id.scroll_anim_image_center);
        screenshotToolbarContainerController4.f15256t = (ImageView) screenshotToolbarContainerController4.f15253q.findViewById(R.id.scroll_anim_image_boundary);
        screenshotToolbarContainerController4.f15258v = (ViewGroup) mainUiViewForStandAlone3.findViewById(R.id.vision_text_layout);
        screenshotToolbarContainerController4.f15261y = screenshotToolbarContainerController4.f15253q.findViewById(R.id.tool_button_smart_select);
        ViewHelper.m6760g(screenshotToolbarContainerController4.f15253q.findViewById(R.id.screenshot_toolbar_blur_background), context3.getResources().getDimensionPixelSize(R.dimen.stand_alone_capture_shape_radius), context3.getColor(R.color.capture_standalone_background));
        ViewOnClickListenerC13142a viewOnClickListenerC13142a = screenshotToolbarContainerController4.f15233D;
        boolean z16 = screenshotToolbarContainerController4.f15241e;
        mainUiViewForStandAlone3.setFocusableInTouchMode(true);
        mainUiViewForStandAlone3.requestFocus();
        mainUiViewForStandAlone3.setOnTouchListener(new ViewOnTouchListenerC0203o(18, screenshotToolbarContainerController4));
        mainUiViewForStandAlone3.findViewById(R.id.progress_container).setOnTouchListener(new ViewOnTouchListenerC6363a(2));
        ViewOnKeyListenerC7177i0 viewOnKeyListenerC7177i0 = new ViewOnKeyListenerC7177i0(i16, screenshotToolbarContainerController4);
        View viewFindViewById9 = mainUiViewForStandAlone3.findViewById(R.id.toolbar_btn_container);
        viewFindViewById9.setOnTouchListener(new ViewOnTouchListenerC6363a(2));
        if (z15) {
            viewFindViewById9.findViewById(R.id.tool_button_scroll_container).setVisibility(0);
            View viewFindViewById10 = viewFindViewById9.findViewById(R.id.tool_button_scroll);
            if (z16) {
                viewFindViewById10.setTooltipText(context3.getString(R.string.scroll_capture));
            }
            viewFindViewById10.setOnClickListener(screenshotToolbarContainerController4.f15235F);
            viewFindViewById10.setOnLongClickListener(screenshotToolbarContainerController4.f15236G);
            viewFindViewById10.setOnKeyListener(viewOnKeyListenerC7177i0);
            ViewHelper.m6754a(viewFindViewById10);
            SharedPreferences sharedPreferences = context2.getSharedPreferences("tip_notification", 0);
            z9 = zM7336m;
            z11 = zM6556b;
            boolean z17 = sharedPreferences.getBoolean("tip_key_current_datatip_key_shown", false);
            z12 = z16;
            Log.m6501a("MainUiScrollTips", "doNotShowTips=" + z17);
            if (z17) {
                str = "MainUiViewForStandAlone";
                str2 = "ScreenshotToolbarContainerController";
                screenshotToolbarContainerController = screenshotToolbarContainerController4;
                mainUiViewForStandAlone = mainUiViewForStandAlone3;
            } else {
                ComponentName componentNameM6278C = DeviceUtils.m6278C(context2);
                if (componentNameM6278C == null) {
                    Log.m6501a("MainUiScrollTips", "shouldShowScrollTips, topMostActivityInfo is null");
                    str = "MainUiViewForStandAlone";
                    str2 = "ScreenshotToolbarContainerController";
                    screenshotToolbarContainerController = screenshotToolbarContainerController4;
                    mainUiViewForStandAlone = mainUiViewForStandAlone3;
                } else {
                    String packageName = componentNameM6278C.getPackageName();
                    String shortClassName = componentNameM6278C.getShortClassName();
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    str = "MainUiViewForStandAlone";
                    String string = sharedPreferences.getString("tip_key_current_datatip_key_top_package_name", "");
                    mainUiViewForStandAlone = mainUiViewForStandAlone3;
                    String string2 = sharedPreferences.getString("tip_key_current_datatip_key_top_activity_name", "");
                    str2 = "ScreenshotToolbarContainerController";
                    screenshotToolbarContainerController = screenshotToolbarContainerController4;
                    long j12 = sharedPreferences.getLong("tip_key_current_datatip_key_screenshot_time", -1L);
                    Log.m6501a("MainUiScrollTips", "curr, act : " + shortClassName + " prev : " + string2);
                    if (packageName.equalsIgnoreCase(string) && shortClassName.equalsIgnoreCase(string2)) {
                        long jAbs = Math.abs(jCurrentTimeMillis - j12) / 1000;
                        Log.m6501a("MainUiScrollTips", "time difference to show the tips, (should be <= to 5 sec) : " + jAbs + " secs");
                        if (jAbs <= 5) {
                            if (context2.getPackageManager().checkPermission("android.permission.POST_NOTIFICATIONS", "com.samsung.android.app.tips") == -1) {
                                Log.m6504d("MainUiScrollTips", "showScrollTips : notification permission is denied");
                            } else {
                                Log.m6504d("MainUiScrollTips", "showScrollTips");
                                String string3 = context2.getResources().getString(R.string.scroll_capture_tips_content);
                                Intent intent = new Intent();
                                intent.setClassName("com.samsung.android.app.tips", "com.samsung.android.app.tips.TipsIntentService");
                                intent.putExtra("tips_extras", 8);
                                intent.putExtra("tips_extras2", "SCAP_0002");
                                intent.putExtra("tips_extras3", string3);
                                context2.startForegroundService(intent);
                                SharedPreferences.Editor editorEdit = context2.getSharedPreferences("tip_notification", 0).edit();
                                z13 = true;
                                editorEdit.putBoolean("tip_key_current_datatip_key_shown", true);
                                editorEdit.apply();
                            }
                        }
                    }
                }
            }
            viewFindViewById = viewFindViewById9.findViewById(R.id.tool_button_drawing);
            if (z12) {
                viewFindViewById.setTooltipText(context3.getString(R.string.edit));
            }
            viewFindViewById.setOnClickListener(viewOnClickListenerC13142a);
            viewFindViewById.setOnKeyListener(viewOnKeyListenerC7177i0);
            ViewHelper.m6754a(viewFindViewById);
            viewFindViewById2 = viewFindViewById9.findViewById(R.id.tool_button_share);
            if (z12) {
                viewFindViewById2.setTooltipText(context3.getString(R.string.share));
            }
            viewFindViewById2.setOnClickListener(viewOnClickListenerC13142a);
            viewFindViewById2.setOnKeyListener(viewOnKeyListenerC7177i0);
            ViewHelper.m6754a(viewFindViewById2);
            viewFindViewById3 = viewFindViewById9.findViewById(R.id.tool_button_smart_select);
            if (Rune.f13064h0) {
                str3 = str2;
                Log.m6507g(str3, "AI select button is not supported for smart select model");
                viewFindViewById3.setVisibility(8);
                ((FrameLayout) viewFindViewById9.findViewById(R.id.tool_button_smart_select_container)).setVisibility(8);
            } else {
                str3 = str2;
                if (Rune.f13062g0) {
                    i11 = R.string.ai_select;
                } else {
                    i11 = R.string.smart_select;
                }
                if (z12) {
                    viewFindViewById3.setTooltipText(context3.getString(i11));
                }
                viewFindViewById3.setContentDescription(context3.getString(i11));
                viewFindViewById3.setOnClickListener(viewOnClickListenerC13142a);
                viewFindViewById3.setOnKeyListener(viewOnKeyListenerC7177i0);
                ViewHelper.m6754a(viewFindViewById3);
            }
            if (z11) {
                viewFindViewById9.findViewById(R.id.tool_button_tag_container).setVisibility(0);
                viewFindViewById6 = viewFindViewById9.findViewById(R.id.tool_button_tag);
                if (z12) {
                    viewFindViewById6.setTooltipText(context3.getString(R.string.add_tag));
                }
                viewFindViewById6.setOnClickListener(viewOnClickListenerC13142a);
                viewFindViewById6.setOnKeyListener(viewOnKeyListenerC7177i0);
                ViewHelper.m6754a(viewFindViewById6);
            }
            CapturePluginManager.f12885a.getClass();
            if (CapturePluginManager.m6222b(context3, "addDeleteButton")) {
                viewFindViewById9.findViewById(R.id.tool_button_delete_container).setVisibility(0);
                viewFindViewById5 = viewFindViewById9.findViewById(R.id.tool_button_delete);
                if (z12) {
                    viewFindViewById5.setTooltipText(context3.getString(R.string.notification_delete));
                }
                viewFindViewById5.setOnClickListener(viewOnClickListenerC13142a);
                viewFindViewById5.setOnKeyListener(viewOnKeyListenerC7177i0);
                ViewHelper.m6754a(viewFindViewById5);
            }
            screenshotToolbarContainerController2 = screenshotToolbarContainerController;
            screenshotToolbarContainerController2.f15259w.setHapticFeedbackEnabled(false);
            screenshotToolbarContainerController2.f15259w.setOnClickListener(viewOnClickListenerC13142a);
            screenshotToolbarContainerController2.f15259w.setOnLongClickListener(screenshotToolbarContainerController2.f15234E);
            if (z9) {
                Log.m6504d(str3, "setupActionListener : Partial capture mode enabled");
                mainUiViewForStandAlone2 = mainUiViewForStandAlone;
                mainUiViewForStandAlone2.findViewById(R.id.partial_image_container_layout).setVisibility(0);
            } else {
                mainUiViewForStandAlone2 = mainUiViewForStandAlone;
            }
            Point point2 = screenshotToolbarContainerController2.f15247k;
            viewFindViewById4 = mainUiViewForStandAlone2.findViewById(R.id.scroll_capture_action_button_stand_alone_container);
            resources = context3.getResources();
            paddingBottom = viewFindViewById4.getPaddingBottom();
            if (DeviceUtils.m6343u0() || screenshotToolbarContainerController2.f15239c) {
                paddingBottom = resources.getDimensionPixelSize(R.dimen.stand_alone_thumbnail_tablet_landscape_margin_bottom);
            }
            viewFindViewById4.setPadding(0, viewFindViewById4.getPaddingTop(), 0, paddingBottom);
            if (screenshotToolbarContainerController2.f15242f) {
                dimensionPixelSize = ((((resources.getDimensionPixelSize(R.dimen.stand_alone_toolbar_layout_container_height) - viewFindViewById4.getPaddingTop()) - paddingBottom) - resources.getDimensionPixelSize(R.dimen.toolbar_height)) / 2) + paddingBottom;
            } else {
                dimensionPixelSize = paddingBottom;
            }
            resources2 = context3.getResources();
            if (screenshotToolbarContainerController2.f15242f) {
                DisplayMetrics displayMetrics = context3.getResources().getDisplayMetrics();
                dimensionPixelSize2 = (((int) (displayMetrics.widthPixels / displayMetrics.density)) >= 1080 && !DeviceUtils.m6343u0()) ? screenshotToolbarContainerController2.f15246j : ((screenshotToolbarContainerController2.f15244h - resources2.getDimensionPixelOffset(R.dimen.stand_alone_thumbnail_toolbar_gap)) - screenshotToolbarContainerController2.f15245i) - resources2.getDimensionPixelSize(R.dimen.stand_alone_capture_thumb_start_margin);
            } else {
                dimensionPixelSize2 = resources2.getDimensionPixelSize(R.dimen.capture_main_ui_thumbnail_margin_start);
            }
            point2.x = dimensionPixelSize2;
            point2.y = resources.getDimensionPixelSize(R.dimen.scroll_capture_thumbnail_margin_top) + StatusBarUtils.m6748a(context3);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) screenshotToolbarContainerController2.f15259w.getLayoutParams();
            int i17 = point2.x;
            layoutParams.setMargins(i17, 0, i17, dimensionPixelSize);
            int dimensionPixelSize6 = resources.getDimensionPixelSize(R.dimen.stand_alone_thumbnail_toolbar_margin);
            dimensionPixelSize3 = context3.getResources().getDimensionPixelSize(R.dimen.capture_main_ui_capture_ai_capsule_bottom_padding);
            ((View) screenshotToolbarContainerController2.f15257u.getParent()).setPaddingRelative(point2.x, 0, 0, paddingBottom + dimensionPixelSize6 + dimensionPixelSize3);
            iM14160d = AbstractC6317a.m14160d(context3, R.dimen.screenshot_vision_text_layout_margin_end, screenshotToolbarContainerController2.f15244h);
            if (screenshotToolbarContainerController2.f15242f) {
                screenshotToolbarContainerController2.f15258v.setPaddingRelative(0, 0, iM14160d, dimensionPixelSize3);
            } else {
                screenshotToolbarContainerController2.f15258v.setPaddingRelative(0, 0, iM14160d, dimensionPixelSize3);
            }
            m7338s(findViewById(R.id.scroll_capture_action_button_stand_alone_container));
            screenshotToolbarContainerController3 = this.f14732O2;
            zM7306I = m7306I();
            Point pointM6342u2 = DeviceUtils.m6342u(screenshotToolbarContainerController3.m7452b());
            context = screenshotToolbarContainerController3.f15237a;
            resources3 = context.getResources();
            if (zM7306I || screenshotToolbarContainerController3.f15261y.getVisibility() != 0) {
                z14 = z13;
            } else {
                z14 = false;
            }
            screenshotToolbarContainerController3.f15250n = Boolean.valueOf(z14);
            FrameLayout frameLayout = (FrameLayout) findViewById(R.id.scroll_capture_action_button_stand_alone_container);
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) frameLayout.getLayoutParams();
            int dimensionPixelSize7 = resources3.getDimensionPixelSize(R.dimen.stand_alone_main_toolbar_margin_horizontal);
            layoutParams2.rightMargin = dimensionPixelSize7;
            layoutParams2.leftMargin = dimensionPixelSize7;
            frameLayout.setLayoutParams(layoutParams2);
            viewGroup = (ViewGroup) findViewById(R.id.toolbar_btn_container);
            childCount = viewGroup.getChildCount();
            i13 = 0;
            for (i12 = 0; i12 < childCount; i12++) {
                if (viewGroup.getChildAt(i12).getVisibility() == 0) {
                    i13++;
                }
            }
            if (i13 <= 4) {
                dimensionPixelSize4 = resources3.getDimensionPixelSize(R.dimen.stand_alone_main_toolbar_padding_horizontal_4);
            } else {
                dimensionPixelSize4 = resources3.getDimensionPixelSize(R.dimen.stand_alone_main_toolbar_padding_horizontal_5);
            }
            viewGroup.setPadding(dimensionPixelSize4, 0, dimensionPixelSize4, 0);
            i14 = pointM6342u2.x - ((screenshotToolbarContainerController3.f15244h + dimensionPixelSize4) * 2);
            if (i13 != 0) {
                i15 = i14 / i13;
            } else {
                i15 = 0;
            }
            paddingStart = findViewById(R.id.toolbar_btn_container).getPaddingStart();
            if (screenshotToolbarContainerController3.f15250n.booleanValue()) {
                HashMap map = SamsungAnalyticsUtils.f13370a;
                SmartCaptureSamsungAnalyticsUtils.m6200f("340");
            } else {
                pointM6342u = DeviceUtils.m6342u(screenshotToolbarContainerController3.m7452b());
                resources4 = context.getResources();
                viewStub = (ViewStub) findViewById(R.id.smart_capture_guide_popup);
                if (viewStub != null) {
                    screenshotToolbarContainerController3.f15260x = viewStub.inflate();
                }
                view = screenshotToolbarContainerController3.f15260x;
                if (view != null) {
                    View viewFindViewById11 = view.findViewById(R.id.smart_capture_guided_tour_popup_side_bubble_right);
                    LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) viewFindViewById11.getLayoutParams();
                    ViewGroup.LayoutParams layoutParams4 = screenshotToolbarContainerController3.f15260x.getLayoutParams();
                    layoutParams4.width = (getResources().getInteger(R.integer.smart_capture_guide_popup_percent) * pointM6342u.x) / 100;
                    screenshotToolbarContainerController3.f15260x.setPaddingRelative(0, 0, screenshotToolbarContainerController3.f15244h, 0);
                    screenshotToolbarContainerController3.f15260x.setLayoutParams(layoutParams4);
                    layoutParams3.width = (i15 / 2) + paddingStart;
                    viewFindViewById11.setLayoutParams(layoutParams3);
                    f11 = Settings.System.getFloat(context.getContentResolver(), "font_scale", 1.0f);
                    dimensionPixelSize5 = resources4.getDimensionPixelSize(R.dimen.pin_guided_tour_popup_content_text_size);
                    textView = (TextView) screenshotToolbarContainerController3.f15260x.findViewById(R.id.smart_capture_guided_tour_popup_content_text);
                    if (f11 > 1.5f) {
                        textView.setTextSize(0, (dimensionPixelSize5 * 1.5f) / f11);
                    } else {
                        textView.setTextSize(0, dimensionPixelSize5);
                    }
                    screenshotToolbarContainerController3.f15260x.setOnTouchListener(new ViewOnTouchListenerC6363a(2));
                } else {
                    Log.m6502b(str3, "smartSelectGuideTourPopup is null");
                }
            }
            GlobalScreenshotFileManager globalScreenshotFileManagerM6606d = GlobalScreenshotFileManager.m6606d(context2);
            this.f14726I2 = globalScreenshotFileManagerM6606d;
            globalScreenshotFileManagerM6606d.m6610e(this.f14740W2);
            ScreenshotToolbarContainerController screenshotToolbarContainerController5 = this.f14732O2;
            screenshotToolbarContainerController5.f15231B = -1;
            screenshotToolbarContainerController5.f15230A = Boolean.FALSE;
            if (this.f14739V2 != null) {
                try {
                    BitmapFactory.Options options2 = new BitmapFactory.Options();
                    options2.inPreferredConfig = Bitmap.Config.ARGB_8888;
                    str4 = str;
                    try {
                        Log.m6501a(str4, "Thumbnail :: " + this.f14739V2);
                        bitmapDecodeFile = BitmapFactory.decodeFile(this.f14739V2, options2);
                        new Thread(new RunnableC9803h(this, 8)).start();
                        if (bitmapDecodeFile == null) {
                            m7330c(false);
                        } else {
                            this.f14732O2.m7458h(bitmapDecodeFile, m7305H(), getInitialToolbarDelay(), false);
                        }
                    } catch (OutOfMemoryError e2) {
                        e = e2;
                        Log.m6502b(str4, "onGlobalScreenshotFileSaveCompleted : OutOfMemoryError occurred " + e);
                        return;
                    }
                } catch (OutOfMemoryError e11) {
                    e = e11;
                    str4 = str;
                }
            } else {
                str4 = str;
            }
            j11 = this.f14727J2;
            if (j11 == -1 && (screenshotFileStateM6608b = this.f14726I2.m6608b(j11)) != null && screenshotFileStateM6608b.f13369e) {
                Log.m6504d(str4, "onAttachedToWindow : GlobalScreenshot file ready");
                m7299B(screenshotFileStateM6608b);
                return;
            }
            return;
        }
        str = "MainUiViewForStandAlone";
        str2 = "ScreenshotToolbarContainerController";
        screenshotToolbarContainerController = screenshotToolbarContainerController4;
        z9 = zM7336m;
        z11 = zM6556b;
        mainUiViewForStandAlone = mainUiViewForStandAlone3;
        z12 = z16;
        z13 = true;
        viewFindViewById = viewFindViewById9.findViewById(R.id.tool_button_drawing);
        if (z12) {
            viewFindViewById.setTooltipText(context3.getString(R.string.edit));
        }
        viewFindViewById.setOnClickListener(viewOnClickListenerC13142a);
        viewFindViewById.setOnKeyListener(viewOnKeyListenerC7177i0);
        ViewHelper.m6754a(viewFindViewById);
        viewFindViewById2 = viewFindViewById9.findViewById(R.id.tool_button_share);
        if (z12) {
            viewFindViewById2.setTooltipText(context3.getString(R.string.share));
        }
        viewFindViewById2.setOnClickListener(viewOnClickListenerC13142a);
        viewFindViewById2.setOnKeyListener(viewOnKeyListenerC7177i0);
        ViewHelper.m6754a(viewFindViewById2);
        viewFindViewById3 = viewFindViewById9.findViewById(R.id.tool_button_smart_select);
        if (Rune.f13064h0) {
            str3 = str2;
            Log.m6507g(str3, "AI select button is not supported for smart select model");
            viewFindViewById3.setVisibility(8);
            ((FrameLayout) viewFindViewById9.findViewById(R.id.tool_button_smart_select_container)).setVisibility(8);
        } else {
            str3 = str2;
            if (Rune.f13062g0) {
                i11 = R.string.ai_select;
            } else {
                i11 = R.string.smart_select;
            }
            if (z12) {
                viewFindViewById3.setTooltipText(context3.getString(i11));
            }
            viewFindViewById3.setContentDescription(context3.getString(i11));
            viewFindViewById3.setOnClickListener(viewOnClickListenerC13142a);
            viewFindViewById3.setOnKeyListener(viewOnKeyListenerC7177i0);
            ViewHelper.m6754a(viewFindViewById3);
        }
        if (z11) {
            viewFindViewById9.findViewById(R.id.tool_button_tag_container).setVisibility(0);
            viewFindViewById6 = viewFindViewById9.findViewById(R.id.tool_button_tag);
            if (z12) {
                viewFindViewById6.setTooltipText(context3.getString(R.string.add_tag));
            }
            viewFindViewById6.setOnClickListener(viewOnClickListenerC13142a);
            viewFindViewById6.setOnKeyListener(viewOnKeyListenerC7177i0);
            ViewHelper.m6754a(viewFindViewById6);
        }
        CapturePluginManager.f12885a.getClass();
        if (CapturePluginManager.m6222b(context3, "addDeleteButton")) {
            viewFindViewById9.findViewById(R.id.tool_button_delete_container).setVisibility(0);
            viewFindViewById5 = viewFindViewById9.findViewById(R.id.tool_button_delete);
            if (z12) {
                viewFindViewById5.setTooltipText(context3.getString(R.string.notification_delete));
            }
            viewFindViewById5.setOnClickListener(viewOnClickListenerC13142a);
            viewFindViewById5.setOnKeyListener(viewOnKeyListenerC7177i0);
            ViewHelper.m6754a(viewFindViewById5);
        }
        screenshotToolbarContainerController2 = screenshotToolbarContainerController;
        screenshotToolbarContainerController2.f15259w.setHapticFeedbackEnabled(false);
        screenshotToolbarContainerController2.f15259w.setOnClickListener(viewOnClickListenerC13142a);
        screenshotToolbarContainerController2.f15259w.setOnLongClickListener(screenshotToolbarContainerController2.f15234E);
        if (z9) {
            Log.m6504d(str3, "setupActionListener : Partial capture mode enabled");
            mainUiViewForStandAlone2 = mainUiViewForStandAlone;
            mainUiViewForStandAlone2.findViewById(R.id.partial_image_container_layout).setVisibility(0);
        } else {
            mainUiViewForStandAlone2 = mainUiViewForStandAlone;
        }
        Point point3 = screenshotToolbarContainerController2.f15247k;
        viewFindViewById4 = mainUiViewForStandAlone2.findViewById(R.id.scroll_capture_action_button_stand_alone_container);
        resources = context3.getResources();
        paddingBottom = viewFindViewById4.getPaddingBottom();
        if (DeviceUtils.m6343u0()) {
            paddingBottom = resources.getDimensionPixelSize(R.dimen.stand_alone_thumbnail_tablet_landscape_margin_bottom);
        } else {
            paddingBottom = resources.getDimensionPixelSize(R.dimen.stand_alone_thumbnail_tablet_landscape_margin_bottom);
        }
        viewFindViewById4.setPadding(0, viewFindViewById4.getPaddingTop(), 0, paddingBottom);
        if (screenshotToolbarContainerController2.f15242f) {
            dimensionPixelSize = ((((resources.getDimensionPixelSize(R.dimen.stand_alone_toolbar_layout_container_height) - viewFindViewById4.getPaddingTop()) - paddingBottom) - resources.getDimensionPixelSize(R.dimen.toolbar_height)) / 2) + paddingBottom;
        } else {
            dimensionPixelSize = paddingBottom;
        }
        resources2 = context3.getResources();
        if (screenshotToolbarContainerController2.f15242f) {
            DisplayMetrics displayMetrics2 = context3.getResources().getDisplayMetrics();
            if (((int) (displayMetrics2.widthPixels / displayMetrics2.density)) >= 1080) {
            }
        } else {
            dimensionPixelSize2 = resources2.getDimensionPixelSize(R.dimen.capture_main_ui_thumbnail_margin_start);
        }
        point3.x = dimensionPixelSize2;
        point3.y = resources.getDimensionPixelSize(R.dimen.scroll_capture_thumbnail_margin_top) + StatusBarUtils.m6748a(context3);
        FrameLayout.LayoutParams layoutParams5 = (FrameLayout.LayoutParams) screenshotToolbarContainerController2.f15259w.getLayoutParams();
        int i18 = point3.x;
        layoutParams5.setMargins(i18, 0, i18, dimensionPixelSize);
        int dimensionPixelSize8 = resources.getDimensionPixelSize(R.dimen.stand_alone_thumbnail_toolbar_margin);
        dimensionPixelSize3 = context3.getResources().getDimensionPixelSize(R.dimen.capture_main_ui_capture_ai_capsule_bottom_padding);
        ((View) screenshotToolbarContainerController2.f15257u.getParent()).setPaddingRelative(point3.x, 0, 0, paddingBottom + dimensionPixelSize8 + dimensionPixelSize3);
        iM14160d = AbstractC6317a.m14160d(context3, R.dimen.screenshot_vision_text_layout_margin_end, screenshotToolbarContainerController2.f15244h);
        if (screenshotToolbarContainerController2.f15242f) {
            screenshotToolbarContainerController2.f15258v.setPaddingRelative(0, 0, iM14160d, dimensionPixelSize3);
        } else {
            screenshotToolbarContainerController2.f15258v.setPaddingRelative(0, 0, iM14160d, dimensionPixelSize3);
        }
        m7338s(findViewById(R.id.scroll_capture_action_button_stand_alone_container));
        screenshotToolbarContainerController3 = this.f14732O2;
        zM7306I = m7306I();
        Point pointM6342u3 = DeviceUtils.m6342u(screenshotToolbarContainerController3.m7452b());
        context = screenshotToolbarContainerController3.f15237a;
        resources3 = context.getResources();
        if (zM7306I) {
            z14 = z13;
        } else {
            z14 = z13;
        }
        screenshotToolbarContainerController3.f15250n = Boolean.valueOf(z14);
        FrameLayout frameLayout2 = (FrameLayout) findViewById(R.id.scroll_capture_action_button_stand_alone_container);
        LinearLayout.LayoutParams layoutParams6 = (LinearLayout.LayoutParams) frameLayout2.getLayoutParams();
        int dimensionPixelSize9 = resources3.getDimensionPixelSize(R.dimen.stand_alone_main_toolbar_margin_horizontal);
        layoutParams6.rightMargin = dimensionPixelSize9;
        layoutParams6.leftMargin = dimensionPixelSize9;
        frameLayout2.setLayoutParams(layoutParams6);
        viewGroup = (ViewGroup) findViewById(R.id.toolbar_btn_container);
        childCount = viewGroup.getChildCount();
        i13 = 0;
        while (i12 < childCount) {
            if (viewGroup.getChildAt(i12).getVisibility() == 0) {
                i13++;
            }
        }
        if (i13 <= 4) {
            dimensionPixelSize4 = resources3.getDimensionPixelSize(R.dimen.stand_alone_main_toolbar_padding_horizontal_4);
        } else {
            dimensionPixelSize4 = resources3.getDimensionPixelSize(R.dimen.stand_alone_main_toolbar_padding_horizontal_5);
        }
        viewGroup.setPadding(dimensionPixelSize4, 0, dimensionPixelSize4, 0);
        i14 = pointM6342u3.x - ((screenshotToolbarContainerController3.f15244h + dimensionPixelSize4) * 2);
        if (i13 != 0) {
            i15 = i14 / i13;
        } else {
            i15 = 0;
        }
        paddingStart = findViewById(R.id.toolbar_btn_container).getPaddingStart();
        if (screenshotToolbarContainerController3.f15250n.booleanValue()) {
            HashMap map2 = SamsungAnalyticsUtils.f13370a;
            SmartCaptureSamsungAnalyticsUtils.m6200f("340");
        } else {
            pointM6342u = DeviceUtils.m6342u(screenshotToolbarContainerController3.m7452b());
            resources4 = context.getResources();
            viewStub = (ViewStub) findViewById(R.id.smart_capture_guide_popup);
            if (viewStub != null) {
                screenshotToolbarContainerController3.f15260x = viewStub.inflate();
            }
            view = screenshotToolbarContainerController3.f15260x;
            if (view != null) {
                View viewFindViewById12 = view.findViewById(R.id.smart_capture_guided_tour_popup_side_bubble_right);
                LinearLayout.LayoutParams layoutParams7 = (LinearLayout.LayoutParams) viewFindViewById12.getLayoutParams();
                ViewGroup.LayoutParams layoutParams8 = screenshotToolbarContainerController3.f15260x.getLayoutParams();
                layoutParams8.width = (getResources().getInteger(R.integer.smart_capture_guide_popup_percent) * pointM6342u.x) / 100;
                screenshotToolbarContainerController3.f15260x.setPaddingRelative(0, 0, screenshotToolbarContainerController3.f15244h, 0);
                screenshotToolbarContainerController3.f15260x.setLayoutParams(layoutParams8);
                layoutParams7.width = (i15 / 2) + paddingStart;
                viewFindViewById12.setLayoutParams(layoutParams7);
                f11 = Settings.System.getFloat(context.getContentResolver(), "font_scale", 1.0f);
                dimensionPixelSize5 = resources4.getDimensionPixelSize(R.dimen.pin_guided_tour_popup_content_text_size);
                textView = (TextView) screenshotToolbarContainerController3.f15260x.findViewById(R.id.smart_capture_guided_tour_popup_content_text);
                if (f11 > 1.5f) {
                    textView.setTextSize(0, (dimensionPixelSize5 * 1.5f) / f11);
                } else {
                    textView.setTextSize(0, dimensionPixelSize5);
                }
                screenshotToolbarContainerController3.f15260x.setOnTouchListener(new ViewOnTouchListenerC6363a(2));
            } else {
                Log.m6502b(str3, "smartSelectGuideTourPopup is null");
            }
        }
        GlobalScreenshotFileManager globalScreenshotFileManagerM6606d2 = GlobalScreenshotFileManager.m6606d(context2);
        this.f14726I2 = globalScreenshotFileManagerM6606d2;
        globalScreenshotFileManagerM6606d2.m6610e(this.f14740W2);
        ScreenshotToolbarContainerController screenshotToolbarContainerController6 = this.f14732O2;
        screenshotToolbarContainerController6.f15231B = -1;
        screenshotToolbarContainerController6.f15230A = Boolean.FALSE;
        if (this.f14739V2 != null) {
            BitmapFactory.Options options3 = new BitmapFactory.Options();
            options3.inPreferredConfig = Bitmap.Config.ARGB_8888;
            str4 = str;
            Log.m6501a(str4, "Thumbnail :: " + this.f14739V2);
            bitmapDecodeFile = BitmapFactory.decodeFile(this.f14739V2, options3);
            new Thread(new RunnableC9803h(this, 8)).start();
            if (bitmapDecodeFile == null) {
                m7330c(false);
            } else {
                this.f14732O2.m7458h(bitmapDecodeFile, m7305H(), getInitialToolbarDelay(), false);
            }
        } else {
            str4 = str;
        }
        j11 = this.f14727J2;
        if (j11 == -1) {
        }
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        Log.m6504d("MainUiViewForStandAlone", "onConfigurationChanged");
        mo7287d();
        m7330c(false);
    }

    @Override // com.samsung.android.app.smartcapture.screenshot.ScrollCaptureAbstractMainUiView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        if (this.f14787a.m7366c()) {
            Log.m6502b("MainUiViewForStandAlone", "onDetachedFromWindow : Fragment is alive!");
            Log.m6504d("MainUiViewForStandAlone", "cancelUiAutoCloseTimer");
            this.f14790d.removeCallbacks(this.f14741X2);
        }
        ImageFileManager imageFileManager = this.f14725H2;
        if (imageFileManager != null) {
            Iterator it = imageFileManager.f13143a.iterator();
            while (it.hasNext()) {
                ((FileSaveTask) it.next()).mo6460c();
            }
        }
        GlobalScreenshotFileManager globalScreenshotFileManager = this.f14726I2;
        if (globalScreenshotFileManager != null) {
            globalScreenshotFileManager.m6612g(this.f14740W2);
        }
        super.onDetachedFromWindow();
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0026  */
    @Override // android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyUp(int i11, KeyEvent keyEvent) {
        int keyCode = keyEvent.getKeyCode();
        if (keyCode != 4) {
            if (keyCode == 61) {
                Log.m6504d("MainUiViewForStandAlone", "onKeyUp : moving focus");
                m7300C(0);
            } else if (keyCode != 134) {
                switch (keyCode) {
                    case 19:
                    case 20:
                    case 21:
                    case 22:
                        Log.m6504d("MainUiViewForStandAlone", "onKeyUp : moving focus");
                        m7300C(0);
                        break;
                }
            } else if (keyEvent.isAltPressed()) {
                Log.m6504d("MainUiViewForStandAlone", "onKeyUp : Alt + F4");
                m7330c(true);
            }
            return super.onKeyUp(i11, keyEvent);
        }
        Log.m6504d("MainUiViewForStandAlone", "onKeyUp : Back key  action = " + keyEvent.getAction());
        if (this.f14732O2.f15260x == null) {
            if (m7330c(true)) {
                HashMap map = SamsungAnalyticsUtils.f13370a;
                SmartCaptureSamsungAnalyticsUtils.m6196b("340", "3408", "Back");
            }
            return true;
        }
        SharedPreferences.Editor editorEdit = getContext().getSharedPreferences("smart_capture_guided_tour_popup", 0).edit();
        editorEdit.putBoolean("doNotShowAgainPopup", true);
        editorEdit.apply();
        mo7287d();
        m7300C(3500);
        return true;
    }

    @Override // com.samsung.android.app.smartcapture.screenshot.ScrollCaptureAbstractMainUiView
    /* JADX INFO: renamed from: p */
    public final void mo7291p(Intent intent) {
        long longExtra;
        String str;
        super.mo7291p(intent);
        setImportantForAccessibility(2);
        this.f14725H2 = new ImageFileManager();
        this.f14735R2 = new MultiWindowManagerReflection();
        int i11 = 1;
        int i12 = 0;
        Context context = this.f14789c;
        String strM19442h = null;
        if (intent != null) {
            String stringExtra = intent.getStringExtra("capturedFilePath");
            longExtra = intent.getLongExtra("transactionId", -1L);
            this.f14797l2 = intent.getStringExtra("extraCurrentFocusedPackage");
            if (!m7336m() || this.f14794i2.f13393g == null) {
                this.f14739V2 = this.f14794i2.f13393g;
            } else {
                this.f14790d.post(new RunnableC9803h(this, i11));
                this.f14739V2 = null;
            }
            String str2 = this.f14794i2.f13394h;
            if (str2 != null && stringExtra != null) {
                AssistContentUpdater.f14853a.getClass();
                AbstractC6405j.m14278f(context, "context");
                SharedPreferences sharedPreferences = context.getSharedPreferences("assist_content_url_update", 0);
                AbstractC6405j.m14275c(sharedPreferences);
                SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                String string = sharedPreferences.getString(str2, null);
                C13113q c13113q = new C13113q();
                if (string != null) {
                    Log.m6501a("AssistContentUpdater", "Intent already received");
                    String strMo3828t = AbstractC12634sf.m22163c(string).m3825q().m22587A("url").mo3828t();
                    if (MediaUtils.m6433c(context, stringExtra) == -1) {
                        Log.m6501a("AssistContentUpdater", "File not saved");
                        editorEdit.putString(stringExtra, strMo3828t);
                    } else {
                        MediaUtils.m6439i(context, stringExtra, strMo3828t);
                    }
                    editorEdit.remove(str2);
                } else {
                    c13113q.m22593y("filePath", stringExtra);
                    editorEdit.putString(str2, c13113q.toString());
                    Log.m6504d("AssistContentUpdater", "Intent not received");
                }
                editorEdit.apply();
            }
            strM19442h = stringExtra;
        } else {
            longExtra = -1;
        }
        if (strM19442h == null) {
            Log.m6504d("ScrollCaptureAbstractMainUiView", "onCreate : No image file information present");
            strM19442h = AbstractC10177l0.m19442h(CaptureUtils.m6727l(getContext(), true), "/", FileUtils.m6413o(System.currentTimeMillis(), DeviceUtils.m6280E(getContext()), "jpg"));
        }
        if (longExtra != -1) {
            this.f14725H2.f13143a.add(0, new GlobalScreenshotTask(context, strM19442h, longExtra));
        }
        this.f14727J2 = longExtra;
        this.f14729L2 = strM19442h;
        Log.m6504d("MainUiViewForStandAlone", "onCreate : " + longExtra + "  " + strM19442h);
        GlobalScreenshotParams globalScreenshotParams = this.f14794i2;
        if (globalScreenshotParams != null) {
            this.f14795j2 = this.f14735R2.m6585l(globalScreenshotParams.f13389c, DeviceUtils.m6336r(context));
            this.f14796k2 = this.f14735R2.f13340f;
        }
        if (this.f14735R2.m6590t()) {
            List listM6587o = this.f14735R2.m6587o();
            if (listM6587o == null || listM6587o.isEmpty()) {
                str = "0_0";
            } else {
                Iterator it = listM6587o.iterator();
                int i13 = 0;
                while (it.hasNext()) {
                    int iM6579p = MultiWindowManagerReflection.m6579p(MultiWindowManagerReflection.m6577i((ActivityManager.RunningTaskInfo) it.next()));
                    if (MultiWindowManagerReflection.m6581u(iM6579p)) {
                        i12++;
                    } else if (iM6579p == 5) {
                        i13++;
                    }
                }
                str = i12 + "_" + i13;
            }
            HashMap map = SamsungAnalyticsUtils.f13370a;
            SmartCaptureSamsungAnalyticsUtils.m6196b("340", "3409", str);
        }
        Context context2 = getContext();
        ImageFileManager imageFileManager = this.f14725H2;
        String str3 = this.f14729L2;
        C6365a c6365a = new C6365a(4, this);
        ImagePreparer imagePreparer = new ImagePreparer();
        imagePreparer.f15206c = context2;
        imagePreparer.f15204a = imageFileManager;
        imagePreparer.f15205b = str3;
        imagePreparer.f15207d = c6365a;
        this.f14730M2 = imagePreparer;
        ScreenshotToolbarContainerController screenshotToolbarContainerController = new ScreenshotToolbarContainerController(context, this, new C24761());
        this.f14732O2 = screenshotToolbarContainerController;
        screenshotToolbarContainerController.f15238b = this.f14729L2;
        screenshotToolbarContainerController.f15248l = this.f14794i2;
        screenshotToolbarContainerController.f15259w = (RevealImageView) screenshotToolbarContainerController.f15252p.findViewById(R.id.thumb_animation_view);
        MultiWindowManagerReflection multiWindowManagerReflection = new MultiWindowManagerReflection();
        GlobalScreenshotParams globalScreenshotParams2 = screenshotToolbarContainerController.f15248l;
        if (globalScreenshotParams2 != null) {
            screenshotToolbarContainerController.f15249m = multiWindowManagerReflection.m6585l(globalScreenshotParams2.f13389c, DeviceUtils.m6336r(screenshotToolbarContainerController.f15237a));
        }
    }

    @Override // com.samsung.android.app.smartcapture.screenshot.ScrollCaptureAbstractMainUiView
    /* JADX INFO: renamed from: q */
    public final void mo7310q() {
        Log.m6504d("MainUiViewForStandAlone", "onDestroy()");
        if (this.f14805s2) {
            return;
        }
        m7303F(new RunnableC2794a(11));
    }

    public void setProgressVisibilityForTextExtraction(boolean z9) {
        Log.m6501a("MainUiViewForStandAlone", "setProgressVisibilityForTextExtraction : " + z9);
        int i11 = z9 ? 0 : 8;
        findViewById(R.id.progress_container).setVisibility(i11);
        findViewById(R.id.progress_dialog).setVisibility(i11);
    }

    @Override // com.samsung.android.app.smartcapture.screenshot.ScrollCaptureAbstractMainUiView
    public void setScrollButtonEnabled(boolean z9) {
        if (!this.f14793h2) {
            z9 = false;
        }
        this.f14790d.post(new RunnableC0315g(this, 3, z9));
    }

    @Override // com.samsung.android.app.smartcapture.screenshot.ScrollCaptureAbstractMainUiView
    /* JADX INFO: renamed from: w */
    public final void mo7292w() {
        this.f14790d.post(new RunnableC9803h(this, 4));
    }

    @Override // com.samsung.android.app.smartcapture.screenshot.ScrollCaptureAbstractMainUiView
    /* JADX INFO: renamed from: x */
    public final void mo7293x() {
        m7309L();
    }
}
