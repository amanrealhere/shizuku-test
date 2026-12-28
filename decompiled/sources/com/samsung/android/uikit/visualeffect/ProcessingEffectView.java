package com.samsung.android.uikit.visualeffect;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Color;
import android.graphics.Path;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.view.animation.PathInterpolator;
import com.airbnb.lottie.LottieAnimationView;
import com.samsung.android.ocr.MOCRLang;
import com.samsung.android.sesl.token.SeslTokenTypography;
import com.samsung.android.uikit.visualeffect.surfaceeffects.ripple.MultiRippleController;
import com.samsung.android.uikit.visualeffect.surfaceeffects.ripple.MultiRippleView;
import com.samsung.android.uikit.visualeffect.surfaceeffects.ripple.RippleAnimation;
import com.samsung.android.uikit.visualeffect.surfaceeffects.ripple.RippleAnimationConfig;
import com.samsung.android.uikit.visualeffect.surfaceeffects.ripple.RippleShader;
import com.samsung.android.uikit.visualeffect.utils.DisplayUtils;
import java.util.Random;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import p021ay.AbstractC0878d0;
import p021ay.AbstractC0899k0;
import p157fv.AbstractC4891a;
import p157fv.AbstractC4894d;
import p200hv.C5479h;
import p203hy.AbstractC5528m;
import p252jy.C6237f;
import p257k3.AbstractC6317a;
import p522w9.AbstractC11267qe;
import p522w9.AbstractC11346v1;
import ru.EnumC9174a;
import su.AbstractC9534h;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 52\u00020\u00012\u00020\u0002:\u00015B\u0019\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007J\b\u0010-\u001a\u00020.H\u0016J\b\u0010/\u001a\u000200H\u0003J\b\u00101\u001a\u00020.H\u0014J\b\u00102\u001a\u00020.H\u0016J\b\u00103\u001a\u00020.H\u0017J\b\u00104\u001a\u00020.H\u0003R(\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\b\u001a\u0004\u0018\u00010\t8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\u00020\u0010X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0017\u001a\u00020\u0018X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u000e\u0010\u001d\u001a\u00020\u001eX\u0082.¢\u0006\u0002\n\u0000R$\u0010 \u001a\u00020\u001f2\u0006\u0010\b\u001a\u00020\u001f@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u001a\u0010%\u001a\u00020&X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\u000e\u0010+\u001a\u00020,X\u0082.¢\u0006\u0002\n\u0000¨\u00066"}, m14256d2 = {"Lcom/samsung/android/uikit/visualeffect/ProcessingEffectView;", "Lcom/samsung/android/uikit/visualeffect/EffectView;", "Lcom/samsung/android/uikit/visualeffect/MaskingSupportedEffectView;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "value", "Landroid/graphics/Path;", "maskPath", "getMaskPath", "()Landroid/graphics/Path;", "setMaskPath", "(Landroid/graphics/Path;)V", "processingLottieView", "Lcom/airbnb/lottie/LottieAnimationView;", "getProcessingLottieView", "()Lcom/airbnb/lottie/LottieAnimationView;", "setProcessingLottieView", "(Lcom/airbnb/lottie/LottieAnimationView;)V", "sparkleAnimationCoroutine", "Lkotlinx/coroutines/Job;", "sparkleColor", "", "getSparkleColor", "()I", "setSparkleColor", "(I)V", "sparkleController", "Lcom/samsung/android/uikit/visualeffect/surfaceeffects/ripple/MultiRippleController;", "", "sparkleInterval", "getSparkleInterval", "()J", "setSparkleInterval", "(J)V", "sparkleStrength", "", "getSparkleStrength", "()F", "setSparkleStrength", "(F)V", "sparkleView", "Lcom/samsung/android/uikit/visualeffect/surfaceeffects/ripple/MultiRippleView;", "cancelAnimation", "", "createSparkleAnimation", "Lcom/samsung/android/uikit/visualeffect/surfaceeffects/ripple/RippleAnimation;", "initView", "reset", "startAnimation", "startSparkleAnimation", "Companion", "VisualEffect-0.0.10_release"}, m14257k = 1, m14258mv = {1, 8, 0}, m14260xi = 48)
public final class ProcessingEffectView extends EffectView implements MaskingSupportedEffectView {
    public static final long SPARKLE_INTERVAL_MINIMUM = 100;
    public LottieAnimationView processingLottieView;
    private Job sparkleAnimationCoroutine;
    private int sparkleColor;
    private MultiRippleController sparkleController;
    private long sparkleInterval;
    private float sparkleStrength;
    private MultiRippleView sparkleView;

