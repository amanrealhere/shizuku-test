package com.samsung.android.app.smartcapture.screenrecorder.view;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.ColorFilter;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.os.Environment;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.provider.Settings;
import android.util.DisplayMetrics;
import android.util.Property;
import android.view.ContextThemeWrapper;
import android.view.GestureDetector;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.animation.LinearInterpolator;
import android.view.animation.PathInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.baseutil.analytics.SmartCaptureSamsungAnalyticsUtils;
import com.samsung.android.app.smartcapture.baseutil.captureplugin.CapturePluginUtils;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import com.samsung.android.app.smartcapture.baseutil.feature.Rune;
import com.samsung.android.app.smartcapture.baseutil.pkg.PackageUtils;
import com.samsung.android.app.smartcapture.baseutil.reflections.MultiWindowManagerReflection;
import com.samsung.android.app.smartcapture.baseutil.reflections.ReflectionContainer;
import com.samsung.android.app.smartcapture.baseutil.reflections.ReflectionViewContainer;
import com.samsung.android.app.smartcapture.baseutil.reflections.ViewTreeObserverOnComputeInternalInsetsListenerReflection;
import com.samsung.android.app.smartcapture.baseutil.sep.SepWrapper;
import com.samsung.android.app.smartcapture.baseutil.sep.SepWrapper$Settings$System;
import com.samsung.android.app.smartcapture.baseutil.sep.SepWrapper$WindowManager$LayoutParams;
import com.samsung.android.app.smartcapture.baseutil.view.EdgePanelUtils;
import com.samsung.android.app.smartcapture.baseutil.view.StatusBarUtils;
import com.samsung.android.app.smartcapture.baseutil.view.ViewHelper;
import com.samsung.android.app.smartcapture.screenrecorder.ScreenRecorderController;
import com.samsung.android.app.smartcapture.screenrecorder.util.ContextUtil;
import com.samsung.android.app.smartcapture.screenrecorder.util.Log;
import com.samsung.android.app.smartcapture.screenrecorder.util.ScreenRecorderSharePreference;
import com.samsung.android.app.smartcapture.screenrecorder.util.ScreenRecorderUtils;
import com.samsung.android.app.smartcapture.screenrecorder.view.FloatingButtonView;
import com.samsung.android.app.smartcapture.toolbar.view.screenrecorder.OutLineTextView;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.sesl.token.SeslTokenTypography;
import com.samsung.android.spen.pen.Spen;
import com.samsung.android.spen.pen.SpenSettingPenInfo;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import com.samsung.android.spen.pen.document.SpenNoteDoc;
import com.samsung.android.spen.pen.document.SpenPageDoc;
import com.samsung.android.spen.pen.engine.writingview.SpenWritingView;
import com.samsung.android.spen.pen.engine.writingview.document.SpenWritingDocumentFactory;
import com.samsung.android.view.animation.SineInOut60;
import com.samsung.android.view.animation.SineInOut80;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import p012ab.ViewOnTouchListenerC0203o;
import p139f5.RunnableC4570b0;
import p234j5.C6099a;
import p474u9.AbstractC10177l0;
import p522w9.AbstractC11227oc;
import q00.AbstractC8471a;
import sj.C9457d;
import sj.RunnableC9454a;
import sj.RunnableC9455b;
import sj.RunnableC9456c;

/* JADX INFO: loaded from: classes.dex */
public class FloatingButtonView implements View.OnClickListener, View.OnTouchListener, View.OnLongClickListener {

    /* JADX INFO: renamed from: A2 */
    public int f14497A2;

    /* JADX INFO: renamed from: B2 */
    public int f14499B2;

    /* JADX INFO: renamed from: C2 */
    public int f14501C2;

    /* JADX INFO: renamed from: D2 */
    public int f14503D2;

    /* JADX INFO: renamed from: E2 */
    public int f14505E2;

    /* JADX INFO: renamed from: F2 */
    public int f14507F2;

    /* JADX INFO: renamed from: G2 */
    public int f14509G2;

    /* JADX INFO: renamed from: H */
    public View f14511H;

    /* JADX INFO: renamed from: H2 */
    public int f14512H2;

    /* JADX INFO: renamed from: I2 */
    public int f14513I2;

    /* JADX INFO: renamed from: J2 */
    public int f14514J2;

    /* JADX INFO: renamed from: L */
    public FrameLayout f14516L;

    /* JADX INFO: renamed from: M */
    public View f14518M;

    /* JADX INFO: renamed from: Q */
    public View f14523Q;

    /* JADX INFO: renamed from: U2 */
    public ObjectAnimator f14528U2;

    /* JADX INFO: renamed from: V1 */
    public ImageView f14529V1;

    /* JADX INFO: renamed from: V2 */
    public ValueAnimator f14530V2;

    /* JADX INFO: renamed from: W2 */
    public WindowManager f14531W2;

    /* JADX INFO: renamed from: X */
    public View f14532X;

    /* JADX INFO: renamed from: X2 */
    public FloatingButtonViewListener f14533X2;

    /* JADX INFO: renamed from: Y */
    public ArrayList f14534Y;

    /* JADX INFO: renamed from: Y2 */
    public GestureDetector f14535Y2;

    /* JADX INFO: renamed from: Z */
    public int f14536Z;

    /* JADX INFO: renamed from: a */
    public final Context f14538a;

    /* JADX INFO: renamed from: a3 */
    public final boolean f14539a3;

    /* JADX INFO: renamed from: b */
    public WindowManager.LayoutParams f14540b;

    /* JADX INFO: renamed from: b3 */
    public final boolean f14541b3;

    /* JADX INFO: renamed from: c */
    public View f14542c;

    /* JADX INFO: renamed from: d */
    public View f14544d;

    /* JADX INFO: renamed from: d3 */
    public boolean f14545d3;

    /* JADX INFO: renamed from: e */
    public View f14546e;

    /* JADX INFO: renamed from: e3 */
    public boolean f14547e3;

    /* JADX INFO: renamed from: f */
    public View f14548f;

    /* JADX INFO: renamed from: h2 */
    public ImageView f14551h2;

    /* JADX INFO: renamed from: i2 */
    public ImageView f14553i2;

    /* JADX INFO: renamed from: i3 */
    public boolean f14554i3;

    /* JADX INFO: renamed from: j2 */
    public ImageView f14555j2;

    /* JADX INFO: renamed from: k2 */
    public ImageView f14557k2;

    /* JADX INFO: renamed from: k3 */
    public FlexPanelState f14558k3;

    /* JADX INFO: renamed from: l2 */
    public ImageView f14559l2;

    /* JADX INFO: renamed from: m2 */
    public ImageView f14561m2;

    /* JADX INFO: renamed from: n2 */
    public ImageView f14563n2;

    /* JADX INFO: renamed from: o2 */
    public ImageView f14565o2;

    /* JADX INFO: renamed from: p2 */
    public OutLineTextView f14567p2;

    /* JADX INFO: renamed from: p3 */
    public int f14568p3;

    /* JADX INFO: renamed from: q2 */
    public PenSizeSlider f14569q2;

    /* JADX INFO: renamed from: q3 */
    public int f14570q3;

    /* JADX INFO: renamed from: r2 */
    public ImageView f14571r2;

    /* JADX INFO: renamed from: r3 */
    public int f14572r3;

    /* JADX INFO: renamed from: s */
    public View f14573s;

    /* JADX INFO: renamed from: s2 */
    public ImageView f14574s2;

    /* JADX INFO: renamed from: s3 */
    public int f14575s3;

    /* JADX INFO: renamed from: t2 */
    public View f14576t2;

    /* JADX INFO: renamed from: t3 */
    public float f14577t3;

    /* JADX INFO: renamed from: u2 */
    public View f14578u2;

    /* JADX INFO: renamed from: u3 */
    public float f14579u3;

    /* JADX INFO: renamed from: w2 */
    public int f14582w2;

    /* JADX INFO: renamed from: x2 */
    public int f14584x2;

    /* JADX INFO: renamed from: x3 */
    public View f14585x3;

    /* JADX INFO: renamed from: y2 */
    public int f14586y2;

    /* JADX INFO: renamed from: z2 */
    public int f14588z2;

    /* JADX INFO: renamed from: z3 */
    public long f14589z3;

    /* JADX INFO: renamed from: v2 */
    public final Handler f14580v2 = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: K2 */
    public boolean f14515K2 = false;

    /* JADX INFO: renamed from: L2 */
    public boolean f14517L2 = false;

    /* JADX INFO: renamed from: M2 */
    public boolean f14519M2 = false;

    /* JADX INFO: renamed from: N2 */
    public boolean f14520N2 = false;

    /* JADX INFO: renamed from: O2 */
    public boolean f14521O2 = false;

    /* JADX INFO: renamed from: P2 */
    public boolean f14522P2 = false;

    /* JADX INFO: renamed from: Q2 */
    public boolean f14524Q2 = false;

    /* JADX INFO: renamed from: R2 */
    public boolean f14525R2 = true;

    /* JADX INFO: renamed from: S2 */
    public boolean f14526S2 = false;

    /* JADX INFO: renamed from: T2 */
    public boolean f14527T2 = false;

    /* JADX INFO: renamed from: Z2 */
    public boolean f14537Z2 = false;

    /* JADX INFO: renamed from: c3 */
    public boolean f14543c3 = true;

    /* JADX INFO: renamed from: f3 */
    public boolean f14549f3 = false;

    /* JADX INFO: renamed from: g3 */
    public boolean f14550g3 = false;

    /* JADX INFO: renamed from: h3 */
    public boolean f14552h3 = false;

    /* JADX INFO: renamed from: j3 */
    public boolean f14556j3 = false;

