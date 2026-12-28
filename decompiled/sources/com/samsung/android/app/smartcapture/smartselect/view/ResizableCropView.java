package com.samsung.android.app.smartcapture.smartselect.view;

import af.ViewOnClickListenerC0248f;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.view.animation.AccelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.core.widget.C0332s;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.baseutil.aspectratio.ResizableAspectRatioTextController;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import com.samsung.android.app.smartcapture.baseutil.device.DexUtils;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import com.samsung.android.app.smartcapture.baseutil.magnifier.MagnifierViewController;
import com.samsung.android.app.smartcapture.baseutil.setting.ScreenshotCaptureSound;
import com.samsung.android.app.smartcapture.baseutil.view.NavigationBarUtils;
import com.samsung.android.app.smartcapture.baseutil.view.TaskBarUtils;
import com.samsung.android.app.smartcapture.baseutil.view.ViewHelper;
import com.samsung.android.app.smartcapture.smartselect.SmartClipMainService;
import com.samsung.android.app.smartcapture.smartselect.env.SmartSelectEnv;
import com.samsung.android.app.smartcapture.smartselect.util.SmartClipUtils;
import com.samsung.android.sivs.p073ai.sdkcommon.language.LlmServiceConst;
import mh.RunnableC7272e;
import p012ab.ViewOnTouchListenerC0203o;

/* JADX INFO: loaded from: classes.dex */
public abstract class ResizableCropView extends CropView {

    /* JADX INFO: renamed from: F2 */
    public static final /* synthetic */ int f16256F2 = 0;

    /* JADX INFO: renamed from: A2 */
    public final RunnableC7272e f16257A2;

    /* JADX INFO: renamed from: B2 */
    public final int f16258B2;

    /* JADX INFO: renamed from: C2 */
    public boolean f16259C2;

    /* JADX INFO: renamed from: D2 */
    public ResizableAspectRatioTextController f16260D2;

    /* JADX INFO: renamed from: E2 */
    public final Handler f16261E2;

    /* JADX INFO: renamed from: H */
    public ImageView f16262H;

    /* JADX INFO: renamed from: L */
    public ImageView f16263L;

    /* JADX INFO: renamed from: M */
    public ScreenshotCaptureSound f16264M;

    /* JADX INFO: renamed from: Q */
    public boolean f16265Q;

    /* JADX INFO: renamed from: V1 */
    public Paint f16266V1;

    /* JADX INFO: renamed from: d */
    public Rect f16267d;

    /* JADX INFO: renamed from: e */
    public FrameLayout f16268e;

    /* JADX INFO: renamed from: f */
    public ImageView f16269f;

    /* JADX INFO: renamed from: h2 */
    public Paint f16270h2;

    /* JADX INFO: renamed from: i2 */
    public float f16271i2;

    /* JADX INFO: renamed from: j2 */
    public float f16272j2;

    /* JADX INFO: renamed from: k2 */
    public int f16273k2;

    /* JADX INFO: renamed from: l2 */
    public int f16274l2;

    /* JADX INFO: renamed from: m2 */
    public int f16275m2;

    /* JADX INFO: renamed from: n2 */
    public Rect f16276n2;

    /* JADX INFO: renamed from: o2 */
    public int f16277o2;

    /* JADX INFO: renamed from: p2 */
    public long f16278p2;

    /* JADX INFO: renamed from: q2 */
    public int f16279q2;

    /* JADX INFO: renamed from: r2 */
    public int f16280r2;

    /* JADX INFO: renamed from: s */
    public ImageView f16281s;

    /* JADX INFO: renamed from: s2 */
    public int f16282s2;

    /* JADX INFO: renamed from: t2 */
    public int f16283t2;

    /* JADX INFO: renamed from: u2 */
    public final boolean f16284u2;

    /* JADX INFO: renamed from: v2 */
    public int f16285v2;

    /* JADX INFO: renamed from: w2 */
    public View f16286w2;

    /* JADX INFO: renamed from: x2 */
    public View f16287x2;

    /* JADX INFO: renamed from: y2 */
    public final CropViewSelectListener f16288y2;

    /* JADX INFO: renamed from: z2 */
    public final Handler f16289z2;

