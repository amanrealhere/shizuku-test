package com.samsung.android.app.sdk.deepsky.objectcapture.p056ui;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.drawable.BitmapDrawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import androidx.core.widget.C0332s;
import com.samsung.android.app.routine.CaptureRoutineContract;
import com.samsung.android.app.sdk.deepsky.objectcapture.C2139R;
import com.samsung.android.scs.p069ai.sdkcommon.text.TextConst;
import com.samsung.android.visual.p074ai.sdkcommon.image.ImageConst;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p157fv.AbstractC4891a;
import p157fv.AbstractC4894d;
import p200hv.C5479h;
import p474u9.AbstractC10177l0;
import p522w9.AbstractC11346v1;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0001\u0018\u0000 '2\u00020\u0001:\u0001'B\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u0004\u0010\u000bJ\u001e\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u001aJ\u0016\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u00162\u0006\u0010\u001f\u001a\u00020\nJ\u0018\u0010 \u001a\u00020\u00162\u0006\u0010!\u001a\u00020\u00162\u0006\u0010\u001f\u001a\u00020\nH\u0002J\u0006\u0010\"\u001a\u00020\u001cJ\u0006\u0010#\u001a\u00020\u001cJ\u0010\u0010$\u001a\u00020\u001c2\u0006\u0010%\u001a\u00020&H\u0015R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006("}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/objectcapture/ui/ParticleLayerView;", "Landroid/view/View;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "runtimeShader", "Lcom/samsung/android/app/sdk/deepsky/objectcapture/ui/GalaxyShader;", "runtimeShaderPaint", "Landroid/graphics/Paint;", "particleOutlinePaint", "frameRateStepper", "Lcom/samsung/android/app/sdk/deepsky/objectcapture/ui/FrameRateStepper;", "animator", "Landroid/animation/ValueAnimator;", ImageConst.PARAM_MODE_WALLPAPER_MASK, "Landroid/graphics/Bitmap;", "objectBitmap", "shadow", "offset", "", "updateMask", "", "addShadow", "bitmap", CaptureRoutineContract.Tool.PARAM_SIZE, "getShadowBitmap", TextConst.KEY_PARAM_SOURCE, "startAnimation", "recycle", "onDraw", "canvas", "Landroid/graphics/Canvas;", "Companion", "deepsky-sdk-objectcapture-9.5.9_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class ParticleLayerView extends View {
    private static final long ALPHA_ANIMATION_DURATION = 300;
    private static final float DEFAULT_ALPHA = 0.99f;
    private static final float SHADOW_RADIUS = 4.0f;
    private ValueAnimator animator;
    private final FrameRateStepper frameRateStepper;
    private Bitmap mask;
    private Bitmap objectBitmap;
    private float offset;
    private final Paint particleOutlinePaint;
    private final GalaxyShader runtimeShader;
    private Paint runtimeShaderPaint;
    private Bitmap shadow;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ParticleLayerView(Context context) {
        super(context);
        AbstractC6405j.m14278f(context, "context");
        Context context2 = getContext();
        AbstractC6405j.m14277e(context2, "getContext(...)");
        GalaxyShader galaxyShader = new GalaxyShader(context2);
        this.runtimeShader = galaxyShader;
        Paint paint = new Paint(1);
        paint.setShader(galaxyShader);
        this.runtimeShaderPaint = paint;
        Paint paint2 = new Paint(1);
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
        this.particleOutlinePaint = paint2;
        C5479h c5479h = new C5479h(0, 50, 1);
        AbstractC4891a abstractC4891a = AbstractC4894d.f23327a;
        this.frameRateStepper = new FrameRateStepper(AbstractC11346v1.m20598e(c5479h));
    }

    private final Bitmap getShadowBitmap(Bitmap source, int size) {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(source.getWidth() + size, source.getHeight() + size, Bitmap.Config.ARGB_8888);
        AbstractC6405j.m14277e(bitmapCreateBitmap, "createBitmap(...)");
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        int color = getContext().getColor(C2139R.color.glow_color);
        PorterDuff.Mode mode = PorterDuff.Mode.CLEAR;
        canvas.drawColor(color, mode);
        Paint paint = new Paint();
        paint.setFilterBitmap(true);
        paint.setMaskFilter(new BlurMaskFilter(25.0f, BlurMaskFilter.Blur.NORMAL));
        Bitmap bitmapExtractAlpha = source.extractAlpha();
        AbstractC6405j.m14277e(bitmapExtractAlpha, "extractAlpha(...)");
        paint.setColor(color);
        float f11 = size / 2;
        canvas.drawBitmap(bitmapExtractAlpha, f11, f11, paint);
        paint.setColor(0);
        paint.setXfermode(new PorterDuffXfermode(mode));
        canvas.drawBitmap(bitmapExtractAlpha, f11, f11, paint);
        bitmapExtractAlpha.recycle();
        return bitmapCreateBitmap;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void startAnimation$lambda$4$lambda$3(ParticleLayerView particleLayerView, ValueAnimator valueAnimator) {
        float fFloatValue = ((Float) AbstractC10177l0.m19437c(valueAnimator, "animation", "null cannot be cast to non-null type kotlin.Float")).floatValue();
        AnimationUtils animationUtils = AnimationUtils.INSTANCE;
        int iConvertPaintAlpha = animationUtils.convertPaintAlpha(fFloatValue);
        int iApplyAlpha = animationUtils.applyAlpha(-1, iConvertPaintAlpha);
        particleLayerView.particleOutlinePaint.setShadowLayer(4.0f, 0.0f, 0.0f, iApplyAlpha);
        particleLayerView.particleOutlinePaint.setAlpha(iConvertPaintAlpha);
        particleLayerView.runtimeShaderPaint.setShadowLayer(4.0f, 0.0f, 0.0f, iApplyAlpha);
        particleLayerView.runtimeShaderPaint.setAlpha(iConvertPaintAlpha);
        particleLayerView.invalidate();
    }

    public final void addShadow(Bitmap bitmap, int size) {
        AbstractC6405j.m14278f(bitmap, "bitmap");
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap((int) (bitmap.getWidth() + this.offset), (int) (bitmap.getHeight() + this.offset), Bitmap.Config.ARGB_8888);
        this.shadow = bitmapCreateBitmap;
        if (bitmapCreateBitmap != null) {
            Canvas canvas = new Canvas(bitmapCreateBitmap);
            Bitmap shadowBitmap = getShadowBitmap(bitmap, size);
            canvas.drawBitmap(shadowBitmap, 0.0f, 0.0f, (Paint) null);
            shadowBitmap.recycle();
            setBackground(new BitmapDrawable(getResources(), bitmapCreateBitmap));
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        AbstractC6405j.m14278f(canvas, "canvas");
        canvas.setMatrix(new Matrix());
        setAlpha(DEFAULT_ALPHA);
        Bitmap bitmap = this.mask;
        if (bitmap != null) {
            Paint paint = new Paint(1);
            paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
            float width = bitmap.getWidth() + this.offset;
            float height = bitmap.getHeight() + this.offset;
            this.runtimeShader.updateResolution(width, height);
            this.runtimeShader.updateTime(this.frameRateStepper.step());
            canvas.drawRect(0.0f, 0.0f, width, height, this.runtimeShaderPaint);
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap((int) width, (int) height, Bitmap.Config.ARGB_8888);
            AbstractC6405j.m14277e(bitmapCreateBitmap, "createBitmap(...)");
            Canvas canvas2 = new Canvas(bitmapCreateBitmap);
            canvas2.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
            Bitmap bitmap2 = this.objectBitmap;
            AbstractC6405j.m14275c(bitmap2);
            canvas2.drawBitmap(bitmap2, 0.0f, 0.0f, paint);
            canvas.drawBitmap(bitmapCreateBitmap, 0.0f, 0.0f, this.particleOutlinePaint);
            bitmapCreateBitmap.recycle();
            invalidate();
        }
    }

    public final void recycle() {
        Bitmap bitmap = this.mask;
        if (bitmap != null) {
            AnimationUtils.INSTANCE.checkAndRecycle(bitmap);
        }
        this.mask = null;
        Bitmap bitmap2 = this.objectBitmap;
        if (bitmap2 != null) {
            AnimationUtils.INSTANCE.checkAndRecycle(bitmap2);
        }
        this.objectBitmap = null;
        Bitmap bitmap3 = this.shadow;
        if (bitmap3 != null) {
            AnimationUtils.INSTANCE.checkAndRecycle(bitmap3);
        }
        this.shadow = null;
        ValueAnimator valueAnimator = this.animator;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimator2 = this.animator;
        if (valueAnimator2 != null) {
            valueAnimator2.removeAllListeners();
        }
        this.animator = null;
    }

    public final void startAnimation() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, DEFAULT_ALPHA);
        valueAnimatorOfFloat.setDuration(ALPHA_ANIMATION_DURATION);
        valueAnimatorOfFloat.setInterpolator(new DecelerateInterpolator());
        valueAnimatorOfFloat.addUpdateListener(new C0332s(3, this));
        this.animator = valueAnimatorOfFloat;
        valueAnimatorOfFloat.start();
    }

    public final void updateMask(Bitmap mask, Bitmap objectBitmap, float offset) {
        AbstractC6405j.m14278f(mask, "mask");
        AbstractC6405j.m14278f(objectBitmap, "objectBitmap");
        this.mask = mask;
        this.objectBitmap = objectBitmap;
        this.offset = offset;
        invalidate();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ParticleLayerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        AbstractC6405j.m14278f(context, "context");
        Context context2 = getContext();
        AbstractC6405j.m14277e(context2, "getContext(...)");
        GalaxyShader galaxyShader = new GalaxyShader(context2);
        this.runtimeShader = galaxyShader;
        Paint paint = new Paint(1);
        paint.setShader(galaxyShader);
        this.runtimeShaderPaint = paint;
        Paint paint2 = new Paint(1);
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
        this.particleOutlinePaint = paint2;
        C5479h c5479h = new C5479h(0, 50, 1);
        AbstractC4891a abstractC4891a = AbstractC4894d.f23327a;
        this.frameRateStepper = new FrameRateStepper(AbstractC11346v1.m20598e(c5479h));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ParticleLayerView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        AbstractC6405j.m14278f(context, "context");
        Context context2 = getContext();
        AbstractC6405j.m14277e(context2, "getContext(...)");
        GalaxyShader galaxyShader = new GalaxyShader(context2);
        this.runtimeShader = galaxyShader;
        Paint paint = new Paint(1);
        paint.setShader(galaxyShader);
        this.runtimeShaderPaint = paint;
        Paint paint2 = new Paint(1);
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
        this.particleOutlinePaint = paint2;
        C5479h c5479h = new C5479h(0, 50, 1);
        AbstractC4891a abstractC4891a = AbstractC4894d.f23327a;
        this.frameRateStepper = new FrameRateStepper(AbstractC11346v1.m20598e(c5479h));
    }
}
