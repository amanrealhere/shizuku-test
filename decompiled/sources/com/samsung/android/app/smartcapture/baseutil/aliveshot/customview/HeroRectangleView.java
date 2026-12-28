package com.samsung.android.app.smartcapture.baseutil.aliveshot.customview;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import com.samsung.android.app.smartcapture.R;

/* JADX INFO: loaded from: classes.dex */
public class HeroRectangleView extends FrameLayout {

    /* JADX INFO: renamed from: a */
    public RectF f12835a;

    /* JADX INFO: renamed from: b */
    public Paint f12836b;

    /* JADX INFO: renamed from: c */
    public final int[] f12837c;

    /* JADX INFO: renamed from: d */
    public int f12838d;

    /* JADX INFO: renamed from: e */
    public float f12839e;

    /* JADX INFO: renamed from: f */
    public int f12840f;

    public HeroRectangleView(Context context) {
        super(context);
        this.f12837c = new int[]{Color.parseColor("#0074D4"), Color.parseColor("#dc35da"), Color.parseColor("#25cde7")};
        m6186a();
    }

    /* JADX INFO: renamed from: a */
    public final void m6186a() {
        this.f12839e = getResources().getDimensionPixelSize(R.dimen.smart_crop_round_rect_stroke_width);
        this.f12838d = getResources().getDimensionPixelSize(R.dimen.smart_crop_round_rect_radius);
        this.f12840f = getResources().getDimensionPixelSize(R.dimen.smart_crop_round_rect_padding);
        Paint paint = new Paint();
        this.f12836b = paint;
        paint.setStyle(Paint.Style.STROKE);
        this.f12836b.setAntiAlias(true);
        this.f12836b.setStrokeWidth(this.f12839e);
        this.f12835a = new RectF();
    }

    public int getViewInset() {
        return this.f12840f;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        RectF rectF = this.f12835a;
        if (rectF != null) {
            int i11 = this.f12840f;
            float f11 = i11 > 0 ? i11 : this.f12839e;
            rectF.left = f11;
            rectF.top = f11;
            rectF.right = getWidth() - f11;
            this.f12835a.bottom = getHeight() - f11;
            Paint paint = this.f12836b;
            RectF rectF2 = this.f12835a;
            paint.setShader(new LinearGradient(rectF2.left, rectF2.top, rectF2.right, rectF2.bottom, this.f12837c, (float[]) null, Shader.TileMode.MIRROR));
            RectF rectF3 = this.f12835a;
            int i12 = this.f12838d;
            canvas.drawRoundRect(rectF3, i12, i12, this.f12836b);
        }
    }

    public void setRect(RectF rectF) {
        this.f12835a = rectF;
    }

    public HeroRectangleView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f12837c = new int[]{Color.parseColor("#0074D4"), Color.parseColor("#dc35da"), Color.parseColor("#25cde7")};
        m6186a();
    }

    public HeroRectangleView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f12837c = new int[]{Color.parseColor("#0074D4"), Color.parseColor("#dc35da"), Color.parseColor("#25cde7")};
        m6186a();
    }
}
