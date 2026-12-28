package com.samsung.android.app.smartcapture.smartselect.view;

import af.C0254l;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.provider.Settings;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.WindowManager;
import android.view.animation.LinearInterpolator;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import android.widget.TextView;
import android.widget.Toast;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.baseutil.analytics.SmartCaptureSamsungAnalyticsUtils;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import com.samsung.android.app.smartcapture.baseutil.feature.Rune;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import com.samsung.android.app.smartcapture.baseutil.reflections.AbstractBaseReflection;
import com.samsung.android.app.smartcapture.baseutil.reflections.ReflectionContainer;
import com.samsung.android.app.smartcapture.baseutil.reflections.ReflectionViewContainer;
import com.samsung.android.app.smartcapture.baseutil.reflections.ViewTreeObserverInternalInsetsInfoReflection;
import com.samsung.android.app.smartcapture.baseutil.reflections.ViewTreeObserverOnComputeInternalInsetsListenerReflection;
import com.samsung.android.app.smartcapture.baseutil.reflections.ViewTreeObserverReflection;
import com.samsung.android.app.smartcapture.baseutil.sep.SepWrapper;
import com.samsung.android.app.smartcapture.baseutil.setting.ScreenshotCaptureSound;
import com.samsung.android.app.smartcapture.baseutil.view.CaptureUtils;
import com.samsung.android.app.smartcapture.baseutil.view.NavigationBarUtils;
import com.samsung.android.app.smartcapture.baseutil.view.StatusBarUtils;
import com.samsung.android.app.smartcapture.baseutil.view.ViewHelper;
import com.samsung.android.app.smartcapture.smartselect.SmartClipMainService;
import com.samsung.android.app.smartcapture.smartselect.env.SmartSelectEnv;
import com.samsung.android.app.smartcapture.smartselect.gif.AbstractSmartSelectGifManager;
import com.samsung.android.app.smartcapture.smartselect.gif.BasicSmartSelectGifManager;
import com.samsung.android.app.smartcapture.smartselect.gif.LegacySmartSelectGifManager;
import com.samsung.android.app.smartcapture.smartselect.util.SmartClipUtils;
import com.samsung.android.app.smartcapture.smartselect.util.SmartSelectAnimator;
import com.samsung.android.app.smartcapture.smartselect.util.SmartSelectToastManager;
import com.samsung.android.app.smartcapture.smartselect.view.GifResizableCropView;
import com.samsung.android.app.smartcapture.smartselect.view.aspectratio.GifResizableAspectRatioTextController;
import com.samsung.android.sesl.token.SeslTokenTypography;
import com.samsung.android.sivs.p073ai.sdkcommon.language.LlmServiceConst;
import java.util.HashMap;
import java.util.Locale;
import mh.RunnableC7272e;
import p012ab.ViewOnTouchListenerC0203o;
import p323nk.C7555b;
import p323nk.RunnableC7554a;

/* JADX INFO: loaded from: classes.dex */
public class GifResizableCropView extends ResizableCropView implements View.OnClickListener, CropViewBackKeyListener, CropViewFileSizeUpdateListener {

    /* JADX INFO: renamed from: D3 */
    public static final /* synthetic */ int f16147D3 = 0;

    /* JADX INFO: renamed from: A3 */
    public int f16148A3;

    /* JADX INFO: renamed from: B3 */
    public String[] f16149B3;

    /* JADX INFO: renamed from: C3 */
    public AbstractSmartSelectGifManager f16150C3;

    /* JADX INFO: renamed from: G2 */
    public FrameLayout f16151G2;

    /* JADX INFO: renamed from: H2 */
    public ImageView f16152H2;

    /* JADX INFO: renamed from: I2 */
    public View f16153I2;

    /* JADX INFO: renamed from: J2 */
    public View f16154J2;

    /* JADX INFO: renamed from: K2 */
    public LinearLayout f16155K2;

    /* JADX INFO: renamed from: L2 */
    public LinearLayout f16156L2;

    /* JADX INFO: renamed from: M2 */
    public FrameLayout f16157M2;

    /* JADX INFO: renamed from: N2 */
    public LinearLayout f16158N2;

    /* JADX INFO: renamed from: O2 */
    public View f16159O2;

    /* JADX INFO: renamed from: P2 */
    public View f16160P2;

    /* JADX INFO: renamed from: Q2 */
    public View f16161Q2;

    /* JADX INFO: renamed from: R2 */
    public LinearLayout f16162R2;

    /* JADX INFO: renamed from: S2 */
    public TextView f16163S2;

    /* JADX INFO: renamed from: T2 */
    public TextView f16164T2;

    /* JADX INFO: renamed from: U2 */
    public TextView f16165U2;

    /* JADX INFO: renamed from: V2 */
    public TextView f16166V2;

    /* JADX INFO: renamed from: W2 */
    public TextView f16167W2;

    /* JADX INFO: renamed from: X2 */
    public ImageView f16168X2;

    /* JADX INFO: renamed from: Y2 */
    public Spinner f16169Y2;

    /* JADX INFO: renamed from: Z2 */
    public Paint f16170Z2;

    /* JADX INFO: renamed from: a3 */
    public Paint f16171a3;

    /* JADX INFO: renamed from: b3 */
    public final Rect f16172b3;

    /* JADX INFO: renamed from: c3 */
    public Rect f16173c3;

    /* JADX INFO: renamed from: d3 */
    public Rect f16174d3;

    /* JADX INFO: renamed from: e3 */
    public Rect f16175e3;

    /* JADX INFO: renamed from: f3 */
    public Rect f16176f3;

    /* JADX INFO: renamed from: g3 */
    public Rect f16177g3;

    /* JADX INFO: renamed from: h3 */
    public Rect f16178h3;

    /* JADX INFO: renamed from: i3 */
    public long f16179i3;

    /* JADX INFO: renamed from: j3 */
    public float f16180j3;

    /* JADX INFO: renamed from: k3 */
    public int f16181k3;

    /* JADX INFO: renamed from: l3 */
    public int f16182l3;

    /* JADX INFO: renamed from: m3 */
    public int f16183m3;

    /* JADX INFO: renamed from: n3 */
    public int f16184n3;

    /* JADX INFO: renamed from: o3 */
    public int f16185o3;

    /* JADX INFO: renamed from: p3 */
    public int f16186p3;

    /* JADX INFO: renamed from: q3 */
    public int f16187q3;

    /* JADX INFO: renamed from: r3 */
    public String f16188r3;

    /* JADX INFO: renamed from: s3 */
    public String f16189s3;

    /* JADX INFO: renamed from: t3 */
    public boolean f16190t3;

    /* JADX INFO: renamed from: u3 */
    public boolean f16191u3;

    /* JADX INFO: renamed from: v3 */
    public boolean f16192v3;

    /* JADX INFO: renamed from: w3 */
    public Locale f16193w3;

    /* JADX INFO: renamed from: x3 */
    public int f16194x3;

    /* JADX INFO: renamed from: y3 */
    public final CropViewSelectListener f16195y3;

    /* JADX INFO: renamed from: z3 */
    public long f16196z3;

