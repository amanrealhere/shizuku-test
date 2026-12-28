package p491v;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import androidx.appcompat.widget.SeslProgressBar;
import androidx.core.widget.C0332s;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.sdk.cover.ScoverState;

/* JADX INFO: renamed from: v.a3 */
/* JADX INFO: loaded from: classes.dex */
public final class C10496a3 extends Drawable {

    /* JADX INFO: renamed from: a */
    public final Paint f41983a;

    /* JADX INFO: renamed from: b */
    public int f41984b;

    /* JADX INFO: renamed from: c */
    public final int f41985c;

    /* JADX INFO: renamed from: d */
    public int f41986d;

    /* JADX INFO: renamed from: e */
    public final boolean f41987e;

    /* JADX INFO: renamed from: f */
    public final int[] f41988f;

    /* JADX INFO: renamed from: g */
    public final float[] f41989g;

    /* JADX INFO: renamed from: h */
    public final RectF f41990h;

    /* JADX INFO: renamed from: i */
    public final RectF f41991i;

    /* JADX INFO: renamed from: j */
    public final Matrix f41992j;

    /* JADX INFO: renamed from: k */
    public LinearGradient f41993k;

    /* JADX INFO: renamed from: l */
    public final C10614x2 f41994l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ SeslProgressBar f41995m;

    public C10496a3(SeslProgressBar seslProgressBar, int i11) {
        this.f41995m = seslProgressBar;
        Paint paint = new Paint();
        this.f41983a = paint;
        this.f41984b = 0;
        this.f41986d = ScoverState.TYPE_NFC_SMART_COVER;
        this.f41990h = new RectF();
        this.f41991i = new RectF();
        this.f41992j = new Matrix();
        this.f41994l = new C10614x2(this, 1);
        this.f41987e = true;
        this.f41985c = i11;
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(i11);
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        float f11;
        Rect bounds = getBounds();
        if (bounds.width() <= 0 || bounds.height() <= 0) {
            return;
        }
        SeslProgressBar seslProgressBar = this.f41995m;
        float dimensionPixelSize = seslProgressBar.getResources().getDimensionPixelSize(R.dimen.sesl_progress_bar_height) / 2.0f;
        float fExactCenterY = bounds.exactCenterY();
        float f12 = fExactCenterY - dimensionPixelSize;
        float f13 = fExactCenterY + dimensionPixelSize;
        Paint paint = this.f41983a;
        int alpha = paint.getAlpha();
        int i11 = this.f41986d;
        paint.setAlpha(((i11 + (i11 >>> 7)) * alpha) >>> 8);
        if (!this.f41987e) {
            int i12 = seslProgressBar.f1095y2;
            int i13 = seslProgressBar.f1093w2;
            int i14 = i12 - i13;
            float fWidth = bounds.width() * (i14 > 0 ? (this.f41984b - i13) / i14 : 0.0f);
            if (fWidth > 0.0f) {
                if (this.f41993k == null) {
                    f11 = 0.0f;
                    this.f41993k = new LinearGradient(bounds.left, f12, bounds.right, f12, this.f41988f, this.f41989g, Shader.TileMode.REPEAT);
                } else {
                    f11 = 0.0f;
                }
                float fFloatValue = ((Float) seslProgressBar.f1062V1.getAnimatedValue()).floatValue() * bounds.width();
                Matrix matrix = this.f41992j;
                matrix.setTranslate(fFloatValue, f11);
                this.f41993k.setLocalMatrix(matrix);
                paint.setShader(this.f41993k);
                float f14 = bounds.left;
                RectF rectF = this.f41991i;
                rectF.set(f14, f12, f14 + fWidth, f13);
                canvas.drawRoundRect(rectF, dimensionPixelSize, dimensionPixelSize, paint);
            }
            paint.setAlpha(alpha);
        }
        paint.setColor(this.f41985c);
        paint.setShader(null);
        float f15 = bounds.left;
        float f16 = bounds.right;
        RectF rectF2 = this.f41990h;
        rectF2.set(f15, f12, f16, f13);
        canvas.drawRoundRect(rectF2, dimensionPixelSize, dimensionPixelSize, paint);
        paint.setAlpha(alpha);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        Paint paint = this.f41983a;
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
    public final void setAlpha(int i11) {
        if (this.f41986d != i11) {
            this.f41986d = i11;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.f41983a.setColorFilter(colorFilter);
        invalidateSelf();
    }

    public C10496a3(SeslProgressBar seslProgressBar, int[] iArr, float[] fArr) {
        this.f41995m = seslProgressBar;
        Paint paint = new Paint();
        this.f41983a = paint;
        this.f41984b = 0;
        this.f41986d = ScoverState.TYPE_NFC_SMART_COVER;
        this.f41990h = new RectF();
        this.f41991i = new RectF();
        this.f41992j = new Matrix();
        this.f41994l = new C10614x2(this, 1);
        this.f41987e = false;
        this.f41988f = iArr;
        this.f41989g = fArr;
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.FILL);
        paint.setStrokeCap(Paint.Cap.ROUND);
        seslProgressBar.f1062V1 = SeslProgressBar.m668a(seslProgressBar, new C0332s(19, this));
    }
}
