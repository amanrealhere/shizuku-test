package com.samsung.android.app.smartcapture.screenrecorder.profile.view.camera;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.Region;
import android.os.Handler;
import android.os.Looper;
import android.util.DisplayMetrics;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.widget.FrameLayout;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.baseutil.captureplugin.CapturePluginManager;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import com.samsung.android.app.smartcapture.baseutil.pkg.PackageUtils;
import com.samsung.android.app.smartcapture.baseutil.reflections.ReflectionContainer;
import com.samsung.android.app.smartcapture.baseutil.reflections.ReflectionViewContainer;
import com.samsung.android.app.smartcapture.baseutil.reflections.ViewTreeObserverOnComputeInternalInsetsListenerReflection;
import com.samsung.android.app.smartcapture.baseutil.view.StatusBarUtils;
import com.samsung.android.app.smartcapture.screenrecorder.profile.CameraStateListener;
import com.samsung.android.app.smartcapture.screenrecorder.profile.PointQueue;
import com.samsung.android.app.smartcapture.screenrecorder.profile.view.customview.CircleCameraTextureView;
import com.samsung.android.app.smartcapture.screenrecorder.util.ContextUtil;
import com.samsung.android.app.smartcapture.screenrecorder.util.Log;
import com.samsung.android.app.smartcapture.screenrecorder.util.ScreenRecorderSharePreference;
import com.samsung.android.app.smartcapture.screenrecorder.util.ScreenRecorderUtils;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import com.samsung.android.view.animation.SineInOut80;
import java.util.ArrayList;
import org.json.JSONArray;
import p257k3.AbstractC6317a;

/* JADX INFO: loaded from: classes.dex */
public class FloatingCameraView implements View.OnTouchListener {

    /* JADX INFO: renamed from: q2 */
    public static final float[] f14102q2 = {0.1f, 0.14f, 0.18f, 0.22f, 0.25f};

    /* JADX INFO: renamed from: r2 */
    public static final float[] f14103r2 = {0.16f, 0.19f, 0.22f, 0.25f, 0.28f};

    /* JADX INFO: renamed from: H */
    public ViewGroup f14104H;

    /* JADX INFO: renamed from: Q */
    public CameraStateListener f14107Q;

    /* JADX INFO: renamed from: X */
    public WindowManager f14109X;

    /* JADX INFO: renamed from: Y */
    public View f14110Y;

    /* JADX INFO: renamed from: Z */
    public WindowManager.LayoutParams f14111Z;

    /* JADX INFO: renamed from: a */
    public final Context f14112a;

    /* JADX INFO: renamed from: b */
    public Point f14113b;

    /* JADX INFO: renamed from: c */
    public Point f14114c;

    /* JADX INFO: renamed from: d */
    public boolean f14115d;

    /* JADX INFO: renamed from: f */
    public ViewGroup f14117f;

    /* JADX INFO: renamed from: i2 */
    public PointF f14119i2;

    /* JADX INFO: renamed from: k2 */
    public ArrayList f14121k2;

    /* JADX INFO: renamed from: l2 */
    public final PointF f14122l2;

    /* JADX INFO: renamed from: m2 */
    public PointQueue f14123m2;

    /* JADX INFO: renamed from: n2 */
    public ValueAnimator f14124n2;

    /* JADX INFO: renamed from: o2 */
    public Object f14125o2;

    /* JADX INFO: renamed from: s */
    public ViewGroup f14127s;

    /* JADX INFO: renamed from: e */
    public final Object f14116e = new Object();

    /* JADX INFO: renamed from: L */
    public CircleCameraTextureView f14105L = null;

    /* JADX INFO: renamed from: M */
    public View f14106M = null;

    /* JADX INFO: renamed from: V1 */
    public int f14108V1 = 0;

    /* JADX INFO: renamed from: h2 */
    public int f14118h2 = 0;

    /* JADX INFO: renamed from: j2 */
    public float f14120j2 = 350.0f;

