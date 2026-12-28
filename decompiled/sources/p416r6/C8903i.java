package p416r6;

import android.animation.ValueAnimator;
import androidx.viewpager2.widget.ViewPager2;

/* JADX INFO: renamed from: r6.i */
/* JADX INFO: loaded from: classes.dex */
public final class C8903i implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f37089a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ViewPager2 f37090b;

    public /* synthetic */ C8903i(ViewPager2 viewPager2, int i11) {
        this.f37089a = i11;
        this.f37090b = viewPager2;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        switch (this.f37089a) {
            case 0:
                float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ViewPager2 viewPager2 = this.f37090b;
                viewPager2.f3410r2 = fFloatValue;
                ViewPager2.m2124a(viewPager2);
                break;
            default:
                float fFloatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ViewPager2 viewPager3 = this.f37090b;
                viewPager3.f3410r2 = fFloatValue2;
                ViewPager2.m2124a(viewPager3);
                break;
        }
    }
}
