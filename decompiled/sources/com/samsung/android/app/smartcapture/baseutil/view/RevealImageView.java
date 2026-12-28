package com.samsung.android.app.smartcapture.baseutil.view;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.PropertyValuesHolder;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.CornerPathEffect;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.view.animation.Interpolator;
import android.view.animation.PathInterpolator;
import android.widget.ImageView;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import com.samsung.android.app.smartcapture.baseutil.view.RevealImageView;
import com.samsung.android.view.animation.SineInOut80;
import p015ak.RunnableC0272g;
import p257k3.AbstractC6317a;

/* JADX INFO: loaded from: classes.dex */
public class RevealImageView extends ImageView {

    /* JADX INFO: renamed from: P2 */
    public static final /* synthetic */ int f13464P2 = 0;

    /* JADX INFO: renamed from: A2 */
    public boolean f13465A2;

    /* JADX INFO: renamed from: B2 */
    public boolean f13466B2;

    /* JADX INFO: renamed from: C2 */
    public int f13467C2;

    /* JADX INFO: renamed from: D2 */
    public int f13468D2;

    /* JADX INFO: renamed from: E2 */
    public float f13469E2;

    /* JADX INFO: renamed from: F2 */
    public final Runnable f13470F2;

    /* JADX INFO: renamed from: G2 */
    public boolean f13471G2;

    /* JADX INFO: renamed from: H */
    public final Paint f13472H;

    /* JADX INFO: renamed from: H2 */
    public final RectF f13473H2;

    /* JADX INFO: renamed from: I2 */
    public final RectF f13474I2;

    /* JADX INFO: renamed from: J2 */
    public final Paint f13475J2;

    /* JADX INFO: renamed from: K2 */
    public float f13476K2;

    /* JADX INFO: renamed from: L */
    public final Paint f13477L;

    /* JADX INFO: renamed from: L2 */
    public float f13478L2;

    /* JADX INFO: renamed from: M */
    public final Paint f13479M;

    /* JADX INFO: renamed from: M2 */
    public int f13480M2;

    /* JADX INFO: renamed from: N2 */
    public float f13481N2;

    /* JADX INFO: renamed from: O2 */
    public float f13482O2;

    /* JADX INFO: renamed from: Q */
    public final Paint f13483Q;

    /* JADX INFO: renamed from: V1 */
    public final Paint f13484V1;

    /* JADX INFO: renamed from: a */
    public final RectF f13485a;

    /* JADX INFO: renamed from: b */
    public final Rect f13486b;

    /* JADX INFO: renamed from: c */
    public final Rect f13487c;

    /* JADX INFO: renamed from: d */
    public ValueAnimator f13488d;

    /* JADX INFO: renamed from: e */
    public boolean f13489e;

    /* JADX INFO: renamed from: f */
    public final Matrix f13490f;

    /* JADX INFO: renamed from: h2 */
    public int f13491h2;

    /* JADX INFO: renamed from: i2 */
    public RectF f13492i2;

    /* JADX INFO: renamed from: j2 */
    public Paint f13493j2;

    /* JADX INFO: renamed from: k2 */
    public Interpolator f13494k2;

    /* JADX INFO: renamed from: l2 */
    public float f13495l2;

    /* JADX INFO: renamed from: m2 */
    public float f13496m2;

    /* JADX INFO: renamed from: n2 */
    public Bitmap f13497n2;

    /* JADX INFO: renamed from: o2 */
    public BitmapShader f13498o2;

    /* JADX INFO: renamed from: p2 */
    public ColorFilter f13499p2;

    /* JADX INFO: renamed from: q2 */
    public int f13500q2;

    /* JADX INFO: renamed from: r2 */
    public int f13501r2;

    /* JADX INFO: renamed from: s */
    public final Paint f13502s;

    /* JADX INFO: renamed from: s2 */
    public int f13503s2;

    /* JADX INFO: renamed from: t2 */
    public int f13504t2;

    /* JADX INFO: renamed from: u2 */
    public int f13505u2;

    /* JADX INFO: renamed from: v2 */
    public int f13506v2;

    /* JADX INFO: renamed from: w2 */
    public boolean f13507w2;

    /* JADX INFO: renamed from: x2 */
    public boolean f13508x2;

    /* JADX INFO: renamed from: y2 */
    public boolean f13509y2;

    /* JADX INFO: renamed from: z2 */
    public boolean f13510z2;

    public RevealImageView(Context context) {
        super(context);
        this.f13485a = new RectF();
        this.f13486b = new Rect();
        this.f13487c = new Rect();
        this.f13490f = new Matrix();
        this.f13502s = new Paint();
        this.f13472H = new Paint();
        this.f13477L = new Paint();
        this.f13479M = new Paint();
        this.f13483Q = new Paint();
        this.f13484V1 = new Paint();
        this.f13495l2 = 0.5f;
        this.f13496m2 = 0.5f;
        this.f13465A2 = true;
        this.f13466B2 = false;
        this.f13469E2 = 1.0f;
        new RectF();
        this.f13470F2 = new RunnableC0272g(24, this);
        this.f13471G2 = false;
        this.f13473H2 = new RectF();
        this.f13474I2 = new RectF();
        this.f13475J2 = new Paint();
        m6741a();
    }