    public GifResizableCropView(Context context, SmartSelectEnv smartSelectEnv, CropViewSelectListener cropViewSelectListener) {
        super(context, smartSelectEnv, cropViewSelectListener);
        this.f16172b3 = new Rect();
        this.f16179i3 = 0L;
        this.f16190t3 = false;
        this.f16191u3 = false;
        this.f16196z3 = 0L;
        ViewTreeObserverOnComputeInternalInsetsListenerReflection viewTreeObserverOnComputeInternalInsetsListenerReflection = new ViewTreeObserverOnComputeInternalInsetsListenerReflection() { // from class: com.samsung.android.app.smartcapture.smartselect.view.GifResizableCropView.4
            @Override // com.samsung.android.app.smartcapture.baseutil.reflections.ViewTreeObserverOnComputeInternalInsetsListenerReflection
            /* JADX INFO: renamed from: a */
            public final void mo6601a(Object obj) {
                GifResizableCropView gifResizableCropView = GifResizableCropView.this;
                if (gifResizableCropView.f16173c3 == null) {
                    return;
                }
                ViewTreeObserverInternalInsetsInfoReflection viewTreeObserverInternalInsetsInfoReflectionM6591a = ReflectionContainer.m6591a();
                viewTreeObserverInternalInsetsInfoReflectionM6591a.m6597h(obj);
                viewTreeObserverInternalInsetsInfoReflectionM6591a.m6600k(obj);
                Region regionM6598i = viewTreeObserverInternalInsetsInfoReflectionM6591a.m6598i(obj);
                Rect rect = new Rect();
                SmartClipMainService smartClipMainService = (SmartClipMainService) gifResizableCropView.getSmartSelectEnv();
                if (smartClipMainService.f15725m2 != SmartClipUtils.SmartSelectLaunchMode.MODE_EDGE) {
                    SelectableModeController selectableModeController = smartClipMainService.f15713Z;
                    selectableModeController.getClass();
                    Rect rect2 = new Rect();
                    selectableModeController.f16324Q.getGlobalVisibleRect(rect2);
                    if (selectableModeController.f16338k2 && selectableModeController.f16330b.f15716c == SmartClipUtils.SelectMode.AGIF_MODE) {
                        rect2.left = (rect2.right - (selectableModeController.f16335h2 / 5)) - selectableModeController.f16336i2;
                    }
                    rect = rect2;
                }
                if (regionM6598i != null) {
                    if (smartClipMainService.f15716c != SmartClipUtils.SelectMode.AGIF_MODE) {
                        regionM6598i.union(DeviceUtils.m6348x(gifResizableCropView.f16144a));
                    } else if (gifResizableCropView.f16190t3 || gifResizableCropView.f16191u3) {
                        regionM6598i.set(gifResizableCropView.f16276n2);
                    } else {
                        regionM6598i.union(gifResizableCropView.f16173c3);
                        regionM6598i.union(gifResizableCropView.f16174d3);
                        regionM6598i.union(gifResizableCropView.f16175e3);
                        regionM6598i.union(gifResizableCropView.f16176f3);
                        regionM6598i.union(gifResizableCropView.f16177g3);
                        regionM6598i.union(gifResizableCropView.f16178h3);
                        regionM6598i.union(rect);
                    }
                }
                viewTreeObserverInternalInsetsInfoReflectionM6591a.m6599j(obj, viewTreeObserverInternalInsetsInfoReflectionM6591a.f13344e);
            }
        };
        Log.m6501a("GifResizableCropView", "GifResizableCropView()");
        this.f16195y3 = cropViewSelectListener;
        Object obj = viewTreeObserverOnComputeInternalInsetsListenerReflection.f13334c;
        Window windowM7619l = ((SmartClipMainService) getSmartSelectEnv()).m7619l();
        WindowManager.LayoutParams attributes = windowM7619l.getAttributes();
        try {
            ViewTreeObserverReflection viewTreeObserverReflectionM6594a = ReflectionViewContainer.m6594a();
            ViewTreeObserver viewTreeObserver = windowM7619l.getDecorView().getViewTreeObserver();
            HashMap map = viewTreeObserverReflectionM6594a.f13331d;
            Class clsM6565c = (Class) map.get("android.view.ViewTreeObserver$OnComputeInternalInsetsListener");
            if (clsM6565c == null && (clsM6565c = AbstractBaseReflection.m6565c("android.view.ViewTreeObserver$OnComputeInternalInsetsListener")) != null) {
                map.put("android.view.ViewTreeObserver$OnComputeInternalInsetsListener", clsM6565c);
            }
            viewTreeObserverReflectionM6594a.m6570f(viewTreeObserver, "removeOnComputeInternalInsetsListener", new Class[]{clsM6565c}, viewTreeObserverReflectionM6594a.f13345e);
        } catch (Exception e2) {
            Log.m6502b("GifResizableCropView", e2.toString());
        }
        ReflectionViewContainer.m6594a().m6602h(windowM7619l.getDecorView().getViewTreeObserver(), obj);
        windowM7619l.setAttributes(attributes);
        SmartCaptureSamsungAnalyticsUtils.m6200f("306");
        this.f16192v3 = DeviceUtils.m6321j0(this.f16144a);
        Configuration configuration = context.getResources().getConfiguration();
        this.f16193w3 = configuration.getLocales().get(0);
        this.f16194x3 = configuration.densityDpi;
        this.f16148A3 = getResources().getInteger(R.integer.gif_initial_crop_rect_radius);
    }

    private void setMoveHandlePosition(int i11) {
        float dimension = getResources().getDimension(R.dimen.gif_move_handler_view_margin_top);
        float f11 = i11 / 2.0f;
        this.f16151G2.setX(this.f16267d.centerX() - f11);
        this.f16151G2.setY((this.f16267d.top - f11) + dimension);
    }

    private void setMoveHandlerTouchListener(View view) {
        view.setOnTouchListener(new ViewOnTouchListenerC0203o(13, this));
    }

    private void setMovingHandlerEffect(boolean z9) {
        if (z9) {
            this.f16152H2.setBackgroundResource(R.drawable.gif_record_handler_blue);
        } else {
            this.f16152H2.setBackgroundResource(R.drawable.gif_record_handler_dark);
        }
    }

