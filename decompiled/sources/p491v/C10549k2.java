package p491v;

import android.animation.ValueAnimator;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.view.animation.PathInterpolator;
import com.samsung.android.sdk.cover.ScoverState;
import p205i.AbstractC5542a;
import p304m6.C7200e;

/* JADX INFO: renamed from: v.k2 */
/* JADX INFO: loaded from: classes.dex */
public final class C10549k2 extends Drawable {

    /* JADX INFO: renamed from: a */
    public final Paint f42100a;

    /* JADX INFO: renamed from: b */
    public float f42101b;

    /* JADX INFO: renamed from: c */
    public ColorStateList f42102c;

    /* JADX INFO: renamed from: d */
    public boolean f42103d;

    /* JADX INFO: renamed from: e */
    public final ValueAnimator f42104e;

    /* JADX INFO: renamed from: f */
    public final ValueAnimator f42105f;

    /* JADX INFO: renamed from: g */
    public int f42106g;

    /* JADX INFO: renamed from: h */
    public final float f42107h;

    /* JADX INFO: renamed from: i */
    public final float f42108i;

    /* JADX INFO: renamed from: j */
    public int f42109j;

    /* JADX INFO: renamed from: k */
    public final boolean f42110k;

    /* JADX INFO: renamed from: l */
    public final C7200e f42111l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ AbstractC10564n2 f42112m;

    public C10549k2(AbstractC10564n2 abstractC10564n2, float f11, float f12, ColorStateList colorStateList, boolean z9) {
        this.f42112m = abstractC10564n2;
        Paint paint = new Paint();
        this.f42100a = paint;
        this.f42103d = false;
        this.f42106g = ScoverState.TYPE_NFC_SMART_COVER;
        this.f42111l = new C7200e(this, 1);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
        this.f42102c = colorStateList;
        int defaultColor = colorStateList.getDefaultColor();
        this.f42109j = defaultColor;
        paint.setColor(defaultColor);
        paint.setStrokeWidth(f11);
        this.f42107h = f11;
        this.f42108i = f12;
        this.f42101b = f11 / 2.0f;
        this.f42110k = z9;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f11, f12);
        this.f42104e = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(250L);
        ValueAnimator valueAnimator = this.f42104e;
        PathInterpolator pathInterpolator = AbstractC5542a.f25412a;
        valueAnimator.setInterpolator(pathInterpolator);
        this.f42104e.addUpdateListener(new C10544j2(this, 0));
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(f12, f11);
        this.f42105f = valueAnimatorOfFloat2;
        valueAnimatorOfFloat2.setDuration(250L);
        this.f42105f.setInterpolator(pathInterpolator);
        this.f42105f.addUpdateListener(new C10544j2(this, 1));
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Canvas canvas2;
        Paint paint = this.f42100a;
        int alpha = paint.getAlpha();
        int i11 = this.f42106g;
        paint.setAlpha(((i11 + (i11 >>> 7)) * alpha) >>> 8);
        canvas.save();
        boolean z9 = this.f42110k;
        AbstractC10564n2 abstractC10564n2 = this.f42112m;
        if (z9) {
            canvas2 = canvas;
            float width = (abstractC10564n2.getWidth() - abstractC10564n2.getPaddingLeft()) - abstractC10564n2.getPaddingRight();
            float height = (abstractC10564n2.getHeight() - abstractC10564n2.getPaddingTop()) - abstractC10564n2.getPaddingBottom();
            float f11 = this.f42101b;
            float f12 = height - f11;
            float f13 = width / 2.0f;
            canvas2.drawLine(f13, f12, f13, f11, paint);
        } else {
            float width2 = (abstractC10564n2.getWidth() - abstractC10564n2.getPaddingLeft()) - abstractC10564n2.getPaddingRight();
            float f14 = this.f42101b;
            canvas2 = canvas;
            canvas2.drawLine(f14, abstractC10564n2.getHeight() / 2.0f, width2 - f14, abstractC10564n2.getHeight() / 2.0f, paint);
        }
        canvas2.restore();
        paint.setAlpha(alpha);
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        return this.f42111l;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return (int) this.f42108i;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return (int) this.f42108i;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        Paint paint = this.f42100a;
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
        int colorForState = this.f42102c.getColorForState(iArr, this.f42109j);
        if (this.f42109j != colorForState) {
            this.f42109j = colorForState;
            this.f42100a.setColor(colorForState);
            invalidateSelf();
        }
        boolean z9 = false;
        boolean z11 = false;
        for (int i11 : iArr) {
            if (i11 == 16842910) {
                z9 = true;
            } else if (i11 == 16842919) {
                z11 = true;
            }
        }
        boolean z12 = z9 && z11;
        if (this.f42103d != z12) {
            ValueAnimator valueAnimator = this.f42105f;
            ValueAnimator valueAnimator2 = this.f42104e;
            float f11 = this.f42108i;
            float f12 = this.f42107h;
            if (z12) {
                if (!valueAnimator2.isRunning()) {
                    if (valueAnimator.isRunning()) {
                        valueAnimator.cancel();
                    }
                    valueAnimator2.setFloatValues(f12, f11);
                    valueAnimator2.start();
                }
            } else if (!valueAnimator.isRunning()) {
                if (valueAnimator2.isRunning()) {
                    valueAnimator2.cancel();
                }
                valueAnimator.setFloatValues(f11, f12);
                valueAnimator.start();
            }
            this.f42103d = z12;
        }
        return zOnStateChange;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i11) {
        this.f42106g = i11;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.f42100a.setColorFilter(colorFilter);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintList(ColorStateList colorStateList) {
        super.setTintList(colorStateList);
        if (colorStateList != null) {
            this.f42102c = colorStateList;
            int defaultColor = colorStateList.getDefaultColor();
            this.f42109j = defaultColor;
            this.f42100a.setColor(defaultColor);
            invalidateSelf();
        }
    }
}
