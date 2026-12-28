package com.samsung.android.app.smartcapture.aiassist.p061vi.renderer;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.CornerPathEffect;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.Shader;
import android.view.RoundedCorner;
import android.view.View;
import android.view.WindowInsets;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import android.view.animation.PathInterpolator;
import cm.C1707a;
import com.samsung.android.app.smartcapture.aiassist.p061vi.OverlayConfigs;
import com.samsung.android.app.smartcapture.aiassist.p061vi.SingleStateValueAnimatorWithDuration;
import com.samsung.android.app.smartcapture.aiassist.p061vi.renderer.OutlineRenderer;
import com.samsung.android.app.smartcapture.aiassist.p061vi.shader.ColorShader;
import com.samsung.android.app.smartcapture.aiassist.p061vi.shader.OutLineShader;
import com.samsung.android.app.smartcapture.aiassist.p061vi.util.DimensionUtilsKt;
import com.samsung.android.app.smartcapture.aiassist.p061vi.util.PaintUtil;
import com.samsung.android.app.smartcapture.baseutil.developermenu.ConfigurationRepository;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import com.samsung.android.app.smartcapture.baseutil.sep.SemSystemPropertiesWrapper;
import com.samsung.android.app.smartcapture.datastore.Configuration;
import com.samsung.android.livetranslation.text.RunnableC2794a;
import com.samsung.android.sdk.scs.p071ai.visual.c2pa.C2paManifestList;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.C6412q;
import p195hi.C5422b;
import p195hi.C5424d;
import p195hi.C5425e;
import p474u9.AbstractC10177l0;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/vi/renderer/OutlineRenderer;", "", "Companion", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class OutlineRenderer {

    /* JADX INFO: renamed from: I */
    public static final /* synthetic */ int f12589I = 0;

    /* JADX INFO: renamed from: A */
    public ValueAnimator f12590A;

    /* JADX INFO: renamed from: B */
    public final AnimatorSet f12591B;

    /* JADX INFO: renamed from: C */
    public PointF f12592C;

    /* JADX INFO: renamed from: D */
    public PointF f12593D;

    /* JADX INFO: renamed from: E */
    public float f12594E;

    /* JADX INFO: renamed from: F */
    public PointF f12595F;

    /* JADX INFO: renamed from: G */
    public PointF f12596G;

    /* JADX INFO: renamed from: H */
    public final SingleStateValueAnimatorWithDuration f12597H;

    /* JADX INFO: renamed from: a */
    public final WeakReference f12598a;

    /* JADX INFO: renamed from: b */
    public int f12599b;

    /* JADX INFO: renamed from: c */
    public boolean f12600c;

    /* JADX INFO: renamed from: d */
    public int f12601d;

    /* JADX INFO: renamed from: e */
    public int f12602e;

    /* JADX INFO: renamed from: f */
    public final Configuration.AiSelectVIConfiguration f12603f;

    /* JADX INFO: renamed from: g */
    public final int[] f12604g;

    /* JADX INFO: renamed from: h */
    public float f12605h;

    /* JADX INFO: renamed from: i */
    public final float f12606i;

    /* JADX INFO: renamed from: j */
    public float f12607j;

    /* JADX INFO: renamed from: k */
    public final OutLineShader f12608k;

    /* JADX INFO: renamed from: l */
    public final ColorShader f12609l;

    /* JADX INFO: renamed from: m */
    public final Paint f12610m;

    /* JADX INFO: renamed from: n */
    public final Paint f12611n;

    /* JADX INFO: renamed from: o */
    public final Paint f12612o;

    /* JADX INFO: renamed from: p */
    public final Path f12613p;

    /* JADX INFO: renamed from: q */
    public final Path f12614q;

    /* JADX INFO: renamed from: r */
    public final Path f12615r;

    /* JADX INFO: renamed from: s */
    public final Path f12616s;

    /* JADX INFO: renamed from: t */
    public final AnimatorSet f12617t;

    /* JADX INFO: renamed from: u */
    public ValueAnimator f12618u;

    /* JADX INFO: renamed from: v */
    public ValueAnimator f12619v;

    /* JADX INFO: renamed from: w */
    public ValueAnimator f12620w;

    /* JADX INFO: renamed from: x */
    public ValueAnimator f12621x;

    /* JADX INFO: renamed from: y */
    public ValueAnimator f12622y;

    /* JADX INFO: renamed from: z */
    public ValueAnimator f12623z;

    @Metadata(m14255d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000f"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/vi/renderer/OutlineRenderer$Companion;", "", "<init>", "()V", "HIDE_ANIMATION", "", "FINISH_ANIMATION", "PROCESS_ANIMATION", "FINISH_ALPHA_RENDERING", "RUNNING_ALPHA_RENDERING", "INTRO_END_X", "", "INTRO_END_Y", "INTRO_END_DISTANCE", "REFL_LIGHT_END", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(int i11) {
            this();
        }

        private Companion() {
        }
    }

    static {
        new Companion(0);
    }

    public OutlineRenderer(View view) {
        this.f12598a = new WeakReference(view);
        HashMap map = DeviceUtils.f12964a;
        int i11 = view.getResources().getConfiguration().uiMode;
        ConfigurationRepository.f12930a.getClass();
        Configuration.AiSelectVIConfiguration aiSelectVIConfigurationM6775P = ConfigurationRepository.m6266d().m6775P();
        AbstractC6405j.m14277e(aiSelectVIConfigurationM6775P, "getAiSelectVIConfiguration(...)");
        this.f12603f = aiSelectVIConfigurationM6775P;
        this.f12604g = new int[]{Color.parseColor("#8A66FF"), Color.parseColor("#FA6654"), Color.parseColor("#804D99FF"), Color.parseColor("#45E5E0")};
        this.f12605h = 0.1f;
        this.f12606i = 1.0f;
        OutLineShader outLineShader = new OutLineShader();
        this.f12608k = outLineShader;
        ColorShader colorShader = new ColorShader();
        this.f12609l = colorShader;
        Paint paint = new Paint();
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        OverlayConfigs.f12500a.getClass();
        paint.setStrokeWidth(OverlayConfigs.f12510k);
        paint.setPathEffect(new CornerPathEffect(this.f12607j));
        paint.setShader(colorShader);
        this.f12610m = paint;
        Paint paint2 = new Paint();
        paint2.setStyle(style);
        paint2.setStrokeWidth(OverlayConfigs.f12511l);
        float f11 = OverlayConfigs.f12512m;
        BlurMaskFilter.Blur blur = BlurMaskFilter.Blur.NORMAL;
        paint2.setMaskFilter(new BlurMaskFilter(f11, blur));
        paint2.setShader(outLineShader);
        this.f12611n = paint2;
        Paint paint3 = new Paint();
        paint3.setStyle(style);
        paint3.setStrokeWidth(OverlayConfigs.f12510k);
        paint3.setPathEffect(new CornerPathEffect(this.f12607j));
        paint3.setMaskFilter(new BlurMaskFilter(OverlayConfigs.f12512m, blur));
        paint3.setShader(colorShader);
        this.f12612o = paint3;
        this.f12613p = new Path();
        this.f12614q = new Path();
        this.f12615r = new Path();
        this.f12616s = new Path();
        this.f12617t = new AnimatorSet();
        this.f12591B = new AnimatorSet();
        this.f12592C = new PointF(0.0f, 0.0f);
        this.f12593D = new PointF(1.0f, 1.0f);
        this.f12594E = 1.5f;
        this.f12595F = new PointF(0.0f, 0.0f);
        this.f12596G = new PointF(0.0f, 0.0f);
        float f12 = this.f12605h;
        C5422b c5422b = new C5422b(1, this);
        long j11 = OverlayConfigs.f12518s;
        SingleStateValueAnimatorWithDuration singleStateValueAnimatorWithDuration = new SingleStateValueAnimatorWithDuration(f12, j11, new DecelerateInterpolator(), c5422b);
        singleStateValueAnimatorWithDuration.f12526f = j11;
        singleStateValueAnimatorWithDuration.f12527g = new RunnableC2794a(9);
        this.f12597H = singleStateValueAnimatorWithDuration;
        Context context = view.getContext();
        AbstractC6405j.m14277e(context, "getContext(...)");
        m6132h(context);
    }

    /* JADX INFO: renamed from: a */
    public final void m6125a(WindowInsets windowInsets) {
        Context context;
        View view = (View) this.f12598a.get();
        if (view == null || (context = view.getContext()) == null) {
            return;
        }
        RoundedCorner roundedCorner = windowInsets.getRoundedCorner(0);
        RoundedCorner roundedCorner2 = windowInsets.getRoundedCorner(3);
        float fMax = Math.max(roundedCorner != null ? roundedCorner.getRadius() : 0, roundedCorner2 != null ? roundedCorner2.getRadius() : 0);
        m6130f(fMax);
        if (SemSystemPropertiesWrapper.m6633b("ro.product.model", C2paManifestList.UNKNOWN_VALUE).contains("F761")) {
            m6130f(DimensionUtilsKt.m6136a(2.0f) + this.f12607j);
        }
        if (DeviceUtils.m6323k0(context)) {
            m6130f(DimensionUtilsKt.m6136a(20.0f));
        }
        if (fMax == 0.0f) {
            return;
        }
        float f11 = this.f12607j;
        OverlayConfigs.f12500a.getClass();
        m6130f((OverlayConfigs.f12510k / 2) + f11);
    }

    /* JADX INFO: renamed from: b */
    public final void m6126b() {
        ValueAnimator valueAnimator = this.f12618u;
        if (valueAnimator != null) {
            valueAnimator.removeAllUpdateListeners();
        }
        ValueAnimator valueAnimator2 = this.f12619v;
        if (valueAnimator2 != null) {
            valueAnimator2.removeAllUpdateListeners();
        }
        ValueAnimator valueAnimator3 = this.f12590A;
        if (valueAnimator3 != null) {
            valueAnimator3.removeAllUpdateListeners();
        }
        AnimatorSet animatorSet = this.f12617t;
        animatorSet.removeAllListeners();
        ValueAnimator valueAnimator4 = this.f12620w;
        if (valueAnimator4 != null) {
            valueAnimator4.removeAllListeners();
        }
        ValueAnimator valueAnimator5 = this.f12621x;
        if (valueAnimator5 != null) {
            valueAnimator5.removeAllListeners();
        }
        ValueAnimator valueAnimator6 = this.f12622y;
        if (valueAnimator6 != null) {
            valueAnimator6.removeAllListeners();
        }
        ValueAnimator valueAnimator7 = this.f12623z;
        if (valueAnimator7 != null) {
            valueAnimator7.removeAllListeners();
        }
        animatorSet.cancel();
        this.f12591B.cancel();
    }

    /* JADX INFO: renamed from: c */
    public final void m6127c(Canvas canvas) {
        View view;
        AbstractC6405j.m14278f(canvas, "canvas");
        if (this.f12605h == 0.0f) {
            return;
        }
        PointF pointF = this.f12595F;
        float f11 = pointF.x;
        float f12 = pointF.y;
        PointF pointF2 = this.f12596G;
        LinearGradient linearGradient = new LinearGradient(f11, f12, pointF2.x, pointF2.y, this.f12604g, (float[]) null, Shader.TileMode.CLAMP);
        float fM6136a = DimensionUtilsKt.m6136a(0.7f);
        OutLineShader outLineShader = this.f12608k;
        outLineShader.setFloatUniform("uBorderSize", fM6136a);
        outLineShader.setFloatUniform("uGlowBorderSize", DimensionUtilsKt.m6136a(0.2f));
        outLineShader.setFloatUniform("uCornerRadius", this.f12607j);
        outLineShader.setFloatUniform("uResolution", canvas.getWidth(), canvas.getHeight());
        PointF pos = this.f12593D;
        AbstractC6405j.m14278f(pos, "pos");
        outLineShader.setFloatUniform("uBottomLeftPos", pos.x, pos.y);
        PointF pos2 = this.f12592C;
        AbstractC6405j.m14278f(pos2, "pos");
        outLineShader.setFloatUniform("uTopRightPos", pos2.x, pos2.y);
        outLineShader.setFloatUniform("uReflLightDistance", this.f12594E);
        outLineShader.setIntUniform("uFinish", this.f12599b == 0 ? 0 : 1);
        int i11 = this.f12599b == 0 ? 0 : 1;
        ColorShader colorShader = this.f12609l;
        colorShader.setIntUniform("uFinish", i11);
        colorShader.setFloatUniform("uResolution", canvas.getWidth(), canvas.getHeight());
        colorShader.setInputShader("gradientShader", linearGradient);
        outLineShader.setInputShader("gradientShader", linearGradient);
        Path path = this.f12615r;
        path.reset();
        PathMeasure pathMeasure = new PathMeasure(this.f12613p, false);
        float length = pathMeasure.getLength();
        float f13 = this.f12606i;
        pathMeasure.getSegment(0.0f, length * f13, path, true);
        Path path2 = this.f12616s;
        path2.reset();
        PathMeasure pathMeasure2 = new PathMeasure(this.f12614q, false);
        pathMeasure2.getSegment(0.0f, pathMeasure2.getLength() * f13, path2, true);
        Paint paint = this.f12612o;
        canvas.drawPath(path, paint);
        Paint paint2 = this.f12611n;
        canvas.drawPath(path, paint2);
        Paint paint3 = this.f12610m;
        canvas.drawPath(path, paint3);
        canvas.drawPath(path2, paint);
        canvas.drawPath(path2, paint2);
        canvas.drawPath(path2, paint3);
        if (this.f12600c || (view = (View) this.f12598a.get()) == null) {
            return;
        }
        view.invalidate();
    }

    /* JADX INFO: renamed from: d */
    public final void m6128d() {
        if (this.f12599b != 2) {
            this.f12599b = 2;
            this.f12597H.mo6115a(0.0f);
            ValueAnimator valueAnimator = this.f12623z;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            m6129e(0.0f);
            View view = (View) this.f12598a.get();
            if (view != null) {
                view.invalidate();
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m6129e(float f11) {
        this.f12605h = f11;
        PaintUtil.f12664a.getClass();
        int iM6138a = PaintUtil.m6138a(f11);
        this.f12610m.setAlpha(iM6138a);
        this.f12611n.setAlpha(iM6138a);
        this.f12612o.setAlpha(iM6138a);
        View view = (View) this.f12598a.get();
        if (view != null) {
            view.invalidate();
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m6130f(float f11) {
        this.f12610m.setPathEffect(new CornerPathEffect(f11));
        this.f12611n.setPathEffect(new CornerPathEffect(f11));
        this.f12612o.setPathEffect(new CornerPathEffect(f11));
        View view = (View) this.f12598a.get();
        if (view != null) {
            view.invalidate();
        }
        this.f12607j = f11;
    }

    /* JADX INFO: renamed from: g */
    public final void m6131g() {
        final C6412q c6412q = new C6412q();
        c6412q.f28152a = 1.5f;
        final C6412q c6412q2 = new C6412q();
        c6412q2.f28152a = -1.5f;
        C6412q c6412q3 = new C6412q();
        float f11 = c6412q.f28152a;
        OutLineShader outLineShader = this.f12608k;
        outLineShader.setFloatUniform("uStartPoint", f11, -1.5f);
        outLineShader.setFloatUniform("uDistance", c6412q3.f28152a);
        float f12 = c6412q.f28152a;
        float f13 = c6412q2.f28152a;
        ColorShader colorShader = this.f12609l;
        colorShader.setFloatUniform("uStartPoint", f12, f13);
        colorShader.setFloatUniform("uDistance", c6412q3.f28152a);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.5f, 0.0f);
        valueAnimatorOfFloat.setInterpolator(new LinearInterpolator());
        Configuration.AiSelectVIConfiguration aiSelectVIConfiguration = this.f12603f;
        valueAnimatorOfFloat.setDuration(aiSelectVIConfiguration.m6841P());
        final int i11 = 0;
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: hi.c
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                int i12 = i11;
                C6412q c6412q4 = c6412q2;
                OutlineRenderer outlineRenderer = this;
                C6412q c6412q5 = c6412q;
                switch (i12) {
                    case 0:
                        int i13 = OutlineRenderer.f12589I;
                        float fFloatValue = ((Float) AbstractC10177l0.m19437c(valueAnimator, "animation", "null cannot be cast to non-null type kotlin.Float")).floatValue();
                        c6412q5.f28152a = fFloatValue;
                        outlineRenderer.f12608k.setFloatUniform("uStartPoint", fFloatValue, c6412q4.f28152a);
                        outlineRenderer.f12609l.setFloatUniform("uStartPoint", c6412q5.f28152a, c6412q4.f28152a);
                        View view = (View) outlineRenderer.f12598a.get();
                        if (view != null) {
                            view.invalidate();
                        }
                        break;
                    default:
                        int i14 = OutlineRenderer.f12589I;
                        float fFloatValue2 = ((Float) AbstractC10177l0.m19437c(valueAnimator, "animation", "null cannot be cast to non-null type kotlin.Float")).floatValue();
                        c6412q5.f28152a = fFloatValue2;
                        outlineRenderer.f12608k.setFloatUniform("uStartPoint", c6412q4.f28152a, fFloatValue2);
                        outlineRenderer.f12609l.setFloatUniform("uStartPoint", c6412q4.f28152a, c6412q5.f28152a);
                        View view2 = (View) outlineRenderer.f12598a.get();
                        if (view2 != null) {
                            view2.invalidate();
                        }
                        break;
                }
            }
        });
        this.f12620w = valueAnimatorOfFloat;
        valueAnimatorOfFloat.start();
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(-1.5f, 1.0f);
        valueAnimatorOfFloat2.setDuration(aiSelectVIConfiguration.m6841P());
        valueAnimatorOfFloat2.setInterpolator(new LinearInterpolator());
        final int i12 = 1;
        valueAnimatorOfFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: hi.c
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                int i13 = i12;
                C6412q c6412q4 = c6412q;
                OutlineRenderer outlineRenderer = this;
                C6412q c6412q5 = c6412q2;
                switch (i13) {
                    case 0:
                        int i14 = OutlineRenderer.f12589I;
                        float fFloatValue = ((Float) AbstractC10177l0.m19437c(valueAnimator, "animation", "null cannot be cast to non-null type kotlin.Float")).floatValue();
                        c6412q5.f28152a = fFloatValue;
                        outlineRenderer.f12608k.setFloatUniform("uStartPoint", fFloatValue, c6412q4.f28152a);
                        outlineRenderer.f12609l.setFloatUniform("uStartPoint", c6412q5.f28152a, c6412q4.f28152a);
                        View view = (View) outlineRenderer.f12598a.get();
                        if (view != null) {
                            view.invalidate();
                        }
                        break;
                    default:
                        int i15 = OutlineRenderer.f12589I;
                        float fFloatValue2 = ((Float) AbstractC10177l0.m19437c(valueAnimator, "animation", "null cannot be cast to non-null type kotlin.Float")).floatValue();
                        c6412q5.f28152a = fFloatValue2;
                        outlineRenderer.f12608k.setFloatUniform("uStartPoint", c6412q4.f28152a, fFloatValue2);
                        outlineRenderer.f12609l.setFloatUniform("uStartPoint", c6412q4.f28152a, c6412q5.f28152a);
                        View view2 = (View) outlineRenderer.f12598a.get();
                        if (view2 != null) {
                            view2.invalidate();
                        }
                        break;
                }
            }
        });
        this.f12621x = valueAnimatorOfFloat2;
        valueAnimatorOfFloat2.start();
        ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(0.1f, 1.0f);
        valueAnimatorOfFloat3.setDuration(600L);
        valueAnimatorOfFloat3.addUpdateListener(new C5424d(this, 0));
        this.f12623z = valueAnimatorOfFloat3;
        valueAnimatorOfFloat3.start();
        ValueAnimator valueAnimatorOfFloat4 = ValueAnimator.ofFloat(0.0f, 3.5f);
        valueAnimatorOfFloat4.setInterpolator(new PathInterpolator(0.0f, 0.0f, 1.0f, 1.0f));
        valueAnimatorOfFloat4.setDuration(aiSelectVIConfiguration.m6841P());
        valueAnimatorOfFloat4.addUpdateListener(new C1707a(valueAnimatorOfFloat4, c6412q3, this, 2));
        valueAnimatorOfFloat4.addListener(new Animator.AnimatorListener() { // from class: com.samsung.android.app.smartcapture.aiassist.vi.renderer.OutlineRenderer$startAnimation$lambda$3$$inlined$doOnEnd$1
            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                final OutlineRenderer outlineRenderer = this.f12624a;
                if (outlineRenderer.f12599b == 0) {
                    outlineRenderer.f12599b = 1;
                }
                if (!outlineRenderer.f12600c) {
                    AnimatorSet animatorSet = outlineRenderer.f12591B;
                    animatorSet.cancel();
                    Path path = new Path();
                    path.moveTo(0.0f, 0.0f);
                    path.lineTo(0.0f, outlineRenderer.f12602e);
                    path.lineTo(outlineRenderer.f12601d, outlineRenderer.f12602e);
                    path.lineTo(outlineRenderer.f12601d, 0.0f);
                    path.lineTo(0.0f, 0.0f);
                    Path path2 = new Path();
                    path2.moveTo(outlineRenderer.f12601d, outlineRenderer.f12602e);
                    path2.lineTo(outlineRenderer.f12601d, 0.0f);
                    path2.lineTo(0.0f, 0.0f);
                    path2.lineTo(0.0f, outlineRenderer.f12602e);
                    path2.lineTo(outlineRenderer.f12601d, outlineRenderer.f12602e);
                    PathMeasure pathMeasure = new PathMeasure(path, false);
                    ValueAnimator valueAnimatorOfFloat5 = ValueAnimator.ofFloat(0.0f, 1.0f);
                    valueAnimatorOfFloat5.setRepeatCount(-1);
                    OverlayConfigs.f12500a.getClass();
                    long j11 = OverlayConfigs.f12519t;
                    valueAnimatorOfFloat5.setDuration(j11);
                    valueAnimatorOfFloat5.setInterpolator(new LinearInterpolator());
                    valueAnimatorOfFloat5.addUpdateListener(new C5425e(pathMeasure, new float[]{0.0f, 0.0f}, new float[]{0.0f, 0.0f}, outlineRenderer, 0));
                    PathMeasure pathMeasure2 = new PathMeasure(path2, false);
                    ValueAnimator valueAnimatorOfFloat6 = ValueAnimator.ofFloat(0.0f, 1.0f);
                    valueAnimatorOfFloat6.setRepeatCount(-1);
                    valueAnimatorOfFloat6.setDuration(j11);
                    valueAnimatorOfFloat6.setInterpolator(new LinearInterpolator());
                    valueAnimatorOfFloat6.addUpdateListener(new C5425e(pathMeasure2, new float[]{0.0f, 0.0f}, new float[]{0.0f, 0.0f}, outlineRenderer, 1));
                    animatorSet.playTogether(valueAnimatorOfFloat6, valueAnimatorOfFloat5);
                    animatorSet.start();
                }
                float f14 = outlineRenderer.f12607j * 4;
                Path path3 = new Path();
                float f15 = f14 + 0.0f;
                path3.moveTo(f15, 0.0f);
                path3.cubicTo(f15, 0.0f, 0.0f, 0.0f, 0.0f, f15);
                path3.lineTo(0.0f, outlineRenderer.f12602e - f14);
                float f16 = outlineRenderer.f12602e;
                path3.cubicTo(0.0f, f16 - f14, 0.0f, f16, f14, f16);
                path3.lineTo(outlineRenderer.f12601d - f14, outlineRenderer.f12602e);
                float f17 = outlineRenderer.f12601d;
                float f18 = outlineRenderer.f12602e;
                path3.cubicTo(f17 - f14, f18, f17, f18, f17, f18 - f14);
                path3.lineTo(outlineRenderer.f12601d, f14);
                float f19 = outlineRenderer.f12601d;
                path3.cubicTo(f19, f14, f19, 0.0f, f19 - f14, 0.0f);
                path3.lineTo(f14, 0.0f);
                Path path4 = new Path();
                path4.moveTo(outlineRenderer.f12601d - f14, outlineRenderer.f12602e);
                float f21 = outlineRenderer.f12601d;
                float f22 = outlineRenderer.f12602e;
                path4.cubicTo(f21 - f14, f22, f21, f22, f21, f22 - f14);
                path4.lineTo(outlineRenderer.f12601d, f14);
                float f23 = outlineRenderer.f12601d;
                path4.cubicTo(f23, f14, f23, 0.0f, f23 - f14, 0.0f);
                path4.lineTo(f14, 0.0f);
                path4.cubicTo(f14, 0.0f, 0.0f, 0.0f, 0.0f, f14);
                path4.lineTo(0.0f, outlineRenderer.f12602e - f14);
                float f24 = outlineRenderer.f12602e;
                path4.cubicTo(0.0f, f24 - f14, 0.0f, f24, f14, f24);
                path4.lineTo(outlineRenderer.f12601d - f14, outlineRenderer.f12602e);
                PathMeasure pathMeasure3 = new PathMeasure(path3, false);
                ValueAnimator valueAnimatorOfFloat7 = ValueAnimator.ofFloat(0.0f, 1.0f);
                valueAnimatorOfFloat7.setRepeatCount(-1);
                OverlayConfigs.f12500a.getClass();
                long j12 = OverlayConfigs.f12519t;
                valueAnimatorOfFloat7.setDuration(j12);
                valueAnimatorOfFloat7.setInterpolator(new LinearInterpolator());
                valueAnimatorOfFloat7.addUpdateListener(new C5425e(pathMeasure3, new float[]{0.0f, 0.0f}, new float[]{0.0f, 0.0f}, outlineRenderer, 2));
                outlineRenderer.f12618u = valueAnimatorOfFloat7;
                PathMeasure pathMeasure4 = new PathMeasure(path4, false);
                ValueAnimator valueAnimatorOfFloat8 = ValueAnimator.ofFloat(0.0f, 1.0f);
                valueAnimatorOfFloat8.setRepeatCount(-1);
                valueAnimatorOfFloat8.setDuration(j12);
                valueAnimatorOfFloat8.setInterpolator(new LinearInterpolator());
                valueAnimatorOfFloat8.addUpdateListener(new C5425e(pathMeasure4, new float[]{0.0f, 0.0f}, new float[]{0.0f, 0.0f}, outlineRenderer, 3));
                outlineRenderer.f12619v = valueAnimatorOfFloat8;
                ValueAnimator valueAnimatorOfFloat9 = ValueAnimator.ofFloat(1.5f, 0.6f);
                valueAnimatorOfFloat9.setDuration(500L);
                valueAnimatorOfFloat9.setInterpolator(new LinearInterpolator());
                valueAnimatorOfFloat9.addUpdateListener(new C5424d(outlineRenderer, 1));
                valueAnimatorOfFloat9.addListener(new Animator.AnimatorListener() { // from class: com.samsung.android.app.smartcapture.aiassist.vi.renderer.OutlineRenderer$updateLightPos$lambda$2$$inlined$doOnEnd$1
                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationCancel(Animator animator2) {
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animator2) {
                        OutlineRenderer outlineRenderer2 = outlineRenderer;
                        if (outlineRenderer2.f12600c) {
                            return;
                        }
                        outlineRenderer2.f12617t.start();
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationRepeat(Animator animator2) {
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator animator2) {
                    }
                });
                outlineRenderer.f12590A = valueAnimatorOfFloat9;
                outlineRenderer.f12617t.playTogether(outlineRenderer.f12619v, outlineRenderer.f12618u);
                ValueAnimator valueAnimator = outlineRenderer.f12590A;
                if (valueAnimator != null) {
                    valueAnimator.start();
                }
                View view = (View) outlineRenderer.f12598a.get();
                if (view != null) {
                    view.invalidate();
                }
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
            }
        });
        this.f12622y = valueAnimatorOfFloat4;
        valueAnimatorOfFloat4.start();
    }

    /* JADX INFO: renamed from: h */
    public final void m6132h(Context context) {
        Rect rectM6336r = DeviceUtils.m6336r(context);
        this.f12601d = rectM6336r.width();
        this.f12602e = rectM6336r.height();
        float f11 = this.f12607j * 4;
        this.f12592C = new PointF(f11 + 0.0f, 0.0f);
        this.f12593D = new PointF(this.f12601d - f11, this.f12602e);
        this.f12595F = new PointF(0.0f, 0.0f);
        this.f12596G = new PointF(this.f12601d, this.f12602e);
        View view = (View) this.f12598a.get();
        if (view != null) {
            view.invalidate();
        }
        Path path = this.f12613p;
        path.reset();
        float f12 = 2;
        path.moveTo(this.f12601d - (this.f12607j * f12), 0.0f);
        path.lineTo(0.0f, 0.0f);
        path.lineTo(0.0f, this.f12602e);
        path.lineTo(this.f12607j * f12, this.f12602e);
        Path path2 = this.f12614q;
        path2.reset();
        path2.moveTo(this.f12601d - (this.f12607j * f12), 0.0f);
        path2.lineTo(this.f12601d, 0.0f);
        path2.lineTo(this.f12601d, this.f12602e);
        path2.lineTo(f12 * this.f12607j, this.f12602e);
    }
}
