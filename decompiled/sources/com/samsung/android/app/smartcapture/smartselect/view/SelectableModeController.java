package com.samsung.android.app.smartcapture.smartselect.view;

import af.C0254l;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Handler;
import android.os.Message;
import android.view.DisplayCutout;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.WindowInsets;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.animation.PathInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import cm.C1707a;
import com.samsung.android.app.SemUiSupportService;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.baseutil.analytics.SmartCaptureSamsungAnalyticsUtils;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import com.samsung.android.app.smartcapture.baseutil.feature.Rune;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import com.samsung.android.app.smartcapture.baseutil.sep.SepWrapper;
import com.samsung.android.app.smartcapture.baseutil.view.CustomToast;
import com.samsung.android.app.smartcapture.baseutil.view.NavigationBarUtils;
import com.samsung.android.app.smartcapture.baseutil.view.TaskBarUtils;
import com.samsung.android.app.smartcapture.baseutil.view.ViewHelper;
import com.samsung.android.app.smartcapture.smartselect.R$id;
import com.samsung.android.app.smartcapture.smartselect.SmartClipMainService;
import com.samsung.android.app.smartcapture.smartselect.clip.ClipperRunner;
import com.samsung.android.app.smartcapture.smartselect.preview.MoveAnimationSet;
import com.samsung.android.app.smartcapture.smartselect.util.SamsungAnalyticsUtil;
import com.samsung.android.app.smartcapture.smartselect.util.SmartClipUtils;
import com.samsung.android.app.smartcapture.smartselect.view.SelectableModeController;
import com.samsung.android.app.smartcapture.toolbar.view.ToolbarHelper;
import com.samsung.android.view.animation.SineInOut80;
import p264kj.ViewOnApplyWindowInsetsListenerC6364b;
import p264kj.ViewOnTouchListenerC6363a;

/* JADX INFO: loaded from: classes.dex */
public class SelectableModeController implements View.OnClickListener {

    /* JADX INFO: renamed from: H */
    public final FrameLayout f16321H;

    /* JADX INFO: renamed from: L */
    public final FrameLayout f16322L;

    /* JADX INFO: renamed from: M */
    public final FrameLayout f16323M;

    /* JADX INFO: renamed from: Q */
    public final View f16324Q;

    /* JADX INFO: renamed from: V1 */
    public final C0254l f16325V1;

    /* JADX INFO: renamed from: X */
    public final View f16326X;

    /* JADX INFO: renamed from: Y */
    public View f16327Y;

    /* JADX INFO: renamed from: Z */
    public View f16328Z;

    /* JADX INFO: renamed from: a */
    public final SmartClipMainService f16329a;

    /* JADX INFO: renamed from: b */
    public final SmartClipMainService f16330b;

    /* JADX INFO: renamed from: c */
    public final View f16331c;

    /* JADX INFO: renamed from: d */
    public final FrameLayout f16332d;

    /* JADX INFO: renamed from: e */
    public final FrameLayout f16333e;

    /* JADX INFO: renamed from: f */
    public final FrameLayout f16334f;

    /* JADX INFO: renamed from: h2 */
    public int f16335h2;

    /* JADX INFO: renamed from: i2 */
    public int f16336i2;

    /* JADX INFO: renamed from: j2 */
    public int f16337j2;

    /* JADX INFO: renamed from: m2 */
    public final boolean f16340m2;

    /* JADX INFO: renamed from: n2 */
    public int f16341n2;

    /* JADX INFO: renamed from: s */
    public final FrameLayout f16343s;

    /* JADX INFO: renamed from: k2 */
    public boolean f16338k2 = false;

    /* JADX INFO: renamed from: l2 */
    public boolean f16339l2 = false;