    private void setSpinnerListener(final Spinner spinner) {
        ArrayAdapter<CharSequence> arrayAdapter = new ArrayAdapter<CharSequence>(this.f16144a, this.f16149B3) { // from class: com.samsung.android.app.smartcapture.smartselect.view.GifResizableCropView.1
            @Override // android.widget.ArrayAdapter, android.widget.BaseAdapter, android.widget.SpinnerAdapter
            public final View getDropDownView(int i11, View view, ViewGroup viewGroup) {
                View dropDownView = super.getDropDownView(i11, view, viewGroup);
                GifResizableCropView gifResizableCropView = GifResizableCropView.this;
                spinner.setDropDownVerticalOffset((-dropDownView.getMeasuredHeight()) * gifResizableCropView.f16149B3.length);
                if (dropDownView instanceof TextView) {
                    TextView textView = (TextView) dropDownView;
                    if (i11 == gifResizableCropView.f16187q3) {
                        textView.setTypeface(Typeface.create(textView.getTypeface(), SeslTokenTypography.FontWeight.basic_token_sys_font_weight_600_semibold, false));
                        return dropDownView;
                    }
                    textView.setTypeface(Typeface.create(textView.getTypeface(), SeslTokenTypography.FontWeight.basic_token_sys_font_weight_400_regular, false));
                }
                return dropDownView;
            }
        };
        arrayAdapter.setDropDownViewResource(R.layout.gif_spinner_dropdown_item);
        spinner.setSoundEffectsEnabled(false);
        spinner.setAdapter((SpinnerAdapter) arrayAdapter);
        spinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() { // from class: com.samsung.android.app.smartcapture.smartselect.view.GifResizableCropView.2
            @Override // android.widget.AdapterView.OnItemSelectedListener
            public final void onItemSelected(AdapterView adapterView, View view, int i11, long j11) {
                GifResizableCropView gifResizableCropView = GifResizableCropView.this;
                gifResizableCropView.f16187q3 = i11;
                if (view instanceof TextView) {
                    TextView textView = (TextView) gifResizableCropView.findViewById(R.id.quality_select_text);
                    if (((TextView) view).getText().equals(gifResizableCropView.f16144a.getString(R.string.high_quality))) {
                        textView.setText(R.string.high_quality);
                        gifResizableCropView.f16150C3.getClass();
                        gifResizableCropView.f16183m3 = 3;
                    } else {
                        textView.setText(R.string.normal_quality);
                        gifResizableCropView.f16150C3.getClass();
                        gifResizableCropView.f16183m3 = 5;
                    }
                }
            }

            @Override // android.widget.AdapterView.OnItemSelectedListener
            public final void onNothingSelected(AdapterView adapterView) {
            }
        });
    }

    private void setStopTextSize(Context context) {
        float f11 = Settings.System.getFloat(context.getContentResolver(), "font_scale", 1.0f);
        float dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.gif_toolbar_record_text_size);
        float f12 = (dimensionPixelSize / f11) * 1.5f;
        if (f11 > 1.5f) {
            this.f16166V2.setTextSize(0, f12);
        } else {
            this.f16166V2.setTextSize(0, dimensionPixelSize);
        }
    }

    private void setVisibilityAreaControl(int i11) {
        this.f16153I2.setVisibility(i11);
        this.f16151G2.setVisibility(i11);
        this.f16161Q2.setVisibility(i11);
        this.f16268e.setVisibility(i11);
    }

    /* JADX INFO: renamed from: u */
    public static void m7755u(GifResizableCropView gifResizableCropView, MotionEvent motionEvent) {
        int i11;
        int rawX = (int) motionEvent.getRawX();
        int rawY = (int) motionEvent.getRawY();
        int action = motionEvent.getAction();
        if (action == 0) {
            gifResizableCropView.f16153I2.setVisibility(4);
            gifResizableCropView.f16181k3 = rawX;
            gifResizableCropView.f16182l3 = rawY;
            gifResizableCropView.setMovingHandlerEffect(true);
            return;
        }
        int i12 = 0;
        if (action != 1) {
            if (action == 2) {
                Rect rect = gifResizableCropView.f16276n2;
                int i13 = rect.bottom - gifResizableCropView.f16185o3;
                if (i13 < rawY) {
                    i11 = gifResizableCropView.f16181k3 - rawX;
                    gifResizableCropView.f16181k3 = rawX;
                    gifResizableCropView.f16182l3 = i13;
                } else {
                    int i14 = gifResizableCropView.f16181k3 - rawX;
                    i12 = gifResizableCropView.f16182l3 - rawY;
                    gifResizableCropView.f16181k3 = rawX;
                    gifResizableCropView.f16182l3 = rawY;
                    i11 = i14;
                }
                Rect rect2 = gifResizableCropView.f16267d;
                int iWidth = rect2.left - i11;
                int i15 = rect.left;
                if (iWidth <= i15) {
                    iWidth = i15;
                } else {
                    int i16 = rect2.right - i11;
                    int i17 = rect.right;
                    if (i16 >= i17) {
                        iWidth = i17 - rect2.width();
                    }
                }
                Rect rect3 = gifResizableCropView.f16267d;
                int iHeight = rect3.top - i12;
                Rect rect4 = gifResizableCropView.f16276n2;
                int i18 = rect4.top;
                if (iHeight <= i18) {
                    iHeight = i18;
                } else {
                    int i19 = rect3.bottom - i12;
                    int i21 = rect4.bottom;
                    if (i19 >= i21) {
                        iHeight = i21 - rect3.height();
                    }
                }
                Rect rect5 = gifResizableCropView.f16267d;
                rect5.set(iWidth, iHeight, rect5.width() + iWidth, gifResizableCropView.f16267d.height() + iHeight);
                gifResizableCropView.mo7762q();
                Handler handler = gifResizableCropView.f16289z2;
                RunnableC7272e runnableC7272e = gifResizableCropView.f16257A2;
                handler.removeCallbacks(runnableC7272e);
                handler.post(runnableC7272e);
                return;
            }
            if (action != 3) {
                return;
            }
        }
        gifResizableCropView.setMovingHandlerEffect(false);
        gifResizableCropView.setGestureExclusionRects(gifResizableCropView.f16267d);
        gifResizableCropView.f16153I2.setVisibility(0);
    }

    @Override // com.samsung.android.app.smartcapture.smartselect.view.ResizableCropView
    /* JADX INFO: renamed from: c */
    public final void mo7756c(Canvas canvas) {
        Rect rect = this.f16267d;
        RectF rectF = new RectF(rect.left, rect.top, rect.right, rect.bottom);
        Path path = new Path();
        path.reset();
        int i11 = this.f16148A3;
        path.addRoundRect(rectF, new float[]{i11, i11, i11, i11, i11, i11, i11, i11}, Path.Direction.CW);
        canvas.save();
        canvas.clipOutPath(path);
        canvas.drawColor(this.f16273k2);
        canvas.clipRect(new Rect(0, 0, canvas.getWidth(), canvas.getHeight()));
        canvas.restore();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() == 4 && keyEvent.getAction() == 1) {
            Log.m6501a("GifResizableCropView", "dispatchKeyEvent() : 4");
            this.f16195y3.mo7638c();
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // com.samsung.android.app.smartcapture.smartselect.view.ResizableCropView
    /* JADX INFO: renamed from: f */
    public final void mo7757f(Context context) {
        ScreenshotCaptureSound screenshotCaptureSound = new ScreenshotCaptureSound(context);
        this.f16264M = screenshotCaptureSound;
        screenshotCaptureSound.m6689a(1);
        this.f16264M.m6689a(2);
    }

    @Override // com.samsung.android.app.smartcapture.smartselect.view.ResizableCropView
    /* JADX INFO: renamed from: g */
    public final void mo7758g() {
    }

    @Override // com.samsung.android.app.smartcapture.smartselect.view.ResizableCropView
    public int getAnimatedDimEndValue() {
        return 85;
    }

    @Override // com.samsung.android.app.smartcapture.smartselect.view.ResizableCropView
    public int getHandlerInsidePositionOffset() {
        return getResources().getDimensionPixelSize(R.dimen.smart_select_crop_handle_offset);
    }

    @Override // com.samsung.android.app.smartcapture.smartselect.view.ResizableCropView
    public Point getSelectionMinSize() {
        Point point = new Point();
        point.x = getResources().getDimensionPixelSize(R.dimen.gif_min_crop_size_width);
        point.y = getResources().getDimensionPixelSize(R.dimen.gif_min_crop_size_height);
        return point;
    }

    @Override // com.samsung.android.app.smartcapture.smartselect.view.ResizableCropView
    /* JADX INFO: renamed from: i */
    public final void mo7759i() {
        GifResizableAspectRatioTextController gifResizableAspectRatioTextController = new GifResizableAspectRatioTextController(this.f16144a);
        this.f16260D2 = gifResizableAspectRatioTextController;
        gifResizableAspectRatioTextController.mo6213c(this);
        this.f16260D2.mo6215e();
    }

    @Override // com.samsung.android.app.smartcapture.smartselect.view.ResizableCropView
    /* JADX INFO: renamed from: j */
    public final void mo7760j() {
        super.mo7760j();
        Log.m6501a("GifResizableCropView", "initView()");
        Resources resources = getResources();
        boolean z9 = Rune.f13096x0;
        Context context = this.f16144a;
        if (z9) {
            this.f16150C3 = new BasicSmartSelectGifManager(context);
        } else {
            this.f16150C3 = new LegacySmartSelectGifManager(context);
        }
        this.f16184n3 = this.f16150C3.getF15834a();
        this.f16189s3 = resources.getString(R.string.mega_byte);
        this.f16188r3 = resources.getString(R.string.secs);
        Log.m6501a("GifResizableCropView", "createDashedLine()");
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.dashed_line_thickness);
        this.f16186p3 = dimensionPixelSize;
        Paint paint = new Paint();
        this.f16170Z2 = paint;
        paint.setAntiAlias(true);
        this.f16170Z2.setColor(-1);
        Paint paint2 = this.f16170Z2;
        Paint.Style style = Paint.Style.STROKE;
        paint2.setStyle(style);
        float f11 = dimensionPixelSize;
        this.f16170Z2.setStrokeWidth(f11);
        Paint paint3 = new Paint();
        this.f16171a3 = paint3;
        paint3.setAntiAlias(true);
        this.f16171a3.setColor(getResources().getColor(R.color.gif_crop_view_boundary_stroke_color, null));
        this.f16171a3.setStyle(style);
        this.f16171a3.setStrokeWidth(f11);
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.gif_resizable_crop_view, (ViewGroup) null, false);
        addView(viewInflate, -1, -1);
        addView(this.f16146c.f13216a, -1, -1);
        this.f16146c.mo6524e();
        this.f16151G2 = (FrameLayout) viewInflate.findViewById(R.id.gif_move_handle_container);
        this.f16153I2 = viewInflate.findViewById(R.id.gif_toolbar_container_view);
        this.f16154J2 = viewInflate.findViewById(R.id.gif_toolbar_record_container_view);
        LinearLayout linearLayout = (LinearLayout) viewInflate.findViewById(R.id.record_button_container);
        this.f16155K2 = linearLayout;
        linearLayout.setOnClickListener(this);
        ViewHelper.m6754a(this.f16155K2);
        LinearLayout linearLayout2 = (LinearLayout) viewInflate.findViewById(R.id.quality_select_container);
        this.f16156L2 = linearLayout2;
        linearLayout2.setOnClickListener(this);
        this.f16169Y2 = (Spinner) this.f16156L2.findViewById(R.id.quality_select_spinner);
        this.f16149B3 = context.getResources().getStringArray(R.array.gif_quality_spinner_list_array);
        setSpinnerListener(this.f16169Y2);
        int i11 = this.f16183m3;
        this.f16150C3.getClass();
        if (i11 == 5) {
            this.f16169Y2.setSelection(1);
        }
        View viewFindViewById = viewInflate.findViewById(R.id.record_area_close_button);
        this.f16161Q2 = viewFindViewById;
        viewFindViewById.setOnClickListener(this);
        ViewHelper.m6754a(this.f16161Q2);
        this.f16157M2 = (FrameLayout) viewInflate.findViewById(R.id.stop_button_container);
        LinearLayout linearLayout3 = (LinearLayout) viewInflate.findViewById(R.id.stop_button);
        this.f16158N2 = linearLayout3;
        linearLayout3.setOnClickListener(this);
        ViewHelper.m6754a(this.f16158N2);
        this.f16160P2 = viewInflate.findViewById(R.id.stop_button_background);
        View viewFindViewById2 = viewInflate.findViewById(R.id.stop_area_toolbar_close_btn);
        this.f16159O2 = viewFindViewById2;
        viewFindViewById2.setOnClickListener(this);
        ViewHelper.m6754a(this.f16159O2);
        this.f16167W2 = (TextView) viewInflate.findViewById(R.id.quality_select_text);
        TextView textView = (TextView) viewInflate.findViewById(R.id.record_text);
        this.f16165U2 = textView;
        textView.semSetHoverPopupType(0);
        this.f16166V2 = (TextView) viewInflate.findViewById(R.id.stop_text);
        this.f16162R2 = (LinearLayout) viewInflate.findViewById(R.id.file_size_container);
        TextView textView2 = (TextView) viewInflate.findViewById(R.id.current_file_size_text);
        this.f16163S2 = textView2;
        SepWrapper.TextView.m6670b(textView2);
        TextView textView3 = (TextView) viewInflate.findViewById(R.id.current_file_time_text);
        this.f16164T2 = textView3;
        SepWrapper.TextView.m6670b(textView3);
        Resources resources2 = context.getResources();
        int dimensionPixelSize2 = resources2.getDimensionPixelSize(R.dimen.gif_toolbar_background_radius);
        int color = resources2.getColor(R.color.smart_select_gif_toolbar_background, null);
        float f12 = dimensionPixelSize2;
        ViewHelper.m6760g(this.f16154J2, f12, color);
        ViewHelper.m6760g(this.f16160P2, f12, color);
        ViewHelper.m6760g(this.f16161Q2, f12, color);
        ViewHelper.m6760g(this.f16159O2, f12, color);
        float dimensionPixelSize3 = resources2.getDimensionPixelSize(R.dimen.gif_toolbar_record_time_text_size);
        float dimensionPixelSize4 = resources2.getDimensionPixelSize(R.dimen.gif_toolbar_record_time_text_size);
        float f13 = Settings.System.getFloat(context.getContentResolver(), "font_scale", 1.0f);
        if (f13 > 1.3f) {
            dimensionPixelSize3 = (dimensionPixelSize3 / f13) * 1.3f;
            dimensionPixelSize4 = (dimensionPixelSize4 / f13) * 1.3f;
        }
        this.f16164T2.setTextSize(0, dimensionPixelSize3);
        this.f16163S2.setTextSize(0, dimensionPixelSize4);
        float f14 = Settings.System.getFloat(context.getContentResolver(), "font_scale", 1.0f);
        float dimensionPixelSize5 = context.getResources().getDimensionPixelSize(R.dimen.gif_toolbar_record_text_size);
        float f15 = (dimensionPixelSize5 / f14) * 1.5f;
        if (f14 > 1.5f) {
            this.f16165U2.setTextSize(0, f15);
            this.f16167W2.setTextSize(0, f15);
        } else {
            this.f16165U2.setTextSize(0, dimensionPixelSize5);
            this.f16167W2.setTextSize(0, dimensionPixelSize5);
        }
        this.f16168X2 = (ImageView) viewInflate.findViewById(R.id.gif_record_image);
        this.f16185o3 = getResources().getDimensionPixelSize(R.dimen.gif_min_crop_size_height);
        this.f16152H2 = (ImageView) viewInflate.findViewById(R.id.record_area_moving_button);
        setMoveHandlerTouchListener(this.f16151G2);
        if (Rune.f13081q) {
            this.f16169Y2.setSelection(1);
        }
        SepWrapper.TextView.m6669a((TextView) this.f16155K2.findViewById(R.id.record_text), context.getColor(R.color.highlight_button_text_color));
        SepWrapper.TextView.m6669a((TextView) this.f16156L2.findViewById(R.id.quality_select_text), context.getColor(R.color.highlight_button_text_color));
        SepWrapper.TextView.m6669a((TextView) this.f16158N2.findViewById(R.id.stop_text), context.getColor(R.color.highlight_button_text_color));
        viewInflate.setSystemUiVisibility(viewInflate.getSystemUiVisibility() | 8);
        this.f16153I2.setVisibility(4);
        context.sendBroadcast(new Intent("com.samsung.android.app.smartcapture.GIF_VIEW_READY"));
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(200);
        valueAnimatorOfFloat.setInterpolator(new LinearInterpolator());
        valueAnimatorOfFloat.addUpdateListener(new C7555b(this, 0));
        valueAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.samsung.android.app.smartcapture.smartselect.view.GifResizableCropView.5
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                int i12 = GifResizableCropView.f16147D3;
                final GifResizableCropView gifResizableCropView = GifResizableCropView.this;
                ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, gifResizableCropView.getAnimatedDimEndValue());
                valueAnimatorOfInt.setDuration(200);
                gifResizableCropView.f16273k2 = 0;
                final int color2 = gifResizableCropView.f16144a.getColor(R.color.smart_select_gif_dim_background);
                valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: nk.d
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        int i13 = GifResizableCropView.f16147D3;
                        GifResizableCropView gifResizableCropView2 = gifResizableCropView;
                        gifResizableCropView2.getClass();
                        gifResizableCropView2.f16273k2 = color2 | (((Integer) valueAnimator.getAnimatedValue()).intValue() << 24);
                        gifResizableCropView2.invalidate();
                    }
                });
                valueAnimatorOfInt.start();
                ValueAnimator valueAnimatorOfInt2 = ValueAnimator.ofInt(gifResizableCropView.f16148A3, 0);
                valueAnimatorOfInt2.setDuration(SeslTokenTypography.FontWeight.basic_token_sys_font_weight_400_regular);
                valueAnimatorOfInt2.addUpdateListener(new C7555b(gifResizableCropView, 1));
                valueAnimatorOfInt2.start();
                SmartSelectAnimator.m7751d(gifResizableCropView.f16269f);
                SmartSelectAnimator.m7751d(gifResizableCropView.f16281s);
                SmartSelectAnimator.m7751d(gifResizableCropView.f16262H);
                SmartSelectAnimator.m7751d(gifResizableCropView.f16263L);
                new Handler().postDelayed(new RunnableC7554a(gifResizableCropView, 1), 100);
            }
        });
        valueAnimatorOfFloat.start();
    }

    @Override // com.samsung.android.app.smartcapture.smartselect.view.ResizableCropView
    /* JADX INFO: renamed from: o */
    public final void mo7761o() {
        if (this.f16190t3) {
            this.f16195y3.mo7637b();
            this.f16190t3 = false;
            ((SmartClipMainService) getSmartSelectEnv()).f15727o2 = true;
        } else {
            mo7764s();
            if (this.f16267d != null) {
                removeAllViews();
                mo7760j();
                mo7762q();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        setWindowNotFocusableFlag(true);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        boolean z9;
        String str;
        String str2;
        int id2 = view.getId();
        CropViewSelectListener cropViewSelectListener = this.f16195y3;
        Context context = this.f16144a;
        if (id2 == R.id.record_button_container) {
            Rect rect = this.f16267d;
            if (context == null) {
                Log.m6502b("CaptureUtils", "isPossibleScreenCapture() : context is NULL!!!");
            } else if (CaptureUtils.m6719d(context, rect) != null) {
                Log.m6504d("GifResizableCropView", "inPossibleScreenCapture : bitmap is not null, return true");
                this.f16190t3 = true;
                setWindowNotFocusableFlag(false);
                Log.m6501a("GifResizableCropView", "onClick record_button_container");
                this.f16260D2.mo6218h();
                setStopTextSize(context);
                Resources resources = getResources();
                final boolean zM6311e0 = DeviceUtils.m6311e0(context);
                final Point pointM6332p = DeviceUtils.m6332p(context, null);
                final FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f16160P2.getLayoutParams();
                float width = this.f16154J2.getWidth();
                int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.gif_toolbar_container_start_margin);
                this.f16158N2.measure(0, 0);
                float measuredWidth = (dimensionPixelSize * 2) + this.f16158N2.getMeasuredWidth();
                final int dimensionPixelSize2 = resources.getDimensionPixelSize(R.dimen.gif_toolbar_stop_container_close_button_margin);
                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(width, measuredWidth);
                valueAnimatorOfFloat.setDuration(LlmServiceConst.Error.Code.DEVICE_EXCEED_RATE_LIMIT);
                this.f16159O2.setVisibility(0);
                this.f16159O2.setY(this.f16153I2.getY());
                this.f16159O2.setX(this.f16161Q2.getX());
                final int width2 = this.f16159O2.getWidth() + dimensionPixelSize2;
                final int dimensionPixelSize3 = resources.getDimensionPixelSize(R.dimen.gif_area_close_button_margin_size);
                valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: nk.c
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        int i11 = GifResizableCropView.f16147D3;
                        GifResizableCropView gifResizableCropView = this.f31644a;
                        gifResizableCropView.getClass();
                        Object animatedValue = valueAnimator.getAnimatedValue();
                        float fFloatValue = animatedValue instanceof Float ? ((Float) animatedValue).floatValue() : 0.0f;
                        int iCenterX = gifResizableCropView.f16267d.centerX();
                        int i12 = width2;
                        int i13 = iCenterX - (i12 / 2);
                        int i14 = (int) fFloatValue;
                        FrameLayout.LayoutParams layoutParams2 = layoutParams;
                        layoutParams2.width = i14;
                        int i15 = i14 / 2;
                        int i16 = i13 - i15;
                        int i17 = i13 + i15;
                        boolean z11 = zM6311e0;
                        int i18 = dimensionPixelSize3;
                        if (z11) {
                            Rect rect2 = gifResizableCropView.f16276n2;
                            int i19 = rect2.left;
                            int i21 = i19 + i18;
                            Point point = pointM6332p;
                            if (i16 <= i21) {
                                layoutParams2.setMarginStart((((point.x - i19) - i14) - i12) - i18);
                                i16 = i18;
                            } else {
                                int i22 = i17 + i12 + i18;
                                int i23 = rect2.right;
                                if (i22 >= i23) {
                                    int i24 = point.x;
                                    int i25 = (i24 - i23) + i18;
                                    i16 = i24 - ((i14 + i25) + i12);
                                    layoutParams2.setMarginStart(i25);
                                } else {
                                    layoutParams2.setMarginStart((point.x - i17) - i12);
                                }
                            }
                            gifResizableCropView.f16159O2.setX(i16);
                        } else {
                            Rect rect3 = gifResizableCropView.f16276n2;
                            int i26 = rect3.left + i18;
                            if (i16 <= i26) {
                                i16 = i26;
                            } else {
                                int i27 = i17 + i12 + i18;
                                int i28 = rect3.right;
                                if (i27 >= i28) {
                                    i16 = ((i28 - i14) - i12) - i18;
                                }
                            }
                            layoutParams2.setMarginStart(i16);
                            gifResizableCropView.f16159O2.setX(i16 + i14 + dimensionPixelSize2);
                        }
                        gifResizableCropView.f16160P2.setLayoutParams(layoutParams2);
                    }
                });
                valueAnimatorOfFloat.addListener(new Animator.AnimatorListener() { // from class: com.samsung.android.app.smartcapture.smartselect.view.GifResizableCropView.3
                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationCancel(Animator animator) {
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animator) {
                        GifResizableCropView.this.f16158N2.setEnabled(true);
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationRepeat(Animator animator) {
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator animator) {
                        GifResizableCropView.this.f16158N2.setEnabled(false);
                    }
                });
                Resources resources2 = getResources();
                int dimensionPixelSize4 = resources2.getDimensionPixelSize(R.dimen.gif_area_close_button_margin_size);
                int dimensionPixelSize5 = resources2.getDimensionPixelSize(R.dimen.gif_toolbar_container_start_margin);
                int dimensionPixelSize6 = resources2.getDimensionPixelSize(R.dimen.gif_toolbar_stop_container_close_button_margin);
                int measuredWidth2 = this.f16158N2.getMeasuredWidth();
                int width3 = this.f16159O2.getWidth() + dimensionPixelSize6;
                boolean zM6311e1 = DeviceUtils.m6311e0(context);
                int iCenterX = this.f16267d.centerX() - (width3 / 2);
                int i11 = measuredWidth2 / 2;
                int i12 = iCenterX - i11;
                int i13 = iCenterX + i11;
                if (zM6311e1) {
                    Rect rect2 = this.f16276n2;
                    int i14 = rect2.left;
                    if (i12 <= i14 + dimensionPixelSize4 + dimensionPixelSize5) {
                        this.f16158N2.setX(i14 + dimensionPixelSize5);
                    } else {
                        int i15 = rect2.right - dimensionPixelSize4;
                        if (i13 >= i15 - dimensionPixelSize6) {
                            this.f16158N2.setX(i15);
                        } else {
                            m7766w(dimensionPixelSize5, pointM6332p);
                        }
                    }
                } else {
                    Rect rect3 = this.f16276n2;
                    int i16 = rect3.left;
                    if (i12 <= i16 + dimensionPixelSize4 + dimensionPixelSize5) {
                        this.f16158N2.setX(i16 + dimensionPixelSize5 + dimensionPixelSize4);
                    } else {
                        int i17 = rect3.right;
                        if (i13 >= ((i17 - width3) - dimensionPixelSize4) - dimensionPixelSize6) {
                            this.f16158N2.setX((((i17 - measuredWidth2) - width3) - dimensionPixelSize4) - dimensionPixelSize6);
                        } else {
                            m7766w(i12, pointM6332p);
                        }
                    }
                }
                this.f16157M2.measure(0, 0);
                this.f16160P2.getLayoutParams().height = this.f16157M2.getMeasuredHeight();
                this.f16157M2.setY(this.f16153I2.getY());
                this.f16157M2.setVisibility(0);
                valueAnimatorOfFloat.start();
                setVisibilityAreaControl(8);
                Rect rect4 = this.f16267d;
                cropViewSelectListener.mo7636a(rect4, CropView.m7754a(rect4), this.f16183m3);
                ScreenshotCaptureSound screenshotCaptureSound = this.f16264M;
                screenshotCaptureSound.getClass();
                screenshotCaptureSound.m6692d(1, DeviceUtils.m6288M());
                this.f16196z3 = System.currentTimeMillis();
                this.f16155K2.post(new RunnableC7554a(this, 0));
                SmartCaptureSamsungAnalyticsUtils.m6195a("306", "3062");
                SmartCaptureSamsungAnalyticsUtils.m6196b("306", "3065", DeviceUtils.m6277B(context).getPackageName());
                int i18 = this.f16183m3;
                this.f16150C3.getClass();
                if (i18 == 3) {
                    SmartCaptureSamsungAnalyticsUtils.m6196b("306", "3063", "High Quality");
                    return;
                } else {
                    SmartCaptureSamsungAnalyticsUtils.m6196b("306", "3063", "Standard Quality");
                    return;
                }
            }
            Toast.makeText(new ContextThemeWrapper(context, android.R.style.Theme.DeviceDefault.Light), getResources().getString(R.string.unable_to_capture_screen), 0).show();
            ((SmartClipMainService) getSmartSelectEnv()).m7628u();
            return;
        }
        if (id2 == R.id.quality_select_container || id2 == R.id.quality_select_text) {
            this.f16169Y2.setTranslationX(0.0f);
            int[] iArr = new int[2];
            this.f16169Y2.getLocationOnScreen(iArr);
            int iMax = 0;
            for (int i19 = 0; i19 < this.f16149B3.length; i19++) {
                View dropDownView = this.f16169Y2.getAdapter().getDropDownView(i19, null, this.f16156L2);
                dropDownView.measure(0, 0);
                iMax = Math.max(iMax, dropDownView.getMeasuredWidth());
            }
            Resources resources3 = getResources();
            int i21 = resources3.getDisplayMetrics().widthPixels;
            int dimensionPixelSize7 = resources3.getDimensionPixelSize(R.dimen.gif_quality_dropdown_screen_end_margin);
            int width4 = DeviceUtils.m6311e0(context) ? (this.f16169Y2.getWidth() + iArr[0]) - iMax : iArr[0];
            this.f16169Y2.setTranslationX(Math.max(dimensionPixelSize7, Math.min(width4, (i21 - dimensionPixelSize7) - iMax)) - width4);
            this.f16169Y2.performClick();
            return;
        }
        if (id2 != R.id.stop_button) {
            if (id2 == R.id.record_area_close_button || id2 == R.id.stop_area_toolbar_close_btn) {
                Log.m6501a("GifResizableCropView", "recorder close button clicked");
                if (this.f16190t3) {
                    Log.m6501a("GifResizableCropView", "cancel recording");
                    z9 = false;
                    this.f16190t3 = false;
                    this.f16191u3 = true;
                    cropViewSelectListener.mo7638c();
                } else {
                    z9 = false;
                }
                SmartCaptureSamsungAnalyticsUtils.m6195a("306", "3061");
                setWindowNotFocusableFlag(z9);
                SmartClipMainService smartClipMainService = (SmartClipMainService) getSmartSelectEnv();
                SmartSelectToastManager smartSelectToastManager = smartClipMainService.f15736w2;
                if (smartSelectToastManager != null) {
                    smartSelectToastManager.m7752a();
                }
                if (smartClipMainService.m7625r()) {
                    if (smartClipMainService.f15725m2 == SmartClipUtils.SmartSelectLaunchMode.MODE_EDGE) {
                        smartClipMainService.m7628u();
                        return;
                    }
                    SelectableModeController selectableModeController = smartClipMainService.f15713Z;
                    C0254l c0254l = selectableModeController.f16325V1;
                    SmartClipUtils.SelectMode selectMode = SmartClipUtils.SelectMode.RECTANGLE_MODE;
                    SmartClipMainService smartClipMainService2 = (SmartClipMainService) c0254l.f754b;
                    if (selectMode != smartClipMainService2.f15716c) {
                        smartClipMainService2.f15716c = selectMode;
                        smartClipMainService2.m7621n();
                    }
                    selectableModeController.m7801b();
                    selectableModeController.f16332d.setSelected(true);
                    selectableModeController.m7809j(selectableModeController.f16324Q);
                    return;
                }
                return;
            }
            return;
        }
        if (this.f16190t3) {
            Log.m6501a("GifResizableCropView", "onClick stop_button");
            this.f16190t3 = false;
            this.f16191u3 = true;
            cropViewSelectListener.mo7637b();
            ScreenshotCaptureSound screenshotCaptureSound2 = this.f16264M;
            screenshotCaptureSound2.getClass();
            screenshotCaptureSound2.m6692d(2, DeviceUtils.m6288M());
        }
        SmartCaptureSamsungAnalyticsUtils.m6195a("306", "3064");
        long jCurrentTimeMillis = System.currentTimeMillis() - this.f16196z3;
        this.f16196z3 = 0L;
        this.f16150C3.getClass();
        float f11 = jCurrentTimeMillis / 1000.0f;
        if (f11 > 14.0f) {
            str = "14sec to 15sec";
        } else if (f11 > 10.0f) {
            str = "10sec to 14sec";
        } else if (f11 > 5.0f) {
            str = "5sec to 10sec";
        } else if (f11 > 3.0f) {
            str = "3sec to 5sec";
        } else {
            str = f11 > 1.0f ? "1sec to 3sec" : "0 to 1sec";
        }
        SmartCaptureSamsungAnalyticsUtils.m6196b("306", "3067", str);
        AbstractSmartSelectGifManager abstractSmartSelectGifManager = this.f16150C3;
        float f12 = this.f16180j3;
        abstractSmartSelectGifManager.getClass();
        if (f12 > 10.0f) {
            str2 = "Over 10MB";
        } else if (f12 > 5.0f) {
            str2 = "5MB to 10MB";
        } else if (f12 > 1.0f) {
            str2 = "1MB to 5MB";
        } else {
            str2 = f12 > 0.5f ? "500kb to 1MB" : "0kb to 500kb";
        }
        SmartCaptureSamsungAnalyticsUtils.m6196b("306", "3066", str2);
    }

    @Override // com.samsung.android.app.smartcapture.smartselect.view.ResizableCropView, android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        boolean zM6321j0 = DeviceUtils.m6321j0(this.f16144a);
        Locale locale = configuration.getLocales().get(0);
        if (this.f16192v3 != zM6321j0 || !this.f16193w3.equals(locale)) {
            if (this.f16190t3) {
                this.f16195y3.mo7638c();
            }
            if (this.f16267d != null) {
                removeAllViews();
                mo7760j();
                mo7762q();
            }
        } else if (this.f16194x3 != configuration.densityDpi && ((SmartClipMainService) getSmartSelectEnv()).m7625r()) {
            ((SmartClipMainService) getSmartSelectEnv()).m7628u();
        }
        this.f16192v3 = zM6321j0;
        this.f16193w3 = locale;
        this.f16194x3 = configuration.densityDpi;
        super.onConfigurationChanged(configuration);
    }

    @Override // com.samsung.android.app.smartcapture.smartselect.view.ResizableCropView, android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.f16267d != null) {
            mo7756c(canvas);
            Rect rect = this.f16267d;
            Rect rect2 = this.f16172b3;
            rect2.set(rect);
            int i11 = this.f16186p3;
            rect2.inset(i11, i11);
            Rect rect3 = this.f16267d;
            int i12 = this.f16148A3;
            Paint paint = this.f16170Z2;
            RectF rectF = new RectF(rect3);
            rectF.sort();
            float f11 = i12;
            canvas.drawRoundRect(rectF, f11, f11, paint);
            int i13 = this.f16148A3;
            Paint paint2 = this.f16171a3;
            RectF rectF2 = new RectF(rect2);
            rectF2.sort();
            float f12 = i13;
            canvas.drawRoundRect(rectF2, f12, f12, paint2);
        }
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyUp(int i11, KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() == 4) {
            Log.m6501a("GifResizableCropView", "onKeyUp() : 4");
            this.f16195y3.mo7638c();
        }
        return super.onKeyUp(i11, keyEvent);
    }

    @Override // com.samsung.android.app.smartcapture.smartselect.view.ResizableCropView, android.view.View
    public final void onVisibilityChanged(View view, int i11) {
    }

    @Override // com.samsung.android.app.smartcapture.smartselect.view.ResizableCropView
    /* JADX INFO: renamed from: q */
    public final void mo7762q() {
        super.mo7762q();
        Resources resources = getResources();
        int i11 = 0;
        this.f16153I2.measure(0, 0);
        int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.gif_area_close_button_margin_size);
        int measuredWidth = this.f16153I2.getMeasuredWidth();
        Rect rect = this.f16276n2;
        if (measuredWidth >= rect.right - rect.left) {
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f16154J2.getLayoutParams();
            layoutParams.width = this.f16154J2.getMeasuredWidth() - (dimensionPixelSize * 2);
            this.f16154J2.setLayoutParams(layoutParams);
            this.f16153I2.setX(this.f16276n2.left + dimensionPixelSize);
        } else {
            int i12 = measuredWidth / 2;
            int iCenterX = this.f16267d.centerX() - i12;
            int iCenterX2 = this.f16267d.centerX() + i12;
            Rect rect2 = this.f16276n2;
            int i13 = rect2.left + dimensionPixelSize;
            if (iCenterX <= i13) {
                this.f16153I2.setX(i13);
            } else {
                int i14 = rect2.right;
                if (iCenterX2 >= i14 - dimensionPixelSize) {
                    this.f16153I2.setX((i14 - measuredWidth) - dimensionPixelSize);
                } else {
                    this.f16153I2.setX(iCenterX);
                }
            }
        }
        int dimensionPixelSize2 = resources.getDimensionPixelSize(R.dimen.gif_toolbar_top_margin);
        int dimensionPixelSize3 = resources.getDimensionPixelSize(R.dimen.gif_toolbar_top_margin_top_position);
        int measuredHeight = this.f16153I2.getMeasuredHeight() + dimensionPixelSize2;
        int measuredHeight2 = this.f16153I2.getMeasuredHeight() + dimensionPixelSize3;
        int dimensionPixelSize4 = resources.getDimensionPixelSize(R.dimen.record_toolbar_top_margin);
        int i15 = this.f16276n2.bottom - measuredHeight;
        int measuredHeight3 = this.f16153I2.getMeasuredHeight() + dimensionPixelSize3;
        if (this.f16284u2 && this.f16285v2 == 0) {
            i11 = dimensionPixelSize4;
        }
        int i16 = measuredHeight3 + i11;
        Rect rect3 = this.f16267d;
        int i17 = rect3.bottom;
        if (i17 <= i15) {
            this.f16153I2.setY(i17 + dimensionPixelSize2);
            this.f16283t2 = 2;
        } else {
            int i18 = rect3.top;
            if (i18 >= i16) {
                this.f16153I2.setY(i18 - measuredHeight2);
                this.f16283t2 = 1;
            } else {
                this.f16153I2.setY(Math.max(dimensionPixelSize2, StatusBarUtils.m6748a(this.f16144a)) + i18);
            }
        }
        setMoveHandlePosition(this.f16151G2.getMeasuredWidth());
        Rect rect4 = new Rect();
        this.f16173c3 = rect4;
        this.f16153I2.getGlobalVisibleRect(rect4);
        int dimensionPixelSize5 = getResources().getDimensionPixelSize(R.dimen.gif_min_crop_size_height) / 2;
        Rect rect5 = this.f16267d;
        int i19 = rect5.left;
        int i21 = rect5.top;
        this.f16174d3 = new Rect(i19 - dimensionPixelSize5, i21 - dimensionPixelSize5, i19 + dimensionPixelSize5, i21 + dimensionPixelSize5);
        Rect rect6 = this.f16267d;
        int i22 = rect6.left;
        int i23 = rect6.bottom;
        this.f16175e3 = new Rect(i22 - dimensionPixelSize5, i23 - dimensionPixelSize5, i22 + dimensionPixelSize5, i23 + dimensionPixelSize5);
        Rect rect7 = this.f16267d;
        int i24 = rect7.right;
        int i25 = rect7.top;
        this.f16176f3 = new Rect(i24 - dimensionPixelSize5, i25 - dimensionPixelSize5, i24 + dimensionPixelSize5, i25 + dimensionPixelSize5);
        Rect rect8 = this.f16267d;
        int i26 = rect8.right;
        int i27 = rect8.bottom;
        this.f16177g3 = new Rect(i26 - dimensionPixelSize5, i27 - dimensionPixelSize5, i26 + dimensionPixelSize5, i27 + dimensionPixelSize5);
        Rect rect9 = new Rect();
        this.f16178h3 = rect9;
        this.f16151G2.getGlobalVisibleRect(rect9);
    }

    @Override // com.samsung.android.app.smartcapture.smartselect.view.ResizableCropView
    /* JADX INFO: renamed from: r */
    public final Point mo7763r() {
        this.f16269f.setImageResource(R.drawable.top_left_crop_handler);
        this.f16281s.setImageResource(R.drawable.top_right_crop_handler);
        this.f16262H.setImageResource(R.drawable.bottom_left_crop_handler);
        this.f16263L.setImageResource(R.drawable.bottom_right_crop_handler);
        this.f16269f.setVisibility(8);
        this.f16281s.setVisibility(8);
        this.f16262H.setVisibility(8);
        this.f16263L.setVisibility(8);
        Drawable drawable = getResources().getDrawable(R.drawable.top_left_crop_handler, null);
        return new Point(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
    }

    @Override // com.samsung.android.app.smartcapture.smartselect.view.ResizableCropView
    /* JADX INFO: renamed from: s */
    public final void mo7764s() {
        Log.m6501a("GifResizableCropView", "setDefaultCropArea()");
        if (this.f16267d == null) {
            this.f16267d = new Rect(0, 0, 0, 0);
        }
        Point pointM6342u = DeviceUtils.m6342u(this.f16144a);
        Resources resources = getResources();
        TypedValue typedValue = new TypedValue();
        getResources().getValue(R.dimen.gif_default_crop_ratio_width, typedValue, true);
        TypedValue typedValue2 = new TypedValue();
        getResources().getValue(R.dimen.gif_default_crop_ratio_height, typedValue2, true);
        float f11 = typedValue.getFloat();
        float f12 = typedValue2.getFloat();
        int i11 = pointM6342u.x;
        int i12 = (int) (i11 * f11);
        int i13 = (int) (pointM6342u.y * f12);
        int i14 = (i11 / 2) - (i12 / 2);
        int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.gif_default_pos_y);
        this.f16267d.set(i14, dimensionPixelSize, i12 + i14, i13 + dimensionPixelSize);
    }

    public void setWindowNotFocusableFlag(boolean z9) {
        Window windowM7619l = ((SmartClipMainService) getSmartSelectEnv()).m7619l();
        WindowManager.LayoutParams attributes = windowM7619l.getAttributes();
        if (z9) {
            attributes.flags |= 8;
            attributes.screenOrientation = -1;
        } else {
            attributes.flags &= -9;
            attributes.screenOrientation = 14;
        }
        windowM7619l.setAttributes(attributes);
        WindowManager windowManager = (WindowManager) this.f16144a.getSystemService("window");
        if (windowM7619l.getDecorView().isAttachedToWindow()) {
            Log.m6501a("GifResizableCropView", "setWindowNotFocusableFlag updateViewLayout() : " + z9);
            windowManager.updateViewLayout(windowM7619l.getDecorView(), attributes);
        }
    }

    /* JADX INFO: renamed from: v */
    public final void m7765v() {
        this.f16179i3 = 0L;
        this.f16196z3 = 0L;
        this.f16181k3 = 0;
        this.f16182l3 = 0;
        this.f16190t3 = false;
        this.f16191u3 = false;
        Log.m6501a("GifResizableCropView", "resetView()");
        this.f16157M2.setVisibility(4);
        this.f16159O2.setVisibility(4);
        this.f16162R2.setVisibility(4);
        setVisibilityAreaControl(0);
        setWindowNotFocusableFlag(true);
    }

    /* JADX INFO: renamed from: w */
    public final void m7766w(int i11, Point point) {
        int i12;
        int i13;
        Context context = this.f16144a;
        int iM6735a = NavigationBarUtils.m6735a(context);
        if (NavigationBarUtils.m6736b(context) == 2 && (i13 = iM6735a - (point.x - this.f16267d.right)) > 0) {
            this.f16158N2.setX(i11 - (i13 / 2));
        } else if (NavigationBarUtils.m6736b(context) != 1 || (i12 = iM6735a - this.f16267d.left) <= 0) {
            this.f16158N2.setX(i11);
        } else {
            this.f16158N2.setX((i12 / 2) + i11);
        }
    }
}
