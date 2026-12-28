package com.samsung.android.app.smartcapture.smartselect.view;

import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.PointerIcon;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.FrameLayout;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.baseutil.analytics.SmartCaptureSamsungAnalyticsUtils;
import com.samsung.android.app.smartcapture.baseutil.aspectratio.AspectRatioTextController;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import com.samsung.android.app.smartcapture.baseutil.magnifier.MagnifierViewController;
import com.samsung.android.app.smartcapture.baseutil.setting.ScreenshotCaptureSound;
import com.samsung.android.app.smartcapture.baseutil.view.CaptureUtils;
import com.samsung.android.app.smartcapture.baseutil.view.CustomToast;
import com.samsung.android.app.smartcapture.baseutil.view.NavigationBarUtils;
import com.samsung.android.app.smartcapture.baseutil.view.ViewHelper;
import com.samsung.android.app.smartcapture.smartselect.R$id;
import com.samsung.android.app.smartcapture.smartselect.SmartClipMainService;
import com.samsung.android.app.smartcapture.smartselect.env.SmartSelectEnv;
import com.samsung.android.app.smartcapture.smartselect.util.SmartClipUtils;
import com.samsung.android.app.smartcapture.smartselect.view.SelectableCropView;
import com.samsung.android.app.smartcapture.smartselect.view.aspectratio.PreventAspectRatioTextController;
import com.samsung.android.sdk.cover.ScoverState;
import com.samsung.android.sivs.p073ai.sdkcommon.language.LlmServiceConst;
import com.samsung.android.view.animation.SineInOut80;
import java.util.ArrayList;
import p323nk.RunnableC7560g;

/* JADX INFO: loaded from: classes.dex */
public abstract class SelectableCropView extends CropView {

    /* JADX INFO: renamed from: y2 */
    public static final /* synthetic */ int f16292y2 = 0;

    /* JADX INFO: renamed from: H */
    public View f16293H;

    /* JADX INFO: renamed from: L */
    public View f16294L;

    /* JADX INFO: renamed from: M */
    public final ScreenshotCaptureSound f16295M;

    /* JADX INFO: renamed from: Q */
    public Point f16296Q;

    /* JADX INFO: renamed from: V1 */
    public Point f16297V1;

    /* JADX INFO: renamed from: d */
    public final CropViewSelectListener f16298d;

    /* JADX INFO: renamed from: e */
    public Rect f16299e;

    /* JADX INFO: renamed from: f */
    public FrameLayout f16300f;

    /* JADX INFO: renamed from: h2 */
    public Point f16301h2;

    /* JADX INFO: renamed from: i2 */
    public Paint f16302i2;

    /* JADX INFO: renamed from: j2 */
    public Paint f16303j2;

    /* JADX INFO: renamed from: k2 */
    public int f16304k2;

    /* JADX INFO: renamed from: l2 */
    public int f16305l2;

    /* JADX INFO: renamed from: m2 */
    public int f16306m2;

    /* JADX INFO: renamed from: n2 */
    public Bitmap f16307n2;

    /* JADX INFO: renamed from: o2 */
    public Rect f16308o2;

    /* JADX INFO: renamed from: p2 */
    public int f16309p2;

    /* JADX INFO: renamed from: q2 */
    public boolean f16310q2;

    /* JADX INFO: renamed from: r2 */
    public boolean f16311r2;

    /* JADX INFO: renamed from: s */
    public View f16312s;

    /* JADX INFO: renamed from: s2 */
    public boolean f16313s2;

    /* JADX INFO: renamed from: t2 */
    public boolean f16314t2;

    /* JADX INFO: renamed from: u2 */
    public final Handler f16315u2;

    /* JADX INFO: renamed from: v2 */
    public final RunnableC7560g f16316v2;

    /* JADX INFO: renamed from: w2 */
    public AspectRatioTextController f16317w2;

    /* JADX INFO: renamed from: x2 */
    public final View.OnHoverListener f16318x2;

    /* JADX INFO: renamed from: com.samsung.android.app.smartcapture.smartselect.view.SelectableCropView$1 */
    public class ViewOnHoverListenerC26081 implements View.OnHoverListener {
        public ViewOnHoverListenerC26081() {
        }