    public ResizableCropView(Context context, SmartSelectEnv smartSelectEnv, CropViewSelectListener cropViewSelectListener) {
        super(context, smartSelectEnv);
        this.f16283t2 = 2;
        this.f16284u2 = false;
        Handler handler = new Handler(Looper.getMainLooper()) { // from class: com.samsung.android.app.smartcapture.smartselect.view.ResizableCropView.1
            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                if (message.what == 4) {
                    ResizableCropView.this.f16265Q = false;
                }
            }
        };
        this.f16289z2 = handler;
        this.f16257A2 = new RunnableC7272e(6, this);
        this.f16259C2 = false;
        this.f16261E2 = new Handler() { // from class: com.samsung.android.app.smartcapture.smartselect.view.ResizableCropView.2
            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                super.handleMessage(message);
                removeMessages(0);
                ResizableCropView.this.f16259C2 = false;
            }
        };
        this.f16288y2 = cropViewSelectListener;
        mo7760j();
        mo7757f(context);
        mo7764s();
        invalidate();
        this.f16285v2 = DeviceUtils.m6318i(context);
        this.f16284u2 = DeviceUtils.m6293R(this.f16144a);
        this.f16258B2 = context.getResources().getDimensionPixelSize(R.dimen.screen_write_handler_width);
        ((SmartClipMainService) smartSelectEnv).f15707L.add(new Messenger(handler));
    }

    private Point getScreenSize() {
        Context context = this.f16144a;
        Point pointM6332p = DeviceUtils.m6332p(context, null);
        if (!DexUtils.m6359h(context, ((SmartClipMainService) getSmartSelectEnv()).f15726n2)) {
            return pointM6332p;
        }
        DisplayMetrics displayMetrics = new DisplayMetrics();
        context.getDisplay().getMetrics(displayMetrics);
        Point point = new Point(displayMetrics.widthPixels, displayMetrics.heightPixels);
        point.y -= TaskBarUtils.m6750a(context);
        return point;
    }

    /* JADX INFO: renamed from: b */
    public final void m7784b() {
        Paint paint = new Paint();
        this.f16266V1 = paint;
        paint.setColor(getResources().getColor(R.color.resizable_crop_view_line_white_color, null));
        this.f16266V1.setAntiAlias(true);
        Paint paint2 = this.f16266V1;
        Paint.Style style = Paint.Style.STROKE;
        paint2.setStyle(style);
        this.f16266V1.setStrokeWidth(getResources().getDimensionPixelSize(R.dimen.resizable_crop_view_line_white_stroke_size));
        Paint paint3 = new Paint();
        this.f16270h2 = paint3;
        paint3.setColor(getResources().getColor(R.color.resizable_crop_view_line_black_color, null));
        this.f16270h2.setAntiAlias(true);
        this.f16270h2.setStyle(style);
        this.f16270h2.setStrokeWidth(getResources().getDimensionPixelSize(R.dimen.resizable_crop_view_line_black_stroke_size));
    }

    /* JADX INFO: renamed from: c */
    public void mo7756c(Canvas canvas) {
        canvas.save();
        canvas.clipOutRect(this.f16267d);
        canvas.drawColor(this.f16273k2);
        canvas.clipRect(new Rect(0, 0, canvas.getWidth(), canvas.getHeight()));
        canvas.restore();
    }

    /* JADX INFO: renamed from: d */
    public final void m7785d(Canvas canvas) {
        Rect rect = this.f16267d;
        float f11 = rect.left;
        float fHeight = (rect.height() / 3) + rect.top;
        Rect rect2 = this.f16267d;
        RectF rectF = new RectF(f11, fHeight, rect2.right, ((rect2.height() / 3) * 2) + rect2.top);
        canvas.drawRect(rectF, this.f16266V1);
        Rect rect3 = this.f16267d;
        float fWidth = (rect3.width() / 3) + rect3.left;
        Rect rect4 = this.f16267d;
        RectF rectF2 = new RectF(fWidth, rect4.top, ((rect4.width() / 3) * 2) + rect4.left, this.f16267d.bottom);
        canvas.drawRect(rectF2, this.f16266V1);
        float dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.resizable_crop_view_line_white_stroke_size);
        rectF.offset(0.0f, dimensionPixelSize);
        canvas.drawRect(rectF, this.f16270h2);
        rectF2.offset(dimensionPixelSize, 0.0f);
        canvas.drawRect(rectF2, this.f16270h2);
    }

    /* JADX INFO: renamed from: e */
    public final void m7786e(Canvas canvas) {
        Rect rect = this.f16267d;
        RectF rectF = new RectF(rect.left, rect.top, rect.right, rect.bottom);
        canvas.drawRect(rectF, this.f16266V1);
        rectF.offset(0.0f, getResources().getDimensionPixelSize(R.dimen.resizable_crop_view_line_black_stroke_size));
        canvas.drawRect(rectF, this.f16270h2);
    }

    /* JADX INFO: renamed from: f */
    public abstract void mo7757f(Context context);

    /* JADX INFO: renamed from: g */
    public void mo7758g() {
        m7784b();
        View viewInflate = LayoutInflater.from(this.f16144a).inflate(R.layout.rectangle_resizable_crop_view, (ViewGroup) null, false);
        this.f16287x2 = viewInflate;
        addView(viewInflate, -1, -1);
        View viewFindViewById = this.f16287x2.findViewById(R.id.crop_confirm_button);
        this.f16286w2 = viewFindViewById;
        ViewHelper.m6760g(viewFindViewById, getResources().getDimensionPixelSize(R.dimen.crop_done_button_background_radius), getResources().getColor(R.color.crop_done_background_color, null));
        this.f16286w2.setSoundEffectsEnabled(false);
        this.f16286w2.setOnClickListener(new ViewOnClickListenerC0248f(20, this));
    }

    public int getAnimatedDimEndValue() {
        return LlmServiceConst.Error.Code.DEVICE_INIT_ERROR;
    }

    public int getHandlerInsidePositionOffset() {
        return getResources().getDimensionPixelSize(R.dimen.smart_select_crop_handle_inside_position_offset);
    }

    public Point getSelectionMinSize() {
        Point point = new Point();
        point.x = getResources().getDimensionPixelSize(R.dimen.min_crop_size);
        point.y = getResources().getDimensionPixelSize(R.dimen.min_crop_size);
        return point;
    }

    /* JADX INFO: renamed from: h */
    public void mo7780h() {
        MagnifierViewController magnifierViewController = new MagnifierViewController(this.f16144a);
        this.f16146c = magnifierViewController;
        magnifierViewController.m6521b();
    }

    /* JADX INFO: renamed from: i */
    public void mo7759i() {
        ResizableAspectRatioTextController resizableAspectRatioTextController = new ResizableAspectRatioTextController(this.f16144a);
        this.f16260D2 = resizableAspectRatioTextController;
        resizableAspectRatioTextController.mo6213c(this);
        this.f16260D2.mo6215e();
    }

    /* JADX INFO: renamed from: j */
    public void mo7760j() {
        Log.m6501a("ResizableCropView", "initView()");
        Point selectionMinSize = getSelectionMinSize();
        this.f16274l2 = selectionMinSize.x;
        this.f16275m2 = selectionMinSize.y;
        setWillNotDraw(false);
        View viewInflate = LayoutInflater.from(this.f16144a).inflate(R.layout.resizable_crop_view, (ViewGroup) null, true);
        addView(viewInflate, -1, -1);
        this.f16269f = (ImageView) viewInflate.findViewById(R.id.resizable_area_left_top);
        this.f16281s = (ImageView) viewInflate.findViewById(R.id.resizable_area_right_top);
        this.f16262H = (ImageView) viewInflate.findViewById(R.id.resizable_area_left_bottom);
        this.f16263L = (ImageView) viewInflate.findViewById(R.id.resizable_area_right_bottom);
        Point pointMo7763r = mo7763r();
        this.f16282s2 = getHandlerInsidePositionOffset();
        this.f16279q2 = pointMo7763r.x;
        this.f16280r2 = pointMo7763r.y;
        FrameLayout frameLayout = (FrameLayout) viewInflate.findViewById(R.id.resizable_area_container);
        this.f16268e = frameLayout;
        frameLayout.setOnTouchListener(new ViewOnTouchListenerC0203o(14, this));
        viewInflate.setSystemUiVisibility(viewInflate.getSystemUiVisibility() | 8);
        mo7758g();
        Point screenSize = getScreenSize();
        this.f16276n2 = new Rect(0, 0, screenSize.x, screenSize.y);
        mo7780h();
        mo7759i();
    }

    /* JADX INFO: renamed from: k */
    public final float m7787k(float f11, float f12) {
        int i11 = this.f16276n2.bottom;
        if (f12 > i11) {
            f12 = i11;
        }
        float f13 = f12 - f11;
        int i12 = this.f16275m2;
        return f13 < ((float) i12) ? f11 + i12 : f12;
    }

    /* JADX INFO: renamed from: l */
    public final float m7788l(float f11, float f12) {
        int i11 = this.f16276n2.left;
        if (f11 < i11) {
            f11 = i11;
        }
        float f13 = f12 - f11;
        int i12 = this.f16274l2;
        return f13 < ((float) i12) ? f12 - i12 : f11;
    }

    /* JADX INFO: renamed from: m */
    public final float m7789m(float f11, float f12) {
        int i11 = this.f16276n2.right;
        if (f12 > i11) {
            f12 = i11;
        }
        float f13 = f12 - f11;
        int i12 = this.f16274l2;
        return f13 < ((float) i12) ? f11 + i12 : f12;
    }

    /* JADX INFO: renamed from: n */
    public final float m7790n(float f11, float f12) {
        int i11 = this.f16276n2.top;
        if (f11 < i11) {
            f11 = i11;
        }
        float f13 = f12 - f11;
        int i12 = this.f16275m2;
        return f13 < ((float) i12) ? f12 - i12 : f11;
    }

    /* JADX INFO: renamed from: o */
    public void mo7761o() {
        mo7764s();
    }

    @Override // android.view.View
    public final WindowInsets onApplyWindowInsets(WindowInsets windowInsets) {
        m7791t(windowInsets);
        return super.onApplyWindowInsets(windowInsets);
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        int i11 = configuration.uiMode & 48;
        if (i11 == 32 || i11 == 16) {
            removeView(this.f16287x2);
            mo7758g();
        }
        int iM6318i = DeviceUtils.m6318i(this.f16144a);
        if (this.f16285v2 != iM6318i) {
            mo7761o();
            this.f16285v2 = iM6318i;
        }
        super.onConfigurationChanged(configuration);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.f16267d != null) {
            mo7762q();
        }
        this.f16265Q = false;
    }

    @Override // android.view.View
    public void onVisibilityChanged(View view, int i11) {
        super.onVisibilityChanged(view, i11);
        int animatedDimEndValue = getAnimatedDimEndValue();
        if (i11 != 0) {
            this.f16273k2 = 0;
            return;
        }
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(16, animatedDimEndValue);
        valueAnimatorOfInt.setInterpolator(new AccelerateInterpolator());
        valueAnimatorOfInt.setDuration(120L);
        this.f16273k2 = 0;
        valueAnimatorOfInt.addUpdateListener(new C0332s(15, this));
        valueAnimatorOfInt.start();
    }

    /* JADX INFO: renamed from: p */
    public void mo7781p() {
    }

    /* JADX INFO: renamed from: q */
    public void mo7762q() {
        this.f16267d.sort();
        Rect rect = this.f16267d;
        int i11 = rect.left;
        Rect rect2 = this.f16276n2;
        int i12 = rect2.left;
        if (i11 <= i12) {
            rect.left = i12;
        }
        int i13 = rect.right;
        int i14 = rect2.right;
        if (i13 > i14) {
            rect.right = i14;
        }
        int i15 = rect.top;
        int i16 = rect2.top;
        if (i15 <= i16) {
            rect.top = i16;
        }
        int i17 = rect.bottom;
        int i18 = rect2.bottom;
        if (i17 > i18) {
            rect.bottom = i18;
        }
        int i19 = rect.left;
        int i21 = 0;
        boolean z9 = i19 <= 0;
        boolean z11 = rect.right >= rect2.right;
        this.f16269f.setX(i19 + this.f16282s2);
        this.f16269f.setY(this.f16267d.top + this.f16282s2);
        this.f16281s.setX((this.f16267d.right - this.f16279q2) - this.f16282s2);
        this.f16281s.setY(this.f16267d.top + this.f16282s2);
        this.f16262H.setX(this.f16267d.left + this.f16282s2);
        this.f16262H.setY((this.f16267d.bottom - this.f16280r2) - this.f16282s2);
        this.f16263L.setX((this.f16267d.right - this.f16279q2) - this.f16282s2);
        this.f16263L.setY((this.f16267d.bottom - this.f16280r2) - this.f16282s2);
        if (z9) {
            this.f16269f.setX(this.f16267d.left);
            this.f16269f.setY(this.f16267d.top);
            this.f16262H.setX(this.f16267d.left);
            this.f16262H.setY(this.f16267d.bottom - this.f16280r2);
        }
        if (z11) {
            this.f16281s.setX(this.f16267d.right - this.f16279q2);
            this.f16281s.setY(this.f16267d.top);
            this.f16263L.setX(this.f16267d.right - this.f16279q2);
            this.f16263L.setY(this.f16267d.bottom - this.f16280r2);
        }
        if (this.f16286w2 != null) {
            Resources resources = getResources();
            int width = this.f16286w2.getWidth();
            int i22 = width / 2;
            int iCenterX = this.f16267d.centerX() - i22;
            int iCenterX2 = this.f16267d.centerX() + i22;
            Rect rect3 = this.f16276n2;
            int i23 = rect3.left;
            if (iCenterX <= i23) {
                this.f16286w2.setX(i23);
            } else {
                int i24 = rect3.right;
                if (iCenterX2 >= i24) {
                    this.f16286w2.setX(i24 - width);
                } else {
                    this.f16286w2.setX(iCenterX);
                }
            }
            int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.crop_done_button_margin);
            int dimensionPixelSize2 = resources.getDimensionPixelSize(R.dimen.crop_done_button_height) + dimensionPixelSize;
            int i25 = this.f16276n2.bottom - dimensionPixelSize2;
            int dimensionPixelSize3 = resources.getDimensionPixelSize(R.dimen.crop_done_button_top_margin);
            int dimensionPixelSize4 = resources.getDimensionPixelSize(R.dimen.crop_done_button_height) + dimensionPixelSize;
            if (this.f16284u2 && this.f16285v2 == 0) {
                i21 = dimensionPixelSize3;
            }
            int i26 = dimensionPixelSize4 + i21;
            Rect rect4 = this.f16267d;
            int i27 = rect4.bottom;
            if (i27 <= i25) {
                this.f16286w2.setY(i27 + dimensionPixelSize);
                this.f16283t2 = 2;
            } else {
                int i28 = rect4.top;
                if (i28 >= i26) {
                    this.f16286w2.setY(i28 - dimensionPixelSize2);
                    this.f16283t2 = 1;
                } else if (this.f16283t2 == 1) {
                    this.f16286w2.setY(i26 - resources.getDimensionPixelSize(R.dimen.crop_done_button_height));
                } else {
                    this.f16286w2.setY(i27 - dimensionPixelSize2);
                }
            }
        }
        this.f16260D2.m6220j(this.f16267d, this.f16276n2);
    }

    /* JADX INFO: renamed from: r */
    public Point mo7763r() {
        this.f16269f.setImageResource(R.drawable.smart_select_crop_handler_01);
        this.f16281s.setImageResource(R.drawable.smart_select_crop_handler_02);
        this.f16262H.setImageResource(R.drawable.smart_select_crop_handler_03);
        this.f16263L.setImageResource(R.drawable.smart_select_crop_handler_04);
        Drawable drawable = getResources().getDrawable(R.drawable.smart_select_crop_handler_01, null);
        return new Point(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
    }

    /* JADX INFO: renamed from: s */
    public void mo7764s() {
        Log.m6501a("ResizableCropView", "setDefaultCropArea()");
        if (this.f16267d == null) {
            this.f16267d = new Rect(0, 0, 0, 0);
        }
        Context context = this.f16144a;
        Point pointM6342u = DeviceUtils.m6342u(context);
        int i11 = (int) (pointM6342u.x * 0.75f);
        int iM6316h = DeviceUtils.m6316h(context);
        if (iM6316h == 0 || iM6316h == 8) {
            i11 = (int) (pointM6342u.y * 0.75f);
        }
        int i12 = i11 / 2;
        int i13 = (pointM6342u.x / 2) - i12;
        int i14 = (pointM6342u.y / 2) - i12;
        this.f16267d.set(i13, i14, i13 + i11, i11 + i14);
        setGestureExclusionRects(this.f16267d);
    }

    public void setGestureExclusionRects(Rect rect) {
        if (rect != null) {
            int i11 = this.f16258B2 + 30;
            ViewHelper.m6763j(new Rect(rect.left - i11, rect.top - i11, rect.right + i11, rect.bottom + i11), this);
        }
    }

    public void setHeroRect(Rect rect) {
        this.f16267d = rect;
        setGestureExclusionRects(rect);
    }

    /* JADX INFO: renamed from: t */
    public final void m7791t(WindowInsets windowInsets) {
        Point screenSize = getScreenSize();
        Context context = this.f16144a;
        this.f16276n2 = SmartClipUtils.m7746a(screenSize, windowInsets, (!DeviceUtils.m6309d0(context) || (!NavigationBarUtils.m6738d(context) && NavigationBarUtils.m6737c(context)) || TaskBarUtils.m6753d(context)) ? 0 : TaskBarUtils.m6750a(context));
    }
}
