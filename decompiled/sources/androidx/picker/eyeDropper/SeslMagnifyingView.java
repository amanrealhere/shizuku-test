package androidx.picker.eyeDropper;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import com.samsung.android.app.smartcapture.R;

/* JADX INFO: loaded from: classes.dex */
public class SeslMagnifyingView extends View {

    /* JADX INFO: renamed from: H */
    public final Paint f2300H;

    /* JADX INFO: renamed from: L */
    public final Paint f2301L;

    /* JADX INFO: renamed from: M */
    public final int f2302M;

    /* JADX INFO: renamed from: Q */
    public final int f2303Q;

    /* JADX INFO: renamed from: a */
    public Bitmap f2304a;

    /* JADX INFO: renamed from: b */
    public float f2305b;

    /* JADX INFO: renamed from: c */
    public float f2306c;

    /* JADX INFO: renamed from: d */
    public int f2307d;

    /* JADX INFO: renamed from: e */
    public final Paint f2308e;

    /* JADX INFO: renamed from: f */
    public final Paint f2309f;

    /* JADX INFO: renamed from: s */
    public final Paint f2310s;

    public SeslMagnifyingView(Context context) {
        this(context, null);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Paint paint;
        Canvas canvas2 = canvas;
        super.onDraw(canvas);
        if (this.f2304a == null) {
            return;
        }
        float width = getWidth();
        float height = getHeight();
        float fMin = Math.min(width, height) / 2.0f;
        float f11 = this.f2305b;
        float f12 = (width / 3.0f) / 2.0f;
        float f13 = this.f2306c;
        float f14 = (height / 3.0f) / 2.0f;
        RectF rectF = new RectF(f11 - f12, f13 - f14, f11 + f12, f13 + f14);
        RectF rectF2 = new RectF(0.0f, 0.0f, width, height);
        Rect rect = new Rect();
        rectF.round(rect);
        Rect rect2 = new Rect();
        rectF2.round(rect2);
        canvas2.save();
        Path path = new Path();
        float f15 = width / 2.0f;
        float f16 = height / 2.0f;
        path.addCircle(f15, f16, fMin, Path.Direction.CW);
        canvas2.clipPath(path);
        canvas2.drawBitmap(this.f2304a, rect, rect2, this.f2308e);
        float f17 = 15;
        float f18 = width / f17;
        float f19 = height / f17;
        int i11 = 0;
        while (true) {
            paint = this.f2300H;
            if (i11 >= 15) {
                break;
            }
            float f21 = i11 * f18;
            canvas2.drawLine(f21, 0.0f, f21, height, paint);
            i11++;
            canvas2 = canvas;
        }
        for (int i12 = 0; i12 < 15; i12++) {
            float f22 = i12 * f19;
            canvas.drawLine(0.0f, f22, width, f22, paint);
        }
        float f23 = (width / 15.0f) / 2.0f;
        float f24 = (height / 15.0f) / 2.0f;
        float f25 = f16 - f24;
        float f26 = f24 + f16;
        int i13 = this.f2303Q;
        float f27 = i13;
        canvas.drawRoundRect(f15 - f23, f25, f15 + f23, f26, f27, f27, this.f2301L);
        float width2 = getWidth() / 2.0f;
        float height2 = getHeight() / 2.0f;
        float f28 = this.f2302M;
        canvas.drawCircle(width2, height2, fMin - ((i13 / 2.0f) + f28), this.f2310s);
        int i14 = this.f2307d;
        Paint paint2 = this.f2309f;
        paint2.setColor(i14);
        canvas.drawCircle(getWidth() / 2.0f, getHeight() / 2.0f, fMin - (f28 / 2.0f), paint2);
        canvas.restore();
    }

    public SeslMagnifyingView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public SeslMagnifyingView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        Paint paint = new Paint();
        this.f2308e = paint;
        Paint paint2 = new Paint();
        this.f2309f = paint2;
        Paint paint3 = new Paint();
        this.f2310s = paint3;
        Paint paint4 = new Paint();
        this.f2300H = paint4;
        Paint paint5 = new Paint();
        this.f2301L = paint5;
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.sesl_eyedropper_color_border_stroke_width);
        this.f2302M = dimensionPixelSize;
        int dimensionPixelSize2 = getResources().getDimensionPixelSize(R.dimen.sesl_eyedropper_inner_border_stroke_width);
        this.f2303Q = dimensionPixelSize2;
        int dimensionPixelSize3 = getResources().getDimensionPixelSize(R.dimen.sesl_eyedropper_dividers_stroke_width);
        int dimensionPixelSize4 = getResources().getDimensionPixelSize(R.dimen.sesl_eyedropper_center_square_stroke_width);
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.FILL);
        Paint.Style style = Paint.Style.STROKE;
        paint2.setStyle(style);
        paint2.setAntiAlias(true);
        paint2.setStrokeWidth(dimensionPixelSize);
        paint3.setStyle(style);
        paint3.setColor(getResources().getColor(R.color.sesl_color_picker_cursor_stroke_color));
        paint3.setAntiAlias(true);
        paint3.setStrokeWidth(dimensionPixelSize2);
        paint4.setStyle(style);
        paint4.setColor(getResources().getColor(R.color.sesl_color_picker_swatch_cursor_color));
        paint4.setAntiAlias(true);
        paint4.setStrokeWidth(dimensionPixelSize3);
        paint5.setStyle(style);
        paint5.setColor(getResources().getColor(R.color.sesl_color_picker_cursor_stroke_color));
        paint5.setAntiAlias(true);
        paint5.setStrokeWidth(dimensionPixelSize4);
    }
}