        @Override // android.view.View.OnHoverListener
        public final boolean onHover(View view, MotionEvent motionEvent) {
            int action = motionEvent.getAction();
            SelectableCropView selectableCropView = SelectableCropView.this;
            if (action != 7) {
                if (action == 9) {
                    Log.m6501a("SelectableCropView", "onHover : Hover entered to MainLayout");
                    selectableCropView.setHovered(true);
                    selectableCropView.mo7769l(selectableCropView.f16300f, 0);
                    selectableCropView.f16315u2.postDelayed(new Runnable() { // from class: com.samsung.android.app.smartcapture.smartselect.view.a
                        @Override // java.lang.Runnable
                        public final void run() {
                            SelectableCropView selectableCropView2 = SelectableCropView.this;
                            if (selectableCropView2.isHovered()) {
                                selectableCropView2.mo7769l(selectableCropView2.f16300f, 0);
                            }
                        }
                    }, 100L);
                    return false;
                }
                if (action != 10) {
                    return false;
                }
                Log.m6501a("SelectableCropView", "onHover : Hover exited from MainLayout");
                selectableCropView.setHovered(false);
                selectableCropView.m7797k(view);
                return false;
            }
            Log.m6501a("SelectableCropView", "onHover " + ((int) motionEvent.getY()) + " Hovering on main layout " + ((int) motionEvent.getY()));
            int x2 = (int) motionEvent.getX();
            int y6 = (int) motionEvent.getY();
            if ((selectableCropView.f16310q2 || selectableCropView.f16311r2) && !selectableCropView.f16313s2) {
                Point pointM7794d = selectableCropView.m7794d(new Point(x2, y6));
                int i11 = pointM7794d.x;
                y6 = pointM7794d.y;
                x2 = i11;
            }
            Point point = new Point(x2, y6);
            selectableCropView.f16301h2 = point;
            selectableCropView.setCurrentDragPosition(point);
            selectableCropView.setDragStartPos(selectableCropView.f16301h2);
            return false;
        }
    }

