package com.samsung.android.uikit.visualeffect;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.RenderEffect;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.samsung.android.uikit.visualeffect.surfaceeffects.circularreveal.CircularRevealShader;
import com.samsung.android.uikit.visualeffect.surfaceeffects.roundedrectreveal.RoundedRectRevealShader;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u00012B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\b\u0010+\u001a\u00020,H\u0016J\b\u0010-\u001a\u00020,H\u0014J\b\u0010.\u001a\u00020,H\u0017J\b\u0010/\u001a\u00020,H\u0017J\b\u00100\u001a\u00020,H\u0003J\b\u00101\u001a\u00020,H\u0003R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\u00020\u0010X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0015\u001a\u00020\u0016X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u0010\u0010\u001b\u001a\u00020\u001c8\u0002X\u0083\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u001d\u001a\u00020\u001e8\u0002X\u0083\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u001f\u001a\u00020 X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u001a\u0010%\u001a\u00020\u0010X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\u0012\"\u0004\b'\u0010\u0014R\u001a\u0010(\u001a\u00020\u0016X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010\u0018\"\u0004\b*\u0010\u001a¨\u00063"}, m14256d2 = {"Lcom/samsung/android/uikit/visualeffect/RevealImageEffectView;", "Lcom/samsung/android/uikit/visualeffect/EffectView;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "animation", "Landroid/animation/ValueAnimator;", "interpolator", "Landroid/view/animation/Interpolator;", "getInterpolator", "()Landroid/view/animation/Interpolator;", "setInterpolator", "(Landroid/view/animation/Interpolator;)V", "mainImage", "Landroid/widget/ImageView;", "getMainImage", "()Landroid/widget/ImageView;", "setMainImage", "(Landroid/widget/ImageView;)V", "mainImageContainer", "Landroid/widget/FrameLayout;", "getMainImageContainer", "()Landroid/widget/FrameLayout;", "setMainImageContainer", "(Landroid/widget/FrameLayout;)V", "revealShader", "Lcom/samsung/android/uikit/visualeffect/surfaceeffects/circularreveal/CircularRevealShader;", "revealShaderRoundedRect", "Lcom/samsung/android/uikit/visualeffect/surfaceeffects/roundedrectreveal/RoundedRectRevealShader;", "shape", "Lcom/samsung/android/uikit/visualeffect/RevealImageEffectView$Shape;", "getShape", "()Lcom/samsung/android/uikit/visualeffect/RevealImageEffectView$Shape;", "setShape", "(Lcom/samsung/android/uikit/visualeffect/RevealImageEffectView$Shape;)V", "subImage", "getSubImage", "setSubImage", "subImageContainer", "getSubImageContainer", "setSubImageContainer", "cancelAnimation", "", "initView", "reset", "startAnimation", "startCircularAnimation", "startRoundRectAnimation", "Shape", "VisualEffect-0.0.10_release"}, m14257k = 1, m14258mv = {1, 8, 0}, m14260xi = 48)
public final class RevealImageEffectView extends EffectView {
    private ValueAnimator animation;
    private Interpolator interpolator;
    public ImageView mainImage;
    public FrameLayout mainImageContainer;
    private final CircularRevealShader revealShader;
    private final RoundedRectRevealShader revealShaderRoundedRect;
    private Shape shape;
    public ImageView subImage;
    public FrameLayout subImageContainer;

    @Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, m14256d2 = {"Lcom/samsung/android/uikit/visualeffect/RevealImageEffectView$Shape;", "", "(Ljava/lang/String;I)V", "Circular", "RoundRect", "VisualEffect-0.0.10_release"}, m14257k = 1, m14258mv = {1, 8, 0}, m14260xi = 48)
    public enum Shape {
        Circular,
        RoundRect
    }

    @Metadata(m14257k = 3, m14258mv = {1, 8, 0}, m14260xi = 48)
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

    public RevealImageEffectView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0, 4, null);
        this.revealShader = new CircularRevealShader();
        this.revealShaderRoundedRect = new RoundedRectRevealShader();
        this.shape = Shape.Circular;
        this.interpolator = new LinearInterpolator();
        LayoutInflater.from(context).inflate(C3182R.layout.reveal_effect_view, this);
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
        valueAnimatorOfFloat.addUpdateListener(new C3183a(this, 1));
        valueAnimatorOfFloat.start();
        this.animation = valueAnimatorOfFloat;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void startCircularAnimation$lambda$2$lambda$1(RevealImageEffectView this$0, ValueAnimator it) {
        AbstractC6405j.m14278f(this$0, "this$0");
        AbstractC6405j.m14278f(it, "it");
        Object animatedValue = it.getAnimatedValue();
        AbstractC6405j.m14276d(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        CircularRevealShader circularRevealShader = this$0.revealShader;
        int width = this$0.getWidth();
        int height = this$0.getHeight();
        if (width < height) {
            width = height;
        }
        circularRevealShader.setRadius(width * fFloatValue);
        this$0.getMainImage().setRenderEffect(RenderEffect.createRuntimeShaderEffect(this$0.revealShader, "in_src"));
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
        valueAnimatorOfFloat.addUpdateListener(new C3183a(this, 0));
        valueAnimatorOfFloat.start();
        this.animation = valueAnimatorOfFloat;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void startRoundRectAnimation$lambda$5$lambda$4(RevealImageEffectView this$0, ValueAnimator it) {
        AbstractC6405j.m14278f(this$0, "this$0");
        AbstractC6405j.m14278f(it, "it");
        Object animatedValue = it.getAnimatedValue();
        AbstractC6405j.m14276d(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        RoundedRectRevealShader roundedRectRevealShader = this$0.revealShaderRoundedRect;
        int width = this$0.getWidth();
        int height = this$0.getHeight();
        if (width < height) {
            width = height;
        }
        roundedRectRevealShader.setRadius(width * fFloatValue);
        RoundedRectRevealShader roundedRectRevealShader2 = this$0.revealShaderRoundedRect;
        int width2 = this$0.getWidth();
        int height2 = this$0.getHeight();
        if (width2 < height2) {
            width2 = height2;
        }
        roundedRectRevealShader2.setCornerRadius(width2 * 0.35f * fFloatValue);
        this$0.getMainImage().setRenderEffect(RenderEffect.createRuntimeShaderEffect(this$0.revealShaderRoundedRect, "in_src"));
    }

    @Override // com.samsung.android.uikit.visualeffect.EffectView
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

    @Override // com.samsung.android.uikit.visualeffect.EffectView
    public void initView() {
        View viewFindViewById = findViewById(C3182R.id.main_image_view_container);
        AbstractC6405j.m14277e(viewFindViewById, "findViewById(R.id.main_image_view_container)");
        setMainImageContainer((FrameLayout) viewFindViewById);
        View viewFindViewById2 = findViewById(C3182R.id.main_image_view);
        AbstractC6405j.m14277e(viewFindViewById2, "findViewById(R.id.main_image_view)");
        setMainImage((ImageView) viewFindViewById2);
        View viewFindViewById3 = findViewById(C3182R.id.sub_image_view_container);
        AbstractC6405j.m14277e(viewFindViewById3, "findViewById(R.id.sub_image_view_container)");
        setSubImageContainer((FrameLayout) viewFindViewById3);
        View viewFindViewById4 = findViewById(C3182R.id.sub_image_view);
        AbstractC6405j.m14277e(viewFindViewById4, "findViewById(R.id.sub_image_view)");
        setSubImage((ImageView) viewFindViewById4);
    }

    @Override // com.samsung.android.uikit.visualeffect.EffectView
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

    @Override // com.samsung.android.uikit.visualeffect.EffectView
    public void startAnimation() {
        super.startAnimation();
        reset();
        int i11 = WhenMappings.$EnumSwitchMapping$0[this.shape.ordinal()];
        if (i11 == 1) {
            startCircularAnimation();
        } else {
            if (i11 != 2) {
                return;
            }
            startRoundRectAnimation();
        }
    }
}
