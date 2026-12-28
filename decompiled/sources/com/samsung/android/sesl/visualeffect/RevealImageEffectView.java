package com.samsung.android.sesl.visualeffect;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.RenderEffect;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.animation.Interpolator;
import android.view.animation.PathInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.fragment.app.C0436e0;
import androidx.room.C0624a0;
import com.samsung.android.sesl.visualeffect.surfaceeffects.circularreveal.CircularRevealShader;
import com.samsung.android.sesl.visualeffect.surfaceeffects.roundedrectreveal.RoundedRectRevealShader;
import com.samsung.android.sesl.visualeffect.utils.EffectFrameRateHelper;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.AbstractC6405j;
import p474u9.AbstractC10177l0;
import p545x9.AbstractC11664aa;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\b\u0018\u0000 32\u00020\u0001:\u000234B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010,\u001a\u00020-H\u0014J\b\u0010.\u001a\u00020-H\u0017J\b\u0010/\u001a\u00020-H\u0003J\b\u00100\u001a\u00020-H\u0003J\b\u00101\u001a\u00020-H\u0016J\b\u00102\u001a\u00020-H\u0017R\u0010\u0010\b\u001a\u00020\t8\u0002X\u0083\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u00020\u000b8\u0002X\u0083\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u000e\u001a\u00020\u000fX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0014\u001a\u00020\u000fX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0011\"\u0004\b\u0016\u0010\u0013R\u001a\u0010\u0017\u001a\u00020\u0018X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001a\u0010\u001d\u001a\u00020\u0018X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001a\"\u0004\b\u001f\u0010\u001cR\u001a\u0010 \u001a\u00020!X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u001a\u0010&\u001a\u00020'X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+¨\u00065"}, m14256d2 = {"Lcom/samsung/android/sesl/visualeffect/RevealImageEffectView;", "Lcom/samsung/android/sesl/visualeffect/EffectView;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "revealShader", "Lcom/samsung/android/sesl/visualeffect/surfaceeffects/circularreveal/CircularRevealShader;", "revealShaderRoundedRect", "Lcom/samsung/android/sesl/visualeffect/surfaceeffects/roundedrectreveal/RoundedRectRevealShader;", "animation", "Landroid/animation/ValueAnimator;", "mainImageContainer", "Landroid/widget/FrameLayout;", "getMainImageContainer", "()Landroid/widget/FrameLayout;", "setMainImageContainer", "(Landroid/widget/FrameLayout;)V", "subImageContainer", "getSubImageContainer", "setSubImageContainer", "mainImage", "Landroid/widget/ImageView;", "getMainImage", "()Landroid/widget/ImageView;", "setMainImage", "(Landroid/widget/ImageView;)V", "subImage", "getSubImage", "setSubImage", "shape", "Lcom/samsung/android/sesl/visualeffect/RevealImageEffectView$Shape;", "getShape", "()Lcom/samsung/android/sesl/visualeffect/RevealImageEffectView$Shape;", "setShape", "(Lcom/samsung/android/sesl/visualeffect/RevealImageEffectView$Shape;)V", "interpolator", "Landroid/view/animation/Interpolator;", "getInterpolator", "()Landroid/view/animation/Interpolator;", "setInterpolator", "(Landroid/view/animation/Interpolator;)V", "initView", "", "startAnimation", "startCircularAnimation", "startRoundRectAnimation", "cancelAnimation", "reset", "Companion", "Shape", "sesl-visualeffect-INTERNAL-2.1.10_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final class RevealImageEffectView extends EffectView {
    public static final long DEFAULT_REVEAL_DURATION_MS = 2000;
    private ValueAnimator animation;
    private Interpolator interpolator;
    public ImageView mainImage;
    public FrameLayout mainImageContainer;
    private final CircularRevealShader revealShader;
    private final RoundedRectRevealShader revealShaderRoundedRect;
    private Shape shape;
    public ImageView subImage;
    public FrameLayout subImageContainer;

    @Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m14256d2 = {"Lcom/samsung/android/sesl/visualeffect/RevealImageEffectView$Shape;", "", "<init>", "(Ljava/lang/String;I)V", "Circular", "RoundRect", "sesl-visualeffect-INTERNAL-2.1.10_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public enum Shape {
        Circular,
        RoundRect;

        private static final /* synthetic */ EnumEntries $ENTRIES = AbstractC11664aa.m20951a(values());

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }
    }

    @Metadata(m14257k = 3, m14258mv = {2, 0, 0}, m14260xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Shape.values().length];
            try {
                iArr[Shape.Circular.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Shape.RoundRect.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RevealImageEffectView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0, 4, null);
        AbstractC6405j.m14278f(context, "context");
        this.revealShader = new CircularRevealShader();
        this.revealShaderRoundedRect = new RoundedRectRevealShader();
        this.shape = Shape.Circular;
        this.interpolator = new PathInterpolator(0.22f, 0.5f, 0.2f, 1.0f);
        setDuration(2000L);
        LayoutInflater.from(context).inflate(C3090R.layout.reveal_effect_view, this);
        initView();
    }

    private final void startCircularAnimation() {
        CircularRevealShader circularRevealShader = this.revealShader;
        circularRevealShader.setCenter(getWidth() * 0.5f, getHeight() * 0.5f);
        circularRevealShader.setBlur(1.0f);
        getMainImageContainer().bringToFront();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(getDuration());
        valueAnimatorOfFloat.setInterpolator(this.interpolator);
        C3091a c3091a = new C3091a(this, 0);
        Float fM9315xfc4e826a = getRequestedEffectFrameRate();
        if (fM9315xfc4e826a != null) {
            float fFloatValue = fM9315xfc4e826a.floatValue();
            if (EffectFrameRateHelper.INSTANCE.isViewFrameRateUpdateAvailable()) {
                valueAnimatorOfFloat.addUpdateListener(c3091a);
            } else {
                valueAnimatorOfFloat.addUpdateListener(new EffectFrameRateHelper.FrameRateAnimatorUpdateListener(fFloatValue, new C0624a0(11, c3091a)));
            }
        } else {
            valueAnimatorOfFloat.addUpdateListener(c3091a);
        }
        valueAnimatorOfFloat.start();
        this.animation = valueAnimatorOfFloat;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void startCircularAnimation$lambda$4$lambda$1(RevealImageEffectView revealImageEffectView, ValueAnimator valueAnimator) {
        float fFloatValue = ((Float) AbstractC10177l0.m19437c(valueAnimator, "it", "null cannot be cast to non-null type kotlin.Float")).floatValue();
        CircularRevealShader circularRevealShader = revealImageEffectView.revealShader;
        int width = revealImageEffectView.getWidth();
        int height = revealImageEffectView.getHeight();
        if (width < height) {
            width = height;
        }
        circularRevealShader.setRadius(width * fFloatValue);
        revealImageEffectView.getMainImage().setRenderEffect(RenderEffect.createRuntimeShaderEffect(revealImageEffectView.revealShader, "in_src"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit startCircularAnimation$lambda$4$lambda$3$lambda$2(ValueAnimator.AnimatorUpdateListener animatorUpdateListener, ValueAnimator animator) {
        AbstractC6405j.m14278f(animator, "animator");
        animatorUpdateListener.onAnimationUpdate(animator);
        return Unit.f28134a;
    }

    private final void startRoundRectAnimation() {
        RoundedRectRevealShader roundedRectRevealShader = this.revealShaderRoundedRect;
        roundedRectRevealShader.setCenter(getWidth() * 0.5f, getHeight() * 0.5f);
        roundedRectRevealShader.setBlur(1.0f);
        roundedRectRevealShader.setScreenRadio(getWidth() / getHeight());
        getMainImageContainer().bringToFront();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(getDuration());
        valueAnimatorOfFloat.setInterpolator(this.interpolator);
        C3091a c3091a = new C3091a(this, 1);
        Float fM9315xfc4e826a = getRequestedEffectFrameRate();
        if (fM9315xfc4e826a != null) {
            float fFloatValue = fM9315xfc4e826a.floatValue();
            if (EffectFrameRateHelper.INSTANCE.isViewFrameRateUpdateAvailable()) {
                valueAnimatorOfFloat.addUpdateListener(c3091a);
            } else {
                valueAnimatorOfFloat.addUpdateListener(new EffectFrameRateHelper.FrameRateAnimatorUpdateListener(fFloatValue, new C0624a0(12, c3091a)));
            }
        }
        valueAnimatorOfFloat.start();
        this.animation = valueAnimatorOfFloat;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void startRoundRectAnimation$lambda$9$lambda$6(RevealImageEffectView revealImageEffectView, ValueAnimator valueAnimator) {
        float fFloatValue = ((Float) AbstractC10177l0.m19437c(valueAnimator, "it", "null cannot be cast to non-null type kotlin.Float")).floatValue();
        RoundedRectRevealShader roundedRectRevealShader = revealImageEffectView.revealShaderRoundedRect;
        int width = revealImageEffectView.getWidth();
        int height = revealImageEffectView.getHeight();
        if (width < height) {
            width = height;
        }
        roundedRectRevealShader.setRadius(width * fFloatValue);
        RoundedRectRevealShader roundedRectRevealShader2 = revealImageEffectView.revealShaderRoundedRect;
        int width2 = revealImageEffectView.getWidth();
        int height2 = revealImageEffectView.getHeight();
        if (width2 < height2) {
            width2 = height2;
        }
        roundedRectRevealShader2.setCornerRadius(width2 * 0.35f * fFloatValue);
        revealImageEffectView.getMainImage().setRenderEffect(RenderEffect.createRuntimeShaderEffect(revealImageEffectView.revealShaderRoundedRect, "in_src"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit startRoundRectAnimation$lambda$9$lambda$8$lambda$7(ValueAnimator.AnimatorUpdateListener animatorUpdateListener, ValueAnimator animator) {
        AbstractC6405j.m14278f(animator, "animator");
        animatorUpdateListener.onAnimationUpdate(animator);
        return Unit.f28134a;
    }

    @Override // com.samsung.android.sesl.visualeffect.EffectView
    public void cancelAnimation() {
        ValueAnimator valueAnimator = this.animation;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        super.cancelAnimation();
    }

    public final Interpolator getInterpolator() {
        return this.interpolator;
    }

    public final ImageView getMainImage() {
        ImageView imageView = this.mainImage;
        if (imageView != null) {
            return imageView;
        }
        AbstractC6405j.m14283k("mainImage");
        throw null;
    }

    public final FrameLayout getMainImageContainer() {
        FrameLayout frameLayout = this.mainImageContainer;
        if (frameLayout != null) {
            return frameLayout;
        }
        AbstractC6405j.m14283k("mainImageContainer");
        throw null;
    }

    public final Shape getShape() {
        return this.shape;
    }

    public final ImageView getSubImage() {
        ImageView imageView = this.subImage;
        if (imageView != null) {
            return imageView;
        }
        AbstractC6405j.m14283k("subImage");
        throw null;
    }

    public final FrameLayout getSubImageContainer() {
        FrameLayout frameLayout = this.subImageContainer;
        if (frameLayout != null) {
            return frameLayout;
        }
        AbstractC6405j.m14283k("subImageContainer");
        throw null;
    }

    @Override // com.samsung.android.sesl.visualeffect.EffectView
    public void initView() {
        setMainImageContainer((FrameLayout) findViewById(C3090R.id.main_image_view_container));
        setMainImage((ImageView) findViewById(C3090R.id.main_image_view));
        setSubImageContainer((FrameLayout) findViewById(C3090R.id.sub_image_view_container));
        setSubImage((ImageView) findViewById(C3090R.id.sub_image_view));
    }

    @Override // com.samsung.android.sesl.visualeffect.EffectView
    public void reset() {
        getMainImageContainer().bringToFront();
        getMainImage().setRenderEffect(null);
    }

    public final void setInterpolator(Interpolator interpolator) {
        AbstractC6405j.m14278f(interpolator, "<set-?>");
        this.interpolator = interpolator;
    }

    public final void setMainImage(ImageView imageView) {
        AbstractC6405j.m14278f(imageView, "<set-?>");
        this.mainImage = imageView;
    }

    public final void setMainImageContainer(FrameLayout frameLayout) {
        AbstractC6405j.m14278f(frameLayout, "<set-?>");
        this.mainImageContainer = frameLayout;
    }

    public final void setShape(Shape shape) {
        AbstractC6405j.m14278f(shape, "<set-?>");
        this.shape = shape;
    }

    public final void setSubImage(ImageView imageView) {
        AbstractC6405j.m14278f(imageView, "<set-?>");
        this.subImage = imageView;
    }

    public final void setSubImageContainer(FrameLayout frameLayout) {
        AbstractC6405j.m14278f(frameLayout, "<set-?>");
        this.subImageContainer = frameLayout;
    }

    @Override // com.samsung.android.sesl.visualeffect.EffectView
    public void startAnimation() {
        super.startAnimation();
        reset();
        int i11 = WhenMappings.$EnumSwitchMapping$0[this.shape.ordinal()];
        if (i11 == 1) {
            startCircularAnimation();
        } else {
            if (i11 != 2) {
                throw new C0436e0(7);
            }
            startRoundRectAnimation();
        }
    }
}