    /* JADX INFO: renamed from: com.samsung.android.uikit.visualeffect.ProcessingEffectView$startSparkleAnimation$1 */
    @Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m14256d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14257k = 3, m14258mv = {1, 8, 0}, m14260xi = 48)
    @InterfaceC9530d(m18690c = "com.samsung.android.uikit.visualeffect.ProcessingEffectView$startSparkleAnimation$1", m18691f = "ProcessingEffectView.kt", m18692l = {88, MOCRLang.NEPALI}, m18693m = "invokeSuspend")
    public static final class C31811 extends AbstractC9534h implements Function2 {
        int I$0;
        int I$1;
        Object L$0;
        int label;

        public C31811(Continuation<? super C31811> continuation) {
            super(2, continuation);
        }

        @Override // su.AbstractC9527a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ProcessingEffectView.this.new C31811(continuation);
        }

        /* JADX WARN: Code duplicated, block: B:17:0x004f  */
        /* JADX WARN: Code duplicated, block: B:19:0x0055  */
        /* JADX WARN: Code duplicated, block: B:23:0x0071  */
        /* JADX WARN: Code duplicated, block: B:25:0x0075  */
        /* JADX WARN: Code restructure failed: missing block: B:20:0x006c, code lost:
        
            if (p021ay.AbstractC0878d0.m2373o(r8, r10) == r0) goto L31;
         */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x006c -> B:22:0x006f). Please report as a decompilation issue!!! */
        @Override // su.AbstractC9527a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            ProcessingEffectView processingEffectView;
            int i11;
            int i12;
            MultiRippleController multiRippleController;
            long sparkleInterval;
            EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
            int i13 = this.label;
            if (i13 == 0) {
                AbstractC11267qe.m20542b(obj);
                if (ProcessingEffectView.this.getDuration() > 0) {
                    int duration = (int) (ProcessingEffectView.this.getDuration() / ProcessingEffectView.this.getSparkleInterval());
                    if (duration < 1) {
                        duration = 1;
                    }
                    processingEffectView = ProcessingEffectView.this;
                    i11 = 0;
                    i12 = duration;
                    if (i11 >= i12) {
                        return Unit.f28134a;
                    }
                    multiRippleController = processingEffectView.sparkleController;
                    if (multiRippleController != null) {
                        AbstractC6405j.m14283k("sparkleController");
                        throw null;
                    }
                    MultiRippleController.play$default(multiRippleController, processingEffectView.createSparkleAnimation(), null, 2, null);
                    long sparkleInterval2 = processingEffectView.getSparkleInterval();
                    this.L$0 = processingEffectView;
                    this.I$0 = i12;
                    this.I$1 = i11;
                    this.label = 1;
                }
                return enumC9174a;
            }
            if (i13 == 1) {
                i11 = this.I$1;
                i12 = this.I$0;
                processingEffectView = (ProcessingEffectView) this.L$0;
                AbstractC11267qe.m20542b(obj);
                i11++;
                if (i11 >= i12) {
                    return Unit.f28134a;
                }
                multiRippleController = processingEffectView.sparkleController;
                if (multiRippleController != null) {
                    AbstractC6405j.m14283k("sparkleController");
                    throw null;
                }
                MultiRippleController.play$default(multiRippleController, processingEffectView.createSparkleAnimation(), null, 2, null);
                long sparkleInterval3 = processingEffectView.getSparkleInterval();
                this.L$0 = processingEffectView;
                this.I$0 = i12;
                this.I$1 = i11;
                this.label = 1;
            } else {
                if (i13 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC11267qe.m20542b(obj);
            }
            do {
                MultiRippleController multiRippleController2 = ProcessingEffectView.this.sparkleController;
                if (multiRippleController2 == null) {
                    AbstractC6405j.m14283k("sparkleController");
                    throw null;
                }
                MultiRippleController.play$default(multiRippleController2, ProcessingEffectView.this.createSparkleAnimation(), null, 2, null);
                sparkleInterval = ProcessingEffectView.this.getSparkleInterval();
                this.label = 2;
            } while (AbstractC0878d0.m2373o(sparkleInterval, this) != enumC9174a);
            return enumC9174a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C31811) create(coroutineScope, continuation)).invokeSuspend(Unit.f28134a);
        }
    }

    public ProcessingEffectView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0, 4, null);
        this.sparkleColor = Color.parseColor("#FF0000");
        this.sparkleInterval = 400L;
        this.sparkleStrength = 0.45f;
        LayoutInflater.from(context).inflate(C3182R.layout.processing_effect_view, this);
        initView();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:22:0x004d  */
    /* JADX WARN: Code duplicated, block: B:24:0x0051  */
    /* JADX WARN: Code duplicated, block: B:26:0x0059  */
    /* JADX WARN: Code duplicated, block: B:29:0x0112  */
    /* JADX WARN: Code duplicated, block: B:31:0x0116  */
    public final RippleAnimation createSparkleAnimation() {
        MultiRippleView multiRippleView;
        int width;
        MultiRippleView multiRippleView2;
        float f11;
        float f12;
        MultiRippleView multiRippleView3 = this.sparkleView;
        if (multiRippleView3 == null) {
            AbstractC6405j.m14283k("sparkleView");
            throw null;
        }
        if (multiRippleView3.getWidth() <= 0) {
            multiRippleView = this.sparkleView;
            if (multiRippleView != null) {
                AbstractC6405j.m14283k("sparkleView");
                throw null;
            }
            width = multiRippleView.getWidth();
            multiRippleView2 = this.sparkleView;
            if (multiRippleView2 != null) {
                AbstractC6405j.m14283k("sparkleView");
                throw null;
            }
            Log.w("EffectView", AbstractC6317a.m14167k("wrong sparkle view size is detected. (w=", ", h=", ")", width, multiRippleView2.getHeight()));
            f11 = 0.0f;
            f12 = 0.0f;
        } else {
            MultiRippleView multiRippleView4 = this.sparkleView;
            if (multiRippleView4 == null) {
                AbstractC6405j.m14283k("sparkleView");
                throw null;
            }
            if (multiRippleView4.getHeight() <= 0) {
                multiRippleView = this.sparkleView;
                if (multiRippleView != null) {
                    AbstractC6405j.m14283k("sparkleView");
                    throw null;
                }
                width = multiRippleView.getWidth();
                multiRippleView2 = this.sparkleView;
                if (multiRippleView2 != null) {
                    AbstractC6405j.m14283k("sparkleView");
                    throw null;
                }
                Log.w("EffectView", AbstractC6317a.m14167k("wrong sparkle view size is detected. (w=", ", h=", ")", width, multiRippleView2.getHeight()));
                f11 = 0.0f;
                f12 = 0.0f;
            } else {
                Random random = new Random();
                MultiRippleView multiRippleView5 = this.sparkleView;
                if (multiRippleView5 == null) {
                    AbstractC6405j.m14283k("sparkleView");
                    throw null;
                }
                float fNextInt = random.nextInt(multiRippleView5.getWidth());
                Random random2 = new Random();
                MultiRippleView multiRippleView6 = this.sparkleView;
                if (multiRippleView6 == null) {
                    AbstractC6405j.m14283k("sparkleView");
                    throw null;
                }
                float fNextInt2 = random2.nextInt(multiRippleView6.getHeight());
                f11 = fNextInt;
                f12 = fNextInt2;
            }
        }
        DisplayUtils displayUtils = DisplayUtils.INSTANCE;
        Context context = getContext();
        AbstractC6405j.m14277e(context, "context");
        int iDpToPx = displayUtils.dpToPx(context, 250.0f);
        Context context2 = getContext();
        AbstractC6405j.m14277e(context2, "context");
        C5479h c5479h = new C5479h(iDpToPx, displayUtils.dpToPx(context2, 500.0f), 1);
        AbstractC4891a abstractC4891a = AbstractC4894d.f23327a;
        double dM20598e = AbstractC11346v1.m20598e(c5479h);
        float fHypot = (float) Math.hypot(dM20598e, dM20598e);
        return new RippleAnimation(new RippleAnimationConfig(4000L, f11, f12, new Random().nextInt(SeslTokenTypography.FontWeight.basic_token_sys_font_weight_400_regular) - 200.0f, new Random().nextInt(SeslTokenTypography.FontWeight.basic_token_sys_font_weight_400_regular) - 200.0f, 1.0f, fHypot, fHypot, getContext().getResources().getDisplayMetrics().density * 1.3f, 0, this.sparkleColor, 0, this.sparkleStrength, null, new RippleShader.FadeParams(0.0f, 0.5f, 0.15f, 0.0f, 8, null), null, true, false, new PathInterpolator(0.22f, 0.5f, 0.2f, 1.0f)));
    }

    private final void startSparkleAnimation() {
        C6237f c6237f = AbstractC0899k0.f3948a;
        this.sparkleAnimationCoroutine = AbstractC0878d0.m2345C(AbstractC0878d0.m2361c(AbstractC5528m.f25392a), null, null, new C31811(null), 3);
        MultiRippleView multiRippleView = this.sparkleView;
        if (multiRippleView == null) {
            AbstractC6405j.m14283k("sparkleView");
            throw null;
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(multiRippleView, "alpha", 1.0f);
        objectAnimatorOfFloat.setDuration(100L);
        objectAnimatorOfFloat.setInterpolator(new LinearInterpolator());
        objectAnimatorOfFloat.start();
    }

    @Override // com.samsung.android.uikit.visualeffect.EffectView
    public void cancelAnimation() {
        Job job;
        Job job2 = this.sparkleAnimationCoroutine;
        if (job2 != null && job2.mo2415a() && (job = this.sparkleAnimationCoroutine) != null) {
            job.mo2419e(null);
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(getProcessingLottieView(), "alpha", 0.0f);
        objectAnimatorOfFloat.setDuration(100L);
        objectAnimatorOfFloat.setInterpolator(new LinearInterpolator());
        objectAnimatorOfFloat.start();
        MultiRippleView multiRippleView = this.sparkleView;
        if (multiRippleView == null) {
            AbstractC6405j.m14283k("sparkleView");
            throw null;
        }
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(multiRippleView, "alpha", 0.0f);
        objectAnimatorOfFloat2.setDuration(100L);
        objectAnimatorOfFloat2.setInterpolator(new LinearInterpolator());
        objectAnimatorOfFloat2.start();
        super.cancelAnimation();
    }

    @Override // com.samsung.android.uikit.visualeffect.MaskingSupportedEffectView
    public Path getMaskPath() {
        MultiRippleView multiRippleView = this.sparkleView;
        if (multiRippleView != null) {
            return multiRippleView.getMaskPath();
        }
        AbstractC6405j.m14283k("sparkleView");
        throw null;
    }

    public final LottieAnimationView getProcessingLottieView() {
        LottieAnimationView lottieAnimationView = this.processingLottieView;
        if (lottieAnimationView != null) {
            return lottieAnimationView;
        }
        AbstractC6405j.m14283k("processingLottieView");
        throw null;
    }

    public final int getSparkleColor() {
        return this.sparkleColor;
    }

    public final long getSparkleInterval() {
        return this.sparkleInterval;
    }

    public final float getSparkleStrength() {
        return this.sparkleStrength;
    }

    @Override // com.samsung.android.uikit.visualeffect.EffectView
    public void initView() {
        View viewFindViewById = findViewById(C3182R.id.sparkle_view);
        AbstractC6405j.m14277e(viewFindViewById, "findViewById(R.id.sparkle_view)");
        this.sparkleView = (MultiRippleView) viewFindViewById;
        MultiRippleView multiRippleView = this.sparkleView;
        if (multiRippleView == null) {
            AbstractC6405j.m14283k("sparkleView");
            throw null;
        }
        this.sparkleController = new MultiRippleController(multiRippleView);
        View viewFindViewById2 = findViewById(C3182R.id.lottie_view);
        AbstractC6405j.m14277e(viewFindViewById2, "findViewById(R.id.lottie_view)");
        setProcessingLottieView((LottieAnimationView) viewFindViewById2);
    }

    @Override // com.samsung.android.uikit.visualeffect.EffectView
    public void reset() {
        MultiRippleView multiRippleView = this.sparkleView;
        if (multiRippleView == null) {
            AbstractC6405j.m14283k("sparkleView");
            throw null;
        }
        multiRippleView.setAlpha(0.0f);
        getProcessingLottieView().setAlpha(0.0f);
    }

    @Override // com.samsung.android.uikit.visualeffect.MaskingSupportedEffectView
    public void setMaskPath(Path path) {
        MultiRippleView multiRippleView = this.sparkleView;
        if (multiRippleView != null) {
            multiRippleView.setMaskPath(path);
        } else {
            AbstractC6405j.m14283k("sparkleView");
            throw null;
        }
    }

    public final void setProcessingLottieView(LottieAnimationView lottieAnimationView) {
        AbstractC6405j.m14278f(lottieAnimationView, "<set-?>");
        this.processingLottieView = lottieAnimationView;
    }

    public final void setSparkleColor(int i11) {
        this.sparkleColor = i11;
    }

    public final void setSparkleInterval(long j11) {
        if (j11 <= 100) {
            Log.e("EffectView", "interval is too low. minimum supported interval is 100");
        }
        if (j11 < 100) {
            j11 = 100;
        }
        this.sparkleInterval = j11;
    }

    public final void setSparkleStrength(float f11) {
        this.sparkleStrength = f11;
    }

    @Override // com.samsung.android.uikit.visualeffect.EffectView
    public void startAnimation() {
        super.startAnimation();
        startSparkleAnimation();
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(getProcessingLottieView(), "alpha", 1.0f);
        objectAnimatorOfFloat.setDuration(100L);
        objectAnimatorOfFloat.setInterpolator(new LinearInterpolator());
        objectAnimatorOfFloat.start();
    }
}
