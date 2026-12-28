package p491v;

import android.R;
import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import androidx.appcompat.widget.SeslSeekBar;

/* JADX INFO: renamed from: v.i2 */
/* JADX INFO: loaded from: classes.dex */
public final class C10539i2 implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f42077a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AbstractC10564n2 f42078b;

    public /* synthetic */ C10539i2(AbstractC10564n2 abstractC10564n2, int i11) {
        this.f42077a = i11;
        this.f42078b = abstractC10564n2;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        switch (this.f42077a) {
            case 0:
                AbstractC10564n2.m19838y((SeslSeekBar) this.f42078b, ((Integer) valueAnimator.getAnimatedValue()).intValue());
                break;
            default:
                int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                AbstractC10564n2 abstractC10564n2 = this.f42078b;
                abstractC10564n2.f42202O3 = iIntValue;
                int i11 = abstractC10564n2.f42202O3;
                Drawable drawable = abstractC10564n2.f1047J2;
                if (drawable != null) {
                    Drawable drawableFindDrawableByLayerId = drawable instanceof LayerDrawable ? ((LayerDrawable) drawable).findDrawableByLayerId(R.id.progress) : null;
                    if (drawableFindDrawableByLayerId != null) {
                        drawableFindDrawableByLayerId.setLevel(i11);
                    }
                }
                float f11 = i11 / 10000.0f;
                Drawable drawable2 = abstractC10564n2.f42219f3;
                if (drawable2 != null) {
                    abstractC10564n2.m19843H(abstractC10564n2.getWidth(), drawable2, f11, Integer.MIN_VALUE);
                    abstractC10564n2.invalidate();
                }
                break;
        }
    }
}
