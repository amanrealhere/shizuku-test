package com.samsung.android.aidrawing.view.boundingbox;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.View;
import com.samsung.android.aidrawing.common.flow.FlowFactory;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.sdk.globalpostprocmgr.parameter.IParameterKey;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m14256d2 = {"Lcom/samsung/android/aidrawing/view/boundingbox/BoundingBoxView;", "Landroid/view/View;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", IParameterKey.SRC_WIDTH, "", "setOuterPaint", "(F)V", "getFillColor", "()I", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class BoundingBoxView extends View {

    /* JADX INFO: renamed from: H */
    public final int f9713H;

    /* JADX INFO: renamed from: L */
    public final int f9714L;

    /* JADX INFO: renamed from: M */
    public final int f9715M;

    /* JADX INFO: renamed from: a */
    public final Paint f9716a;

    /* JADX INFO: renamed from: b */
    public final Paint f9717b;

    /* JADX INFO: renamed from: c */
    public final RectF f9718c;

    /* JADX INFO: renamed from: d */
    public final float f9719d;

    /* JADX INFO: renamed from: e */
    public final float f9720e;

    /* JADX INFO: renamed from: f */
    public final float f9721f;

    /* JADX INFO: renamed from: s */
    public final int f9722s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BoundingBoxView(Context context) {
        super(context);
        AbstractC6405j.m14278f(context, "context");
        this.f9716a = new Paint(1);
        this.f9717b = new Paint(1);
        this.f9718c = new RectF();
        this.f9719d = getResources().getDimensionPixelSize(R.dimen.ai_drawing_bounding_box_radius);
        float dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.ai_drawing_bounding_box_stroke_size);
        this.f9720e = dimensionPixelSize;
        this.f9721f = dimensionPixelSize / 2;
        this.f9722s = getContext().getColor(R.color.ai_drawing_bounding_box_stroke_start_gradient_color);
        this.f9713H = getContext().getColor(R.color.ai_drawing_bounding_box_stroke_end_gradient_color);
        this.f9714L = getContext().getColor(R.color.ai_drawing_bounding_box_fill_color_light);
        this.f9715M = getContext().getColor(R.color.ai_drawing_bounding_box_fill_color_dark);
        m5084a();
    }

    private final int getFillColor() {
        FlowFactory.f8474a.getClass();
        return ((Boolean) FlowFactory.f8475b.f8632Q.f8584E.f21943a.getValue()).booleanValue() ? this.f9714L : this.f9715M;
    }

    private final void setOuterPaint(float width) {
        this.f9716a.setShader(new LinearGradient(0.0f, 0.0f, width, 0.0f, this.f9722s, this.f9713H, Shader.TileMode.CLAMP));
    }

    /* JADX INFO: renamed from: a */
    public final void m5084a() {
        Paint.Style style = Paint.Style.STROKE;
        Paint paint = this.f9716a;
        paint.setStyle(style);
        paint.setStrokeWidth(this.f9720e);
        this.f9717b.setStyle(Paint.Style.FILL);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        AbstractC6405j.m14278f(canvas, "canvas");
        super.onDraw(canvas);
        float width = getWidth();
        float height = getHeight();
        int fillColor = getFillColor();
        Paint paint = this.f9717b;
        paint.setColor(fillColor);
        setOuterPaint(width);
        float f11 = this.f9721f;
        RectF rectF = this.f9718c;
        rectF.set(f11, f11, width - f11, height - f11);
        rectF.set(f11, f11, width - f11, height - f11);
        float f12 = this.f9719d;
        canvas.drawRoundRect(rectF, f12, f12, paint);
        canvas.drawRoundRect(rectF, f12, f12, this.f9716a);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BoundingBoxView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        AbstractC6405j.m14278f(context, "context");
        this.f9716a = new Paint(1);
        this.f9717b = new Paint(1);
        this.f9718c = new RectF();
        this.f9719d = getResources().getDimensionPixelSize(R.dimen.ai_drawing_bounding_box_radius);
        float dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.ai_drawing_bounding_box_stroke_size);
        this.f9720e = dimensionPixelSize;
        this.f9721f = dimensionPixelSize / 2;
        this.f9722s = getContext().getColor(R.color.ai_drawing_bounding_box_stroke_start_gradient_color);
        this.f9713H = getContext().getColor(R.color.ai_drawing_bounding_box_stroke_end_gradient_color);
        this.f9714L = getContext().getColor(R.color.ai_drawing_bounding_box_fill_color_light);
        this.f9715M = getContext().getColor(R.color.ai_drawing_bounding_box_fill_color_dark);
        m5084a();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BoundingBoxView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        AbstractC6405j.m14278f(context, "context");
        this.f9716a = new Paint(1);
        this.f9717b = new Paint(1);
        this.f9718c = new RectF();
        this.f9719d = getResources().getDimensionPixelSize(R.dimen.ai_drawing_bounding_box_radius);
        float dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.ai_drawing_bounding_box_stroke_size);
        this.f9720e = dimensionPixelSize;
        this.f9721f = dimensionPixelSize / 2;
        this.f9722s = getContext().getColor(R.color.ai_drawing_bounding_box_stroke_start_gradient_color);
        this.f9713H = getContext().getColor(R.color.ai_drawing_bounding_box_stroke_end_gradient_color);
        this.f9714L = getContext().getColor(R.color.ai_drawing_bounding_box_fill_color_light);
        this.f9715M = getContext().getColor(R.color.ai_drawing_bounding_box_fill_color_dark);
        m5084a();
    }
}