    /* JADX INFO: renamed from: a */
    public final void m6741a() {
        super.setScaleType(ImageView.ScaleType.CENTER_CROP);
        this.f13508x2 = true;
        Paint paint = this.f13502s;
        paint.setAntiAlias(true);
        paint.setAlpha(0);
        paint.setColorFilter(this.f13499p2);
        this.f13500q2 = getResources().getColor(R.color.outline_default_color, null);
        Paint paint2 = this.f13477L;
        paint2.setAntiAlias(true);
        paint2.setAlpha(0);
        Paint.Style style = Paint.Style.FILL_AND_STROKE;
        paint2.setStyle(style);
        Paint.Cap cap = Paint.Cap.ROUND;
        paint2.setStrokeCap(cap);
        paint2.setColor(this.f13500q2);
        paint2.setPathEffect(new CornerPathEffect(this.f13506v2));
        Paint paint3 = this.f13479M;
        paint3.setAntiAlias(true);
        paint3.setAlpha(0);
        Paint.Style style2 = Paint.Style.FILL;
        paint3.setStyle(style2);
        paint3.setPathEffect(new CornerPathEffect(this.f13506v2));
        Paint paint4 = this.f13483Q;
        paint4.setAntiAlias(true);
        paint4.setAlpha(0);
        paint4.setStyle(style);
        paint4.setStrokeCap(cap);
        paint4.setPathEffect(new CornerPathEffect(this.f13506v2));
        Paint paint5 = this.f13484V1;
        paint5.setAntiAlias(true);
        paint5.setStyle(style2);
        paint5.setColor(0);
        paint5.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        paint5.setPathEffect(new CornerPathEffect(this.f13506v2));
        Paint paint6 = this.f13472H;
        paint6.setAntiAlias(true);
        paint6.setAlpha(0);
        paint6.setStyle(style);
        paint6.setStrokeWidth(0.0f);
        this.f13467C2 = getResources().getColor(R.color.thumbnail_start_gradient_color, null);
        this.f13468D2 = getResources().getColor(R.color.thumbnail_end_gradient_color, null);
        if (this.f13509y2) {
            m6746f();
            this.f13509y2 = false;
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m6742b() {
        Drawable drawable = getDrawable();
        Bitmap bitmap = null;
        if (drawable != null) {
            if (drawable instanceof BitmapDrawable) {
                bitmap = ((BitmapDrawable) drawable).getBitmap();
            } else {
                try {
                    Bitmap bitmapCreateBitmap = drawable instanceof ColorDrawable ? Bitmap.createBitmap(2, 2, Bitmap.Config.ARGB_8888) : Bitmap.createBitmap(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight(), Bitmap.Config.ARGB_8888);
                    Canvas canvas = new Canvas(bitmapCreateBitmap);
                    drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
                    drawable.draw(canvas);
                    bitmap = bitmapCreateBitmap;
                } catch (Exception e2) {
                    AbstractC6317a.m14175s(e2, "getBitmapFromDrawable, Exception occurred : ", "RevealImageView");
                }
            }
        }
        this.f13497n2 = bitmap;
        m6746f();
    }

    /* JADX INFO: renamed from: c */
    public final void m6743c(int i11, int i12, final Runnable runnable, boolean z9, boolean z11, boolean z12) {
        ValueAnimator valueAnimator;
        boolean z13;
        boolean z14;
        Rect rect = this.f13486b;
        int i13 = rect.left;
        Rect rect2 = this.f13487c;
        PropertyValuesHolder[] propertyValuesHolderArr = {PropertyValuesHolder.ofInt("leftVal", i13, rect2.left), PropertyValuesHolder.ofInt("topVal", rect.top, rect2.top), PropertyValuesHolder.ofInt("rightVal", rect.right, rect2.right), PropertyValuesHolder.ofInt("bottomVal", rect.bottom, rect2.bottom), PropertyValuesHolder.ofInt("roundRadius", this.f13504t2, this.f13505u2)};
        if (DeviceUtils.m6325l0(getContext()) && runnable != null) {
            runnable.run();
            return;
        }
        if (!z9) {
            int i14 = (int) 255.0f;
            this.f13502s.setAlpha(i14);
            this.f13472H.setAlpha(i14);
            invalidate();
        }
        ValueAnimator valueAnimator2 = new ValueAnimator();
        valueAnimator2.setValues(propertyValuesHolderArr);
        valueAnimator2.setDuration(i12);
        if (z12) {
            valueAnimator2.setInterpolator(new PathInterpolator(0.22f, 0.25f, 0.0f, 1.0f));
        } else {
            Interpolator interpolator = this.f13494k2;
            if (interpolator == null) {
                valueAnimator2.setInterpolator(new SineInOut80());
            } else {
                valueAnimator2.setInterpolator(interpolator);
            }
        }
        final int i15 = 0;
        valueAnimator2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: ej.c

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ RevealImageView f21527b;

            {
                this.f21527b = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator3) {
                int i16 = i15;
                RevealImageView revealImageView = this.f21527b;
                switch (i16) {
                    case 0:
                        int i17 = RevealImageView.f13464P2;
                        revealImageView.getClass();
                        int iIntValue = ((Integer) valueAnimator3.getAnimatedValue("leftVal")).intValue();
                        int iIntValue2 = ((Integer) valueAnimator3.getAnimatedValue("topVal")).intValue();
                        int iIntValue3 = ((Integer) valueAnimator3.getAnimatedValue("rightVal")).intValue();
                        int iIntValue4 = ((Integer) valueAnimator3.getAnimatedValue("bottomVal")).intValue();
                        int iIntValue5 = ((Integer) valueAnimator3.getAnimatedValue("roundRadius")).intValue();
                        float f11 = iIntValue;
                        float f12 = iIntValue2;
                        float f13 = iIntValue3;
                        float f14 = iIntValue4;
                        revealImageView.f13485a.set(f11, f12, f13, f14);
                        revealImageView.f13506v2 = iIntValue5;
                        revealImageView.m6747g();
                        if (revealImageView.f13471G2) {
                            float animatedFraction = valueAnimator3.getAnimatedFraction() * (revealImageView.f13482O2 / revealImageView.f13481N2);
                            float f15 = revealImageView.f13476K2;
                            if (f15 != 0.0f) {
                                revealImageView.f13474I2.set(f11, f12, f13, (f15 * animatedFraction) + f12);
                            }
                            RectF rectF = revealImageView.f13473H2;
                            float f16 = revealImageView.f13478L2;
                            if (f16 != 0.0f) {
                                int i18 = revealImageView.f13480M2;
                                if (i18 == 0) {
                                    rectF.set(f11, f14 - (f16 * animatedFraction), f13, f14);
                                } else if (i18 == 1) {
                                    rectF.set(f11, f12, (f16 * animatedFraction) + f11, f14);
                                } else if (i18 == 2) {
                                    rectF.set(f13 - (f16 * animatedFraction), f12, f13, f14);
                                }
                            }
                        }
                        revealImageView.invalidate();
                        break;
                    case 1:
                        int i19 = RevealImageView.f13464P2;
                        revealImageView.getClass();
                        int iFloatValue = (int) (((Float) valueAnimator3.getAnimatedValue()).floatValue() * 255.0f);
                        revealImageView.f13502s.setAlpha(iFloatValue);
                        revealImageView.f13472H.setAlpha(iFloatValue);
                        break;
                    case 2:
                        int i21 = RevealImageView.f13464P2;
                        revealImageView.invalidate();
                        break;
                    case 3:
                        int i22 = RevealImageView.f13464P2;
                        revealImageView.getClass();
                        revealImageView.f13485a.set(((Float) valueAnimator3.getAnimatedValue("left")).floatValue(), ((Float) valueAnimator3.getAnimatedValue("top")).floatValue(), ((Float) valueAnimator3.getAnimatedValue("right")).floatValue(), ((Float) valueAnimator3.getAnimatedValue("bottom")).floatValue());
                        break;
                    default:
                        int i23 = RevealImageView.f13464P2;
                        revealImageView.getClass();
                        float fFloatValue = ((Float) valueAnimator3.getAnimatedValue("radius")).floatValue();
                        ((Float) valueAnimator3.getAnimatedValue("alpha")).getClass();
                        float fFloatValue2 = ((Float) valueAnimator3.getAnimatedValue("blurAlpha")).floatValue();
                        revealImageView.f13483Q.setAlpha((int) (((Float) valueAnimator3.getAnimatedValue("borderAlpha")).floatValue() * 255.0f));
                        Paint paint = revealImageView.f13479M;
                        paint.setAlpha((int) (fFloatValue2 * 255.0f));
                        paint.setShadowLayer(fFloatValue, 0.0f, 0.0f, -1);
                        break;
                }
            }
        });
        valueAnimator2.addListener(new Animator.AnimatorListener() { // from class: com.samsung.android.app.smartcapture.baseutil.view.RevealImageView.1
            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                Runnable runnable2;
                if (RevealImageView.this.f13489e || (runnable2 = runnable) == null) {
                    return;
                }
                runnable2.run();
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
                RevealImageView.this.f13466B2 = true;
            }
        });
        RectF rectF = this.f13485a;
        Paint paint = this.f13483Q;
        if (!z9) {
            valueAnimator = valueAnimator2;
            z13 = false;
            if (z11) {
                RectF rectF2 = this.f13492i2;
                if (rectF2 != null && rectF2.height() == rectF.height()) {
                    this.f13492i2.top -= CaptureUtils.m6723h(2.0f);
                    RectF rectF3 = this.f13492i2;
                    rectF3.bottom = CaptureUtils.m6723h(2.0f) + rectF3.bottom;
                    this.f13484V1.setPathEffect(null);
                    this.f13477L.setPathEffect(null);
                    this.f13479M.setPathEffect(null);
                    paint.setPathEffect(null);
                }
            } else {
                z14 = false;
                this.f13465A2 = false;
                invalidate();
            }
            ValueAnimator valueAnimator3 = valueAnimator;
            valueAnimator3.setStartDelay(i11);
            this.f13488d = valueAnimator3;
            this.f13489e = z14;
            valueAnimator3.start();
        }
        long j11 = i11;
        int iWidth = ((rect2.width() / 100) * 15) / 2;
        z13 = false;
        final boolean z15 = j11 != 0;
        float f11 = iWidth;
        paint.setStrokeWidth(f11);
        RectF rectF4 = new RectF(rect2);
        final int i16 = 1;
        RectF rectF5 = new RectF(rectF4.left - f11, rectF4.top - f11, rectF4.right + f11, rectF4.bottom + f11);
        rectF.set(rectF5);
        PropertyValuesHolder[] propertyValuesHolderArr2 = {PropertyValuesHolder.ofFloat("left", rectF5.left, rectF4.left), PropertyValuesHolder.ofFloat("top", rectF5.top, rectF4.top), PropertyValuesHolder.ofFloat("right", rectF5.right, rectF4.right), PropertyValuesHolder.ofFloat("bottom", rectF5.bottom, rectF4.bottom)};
        AnimatorSet animatorSet = new AnimatorSet();
        ValueAnimator valueAnimator4 = new ValueAnimator();
        valueAnimator4.setValues(propertyValuesHolderArr2);
        valueAnimator4.setStartDelay(200L);
        valueAnimator4.setDuration(400L);
        valueAnimator4.setInterpolator(new PathInterpolator(0.22f, 0.25f, 0.0f, 1.0f));
        final int i17 = 3;
        valueAnimator4.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: ej.c

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ RevealImageView f21527b;