    /* JADX INFO: renamed from: l3 */
    public final Handler f14560l3 = new Handler() { // from class: com.samsung.android.app.smartcapture.screenrecorder.view.FloatingButtonView.1
        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            super.handleMessage(message);
            removeMessages(0);
            FloatingButtonView.this.f14537Z2 = false;
        }
    };

    /* JADX INFO: renamed from: m3 */
    public final ViewTreeObserverOnComputeInternalInsetsListenerReflection f14562m3 = new ViewTreeObserverOnComputeInternalInsetsListenerReflection() { // from class: com.samsung.android.app.smartcapture.screenrecorder.view.FloatingButtonView.2
        @Override // com.samsung.android.app.smartcapture.baseutil.reflections.ViewTreeObserverOnComputeInternalInsetsListenerReflection
        /* JADX INFO: renamed from: a */
        public final void mo6601a(Object obj) {
            ReflectionContainer.m6591a().m6597h(obj);
            ReflectionContainer.m6591a().m6600k(obj);
            Region regionM6598i = ReflectionContainer.m6591a().m6598i(obj);
            if (regionM6598i != null) {
                Rect rect = new Rect();
                Rect rect2 = new Rect();
                Rect rect3 = new Rect();
                Rect rect4 = new Rect();
                Rect rect5 = new Rect();
                FloatingButtonView floatingButtonView = FloatingButtonView.this;
                if (floatingButtonView.f14544d.getVisibility() == 0) {
                    rect.set((int) floatingButtonView.f14544d.getX(), (int) floatingButtonView.f14544d.getY(), (int) (floatingButtonView.f14544d.getX() + floatingButtonView.f14544d.getWidth()), (int) (floatingButtonView.f14544d.getY() + floatingButtonView.f14544d.getHeight()));
                }
                if (floatingButtonView.f14546e.getVisibility() == 0) {
                    rect2.set((int) floatingButtonView.f14546e.getX(), (int) floatingButtonView.f14546e.getY(), (int) (floatingButtonView.f14546e.getX() + floatingButtonView.f14546e.getWidth()), (int) (floatingButtonView.f14546e.getY() + floatingButtonView.f14546e.getHeight()));
                }
                if (floatingButtonView.f14523Q.getVisibility() == 0) {
                    rect4.set((int) floatingButtonView.f14523Q.getX(), (int) floatingButtonView.f14523Q.getY(), (int) (floatingButtonView.f14523Q.getX() + floatingButtonView.f14523Q.getWidth()), (int) (floatingButtonView.f14523Q.getY() + floatingButtonView.f14523Q.getHeight()));
                }
                if (floatingButtonView.f14516L.getVisibility() == 0) {
                    rect5.set((int) floatingButtonView.f14516L.getX(), (int) floatingButtonView.f14516L.getY(), (int) (floatingButtonView.f14516L.getX() + floatingButtonView.f14516L.getWidth()), (int) (floatingButtonView.f14516L.getY() + floatingButtonView.f14575s3));
                }
                regionM6598i.union(rect);
                regionM6598i.union(rect2);
                regionM6598i.union(rect3);
                regionM6598i.union(rect4);
                regionM6598i.union(rect5);
            }
            ReflectionContainer.m6591a().m6599j(obj, ReflectionContainer.m6591a().f13344e);
        }
    };

    /* JADX INFO: renamed from: n3 */
    public final View.OnApplyWindowInsetsListener f14564n3 = new View.OnApplyWindowInsetsListener() { // from class: com.samsung.android.app.smartcapture.screenrecorder.view.FloatingButtonView.3
        @Override // android.view.View.OnApplyWindowInsetsListener
        public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
            if (view.isLaidOut()) {
                FloatingButtonView floatingButtonView = FloatingButtonView.this;
                floatingButtonView.m7243g();
                floatingButtonView.f14588z2 = (floatingButtonView.f14584x2 - floatingButtonView.f14568p3) - floatingButtonView.f14503D2;
                floatingButtonView.m7239c();
                floatingButtonView.f14531W2.updateViewLayout(floatingButtonView.f14542c, floatingButtonView.f14540b);
            }
            return windowInsets;
        }
    };

    /* JADX INFO: renamed from: o3 */
    public final View.OnLayoutChangeListener f14566o3 = new View.OnLayoutChangeListener() { // from class: com.samsung.android.app.smartcapture.screenrecorder.view.FloatingButtonView.4
        @Override // android.view.View.OnLayoutChangeListener
        public final void onLayoutChange(View view, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18) {
            FloatingButtonView floatingButtonView = FloatingButtonView.this;
            if (floatingButtonView.f14547e3) {
                int layoutDirection = view.getLayoutDirection();
                int i19 = floatingButtonView.f14507F2;
                if (layoutDirection != i19) {
                    view.setLayoutDirection(i19);
                }
            }
        }
    };

    /* JADX INFO: renamed from: v3 */
    public boolean f14581v3 = false;

    /* JADX INFO: renamed from: w3 */
    public boolean f14583w3 = false;

    /* JADX INFO: renamed from: y3 */
    public boolean f14587y3 = false;

    /* JADX INFO: renamed from: A3 */
    public boolean f14498A3 = false;

    /* JADX INFO: renamed from: B3 */
    public boolean f14500B3 = false;

    /* JADX INFO: renamed from: C3 */
    public final Runnable f14502C3 = new Runnable() { // from class: com.samsung.android.app.smartcapture.screenrecorder.view.FloatingButtonView.13
        @Override // java.lang.Runnable
        public final void run() {
            Log.m7178d("FloatingButtonView", "floating button fade out...");
            FloatingButtonView floatingButtonView = FloatingButtonView.this;
            floatingButtonView.f14542c.setAlpha(1.0f);
            ObjectAnimator objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(floatingButtonView.f14542c, PropertyValuesHolder.ofFloat((Property<?, Float>) View.ALPHA, 0.7f));
            floatingButtonView.f14528U2 = objectAnimatorOfPropertyValuesHolder;
            objectAnimatorOfPropertyValuesHolder.setDuration(150L);
            floatingButtonView.f14528U2.setInterpolator(new LinearInterpolator());
            floatingButtonView.f14528U2.addListener(new Animator.AnimatorListener() { // from class: com.samsung.android.app.smartcapture.screenrecorder.view.FloatingButtonView.13.1
                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationRepeat(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animator) {
                    FloatingButtonView.this.f14524Q2 = true;
                }
            });
            floatingButtonView.f14528U2.start();
        }
    };

    /* JADX INFO: renamed from: D3 */
    public final View.OnClickListener f14504D3 = new View.OnClickListener() { // from class: com.samsung.android.app.smartcapture.screenrecorder.view.FloatingButtonView.18
        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            ObjectAnimator objectAnimator;
            FloatingButtonView floatingButtonView = FloatingButtonView.this;
            Context context = floatingButtonView.f14538a;
            floatingButtonView.m7250n(floatingButtonView.m7242f(view));
            if (floatingButtonView.f14515K2) {
                floatingButtonView.f14580v2.removeCallbacks(floatingButtonView.f14502C3);
                if (floatingButtonView.f14524Q2 && (objectAnimator = floatingButtonView.f14528U2) != null) {
                    objectAnimator.cancel();
                    floatingButtonView.f14542c.setAlpha(1.0f);
                }
            }
            floatingButtonView.m7230E();
            ScreenRecorderSharePreference screenRecorderSharePreference = ScreenRecorderSharePreference.f14444c;
            int iM7190c = screenRecorderSharePreference.m7190c(context, 5, "pen_color_index");
            screenRecorderSharePreference.m7193f(context, floatingButtonView.f14536Z, "pen_color_index");
            floatingButtonView.m7240d(iM7190c, floatingButtonView.f14536Z);
        }
    };

    /* JADX INFO: renamed from: E3 */
    public final ViewTreeObserver.OnGlobalLayoutListener f14506E3 = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.samsung.android.app.smartcapture.screenrecorder.view.FloatingButtonView.19
        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public final void onGlobalLayout() {
            FloatingButtonView floatingButtonView = FloatingButtonView.this;
            if (floatingButtonView.f14525R2 && floatingButtonView.f14546e.getVisibility() == 0) {
                floatingButtonView.m7226A();
                floatingButtonView.m7249m(true).start();
                floatingButtonView.f14546e.getViewTreeObserver().removeOnGlobalLayoutListener(floatingButtonView.f14506E3);
                floatingButtonView.f14525R2 = false;
            }
            floatingButtonView.m7243g();
            Log.m7175a("FloatingButtonView", "mScreenWidth : " + floatingButtonView.f14582w2 + ", mScreenHeight : " + floatingButtonView.f14584x2);
            if (floatingButtonView.f14515K2) {
                int height = floatingButtonView.f14544d.getHeight() + floatingButtonView.f14538a.getResources().getDimensionPixelSize(R.dimen.screen_recorder_floating_toolbar_normal_layout_marginTop);
                int y6 = (int) (floatingButtonView.f14544d.getY() + floatingButtonView.f14544d.getHeight());
                floatingButtonView.f14568p3 = y6;
                int i11 = floatingButtonView.f14584x2;
                int i12 = floatingButtonView.f14503D2;
                floatingButtonView.f14588z2 = (i11 - y6) - i12;
                WindowManager.LayoutParams layoutParams = floatingButtonView.f14540b;
                int i13 = (i11 - i12) - height;
                if (layoutParams.y > i13) {
                    layoutParams.y = i13;
                    floatingButtonView.f14531W2.updateViewLayout(floatingButtonView.f14542c, layoutParams);
                }
            }
        }
    };

    /* JADX INFO: renamed from: F3 */
    public final GestureDetector.SimpleOnGestureListener f14508F3 = new GestureDetector.SimpleOnGestureListener() { // from class: com.samsung.android.app.smartcapture.screenrecorder.view.FloatingButtonView.26
        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public final boolean onDown(MotionEvent motionEvent) {
            return true;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f11, float f12) {
            View view;
            FloatingButtonView floatingButtonView = FloatingButtonView.this;
            floatingButtonView.f14498A3 = true;
            if (!floatingButtonView.f14519M2) {
                try {
                    float y6 = motionEvent2.getY() - motionEvent.getY();
                    float x2 = motionEvent2.getX() - motionEvent.getX();
                    floatingButtonView.f14500B3 = Math.abs(x2) > Math.abs(y6);
                    long jCurrentTimeMillis = System.currentTimeMillis() - floatingButtonView.f14589z3;
                    if (floatingButtonView.f14500B3 && Math.abs(x2) > 100.0f && Math.abs(f11) > 100.0f) {
                        boolean z9 = x2 < 0.0f;
                        Log.m7178d("FloatingButtonView", "onFling() isSwipeLeft:" + z9);
                        if (floatingButtonView.f14547e3 && (view = floatingButtonView.f14585x3) != null && (view.getId() == floatingButtonView.f14523Q.getId() || floatingButtonView.f14585x3.getId() == floatingButtonView.f14516L.getId())) {
                            if (!floatingButtonView.f14556j3) {
                                if (DeviceUtils.m6325l0(floatingButtonView.f14538a)) {
                                    FloatingButtonView.m7224a(floatingButtonView, !z9);
                                } else {
                                    FloatingButtonView.m7225b(floatingButtonView, !z9);
                                }
                                SmartCaptureSamsungAnalyticsUtils.m6195a("370", "3720");
                                return true;
                            }
                        }
                        if (!floatingButtonView.f14547e3 && jCurrentTimeMillis < 200) {
                            floatingButtonView.m7231F(z9, true);
                            SmartCaptureSamsungAnalyticsUtils.m6196b("370", "3700", "Hide by fling");
                        }
                        return true;
                    }
                } catch (Exception e2) {
                    Log.m7176b("FloatingButtonView", e2.toString());
                    return false;
                }
            }
            return false;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public final void onLongPress(MotionEvent motionEvent) {
            super.onLongPress(motionEvent);
            FloatingButtonView floatingButtonView = FloatingButtonView.this;
            if (floatingButtonView.f14581v3) {
                return;
            }
            floatingButtonView.f14554i3 = true;
            View view = floatingButtonView.f14585x3;
            if (view != null) {
                view.performLongClick();
            }
        }
    };

    /* JADX INFO: renamed from: G3 */
    public final View.OnLayoutChangeListener f14510G3 = new View.OnLayoutChangeListener() { // from class: com.samsung.android.app.smartcapture.screenrecorder.view.FloatingButtonView.27
        @Override // android.view.View.OnLayoutChangeListener
        public final void onLayoutChange(View view, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18) {
            if (i13 - i11 != i17 - i15) {
                FloatingButtonView floatingButtonView = FloatingButtonView.this;
                if (floatingButtonView.f14547e3) {
                    int dimensionPixelSize = floatingButtonView.f14538a.getResources().getDimensionPixelSize(R.dimen.screen_recorder_floating_handler_layout_width);
                    boolean zM7248l = floatingButtonView.m7248l();
                    if (zM7248l && !floatingButtonView.f14545d3) {
                        floatingButtonView.f14516L.setX(floatingButtonView.f14523Q.getX() - floatingButtonView.f14516L.getWidth());
                    } else {
                        if (zM7248l || !floatingButtonView.f14545d3) {
                            return;
                        }
                        floatingButtonView.f14516L.setX(floatingButtonView.f14523Q.getX() + dimensionPixelSize);
                    }
                }
            }
        }
    };

    /* JADX INFO: renamed from: com.samsung.android.app.smartcapture.screenrecorder.view.FloatingButtonView$11 */
    class C244211 implements Animator.AnimatorListener {
        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
        }
    }

    /* JADX INFO: renamed from: com.samsung.android.app.smartcapture.screenrecorder.view.FloatingButtonView$15 */
    class AnimationAnimationListenerC244615 implements Animation.AnimationListener {
        public AnimationAnimationListenerC244615() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public final void onAnimationEnd(Animation animation) {
            FloatingButtonView.this.f14516L.setVisibility(0);
        }

        @Override // android.view.animation.Animation.AnimationListener
        public final void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public final void onAnimationStart(Animation animation) {
            FloatingButtonView floatingButtonView = FloatingButtonView.this;
            Resources resources = floatingButtonView.f14538a.getResources();
            floatingButtonView.f14565o2.setImageResource(R.drawable.ic_next_minimize_arrow);
            if (floatingButtonView.m7248l()) {
                floatingButtonView.f14565o2.setRotation(180.0f);
                floatingButtonView.f14540b.x = -(floatingButtonView.f14501C2 - floatingButtonView.f14503D2);
            } else {
                floatingButtonView.f14540b.x = floatingButtonView.f14582w2 - (resources.getDimensionPixelSize(R.dimen.screen_recorder_floating_toolbar_total_width) - (floatingButtonView.f14501C2 - floatingButtonView.f14503D2));
            }
            int i11 = -resources.getDimensionPixelOffset(R.dimen.screen_recorder_floating_toolbar_position_y);
            if (ScreenRecorderUtils.m7206l()) {
                floatingButtonView.f14540b.y = ((int) (floatingButtonView.f14584x2 * 0.1f)) + i11;
            } else {
                floatingButtonView.f14540b.y = (floatingButtonView.f14550g3 ? floatingButtonView.f14513I2 : 0) + i11;
            }
            floatingButtonView.f14540b.width = resources.getDimensionPixelSize(R.dimen.screen_recorder_floating_toolbar_total_width);
            floatingButtonView.f14531W2.updateViewLayout(floatingButtonView.f14542c, floatingButtonView.f14540b);
            floatingButtonView.f14542c.post(new Runnable() { // from class: com.samsung.android.app.smartcapture.screenrecorder.view.a
                @Override // java.lang.Runnable
                public final void run() {
                    FloatingButtonView.this.f14544d.setVisibility(0);
                }
            });
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class FlexPanelState {
        private static final /* synthetic */ FlexPanelState[] $VALUES;
        public static final FlexPanelState COLLAPSED;
        public static final FlexPanelState EXPANDED;

        static {
            FlexPanelState flexPanelState = new FlexPanelState("EXPANDED", 0);
            EXPANDED = flexPanelState;
            FlexPanelState flexPanelState2 = new FlexPanelState("COLLAPSED", 1);
            COLLAPSED = flexPanelState2;
            $VALUES = new FlexPanelState[]{flexPanelState, flexPanelState2};
        }

        public static FlexPanelState valueOf(String str) {
            return (FlexPanelState) Enum.valueOf(FlexPanelState.class, str);
        }

        public static FlexPanelState[] values() {
            return (FlexPanelState[]) $VALUES.clone();
        }
    }

    public FloatingButtonView(ContextThemeWrapper contextThemeWrapper) {
        this.f14558k3 = FlexPanelState.COLLAPSED;
        if (ScreenRecorderUtils.m7206l()) {
            this.f14538a = new ContextThemeWrapper(ContextUtil.m7173b(contextThemeWrapper).createWindowContext(DeviceUtils.m6286K("TYPE_SCREENSHOT"), null), R.style.AppTheme);
        } else if (ScreenRecorderUtils.m7200f()) {
            this.f14538a = new ContextThemeWrapper(ContextUtil.m7172a(contextThemeWrapper, DeviceUtils.m6286K("TYPE_SCREENSHOT")), R.style.AppTheme);
        } else {
            this.f14538a = contextThemeWrapper;
        }
        m7243g();
        int layoutDirection = this.f14538a.getResources().getConfiguration().getLayoutDirection();
        this.f14499B2 = layoutDirection;
        this.f14509G2 = layoutDirection;
        this.f14539a3 = ScreenRecorderUtils.m7204j();
        this.f14541b3 = Rune.f13083r;
        if (new MultiWindowManagerReflection().m6588q()) {
            this.f14558k3 = FlexPanelState.EXPANDED;
        }
    }

    /* JADX INFO: renamed from: G */
    public static void m7223G(final View view, int i11, int i12, boolean z9) {
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(i11, i12);
        valueAnimatorOfInt.setInterpolator(new SineInOut80());
        valueAnimatorOfInt.setDuration(300L);
        valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.samsung.android.app.smartcapture.screenrecorder.view.FloatingButtonView.20
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                View view2 = view;
                view2.getLayoutParams().width = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                view2.requestLayout();
            }
        });
        if (z9) {
            valueAnimatorOfInt.addListener(new Animator.AnimatorListener() { // from class: com.samsung.android.app.smartcapture.screenrecorder.view.FloatingButtonView.21
                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animator) {
                    View view2 = view;
                    view2.getLayoutParams().width = -2;
                    view2.requestLayout();
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    View view2 = view;
                    view2.getLayoutParams().width = -2;
                    view2.requestLayout();
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationRepeat(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animator) {
                }
            });
        }
        valueAnimatorOfInt.start();
    }

    /* JADX INFO: renamed from: a */
    public static void m7224a(FloatingButtonView floatingButtonView, boolean z9) {
        int width;
        Resources resources = floatingButtonView.f14538a.getResources();
        floatingButtonView.f14547e3 = false;
        floatingButtonView.f14544d.setVisibility(0);
        int i11 = 8;
        floatingButtonView.f14523Q.setVisibility(8);
        floatingButtonView.f14575s3 = floatingButtonView.f14516L.getHeight();
        if (floatingButtonView.m7248l()) {
            floatingButtonView.f14516L.setX(floatingButtonView.f14544d.getX() + resources.getDimensionPixelSize(R.dimen.screen_recorder_floating_record_time_text_margin_end));
        } else {
            floatingButtonView.f14516L.setX(((floatingButtonView.f14544d.getX() + floatingButtonView.f14544d.getWidth()) - floatingButtonView.f14516L.getWidth()) - resources.getDimensionPixelSize(R.dimen.screen_recorder_floating_record_time_text_margin_end));
        }
        if (floatingButtonView.f14540b.y > floatingButtonView.f14588z2 - floatingButtonView.f14575s3) {
            floatingButtonView.f14516L.setY(floatingButtonView.f14544d.getY() - floatingButtonView.f14575s3);
        } else {
            floatingButtonView.f14516L.setY(floatingButtonView.f14544d.getY() + floatingButtonView.f14544d.getHeight());
        }
        int dimensionPixelSize = floatingButtonView.f14582w2 - (resources.getDimensionPixelSize(R.dimen.screen_recorder_floating_toolbar_total_width) - (floatingButtonView.f14501C2 - floatingButtonView.f14503D2));
        if (!floatingButtonView.m7248l()) {
            if (z9) {
                dimensionPixelSize = (-((int) floatingButtonView.f14544d.getX())) + floatingButtonView.f14503D2;
            }
            width = dimensionPixelSize;
        } else if (z9) {
            width = -(floatingButtonView.f14501C2 - floatingButtonView.f14503D2);
        } else {
            width = floatingButtonView.f14582w2 - ((floatingButtonView.f14544d.getWidth() + floatingButtonView.f14501C2) + floatingButtonView.f14503D2);
        }
        new Handler().postDelayed(new RunnableC4570b0(width, i11, floatingButtonView), 50L);
    }

    /* JADX INFO: renamed from: b */
    public static void m7225b(FloatingButtonView floatingButtonView, boolean z9) {
        Resources resources = floatingButtonView.f14538a.getResources();
        floatingButtonView.f14547e3 = false;
        floatingButtonView.f14544d.setVisibility(0);
        floatingButtonView.f14523Q.setVisibility(8);
        floatingButtonView.f14575s3 = floatingButtonView.f14516L.getHeight();
        if (floatingButtonView.f14516L.getLayoutDirection() == 1) {
            floatingButtonView.f14516L.setX(floatingButtonView.f14544d.getX() + resources.getDimensionPixelSize(R.dimen.screen_recorder_floating_record_time_text_margin_end));
        } else {
            floatingButtonView.f14516L.setX(((floatingButtonView.f14544d.getX() + floatingButtonView.f14544d.getWidth()) - floatingButtonView.f14516L.getWidth()) - resources.getDimensionPixelSize(R.dimen.screen_recorder_floating_record_time_text_margin_end));
        }
        if (floatingButtonView.f14540b.y > floatingButtonView.f14588z2 - floatingButtonView.f14575s3) {
            floatingButtonView.f14516L.setY(floatingButtonView.f14544d.getY() - floatingButtonView.f14575s3);
        } else {
            floatingButtonView.f14516L.setY(floatingButtonView.f14544d.getY() + floatingButtonView.f14544d.getHeight());
        }
        floatingButtonView.m7233I(false, z9, new PathInterpolator(0.52f, 0.25f, 0.21f, 1.0f), (int) (Resources.getSystem().getDisplayMetrics().density * 3.0f));
        if (floatingButtonView.f14542c.getLayoutDirection() != resources.getConfiguration().getLayoutDirection()) {
            floatingButtonView.f14542c.setLayoutDirection(resources.getConfiguration().getLayoutDirection());
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(floatingButtonView.f14516L, (Property<FrameLayout, Float>) View.ALPHA, 0.0f, 1.0f);
        objectAnimatorOfFloat.setInterpolator(new LinearInterpolator());
        objectAnimatorOfFloat.setDuration(100L);
        objectAnimatorOfFloat.start();
    }

    /* JADX INFO: renamed from: A */
    public final void m7226A() {
        Resources resources = this.f14538a.getResources();
        int width = (this.f14544d.getWidth() / 2) + ((int) this.f14544d.getX());
        int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.screen_recorder_floating_pen_setting_layout_width) - this.f14544d.getWidth();
        if (m7248l()) {
            if (this.f14540b.x + width >= this.f14582w2 / 2) {
                this.f14546e.setX(this.f14544d.getX() - dimensionPixelSize);
            } else {
                this.f14546e.setX(this.f14544d.getX());
            }
        } else if (this.f14540b.x + width <= this.f14582w2 / 2) {
            this.f14546e.setX(this.f14544d.getX());
        } else {
            this.f14546e.setX(this.f14544d.getX() - dimensionPixelSize);
        }
        if (this.f14540b.y > this.f14588z2 - resources.getDimensionPixelSize(R.dimen.screen_recorder_floating_pen_setting_layout_height)) {
            this.f14546e.setY((this.f14544d.getY() - resources.getDimensionPixelSize(R.dimen.screen_recorder_floating_pen_setting_position_y)) - resources.getDimensionPixelSize(R.dimen.screen_recorder_floating_pen_setting_layout_height));
            this.f14516L.setY(this.f14546e.getY() - this.f14575s3);
            return;
        }
        this.f14546e.setY(resources.getDimensionPixelSize(R.dimen.screen_recorder_floating_toolbar_normal_layout_marginTop) + resources.getDimensionPixelSize(R.dimen.screen_recorder_floating_pen_setting_position_y) + this.f14544d.getHeight());
        this.f14516L.setY(this.f14546e.getY() + resources.getDimensionPixelSize(R.dimen.screen_recorder_floating_pen_setting_layout_height));
    }

    /* JADX INFO: renamed from: B */
    public final void m7227B() {
        if (this.f14515K2) {
            Resources resources = this.f14538a.getResources();
            int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.screen_recorder_floating_button_big_icon);
            int dimensionPixelSize2 = resources.getDimensionPixelSize(R.dimen.screen_recorder_floating_button_big_icon_margin);
            int i11 = dimensionPixelSize + dimensionPixelSize2;
            int i12 = (dimensionPixelSize2 * 4) + (dimensionPixelSize * 3);
            if (this.f14539a3) {
                this.f14555j2.setVisibility(4);
            } else {
                i12 -= i11;
            }
            int i13 = i12 - i11;
            if (!this.f14547e3) {
                m7235K(i11);
            }
            this.f14548f.post(new RunnableC9454a(this, i13, i12, 1));
            ImageView imageView = this.f14557k2;
            Property property = View.ALPHA;
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) property, 0.0f, 1.0f);
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.f14555j2, (Property<ImageView, Float>) property, 0.0f, 1.0f);
            objectAnimatorOfFloat.addListener(new Animator.AnimatorListener() { // from class: com.samsung.android.app.smartcapture.screenrecorder.view.FloatingButtonView.9
                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationRepeat(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animator) {
                    FloatingButtonView floatingButtonView = FloatingButtonView.this;
                    if (floatingButtonView.f14541b3) {
                        floatingButtonView.f14557k2.setVisibility(0);
                        floatingButtonView.f14543c3 = true;
                    }
                    if (floatingButtonView.f14539a3) {
                        floatingButtonView.f14555j2.setVisibility(0);
                    }
                }
            });
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
            animatorSet.setDuration(300L);
            this.f14557k2.post(new RunnableC9456c(animatorSet, 0));
        }
    }

    /* JADX INFO: renamed from: C */
    public final void m7228C(int i11) {
        if (i11 == 1) {
            this.f14516L.setY(this.f14544d.getY() - this.f14575s3);
        } else {
            this.f14516L.setY(this.f14544d.getY() + this.f14544d.getHeight());
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:26:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:30:0x00da  */
    /* JADX WARN: Code duplicated, block: B:34:0x00e6  */
    /* JADX INFO: renamed from: D */
    public final void m7229D(boolean z9) {
        boolean z11;
        Log.m7178d("FloatingButtonView", "showToolBar afterUiModeChanged : " + z9);
        boolean z12 = true;
        this.f14515K2 = true;
        boolean z13 = this.f14541b3;
        Context context = this.f14538a;
        if (z13) {
            HashMap map = DeviceUtils.f12964a;
            if (Settings.System.getInt(context.getContentResolver(), "pen_digitizer_enabled", 1) == 0) {
                com.samsung.android.app.smartcapture.baseutil.log.Log.m6504d("DeviceUtils", "SPen setting is off");
            } else {
                int iM6665a = SepWrapper$Settings$System.m6665a(context.getContentResolver(), "pen_usage_detected", 0);
                com.samsung.android.app.smartcapture.baseutil.log.Log.m6504d("DeviceUtils", "SPen usage detect = " + iM6665a);
                if (iM6665a != 1) {
                    String str = Rune.f13073m;
                    com.samsung.android.app.smartcapture.baseutil.log.Log.m6501a("DeviceUtils", "strSpec : " + str);
                    if (str == null || !str.contains("bundled=false")) {
                    }
                    z11 = false;
                    if (z11) {
                        if (DeviceUtils.m6341t0() && SepWrapper.Configuration.m6646a(context.getResources().getConfiguration()) == 5) {
                            z12 = false;
                        }
                        if (z12 || this.f14558k3 == FlexPanelState.EXPANDED || ScreenRecorderUtils.m7200f()) {
                            this.f14557k2.setVisibility(8);
                            this.f14543c3 = false;
                        }
                    } else {
                        this.f14557k2.setVisibility(8);
                        this.f14543c3 = false;
                    }
                }
                int i11 = Settings.System.getInt(context.getContentResolver(), "pen_hovering_pointer", 1);
                Log.m7175a("FloatingButtonView", "isPointerShowConditionsSatisfied, showPointer is " + i11);
                if (i11 == 0) {
                    z11 = false;
                } else {
                    IntentFilter intentFilter = new IntentFilter();
                    intentFilter.addAction("com.samsung.pen.INSERT");
                    Intent intentRegisterReceiver = context.registerReceiver(null, intentFilter, 4);
                    if (intentRegisterReceiver != null) {
                        boolean booleanExtra = intentRegisterReceiver.getBooleanExtra("penInsert", false);
                        Log.m7175a("FloatingButtonView", "isPointerShowConditionsSatisfied, isSPenInserted is " + booleanExtra);
                        z11 = booleanExtra ^ true;
                    } else {
                        z11 = true;
                    }
                }
                if (z11) {
                    this.f14557k2.setVisibility(8);
                    this.f14543c3 = false;
                } else {
                    if (DeviceUtils.m6341t0()) {
                        z12 = false;
                    }
                    if (z12) {
                        this.f14557k2.setVisibility(8);
                        this.f14543c3 = false;
                    } else {
                        this.f14557k2.setVisibility(8);
                        this.f14543c3 = false;
                    }
                }
            }
            Log.m7178d("FloatingButtonView", "S Pen is not activated.");
            z11 = false;
            if (z11) {
                this.f14557k2.setVisibility(8);
                this.f14543c3 = false;
            } else {
                if (DeviceUtils.m6341t0()) {
                    z12 = false;
                }
                if (z12) {
                    this.f14557k2.setVisibility(8);
                    this.f14543c3 = false;
                } else {
                    this.f14557k2.setVisibility(8);
                    this.f14543c3 = false;
                }
            }
        } else {
            this.f14557k2.setVisibility(8);
            this.f14543c3 = false;
        }
        if (z9) {
            this.f14565o2.setImageResource(R.drawable.ic_next_minimize_arrow);
            if (m7248l()) {
                this.f14565o2.setRotation(180.0f);
            }
            this.f14544d.setVisibility(0);
            this.f14516L.setVisibility(0);
        } else {
            AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
            alphaAnimation.setDuration(150L);
            alphaAnimation.setInterpolator(new LinearInterpolator());
            alphaAnimation.setAnimationListener(new AnimationAnimationListenerC244615());
            this.f14544d.setVisibility(4);
            this.f14544d.startAnimation(alphaAnimation);
        }
        ScreenRecorderSharePreference screenRecorderSharePreference = ScreenRecorderSharePreference.f14444c;
        int iM7190c = screenRecorderSharePreference.m7190c(context, 5, "pen_color_index");
        int iM7190c2 = screenRecorderSharePreference.m7190c(context, 50, "pen_size");
        m7250n(m7242f((View) this.f14534Y.get(iM7190c)));
        m7240d(0, iM7190c);
        ScreenRecorderController screenRecorderController = (ScreenRecorderController) this.f14533X2;
        screenRecorderController.getClass();
        Log.m7178d("ScreenRecorderController", "onPenSizeChanged() : " + iM7190c2);
        screenRecorderController.f13924d.m7216d(iM7190c2);
        this.f14569q2.setValue(iM7190c2);
        m7236L(iM7190c2);
        int y6 = (int) (this.f14544d.getY() + this.f14544d.getHeight());
        this.f14568p3 = y6;
        this.f14588z2 = (this.f14584x2 - y6) - this.f14503D2;
        if (this.f14549f3 && !this.f14552h3) {
            this.f14542c.setAlpha(1.0f);
        } else {
            this.f14580v2.postDelayed(this.f14502C3, 2000L);
        }
    }

    /* JADX INFO: renamed from: E */
    public final void m7230E() {
        AnimatorSet animatorSetM7249m = m7249m(false);
        animatorSetM7249m.start();
        animatorSetM7249m.addListener(new Animator.AnimatorListener() { // from class: com.samsung.android.app.smartcapture.screenrecorder.view.FloatingButtonView.17
            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                FloatingButtonView.this.m7244h();
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
            }
        });
    }

    /* JADX INFO: renamed from: F */
    public final void m7231F(final boolean z9, boolean z11) {
        this.f14545d3 = z9;
        this.f14507F2 = this.f14499B2;
        m7233I(true, z9, z11 ? new PathInterpolator(0.15f, 0.78f, 0.84f, 0.94f) : new PathInterpolator(0.85f, 0.0f, 0.63f, 0.48f), 0);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.f14516L, (Property<FrameLayout, Float>) View.ALPHA, 1.0f, 0.0f);
        objectAnimatorOfFloat.setInterpolator(new LinearInterpolator());
        objectAnimatorOfFloat.setDuration(400L);
        objectAnimatorOfFloat.addListener(new Animator.AnimatorListener() { // from class: com.samsung.android.app.smartcapture.screenrecorder.view.FloatingButtonView.24
            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                final float f11;
                int width;
                float width2;
                final FloatingButtonView floatingButtonView = FloatingButtonView.this;
                floatingButtonView.f14547e3 = true;
                Context context = floatingButtonView.f14538a;
                Resources resources = context.getResources();
                AnimatorSet animatorSet = new AnimatorSet();
                int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.screen_recorder_floating_record_time_text_margin_end);
                int dimensionPixelSize2 = resources.getDimensionPixelSize(R.dimen.screen_recorder_floating_handler_layout_width);
                boolean z12 = z9;
                final int i11 = (int) (Resources.getSystem().getDisplayMetrics().density * 1.0f);
                if (!z12) {
                    i11 = -i11;
                }
                final boolean zM6325l0 = DeviceUtils.m6325l0(context);
                if (floatingButtonView.m7248l()) {
                    View view = floatingButtonView.f14523Q;
                    float x2 = floatingButtonView.f14544d.getX();
                    if (z12) {
                        x2 = (x2 + floatingButtonView.f14544d.getWidth()) - dimensionPixelSize2;
                    }
                    view.setX(x2);
                    FrameLayout frameLayout = floatingButtonView.f14516L;
                    float x5 = floatingButtonView.f14544d.getX();
                    if (z12) {
                        x5 = (x5 + floatingButtonView.f14544d.getWidth()) - floatingButtonView.f14516L.getWidth();
                    }
                    frameLayout.setX(x5);
                    float x11 = floatingButtonView.f14523Q.getX();
                    float f12 = dimensionPixelSize2;
                    f11 = z12 ? x11 + f12 : x11 - f12;
                    if (z12) {
                        width2 = floatingButtonView.f14544d.getWidth() + (-dimensionPixelSize) + dimensionPixelSize2;
                    } else {
                        width = -(floatingButtonView.f14516L.getWidth() + dimensionPixelSize + dimensionPixelSize2);
                    }
                    ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(floatingButtonView.f14523Q, "translationX", i11 + f11);
                    objectAnimatorOfFloat2.setInterpolator(new SineInOut60());
                    ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(floatingButtonView.f14516L, "translationX", width2);
                    objectAnimatorOfFloat3.setInterpolator(new SineInOut60());
                    ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(floatingButtonView.f14516L, (Property<FrameLayout, Float>) View.ALPHA, 0.0f, 1.0f);
                    objectAnimatorOfFloat4.setInterpolator(new LinearInterpolator());
                    animatorSet.playTogether(objectAnimatorOfFloat2, objectAnimatorOfFloat3, objectAnimatorOfFloat4);
                    animatorSet.setDuration(266L);
                    animatorSet.addListener(new Animator.AnimatorListener() { // from class: com.samsung.android.app.smartcapture.screenrecorder.view.FloatingButtonView.25
                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationCancel(Animator animator2) {
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationEnd(Animator animator2) {
                            FloatingButtonView floatingButtonView2 = FloatingButtonView.this;
                            ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(floatingButtonView2.f14523Q, "translationX", f11 - i11);
                            objectAnimatorOfFloat5.setInterpolator(new SineInOut60());
                            objectAnimatorOfFloat5.setDuration(133L);
                            objectAnimatorOfFloat5.start();
                            floatingButtonView2.f14556j3 = false;
                            if (zM6325l0) {
                                floatingButtonView2.f14523Q.setVisibility(0);
                                floatingButtonView2.f14516L.setVisibility(0);
                            }
                            floatingButtonView2.m7255s();
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationRepeat(Animator animator2) {
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationStart(Animator animator2) {
                            boolean z13 = zM6325l0;
                            FloatingButtonView floatingButtonView2 = FloatingButtonView.this;
                            if (z13) {
                                floatingButtonView2.f14523Q.setVisibility(4);
                                floatingButtonView2.f14516L.setVisibility(4);
                            } else {
                                floatingButtonView2.f14523Q.setVisibility(0);
                            }
                            floatingButtonView2.f14523Q.setY(floatingButtonView2.f14544d.getY());
                            floatingButtonView2.f14516L.setY(((floatingButtonView2.f14544d.getHeight() - floatingButtonView2.f14575s3) / 2.0f) + floatingButtonView2.f14544d.getY());
                            floatingButtonView2.f14544d.setVisibility(4);
                            floatingButtonView2.f14556j3 = true;
                        }
                    });
                    animatorSet.start();
                }
                View view2 = floatingButtonView.f14523Q;
                float x12 = floatingButtonView.f14544d.getX();
                if (z12) {
                    x12 = (x12 + floatingButtonView.f14544d.getWidth()) - dimensionPixelSize2;
                }
                view2.setX(x12);
                FrameLayout frameLayout2 = floatingButtonView.f14516L;
                float x13 = floatingButtonView.f14523Q.getX();
                if (z12) {
                    x13 -= floatingButtonView.f14516L.getWidth();
                }
                frameLayout2.setX(x13);
                int i12 = floatingButtonView.f14501C2;
                f11 = z12 ? -(i12 - dimensionPixelSize2) : -(floatingButtonView.f14544d.getWidth() + i12);
                width = z12 ? floatingButtonView.f14516L.getWidth() + dimensionPixelSize + dimensionPixelSize2 : (((floatingButtonView.f14516L.getWidth() + dimensionPixelSize) - floatingButtonView.f14544d.getWidth()) - dimensionPixelSize2) - floatingButtonView.f14516L.getWidth();
                width2 = width;
                ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(floatingButtonView.f14523Q, "translationX", i11 + f11);
                objectAnimatorOfFloat5.setInterpolator(new SineInOut60());
                ObjectAnimator objectAnimatorOfFloat6 = ObjectAnimator.ofFloat(floatingButtonView.f14516L, "translationX", width2);
                objectAnimatorOfFloat6.setInterpolator(new SineInOut60());
                ObjectAnimator objectAnimatorOfFloat7 = ObjectAnimator.ofFloat(floatingButtonView.f14516L, (Property<FrameLayout, Float>) View.ALPHA, 0.0f, 1.0f);
                objectAnimatorOfFloat7.setInterpolator(new LinearInterpolator());
                animatorSet.playTogether(objectAnimatorOfFloat5, objectAnimatorOfFloat6, objectAnimatorOfFloat7);
                animatorSet.setDuration(266L);
                animatorSet.addListener(new Animator.AnimatorListener() { // from class: com.samsung.android.app.smartcapture.screenrecorder.view.FloatingButtonView.25
                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationCancel(Animator animator2) {
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animator2) {
                        FloatingButtonView floatingButtonView2 = FloatingButtonView.this;
                        ObjectAnimator objectAnimatorOfFloat8 = ObjectAnimator.ofFloat(floatingButtonView2.f14523Q, "translationX", f11 - i11);
                        objectAnimatorOfFloat8.setInterpolator(new SineInOut60());
                        objectAnimatorOfFloat8.setDuration(133L);
                        objectAnimatorOfFloat8.start();
                        floatingButtonView2.f14556j3 = false;
                        if (zM6325l0) {
                            floatingButtonView2.f14523Q.setVisibility(0);
                            floatingButtonView2.f14516L.setVisibility(0);
                        }
                        floatingButtonView2.m7255s();
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationRepeat(Animator animator2) {
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator animator2) {
                        boolean z13 = zM6325l0;
                        FloatingButtonView floatingButtonView2 = FloatingButtonView.this;
                        if (z13) {
                            floatingButtonView2.f14523Q.setVisibility(4);
                            floatingButtonView2.f14516L.setVisibility(4);
                        } else {
                            floatingButtonView2.f14523Q.setVisibility(0);
                        }
                        floatingButtonView2.f14523Q.setY(floatingButtonView2.f14544d.getY());
                        floatingButtonView2.f14516L.setY(((floatingButtonView2.f14544d.getHeight() - floatingButtonView2.f14575s3) / 2.0f) + floatingButtonView2.f14544d.getY());
                        floatingButtonView2.f14544d.setVisibility(4);
                        floatingButtonView2.f14556j3 = true;
                    }
                });
                animatorSet.start();
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
                FloatingButtonView floatingButtonView = FloatingButtonView.this;
                Resources resources = floatingButtonView.f14538a.getResources();
                boolean z12 = z9;
                floatingButtonView.f14523Q.setPadding(z12 ? resources.getDimensionPixelSize(R.dimen.screen_recorder_floating_handler_layout_padding_end) : resources.getDimensionPixelSize(R.dimen.screen_recorder_floating_handler_layout_padding_start), 0, z12 ? resources.getDimensionPixelSize(R.dimen.screen_recorder_floating_handler_layout_padding_start) : resources.getDimensionPixelSize(R.dimen.screen_recorder_floating_handler_layout_padding_end), 0);
                floatingButtonView.f14523Q.setVisibility(4);
            }
        });
        objectAnimatorOfFloat.start();
    }

    /* JADX INFO: renamed from: H */
    public final void m7232H() {
        Resources resources = this.f14538a.getResources();
        this.f14552h3 = true;
        int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.screen_recorder_floating_button_handle_layout_width);
        int dimensionPixelSize2 = resources.getDimensionPixelSize(R.dimen.screen_recorder_floating_recorder_button_container_margin_end);
        int dimensionPixelSize3 = resources.getDimensionPixelSize(R.dimen.screen_recorder_floating_button_big_icon);
        int dimensionPixelSize4 = resources.getDimensionPixelSize(R.dimen.screen_recorder_floating_button_big_icon_margin);
        int i11 = dimensionPixelSize3 + dimensionPixelSize4;
        int i12 = (dimensionPixelSize4 * 4) + (dimensionPixelSize3 * 3);
        boolean z9 = this.f14539a3;
        if (!z9) {
            i12 -= i11;
        }
        m7235K((dimensionPixelSize + i12) - dimensionPixelSize2);
        m7223G(this.f14518M, 0, dimensionPixelSize, false);
        m7223G(this.f14548f, 0, i12, false);
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(dimensionPixelSize2, 0);
        valueAnimatorOfInt.setInterpolator(new SineInOut80());
        valueAnimatorOfInt.setDuration(300L);
        valueAnimatorOfInt.addUpdateListener(new C9457d(this, 0));
        valueAnimatorOfInt.start();
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.addListener(new Animator.AnimatorListener() { // from class: com.samsung.android.app.smartcapture.screenrecorder.view.FloatingButtonView.12
            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                FloatingButtonView floatingButtonView = FloatingButtonView.this;
                floatingButtonView.f14518M.setVisibility(0);
                floatingButtonView.f14529V1.setVisibility(0);
                floatingButtonView.f14557k2.setVisibility(0);
                if (floatingButtonView.f14539a3) {
                    floatingButtonView.f14555j2.setVisibility(0);
                }
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
            }
        });
        View view = this.f14518M;
        Property property = View.ALPHA;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) property, 0.0f, 1.0f);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.f14557k2, (Property<ImageView, Float>) property, 0.0f, 1.0f);
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(this.f14529V1, (Property<ImageView, Float>) property, 0.0f, 1.0f);
        if (z9) {
            animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfFloat3, ObjectAnimator.ofFloat(this.f14555j2, (Property<ImageView, Float>) property, 0.0f, 1.0f));
        } else {
            animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfFloat3);
        }
        animatorSet.setDuration(150L);
        animatorSet.start();
    }

    /* JADX INFO: renamed from: I */
    public final void m7233I(boolean z9, final boolean z11, PathInterpolator pathInterpolator, final int i11) {
        int width;
        int i12;
        int dimensionPixelSize;
        int i13;
        int i14;
        int width2;
        Context context = this.f14538a;
        Resources resources = context.getResources();
        int dimensionPixelSize2 = this.f14582w2 - (resources.getDimensionPixelSize(R.dimen.screen_recorder_floating_toolbar_total_width) - (this.f14501C2 - this.f14503D2));
        int dimensionPixelSize3 = resources.getDimensionPixelSize(R.dimen.screen_recorder_floating_toolbar_total_width);
        if (z9) {
            if (m7248l()) {
                if (z11) {
                    width = -(this.f14544d.getWidth() + this.f14501C2);
                } else {
                    i14 = this.f14582w2;
                    width2 = this.f14501C2;
                    width = i14 - width2;
                }
            } else if (z11) {
                width = -(dimensionPixelSize3 - this.f14501C2);
            } else {
                i14 = this.f14582w2;
                width2 = (dimensionPixelSize3 - this.f14501C2) - this.f14544d.getWidth();
                width = i14 - width2;
            }
            dimensionPixelSize = this.f14540b.y;
            HashMap map = DeviceUtils.f12964a;
            if (Rune.f13075n && DeviceUtils.m6295T(context) && ((!z11 || !DeviceUtils.m6294S(context)) && (z11 || DeviceUtils.m6294S(context)))) {
                Resources resources2 = context.getResources();
                int dimensionPixelSize4 = resources2.getDimensionPixelSize(R.dimen.screen_recorder_floating_toolbar_normal_layout_marginTop) + this.f14540b.y;
                int dimensionPixelSize5 = resources2.getDimensionPixelSize(R.dimen.screen_recorder_floating_toolbar_normal_layout_height) + dimensionPixelSize4;
                Float fValueOf = Float.valueOf(Settings.System.getFloat(context.getContentResolver(), "edge_handler_position_percent", 0.0f));
                Float fValueOf2 = Float.valueOf(Settings.Secure.getFloat(context.getContentResolver(), "edge_handle_size_percent", 0.0f));
                int iM6730a = EdgePanelUtils.m6730a(context, fValueOf);
                int iM6730a2 = EdgePanelUtils.m6730a(context, fValueOf2);
                int iM6748a = StatusBarUtils.m6748a(context) + context.getResources().getDimensionPixelSize(R.dimen.edge_panel_activity_action_bar_height);
                Rect rect = new Rect();
                int i15 = (iM6748a + iM6730a) - (iM6730a2 / 2);
                rect.top = i15;
                rect.bottom = iM6730a2 + i15;
                int dimensionPixelSize6 = (i15 - this.f14514J2) - resources2.getDimensionPixelSize(R.dimen.screen_recorder_floating_button_edge_panel_margin);
                int dimensionPixelSize7 = resources2.getDimensionPixelSize(R.dimen.screen_recorder_floating_button_edge_panel_margin) + (rect.bottom - this.f14514J2);
                StringBuilder sbM8502s = AbstractC2834b.m8502s("Toolbar top: ", " bottom: ", ", Restrction top: ", dimensionPixelSize4, dimensionPixelSize5);
                sbM8502s.append(dimensionPixelSize6);
                sbM8502s.append(" bottom: ");
                sbM8502s.append(dimensionPixelSize7);
                Log.m7178d("FloatingButtonView", sbM8502s.toString());
                if (dimensionPixelSize5 >= dimensionPixelSize6 && dimensionPixelSize4 <= dimensionPixelSize7 && (dimensionPixelSize = dimensionPixelSize7 - resources2.getDimensionPixelSize(R.dimen.screen_recorder_floating_toolbar_normal_layout_marginTop)) > this.f14588z2) {
                    dimensionPixelSize = (dimensionPixelSize6 - resources2.getDimensionPixelSize(R.dimen.screen_recorder_floating_toolbar_normal_layout_height)) - resources2.getDimensionPixelSize(R.dimen.screen_recorder_floating_toolbar_normal_layout_marginTop);
                }
            }
            i13 = SeslTokenTypography.FontWeight.basic_token_sys_font_weight_400_regular;
        } else {
            if (m7248l()) {
                if (z11) {
                    i12 = -(this.f14501C2 - this.f14503D2);
                    width = i12 + i11;
                } else {
                    width = (this.f14582w2 - ((this.f14544d.getWidth() + this.f14501C2) + this.f14503D2)) - i11;
                }
            } else if (z11) {
                i12 = (-((int) this.f14544d.getX())) + this.f14503D2;
                width = i12 + i11;
            } else {
                width = dimensionPixelSize2 - i11;
            }
            dimensionPixelSize = this.f14540b.y;
            i13 = 300;
        }
        final int i16 = width;
        final int i17 = dimensionPixelSize;
        WindowManager.LayoutParams layoutParams = this.f14540b;
        final int i18 = layoutParams.x;
        final int i19 = layoutParams.y;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.f14530V2 = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setInterpolator(pathInterpolator);
        this.f14530V2.setDuration(i13);
        this.f14530V2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.samsung.android.app.smartcapture.screenrecorder.view.FloatingButtonView.22
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                FloatingButtonView floatingButtonView = FloatingButtonView.this;
                if (floatingButtonView.f14542c.isAttachedToWindow()) {
                    WindowManager.LayoutParams layoutParams2 = floatingButtonView.f14540b;
                    int i21 = i18;
                    layoutParams2.x = Math.round(((i16 - i21) * fFloatValue) + i21);
                    WindowManager.LayoutParams layoutParams3 = floatingButtonView.f14540b;
                    int i22 = i19;
                    layoutParams3.y = Math.round(((i17 - i22) * fFloatValue) + i22);
                    floatingButtonView.f14531W2.updateViewLayout(floatingButtonView.f14542c, floatingButtonView.f14540b);
                }
            }
        });
        this.f14530V2.addListener(new Animator.AnimatorListener() { // from class: com.samsung.android.app.smartcapture.screenrecorder.view.FloatingButtonView.23
            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                if (i11 > 0) {
                    FloatingButtonView.this.m7233I(false, z11, new PathInterpolator(0.49f, 0.0f, 0.38f, 0.76f), 0);
                }
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
            }
        });
        this.f14530V2.start();
    }

    /* JADX INFO: renamed from: J */
    public final void m7234J(boolean z9) {
        ValueAnimator valueAnimatorOfInt = z9 ? ValueAnimator.ofInt(this.f14512H2, 0) : ValueAnimator.ofInt(0, this.f14512H2);
        valueAnimatorOfInt.setInterpolator(new SineInOut80());
        valueAnimatorOfInt.setDuration(300L);
        valueAnimatorOfInt.addUpdateListener(new C9457d(this, 1));
        valueAnimatorOfInt.start();
    }

    /* JADX WARN: Code duplicated, block: B:13:0x004a  */
    /* JADX INFO: renamed from: K */
    public final void m7235K(int i11) {
        int i12;
        int width = this.f14544d.getWidth() + this.f14501C2;
        int i13 = this.f14503D2;
        if (this.f14544d.getWidth() + i11 + i13 > this.f14582w2) {
            i13 = 0;
        }
        if (DeviceUtils.m6311e0(this.f14538a)) {
            int i14 = this.f14540b.x;
            i12 = ((this.f14582w2 - width) - i13) - i11;
            if (i14 <= i12) {
                i12 = Integer.MIN_VALUE;
            }
        } else if (this.f14540b.x < (-((int) this.f14544d.getX())) + i13 + i11) {
            i12 = (-((int) this.f14544d.getX())) + i13 + i11;
        } else {
            i12 = Integer.MIN_VALUE;
        }
        if (i12 != Integer.MIN_VALUE) {
            ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(this.f14540b.x, i12);
            valueAnimatorOfInt.setInterpolator(new SineInOut80());
            valueAnimatorOfInt.setDuration(150L);
            valueAnimatorOfInt.addUpdateListener(new C9457d(this, 2));
            valueAnimatorOfInt.start();
        }
    }

    /* JADX INFO: renamed from: L */
    public final void m7236L(int i11) {
        ImageView imageView = this.f14571r2;
        if (imageView != null) {
            imageView.setEnabled(i11 > 1);
            this.f14571r2.setAlpha(i11 > 1 ? 1.0f : 0.4f);
        }
        ImageView imageView2 = this.f14574s2;
        if (imageView2 != null) {
            imageView2.setEnabled(i11 < 100);
            this.f14574s2.setAlpha(i11 < 100 ? 1.0f : 0.4f);
        }
    }

    /* JADX INFO: renamed from: M */
    public final void m7237M(boolean z9, Configuration configuration) {
        if (!this.f14515K2) {
            m7243g();
            return;
        }
        Resources resources = this.f14538a.getResources();
        if (!z9) {
            if (this.f14586y2 != configuration.densityDpi) {
                m7251o(false);
            }
            if (this.f14497A2 != configuration.orientation) {
                this.f14525R2 = true;
            }
        }
        if (this.f14544d == null) {
            return;
        }
        int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.screen_recorder_floating_toolbar_total_width);
        int dimensionPixelSize2 = resources.getDimensionPixelSize(R.dimen.screen_recorder_floating_toolbar_total_height);
        if (!z9) {
            WindowManager.LayoutParams layoutParams = this.f14540b;
            int i11 = dimensionPixelSize / 2;
            float f11 = (layoutParams.x + i11) / this.f14582w2;
            int i12 = dimensionPixelSize2 / 2;
            float f12 = (layoutParams.y + i12) / this.f14584x2;
            m7243g();
            WindowManager.LayoutParams layoutParams2 = this.f14540b;
            layoutParams2.x = ((int) (this.f14582w2 * f11)) - i11;
            layoutParams2.y = ((int) (this.f14584x2 * f12)) - i12;
        }
        int y6 = (int) (this.f14544d.getY() + this.f14544d.getHeight());
        this.f14568p3 = y6;
        this.f14588z2 = (this.f14584x2 - y6) - this.f14503D2;
        m7239c();
        if (this.f14542c.isAttachedToWindow()) {
            this.f14531W2.updateViewLayout(this.f14542c, this.f14540b);
            if (this.f14547e3) {
                return;
            }
            new Handler().postDelayed(new Runnable() { // from class: com.samsung.android.app.smartcapture.screenrecorder.view.FloatingButtonView.16
                @Override // java.lang.Runnable
                public final void run() {
                    FloatingButtonView floatingButtonView = FloatingButtonView.this;
                    floatingButtonView.f14568p3 = (int) (floatingButtonView.f14544d.getY() + floatingButtonView.f14544d.getHeight());
                    int i13 = (floatingButtonView.f14584x2 - floatingButtonView.f14568p3) - floatingButtonView.f14503D2;
                    floatingButtonView.f14588z2 = i13;
                    if (floatingButtonView.f14540b.y > i13 - floatingButtonView.f14575s3) {
                        floatingButtonView.m7228C(1);
                    } else {
                        floatingButtonView.m7228C(2);
                    }
                }
            }, 200L);
        }
    }

    /* JADX INFO: renamed from: N */
    public final void m7238N(int i11) {
        String strM7197c = ScreenRecorderUtils.m7197c(i11);
        int i12 = i11 / 60;
        int i13 = i12 / 60;
        int i14 = i12 % 60;
        int i15 = i11 % 60;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(i13 < 10 ? AbstractC8471a.m17545f(i13, "0") : Integer.valueOf(i13));
        sb2.append(":");
        sb2.append(i14 < 10 ? AbstractC8471a.m17545f(i14, "0") : Integer.valueOf(i14));
        sb2.append(":");
        sb2.append(i15 < 10 ? AbstractC8471a.m17545f(i15, "0") : Integer.valueOf(i15));
        Log.m7178d("FloatingButtonView", sb2.toString());
        OutLineTextView outLineTextView = this.f14567p2;
        if (outLineTextView != null) {
            outLineTextView.setText(strM7197c);
        }
        this.f14505E2 = i11;
    }

    /* JADX WARN: Code duplicated, block: B:40:0x0170  */
    /* JADX WARN: Code duplicated, block: B:43:0x0178  */
    /* JADX WARN: Code duplicated, block: B:45:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: c */
    public final void m7239c() {
        int i11;
        WindowManager.LayoutParams layoutParams;
        int i12;
        int i13;
        int i14;
        Context context = this.f14538a;
        Resources resources = context.getResources();
        int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.screen_recorder_floating_toolbar_total_width);
        int dimensionPixelSize2 = resources.getDimensionPixelSize(R.dimen.screen_recorder_floating_handler_layout_width);
        int i15 = this.f14503D2;
        if (this.f14544d.getWidth() + i15 > this.f14582w2) {
            i15 = 0;
        }
        if (DeviceUtils.m6311e0(context)) {
            if (!this.f14547e3) {
                WindowManager.LayoutParams layoutParams2 = this.f14540b;
                int i16 = layoutParams2.x;
                int i17 = this.f14501C2;
                int i18 = -(i17 - i15);
                if (i16 < i18) {
                    layoutParams2.x = i18;
                }
                if (layoutParams2.x > this.f14582w2 - ((this.f14544d.getWidth() + i17) + i15)) {
                    this.f14540b.x = this.f14582w2 - ((this.f14544d.getWidth() + this.f14501C2) + i15);
                }
            } else if (this.f14545d3) {
                this.f14540b.x = -(this.f14544d.getWidth() + this.f14501C2);
                this.f14523Q.setX(this.f14544d.getX() + this.f14544d.getWidth());
                this.f14516L.setX(this.f14523Q.getX() + dimensionPixelSize2);
            } else {
                this.f14540b.x = this.f14582w2 - this.f14501C2;
                this.f14523Q.setX(this.f14544d.getX() - dimensionPixelSize2);
                this.f14516L.setX(this.f14523Q.getX() - this.f14516L.getWidth());
            }
        } else if (!this.f14547e3) {
            if (this.f14540b.x < (-((int) this.f14544d.getX())) + i15) {
                this.f14540b.x = (-((int) this.f14544d.getX())) + i15;
            }
            WindowManager.LayoutParams layoutParams3 = this.f14540b;
            int i19 = layoutParams3.x;
            int i21 = this.f14582w2 - (dimensionPixelSize - (this.f14501C2 - i15));
            if (i19 > i21) {
                layoutParams3.x = i21;
            }
        } else if (this.f14545d3) {
            this.f14540b.x = -(dimensionPixelSize - this.f14501C2);
            this.f14523Q.setX(this.f14544d.getX() + this.f14544d.getWidth());
            this.f14516L.setX(this.f14523Q.getX() + dimensionPixelSize2);
        } else {
            this.f14540b.x = this.f14582w2 - ((dimensionPixelSize - this.f14501C2) - this.f14544d.getWidth());
            this.f14523Q.setX(this.f14544d.getX() - dimensionPixelSize2);
            this.f14516L.setX(this.f14523Q.getX() - this.f14516L.getWidth());
        }
        int dimensionPixelSize3 = resources.getDimensionPixelSize(R.dimen.screen_recorder_floating_toolbar_position_y);
        if (!ScreenRecorderUtils.m7206l()) {
            if (this.f14550g3) {
                i11 = this.f14513I2 - this.f14514J2;
            }
            layoutParams = this.f14540b;
            i12 = -dimensionPixelSize3;
            if (layoutParams.y < i12) {
                layoutParams.y = i12;
            }
            i13 = layoutParams.y;
            i14 = this.f14588z2;
            if (i13 > i14) {
                layoutParams.y = i14;
            }
        }
        i11 = (int) (this.f14584x2 * 0.1f);
        dimensionPixelSize3 -= i11;
        layoutParams = this.f14540b;
        i12 = -dimensionPixelSize3;
        if (layoutParams.y < i12) {
            layoutParams.y = i12;
        }
        i13 = layoutParams.y;
        i14 = this.f14588z2;
        if (i13 > i14) {
            layoutParams.y = i14;
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m7240d(int i11, int i12) {
        ((ImageView) this.f14534Y.get(i11)).setForeground(null);
        Context context = this.f14538a;
        Drawable drawableM20516a = AbstractC11227oc.m20516a(context, R.drawable.icon_check);
        if (drawableM20516a != null) {
            if (i12 == 6) {
                drawableM20516a.setTint(context.getColor(R.color.screen_recorder_pen_setting_check_color_dark));
            } else {
                drawableM20516a.setTintList(null);
            }
        }
        ((ImageView) this.f14534Y.get(i12)).setForeground(drawableM20516a);
    }

    /* JADX INFO: renamed from: e */
    public final void m7241e() {
        ObjectAnimator objectAnimator;
        if (!this.f14515K2 || this.f14519M2) {
            return;
        }
        Handler handler = this.f14580v2;
        Runnable runnable = this.f14502C3;
        handler.removeCallbacks(runnable);
        if (this.f14524Q2 && (objectAnimator = this.f14528U2) != null) {
            objectAnimator.cancel();
            this.f14542c.setAlpha(1.0f);
        }
        handler.postDelayed(runnable, 2000L);
    }

    /* JADX INFO: renamed from: f */
    public final int m7242f(View view) {
        Resources resources = this.f14538a.getResources();
        int iIndexOf = this.f14534Y.indexOf(view);
        this.f14536Z = iIndexOf;
        switch (iIndexOf) {
            case 0:
                return resources.getColor(R.color.screen_recorder_annotation_pen_color_1, null);
            case 1:
                return resources.getColor(R.color.screen_recorder_annotation_pen_color_2, null);
            case 2:
                return resources.getColor(R.color.screen_recorder_annotation_pen_color_3, null);
            case 3:
                return resources.getColor(R.color.screen_recorder_annotation_pen_color_4, null);
            case 4:
                return resources.getColor(R.color.screen_recorder_annotation_pen_color_5, null);
            case 5:
                return resources.getColor(R.color.screen_recorder_annotation_pen_color_6, null);
            case 6:
                return resources.getColor(R.color.screen_recorder_annotation_pen_color_7, null);
            default:
                return resources.getColor(R.color.screen_recorder_annotation_pen_color_8, null);
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m7243g() {
        boolean zM7206l = ScreenRecorderUtils.m7206l();
        Context context = this.f14538a;
        if (zM7206l || ScreenRecorderUtils.m7200f()) {
            this.f14531W2 = (WindowManager) context.getSystemService("window");
        } else {
            this.f14531W2 = (WindowManager) context.getApplicationContext().getSystemService("window");
        }
        DisplayMetrics displayMetrics = new DisplayMetrics();
        this.f14531W2.getDefaultDisplay().getMetrics(displayMetrics);
        this.f14586y2 = displayMetrics.densityDpi;
        Rect rectM6283H = DeviceUtils.m6283H(context);
        this.f14582w2 = rectM6283H.width();
        this.f14584x2 = rectM6283H.height();
        this.f14513I2 = DeviceUtils.m6336r(context).height() / 2;
        this.f14514J2 = StatusBarUtils.m6748a(context);
        this.f14497A2 = context.getResources().getConfiguration().orientation;
        Log.m7178d("FloatingButtonView", "getScreenInfo: " + this.f14582w2 + "w * " + this.f14584x2 + "h, @" + this.f14586y2 + "dpi , navigator bar: " + (this.f14584x2 - displayMetrics.heightPixels) + ", orientation : " + this.f14497A2);
    }

    /* JADX INFO: renamed from: h */
    public final void m7244h() {
        if (this.f14540b.y > this.f14588z2 - this.f14575s3) {
            this.f14583w3 = true;
            m7228C(1);
        } else {
            m7228C(2);
        }
        this.f14546e.setVisibility(8);
        this.f14522P2 = false;
    }

    /* JADX INFO: renamed from: i */
    public final void m7245i() {
        View view;
        View view2 = this.f14578u2;
        if (view2 == null || view2.getVisibility() != 0) {
            return;
        }
        this.f14578u2.setVisibility(8);
        this.f14578u2 = null;
        WindowManager windowManager = this.f14531W2;
        if (windowManager == null || (view = this.f14576t2) == null) {
            return;
        }
        windowManager.removeView(view);
        this.f14576t2 = null;
    }

    /* JADX INFO: renamed from: j */
    public final void m7246j() {
        if (this.f14515K2 && this.f14543c3) {
            Resources resources = this.f14538a.getResources();
            int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.screen_recorder_floating_button_big_icon);
            int dimensionPixelSize2 = resources.getDimensionPixelSize(R.dimen.screen_recorder_floating_button_big_icon_margin);
            int i11 = dimensionPixelSize + dimensionPixelSize2;
            int i12 = (dimensionPixelSize2 * 4) + (dimensionPixelSize * 3);
            if (!this.f14539a3) {
                i12 -= i11;
            }
            this.f14548f.post(new RunnableC9454a(this, i12, i12 - i11, 0));
            ImageView imageView = this.f14557k2;
            Property property = View.ALPHA;
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) property, 1.0f, 0.0f);
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.f14555j2, (Property<ImageView, Float>) property, 1.0f, 0.0f);
            objectAnimatorOfFloat.addListener(new Animator.AnimatorListener() { // from class: com.samsung.android.app.smartcapture.screenrecorder.view.FloatingButtonView.10
                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    FloatingButtonView floatingButtonView = FloatingButtonView.this;
                    floatingButtonView.f14557k2.setVisibility(8);
                    floatingButtonView.f14543c3 = false;
                    floatingButtonView.m7245i();
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationRepeat(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animator) {
                }
            });
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
            animatorSet.setDuration(150L);
            this.f14557k2.post(new RunnableC9456c(animatorSet, 0));
            ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(this.f14555j2, (Property<ImageView, Float>) property, 0.0f, 1.0f);
            objectAnimatorOfFloat3.setStartDelay(150L);
            objectAnimatorOfFloat3.addListener(new C244211());
            AnimatorSet animatorSet2 = new AnimatorSet();
            animatorSet2.playTogether(objectAnimatorOfFloat3);
            animatorSet2.setDuration(150L);
            this.f14555j2.post(new RunnableC9456c(animatorSet2, 0));
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m7247k(boolean z9) {
        Log.m7178d("FloatingButtonView", "init floating button view");
        Context context = this.f14538a;
        Resources resources = context.getResources();
        if (ScreenRecorderUtils.m7206l() || ScreenRecorderUtils.m7200f()) {
            this.f14542c = LayoutInflater.from(context).inflate(R.layout.screen_recorder_floating_button, (ViewGroup) null);
        } else {
            this.f14542c = ((LayoutInflater) context.getSystemService("layout_inflater")).inflate(R.layout.screen_recorder_floating_button, (ViewGroup) null);
        }
        PenSizeSlider penSizeSlider = (PenSizeSlider) this.f14542c.findViewById(R.id.pen_size_seekbar);
        this.f14569q2 = penSizeSlider;
        penSizeSlider.setMax(100);
        ImageView imageView = (ImageView) this.f14542c.findViewById(R.id.pen_size_minus);
        this.f14571r2 = imageView;
        final int i11 = 0;
        imageView.setOnClickListener(new View.OnClickListener(this) { // from class: sj.e

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ FloatingButtonView f38885b;

            {
                this.f38885b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                switch (i11) {
                    case 0:
                        FloatingButtonView floatingButtonView = this.f38885b;
                        floatingButtonView.f14569q2.setValueFromUser(Math.max(1, Math.min(100, floatingButtonView.f14569q2.getValue() - 1)));
                        break;
                    default:
                        FloatingButtonView floatingButtonView2 = this.f38885b;
                        floatingButtonView2.f14569q2.setValueFromUser(Math.max(1, Math.min(100, floatingButtonView2.f14569q2.getValue() + 1)));
                        break;
                }
            }
        });
        ImageView imageView2 = (ImageView) this.f14542c.findViewById(R.id.pen_size_plus);
        this.f14574s2 = imageView2;
        final int i12 = 1;
        imageView2.setOnClickListener(new View.OnClickListener(this) { // from class: sj.e

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ FloatingButtonView f38885b;

            {
                this.f38885b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                switch (i12) {
                    case 0:
                        FloatingButtonView floatingButtonView = this.f38885b;
                        floatingButtonView.f14569q2.setValueFromUser(Math.max(1, Math.min(100, floatingButtonView.f14569q2.getValue() - 1)));
                        break;
                    default:
                        FloatingButtonView floatingButtonView2 = this.f38885b;
                        floatingButtonView2.f14569q2.setValueFromUser(Math.max(1, Math.min(100, floatingButtonView2.f14569q2.getValue() + 1)));
                        break;
                }
            }
        });
        this.f14542c.addOnLayoutChangeListener(this.f14566o3);
        this.f14544d = this.f14542c.findViewById(R.id.button_layout);
        this.f14546e = this.f14542c.findViewById(R.id.pen_setting_layout);
        this.f14511H = this.f14542c.findViewById(R.id.draw_layout);
        this.f14548f = this.f14542c.findViewById(R.id.normal_layout);
        this.f14573s = this.f14542c.findViewById(R.id.pause_stop_layout);
        FrameLayout frameLayout = (FrameLayout) this.f14542c.findViewById(R.id.record_timer_text_layout);
        this.f14516L = frameLayout;
        frameLayout.addOnLayoutChangeListener(this.f14510G3);
        this.f14518M = this.f14542c.findViewById(R.id.handle_button_layout);
        this.f14523Q = this.f14542c.findViewById(R.id.handler_layout);
        this.f14532X = this.f14542c.findViewById(R.id.pen_color_layout);
        this.f14529V1 = (ImageView) this.f14542c.findViewById(R.id.pen_button);
        this.f14551h2 = (ImageView) this.f14542c.findViewById(R.id.undo_button);
        this.f14553i2 = (ImageView) this.f14542c.findViewById(R.id.redo_button);
        this.f14561m2 = (ImageView) this.f14542c.findViewById(R.id.pause_button);
        this.f14563n2 = (ImageView) this.f14542c.findViewById(R.id.stop_button);
        this.f14555j2 = (ImageView) this.f14542c.findViewById(R.id.profile_button);
        this.f14557k2 = (ImageView) this.f14542c.findViewById(R.id.pointer_button);
        this.f14559l2 = (ImageView) this.f14542c.findViewById(R.id.pen_color_button);
        this.f14565o2 = (ImageView) this.f14542c.findViewById(R.id.handle_button);
        OutLineTextView outLineTextView = (OutLineTextView) this.f14542c.findViewById(R.id.record_time_text);
        this.f14567p2 = outLineTextView;
        if (outLineTextView != null) {
            outLineTextView.setAccessibilityDelegate(new View.AccessibilityDelegate() { // from class: com.samsung.android.app.smartcapture.screenrecorder.view.FloatingButtonView.14
                @Override // android.view.View.AccessibilityDelegate
                public final void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
                    String quantityString;
                    super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
                    FloatingButtonView floatingButtonView = FloatingButtonView.this;
                    int i13 = floatingButtonView.f14505E2;
                    Context context2 = floatingButtonView.f14538a;
                    int i14 = i13 / 60;
                    int i15 = i14 / 60;
                    int i16 = i14 % 60;
                    int i17 = i13 % 60;
                    if (i15 > 0) {
                        quantityString = context2.getString(R.string.screen_recorder_hours_minutes_seconds, Integer.valueOf(i15), Integer.valueOf(i16), Integer.valueOf(i17));
                    } else {
                        Resources resources2 = context2.getResources();
                        String quantityString2 = resources2.getQuantityString(R.plurals.screen_recorder_seconds, i17, Integer.valueOf(i17));
                        if (i16 == 0) {
                            quantityString = quantityString2;
                        } else {
                            quantityString = resources2.getQuantityString(R.plurals.screen_recorder_minutes, i16, Integer.valueOf(i16));
                            if (i17 != 0) {
                                quantityString = AbstractC10177l0.m19442h(quantityString, " ", quantityString2);
                            }
                        }
                    }
                    accessibilityNodeInfo.setContentDescription(quantityString);
                }

                @Override // android.view.View.AccessibilityDelegate
                public final void sendAccessibilityEventUnchecked(View view, AccessibilityEvent accessibilityEvent) {
                    int eventType = accessibilityEvent.getEventType();
                    if (eventType == 16 || eventType == 2048) {
                        return;
                    }
                    super.sendAccessibilityEventUnchecked(view, accessibilityEvent);
                }
            });
        }
        int color = context.getColor(R.color.screen_recorder_floating_button_tint_color);
        this.f14529V1.setColorFilter(color);
        this.f14551h2.setColorFilter(color);
        this.f14553i2.setColorFilter(color);
        this.f14561m2.setColorFilter(color);
        this.f14563n2.setColorFilter(color);
        this.f14555j2.setColorFilter(color);
        this.f14557k2.setColorFilter(color);
        this.f14565o2.setColorFilter(color);
        boolean z11 = this.f14539a3;
        if (!z11) {
            this.f14555j2.setVisibility(8);
        }
        this.f14501C2 = resources.getDimensionPixelSize(R.dimen.screen_recorder_floating_handler_layout_width) + resources.getDimensionPixelSize(R.dimen.screen_recorder_floating_record_time_max_width);
        this.f14503D2 = resources.getDimensionPixelSize(R.dimen.screen_recorder_movable_area_margin);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f14544d.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.setMarginEnd(this.f14501C2);
            this.f14544d.setLayoutParams(layoutParams);
        }
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.f14516L.getLayoutParams();
        if (layoutParams2 != null) {
            layoutParams2.setMarginEnd(context.getResources().getDimensionPixelSize(R.dimen.screen_recorder_floating_record_time_text_margin_end) + this.f14501C2);
            this.f14516L.setLayoutParams(layoutParams2);
        }
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.screen_recorder_floating_button_small_icon_margin_start);
        if (!m7248l()) {
            dimensionPixelSize = -dimensionPixelSize;
        }
        this.f14512H2 = dimensionPixelSize;
        this.f14511H.setTranslationX(dimensionPixelSize);
        ArrayList arrayList = new ArrayList();
        this.f14534Y = arrayList;
        arrayList.add((ImageView) this.f14542c.findViewById(R.id.pen_color_1));
        this.f14534Y.add((ImageView) this.f14542c.findViewById(R.id.pen_color_2));
        this.f14534Y.add((ImageView) this.f14542c.findViewById(R.id.pen_color_3));
        this.f14534Y.add((ImageView) this.f14542c.findViewById(R.id.pen_color_4));
        this.f14534Y.add((ImageView) this.f14542c.findViewById(R.id.pen_color_5));
        this.f14534Y.add((ImageView) this.f14542c.findViewById(R.id.pen_color_6));
        this.f14534Y.add((ImageView) this.f14542c.findViewById(R.id.pen_color_7));
        this.f14534Y.add((ImageView) this.f14542c.findViewById(R.id.pen_color_8));
        if (!z9) {
            WindowManager.LayoutParams layoutParams3 = new WindowManager.LayoutParams(-1, -2, DeviceUtils.m6286K("TYPE_SCREENSHOT"), 16777864, -3);
            this.f14540b = layoutParams3;
            layoutParams3.setFitInsetsIgnoringVisibility(true);
            SepWrapper$WindowManager$LayoutParams.m6679c(this.f14540b);
            SepWrapper$WindowManager$LayoutParams.m6677a(this.f14540b, (this.f14550g3 || ScreenRecorderUtils.m7200f()) ? SpenSettingSelectionInfo.FIND_TYPE_STROKE_BRUSH : -2147352576);
            SepWrapper$WindowManager$LayoutParams.m6678b(this.f14540b);
            this.f14540b.gravity = 8388659;
        }
        this.f14542c.measure(this.f14582w2, this.f14584x2);
        this.f14535Y2 = new GestureDetector(context, this.f14508F3);
        this.f14542c.setOnTouchListener(this);
        this.f14529V1.setOnTouchListener(this);
        this.f14563n2.setOnTouchListener(this);
        this.f14561m2.setOnTouchListener(this);
        this.f14551h2.setOnTouchListener(this);
        this.f14553i2.setOnTouchListener(this);
        this.f14555j2.setOnTouchListener(this);
        this.f14557k2.setOnTouchListener(this);
        this.f14532X.setOnTouchListener(this);
        this.f14518M.setOnTouchListener(this);
        this.f14565o2.setOnTouchListener(this);
        this.f14523Q.setOnTouchListener(this);
        this.f14516L.setOnTouchListener(this);
        this.f14571r2.setOnTouchListener(this);
        this.f14574s2.setOnTouchListener(this);
        this.f14529V1.setOnClickListener(this);
        this.f14561m2.setOnClickListener(this);
        this.f14563n2.setOnClickListener(this);
        this.f14551h2.setOnClickListener(this);
        this.f14551h2.setOnLongClickListener(this);
        this.f14553i2.setOnClickListener(this);
        this.f14553i2.setOnLongClickListener(this);
        this.f14571r2.setOnLongClickListener(this);
        this.f14574s2.setOnLongClickListener(this);
        this.f14555j2.setOnClickListener(this);
        this.f14557k2.setOnClickListener(this);
        this.f14532X.setOnClickListener(this);
        this.f14565o2.setOnClickListener(this);
        this.f14569q2.setOnPenSizeChangeListener(new C6099a(14, this));
        m7262z(this.f14520N2);
        m7261y(this.f14521O2);
        Iterator it = this.f14534Y.iterator();
        while (it.hasNext()) {
            ((ImageView) it.next()).setOnClickListener(this.f14504D3);
        }
        if (ScreenRecorderUtils.m7206l()) {
            this.f14529V1.setVisibility(8);
            this.f14555j2.setVisibility(8);
        }
        if (m7248l()) {
            this.f14551h2.setRotationY(180.0f);
            this.f14553i2.setRotationY(180.0f);
        }
        this.f14531W2.addView(this.f14542c, this.f14540b);
        ViewTreeObserverOnComputeInternalInsetsListenerReflection viewTreeObserverOnComputeInternalInsetsListenerReflection = this.f14562m3;
        if (viewTreeObserverOnComputeInternalInsetsListenerReflection != null) {
            ReflectionViewContainer.m6594a().m6602h(this.f14542c.getViewTreeObserver(), viewTreeObserverOnComputeInternalInsetsListenerReflection.f13334c);
        }
        this.f14542c.setOnApplyWindowInsetsListener(this.f14564n3);
        if (!this.f14549f3 || this.f14552h3) {
            return;
        }
        this.f14517L2 = true;
        m7256t(true);
        LinearLayout.LayoutParams layoutParams4 = (LinearLayout.LayoutParams) this.f14573s.getLayoutParams();
        layoutParams4.setMarginStart(context.getResources().getDimensionPixelSize(R.dimen.screen_recorder_floating_recorder_button_container_margin_end));
        this.f14573s.setLayoutParams(layoutParams4);
        this.f14518M.setVisibility(8);
        this.f14557k2.setVisibility(8);
        this.f14529V1.setVisibility(8);
        if (z11) {
            this.f14555j2.setVisibility(8);
        }
    }

    /* JADX INFO: renamed from: l */
    public final boolean m7248l() {
        return this.f14499B2 == 1;
    }

    /* JADX INFO: renamed from: m */
    public final AnimatorSet m7249m(boolean z9) {
        AnimatorSet animatorSet = new AnimatorSet();
        this.f14546e.setPivotX(this.f14532X.getX());
        if (this.f14546e.getY() > 0.0f) {
            View view = this.f14546e;
            view.setPivotY(-view.getY());
        } else {
            View view2 = this.f14546e;
            view2.setPivotY(this.f14544d.getHeight() + view2.getHeight());
        }
        float f11 = z9 ? 0.9f : 1.0f;
        float f12 = z9 ? 1.0f : 0.9f;
        animatorSet.playTogether(ObjectAnimator.ofFloat(this.f14546e, (Property<View, Float>) View.SCALE_X, f11, f12), ObjectAnimator.ofFloat(this.f14546e, (Property<View, Float>) View.SCALE_Y, f11, f12), ObjectAnimator.ofFloat(this.f14546e, (Property<View, Float>) View.ALPHA, z9 ? 0.0f : 1.0f, z9 ? 1.0f : 0.0f));
        animatorSet.setDuration(250L);
        animatorSet.setInterpolator(new SineInOut80());
        return animatorSet;
    }

    /* JADX INFO: renamed from: n */
    public final void m7250n(int i11) {
        ScreenRecorderController screenRecorderController = (ScreenRecorderController) this.f14533X2;
        screenRecorderController.getClass();
        Log.m7178d("ScreenRecorderController", "onPenColorChanged() : " + i11);
        screenRecorderController.f13924d.m7215c(i11);
        ((GradientDrawable) screenRecorderController.f13928f.f14559l2.getDrawable()).setColor(i11);
    }

    /* JADX INFO: renamed from: o */
    public final void m7251o(boolean z9) {
        if (this.f14515K2) {
            m7253q();
            m7247k(z9);
            m7229D(z9);
            m7238N(this.f14505E2);
            boolean z11 = this.f14519M2;
            Handler handler = this.f14580v2;
            if (z11) {
                m7262z(this.f14520N2);
                m7261y(this.f14521O2);
                m7257u(true);
                m7258v(ScreenRecorderSharePreference.f14444c.m7190c(this.f14538a, 50, "pen_size"));
                handler.postDelayed(new RunnableC9455b(this, 1), 1000L);
            }
            if (this.f14526S2) {
                m7260x(true);
            }
            if (this.f14527T2) {
                m7259w(true);
            }
            if (this.f14517L2) {
                m7256t(true);
                m7238N(this.f14505E2);
            }
            if (this.f14547e3 && z9) {
                handler.post(new RunnableC9455b(this, 2));
            } else {
                this.f14547e3 = false;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:43:0x0173 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:44:0x0175  */
    /* JADX WARN: Code duplicated, block: B:46:0x017b  */
    /* JADX WARN: Code duplicated, block: B:49:0x0188  */
    /* JADX WARN: Code duplicated, block: B:53:0x019b  */
    /* JADX WARN: Code duplicated, block: B:56:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:57:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:62:0x0287  */
    /* JADX WARN: Code duplicated, block: B:64:0x0298  */
    /* JADX WARN: Code duplicated, block: B:71:0x0328  */
    /* JADX WARN: Code duplicated, block: B:73:0x032e  */
    /* JADX WARN: Code duplicated, block: B:75:0x0332  */
    /* JADX WARN: Code duplicated, block: B:78:0x033a  */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i11;
        AnnotationView annotationView;
        SpenPageDoc spenPageDoc;
        AnnotationView annotationView2;
        Context context;
        SpenWritingView spenWritingView;
        int iHeight;
        FloatingButtonView floatingButtonView = this;
        Log.m7178d("FloatingButtonView", "onClick()" + view.getId());
        if (view.getId() != R.id.stop_button && floatingButtonView.f14533X2 == null) {
            Log.m7175a("FloatingButtonView", "onClick(), mClickListener is null");
            floatingButtonView.m7241e();
            return;
        }
        ValueAnimator valueAnimator = floatingButtonView.f14530V2;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            Log.m7175a("FloatingButtonView", "onClick(), Toolbar move animation is running.");
            return;
        }
        int id2 = view.getId();
        Context context2 = floatingButtonView.f14538a;
        if (id2 == R.id.stop_button) {
            floatingButtonView.m7252p();
            ScreenRecorderUtils.m7207m(context2);
        } else if (id2 == R.id.pause_button) {
            boolean z9 = floatingButtonView.f14517L2;
            boolean z11 = !z9;
            if (z9 != z11) {
                floatingButtonView.f14517L2 = z11;
                floatingButtonView.m7256t(z11);
                ((ScreenRecorderController) floatingButtonView.f14533X2).m7022k(z11);
            }
        } else if (id2 == R.id.pen_button) {
            floatingButtonView.m7257u(false);
            if (floatingButtonView.f14519M2) {
                floatingButtonView.f14519M2 = false;
                if (floatingButtonView.f14546e.getVisibility() == 0) {
                    floatingButtonView.m7244h();
                }
                final Resources resources = context2.getResources();
                m7223G(floatingButtonView.f14511H, resources.getDimensionPixelSize(R.dimen.screen_recorder_floating_toolbar_draw_layout_width), resources.getDimensionPixelSize(R.dimen.screen_recorder_floating_button_handle_layout_width), true);
                floatingButtonView.m7234J(false);
                ImageView imageView = floatingButtonView.f14551h2;
                Property property = View.ALPHA;
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) property, 1.0f, 0.0f);
                ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(floatingButtonView.f14553i2, (Property<ImageView, Float>) property, 1.0f, 0.0f);
                ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(floatingButtonView.f14532X, (Property<View, Float>) property, 1.0f, 0.0f);
                objectAnimatorOfFloat3.setDuration(80L);
                objectAnimatorOfFloat3.start();
                objectAnimatorOfFloat2.addListener(new Animator.AnimatorListener() { // from class: com.samsung.android.app.smartcapture.screenrecorder.view.FloatingButtonView.8
                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationCancel(Animator animator) {
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animator) {
                        FloatingButtonView floatingButtonView2 = FloatingButtonView.this;
                        floatingButtonView2.f14551h2.setVisibility(8);
                        floatingButtonView2.f14553i2.setVisibility(8);
                        floatingButtonView2.f14532X.setVisibility(8);
                        floatingButtonView2.f14518M.setVisibility(0);
                        floatingButtonView2.f14565o2.setContentDescription(resources.getString(R.string.floating_menu_shrink));
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationRepeat(Animator animator) {
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator animator) {
                    }
                });
                ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(floatingButtonView.f14565o2, (Property<ImageView, Float>) property, 0.0f, 1.0f);
                objectAnimatorOfFloat4.setStartDelay(150L);
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfFloat4);
                animatorSet.setDuration(150L);
                animatorSet.start();
            } else {
                floatingButtonView.f14519M2 = true;
                floatingButtonView.m7257u(true);
                floatingButtonView.m7258v(ScreenRecorderSharePreference.f14444c.m7190c(context2, 50, "pen_size"));
                floatingButtonView.m7254r();
            }
            FloatingButtonViewListener floatingButtonViewListener = floatingButtonView.f14533X2;
            boolean z12 = floatingButtonView.f14519M2;
            ScreenRecorderController screenRecorderController = (ScreenRecorderController) floatingButtonViewListener;
            screenRecorderController.getClass();
            Log.m7178d("ScreenRecorderController", "onPenButtonClick()");
            if (PackageUtils.m6556b(screenRecorderController.f13918a, "com.samsung.android.app.captureplugin")) {
                Uri uri = CapturePluginUtils.f12888a;
                File file = new File(Environment.getExternalStorageDirectory() + "/cp_debug.txt");
                if (file.exists() && !file.isDirectory()) {
                    Intent intent = new Intent();
                    intent.setClassName("com.samsung.android.app.captureplugin", "com.samsung.android.app.captureplugin.CapturePlugInService");
                    if (z12) {
                        intent.setAction("com.samsung.android.app.captureplugin.ACTION_SHOW_ANNOTATION_VIEW");
                    } else {
                        intent.setAction("com.samsung.android.app.captureplugin.ACTION_HIDE_ANNOTATION_VIEW");
                    }
                    screenRecorderController.f13918a.startForegroundService(intent);
                } else if (z12) {
                    annotationView2 = screenRecorderController.f13924d;
                    if (!annotationView2.f14458j) {
                        context = annotationView2.f14449a;
                        Log.m7178d("AnnotationView", "show()");
                        if (!annotationView2.f14458j) {
                            annotationView2.f14458j = true;
                            Log.m7178d("AnnotationView", "initView()");
                            try {
                                new Spen().initialize(context);
                                spenWritingView = annotationView2.f14450b;
                                if (spenWritingView != null) {
                                    spenWritingView.close();
                                    annotationView2.f14450b = null;
                                }
                                if (ScreenRecorderUtils.m7200f()) {
                                    annotationView2.f14453e = (WindowManager) context.getSystemService("window");
                                } else {
                                    annotationView2.f14453e = (WindowManager) context.getApplicationContext().getSystemService("window");
                                }
                                new Rect();
                                Rect rectM6283H = DeviceUtils.m6283H(context);
                                try {
                                    SpenNoteDoc spenNoteDoc = new SpenNoteDoc(context, rectM6283H.width(), rectM6283H.height());
                                    annotationView2.f14451c = spenNoteDoc;
                                    SpenPageDoc spenPageDocAppendPage = spenNoteDoc.appendPage();
                                    annotationView2.f14452d = spenPageDocAppendPage;
                                    spenPageDocAppendPage.setBackgroundColor(0);
                                    annotationView2.f14452d.clearHistory();
                                    annotationView2.f14452d.addHistoryListener(annotationView2.f14462n);
                                    SpenWritingView spenWritingView2 = new SpenWritingView(context);
                                    annotationView2.f14450b = spenWritingView2;
                                    spenWritingView2.setFrontBufferRenderingEnabled(false);
                                    annotationView2.f14450b.setToolTypeAction(1, 2);
                                    annotationView2.f14450b.setToolTypeAction(2, 2);
                                    annotationView2.f14450b.setToolTypeAction(3, 2);
                                    annotationView2.f14450b.setToolTypeAction(4, 8);
                                    annotationView2.f14450b.setToolTypeAction(6, 8);
                                    annotationView2.f14450b.setBackgroundColor(0);
                                    annotationView2.f14450b.setZoomable(false);
                                    annotationView2.f14450b.setDocument(SpenWritingDocumentFactory.createDocument(annotationView2.f14452d));
                                    annotationView2.f14450b.setContentBackgroundBitmap(annotationView2.f14452d.getBackgroundImage(), 0, 0, 0, true);
                                    annotationView2.f14450b.setHapticSoundEnabled(false);
                                    annotationView2.f14450b.setOnHoverListener(annotationView2.f14463o);
                                    SpenSettingPenInfo spenSettingPenInfo = new SpenSettingPenInfo();
                                    spenSettingPenInfo.setName("com.samsung.android.sdk.pen.pen.preload.InkPen2");
                                    spenSettingPenInfo.setPenSizeCanvasMode(SpenSettingPenInfo.PenSizeCanvasMode.AREA_BASED);
                                    annotationView2.f14450b.setPenSettingInfo(spenSettingPenInfo);
                                    annotationView2.f14450b.setOnTouchListener(new ViewOnTouchListenerC0203o(15, annotationView2));
                                    annotationView2.f14450b.setHoldLongPressEnabled(false);
                                    annotationView2.f14455g = (ViewGroup) ((LayoutInflater) context.getSystemService("layout_inflater")).inflate(R.layout.screen_recorder_annotation_layout, (ViewGroup) null);
                                    if (annotationView2.f14461m) {
                                        iHeight = (DeviceUtils.m6336r(context).height() / 2) - StatusBarUtils.m6748a(context);
                                    } else {
                                        iHeight = -1;
                                    }
                                    WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(-1, iHeight, DeviceUtils.m6286K("TYPE_UNDER_APPLICATION_OVERLAY"), 136, -3);
                                    annotationView2.f14454f = layoutParams;
                                    layoutParams.gravity = 8388659;
                                    layoutParams.screenOrientation = 14;
                                    layoutParams.x = 0;
                                    layoutParams.y = 0;
                                    layoutParams.setFitInsetsIgnoringVisibility(true);
                                    RelativeLayout relativeLayout = (RelativeLayout) annotationView2.f14455g.findViewById(R.id.spen_layout);
                                    annotationView2.m7215c(annotationView2.f14457i);
                                    relativeLayout.addView(annotationView2.f14450b);
                                    annotationView2.f14453e.addView(annotationView2.f14455g, annotationView2.f14454f);
                                } catch (Exception e2) {
                                    Log.m7176b("AnnotationView", "initSpenSdk, Exception occurred : " + e2);
                                }
                            } catch (Exception e11) {
                                Log.m7176b("AnnotationView", "initSpenSdk, Spen initialize failed : " + e11);
                            }
                        }
                        AnnotationView annotationView3 = screenRecorderController.f13924d;
                        FloatingButtonView floatingButtonView2 = screenRecorderController.f13928f;
                        annotationView3.m7215c(floatingButtonView2.m7242f((View) floatingButtonView2.f14534Y.get(floatingButtonView2.f14536Z)));
                        screenRecorderController.f13924d.m7216d(screenRecorderController.f13937k2.m7190c(screenRecorderController.f13918a, 50, "pen_size"));
                    }
                } else {
                    annotationView = screenRecorderController.f13924d;
                    if (annotationView.f14458j) {
                        if (!screenRecorderController.f13931h2) {
                            screenRecorderController.f13931h2 = annotationView.f14460l;
                        }
                        spenPageDoc = annotationView.f14452d;
                        if (spenPageDoc != null) {
                            spenPageDoc.removeAllObject();
                        }
                        annotationView.m7214b();
                        ScreenRecorderController screenRecorderController2 = (ScreenRecorderController) annotationView.f14456h;
                        screenRecorderController2.f13928f.m7262z(false);
                        screenRecorderController2.f13928f.m7261y(false);
                        annotationView.f14458j = false;
                    }
                }
            } else if (z12) {
                annotationView2 = screenRecorderController.f13924d;
                if (!annotationView2.f14458j) {
                    context = annotationView2.f14449a;
                    Log.m7178d("AnnotationView", "show()");
                    if (!annotationView2.f14458j) {
                        annotationView2.f14458j = true;
                        Log.m7178d("AnnotationView", "initView()");
                        new Spen().initialize(context);
                        spenWritingView = annotationView2.f14450b;
                        if (spenWritingView != null) {
                            spenWritingView.close();
                            annotationView2.f14450b = null;
                        }
                        if (ScreenRecorderUtils.m7200f()) {
                            annotationView2.f14453e = (WindowManager) context.getSystemService("window");
                        } else {
                            annotationView2.f14453e = (WindowManager) context.getApplicationContext().getSystemService("window");
                        }
                        new Rect();
                        Rect rectM6283H2 = DeviceUtils.m6283H(context);
                        SpenNoteDoc spenNoteDoc2 = new SpenNoteDoc(context, rectM6283H2.width(), rectM6283H2.height());
                        annotationView2.f14451c = spenNoteDoc2;
                        SpenPageDoc spenPageDocAppendPage2 = spenNoteDoc2.appendPage();
                        annotationView2.f14452d = spenPageDocAppendPage2;
                        spenPageDocAppendPage2.setBackgroundColor(0);
                        annotationView2.f14452d.clearHistory();
                        annotationView2.f14452d.addHistoryListener(annotationView2.f14462n);
                        SpenWritingView spenWritingView3 = new SpenWritingView(context);
                        annotationView2.f14450b = spenWritingView3;
                        spenWritingView3.setFrontBufferRenderingEnabled(false);
                        annotationView2.f14450b.setToolTypeAction(1, 2);
                        annotationView2.f14450b.setToolTypeAction(2, 2);
                        annotationView2.f14450b.setToolTypeAction(3, 2);
                        annotationView2.f14450b.setToolTypeAction(4, 8);
                        annotationView2.f14450b.setToolTypeAction(6, 8);
                        annotationView2.f14450b.setBackgroundColor(0);
                        annotationView2.f14450b.setZoomable(false);
                        annotationView2.f14450b.setDocument(SpenWritingDocumentFactory.createDocument(annotationView2.f14452d));
                        annotationView2.f14450b.setContentBackgroundBitmap(annotationView2.f14452d.getBackgroundImage(), 0, 0, 0, true);
                        annotationView2.f14450b.setHapticSoundEnabled(false);
                        annotationView2.f14450b.setOnHoverListener(annotationView2.f14463o);
                        SpenSettingPenInfo spenSettingPenInfo2 = new SpenSettingPenInfo();
                        spenSettingPenInfo2.setName("com.samsung.android.sdk.pen.pen.preload.InkPen2");
                        spenSettingPenInfo2.setPenSizeCanvasMode(SpenSettingPenInfo.PenSizeCanvasMode.AREA_BASED);
                        annotationView2.f14450b.setPenSettingInfo(spenSettingPenInfo2);
                        annotationView2.f14450b.setOnTouchListener(new ViewOnTouchListenerC0203o(15, annotationView2));
                        annotationView2.f14450b.setHoldLongPressEnabled(false);
                        annotationView2.f14455g = (ViewGroup) ((LayoutInflater) context.getSystemService("layout_inflater")).inflate(R.layout.screen_recorder_annotation_layout, (ViewGroup) null);
                        if (annotationView2.f14461m) {
                            iHeight = (DeviceUtils.m6336r(context).height() / 2) - StatusBarUtils.m6748a(context);
                        } else {
                            iHeight = -1;
                        }
                        WindowManager.LayoutParams layoutParams2 = new WindowManager.LayoutParams(-1, iHeight, DeviceUtils.m6286K("TYPE_UNDER_APPLICATION_OVERLAY"), 136, -3);
                        annotationView2.f14454f = layoutParams2;
                        layoutParams2.gravity = 8388659;
                        layoutParams2.screenOrientation = 14;
                        layoutParams2.x = 0;
                        layoutParams2.y = 0;
                        layoutParams2.setFitInsetsIgnoringVisibility(true);
                        RelativeLayout relativeLayout2 = (RelativeLayout) annotationView2.f14455g.findViewById(R.id.spen_layout);
                        annotationView2.m7215c(annotationView2.f14457i);
                        relativeLayout2.addView(annotationView2.f14450b);
                        annotationView2.f14453e.addView(annotationView2.f14455g, annotationView2.f14454f);
                    }
                    AnnotationView annotationView4 = screenRecorderController.f13924d;
                    FloatingButtonView floatingButtonView3 = screenRecorderController.f13928f;
                    annotationView4.m7215c(floatingButtonView3.m7242f((View) floatingButtonView3.f14534Y.get(floatingButtonView3.f14536Z)));
                    screenRecorderController.f13924d.m7216d(screenRecorderController.f13937k2.m7190c(screenRecorderController.f13918a, 50, "pen_size"));
                }
            } else {
                annotationView = screenRecorderController.f13924d;
                if (annotationView.f14458j) {
                    if (!screenRecorderController.f13931h2) {
                        screenRecorderController.f13931h2 = annotationView.f14460l;
                    }
                    spenPageDoc = annotationView.f14452d;
                    if (spenPageDoc != null) {
                        spenPageDoc.removeAllObject();
                    }
                    annotationView.m7214b();
                    ScreenRecorderController screenRecorderController3 = (ScreenRecorderController) annotationView.f14456h;
                    screenRecorderController3.f13928f.m7262z(false);
                    screenRecorderController3.f13928f.m7261y(false);
                    annotationView.f14458j = false;
                }
            }
        } else if (id2 == R.id.undo_button) {
            floatingButtonView.m7244h();
            ScreenRecorderController screenRecorderController4 = (ScreenRecorderController) floatingButtonView.f14533X2;
            screenRecorderController4.getClass();
            Log.m7178d("ScreenRecorderController", "onUndoButtonClick()");
            AnnotationView annotationView5 = screenRecorderController4.f13924d;
            if (annotationView5.f14458j && annotationView5.f14452d.isUndoable()) {
                annotationView5.f14452d.undo();
            }
        } else if (id2 == R.id.redo_button) {
            floatingButtonView.m7244h();
            ScreenRecorderController screenRecorderController5 = (ScreenRecorderController) floatingButtonView.f14533X2;
            screenRecorderController5.getClass();
            Log.m7178d("ScreenRecorderController", "onRedoButtonClick()");
            AnnotationView annotationView6 = screenRecorderController5.f13924d;
            if (annotationView6.f14458j && annotationView6.f14452d.isRedoable()) {
                annotationView6.f14452d.redo();
            }
        } else if (id2 == R.id.profile_button) {
            if (!floatingButtonView.f14537Z2) {
                floatingButtonView.f14537Z2 = true;
                floatingButtonView.f14560l3.sendEmptyMessageDelayed(0, 1500L);
                ((ScreenRecorderController) floatingButtonView.f14533X2).m7023l();
            }
        } else if (id2 == R.id.pointer_button) {
            ScreenRecorderController screenRecorderController6 = (ScreenRecorderController) floatingButtonView.f14533X2;
            screenRecorderController6.getClass();
            Log.m7178d("ScreenRecorderController", "onPointerButtonClick() : ");
            if (screenRecorderController6.f13912X) {
                screenRecorderController6.m7027p(false);
                screenRecorderController6.f13928f.m7259w(false);
                screenRecorderController6.f13912X = false;
            } else {
                FloatingButtonView floatingButtonView4 = screenRecorderController6.f13928f;
                if (floatingButtonView4.f14587y3) {
                    screenRecorderController6.m7027p(true);
                    screenRecorderController6.f13928f.m7259w(true);
                    screenRecorderController6.f13912X = true;
                    SmartCaptureSamsungAnalyticsUtils.m6195a("370", "3711");
                } else {
                    Context context3 = floatingButtonView4.f14538a;
                    View view2 = floatingButtonView4.f14578u2;
                    if (view2 == null || view2.getVisibility() != 0) {
                        floatingButtonView4.f14576t2 = ((LayoutInflater) context3.getSystemService("layout_inflater")).inflate(R.layout.screen_recorder_pointer_guide_pop_up_layout, (ViewGroup) null);
                        WindowManager.LayoutParams layoutParams3 = new WindowManager.LayoutParams(DeviceUtils.m6286K("TYPE_SCREENSHOT"), 16, -3);
                        SepWrapper$WindowManager$LayoutParams.m6677a(layoutParams3, -2147352576);
                        floatingButtonView4.f14531W2.addView(floatingButtonView4.f14576t2, layoutParams3);
                        View viewFindViewById = floatingButtonView4.f14576t2.findViewById(R.id.screen_recorder_pointer_guided_tour_popup);
                        floatingButtonView4.f14578u2 = viewFindViewById;
                        View viewFindViewById2 = viewFindViewById.findViewById(R.id.screen_recorder_pointer_guided_tour_popup_content_text);
                        View viewFindViewById3 = floatingButtonView4.f14578u2.findViewById(R.id.screen_recorder_pointer_guided_tour_popup_pointer_bubble);
                        View viewFindViewById4 = floatingButtonView4.f14578u2.findViewById(R.id.screen_recorder_pointer_guided_tour_popup_side_bubble);
                        Resources resources2 = context3.getResources();
                        ViewGroup.LayoutParams layoutParams4 = floatingButtonView4.f14578u2.getLayoutParams();
                        Rect rectM6336r = DeviceUtils.m6336r(context3);
                        Point point = new Point(rectM6336r.width(), rectM6336r.height());
                        int i12 = (int) (point.x * 0.83f);
                        int dimensionPixelSize = resources2.getDimensionPixelSize(R.dimen.screen_recorder_pointer_guided_tour_popup_min_width);
                        viewFindViewById2.measure(0, 0);
                        int measuredWidth = viewFindViewById2.getMeasuredWidth();
                        if (measuredWidth < dimensionPixelSize) {
                            layoutParams4.width = dimensionPixelSize;
                        } else {
                            layoutParams4.width = Math.min(measuredWidth, i12);
                        }
                        floatingButtonView4.f14578u2.setLayoutParams(layoutParams4);
                        int[] iArr = new int[2];
                        floatingButtonView4.f14557k2.getLocationOnScreen(iArr);
                        int i13 = iArr[0];
                        int i14 = iArr[1];
                        int i15 = DeviceUtils.m6284I(context3, WindowInsets.Type.displayCutout(), false).left;
                        int i16 = DeviceUtils.m6284I(context3, WindowInsets.Type.displayCutout(), false).right;
                        int i17 = DeviceUtils.m6284I(context3, WindowInsets.Type.displayCutout(), false).top;
                        int i18 = DeviceUtils.m6284I(context3, WindowInsets.Type.navigationBars() | WindowInsets.Type.displayCutout() | WindowInsets.Type.statusBars(), false).bottom;
                        int dimensionPixelSize2 = resources2.getDimensionPixelSize(R.dimen.screen_recorder_floating_button_big_icon);
                        int dimensionPixelSize3 = layoutParams4.width - resources2.getDimensionPixelSize(R.dimen.screen_recorder_pointer_guided_tour_popup_side_bubble_width);
                        if (DeviceUtils.m6311e0(context3)) {
                            int i19 = (point.x - i13) - (dimensionPixelSize2 / 2);
                            int i21 = (-(i19 - dimensionPixelSize3)) + i16;
                            if (i21 > -20) {
                                viewFindViewById4.getLayoutParams().width = layoutParams4.width - ((i19 - 20) - i16);
                                i11 = -20;
                            } else {
                                i11 = i21;
                            }
                        } else {
                            StringBuilder sbM8502s = AbstractC2834b.m8502s("pointerX: ", " pointerWidth: ", " leftBubbleWidth: ", i13, dimensionPixelSize2);
                            sbM8502s.append(dimensionPixelSize3);
                            sbM8502s.append(" leftInset: ");
                            sbM8502s.append(i15);
                            Log.m7178d("FloatingButtonView", sbM8502s.toString());
                            int i22 = (dimensionPixelSize2 / 2) + i13;
                            int i23 = (i22 - dimensionPixelSize3) - i15;
                            if (i23 < 20) {
                                viewFindViewById4.getLayoutParams().width = layoutParams4.width - ((i22 - 20) - i15);
                                i11 = 20;
                            } else {
                                i11 = i23;
                            }
                        }
                        int dimensionPixelSize4 = resources2.getDimensionPixelSize(R.dimen.screen_recorder_pointer_guided_tour_popup_top_margin);
                        int dimensionPixelSize5 = resources2.getDimensionPixelSize(R.dimen.screen_recorder_floating_button_big_icon_margin);
                        int dimensionPixelSize6 = resources2.getDimensionPixelSize(R.dimen.screen_recorder_floating_button_big_icon) + i14 + dimensionPixelSize5 + dimensionPixelSize4;
                        floatingButtonView4.f14578u2.measure(View.MeasureSpec.makeMeasureSpec(layoutParams4.width, 1073741824), View.MeasureSpec.makeMeasureSpec(0, 0));
                        int measuredHeight = floatingButtonView4.f14578u2.getMeasuredHeight();
                        if (dimensionPixelSize6 + measuredHeight + i18 > point.y) {
                            dimensionPixelSize6 = ((i14 - dimensionPixelSize5) - dimensionPixelSize4) - measuredHeight;
                            viewFindViewById3.setBackgroundResource(R.drawable.pointer_tip_bubble_left_02);
                            viewFindViewById4.setBackgroundResource(R.drawable.pointer_tip_bubble_right_02);
                            viewFindViewById2.setPadding(resources2.getDimensionPixelSize(R.dimen.screen_recorder_pointer_guided_tour_popup_content_left_right_padding), resources2.getDimensionPixelSize(R.dimen.screen_recorder_pointer_guided_tour_popup_content_bottom_padding), resources2.getDimensionPixelSize(R.dimen.screen_recorder_pointer_guided_tour_popup_content_left_right_padding), resources2.getDimensionPixelSize(R.dimen.screen_recorder_pointer_guided_tour_popup_content_top_padding));
                        }
                        floatingButtonView4.f14578u2.setX(i11);
                        floatingButtonView4.f14578u2.setY(dimensionPixelSize6 - i17);
                        floatingButtonView4.f14578u2.setVisibility(0);
                    }
                    screenRecorderController6.f13949q2 = screenRecorderController6.f13947p2;
                }
            }
            floatingButtonView = this;
        } else if (id2 == R.id.pen_color_layout) {
            floatingButtonView = this;
            ScreenRecorderController screenRecorderController7 = (ScreenRecorderController) floatingButtonView.f14533X2;
            screenRecorderController7.getClass();
            Log.m7178d("ScreenRecorderController", "onPenColorButtonClick()");
            AnnotationView annotationView7 = screenRecorderController7.f13924d;
            if (annotationView7.f14458j) {
                FloatingButtonView floatingButtonView5 = screenRecorderController7.f13928f;
                annotationView7.m7215c(floatingButtonView5.m7242f((View) floatingButtonView5.f14534Y.get(floatingButtonView5.f14536Z)));
                AnnotationView annotationView8 = screenRecorderController7.f13924d;
                annotationView8.getClass();
                Log.m7178d("AnnotationView", "setPenSetting()");
                annotationView8.f14450b.setToolTypeAction(1, 2);
                annotationView8.f14450b.setToolTypeAction(2, 2);
                annotationView8.f14450b.setToolTypeAction(3, 2);
            }
            if (floatingButtonView.f14546e.getVisibility() == 0) {
                floatingButtonView.m7230E();
            } else if (floatingButtonView.f14525R2) {
                int layoutDirection = context2.getResources().getConfiguration().getLayoutDirection();
                if (floatingButtonView.f14509G2 != layoutDirection) {
                    floatingButtonView.f14509G2 = layoutDirection;
                } else if (!floatingButtonView.m7248l()) {
                    floatingButtonView.f14525R2 = false;
                    floatingButtonView.f14569q2.setValue(ScreenRecorderSharePreference.f14444c.m7190c(context2, 50, "pen_size"));
                    floatingButtonView.m7236L(floatingButtonView.f14569q2.getValue());
                    floatingButtonView.m7226A();
                    floatingButtonView.f14546e.setVisibility(0);
                    floatingButtonView.m7249m(true).start();
                }
                floatingButtonView.f14546e.setVisibility(0);
                floatingButtonView.f14546e.getViewTreeObserver().addOnGlobalLayoutListener(floatingButtonView.f14506E3);
            } else {
                floatingButtonView.f14569q2.setValue(ScreenRecorderSharePreference.f14444c.m7190c(context2, 50, "pen_size"));
                floatingButtonView.m7236L(floatingButtonView.f14569q2.getValue());
                floatingButtonView.m7226A();
                floatingButtonView.f14546e.setVisibility(0);
                floatingButtonView.m7249m(true).start();
            }
        } else {
            floatingButtonView = this;
            if (id2 == R.id.handle_button) {
                if (!floatingButtonView.f14519M2) {
                    floatingButtonView.m7231F(floatingButtonView.m7248l(), false);
                }
                SmartCaptureSamsungAnalyticsUtils.m6196b("370", "3700", "Hide by button");
            }
        }
        floatingButtonView.m7241e();
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        int id2 = view.getId();
        if (id2 == R.id.undo_button || id2 == R.id.redo_button) {
            this.f14542c.post(new Runnable() { // from class: com.samsung.android.app.smartcapture.screenrecorder.view.FloatingButtonView.5
                @Override // java.lang.Runnable
                public final void run() {
                    View view2;
                    FloatingButtonView floatingButtonView = FloatingButtonView.this;
                    if (!floatingButtonView.f14554i3 || floatingButtonView.f14581v3 || (view2 = floatingButtonView.f14585x3) == null) {
                        return;
                    }
                    view2.callOnClick();
                    floatingButtonView.f14542c.postDelayed(this, 120L);
                }
            });
            return true;
        }
        if (id2 != R.id.pen_size_minus && id2 != R.id.pen_size_plus) {
            return false;
        }
        this.f14542c.post(new Runnable() { // from class: com.samsung.android.app.smartcapture.screenrecorder.view.FloatingButtonView.6
            @Override // java.lang.Runnable
            public final void run() {
                View view2;
                FloatingButtonView floatingButtonView = FloatingButtonView.this;
                if (!floatingButtonView.f14554i3 || floatingButtonView.f14581v3 || (view2 = floatingButtonView.f14585x3) == null || !view2.isEnabled()) {
                    return;
                }
                floatingButtonView.f14585x3.callOnClick();
                floatingButtonView.f14542c.postDelayed(this, 15L);
            }
        });
        return true;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        ObjectAnimator objectAnimator;
        if (this.f14515K2) {
            if (motionEvent.getAction() == 0) {
                this.f14589z3 = System.currentTimeMillis();
                this.f14498A3 = false;
                this.f14500B3 = false;
            }
            this.f14585x3 = view;
            this.f14587y3 = motionEvent.getToolType(motionEvent.getActionIndex()) == 2;
            m7245i();
            if (this.f14535Y2 != null) {
                if (this.f14547e3 && (view.equals(this.f14523Q) || view.equals(this.f14516L))) {
                    return this.f14535Y2.onTouchEvent(motionEvent);
                }
                this.f14535Y2.onTouchEvent(motionEvent);
            }
            int action = motionEvent.getAction();
            Runnable runnable = this.f14502C3;
            Handler handler = this.f14580v2;
            if (action == 0) {
                this.f14542c.setOnApplyWindowInsetsListener(null);
                view.setPressed(true);
                this.f14568p3 = (int) (this.f14544d.getY() + this.f14544d.getHeight());
                this.f14575s3 = this.f14516L.getHeight();
                WindowManager.LayoutParams layoutParams = this.f14540b;
                this.f14570q3 = layoutParams.x;
                this.f14572r3 = layoutParams.y;
                this.f14577t3 = motionEvent.getRawX();
                this.f14579u3 = motionEvent.getRawY();
                if (this.f14515K2) {
                    handler.removeCallbacks(runnable);
                    if (this.f14524Q2 && (objectAnimator = this.f14528U2) != null) {
                        objectAnimator.cancel();
                        this.f14542c.setAlpha(1.0f);
                    }
                }
            } else {
                if (action == 1) {
                    view.setPressed(false);
                    if (!this.f14581v3 && !this.f14498A3) {
                        view.performClick();
                    }
                    if (this.f14515K2 && !this.f14519M2) {
                        handler.postDelayed(runnable, 2000L);
                    }
                    if (this.f14522P2) {
                        m7226A();
                        this.f14546e.setVisibility(0);
                    }
                    this.f14581v3 = false;
                    this.f14554i3 = false;
                    this.f14542c.setOnApplyWindowInsetsListener(this.f14564n3);
                    return true;
                }
                if (action != 2) {
                    if (action != 4) {
                    }
                } else if (System.currentTimeMillis() - this.f14589z3 >= 200 || !this.f14500B3) {
                    this.f14588z2 = (this.f14584x2 - this.f14568p3) - this.f14503D2;
                    this.f14540b.x = this.f14570q3 + ((int) (motionEvent.getRawX() - this.f14577t3));
                    this.f14540b.y = this.f14572r3 + ((int) (motionEvent.getRawY() - this.f14579u3));
                    m7239c();
                    boolean z9 = this.f14583w3;
                    if (!z9 && this.f14540b.y > this.f14588z2 - this.f14575s3) {
                        this.f14583w3 = true;
                        m7228C(1);
                    } else if (z9 && this.f14540b.y <= this.f14588z2 - this.f14575s3) {
                        this.f14583w3 = false;
                        m7228C(2);
                    }
                    if (this.f14581v3) {
                        this.f14531W2.updateViewLayout(this.f14542c, this.f14540b);
                        if (this.f14515K2) {
                            this.f14524Q2 = false;
                            return true;
                        }
                    } else {
                        WindowManager.LayoutParams layoutParams2 = this.f14540b;
                        int i11 = layoutParams2.x - this.f14570q3;
                        int i12 = layoutParams2.y - this.f14572r3;
                        if (Math.sqrt((i12 * i12) + (i11 * i11)) > ViewConfiguration.get(this.f14538a).getScaledTouchSlop()) {
                            view.setPressed(false);
                            this.f14581v3 = true;
                            if (this.f14546e.getVisibility() == 0) {
                                m7244h();
                                this.f14522P2 = true;
                            }
                            this.f14531W2.updateViewLayout(this.f14542c, this.f14540b);
                            return true;
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: p */
    public final void m7252p() {
        Log.m7175a("FloatingButtonView", "mIsShowing : " + this.f14515K2);
        if (this.f14515K2) {
            m7253q();
        }
    }

    /* JADX INFO: renamed from: q */
    public final void m7253q() {
        ObjectAnimator objectAnimator;
        View view;
        Log.m7178d("FloatingButtonView", "remove floating button view");
        if (this.f14531W2 != null && (view = this.f14542c) != null && view.isShown()) {
            this.f14542c.removeOnLayoutChangeListener(this.f14566o3);
            this.f14516L.removeOnLayoutChangeListener(this.f14510G3);
            this.f14531W2.removeView(this.f14542c);
        }
        m7245i();
        if (this.f14515K2) {
            this.f14515K2 = false;
            this.f14580v2.removeCallbacks(this.f14502C3);
            if (this.f14542c != null && this.f14524Q2 && (objectAnimator = this.f14528U2) != null) {
                objectAnimator.cancel();
                this.f14542c.setAlpha(1.0f);
            }
            ValueAnimator valueAnimator = this.f14530V2;
            if (valueAnimator == null || !valueAnimator.isRunning()) {
                return;
            }
            this.f14530V2.removeAllListeners();
            this.f14530V2.cancel();
        }
    }

    /* JADX INFO: renamed from: r */
    public final void m7254r() {
        ObjectAnimator objectAnimator;
        Context context = this.f14538a;
        m7235K(context.getResources().getDimensionPixelSize(R.dimen.screen_recorder_floating_toolbar_drawing_normal_diff));
        if (this.f14515K2) {
            this.f14580v2.removeCallbacks(this.f14502C3);
            if (this.f14524Q2 && (objectAnimator = this.f14528U2) != null) {
                objectAnimator.cancel();
                this.f14542c.setAlpha(1.0f);
            }
        }
        Resources resources = context.getResources();
        m7223G(this.f14511H, resources.getDimensionPixelSize(R.dimen.screen_recorder_floating_button_handle_layout_width), resources.getDimensionPixelSize(R.dimen.screen_recorder_floating_toolbar_draw_layout_width), false);
        m7234J(true);
        ImageView imageView = this.f14565o2;
        Property property = View.ALPHA;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) property, 1.0f, 0.0f);
        objectAnimatorOfFloat.addListener(new Animator.AnimatorListener() { // from class: com.samsung.android.app.smartcapture.screenrecorder.view.FloatingButtonView.7
            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                FloatingButtonView floatingButtonView = FloatingButtonView.this;
                floatingButtonView.f14518M.setEnabled(true);
                floatingButtonView.f14518M.setVisibility(8);
                floatingButtonView.f14551h2.setVisibility(0);
                floatingButtonView.f14553i2.setVisibility(0);
                floatingButtonView.f14532X.setVisibility(0);
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
                FloatingButtonView.this.f14518M.setEnabled(false);
            }
        });
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.f14551h2, (Property<ImageView, Float>) property, 0.0f, 1.0f);
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(this.f14553i2, (Property<ImageView, Float>) property, 0.0f, 1.0f);
        ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(this.f14532X, (Property<View, Float>) property, 0.0f, 1.0f);
        objectAnimatorOfFloat2.setStartDelay(150L);
        objectAnimatorOfFloat3.setStartDelay(150L);
        objectAnimatorOfFloat4.setStartDelay(150L);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfFloat3, objectAnimatorOfFloat4);
        animatorSet.setDuration(150L);
        animatorSet.start();
        SmartCaptureSamsungAnalyticsUtils.m6195a("370", "3706");
    }

    /* JADX INFO: renamed from: s */
    public final void m7255s() {
        int x2 = (int) this.f14523Q.getX();
        int width = this.f14523Q.getWidth() + x2;
        ViewHelper.m6763j(new Rect(x2, (int) this.f14523Q.getY(), width, this.f14523Q.getHeight() + ((int) this.f14523Q.getY())), this.f14542c);
    }

    /* JADX INFO: renamed from: t */
    public final void m7256t(boolean z9) {
        Context context = this.f14538a;
        if (z9) {
            this.f14561m2.setImageResource(R.drawable.ic_player_resume);
            this.f14561m2.setContentDescription(context.getResources().getString(R.string.floating_menu_record));
            this.f14561m2.setColorFilter((ColorFilter) null);
        } else {
            this.f14561m2.setImageResource(R.drawable.ic_player_pause);
            this.f14561m2.setContentDescription(context.getResources().getString(R.string.floating_menu_pause));
            this.f14561m2.setColorFilter(context.getColor(R.color.screen_recorder_floating_button_tint_color));
        }
    }

    /* JADX INFO: renamed from: u */
    public final void m7257u(boolean z9) {
        this.f14529V1.setImageResource(R.drawable.ic_edit_draw_pencil);
        if (z9) {
            this.f14529V1.setBackgroundResource(R.drawable.selected_background);
        } else {
            this.f14529V1.setBackgroundResource(0);
        }
    }

    /* JADX INFO: renamed from: v */
    public final void m7258v(int i11) {
        int i12;
        Resources resources = this.f14538a.getResources();
        int dimension = (int) resources.getDimension(R.dimen.screen_recorder_floating_button_pen_color_padding_min);
        int dimension2 = (int) resources.getDimension(R.dimen.screen_recorder_floating_button_pen_color_padding_mid);
        int dimension3 = (int) resources.getDimension(R.dimen.screen_recorder_floating_button_pen_color_padding_max);
        if (i11 >= 50) {
            i12 = dimension2 - (((i11 - 50) * (dimension2 - dimension)) / 50);
        } else {
            i12 = dimension3 - (((dimension3 - dimension2) * i11) / 50);
        }
        this.f14559l2.setPadding(i12, i12, i12, i12);
    }

    /* JADX INFO: renamed from: w */
    public final void m7259w(boolean z9) {
        this.f14557k2.setImageResource(R.drawable.ic_hover_pointer);
        if (z9) {
            this.f14557k2.setBackgroundResource(R.drawable.selected_background);
            this.f14527T2 = true;
        } else {
            this.f14527T2 = false;
            this.f14557k2.setBackgroundResource(0);
        }
    }

    /* JADX INFO: renamed from: x */
    public final void m7260x(boolean z9) {
        this.f14555j2.setImageResource(R.drawable.ic_selfie);
        if (z9) {
            this.f14555j2.setBackgroundResource(R.drawable.selected_background);
            this.f14526S2 = true;
        } else {
            this.f14526S2 = false;
            this.f14555j2.setBackgroundResource(0);
        }
    }

    /* JADX INFO: renamed from: y */
    public final void m7261y(boolean z9) {
        this.f14553i2.setEnabled(z9);
        this.f14521O2 = z9;
        Context context = this.f14538a;
        if (z9) {
            this.f14553i2.setColorFilter(context.getColor(R.color.screen_recorder_floating_undo_button_tint));
        } else {
            this.f14553i2.setColorFilter(context.getColor(R.color.screen_recorder_floating_undo_button_disabled_tint));
            this.f14554i3 = false;
        }
    }

    /* JADX INFO: renamed from: z */
    public final void m7262z(boolean z9) {
        this.f14551h2.setEnabled(z9);
        this.f14520N2 = z9;
        Context context = this.f14538a;
        if (z9) {
            this.f14551h2.setColorFilter(context.getColor(R.color.screen_recorder_floating_undo_button_tint));
        } else {
            this.f14551h2.setColorFilter(context.getColor(R.color.screen_recorder_floating_undo_button_disabled_tint));
            this.f14554i3 = false;
        }
    }
}
