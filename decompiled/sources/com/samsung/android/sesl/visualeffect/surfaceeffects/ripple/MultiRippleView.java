package com.samsung.android.sesl.visualeffect.surfaceeffects.ripple;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.util.AttributeSet;
import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.function.Consumer;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#H\u0015R\u001c\u0010\b\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR,\u0010\u000e\u001a\u0012\u0012\u0004\u0012\u00020\u00100\u000fj\b\u0012\u0004\u0012\u00020\u0010`\u00118\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\"\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u001bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001f¨\u0006$"}, m14256d2 = {"Lcom/samsung/android/sesl/visualeffect/surfaceeffects/ripple/MultiRippleView;", "Landroid/view/View;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "maskPath", "Landroid/graphics/Path;", "getMaskPath", "()Landroid/graphics/Path;", "setMaskPath", "(Landroid/graphics/Path;)V", "ripples", "Ljava/util/ArrayList;", "Lcom/samsung/android/sesl/visualeffect/surfaceeffects/ripple/RippleAnimation;", "Lkotlin/collections/ArrayList;", "getRipples$annotations", "()V", "getRipples", "()Ljava/util/ArrayList;", "ripplePaint", "Landroid/graphics/Paint;", "runningAnimationCount", "", "animationCountChangeListener", "Ljava/util/function/Consumer;", "getAnimationCountChangeListener", "()Ljava/util/function/Consumer;", "setAnimationCountChangeListener", "(Ljava/util/function/Consumer;)V", "onDraw", "", "canvas", "Landroid/graphics/Canvas;", "sesl-visualeffect-INTERNAL-2.1.10_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final class MultiRippleView extends View {
    private Consumer<Integer> animationCountChangeListener;
    private Path maskPath;
    private final Paint ripplePaint;
    private final ArrayList<RippleAnimation> ripples;
    private int runningAnimationCount;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MultiRippleView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        AbstractC6405j.m14278f(context, "context");
        this.ripples = new ArrayList<>();
        this.ripplePaint = new Paint();
    }

    public static /* synthetic */ void getRipples$annotations() {
    }

    public final Consumer<Integer> getAnimationCountChangeListener() {
        return this.animationCountChangeListener;
    }

    public final Path getMaskPath() {
        return this.maskPath;
    }

    public final ArrayList<RippleAnimation> getRipples() {
        return this.ripples;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        boolean z9;
        AbstractC6405j.m14278f(canvas, "canvas");
        if (canvas.isHardwareAccelerated()) {
            if (this.runningAnimationCount != this.ripples.size()) {
                int size = this.ripples.size();
                this.runningAnimationCount = size;
                Consumer<Integer> consumer = this.animationCountChangeListener;
                if (consumer != null) {
                    consumer.accept(Integer.valueOf(size));
                }
            }
            Iterator<T> it = this.ripples.iterator();
            loop0: while (true) {
                z9 = false;
                while (true) {
                    if (!it.hasNext()) {
                        break loop0;
                    }
                    RippleAnimation rippleAnimation = (RippleAnimation) it.next();
                    this.ripplePaint.setShader(rippleAnimation.getRippleShader());
                    Path path = this.maskPath;
                    if (path != null) {
                        canvas.clipPath(path);
                    }
                    canvas.drawPaint(this.ripplePaint);
                    if (z9 || rippleAnimation.isPlaying()) {
                        z9 = true;
                    }
                }
            }
            if (z9) {
                invalidate();
            }
        }
    }

    public final void setAnimationCountChangeListener(Consumer<Integer> consumer) {
        this.animationCountChangeListener = consumer;
    }

    public final void setMaskPath(Path path) {
        this.maskPath = path;
    }
}