            {
                this.f21527b = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator5) {
                int i18 = i17;
                RevealImageView revealImageView = this.f21527b;
                switch (i18) {
                    case 0:
                        int i19 = RevealImageView.f13464P2;
                        revealImageView.getClass();
                        int iIntValue = ((Integer) valueAnimator5.getAnimatedValue("leftVal")).intValue();
                        int iIntValue2 = ((Integer) valueAnimator5.getAnimatedValue("topVal")).intValue();
                        int iIntValue3 = ((Integer) valueAnimator5.getAnimatedValue("rightVal")).intValue();
                        int iIntValue4 = ((Integer) valueAnimator5.getAnimatedValue("bottomVal")).intValue();
                        int iIntValue5 = ((Integer) valueAnimator5.getAnimatedValue("roundRadius")).intValue();
                        float f12 = iIntValue;
                        float f13 = iIntValue2;
                        float f14 = iIntValue3;
                        float f15 = iIntValue4;
                        revealImageView.f13485a.set(f12, f13, f14, f15);
                        revealImageView.f13506v2 = iIntValue5;
                        revealImageView.m6747g();
                        if (revealImageView.f13471G2) {
                            float animatedFraction = valueAnimator5.getAnimatedFraction() * (revealImageView.f13482O2 / revealImageView.f13481N2);
                            float f16 = revealImageView.f13476K2;
                            if (f16 != 0.0f) {
                                revealImageView.f13474I2.set(f12, f13, f14, (f16 * animatedFraction) + f13);
                            }
                            RectF rectF6 = revealImageView.f13473H2;
                            float f17 = revealImageView.f13478L2;
                            if (f17 != 0.0f) {
                                int i110 = revealImageView.f13480M2;
                                if (i110 == 0) {
                                    rectF6.set(f12, f15 - (f17 * animatedFraction), f14, f15);
                                } else if (i110 == 1) {
                                    rectF6.set(f12, f13, (f17 * animatedFraction) + f12, f15);
                                } else if (i110 == 2) {
                                    rectF6.set(f14 - (f17 * animatedFraction), f13, f14, f15);
                                }
                            }
                        }
                        revealImageView.invalidate();
                        break;
                    case 1:
                        int i111 = RevealImageView.f13464P2;
                        revealImageView.getClass();
                        int iFloatValue = (int) (((Float) valueAnimator5.getAnimatedValue()).floatValue() * 255.0f);
                        revealImageView.f13502s.setAlpha(iFloatValue);
                        revealImageView.f13472H.setAlpha(iFloatValue);
                        break;
                    case 2:
                        int i21 = RevealImageView.f13464P2;
                        revealImageView.invalidate();
                        break;
                    case 3:
                        int i22 = RevealImageView.f13464P2;
                        revealImageView.getClass();
                        revealImageView.f13485a.set(((Float) valueAnimator5.getAnimatedValue("left")).floatValue(), ((Float) valueAnimator5.getAnimatedValue("top")).floatValue(), ((Float) valueAnimator5.getAnimatedValue("right")).floatValue(), ((Float) valueAnimator5.getAnimatedValue("bottom")).floatValue());
                        break;
                    default:
                        int i23 = RevealImageView.f13464P2;
                        revealImageView.getClass();
                        float fFloatValue = ((Float) valueAnimator5.getAnimatedValue("radius")).floatValue();
                        ((Float) valueAnimator5.getAnimatedValue("alpha")).getClass();
                        float fFloatValue2 = ((Float) valueAnimator5.getAnimatedValue("blurAlpha")).floatValue();
                        revealImageView.f13483Q.setAlpha((int) (((Float) valueAnimator5.getAnimatedValue("borderAlpha")).floatValue() * 255.0f));
                        Paint paint2 = revealImageView.f13479M;
                        paint2.setAlpha((int) (fFloatValue2 * 255.0f));
                        paint2.setShadowLayer(fFloatValue, 0.0f, 0.0f, -1);
                        break;
                }
            }
        });
        valueAnimator = valueAnimator2;
        PropertyValuesHolder[] propertyValuesHolderArr3 = {PropertyValuesHolder.ofFloat("radius", 0.0f, CaptureUtils.m6723h(8.0f)), PropertyValuesHolder.ofFloat("alpha", 0.0f, 1.0f), PropertyValuesHolder.ofFloat("blurAlpha", 0.0f, 0.5f), PropertyValuesHolder.ofFloat("borderAlpha", 0.0f, 0.3f), PropertyValuesHolder.ofFloat("strokeWidth", 0.0f, CaptureUtils.m6723h(4.0f))};
        ValueAnimator valueAnimator5 = new ValueAnimator();
        valueAnimator5.setValues(propertyValuesHolderArr3);
        valueAnimator5.setStartDelay(200L);
        valueAnimator5.setDuration(200L);
        valueAnimator5.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: ej.d
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator6) {
                int i18 = RevealImageView.f13464P2;
                RevealImageView revealImageView = this.f21528a;
                revealImageView.getClass();
                float fFloatValue = ((Float) valueAnimator6.getAnimatedValue("radius")).floatValue();
                float fFloatValue2 = ((Float) valueAnimator6.getAnimatedValue("alpha")).floatValue();
                float fFloatValue3 = ((Float) valueAnimator6.getAnimatedValue("strokeWidth")).floatValue();
                float fFloatValue4 = ((Float) valueAnimator6.getAnimatedValue("blurAlpha")).floatValue();
                float fFloatValue5 = ((Float) valueAnimator6.getAnimatedValue("borderAlpha")).floatValue();
                Paint paint2 = revealImageView.f13477L;
                paint2.setAlpha((int) (fFloatValue2 * 255.0f));
                Paint paint3 = revealImageView.f13479M;
                paint3.setAlpha((int) (fFloatValue4 * 255.0f));
                Paint paint4 = revealImageView.f13483Q;
                paint4.setAlpha((int) (fFloatValue5 * 255.0f));
                paint3.setShadowLayer(fFloatValue, 0.0f, 0.0f, -1);
                paint2.setShadowLayer(fFloatValue, 0.0f, 0.0f, revealImageView.f13500q2);
                if (z15) {
                    return;
                }
                paint2.setStrokeWidth(fFloatValue3);
                paint4.setStrokeWidth(fFloatValue3);
            }
        });
        valueAnimator5.addListener(new Animator.AnimatorListener() { // from class: com.samsung.android.app.smartcapture.baseutil.view.RevealImageView.2
            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                if (z15) {
                    RevealImageView revealImageView = RevealImageView.this;
                    revealImageView.f13477L.setStrokeWidth(CaptureUtils.m6723h(4.0f));
                    revealImageView.f13483Q.setStrokeWidth(CaptureUtils.m6723h(4.0f));
                }
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
            }
        });
        PropertyValuesHolder[] propertyValuesHolderArr4 = {PropertyValuesHolder.ofFloat("radius", CaptureUtils.m6723h(8.0f), 0.0f), PropertyValuesHolder.ofFloat("alpha", 1.0f, 0.0f), PropertyValuesHolder.ofFloat("blurAlpha", 0.5f, 0.0f), PropertyValuesHolder.ofFloat("borderAlpha", 0.3f, 0.0f)};
        ValueAnimator valueAnimator6 = new ValueAnimator();
        valueAnimator6.setValues(propertyValuesHolderArr4);
        valueAnimator6.setStartDelay(1000L);
        valueAnimator6.setDuration(350L);
        final int i18 = 4;
        valueAnimator6.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: ej.c

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ RevealImageView f21527b;

            {
                this.f21527b = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator7) {
                int i19 = i18;
                RevealImageView revealImageView = this.f21527b;
                switch (i19) {
                    case 0:
                        int i110 = RevealImageView.f13464P2;
                        revealImageView.getClass();
                        int iIntValue = ((Integer) valueAnimator7.getAnimatedValue("leftVal")).intValue();
                        int iIntValue2 = ((Integer) valueAnimator7.getAnimatedValue("topVal")).intValue();
                        int iIntValue3 = ((Integer) valueAnimator7.getAnimatedValue("rightVal")).intValue();
                        int iIntValue4 = ((Integer) valueAnimator7.getAnimatedValue("bottomVal")).intValue();
                        int iIntValue5 = ((Integer) valueAnimator7.getAnimatedValue("roundRadius")).intValue();
                        float f12 = iIntValue;
                        float f13 = iIntValue2;
                        float f14 = iIntValue3;
                        float f15 = iIntValue4;
                        revealImageView.f13485a.set(f12, f13, f14, f15);
                        revealImageView.f13506v2 = iIntValue5;
                        revealImageView.m6747g();
                        if (revealImageView.f13471G2) {
                            float animatedFraction = valueAnimator7.getAnimatedFraction() * (revealImageView.f13482O2 / revealImageView.f13481N2);
                            float f16 = revealImageView.f13476K2;
                            if (f16 != 0.0f) {
                                revealImageView.f13474I2.set(f12, f13, f14, (f16 * animatedFraction) + f13);
                            }
                            RectF rectF6 = revealImageView.f13473H2;
                            float f17 = revealImageView.f13478L2;
                            if (f17 != 0.0f) {
                                int i111 = revealImageView.f13480M2;
                                if (i111 == 0) {
                                    rectF6.set(f12, f15 - (f17 * animatedFraction), f14, f15);
                                } else if (i111 == 1) {
                                    rectF6.set(f12, f13, (f17 * animatedFraction) + f12, f15);
                                } else if (i111 == 2) {
                                    rectF6.set(f14 - (f17 * animatedFraction), f13, f14, f15);
                                }
                            }
                        }
                        revealImageView.invalidate();
                        break;
                    case 1:
                        int i112 = RevealImageView.f13464P2;
                        revealImageView.getClass();
                        int iFloatValue = (int) (((Float) valueAnimator7.getAnimatedValue()).floatValue() * 255.0f);
                        revealImageView.f13502s.setAlpha(iFloatValue);
                        revealImageView.f13472H.setAlpha(iFloatValue);
                        break;
                    case 2:
                        int i21 = RevealImageView.f13464P2;
                        revealImageView.invalidate();
                        break;
                    case 3:
                        int i22 = RevealImageView.f13464P2;
                        revealImageView.getClass();
                        revealImageView.f13485a.set(((Float) valueAnimator7.getAnimatedValue("left")).floatValue(), ((Float) valueAnimator7.getAnimatedValue("top")).floatValue(), ((Float) valueAnimator7.getAnimatedValue("right")).floatValue(), ((Float) valueAnimator7.getAnimatedValue("bottom")).floatValue());
                        break;
                    default:
                        int i23 = RevealImageView.f13464P2;
                        revealImageView.getClass();
                        float fFloatValue = ((Float) valueAnimator7.getAnimatedValue("radius")).floatValue();
                        ((Float) valueAnimator7.getAnimatedValue("alpha")).getClass();
                        float fFloatValue2 = ((Float) valueAnimator7.getAnimatedValue("blurAlpha")).floatValue();
                        revealImageView.f13483Q.setAlpha((int) (((Float) valueAnimator7.getAnimatedValue("borderAlpha")).floatValue() * 255.0f));
                        Paint paint2 = revealImageView.f13479M;
                        paint2.setAlpha((int) (fFloatValue2 * 255.0f));
                        paint2.setShadowLayer(fFloatValue, 0.0f, 0.0f, -1);
                        break;
                }
            }
        });
        final int i19 = 2;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setStartDelay(j11);
        valueAnimatorOfFloat.setDuration(200L);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: ej.c

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ RevealImageView f21527b;

            {
                this.f21527b = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator7) {
                int i110 = i16;
                RevealImageView revealImageView = this.f21527b;
                switch (i110) {
                    case 0:
                        int i111 = RevealImageView.f13464P2;
                        revealImageView.getClass();
                        int iIntValue = ((Integer) valueAnimator7.getAnimatedValue("leftVal")).intValue();
                        int iIntValue2 = ((Integer) valueAnimator7.getAnimatedValue("topVal")).intValue();
                        int iIntValue3 = ((Integer) valueAnimator7.getAnimatedValue("rightVal")).intValue();
                        int iIntValue4 = ((Integer) valueAnimator7.getAnimatedValue("bottomVal")).intValue();
                        int iIntValue5 = ((Integer) valueAnimator7.getAnimatedValue("roundRadius")).intValue();
                        float f12 = iIntValue;
                        float f13 = iIntValue2;
                        float f14 = iIntValue3;
                        float f15 = iIntValue4;
                        revealImageView.f13485a.set(f12, f13, f14, f15);
                        revealImageView.f13506v2 = iIntValue5;
                        revealImageView.m6747g();
                        if (revealImageView.f13471G2) {
                            float animatedFraction = valueAnimator7.getAnimatedFraction() * (revealImageView.f13482O2 / revealImageView.f13481N2);
                            float f16 = revealImageView.f13476K2;
                            if (f16 != 0.0f) {
                                revealImageView.f13474I2.set(f12, f13, f14, (f16 * animatedFraction) + f13);
                            }
                            RectF rectF6 = revealImageView.f13473H2;
                            float f17 = revealImageView.f13478L2;
                            if (f17 != 0.0f) {
                                int i112 = revealImageView.f13480M2;
                                if (i112 == 0) {
                                    rectF6.set(f12, f15 - (f17 * animatedFraction), f14, f15);
                                } else if (i112 == 1) {
                                    rectF6.set(f12, f13, (f17 * animatedFraction) + f12, f15);
                                } else if (i112 == 2) {
                                    rectF6.set(f14 - (f17 * animatedFraction), f13, f14, f15);
                                }
                            }
                        }
                        revealImageView.invalidate();
                        break;
                    case 1:
                        int i113 = RevealImageView.f13464P2;
                        revealImageView.getClass();
                        int iFloatValue = (int) (((Float) valueAnimator7.getAnimatedValue()).floatValue() * 255.0f);
                        revealImageView.f13502s.setAlpha(iFloatValue);
                        revealImageView.f13472H.setAlpha(iFloatValue);
                        break;
                    case 2:
                        int i21 = RevealImageView.f13464P2;
                        revealImageView.invalidate();
                        break;
                    case 3:
                        int i22 = RevealImageView.f13464P2;
                        revealImageView.getClass();
                        revealImageView.f13485a.set(((Float) valueAnimator7.getAnimatedValue("left")).floatValue(), ((Float) valueAnimator7.getAnimatedValue("top")).floatValue(), ((Float) valueAnimator7.getAnimatedValue("right")).floatValue(), ((Float) valueAnimator7.getAnimatedValue("bottom")).floatValue());
                        break;
                    default:
                        int i23 = RevealImageView.f13464P2;
                        revealImageView.getClass();
                        float fFloatValue = ((Float) valueAnimator7.getAnimatedValue("radius")).floatValue();
                        ((Float) valueAnimator7.getAnimatedValue("alpha")).getClass();
                        float fFloatValue2 = ((Float) valueAnimator7.getAnimatedValue("blurAlpha")).floatValue();
                        revealImageView.f13483Q.setAlpha((int) (((Float) valueAnimator7.getAnimatedValue("borderAlpha")).floatValue() * 255.0f));
                        Paint paint2 = revealImageView.f13479M;
                        paint2.setAlpha((int) (fFloatValue2 * 255.0f));
                        paint2.setShadowLayer(fFloatValue, 0.0f, 0.0f, -1);
                        break;
                }
            }
        });
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat2.setDuration(1350L);
        valueAnimatorOfFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: ej.c

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ RevealImageView f21527b;

            {
                this.f21527b = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator7) {
                int i110 = i19;
                RevealImageView revealImageView = this.f21527b;
                switch (i110) {
                    case 0:
                        int i111 = RevealImageView.f13464P2;
                        revealImageView.getClass();
                        int iIntValue = ((Integer) valueAnimator7.getAnimatedValue("leftVal")).intValue();
                        int iIntValue2 = ((Integer) valueAnimator7.getAnimatedValue("topVal")).intValue();
                        int iIntValue3 = ((Integer) valueAnimator7.getAnimatedValue("rightVal")).intValue();
                        int iIntValue4 = ((Integer) valueAnimator7.getAnimatedValue("bottomVal")).intValue();
                        int iIntValue5 = ((Integer) valueAnimator7.getAnimatedValue("roundRadius")).intValue();
                        float f12 = iIntValue;
                        float f13 = iIntValue2;
                        float f14 = iIntValue3;
                        float f15 = iIntValue4;
                        revealImageView.f13485a.set(f12, f13, f14, f15);
                        revealImageView.f13506v2 = iIntValue5;
                        revealImageView.m6747g();
                        if (revealImageView.f13471G2) {
                            float animatedFraction = valueAnimator7.getAnimatedFraction() * (revealImageView.f13482O2 / revealImageView.f13481N2);
                            float f16 = revealImageView.f13476K2;
                            if (f16 != 0.0f) {
                                revealImageView.f13474I2.set(f12, f13, f14, (f16 * animatedFraction) + f13);
                            }
                            RectF rectF6 = revealImageView.f13473H2;
                            float f17 = revealImageView.f13478L2;
                            if (f17 != 0.0f) {
                                int i112 = revealImageView.f13480M2;
                                if (i112 == 0) {
                                    rectF6.set(f12, f15 - (f17 * animatedFraction), f14, f15);
                                } else if (i112 == 1) {
                                    rectF6.set(f12, f13, (f17 * animatedFraction) + f12, f15);
                                } else if (i112 == 2) {
                                    rectF6.set(f14 - (f17 * animatedFraction), f13, f14, f15);
                                }
                            }
                        }
                        revealImageView.invalidate();
                        break;
                    case 1:
                        int i113 = RevealImageView.f13464P2;
                        revealImageView.getClass();
                        int iFloatValue = (int) (((Float) valueAnimator7.getAnimatedValue()).floatValue() * 255.0f);
                        revealImageView.f13502s.setAlpha(iFloatValue);
                        revealImageView.f13472H.setAlpha(iFloatValue);
                        break;
                    case 2:
                        int i21 = RevealImageView.f13464P2;
                        revealImageView.invalidate();
                        break;
                    case 3:
                        int i22 = RevealImageView.f13464P2;
                        revealImageView.getClass();
                        revealImageView.f13485a.set(((Float) valueAnimator7.getAnimatedValue("left")).floatValue(), ((Float) valueAnimator7.getAnimatedValue("top")).floatValue(), ((Float) valueAnimator7.getAnimatedValue("right")).floatValue(), ((Float) valueAnimator7.getAnimatedValue("bottom")).floatValue());
                        break;
                    default:
                        int i23 = RevealImageView.f13464P2;
                        revealImageView.getClass();
                        float fFloatValue = ((Float) valueAnimator7.getAnimatedValue("radius")).floatValue();
                        ((Float) valueAnimator7.getAnimatedValue("alpha")).getClass();
                        float fFloatValue2 = ((Float) valueAnimator7.getAnimatedValue("blurAlpha")).floatValue();
                        revealImageView.f13483Q.setAlpha((int) (((Float) valueAnimator7.getAnimatedValue("borderAlpha")).floatValue() * 255.0f));
                        Paint paint2 = revealImageView.f13479M;
                        paint2.setAlpha((int) (fFloatValue2 * 255.0f));
                        paint2.setShadowLayer(fFloatValue, 0.0f, 0.0f, -1);
                        break;
                }
            }
        });
        animatorSet.setStartDelay(j11);
        animatorSet.playTogether(valueAnimator4, valueAnimator5, valueAnimator6, valueAnimatorOfFloat2, valueAnimatorOfFloat);
        animatorSet.start();
        z14 = z13;
        ValueAnimator valueAnimator7 = valueAnimator;
        valueAnimator7.setStartDelay(i11);
        this.f13488d = valueAnimator7;
        this.f13489e = z14;
        valueAnimator7.start();
    }

    /* JADX INFO: renamed from: d */
    public final void m6744d(int i11, int i12, int i13, int i14, int i15) {
        if (this.f13507w2) {
            int width = getWidth() - i13;
            i13 = getWidth() - i11;
            i11 = width;
        }
        this.f13487c.set(i11, i12, i13, i14);
        this.f13505u2 = i15;
    }

    /* JADX INFO: renamed from: e */
    public final void m6745e(int i11, int i12, int i13, int i14, int i15) {
        if (this.f13507w2) {
            int width = getWidth() - i13;
            i13 = getWidth() - i11;
            i11 = width;
        }
        Rect rect = this.f13486b;
        rect.set(i11, i12, i13, i14);
        this.f13485a.set(rect);
        this.f13506v2 = i15;
        this.f13504t2 = i15;
    }

    /* JADX INFO: renamed from: f */
    public final void m6746f() {
        if (!this.f13508x2) {
            this.f13509y2 = true;
            return;
        }
        if (getWidth() == 0 && getHeight() == 0) {
            return;
        }
        if (this.f13497n2 == null) {
            invalidate();
            return;
        }
        Bitmap bitmap = this.f13497n2;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
        this.f13498o2 = bitmapShader;
        this.f13502s.setShader(bitmapShader);
        this.f13503s2 = this.f13497n2.getHeight();
        this.f13501r2 = this.f13497n2.getWidth();
        m6747g();
        invalidate();
    }

    /* JADX INFO: renamed from: g */
    public final void m6747g() {
        float f11 = this.f13501r2;
        RectF rectF = this.f13485a;
        if (rectF.height() * f11 > rectF.width() * this.f13503s2) {
            this.f13482O2 = rectF.height() / this.f13503s2;
        } else {
            this.f13482O2 = rectF.width() / this.f13501r2;
        }
        float fWidth = (rectF.width() - (this.f13501r2 * this.f13482O2)) * this.f13496m2;
        float fHeight = (rectF.height() - (this.f13503s2 * this.f13482O2)) * this.f13495l2;
        if (this.f13498o2 != null) {
            Matrix matrix = this.f13490f;
            matrix.set(null);
            float f12 = this.f13482O2;
            matrix.setScale(f12, f12);
            matrix.postTranslate(((int) (fWidth + 0.5f)) + rectF.left, ((int) (fHeight + 0.5f)) + rectF.top);
            this.f13498o2.setLocalMatrix(matrix);
        }
    }

    @Override // android.widget.ImageView
    public ColorFilter getColorFilter() {
        return this.f13499p2;
    }

    public int getCornerRadius() {
        return this.f13506v2;
    }

    public RectF getDrawableBackgroundRect() {
        RectF rectF = this.f13492i2;
        if (rectF == null) {
            return null;
        }
        if (!this.f13507w2) {
            return rectF;
        }
        float f11 = rectF.left;
        float width = getWidth() - this.f13492i2.right;
        float width2 = getWidth() - f11;
        RectF rectF2 = this.f13492i2;
        return new RectF(width, rectF2.top, width2, rectF2.bottom);
    }

    public RectF getDrawableRect() {
        return this.f13485a;
    }

    public Rect getEndRect() {
        boolean z9 = this.f13507w2;
        Rect rect = this.f13487c;
        if (!z9) {
            return rect;
        }
        int i11 = rect.left;
        return new Rect(getWidth() - rect.right, rect.top, getWidth() - i11, rect.bottom);
    }

    public int getEndRoundRadius() {
        return this.f13505u2;
    }

    public Bitmap getImageBitmap() {
        return this.f13497n2;
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.f13497n2 != null && this.f13466B2) {
            RectF rectF = this.f13492i2;
            RectF rectF2 = this.f13485a;
            if (rectF == null || rectF.height() < rectF2.height()) {
                float f11 = this.f13506v2;
                canvas.drawRoundRect(rectF2, f11, f11, this.f13472H);
            } else {
                RectF rectF3 = this.f13492i2;
                float f12 = this.f13491h2;
                canvas.drawRoundRect(rectF3, f12, f12, this.f13493j2);
            }
            if (this.f13465A2) {
                rectF2.width();
                int iHeight = (int) rectF2.height();
                int i11 = this.f13467C2;
                int i12 = this.f13468D2;
                double radians = Math.toRadians(45.0d);
                float f13 = iHeight;
                LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, ((float) Math.cos(radians)) * f13, ((float) Math.sin(radians)) * f13, new int[]{i11, i12}, (float[]) null, Shader.TileMode.MIRROR);
                Paint paint = this.f13479M;
                paint.setShader(linearGradient);
                Paint paint2 = this.f13483Q;
                paint2.setShader(linearGradient);
                RectF rectF4 = this.f13492i2;
                if (rectF4 == null || rectF4.height() < rectF2.height()) {
                    float f14 = this.f13506v2;
                    canvas.drawRoundRect(rectF2, f14, f14, this.f13477L);
                    float f15 = this.f13506v2;
                    canvas.drawRoundRect(rectF2, f15, f15, paint);
                    float f16 = this.f13506v2;
                    canvas.drawRoundRect(rectF2, f16, f16, paint2);
                    float f17 = this.f13506v2;
                    canvas.drawRoundRect(rectF2, f17, f17, this.f13484V1);
                } else {
                    RectF rectF5 = this.f13492i2;
                    float f18 = this.f13491h2;
                    canvas.drawRoundRect(rectF5, f18, f18, paint);
                }
            }
            float f19 = this.f13506v2;
            canvas.drawRoundRect(rectF2, f19, f19, this.f13502s);
            if (this.f13471G2) {
                RectF rectF6 = this.f13473H2;
                Paint paint3 = this.f13475J2;
                canvas.drawRect(rectF6, paint3);
                canvas.drawRect(this.f13474I2, paint3);
            }
        }
    }

    @Override // android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        return false;
    }

    @Override // android.view.View
    public final void onSizeChanged(int i11, int i12, int i13, int i14) {
        boolean z9 = getLayoutDirection() == 1;
        if (z9 && !this.f13507w2) {
            this.f13507w2 = z9;
            Rect rect = this.f13486b;
            m6745e(rect.left, rect.top, rect.right, rect.bottom, this.f13504t2);
            Rect rect2 = this.f13487c;
            m6744d(rect2.left, rect2.top, rect2.right, rect2.bottom, this.f13505u2);
        }
        super.onSizeChanged(i11, i12, i13, i14);
        m6746f();
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        float x2 = motionEvent.getX();
        float y6 = motionEvent.getY();
        RectF rectF = this.f13492i2;
        if (!(rectF != null ? rectF.contains(x2, y6) : this.f13485a.contains(x2, y6))) {
            return false;
        }
        int action = motionEvent.getAction();
        Runnable runnable = this.f13470F2;
        if (action == 0) {
            postDelayed(runnable, ViewConfiguration.getLongPressTimeout());
        } else if (action == 1 || action == 3) {
            removeCallbacks(runnable);
            if (motionEvent.getEventTime() - motionEvent.getDownTime() < ViewConfiguration.getLongPressTimeout()) {
                performClick();
            }
        }
        return true;
    }

    @Override // android.widget.ImageView
    public void setAdjustViewBounds(boolean z9) {
        if (z9) {
            throw new IllegalArgumentException("adjustViewBounds not supported.");
        }
    }

    public void setAnimationInterpolator(Interpolator interpolator) {
        this.f13494k2 = interpolator;
    }

    @Override // android.view.View
    public void setBackgroundColor(int i11) {
        this.f13472H.setColor(i11);
    }

    public void setBorderOverlay(boolean z9) {
        if (z9 == this.f13510z2) {
            return;
        }
        this.f13510z2 = z9;
        m6746f();
    }

    @Override // android.widget.ImageView
    public void setColorFilter(ColorFilter colorFilter) {
        if (colorFilter.equals(this.f13499p2)) {
            return;
        }
        this.f13499p2 = colorFilter;
        this.f13502s.setColorFilter(colorFilter);
        invalidate();
    }

    public void setDrawableBackgroundColor(int i11) {
        if (this.f13493j2 == null) {
            Paint paint = new Paint();
            this.f13493j2 = paint;
            paint.setStyle(Paint.Style.FILL);
            this.f13493j2.setAntiAlias(true);
        }
        this.f13493j2.setColor(i11);
    }

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        super.setImageBitmap(bitmap);
        m6742b();
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        super.setImageDrawable(drawable);
        m6742b();
    }

    @Override // android.widget.ImageView
    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        m6742b();
    }

    @Override // android.view.View
    public final void setPadding(int i11, int i12, int i13, int i14) {
        super.setPadding(i11, i12, i13, i14);
        m6746f();
    }

    @Override // android.view.View
    public final void setPaddingRelative(int i11, int i12, int i13, int i14) {
        super.setPaddingRelative(i11, i12, i13, i14);
        m6746f();
    }

    @Override // android.view.View
    public void setPivotX(float f11) {
        this.f13496m2 = f11;
    }

    @Override // android.view.View
    public void setPivotY(float f11) {
        this.f13495l2 = f11;
    }

    public void setScale(float f11) {
        if (this.f13498o2 != null) {
            Matrix matrix = this.f13490f;
            matrix.setScale(f11, f11);
            this.f13498o2.setLocalMatrix(matrix);
        }
    }

    public RevealImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public RevealImageView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f13485a = new RectF();
        this.f13486b = new Rect();
        this.f13487c = new Rect();
        this.f13490f = new Matrix();
        this.f13502s = new Paint();
        this.f13472H = new Paint();
        this.f13477L = new Paint();
        this.f13479M = new Paint();
        this.f13483Q = new Paint();
        this.f13484V1 = new Paint();
        this.f13495l2 = 0.5f;
        this.f13496m2 = 0.5f;
        this.f13465A2 = true;
        this.f13466B2 = false;
        this.f13469E2 = 1.0f;
        new RectF();
        this.f13470F2 = new RunnableC0272g(24, this);
        this.f13471G2 = false;
        this.f13473H2 = new RectF();
        this.f13474I2 = new RectF();
        this.f13475J2 = new Paint();
        m6741a();
    }
}