    /* JADX INFO: renamed from: o2 */
    public final Handler f16342o2 = new Handler() { // from class: com.samsung.android.app.smartcapture.smartselect.view.SelectableModeController.1
        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            super.handleMessage(message);
            removeMessages(0);
            SelectableModeController.this.f16339l2 = false;
        }
    };

    /* JADX INFO: renamed from: com.samsung.android.app.smartcapture.smartselect.view.SelectableModeController$5 */
    public static /* synthetic */ class C26145 {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f16350a;

        static {
            int[] iArr = new int[SmartClipUtils.SelectMode.values().length];
            f16350a = iArr;
            try {
                iArr[SmartClipUtils.SelectMode.RECTANGLE_MODE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f16350a[SmartClipUtils.SelectMode.LASSO_MODE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f16350a[SmartClipUtils.SelectMode.OVAL_MODE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f16350a[SmartClipUtils.SelectMode.AGIF_MODE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f16350a[SmartClipUtils.SelectMode.PIN_MODE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SelectableModeController(SmartClipMainService smartClipMainService, SmartClipMainService smartClipMainService2, View view, C0254l c0254l) {
        this.f16329a = smartClipMainService;
        this.f16330b = smartClipMainService2;
        this.f16325V1 = c0254l;
        boolean zM6311e0 = DeviceUtils.m6311e0(smartClipMainService);
        this.f16340m2 = zM6311e0;
        this.f16341n2 = smartClipMainService.getResources().getConfiguration().orientation;
        this.f16326X = view.findViewById(R.id.toast_popup_container);
        final View viewFindViewById = view.findViewById(R.id.toolbar_top);
        this.f16324Q = viewFindViewById;
        viewFindViewById.setOnApplyWindowInsetsListener(new View.OnApplyWindowInsetsListener() { // from class: nk.h
            @Override // android.view.View.OnApplyWindowInsetsListener
            public final WindowInsets onApplyWindowInsets(View view2, WindowInsets windowInsets) {
                SelectableModeController selectableModeController = this.f31659a;
                SemUiSupportService semUiSupportService = selectableModeController.f16329a;
                Resources resources = semUiSupportService.getResources();
                int stableInsetLeft = windowInsets.getStableInsetLeft();
                int stableInsetRight = windowInsets.getStableInsetRight();
                DisplayCutout displayCutout = windowInsets.getDisplayCutout();
                if (displayCutout != null) {
                    stableInsetLeft = displayCutout.getSafeInsetLeft() + windowInsets.getStableInsetLeft();
                    stableInsetRight = displayCutout.getSafeInsetRight() + windowInsets.getStableInsetRight();
                }
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) viewFindViewById.getLayoutParams();
                layoutParams.leftMargin = stableInsetLeft / 2;
                layoutParams.rightMargin = stableInsetRight / 2;
                View viewFindViewById2 = selectableModeController.f16324Q.findViewById(R.id.toolbar_background_for_anim);
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) viewFindViewById2.getLayoutParams();
                int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.toolbar_bottom_margin);
                Configuration configuration = resources.getConfiguration();
                layoutParams2.bottomMargin = windowInsets.getStableInsetBottom() + dimensionPixelSize;
                if (NavigationBarUtils.m6738d(semUiSupportService) && configuration.orientation == 1) {
                    if (TaskBarUtils.m6752c(semUiSupportService)) {
                        layoutParams2.bottomMargin = DeviceUtils.m6284I(semUiSupportService, WindowInsets.Type.navigationBars() | WindowInsets.Type.systemBars(), false).bottom + dimensionPixelSize;
                    } else {
                        layoutParams2.bottomMargin = resources.getDimensionPixelSize(R.dimen.gesture_navigation_bar_bottom_margin);
                    }
                }
                viewFindViewById2.setLayoutParams(layoutParams2);
                return windowInsets;
            }
        });
        View view2 = this.f16326X;
        view2.setOnApplyWindowInsetsListener(new ViewOnApplyWindowInsetsListenerC6364b(3, view2));
        FrameLayout frameLayout = (FrameLayout) this.f16324Q.findViewById(R.id.rectangleBtnContainer);
        this.f16332d = frameLayout;
        frameLayout.setOnClickListener(this);
        this.f16332d.setTooltipText(smartClipMainService.getResources().getString(R.string.toolbar_menu_rectangle));
        FrameLayout frameLayout2 = (FrameLayout) this.f16324Q.findViewById(R.id.lassoBtnContainer);
        this.f16334f = frameLayout2;
        frameLayout2.setOnClickListener(this);
        this.f16334f.setTooltipText(smartClipMainService.getResources().getString(R.string.toolbar_menu_lasso));
        FrameLayout frameLayout3 = (FrameLayout) this.f16324Q.findViewById(R.id.ovalBtnContainer);
        this.f16333e = frameLayout3;
        frameLayout3.setOnClickListener(this);
        this.f16333e.setTooltipText(smartClipMainService.getResources().getString(R.string.toolbar_menu_oval));
        FrameLayout frameLayout4 = (FrameLayout) this.f16324Q.findViewById(R.id.gifBtnContainer);
        this.f16343s = frameLayout4;
        frameLayout4.setOnClickListener(this);
        this.f16343s.setTooltipText(smartClipMainService.getResources().getString(R.string.toolbar_menu_animation));
        FrameLayout frameLayout5 = (FrameLayout) this.f16324Q.findViewById(R.id.pinBtnContainer);
        this.f16321H = frameLayout5;
        frameLayout5.setOnClickListener(this);
        this.f16321H.setTooltipText(smartClipMainService.getResources().getString(R.string.preview_pin_insert));
        FrameLayout frameLayout6 = (FrameLayout) this.f16324Q.findViewById(R.id.closeBtn);
        this.f16322L = frameLayout6;
        FrameLayout frameLayout7 = (FrameLayout) frameLayout6.findViewById(R.id.smart_select_close_btn_action_view);
        this.f16323M = frameLayout7;
        frameLayout7.setOnClickListener(this);
        SepWrapper.View.m6674a(this.f16323M);
        ImageView imageView = (ImageView) this.f16323M.findViewById(R.id.close_btn_image);
        if (zM6311e0) {
            imageView.setImageResource(R.drawable.toolbar_reduce_ic_open);
        }
        SmartClipUtils.SelectMode selectMode = SmartClipUtils.SelectMode.RECTANGLE_MODE;
        smartClipMainService2.f15716c = selectMode;
        m7801b();
        this.f16332d.setSelected(true);
        m7804e(smartClipMainService2.f15716c, false);
        m7804e(selectMode, true);
        m7802c();
        m7805f();
        m7809j(view);
        this.f16331c = this.f16324Q.findViewById(R.id.blurView);
        Resources resources = smartClipMainService.getResources();
        ViewHelper.m6761h(this.f16331c, resources.getDimensionPixelSize(R.dimen.stand_alone_capture_shape_radius), resources.getColor(R.color.capture_standalone_background), smartClipMainService2.f15735v2);
        SmartCaptureSamsungAnalyticsUtils.m6200f("300");
    }

    /* JADX INFO: renamed from: a */
    public final void m7800a() {
        Resources resources = this.f16329a.getResources();
        int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.toolbar_buttons_start_margin);
        int dimensionPixelSize2 = (this.f16335h2 - dimensionPixelSize) - resources.getDimensionPixelSize(R.dimen.smart_select_menu_toolbar_end_margin);
        View viewFindViewById = this.f16324Q.findViewById(R.id.topToolbarMenuContainer);
        if (viewFindViewById != null) {
            ViewGroup.LayoutParams layoutParams = viewFindViewById.getLayoutParams();
            layoutParams.width = dimensionPixelSize2;
            viewFindViewById.setLayoutParams(layoutParams);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m7801b() {
        this.f16332d.setSelected(false);
        this.f16334f.setSelected(false);
        this.f16333e.setSelected(false);
        this.f16321H.setSelected(false);
        this.f16343s.setSelected(false);
    }

    /* JADX INFO: renamed from: c */
    public final void m7802c() {
        this.f16332d.setElevation(0.9f);
        this.f16334f.setElevation(0.8f);
        this.f16333e.setElevation(0.7f);
        this.f16321H.setElevation(0.6f);
        this.f16343s.setElevation(0.5f);
        int i11 = C26145.f16350a[this.f16330b.f15716c.ordinal()];
        if (i11 == 1) {
            this.f16332d.setElevation(1.0f);
            return;
        }
        if (i11 == 2) {
            this.f16334f.setElevation(1.0f);
            return;
        }
        if (i11 == 3) {
            this.f16333e.setElevation(1.0f);
        } else if (i11 == 4) {
            this.f16343s.setElevation(1.0f);
        } else {
            if (i11 != 5) {
                return;
            }
            this.f16321H.setElevation(1.0f);
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m7803d(SmartClipUtils.SelectMode selectMode) {
        ClipperRunner clipperRunner;
        SmartClipUtils.SelectMode selectMode2 = SmartClipUtils.SelectMode.AGIF_MODE;
        SmartClipMainService smartClipMainService = this.f16330b;
        if (selectMode != selectMode2 && (clipperRunner = smartClipMainService.f15712Y) != null) {
            clipperRunner.m7635b();
        }
        if (smartClipMainService.f15716c != selectMode) {
            m7804e(smartClipMainService.f15716c, false);
            m7804e(selectMode, true);
        }
        SmartClipMainService smartClipMainService2 = (SmartClipMainService) this.f16325V1.f754b;
        if (selectMode != smartClipMainService2.f15716c) {
            smartClipMainService2.f15716c = selectMode;
            smartClipMainService2.m7621n();
        }
        Log.m6501a("SelectableModeController", "mIsToolbarCollapsed :" + this.f16338k2);
        if (this.f16338k2) {
            m7810k();
        } else {
            m7807h();
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m7804e(SmartClipUtils.SelectMode selectMode, boolean z9) {
        ImageView imageView;
        int i11 = C26145.f16350a[selectMode.ordinal()];
        if (i11 == 1) {
            imageView = (ImageView) this.f16332d.findViewById(R.id.rectangleBtn);
        } else if (i11 == 2) {
            imageView = (ImageView) this.f16334f.findViewById(R.id.lassoBtn);
        } else if (i11 != 3) {
            imageView = i11 != 5 ? null : (ImageView) this.f16321H.findViewById(R.id.pinBtn);
        } else {
            imageView = (ImageView) this.f16333e.findViewById(R.id.ovalBtn);
        }
        if (imageView != null) {
            imageView.setSelected(z9);
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m7805f() {
        SemUiSupportService semUiSupportService = this.f16329a;
        this.f16335h2 = ToolbarHelper.m8322a(semUiSupportService, DeviceUtils.m6350y(semUiSupportService));
        ((LinearLayout.LayoutParams) this.f16324Q.getLayoutParams()).width = this.f16335h2;
        this.f16336i2 = semUiSupportService.getResources().getDimensionPixelSize(R.dimen.toolbar_buttons_start_margin);
        this.f16337j2 = semUiSupportService.getResources().getDimensionPixelSize(R.dimen.smart_select_menu_toolbar_end_margin);
    }

    /* JADX INFO: renamed from: g */
    public final void m7806g(View view) {
        if (this.f16329a.getSharedPreferences("smart_select_guided_tour_popup", 0).getBoolean("doNotShowAgainPopup", false) || Rune.f13065i) {
            return;
        }
        ViewStub viewStub = (ViewStub) view.findViewById(R.id.smart_select_gif_guide_stub);
        if (viewStub != null) {
            this.f16327Y = viewStub.inflate();
        }
        this.f16327Y.setOnTouchListener(new ViewOnTouchListenerC6363a(2));
        this.f16328Z = this.f16327Y.findViewById(R$id.smart_select_guided_tour_popup_content_text);
        ViewGroup.LayoutParams layoutParams = this.f16327Y.getLayoutParams();
        this.f16328Z.measure(0, 0);
        int measuredWidth = this.f16328Z.getMeasuredWidth();
        Rect rectM6336r = DeviceUtils.m6336r(this.f16329a);
        Point point = new Point(rectM6336r.width(), rectM6336r.height());
        Resources resources = this.f16329a.getResources();
        int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.smart_select_guided_tour_popup_min_width);
        int i11 = (int) (point.x * 0.75f);
        if (measuredWidth < dimensionPixelSize) {
            layoutParams.width = dimensionPixelSize;
        } else {
            layoutParams.width = Math.min(measuredWidth, i11);
        }
        this.f16327Y.setLayoutParams(layoutParams);
        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) this.f16324Q.getLayoutParams();
        int i12 = point.x;
        float dimensionPixelSize2 = resources.getDimensionPixelSize(R.dimen.smart_select_guided_tour_popup_side_bubble_width) + ((((((i12 - ((i12 - this.f16335h2) / 2)) - (layoutParams2.rightMargin - layoutParams2.leftMargin)) - (this.f16343s.getMeasuredWidth() / 2)) - this.f16321H.getMeasuredWidth()) - layoutParams.width) - resources.getDimensionPixelSize(R.dimen.smart_select_menu_toolbar_end_margin));
        if (this.f16340m2) {
            this.f16327Y.setX(-dimensionPixelSize2);
        } else {
            this.f16327Y.setX(dimensionPixelSize2);
        }
        this.f16327Y.setVisibility(0);
    }

    /* JADX INFO: renamed from: h */
    public final void m7807h() {
        m7800a();
        SemUiSupportService semUiSupportService = this.f16329a;
        MoveAnimationSet moveAnimationSet = new MoveAnimationSet(semUiSupportService);
        MoveAnimationSet moveAnimationSet2 = new MoveAnimationSet(semUiSupportService);
        MoveAnimationSet moveAnimationSet3 = new MoveAnimationSet(semUiSupportService);
        MoveAnimationSet moveAnimationSet4 = new MoveAnimationSet(semUiSupportService);
        MoveAnimationSet moveAnimationSet5 = new MoveAnimationSet(semUiSupportService);
        moveAnimationSet.m7687f(this.f16332d, this.f16321H.getX());
        moveAnimationSet2.m7687f(this.f16334f, this.f16321H.getX());
        moveAnimationSet3.m7687f(this.f16333e, this.f16321H.getX());
        moveAnimationSet4.m7687f(this.f16343s, this.f16321H.getX());
        final float x2 = this.f16332d.getX() - this.f16322L.getX();
        if (this.f16340m2) {
            moveAnimationSet5.m7687f(this.f16322L, this.f16321H.getMeasuredWidth());
        } else {
            moveAnimationSet5.m7687f(this.f16322L, this.f16321H.getX() - x2);
        }
        moveAnimationSet3.m6699c(330L);
        moveAnimationSet3.m6701e(null);
        moveAnimationSet2.m6699c(330L);
        moveAnimationSet2.m6701e(null);
        moveAnimationSet4.m6699c(330L);
        moveAnimationSet4.m6701e(null);
        moveAnimationSet5.m6699c(330L);
        moveAnimationSet5.m6701e(null);
        moveAnimationSet.m6699c(330L);
        this.f16322L.animate().rotationY(180.0f).setDuration(330L).start();
        m7808i(false);
        moveAnimationSet.m6701e(new Animator.AnimatorListener() { // from class: com.samsung.android.app.smartcapture.smartselect.view.SelectableModeController.4
            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                SelectableModeController selectableModeController = SelectableModeController.this;
                int measuredWidth = selectableModeController.f16332d.getMeasuredWidth();
                ViewGroup.LayoutParams layoutParams = selectableModeController.f16324Q.findViewById(R.id.topToolbarMenuContainer).getLayoutParams();
                layoutParams.width = measuredWidth;
                selectableModeController.f16324Q.findViewById(R.id.topToolbarMenuContainer).setLayoutParams(layoutParams);
                FrameLayout frameLayout = selectableModeController.f16323M;
                SemUiSupportService semUiSupportService2 = selectableModeController.f16329a;
                frameLayout.setContentDescription(semUiSupportService2.getResources().getString(R.string.expand));
                selectableModeController.f16323M.setTooltipText(semUiSupportService2.getResources().getString(R.string.expand));
                selectableModeController.f16322L.setContentDescription(semUiSupportService2.getResources().getString(R.string.expand));
                selectableModeController.f16322L.setTooltipText(semUiSupportService2.getResources().getString(R.string.expand));
                selectableModeController.f16322L.performAccessibilityAction(128, null);
                selectableModeController.f16332d.setVisibility(8);
                selectableModeController.f16334f.setVisibility(8);
                selectableModeController.f16333e.setVisibility(8);
                selectableModeController.f16343s.setVisibility(8);
                selectableModeController.f16321H.setVisibility(8);
                SmartClipMainService smartClipMainService = selectableModeController.f16330b;
                if (smartClipMainService.f15716c.equals(SmartClipUtils.SelectMode.RECTANGLE_MODE)) {
                    selectableModeController.f16332d.setVisibility(0);
                } else if (smartClipMainService.f15716c.equals(SmartClipUtils.SelectMode.LASSO_MODE)) {
                    selectableModeController.f16334f.setVisibility(0);
                } else if (smartClipMainService.f15716c.equals(SmartClipUtils.SelectMode.OVAL_MODE)) {
                    selectableModeController.f16333e.setVisibility(0);
                } else if (smartClipMainService.f15716c.equals(SmartClipUtils.SelectMode.AGIF_MODE)) {
                    selectableModeController.f16343s.setVisibility(0);
                } else if (smartClipMainService.f15716c.equals(SmartClipUtils.SelectMode.PIN_MODE)) {
                    selectableModeController.f16321H.setVisibility(0);
                }
                if (selectableModeController.f16340m2) {
                    selectableModeController.f16321H.setX(0.0f);
                    selectableModeController.f16343s.setX(measuredWidth);
                    selectableModeController.f16333e.setX(measuredWidth * 2);
                    selectableModeController.f16334f.setX(measuredWidth * 3);
                    selectableModeController.f16332d.setX(measuredWidth * 4);
                    selectableModeController.f16322L.setX(measuredWidth * 5);
                } else {
                    selectableModeController.f16322L.setX(-x2);
                    selectableModeController.f16332d.setX(0.0f);
                    selectableModeController.f16334f.setX(measuredWidth);
                    selectableModeController.f16333e.setX(measuredWidth * 2);
                    selectableModeController.f16343s.setX(measuredWidth * 3);
                    selectableModeController.f16321H.setX(measuredWidth * 4);
                }
                selectableModeController.f16338k2 = true;
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
            }
        });
    }

    /* JADX INFO: renamed from: i */
    public final void m7808i(boolean z9) {
        int measuredWidth;
        int measuredWidth2;
        View viewFindViewById = this.f16324Q.findViewById(R.id.toolbar_background_for_anim);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) viewFindViewById.getLayoutParams();
        Resources resources = this.f16329a.getResources();
        int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.toolbar_buttons_start_margin);
        int dimensionPixelSize2 = resources.getDimensionPixelSize(R.dimen.smart_select_menu_toolbar_end_margin);
        if (z9) {
            measuredWidth = viewFindViewById.getMeasuredWidth();
            measuredWidth2 = this.f16335h2;
        } else {
            measuredWidth = viewFindViewById.getMeasuredWidth();
            measuredWidth2 = dimensionPixelSize2 + this.f16321H.getMeasuredWidth() + dimensionPixelSize;
        }
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(measuredWidth, measuredWidth2);
        valueAnimatorOfInt.setInterpolator(new PathInterpolator(0.33f, 0.0f, 0.1f, 1.0f));
        valueAnimatorOfInt.setDuration(330L);
        valueAnimatorOfInt.addUpdateListener(new C1707a(this, layoutParams, viewFindViewById, 3));
        valueAnimatorOfInt.start();
    }

    /* JADX INFO: renamed from: j */
    public final void m7809j(final View view) {
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(this.f16329a, R.anim.top_toolbar_move_down);
        animationLoadAnimation.setInterpolator(new SineInOut80());
        animationLoadAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: com.samsung.android.app.smartcapture.smartselect.view.SelectableModeController.2
            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationEnd(Animation animation) {
                SelectableModeController.this.m7806g(view);
            }

            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationRepeat(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationStart(Animation animation) {
            }
        });
        View view2 = this.f16324Q;
        view2.setVisibility(0);
        view2.startAnimation(animationLoadAnimation);
    }

    /* JADX INFO: renamed from: k */
    public final void m7810k() {
        m7800a();
        int i11 = ((this.f16335h2 - this.f16336i2) - this.f16337j2) / 5;
        this.f16332d.setVisibility(0);
        this.f16334f.setVisibility(0);
        this.f16333e.setVisibility(0);
        this.f16343s.setVisibility(0);
        this.f16321H.setVisibility(0);
        SemUiSupportService semUiSupportService = this.f16329a;
        MoveAnimationSet moveAnimationSet = new MoveAnimationSet(semUiSupportService);
        MoveAnimationSet moveAnimationSet2 = new MoveAnimationSet(semUiSupportService);
        MoveAnimationSet moveAnimationSet3 = new MoveAnimationSet(semUiSupportService);
        MoveAnimationSet moveAnimationSet4 = new MoveAnimationSet(semUiSupportService);
        MoveAnimationSet moveAnimationSet5 = new MoveAnimationSet(semUiSupportService);
        MoveAnimationSet moveAnimationSet6 = new MoveAnimationSet(semUiSupportService);
        m7808i(true);
        float x2 = this.f16322L.getX();
        boolean z9 = this.f16340m2;
        if (z9) {
            moveAnimationSet.m7687f(this.f16322L, i11 * 5);
            moveAnimationSet2.m7687f(this.f16332d, i11 * 4);
            moveAnimationSet3.m7687f(this.f16334f, i11 * 3);
            moveAnimationSet4.m7687f(this.f16333e, i11 * 2);
            moveAnimationSet5.m7687f(this.f16343s, i11);
            moveAnimationSet6.m7687f(this.f16321H, 0.0f);
        } else {
            moveAnimationSet.m7687f(this.f16322L, x2);
            moveAnimationSet2.m7687f(this.f16332d, 0.0f);
            moveAnimationSet3.m7687f(this.f16334f, i11);
            moveAnimationSet4.m7687f(this.f16333e, i11 * 2);
            moveAnimationSet5.m7687f(this.f16343s, i11 * 3);
            moveAnimationSet6.m7687f(this.f16321H, i11 * 4);
        }
        if (z9) {
            this.f16321H.setX(0.0f);
            this.f16343s.setX(0.0f);
            this.f16333e.setX(0.0f);
            this.f16334f.setX(0.0f);
            this.f16332d.setX(0.0f);
            this.f16322L.setX(i11);
        } else {
            float f11 = i11 * 4;
            this.f16322L.setX(x2 + f11);
            this.f16332d.setX(f11);
            this.f16334f.setX(f11);
            this.f16333e.setX(f11);
            this.f16343s.setX(f11);
            this.f16321H.setX(f11);
        }
        moveAnimationSet6.m6699c(330L);
        moveAnimationSet6.m6701e(null);
        moveAnimationSet5.m6699c(330L);
        moveAnimationSet5.m6701e(null);
        moveAnimationSet4.m6699c(330L);
        moveAnimationSet4.m6701e(null);
        moveAnimationSet3.m6699c(330L);
        moveAnimationSet3.m6701e(null);
        moveAnimationSet.m6699c(330L);
        moveAnimationSet.m6701e(null);
        moveAnimationSet2.m6699c(330L);
        this.f16322L.animate().rotationY(0.0f).setDuration(330L).start();
        moveAnimationSet2.m6701e(new Animator.AnimatorListener() { // from class: com.samsung.android.app.smartcapture.smartselect.view.SelectableModeController.3
            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                SelectableModeController selectableModeController = SelectableModeController.this;
                FrameLayout frameLayout = selectableModeController.f16323M;
                SemUiSupportService semUiSupportService2 = selectableModeController.f16329a;
                frameLayout.setContentDescription(semUiSupportService2.getResources().getString(R.string.collapse));
                selectableModeController.f16323M.setTooltipText(semUiSupportService2.getResources().getString(R.string.collapse));
                selectableModeController.f16322L.setContentDescription(semUiSupportService2.getResources().getString(R.string.collapse));
                selectableModeController.f16322L.setTooltipText(semUiSupportService2.getResources().getString(R.string.collapse));
                selectableModeController.f16322L.performAccessibilityAction(128, null);
                int measuredWidth = selectableModeController.f16332d.getMeasuredWidth();
                if (selectableModeController.f16340m2) {
                    int i12 = measuredWidth * 5;
                    selectableModeController.f16322L.setLeft(i12);
                    selectableModeController.f16322L.setX(i12);
                    int i13 = measuredWidth * 4;
                    selectableModeController.f16332d.setLeft(i13);
                    selectableModeController.f16332d.setX(i13);
                    int i14 = measuredWidth * 3;
                    selectableModeController.f16334f.setLeft(i14);
                    selectableModeController.f16334f.setX(i14);
                    int i15 = measuredWidth * 2;
                    selectableModeController.f16333e.setLeft(i15);
                    selectableModeController.f16333e.setX(i15);
                    selectableModeController.f16343s.setLeft(measuredWidth);
                    selectableModeController.f16343s.setX(measuredWidth);
                    selectableModeController.f16321H.setLeft(0);
                    selectableModeController.f16321H.setX(0.0f);
                } else {
                    selectableModeController.f16322L.setLeft(0);
                    selectableModeController.f16322L.setX(0.0f);
                    selectableModeController.f16332d.setLeft(0);
                    selectableModeController.f16332d.setX(0.0f);
                    selectableModeController.f16334f.setLeft(measuredWidth);
                    selectableModeController.f16334f.setX(measuredWidth);
                    int i16 = measuredWidth * 2;
                    selectableModeController.f16333e.setLeft(i16);
                    selectableModeController.f16333e.setX(i16);
                    int i17 = measuredWidth * 3;
                    selectableModeController.f16343s.setLeft(i17);
                    selectableModeController.f16343s.setX(i17);
                    int i18 = measuredWidth * 4;
                    selectableModeController.f16321H.setLeft(i18);
                    selectableModeController.f16321H.setX(i18);
                }
                selectableModeController.f16338k2 = false;
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
            }
        });
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        boolean z9 = this.f16339l2;
        View view2 = this.f16324Q;
        SemUiSupportService semUiSupportService = this.f16329a;
        if (!z9) {
            this.f16339l2 = true;
            this.f16342o2.sendEmptyMessageDelayed(0, 380L);
            int id2 = view.getId();
            FrameLayout frameLayout = this.f16332d;
            if (id2 == R.id.rectangleBtnContainer) {
                m7803d(SmartClipUtils.SelectMode.RECTANGLE_MODE);
                m7801b();
                frameLayout.setSelected(true);
                SamsungAnalyticsUtil.m7745a("Rectangle");
            } else {
                FrameLayout frameLayout2 = this.f16333e;
                if (id2 == R.id.ovalBtnContainer) {
                    m7803d(SmartClipUtils.SelectMode.OVAL_MODE);
                    m7801b();
                    frameLayout2.setSelected(true);
                    SamsungAnalyticsUtil.m7745a("Oval");
                } else {
                    FrameLayout frameLayout3 = this.f16334f;
                    if (id2 == R.id.lassoBtnContainer) {
                        m7803d(SmartClipUtils.SelectMode.LASSO_MODE);
                        m7801b();
                        frameLayout3.setSelected(true);
                        SamsungAnalyticsUtil.m7745a("Lasso");
                    } else {
                        FrameLayout frameLayout4 = this.f16321H;
                        if (id2 == R.id.gifBtnContainer) {
                            SmartClipUtils.SelectMode selectMode = SmartClipUtils.SelectMode.AGIF_MODE;
                            SmartClipMainService smartClipMainService = (SmartClipMainService) this.f16325V1.f754b;
                            if (selectMode != smartClipMainService.f15716c) {
                                smartClipMainService.f15716c = selectMode;
                                smartClipMainService.m7621n();
                            }
                            frameLayout2.setTooltipText(null);
                            frameLayout.setTooltipText(null);
                            frameLayout3.setTooltipText(null);
                            this.f16343s.setTooltipText(null);
                            frameLayout4.setTooltipText(null);
                            view2.setVisibility(4);
                            Animation animationLoadAnimation = AnimationUtils.loadAnimation(semUiSupportService, R.anim.top_toolbar_move_up);
                            animationLoadAnimation.setInterpolator(new SineInOut80());
                            view2.startAnimation(animationLoadAnimation);
                            SamsungAnalyticsUtil.m7745a("Animation");
                        } else if (id2 == R.id.pinBtnContainer) {
                            if (this.f16330b.m7623p()) {
                                CustomToast.m6728a(this.f16326X, semUiSupportService.getResources().getString(R.string.remove_pinned_image_and_try_again), 0);
                                return;
                            } else {
                                m7803d(SmartClipUtils.SelectMode.PIN_MODE);
                                m7801b();
                                frameLayout4.setSelected(true);
                                SamsungAnalyticsUtil.m7745a("Pin to screen");
                            }
                        } else if (id2 == R.id.smart_select_close_btn_action_view) {
                            Log.m6501a("SelectableModeController", "mIsToolbarCollapsed :" + this.f16338k2);
                            if (this.f16338k2) {
                                m7810k();
                                SamsungAnalyticsUtil.m7745a("Expand");
                            } else {
                                m7807h();
                                SamsungAnalyticsUtil.m7745a("Shrink");
                            }
                        }
                    }
                }
            }
        }
        View view3 = this.f16327Y;
        if (view3 != null && view3.getVisibility() == 0) {
            this.f16327Y.setVisibility(8);
            SharedPreferences.Editor editorEdit = semUiSupportService.getSharedPreferences("smart_select_guided_tour_popup", 0).edit();
            editorEdit.putBoolean("doNotShowAgainPopup", true);
            editorEdit.apply();
            view2.bringToFront();
        }
        m7802c();
        view2.requestLayout();
        view2.invalidate();
    }
}
