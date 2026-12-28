package com.samsung.android.uikit.visualeffect.surfaceeffects.ripple;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.util.AttributeSet;
import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u0010\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aH\u0015R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R,\u0010\u000f\u001a\u0012\u0012\u0004\u0012\u00020\u00110\u0010j\b\u0012\u0004\u0012\u00020\u0011`\u00128\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u001b"}, m14256d2 = {"Lcom/samsung/android/uikit/visualeffect/surfaceeffects/ripple/MultiRippleView;", "Landroid/view/View;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "maskPath", "Landroid/graphics/Path;", "getMaskPath", "()Landroid/graphics/Path;", "setMaskPath", "(Landroid/graphics/Path;)V", "ripplePaint", "Landroid/graphics/Paint;", "ripples", "Ljava/util/ArrayList;", "Lcom/samsung/android/uikit/visualeffect/surfaceeffects/ripple/RippleAnimation;", "Lkotlin/collections/ArrayList;", "getRipples$annotations", "()V", "getRipples", "()Ljava/util/ArrayList;", "onDraw", "", "canvas", "Landroid/graphics/Canvas;", "VisualEffect-0.0.10_release"}, m14257k = 1, m14258mv = {1, 8, 0}, m14260xi = 48)
public final class MultiRippleView extends View {
    private Path maskPath;
    private final Paint ripplePaint;
    private final ArrayList<RippleAnimation> ripples;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MultiRippleView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        AbstractC6405j.m14275c(context);
        this.ripples = new ArrayList<>();
        this.ripplePaint = new Paint();
    }

    public static /* synthetic */ void getRipples$annotations() {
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

    public final void setMaskPath(Path path) {
        this.maskPath = path;
    }
}
