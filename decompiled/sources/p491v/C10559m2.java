package p491v;

import android.animation.ValueAnimator;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.view.animation.LinearInterpolator;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.sdk.cover.ScoverState;
import p205i.AbstractC5542a;

/* JADX INFO: renamed from: v.m2 */
/* JADX INFO: loaded from: classes.dex */
public final class C10559m2 extends Drawable {

    /* JADX INFO: renamed from: a */
    public final Paint f42164a;

    /* JADX INFO: renamed from: b */
    public final Paint f42165b;

    /* JADX INFO: renamed from: c */
    public ColorStateList f42166c;

    /* JADX INFO: renamed from: d */
    public final int f42167d;

    /* JADX INFO: renamed from: e */
    public int f42168e;

    /* JADX INFO: renamed from: f */
    public final ValueAnimator f42169f;

    /* JADX INFO: renamed from: g */
    public final ValueAnimator f42170g;

    /* JADX INFO: renamed from: h */
    public boolean f42171h;

    /* JADX INFO: renamed from: i */
    public int f42172i;

    /* JADX INFO: renamed from: j */
    public final boolean f42173j;

    /* JADX INFO: renamed from: k */
    public int f42174k;

    /* JADX INFO: renamed from: l */
    public final int f42175l;

    /* JADX INFO: renamed from: m */
    public final Drawable f42176m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ AbstractC10564n2 f42177n;

    public C10559m2(AbstractC10564n2 abstractC10564n2, int i11, ColorStateList colorStateList, boolean z9) {
        this.f42177n = abstractC10564n2;
        Paint paint = new Paint(1);
        this.f42164a = paint;
        Paint paint2 = new Paint(1);
        this.f42165b = paint2;
        this.f42171h = false;
        this.f42172i = ScoverState.TYPE_NFC_SMART_COVER;
        this.f42173j = false;
        this.f42175l = abstractC10564n2.getContext().getResources().getDimensionPixelSize(R.dimen.sesl_seekbar_thumb_stroke);
        this.f42168e = i11;
        this.f42167d = i11;
        this.f42166c = colorStateList;
        this.f42174k = colorStateList.getDefaultColor();
        Paint.Style style = Paint.Style.FILL;
        paint.setStyle(style);
        paint2.setStyle(style);
        paint.setColor(this.f42174k);
        paint2.setColor(abstractC10564n2.getContext().getResources().getColor(R.color.sesl_thumb_control_fill_color_activated));
        this.f42173j = z9;
        Drawable drawable = abstractC10564n2.getContext().getDrawable(R.drawable.sesl_seekbar_background_borderless_expand);
        this.f42176m = drawable;
        if (drawable != null) {
            drawable.setCallback(abstractC10564n2);
        }
        float f11 = i11;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f11, 0.0f);
        this.f42169f = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(100L);
        this.f42169f.setInterpolator(new LinearInterpolator());
        this.f42169f.addUpdateListener(new C10554l2(this, 0));
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, f11);
        this.f42170g = valueAnimatorOfFloat2;
        valueAnimatorOfFloat2.setDuration(300L);
        this.f42170g.setInterpolator(AbstractC5542a.f25413b);
        this.f42170g.addUpdateListener(new C10554l2(this, 1));
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        boolean z9 = this.f42173j;
        AbstractC10564n2 abstractC10564n2 = this.f42177n;
        Drawable drawable = this.f42176m;
        if (drawable != null) {
            drawable.setState(abstractC10564n2.getDrawableState());
            float width = !z9 ? abstractC10564n2.f42188A3 : ((abstractC10564n2.getWidth() - abstractC10564n2.getPaddingLeft()) - abstractC10564n2.getPaddingRight()) / 2.0f;
            float height = !z9 ? abstractC10564n2.getHeight() / 2.0f : abstractC10564n2.f42188A3 - abstractC10564n2.getPaddingLeft();
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int i11 = this.f42167d;
            float intrinsicWidth2 = (intrinsicWidth > 0 ? drawable.getIntrinsicWidth() : i11 * 4) / 2.0f;
            float intrinsicHeight = (drawable.getIntrinsicHeight() > 0 ? drawable.getIntrinsicHeight() : i11 * 4) / 2.0f;
            drawable.setBounds((int) (width - intrinsicWidth2), (int) (height - intrinsicHeight), (int) (width + intrinsicWidth2), (int) (height + intrinsicHeight));
            drawable.draw(canvas);
        }
        Paint paint = this.f42164a;
        int alpha = paint.getAlpha();
        int i12 = this.f42172i;
        paint.setAlpha(((i12 + (i12 >>> 7)) * alpha) >>> 8);
        int i13 = this.f42172i;
        Paint paint2 = this.f42165b;
        paint2.setAlpha(((i13 + (i13 >>> 7)) * alpha) >>> 8);
        canvas.save();
        int i14 = this.f42175l;
        if (z9) {
            float width2 = ((abstractC10564n2.getWidth() - abstractC10564n2.getPaddingLeft()) - abstractC10564n2.getPaddingRight()) / 2.0f;
            canvas.drawCircle(width2, abstractC10564n2.f42188A3 - abstractC10564n2.getPaddingLeft(), this.f42168e, paint);
            canvas.drawCircle(width2, abstractC10564n2.f42188A3 - abstractC10564n2.getPaddingLeft(), this.f42168e - i14, paint2);
        } else {
            canvas.drawCircle(abstractC10564n2.f42188A3, abstractC10564n2.getHeight() / 2.0f, this.f42168e, paint);
            canvas.drawCircle(abstractC10564n2.f42188A3, abstractC10564n2.getHeight() / 2.0f, this.f42168e - i14, paint2);
        }
        canvas.restore();
        paint.setAlpha(alpha);
        paint2.setAlpha(alpha);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return this.f42167d * 2;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return this.f42167d * 2;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        Paint paint = this.f42164a;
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
        int colorForState = this.f42166c.getColorForState(iArr, this.f42174k);
        if (this.f42174k != colorForState) {
            this.f42174k = colorForState;
            this.f42164a.setColor(colorForState);
            invalidateSelf();
        }
        boolean z9 = false;
        boolean z11 = false;
        boolean z12 = false;
        for (int i11 : iArr) {
            if (i11 == 16842910) {
                z11 = true;
            } else if (i11 == 16842919) {
                z12 = true;
            }
        }
        if (z11 && z12) {
            z9 = true;
        }
        if (this.f42171h != z9) {
            if (z9) {
                if (!this.f42169f.isRunning()) {
                    if (this.f42170g.isRunning()) {
                        this.f42170g.cancel();
                    }
                    this.f42169f.start();
                }
            } else if (!this.f42170g.isRunning()) {
                if (this.f42169f.isRunning()) {
                    this.f42169f.cancel();
                }
                this.f42170g.start();
            }
            this.f42171h = z9;
        }
        return zOnStateChange;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i11) {
        this.f42172i = i11;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.f42164a.setColorFilter(colorFilter);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintList(ColorStateList colorStateList) {
        super.setTintList(colorStateList);
        if (colorStateList != null) {
            this.f42166c = colorStateList;
            int colorForState = colorStateList.getColorForState(this.f42177n.getDrawableState(), this.f42174k);
            this.f42174k = colorForState;
            this.f42164a.setColor(colorForState);
            invalidateSelf();
        }
    }
}
