package p044c4;

import android.animation.ValueAnimator;
import android.view.View;

/* JADX INFO: renamed from: c4.i */
/* JADX INFO: loaded from: classes.dex */
public final class C1538i {

    /* JADX INFO: renamed from: a */
    public ValueAnimator f6238a;

    /* JADX INFO: renamed from: b */
    public int f6239b = 0;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C1543n f6240c;

    public /* synthetic */ C1538i(C1543n c1543n) {
        this.f6240c = c1543n;
    }

    /* JADX INFO: renamed from: a */
    public void m3415a() {
        ValueAnimator valueAnimator = this.f6238a;
        if (valueAnimator == null || !valueAnimator.isRunning()) {
            return;
        }
        this.f6238a.cancel();
    }

    /* JADX INFO: renamed from: b */
    public void m3416b(final int i11, boolean z9) {
        if (!z9) {
            this.f6239b = i11;
            return;
        }
        final int i12 = this.f6239b;
        if (i12 != i11) {
            m3415a();
            this.f6239b = i12;
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.f6238a = valueAnimatorOfFloat;
            valueAnimatorOfFloat.setDuration(300L);
            this.f6238a.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: c4.l
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    C1538i c1538i = this.f6250a;
                    c1538i.getClass();
                    float animatedFraction = valueAnimator.getAnimatedFraction();
                    int i13 = i12;
                    c1538i.f6239b = (int) (((i11 - i13) * animatedFraction) + i13);
                    View view = c1538i.f6240c.f6281m;
                    if (view != null) {
                        view.invalidate();
                    }
                }
            });
            this.f6238a.addListener(new C1542m(this, i11));
            this.f6238a.start();
        }
    }
}
