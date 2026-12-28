package com.samsung.android.sesl.visualeffect;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Color;
import android.graphics.Path;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.animation.LinearInterpolator;
import android.view.animation.PathInterpolator;
import com.airbnb.lottie.LottieAnimationView;
import com.samsung.android.sesl.token.SeslTokenTypography;
import com.samsung.android.sesl.visualeffect.surfaceeffects.ripple.MultiRippleController;
import com.samsung.android.sesl.visualeffect.surfaceeffects.ripple.MultiRippleView;
import com.samsung.android.sesl.visualeffect.surfaceeffects.ripple.RippleAnimation;
import com.samsung.android.sesl.visualeffect.surfaceeffects.ripple.RippleAnimationConfig;
import com.samsung.android.sesl.visualeffect.surfaceeffects.ripple.RippleShader;
import com.samsung.android.sesl.visualeffect.utils.DisplayUtils;
import java.util.Random;
import java.util.function.Consumer;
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
@Metadata(m14255d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 H2\u00020\u00012\u00020\u0002:\u0001HB\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\b\u0010@\u001a\u00020AH\u0014J\b\u0010B\u001a\u00020AH\u0017J\b\u0010C\u001a\u00020AH\u0003J\b\u0010D\u001a\u00020EH\u0003J\b\u0010F\u001a\u00020AH\u0016J\b\u0010G\u001a\u00020AH\u0016R\u000e\u0010\t\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082.¢\u0006\u0002\n\u0000R\u001a\u0010\r\u001a\u00020\u000eX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0015\u001a\u00020\u0016X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR$\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001b\u001a\u00020\u001c@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u001a\u0010\"\u001a\u00020#X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\u001a\u0010(\u001a\u00020#X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010%\"\u0004\b*\u0010'R\u001a\u0010+\u001a\u00020\u001cX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010\u001f\"\u0004\b-\u0010!R\u001e\u0010.\u001a\u00020/8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b0\u00101\"\u0004\b2\u00103R4\u00105\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u0001042\u000e\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u000104@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b6\u00107\"\u0004\b8\u00109R(\u0010;\u001a\u0004\u0018\u00010:2\b\u0010\u001b\u001a\u0004\u0018\u00010:8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?¨\u0006I"}, m14256d2 = {"Lcom/samsung/android/sesl/visualeffect/ProcessingEffectView;", "Lcom/samsung/android/sesl/visualeffect/EffectView;", "Lcom/samsung/android/sesl/visualeffect/MaskingSupportedEffectView;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "sparkleView", "Lcom/samsung/android/sesl/visualeffect/surfaceeffects/ripple/MultiRippleView;", "sparkleController", "Lcom/samsung/android/sesl/visualeffect/surfaceeffects/ripple/MultiRippleController;", "processingLottieView", "Lcom/airbnb/lottie/LottieAnimationView;", "getProcessingLottieView", "()Lcom/airbnb/lottie/LottieAnimationView;", "setProcessingLottieView", "(Lcom/airbnb/lottie/LottieAnimationView;)V", "sparkleAnimationCoroutine", "Lkotlinx/coroutines/Job;", "sparkleColor", "", "getSparkleColor", "()I", "setSparkleColor", "(I)V", "value", "", "sparkleInterval", "getSparkleInterval", "()J", "setSparkleInterval", "(J)V", "sparkleStrength", "", "getSparkleStrength", "()F", "setSparkleStrength", "(F)V", "sparkleSizeScale", "getSparkleSizeScale", "setSparkleSizeScale", "sparkleDuration", "getSparkleDuration", "setSparkleDuration", "sparkleFadeParams", "Lcom/samsung/android/sesl/visualeffect/surfaceeffects/ripple/RippleShader$FadeParams;", "getSparkleFadeParams", "()Lcom/samsung/android/sesl/visualeffect/surfaceeffects/ripple/RippleShader$FadeParams;", "setSparkleFadeParams", "(Lcom/samsung/android/sesl/visualeffect/surfaceeffects/ripple/RippleShader$FadeParams;)V", "Ljava/util/function/Consumer;", "onSparkleCountUpdatedListener", "getOnSparkleCountUpdatedListener", "()Ljava/util/function/Consumer;", "setOnSparkleCountUpdatedListener", "(Ljava/util/function/Consumer;)V", "Landroid/graphics/Path;", "maskPath", "getMaskPath", "()Landroid/graphics/Path;", "setMaskPath", "(Landroid/graphics/Path;)V", "initView", "", "startAnimation", "startSparkleAnimation", "createSparkleAnimation", "Lcom/samsung/android/sesl/visualeffect/surfaceeffects/ripple/RippleAnimation;", "cancelAnimation", "reset", "Companion", "sesl-visualeffect-INTERNAL-2.1.10_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final class ProcessingEffectView extends EffectView implements MaskingSupportedEffectView {
    public static final long SPARKLE_DEFAULT_DURATION = 3100;
    public static final long SPARKLE_DEFAULT_INTERVAL = 470;
    public static final float SPARKLE_DEFAULT_SCALE = 1.0f;
    public static final float SPARKLE_DEFAULT_STRENGTH = 0.45f;
    public static final long SPARKLE_INTERVAL_MINIMUM = 100;
    private Consumer<Integer> onSparkleCountUpdatedListener;
    public LottieAnimationView processingLottieView;
    private Job sparkleAnimationCoroutine;
    private int sparkleColor;
    private MultiRippleController sparkleController;
    private long sparkleDuration;
    private RippleShader.FadeParams sparkleFadeParams;
    private long sparkleInterval;
    private float sparkleSizeScale;
    private float sparkleStrength;
    private MultiRippleView sparkleView;

    /* JADX INFO: renamed from: com.samsung.android.sesl.visualeffect.ProcessingEffectView$startSparkleAnimation$1 */
    @Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14257k = 3, m14258mv = {2, 0, 0}, m14260xi = 48)
    @InterfaceC9530d(m18690c = "com.samsung.android.sesl.visualeffect.ProcessingEffectView$startSparkleAnimation$1", m18691f = "ProcessingEffectView.kt", m18692l = {106, 111}, m18693m = "invokeSuspend")
    public static final class C30891 extends AbstractC9534h implements Function2 {
        int I$0;
        int I$1;
        Object L$0;
        int label;

        public C30891(Continuation<? super C30891> continuation) {
            super(2, continuation);
        }

        @Override // su.AbstractC9527a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ProcessingEffectView.this.new C30891(continuation);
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
            return ((C30891) create(coroutineScope, continuation)).invokeSuspend(Unit.f28134a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProcessingEffectView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0, 4, null);
        AbstractC6405j.m14278f(context, "context");
        this.sparkleColor = Color.parseColor("#FF0000");
        this.sparkleInterval = 470L;
        this.sparkleStrength = 0.45f;
        this.sparkleSizeScale = 1.0f;
        this.sparkleDuration = SPARKLE_DEFAULT_DURATION;
        this.sparkleFadeParams = new RippleShader.FadeParams(0.0f, 0.5f, 0.15f, 0.0f, 8, null);
        LayoutInflater.from(context).inflate(C3090R.layout.processing_effect_view, this);
        initView();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:22:0x004d  */
    /* JADX WARN: Code duplicated, block: B:24:0x0051  */
    /* JADX WARN: Code duplicated, block: B:26:0x0059  */
    /* JADX WARN: Code duplicated, block: B:29:0x0114  */
    /* JADX WARN: Code duplicated, block: B:31:0x0118  */
    public final RippleAnimation createSparkleAnimation() {
        MultiRippleView multiRippleView;
        int width;
        MultiRippleView multiRippleView2;
        float f11;
        float fNextInt;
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
            fNextInt = 0.0f;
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
                fNextInt = 0.0f;
            } else {
                Random random = new Random();
                MultiRippleView multiRippleView5 = this.sparkleView;
                if (multiRippleView5 == null) {
                    AbstractC6405j.m14283k("sparkleView");
                    throw null;
                }
                float fNextInt2 = random.nextInt(multiRippleView5.getWidth());
                Random random2 = new Random();
                MultiRippleView multiRippleView6 = this.sparkleView;
                if (multiRippleView6 == null) {
                    AbstractC6405j.m14283k("sparkleView");
                    throw null;
                }
                f11 = fNextInt2;
                fNextInt = random2.nextInt(multiRippleView6.getHeight());
            }
        }
        DisplayUtils displayUtils = DisplayUtils.INSTANCE;
        Context context = getContext();
        AbstractC6405j.m14277e(context, "getContext(...)");
        int iDpToPx = displayUtils.dpToPx(context, 250.0f);
        Context context2 = getContext();
        AbstractC6405j.m14277e(context2, "getContext(...)");
        C5479h c5479h = new C5479h(iDpToPx, displayUtils.dpToPx(context2, 500.0f), 1);
        AbstractC4891a abstractC4891a = AbstractC4894d.f23327a;
        double dM20598e = AbstractC11346v1.m20598e(c5479h);
        float fHypot = (float) Math.hypot(dM20598e, dM20598e);
        return new RippleAnimation(new RippleAnimationConfig(getRequestedEffectFrameRate(), this.sparkleDuration, f11, fNextInt, new Random().nextInt(SeslTokenTypography.FontWeight.basic_token_sys_font_weight_400_regular) - 200.0f, new Random().nextInt(SeslTokenTypography.FontWeight.basic_token_sys_font_weight_400_regular) - 200.0f, this.sparkleSizeScale, fHypot, fHypot, 1.3f * getContext().getResources().getDisplayMetrics().density, 0, this.sparkleColor, 0, this.sparkleStrength, null, this.sparkleFadeParams, null, false, false, new PathInterpolator(0.22f, 0.5f, 0.2f, 1.0f), true));
    }

    private final void startSparkleAnimation() {
        C6237f c6237f = AbstractC0899k0.f3948a;
        this.sparkleAnimationCoroutine = AbstractC0878d0.m2345C(AbstractC0878d0.m2361c(AbstractC5528m.f25392a), null, null, new C30891(null), 3);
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

    @Override // com.samsung.android.sesl.visualeffect.EffectView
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

    @Override // com.samsung.android.sesl.visualeffect.MaskingSupportedEffectView
    public Path getMaskPath() {
        MultiRippleView multiRippleView = this.sparkleView;
        if (multiRippleView != null) {
            return multiRippleView.getMaskPath();
        }
        AbstractC6405j.m14283k("sparkleView");
        throw null;
    }

    public final Consumer<Integer> getOnSparkleCountUpdatedListener() {
        return this.onSparkleCountUpdatedListener;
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

    public final long getSparkleDuration() {
        return this.sparkleDuration;
    }

    public final RippleShader.FadeParams getSparkleFadeParams() {
        return this.sparkleFadeParams;
    }

    public final long getSparkleInterval() {
        return this.sparkleInterval;
    }

    public final float getSparkleSizeScale() {
        return this.sparkleSizeScale;
    }

    public final float getSparkleStrength() {
        return this.sparkleStrength;
    }

    @Override // com.samsung.android.sesl.visualeffect.EffectView
    public void initView() {
        this.sparkleView = (MultiRippleView) findViewById(C3090R.id.sparkle_view);
        MultiRippleView multiRippleView = this.sparkleView;
        if (multiRippleView == null) {
            AbstractC6405j.m14283k("sparkleView");
            throw null;
        }
        this.sparkleController = new MultiRippleController(multiRippleView);
        setProcessingLottieView((LottieAnimationView) findViewById(C3090R.id.lottie_view));
    }

    @Override // com.samsung.android.sesl.visualeffect.EffectView
    public void reset() {
        MultiRippleView multiRippleView = this.sparkleView;
        if (multiRippleView == null) {
            AbstractC6405j.m14283k("sparkleView");
            throw null;
        }
        multiRippleView.setAlpha(0.0f);
        getProcessingLottieView().setAlpha(0.0f);
    }

    @Override // com.samsung.android.sesl.visualeffect.MaskingSupportedEffectView
    public void setMaskPath(Path path) {
        MultiRippleView multiRippleView = this.sparkleView;
        if (multiRippleView != null) {
            multiRippleView.setMaskPath(path);
        } else {
            AbstractC6405j.m14283k("sparkleView");
            throw null;
        }
    }

    public final void setOnSparkleCountUpdatedListener(Consumer<Integer> consumer) {
        MultiRippleView multiRippleView = this.sparkleView;
        if (multiRippleView == null) {
            AbstractC6405j.m14283k("sparkleView");
            throw null;
        }
        multiRippleView.setAnimationCountChangeListener(consumer);
        this.onSparkleCountUpdatedListener = consumer;
    }

    public final void setProcessingLottieView(LottieAnimationView lottieAnimationView) {
        AbstractC6405j.m14278f(lottieAnimationView, "<set-?>");
        this.processingLottieView = lottieAnimationView;
    }

    public final void setSparkleColor(int i11) {
        this.sparkleColor = i11;
    }

    public final void setSparkleDuration(long j11) {
        this.sparkleDuration = j11;
    }

    public final void setSparkleFadeParams(RippleShader.FadeParams fadeParams) {
        AbstractC6405j.m14278f(fadeParams, "<set-?>");
        this.sparkleFadeParams = fadeParams;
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

    public final void setSparkleSizeScale(float f11) {
        this.sparkleSizeScale = f11;
    }

    public final void setSparkleStrength(float f11) {
        this.sparkleStrength = f11;
    }

    @Override // com.samsung.android.sesl.visualeffect.EffectView
    public void startAnimation() {
        super.startAnimation();
        startSparkleAnimation();
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(getProcessingLottieView(), "alpha", 1.0f);
        objectAnimatorOfFloat.setDuration(100L);
        objectAnimatorOfFloat.setInterpolator(new LinearInterpolator());
        objectAnimatorOfFloat.start();
    }
}