    /* JADX INFO: renamed from: p2 */
    public final ViewTreeObserverOnComputeInternalInsetsListenerReflection f14126p2 = new ViewTreeObserverOnComputeInternalInsetsListenerReflection() { // from class: com.samsung.android.app.smartcapture.screenrecorder.profile.view.camera.FloatingCameraView.2
        @Override // com.samsung.android.app.smartcapture.baseutil.reflections.ViewTreeObserverOnComputeInternalInsetsListenerReflection
        /* JADX INFO: renamed from: a */
        public final void mo6601a(Object obj) {
            ReflectionContainer.m6591a().m6597h(obj);
            ReflectionContainer.m6591a().m6600k(obj);
            Region regionM6598i = ReflectionContainer.m6591a().m6598i(obj);
            if (regionM6598i != null) {
                Rect rect = new Rect();
                FloatingCameraView floatingCameraView = FloatingCameraView.this;
                ViewGroup viewGroup = floatingCameraView.f14127s;
                if (viewGroup != null) {
                    rect.set((int) viewGroup.getX(), (int) floatingCameraView.f14127s.getY(), (int) (floatingCameraView.f14127s.getX() + floatingCameraView.f14127s.getWidth()), (int) (floatingCameraView.f14127s.getY() + floatingCameraView.f14127s.getHeight()));
                    regionM6598i.union(rect);
                }
            }
            ReflectionContainer.m6591a().m6599j(obj, ReflectionContainer.m6591a().f13344e);
        }
    };

    public FloatingCameraView(ContextThemeWrapper contextThemeWrapper) {
        if (ScreenRecorderUtils.m7200f()) {
            this.f14112a = new ContextThemeWrapper(ContextUtil.m7172a(contextThemeWrapper, 2038), R.style.AppTheme);
        } else {
            this.f14112a = contextThemeWrapper;
        }
        this.f14122l2 = new PointF(-30000.0f, -30000.0f);
    }

