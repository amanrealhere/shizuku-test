package com.samsung.android.app.sdk.deepsky.objectcapture.p056ui;

import android.graphics.Canvas;
import android.graphics.Point;
import android.view.View;
import com.samsung.android.scs.p069ai.sdkcommon.image.ImageConst;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0018\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\fH\u0016J\u0010\u0010\u000e\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/objectcapture/ui/ObjectCaptureDragShadowBuilder;", "Landroid/view/View$DragShadowBuilder;", "view", "Landroid/view/View;", ImageConst.ImageUpscaleConst.KEY_SCALE_FACTOR, "", "<init>", "(Landroid/view/View;F)V", "adjustedScaleFactor", "onProvideShadowMetrics", "", "outShadowSize", "Landroid/graphics/Point;", "outShadowTouchPoint", "onDrawShadow", "canvas", "Landroid/graphics/Canvas;", "deepsky-sdk-objectcapture-9.5.9_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class ObjectCaptureDragShadowBuilder extends View.DragShadowBuilder {
    private final float adjustedScaleFactor;
    private final View view;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ObjectCaptureDragShadowBuilder(View view, float f11) {
        super(view);
        AbstractC6405j.m14278f(view, "view");
        this.view = view;
        this.adjustedScaleFactor = f11 * ObjectCaptureDrawHelperImpl.captureImageScaleFactor;
    }

    @Override // android.view.View.DragShadowBuilder
    public void onDrawShadow(Canvas canvas) {
        AbstractC6405j.m14278f(canvas, "canvas");
        float f11 = this.adjustedScaleFactor;
        canvas.scale(f11, f11);
        super.onDrawShadow(canvas);
    }

    @Override // android.view.View.DragShadowBuilder
    public void onProvideShadowMetrics(Point outShadowSize, Point outShadowTouchPoint) {
        AbstractC6405j.m14278f(outShadowSize, "outShadowSize");
        AbstractC6405j.m14278f(outShadowTouchPoint, "outShadowTouchPoint");
        outShadowSize.set((int) (this.view.getWidth() * this.adjustedScaleFactor), (int) (this.view.getHeight() * this.adjustedScaleFactor));
        outShadowTouchPoint.set((int) ((this.view.getWidth() / 2) * this.adjustedScaleFactor), (int) ((this.view.getHeight() / 2) * this.adjustedScaleFactor));
    }
}