    public SelectableCropView(Context context, SmartSelectEnv smartSelectEnv, CropViewSelectListener cropViewSelectListener) {
        super(context, smartSelectEnv);
        this.f16304k2 = 1;
        this.f16310q2 = false;
        this.f16311r2 = false;
        this.f16313s2 = false;
        this.f16314t2 = false;
        this.f16315u2 = new Handler(Looper.getMainLooper());
        this.f16316v2 = new RunnableC7560g(this, 0);
        this.f16318x2 = new ViewOnHoverListenerC26081();
        this.f16298d = cropViewSelectListener;
        Log.m6501a("SelectableCropView", "initView()");
        setWillNotDraw(false);
        if (this.f16299e == null) {
            this.f16299e = new Rect(0, 0, 0, 0);
        }
        this.f16312s = ((SmartClipMainService) getSmartSelectEnv()).m7619l().findViewById(R.id.toolbar_top);
        this.f16293H = ((SmartClipMainService) getSmartSelectEnv()).m7619l().findViewById(R.id.crop_view_container);
        this.f16294L = ((SmartClipMainService) getSmartSelectEnv()).m7619l().findViewById(R.id.toast_popup_container);
        Point selectionMinSize = getSelectionMinSize();
        this.f16305l2 = selectionMinSize.x;
        this.f16306m2 = selectionMinSize.y;
        this.f16309p2 = getContext().getResources().getConfiguration().orientation;
        Resources resources = getResources();
        int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.dashed_line_thickness);
        int dimensionPixelSize2 = resources.getDimensionPixelSize(R.dimen.dashed_line_opaque_length);
        int dimensionPixelSize3 = resources.getDimensionPixelSize(R.dimen.dashed_line_transparent_length);
        this.f16304k2 = dimensionPixelSize;
        this.f16302i2 = m7793e(-1, dimensionPixelSize, dimensionPixelSize2, dimensionPixelSize3);
        this.f16303j2 = m7793e(-16777216, dimensionPixelSize, dimensionPixelSize2, dimensionPixelSize3);
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.selectable_crop_view, (ViewGroup) null, true);
        addView(viewInflate, -1, -1);
        this.f16300f = (FrameLayout) viewInflate.findViewById(R.id.selectable_area_container);
        setSelectableAreaContainerTouchEvent(true);
        this.f16300f.setOnHoverListener(this.f16318x2);
        Point pointM6332p = DeviceUtils.m6332p(getContext(), null);
        this.f16308o2 = new Rect(0, 0, pointM6332p.x, pointM6332p.y);
        CaptureUtils.m6720e(getContext());
        mo7782h();
        mo7783i();
        ScreenshotCaptureSound screenshotCaptureSound = new ScreenshotCaptureSound(context);
        this.f16295M = screenshotCaptureSound;
        screenshotCaptureSound.m6689a(0);
        invalidate();
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ void m7792b(SelectableCropView selectableCropView, int i11, View view) {
        Resources resources = selectableCropView.getResources();
        int dimensionPixelOffset = resources.getDimensionPixelOffset(R.dimen.penable_hover_icon_hotspot_x);
        int dimensionPixelOffset2 = resources.getDimensionPixelOffset(R.dimen.penable_hover_icon_hotspot_y);
        Log.m6501a("SelectableCropView", "setCustomHoverIcon : HotSpot pos = " + dimensionPixelOffset + " / " + dimensionPixelOffset2);
        try {
            Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(resources, i11);
            selectableCropView.f16307n2 = bitmapDecodeResource;
            view.semSetPointerIcon(2, PointerIcon.create(bitmapDecodeResource, dimensionPixelOffset, dimensionPixelOffset2));
        } catch (Resources.NotFoundException e2) {
            Log.m6502b("SelectableCropView", "setCustomHoverIcon : Could not change hover icon!");
            Log.m6502b("SelectableCropView", e2.toString());
        }
    }

    /* JADX INFO: renamed from: e */
    public static Paint m7793e(int i11, int i12, int i13, int i14) {
        Paint paint = new Paint();
        DashPathEffect dashPathEffect = new DashPathEffect(new float[]{i13, i14}, 0.0f);
        paint.setAntiAlias(true);
        paint.setColor(i11);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(i12);
        paint.setPathEffect(dashPathEffect);
        return paint;
    }

    /* JADX INFO: renamed from: c */
    public void mo7767c() {
        this.f16296Q = null;
        this.f16297V1 = null;
        invalidate();
        setSelectableAreaContainerTouchEvent(true);
    }

    /* JADX INFO: renamed from: d */
    public final Point m7794d(Point point) {
        int i11;
        int i12 = point.x;
        int i13 = point.y;
        int iM6736b = NavigationBarUtils.m6736b(getContext());
        if (iM6736b == 0) {
            int i14 = this.f16308o2.bottom;
            if (i13 > i14) {
                i13 = i14 - this.f16304k2;
            }
        } else if (iM6736b == 1) {
            int i15 = this.f16308o2.left;
            if (i12 < i15) {
                i12 = i15 + this.f16304k2;
            }
        } else if (iM6736b == 2 && i12 > (i11 = this.f16308o2.right)) {
            i12 = i11 - this.f16304k2;
        }
        return new Point(i12, i13);
    }

    /* JADX INFO: renamed from: f */
    public final void m7795f() {
        Point point;
        Point point2 = this.f16296Q;
        if (point2 == null || (point = this.f16297V1) == null) {
            Log.m6502b("SelectableCropView", point2 == null ? "mCurDragPos is null" : " mDragStartPos is null");
            return;
        }
        int iAbs = Math.abs(point2.x - point.x);
        int iAbs2 = Math.abs(this.f16296Q.y - this.f16297V1.y);
        if (iAbs < this.f16305l2 || iAbs2 < this.f16306m2) {
            return;
        }
        this.f16317w2.mo6216f(iAbs, iAbs2);
        this.f16317w2.mo6214d(this.f16296Q, this.f16297V1);
    }

    /* JADX INFO: renamed from: g */
    public final void m7796g() {
        View viewFindViewById = ((SmartClipMainService) getSmartSelectEnv()).m7619l().findViewById(R$id.smart_select_guided_tour_popup);
        if (viewFindViewById == null || viewFindViewById.getVisibility() != 0) {
            return;
        }
        viewFindViewById.setVisibility(8);
        this.f16312s.bringToFront();
        SharedPreferences.Editor editorEdit = getContext().getSharedPreferences("smart_select_guided_tour_popup", 0).edit();
        editorEdit.putBoolean("doNotShowAgainPopup", true);
        editorEdit.apply();
    }

    public Point getSelectionMinSize() {
        Point point = new Point();
        point.x = getResources().getDimensionPixelSize(R.dimen.penable_min_crop_width);
        point.y = getResources().getDimensionPixelSize(R.dimen.penable_min_crop_height);
        return point;
    }

    /* JADX INFO: renamed from: h */
    public void mo7782h() {
        MagnifierViewController magnifierViewController = new MagnifierViewController(getContext());
        this.f16146c = magnifierViewController;
        magnifierViewController.m6521b();
        addView(this.f16146c.f13216a, -1, -1);
        this.f16146c.mo6524e();
    }

    /* JADX INFO: renamed from: i */
    public void mo7783i() {
        this.f16317w2 = new PreventAspectRatioTextController(getContext());
    }

    /* JADX INFO: renamed from: j */
    public boolean mo7768j(View view, MotionEvent motionEvent) {
        Context context = getContext();
        boolean z9 = false;
        if (motionEvent.getToolType(motionEvent.getActionIndex()) != 1) {
            int x2 = (int) motionEvent.getX();
            int y6 = (int) motionEvent.getY();
            int action = motionEvent.getAction();
            Handler handler = this.f16315u2;
            if (action == 2) {
                if ((this.f16310q2 || this.f16311r2) && !this.f16313s2) {
                    Point pointM7794d = m7794d(new Point(x2, y6));
                    x2 = pointM7794d.x;
                    y6 = pointM7794d.y;
                }
                Rect rect = this.f16299e;
                rect.right = x2;
                rect.bottom = y6;
                setCurrentDragPosition(new Point(x2, y6));
                m7795f();
                RunnableC7560g runnableC7560g = this.f16316v2;
                handler.removeCallbacks(runnableC7560g);
                handler.post(runnableC7560g);
                return false;
            }
            if (motionEvent.getAction() == 0) {
                if (this.f16312s.getVisibility() == 0) {
                    m7798m();
                    m7796g();
                }
                setExcludeSystemGestureRectsAsWindowBounds(context);
                Rect rect2 = this.f16299e;
                rect2.left = x2;
                rect2.top = y6;
                setDragStartPos(new Point(x2, y6));
                context.sendBroadcast(new Intent("com.samsung.android.video.VIDEOPLAYER_PAUSE"));
                Log.m6501a("SelectableCropView", "context.sendBroadcast : VIDEOPLAYER_PAUSE");
                this.f16310q2 = NavigationBarUtils.m6737c(context);
                this.f16313s2 = NavigationBarUtils.m6739e(context);
                ContentResolver contentResolver = context.getContentResolver();
                if (contentResolver != null && Settings.Global.getInt(contentResolver, "task_bar", 0) == 1) {
                    z9 = true;
                }
                this.f16311r2 = z9;
                this.f16317w2.mo6217g();
                return true;
            }
            if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                Log.m6501a("SelectableCropView", "onSelectableAreaViewTouch() MotionEvent.ACTION_UP");
                ViewHelper.m6764k(this, new ArrayList());
                this.f16317w2.mo6218h();
                setSelectableAreaContainerTouchEvent(false);
                this.f16146c.mo6528i();
                this.f16299e.sort();
                if (this.f16299e.width() < this.f16305l2 || this.f16299e.height() < this.f16306m2) {
                    CustomToast.m6728a(this.f16294L, getResources().getString(R.string.toast_min_area), 0);
                    Point pointM6342u = DeviceUtils.m6342u(context);
                    this.f16299e.set(pointM6342u.x, pointM6342u.y, 0, 0);
                    new Handler().postDelayed(new RunnableC7560g(this, 1), NavigationBarUtils.m6738d(getContext()) ? 2000L : 0L);
                    return false;
                }
                setHovered(false);
                setEnabled(false);
                this.f16310q2 = false;
                this.f16313s2 = false;
                handler.postDelayed(new RunnableC7560g(this, 2), 100L);
                this.f16295M.m6693e();
                SmartCaptureSamsungAnalyticsUtils.m6196b("300", "3003", DeviceUtils.m6277B(context).getPackageName());
                return false;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: k */
    public final void m7797k(View view) {
        Log.m6501a("SelectableCropView", "releaseCustomHoverIcon");
        try {
            view.semSetPointerIcon(2, PointerIcon.getSystemIcon(getContext(), 20001));
            Bitmap bitmap = this.f16307n2;
            if (bitmap != null) {
                bitmap.recycle();
                this.f16307n2 = null;
            }
        } catch (Resources.NotFoundException e2) {
            Log.m6502b("SelectableCropView", "releaseCustomHoverIcon : Could not change hover icon!");
            Log.m6502b("SelectableCropView", e2.toString());
        }
    }

    /* JADX INFO: renamed from: l */
    public abstract void mo7769l(View view, int i11);

    /* JADX INFO: renamed from: m */
    public final void m7798m() {
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(getContext(), R.anim.top_toolbar_move_up);
        this.f16312s.setVisibility(4);
        animationLoadAnimation.setInterpolator(new SineInOut80());
        this.f16312s.startAnimation(animationLoadAnimation);
        this.f16300f.setOnHoverListener(null);
    }

    /* JADX INFO: renamed from: n */
    public final void m7799n() {
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(getContext(), R.anim.top_toolbar_move_down);
        animationLoadAnimation.setInterpolator(new SineInOut80());
        this.f16312s.setVisibility(0);
        this.f16312s.startAnimation(animationLoadAnimation);
        this.f16314t2 = false;
        animationLoadAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: com.samsung.android.app.smartcapture.smartselect.view.SelectableCropView.2
            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationEnd(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationRepeat(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationStart(Animation animation) {
                SelectableCropView selectableCropView = SelectableCropView.this;
                selectableCropView.f16300f.setOnHoverListener(selectableCropView.f16318x2);
            }
        });
    }

    @Override // android.view.View
    public final WindowInsets onApplyWindowInsets(WindowInsets windowInsets) {
        this.f16308o2 = SmartClipUtils.m7746a(DeviceUtils.m6332p(getContext(), null), windowInsets, 0);
        return super.onApplyWindowInsets(windowInsets);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        requestApplyInsets();
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        int i11 = this.f16309p2;
        int i12 = configuration.orientation;
        if (i11 != i12) {
            this.f16309p2 = i12;
        }
        super.onConfigurationChanged(configuration);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        Point point = this.f16296Q;
        int i11 = point.x;
        Point point2 = this.f16297V1;
        int i12 = i11 - point2.x;
        int i13 = point.y - point2.y;
        int iAbs = Math.abs(i12);
        int iAbs2 = Math.abs(i13);
        if (iAbs < this.f16305l2 || iAbs2 < this.f16306m2) {
            this.f16303j2.setAlpha(LlmServiceConst.Error.Code.DEVICE_INIT_ERROR);
            this.f16302i2.setAlpha(LlmServiceConst.Error.Code.DEVICE_INIT_ERROR);
        } else {
            this.f16303j2.setAlpha(ScoverState.TYPE_NFC_SMART_COVER);
            this.f16302i2.setAlpha(ScoverState.TYPE_NFC_SMART_COVER);
        }
    }

    @Override // android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (this.f16314t2) {
            return true;
        }
        if (action != 7) {
            if (action == 9) {
                this.f16146c.mo6523d(1);
                this.f16146c.mo6526g(motionEvent.getX(), motionEvent.getY());
                return false;
            }
            if (action != 10) {
                return false;
            }
            this.f16146c.mo6528i();
            return false;
        }
        int x2 = (int) motionEvent.getX();
        int y6 = (int) motionEvent.getY();
        if ((this.f16310q2 || this.f16311r2) && !this.f16313s2) {
            Point pointM7794d = m7794d(new Point(x2, y6));
            x2 = pointM7794d.x;
            y6 = pointM7794d.y;
        }
        this.f16146c.mo6530k(x2, y6);
        return false;
    }

    public void setCurrentDragPosition(Point point) {
        this.f16296Q = point;
    }

    public void setDragStartPos(Point point) {
        this.f16297V1 = point;
    }

    public void setExcludeSystemGestureRectsAsWindowBounds(Context context) {
        ViewHelper.m6763j(DeviceUtils.m6336r(context), this);
    }

    public void setSelectableAreaContainerTouchEvent(final boolean z9) {
        this.f16300f.setOnTouchListener(new View.OnTouchListener() { // from class: nk.f
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                int i11 = SelectableCropView.f16292y2;
                if (z9) {
                    return this.f31655a.mo7768j(view, motionEvent);
                }
                return true;
            }
        });
    }
}
