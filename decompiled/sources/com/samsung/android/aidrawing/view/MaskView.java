package com.samsung.android.aidrawing.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/aidrawing/view/MaskView;", "Landroid/view/View;", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class MaskView extends View {

    /* JADX INFO: renamed from: a */
    public final RectF f9525a;

    /* JADX INFO: renamed from: b */
    public final float f9526b;

    /* JADX INFO: renamed from: c */
    public final float f9527c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MaskView(Context context, RectF rect, float f11, float f12) {
        super(context);
        AbstractC6405j.m14278f(rect, "rect");
        this.f9525a = rect;
        this.f9526b = f11;
        this.f9527c = f12;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        AbstractC6405j.m14278f(canvas, "canvas");
        super.onDraw(canvas);
        Paint paint = new Paint();
        Paint.Style style = Paint.Style.FILL;
        paint.setStyle(style);
        paint.setColor(-16777216);
        Paint paint2 = new Paint();
        paint2.setStyle(style);
        paint2.setColor(-1);
        canvas.drawRect(0.0f, 0.0f, this.f9526b, this.f9527c, paint);
        RectF rectF = this.f9525a;
        canvas.drawRect(rectF.left, rectF.top, rectF.right, rectF.bottom, paint2);
    }
}
