package p314n3;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.view.Gravity;
import com.samsung.android.ocr.MOCRLang;

/* JADX INFO: renamed from: n3.a */
/* JADX INFO: loaded from: classes.dex */
public final class C7464a extends Drawable {

    /* JADX INFO: renamed from: a */
    public final Bitmap f31234a;

    /* JADX INFO: renamed from: b */
    public final int f31235b;

    /* JADX INFO: renamed from: e */
    public final BitmapShader f31238e;

    /* JADX INFO: renamed from: g */
    public float f31240g;

    /* JADX INFO: renamed from: k */
    public boolean f31244k;

    /* JADX INFO: renamed from: l */
    public final int f31245l;

    /* JADX INFO: renamed from: m */
    public final int f31246m;

    /* JADX INFO: renamed from: c */
    public final int f31236c = 119;

    /* JADX INFO: renamed from: d */
    public final Paint f31237d = new Paint(3);

    /* JADX INFO: renamed from: f */
    public final Matrix f31239f = new Matrix();

    /* JADX INFO: renamed from: h */
    public final Rect f31241h = new Rect();

    /* JADX INFO: renamed from: i */
    public final RectF f31242i = new RectF();

    /* JADX INFO: renamed from: j */
    public boolean f31243j = true;

    public C7464a(Resources resources, Bitmap bitmap) {
        this.f31235b = MOCRLang.GURMUKHI;
        if (resources != null) {
            this.f31235b = resources.getDisplayMetrics().densityDpi;
        }
        this.f31234a = bitmap;
        int i11 = this.f31235b;
        this.f31245l = bitmap.getScaledWidth(i11);
        this.f31246m = bitmap.getScaledHeight(i11);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        this.f31238e = new BitmapShader(bitmap, tileMode, tileMode);
    }

    /* JADX INFO: renamed from: a */
    public final void m15997a(int i11, int i12, int i13, Rect rect, Rect rect2) {
        Gravity.apply(i11, i12, i13, rect, rect2, 0);
    }

    /* JADX INFO: renamed from: b */
    public final void m15998b() {
        if (this.f31243j) {
            boolean z9 = this.f31244k;
            Rect rect = this.f31241h;
            if (z9) {
                int iMin = Math.min(this.f31245l, this.f31246m);
                m15997a(this.f31236c, iMin, iMin, getBounds(), this.f31241h);
                int iMin2 = Math.min(rect.width(), rect.height());
                rect.inset(Math.max(0, (rect.width() - iMin2) / 2), Math.max(0, (rect.height() - iMin2) / 2));
                this.f31240g = iMin2 * 0.5f;
            } else {
                m15997a(this.f31236c, this.f31245l, this.f31246m, getBounds(), this.f31241h);
            }
            RectF rectF = this.f31242i;
            rectF.set(rect);
            BitmapShader bitmapShader = this.f31238e;
            if (bitmapShader != null) {
                float f11 = rectF.left;
                float f12 = rectF.top;
                Matrix matrix = this.f31239f;
                matrix.setTranslate(f11, f12);
                float fWidth = rectF.width();
                Bitmap bitmap = this.f31234a;
                matrix.preScale(fWidth / bitmap.getWidth(), rectF.height() / bitmap.getHeight());
                bitmapShader.setLocalMatrix(matrix);
                this.f31237d.setShader(bitmapShader);
            }
            this.f31243j = false;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Bitmap bitmap = this.f31234a;
        if (bitmap == null) {
            return;
        }
        m15998b();
        Paint paint = this.f31237d;
        if (paint.getShader() == null) {
            canvas.drawBitmap(bitmap, (Rect) null, this.f31241h, paint);
            return;
        }
        RectF rectF = this.f31242i;
        float f11 = this.f31240g;
        canvas.drawRoundRect(rectF, f11, f11, paint);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        return this.f31237d.getAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public final ColorFilter getColorFilter() {
        return this.f31237d.getColorFilter();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return this.f31246m;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return this.f31245l;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        Bitmap bitmap;
        return (this.f31236c != 119 || this.f31244k || (bitmap = this.f31234a) == null || bitmap.hasAlpha() || this.f31237d.getAlpha() < 255 || this.f31240g > 0.05f) ? -3 : -1;
    }

    @Override // android.graphics.drawable.Drawable
    public final void getOutline(Outline outline) {
        m15998b();
        outline.setRoundRect(this.f31241h, this.f31240g);
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        if (this.f31244k) {
            this.f31240g = Math.min(this.f31246m, this.f31245l) / 2;
        }
        this.f31243j = true;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i11) {
        Paint paint = this.f31237d;
        if (i11 != paint.getAlpha()) {
            paint.setAlpha(i11);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.f31237d.setColorFilter(colorFilter);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setDither(boolean z9) {
        this.f31237d.setDither(z9);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setFilterBitmap(boolean z9) {
        this.f31237d.setFilterBitmap(z9);
        invalidateSelf();
    }
}
