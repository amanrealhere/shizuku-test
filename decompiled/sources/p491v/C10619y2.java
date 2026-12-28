package p491v;

import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.SweepGradient;
import android.graphics.drawable.Drawable;
import androidx.appcompat.widget.SeslProgressBar;
import androidx.core.widget.C0332s;
import com.samsung.android.sdk.cover.ScoverState;
import p304m6.C7200e;

/* JADX INFO: renamed from: v.y2 */
/* JADX INFO: loaded from: classes.dex */
public final class C10619y2 extends Drawable {

    /* JADX INFO: renamed from: a */
    public final Paint f42411a;

    /* JADX INFO: renamed from: b */
    public ColorStateList f42412b;

    /* JADX INFO: renamed from: c */
    public int f42413c;

    /* JADX INFO: renamed from: d */
    public final boolean f42414d;

    /* JADX INFO: renamed from: e */
    public int f42415e;

    /* JADX INFO: renamed from: f */
    public final Matrix f42416f;

    /* JADX INFO: renamed from: g */
    public SweepGradient f42417g;

    /* JADX INFO: renamed from: h */
    public final RectF f42418h;

    /* JADX INFO: renamed from: i */
    public int f42419i;

    /* JADX INFO: renamed from: j */
    public final C7200e f42420j;

    /* JADX INFO: renamed from: k */
    public final C10614x2 f42421k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ SeslProgressBar f42422l;

    public C10619y2(SeslProgressBar seslProgressBar, boolean z9, ColorStateList colorStateList) {
        this.f42422l = seslProgressBar;
        Paint paint = new Paint();
        this.f42411a = paint;
        this.f42413c = ScoverState.TYPE_NFC_SMART_COVER;
        this.f42416f = new Matrix();
        this.f42418h = new RectF();
        this.f42420j = new C7200e(this, 2);
        this.f42421k = new C10614x2(this, 0);
        this.f42414d = z9;
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
        this.f42412b = colorStateList;
        int defaultColor = colorStateList.getDefaultColor();
        this.f42419i = defaultColor;
        paint.setColor(defaultColor);
        this.f42415e = 0;
        if (!seslProgressBar.f1044H || z9) {
            return;
        }
        seslProgressBar.f1062V1 = SeslProgressBar.m668a(seslProgressBar, new C0332s(18, this));
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Canvas canvas2;
        SeslProgressBar seslProgressBar = this.f42422l;
        float f11 = seslProgressBar.f1076f;
        Paint paint = this.f42411a;
        paint.setStrokeWidth(f11);
        int alpha = paint.getAlpha();
        int i11 = this.f42413c;
        paint.setAlpha(((i11 + (i11 >>> 7)) * alpha) >>> 8);
        paint.setAntiAlias(true);
        float f12 = (seslProgressBar.f1076f / 2.0f) + seslProgressBar.f1088s;
        float width = (seslProgressBar.getWidth() - (seslProgressBar.f1076f / 2.0f)) - seslProgressBar.f1088s;
        float width2 = (seslProgressBar.getWidth() - (seslProgressBar.f1076f / 2.0f)) - seslProgressBar.f1088s;
        RectF rectF = this.f42418h;
        rectF.set(f12, f12, width, width2);
        boolean z9 = seslProgressBar.f1044H;
        boolean z11 = this.f42414d;
        if (z9 && !z11) {
            float fCenterX = rectF.centerX();
            float fCenterY = rectF.centerY();
            if (this.f42417g == null) {
                this.f42417g = new SweepGradient(fCenterX, fCenterY, seslProgressBar.f1051M, seslProgressBar.f1056Q);
            }
            float fFloatValue = (((Float) seslProgressBar.f1062V1.getAnimatedValue()).floatValue() * 360.0f) - 90.0f;
            Matrix matrix = this.f42416f;
            matrix.reset();
            matrix.setRotate(fFloatValue, fCenterX, fCenterY);
            this.f42417g.setLocalMatrix(matrix);
            paint.setShader(this.f42417g);
        } else if (z9) {
            paint.setShader(null);
        }
        int i12 = seslProgressBar.f1095y2;
        int i13 = seslProgressBar.f1093w2;
        int i14 = i12 - i13;
        float f13 = i14 > 0 ? (this.f42415e - i13) / i14 : 0.0f;
        canvas.save();
        if (z11) {
            canvas2 = canvas;
            canvas2.drawArc(rectF, 270.0f, 360.0f, false, paint);
        } else {
            canvas2 = canvas;
            canvas2.drawArc(rectF, 270.0f, f13 * 360.0f, false, paint);
        }
        canvas2.restore();
        paint.setAlpha(alpha);
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        return this.f42420j;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        Paint paint = this.f42411a;
        if (paint.getXfermode() != null) {
            return -3;
        }
        int alpha = paint.getAlpha();
        if (alpha == 0) {
            return -2;
        }
        return alpha == 255 ? -1 : -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onStateChange(int[] iArr) {
        boolean zOnStateChange = super.onStateChange(iArr);
        int colorForState = this.f42412b.getColorForState(iArr, this.f42419i);
        if (this.f42419i != colorForState) {
            this.f42419i = colorForState;
            this.f42411a.setColor(colorForState);
            invalidateSelf();
        }
        return zOnStateChange;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i11) {
        this.f42413c = i11;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.f42411a.setColorFilter(colorFilter);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintList(ColorStateList colorStateList) {
        super.setTintList(colorStateList);
        if (colorStateList != null) {
            this.f42412b = colorStateList;
            int defaultColor = colorStateList.getDefaultColor();
            this.f42419i = defaultColor;
            this.f42411a.setColor(defaultColor);
            invalidateSelf();
        }
    }
}