    /* JADX INFO: renamed from: a */
    public final void m7071a() {
        synchronized (this.f14116e) {
            try {
                ValueAnimator valueAnimator = this.f14124n2;
                if (valueAnimator != null) {
                    valueAnimator.removeAllUpdateListeners();
                    this.f14124n2.cancel();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final PointF m7072b(PointF pointF, int i11, Point point) {
        float f11 = i11;
        PointF pointF2 = new PointF(((((point.x - f11) - 0.0f) - f11) * pointF.x) + 0.5f, ((((point.y - f11) - 0.0f) - f11) * pointF.y) + 0.5f);
        return m7079i(Math.round(pointF2.x), Math.round(pointF2.y));
    }

    /* JADX INFO: renamed from: c */
    public final void m7073c() {
        Log.m7178d("FloatingCameraView", "startHideAnimation");
        ViewGroup viewGroup = this.f14127s;
        if (viewGroup == null) {
            return;
        }
        viewGroup.setVisibility(0);
        this.f14110Y.setOnTouchListener(null);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.f14127s, "scaleX", 1.0f, 0.9f);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.f14127s, "scaleY", 1.0f, 0.9f);
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(this.f14127s, "alpha", 1.0f, 0.0f);
        objectAnimatorOfFloat.setDuration(250L);
        objectAnimatorOfFloat2.setDuration(250L);
        objectAnimatorOfFloat3.setDuration(250L);
        objectAnimatorOfFloat.setInterpolator(new SineInOut80());
        objectAnimatorOfFloat2.setInterpolator(new SineInOut80());
        objectAnimatorOfFloat3.setInterpolator(new SineInOut80());
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfFloat3);
        animatorSet.addListener(new AnimatorListenerAdapter() { // from class: com.samsung.android.app.smartcapture.screenrecorder.profile.view.camera.FloatingCameraView.4
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                FloatingCameraView floatingCameraView = FloatingCameraView.this;
                CircleCameraTextureView circleCameraTextureView = floatingCameraView.f14105L;
                if (circleCameraTextureView != null) {
                    floatingCameraView.f14104H.removeView(circleCameraTextureView);
                    floatingCameraView.f14105L = null;
                }
                new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.samsung.android.app.smartcapture.screenrecorder.profile.view.camera.FloatingCameraView.4.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        FloatingCameraView.this.m7077g();
                    }
                }, 550L);
            }
        });
        animatorSet.start();
    }

    /* JADX INFO: renamed from: d */
    public final void m7074d() {
        Context context = this.f14112a;
        this.f14109X = (WindowManager) context.getSystemService("window");
        Rect rectM6283H = DeviceUtils.m6283H(context);
        this.f14113b = new Point(rectM6283H.width(), rectM6283H.height());
        this.f14114c = new Point((int) (rectM6283H.width() * 0.5f), (int) (rectM6283H.height() * 0.5f));
        this.f14119i2 = new PointF(-99.0f, -99.0f);
        int iM7198d = ScreenRecorderUtils.m7198d(context);
        CapturePluginManager.f12885a.getClass();
        int iM6223c = CapturePluginManager.m6223c(context, "selfieVideoSize");
        if (PackageUtils.m6556b(context, "com.samsung.android.app.captureplugin") && iM6223c >= 0 && iM6223c != iM7198d) {
            ScreenRecorderUtils.m7209o(context, iM6223c);
            iM7198d = iM6223c;
        }
        float f11 = DeviceUtils.m6309d0(context) ? f14102q2[iM7198d] : f14103r2[iM7198d];
        DisplayMetrics displayMetrics = new DisplayMetrics();
        this.f14109X.getDefaultDisplay().getRealMetrics(displayMetrics);
        int iMin = (int) (Math.min(displayMetrics.widthPixels, displayMetrics.heightPixels) * f11);
        boolean zM6222b = CapturePluginManager.m6222b(context, "selfieVideoSetDouble");
        Log.m7178d("FloatingCameraView", "double selfie video size by capture plugin : " + zM6222b);
        if (zM6222b) {
            iMin *= 2;
        }
        this.f14108V1 = iMin;
        this.f14118h2 = Math.round(iMin * 0.5f);
        Log.m7178d("FloatingCameraView", "buttonSize:" + this.f14108V1);
        Log.m7178d("FloatingCameraView", "default window Size :" + this.f14113b);
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.screen_recorder_view_rec_start_item_floating, (ViewGroup) null);
        this.f14110Y = viewInflate;
        if (viewInflate != null) {
            viewInflate.semSetHoverPopupType(1);
            if (this.f14110Y.semGetHoverPopup(true) != null) {
                this.f14110Y.semGetHoverPopup(true).setContent(context.getResources().getString(R.string.floating_menu_record));
            }
            WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(-1, -1, 2038, 16777256, -3);
            this.f14111Z = layoutParams;
            layoutParams.x = 0;
            layoutParams.y = 0;
            layoutParams.semAddExtensionFlags(SpenSettingSelectionInfo.FIND_TYPE_STROKE_BRUSH);
            WindowManager.LayoutParams layoutParams2 = this.f14111Z;
            layoutParams2.gravity = 8388659;
            layoutParams2.setTitle("Screen_Recording_PIP_Preview");
            this.f14111Z.setFitInsetsIgnoringVisibility(true);
            ViewGroup viewGroup = (ViewGroup) this.f14110Y.findViewById(R.id.rec_profile_container);
            this.f14127s = viewGroup;
            if (viewGroup != null) {
                this.f14104H = (ViewGroup) viewGroup.findViewById(R.id.rec_camera_surface_view);
                this.f14127s.setVisibility(4);
                this.f14106M = this.f14127s.findViewById(R.id.fl_profile_white_frame);
            }
            ViewGroup viewGroup2 = (ViewGroup) this.f14110Y.findViewById(R.id.rec_start_anim_container);
            this.f14117f = viewGroup2;
            if (viewGroup2 != null) {
                viewGroup2.setVisibility(4);
            }
            this.f14124n2 = new ValueAnimator();
            this.f14110Y.setVisibility(8);
            this.f14110Y.setOnApplyWindowInsetsListener(new View.OnApplyWindowInsetsListener() { // from class: com.samsung.android.app.smartcapture.screenrecorder.profile.view.camera.FloatingCameraView.1
                @Override // android.view.View.OnApplyWindowInsetsListener
                public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
                    FloatingCameraView.this.m7081k();
                    return windowInsets;
                }
            });
            this.f14109X.addView(this.f14110Y, this.f14111Z);
            ViewTreeObserverOnComputeInternalInsetsListenerReflection viewTreeObserverOnComputeInternalInsetsListenerReflection = this.f14126p2;
            if (viewTreeObserverOnComputeInternalInsetsListenerReflection != null) {
                this.f14125o2 = viewTreeObserverOnComputeInternalInsetsListenerReflection.f13334c;
                ReflectionViewContainer.m6594a().m6602h(this.f14110Y.getViewTreeObserver(), this.f14125o2);
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m7075e(MotionEvent motionEvent) {
        m7071a();
        PointQueue pointQueue = this.f14123m2;
        if (pointQueue == null) {
            PointQueue pointQueue2 = new PointQueue();
            pointQueue2.f14098a = 3;
            this.f14123m2 = pointQueue2;
        } else {
            pointQueue.clear();
        }
        this.f14122l2.set(motionEvent.getRawX(), motionEvent.getRawY());
        this.f14123m2.m7070e(new PointF(this.f14127s.getX(), this.f14127s.getY()));
    }

    /* JADX INFO: renamed from: f */
    public final void m7076f(MotionEvent motionEvent) {
        float rawX = motionEvent.getRawX();
        PointF pointF = this.f14122l2;
        int i11 = (int) (rawX - pointF.x);
        int rawY = (int) (motionEvent.getRawY() - pointF.y);
        if (Math.abs(i11) > this.f14120j2 || Math.abs(rawY) > this.f14120j2) {
            Log.m7176b("FloatingCameraView", "unexpected movement");
            return;
        }
        PointF pointFM7079i = m7079i(Math.round(this.f14127s.getX()) + i11, Math.round(this.f14127s.getY()) + rawY);
        this.f14127s.setX((int) pointFM7079i.x);
        this.f14127s.setY((int) pointFM7079i.y);
        pointF.set(motionEvent.getRawX(), motionEvent.getRawY());
        this.f14123m2.m7070e(pointFM7079i);
        m7082l();
    }

    /* JADX INFO: renamed from: g */
    public final void m7077g() {
        try {
            if (this.f14110Y != null) {
                Log.m7178d("FloatingCameraView", "savePositionAndRemoveView");
                this.f14110Y.setVisibility(4);
                Log.m7178d("FloatingCameraView", "clearAll");
                m7078h();
                m7071a();
                this.f14124n2 = null;
                View view = this.f14110Y;
                if (view != null) {
                    view.setVisibility(8);
                    this.f14109X.removeView(this.f14110Y);
                    this.f14110Y = null;
                }
            }
        } catch (Exception e2) {
            Log.m7176b("FloatingCameraView", "Exception e : " + e2);
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m7078h() {
        try {
            PointF pointF = this.f14119i2;
            if (pointF != null) {
                float f11 = pointF.x;
                if (f11 != -99.0f) {
                    ArrayList arrayList = this.f14121k2;
                    if (arrayList != null) {
                        arrayList.add(0, String.valueOf(f11));
                        this.f14121k2.add(1, String.valueOf(this.f14119i2.y));
                        ScreenRecorderSharePreference screenRecorderSharePreference = ScreenRecorderSharePreference.f14444c;
                        Context context = this.f14112a;
                        String str = this.f14115d ? "pip_position_flex_mode" : "pip_position";
                        ArrayList arrayList2 = this.f14121k2;
                        screenRecorderSharePreference.getClass();
                        if (arrayList2.isEmpty()) {
                            screenRecorderSharePreference.m7194g(context, str, null);
                        } else {
                            JSONArray jSONArray = new JSONArray();
                            int size = arrayList2.size();
                            for (int i11 = 0; i11 < size; i11++) {
                                jSONArray.put(arrayList2.get(i11));
                            }
                            screenRecorderSharePreference.m7194g(context, str, jSONArray.toString());
                        }
                        Log.m7178d("FloatingCameraView", "saveRecButtonPositionOnPref : " + this.f14119i2);
                        this.f14121k2.clear();
                        return;
                    }
                    return;
                }
            }
            Log.m7176b("FloatingCameraView", "ignore saveRecButtonPositionOnPref. not initialized");
        } catch (Exception e2) {
            Log.m7176b("FloatingCameraView", "Exception e : " + e2);
        }
    }

    /* JADX INFO: renamed from: i */
    public final PointF m7079i(int i11, int i12) {
        Context context = this.f14112a;
        Resources resources = context.getResources();
        if (i11 < resources.getDimensionPixelSize(R.dimen.screen_recorder_recording_profile_postion_x)) {
            i11 = resources.getDimensionPixelSize(R.dimen.screen_recorder_recording_profile_postion_x);
        }
        if (i11 > (this.f14113b.x - this.f14108V1) - resources.getDimensionPixelSize(R.dimen.screen_recorder_recording_profile_postion_x)) {
            i11 = (this.f14113b.x - this.f14108V1) - resources.getDimensionPixelSize(R.dimen.screen_recorder_recording_profile_postion_x);
        }
        if (i12 < 0) {
            i12 = 0;
        }
        int iHeight = (((DeviceUtils.m6336r(context).height() / 2) - StatusBarUtils.m6748a(context)) - this.f14108V1) - resources.getDimensionPixelSize(R.dimen.screen_recorder_recording_profile_postion_x);
        int dimensionPixelSize = (this.f14113b.y - this.f14108V1) - resources.getDimensionPixelSize(R.dimen.screen_recorder_recording_profile_postion_x);
        if (!this.f14115d) {
            iHeight = dimensionPixelSize;
        }
        if (i12 > iHeight) {
            i12 = iHeight;
        }
        return new PointF(i11, i12);
    }

    /* JADX INFO: renamed from: j */
    public final void m7080j() {
        PointF pointF;
        int iM14160d;
        Context context = this.f14112a;
        try {
            ArrayList arrayListM7188a = ScreenRecorderSharePreference.f14444c.m7188a(context, this.f14115d ? "pip_position_flex_mode" : "pip_position");
            this.f14121k2 = arrayListM7188a;
            if (arrayListM7188a.isEmpty()) {
                pointF = null;
            } else {
                float f11 = Float.parseFloat((String) this.f14121k2.get(0));
                float f12 = Float.parseFloat((String) this.f14121k2.get(1));
                if (f11 > 1.0f) {
                    f11 = 1.0f;
                } else if (f11 < 0.0f) {
                    f11 = 0.0f;
                }
                if (f12 > 1.0f) {
                    f12 = 1.0f;
                } else if (f12 < 0.0f) {
                    f12 = 0.0f;
                }
                this.f14119i2.set(f11, f12);
                Log.m7178d("FloatingCameraView", "loadRecButtonPositionFromPref : " + this.f14119i2);
                pointF = m7072b(this.f14119i2, this.f14118h2, this.f14113b);
            }
        } catch (NumberFormatException e2) {
            Log.m7176b("FloatingCameraView", "Exception e : " + e2);
        }
        if (pointF == null) {
            if (DeviceUtils.m6311e0(context)) {
                iM14160d = this.f14113b.x - (context.getResources().getDimensionPixelSize(R.dimen.screen_recorder_recording_profile_postion_x) + this.f14118h2);
            } else {
                iM14160d = AbstractC6317a.m14160d(context, R.dimen.screen_recorder_recording_profile_postion_x, this.f14118h2);
            }
            int i11 = this.f14118h2;
            Point point = this.f14113b;
            float f13 = i11;
            PointF pointF2 = new PointF(iM14160d / (((point.x - f13) - 0.0f) - f13), f13 / (((point.y - f13) - 0.0f) - f13));
            this.f14119i2 = pointF2;
            PointF pointFM7072b = m7072b(pointF2, this.f14118h2, this.f14113b);
            float f14 = pointFM7072b.x;
            float f15 = this.f14118h2;
            pointF = new PointF(f14 - f15, pointFM7072b.y - f15);
        }
        if (this.f14127s == null || this.f14110Y == null || this.f14111Z == null || this.f14117f == null) {
            return;
        }
        Log.m7178d("FloatingCameraView", "startShowAnimation : " + pointF);
        this.f14110Y.setOnTouchListener(null);
        this.f14127s.setX((float) Math.round(pointF.x));
        this.f14127s.setY(Math.round(pointF.y));
        this.f14117f.setX(Math.round(pointF.x));
        this.f14117f.setY(Math.round(pointF.y));
        Log.m7178d("FloatingCameraView", "adjustContainersWithRecordingButtonSize");
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f14117f.getLayoutParams();
        int i12 = this.f14108V1;
        layoutParams.width = i12;
        layoutParams.height = i12;
        this.f14117f.setLayoutParams(layoutParams);
        this.f14127s.setLayoutParams(layoutParams);
        m7082l();
        this.f14110Y.setVisibility(0);
        if (this.f14104H != null) {
            CircleCameraTextureView circleCameraTextureView = new CircleCameraTextureView(context, this.f14107Q);
            this.f14105L = circleCameraTextureView;
            circleCameraTextureView.setOpaque(false);
            this.f14104H.addView(this.f14105L, new WindowManager.LayoutParams(-1, -1, 17));
            if (this.f14105L.m7084a()) {
                ViewGroup viewGroup = this.f14127s;
                if (viewGroup != null) {
                    viewGroup.setBackgroundColor(0);
                }
                View view = this.f14106M;
                if (view != null) {
                    view.setVisibility(8);
                }
            }
        }
        this.f14127s.setVisibility(0);
        this.f14127s.setScaleX(0.9f);
        this.f14127s.setScaleY(0.9f);
        this.f14127s.setAlpha(0.0f);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.f14127s, "scaleX", 0.9f, 1.0f);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.f14127s, "scaleY", 0.9f, 1.0f);
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(this.f14127s, "alpha", 0.0f, 1.0f);
        objectAnimatorOfFloat.setDuration(250L);
        objectAnimatorOfFloat2.setDuration(250L);
        objectAnimatorOfFloat3.setDuration(250L);
        objectAnimatorOfFloat.setInterpolator(new SineInOut80());
        objectAnimatorOfFloat2.setInterpolator(new SineInOut80());
        objectAnimatorOfFloat3.setInterpolator(new SineInOut80());
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfFloat3);
        animatorSet.addListener(new AnimatorListenerAdapter() { // from class: com.samsung.android.app.smartcapture.screenrecorder.profile.view.camera.FloatingCameraView.3
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                FloatingCameraView floatingCameraView = FloatingCameraView.this;
                floatingCameraView.f14110Y.setOnTouchListener(floatingCameraView);
            }
        });
        animatorSet.start();
    }

    /* JADX INFO: renamed from: k */
    public final void m7081k() {
        Rect rectM6283H = DeviceUtils.m6283H(this.f14112a);
        int iWidth = rectM6283H.width();
        int iHeight = rectM6283H.height();
        this.f14113b.set(iWidth, iHeight);
        this.f14114c.set((int) (iWidth * 0.5f), (int) (iHeight * 0.5f));
        this.f14120j2 = Math.max(iWidth, iHeight) * 0.2f;
        Log.m7175a("FloatingCameraView", "setWindowSize : " + this.f14113b);
        ValueAnimator valueAnimator = this.f14124n2;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            m7071a();
        }
        if (this.f14110Y != null) {
            Log.m7178d("FloatingCameraView", "repositionRecButton");
            synchronized (this.f14116e) {
                PointF pointFM7072b = m7072b(this.f14119i2, this.f14118h2, this.f14113b);
                this.f14127s.setX(Math.round(pointFM7072b.x));
                this.f14127s.setY(Math.round(pointFM7072b.y));
                this.f14111Z.setFitInsetsIgnoringVisibility(true);
                m7082l();
            }
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m7082l() {
        this.f14109X.updateViewLayout(this.f14110Y, this.f14111Z);
        ViewGroup viewGroup = this.f14127s;
        int i11 = this.f14118h2;
        Point point = this.f14113b;
        float f11 = i11;
        this.f14119i2 = new PointF(Math.round(viewGroup.getX()) / (((point.x - f11) - 0.0f) - f11), Math.round(viewGroup.getY()) / (((point.y - f11) - 0.0f) - f11));
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        try {
            if (motionEvent.getPointerCount() > 1) {
                Log.m7176b("FloatingCameraView", "ignore multiTouch");
                return true;
            }
            int action = motionEvent.getAction();
            if (action == 0) {
                m7075e(motionEvent);
                return true;
            }
            PointF pointF = this.f14122l2;
            if (action != 1) {
                if (action == 2) {
                    if (pointF.x == -30000.0f || pointF.y == -30000.0f) {
                        Log.m7176b("FloatingCameraView", "missing touch event ACTION_DOWN before ACTION_MOVE");
                        m7075e(motionEvent);
                    }
                    m7076f(motionEvent);
                    return true;
                }
                if (action != 3) {
                    return true;
                }
            }
            if (pointF.x != -30000.0f && pointF.y != -30000.0f) {
                m7078h();
                return true;
            }
            Log.m7176b("FloatingCameraView", "missing touch event ACTION_DOWN before ACTION_UP");
            return true;
        } catch (Exception e2) {
            Log.m7176b("FloatingCameraView", "Exception e : " + e2);
            return true;
        }
    }
}
