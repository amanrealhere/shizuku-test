package p144fa;

import android.animation.ValueAnimator;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.appbar.CollapsingToolbarLayout;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.textfield.TextInputLayout;
import p191hb.C5375g;
import p191hb.C5377i;
import p367p5.C8145l;

/* JADX INFO: renamed from: fa.o */
/* JADX INFO: loaded from: classes.dex */
public final class C4708o implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f23004a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f23005b;

    public /* synthetic */ C4708o(int i11, Object obj) {
        this.f23004a = i11;
        this.f23005b = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        switch (this.f23004a) {
            case 0:
                ((CollapsingToolbarLayout) this.f23005b).setScrimAlpha(((Integer) valueAnimator.getAnimatedValue()).intValue());
                break;
            case 1:
                float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                C5377i c5377i = ((BottomSheetBehavior) this.f23005b).f7040L;
                if (c5377i != null) {
                    C5375g c5375g = c5377i.f24931b;
                    if (c5375g.f24912j != fFloatValue) {
                        c5375g.f24912j = fFloatValue;
                        c5377i.f24935f = true;
                        c5377i.f24947s = true;
                        c5377i.invalidateSelf();
                    }
                }
                break;
            case 2:
                ((TabLayout) this.f23005b).scrollTo(((Integer) valueAnimator.getAnimatedValue()).intValue(), 0);
                break;
            case 3:
                ((TextInputLayout) this.f23005b).f7314o3.m18200A(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 4:
                int iFloatValue = (int) (((Float) valueAnimator.getAnimatedValue()).floatValue() * 255.0f);
                C8145l c8145l = (C8145l) this.f23005b;
                c8145l.f34429c.setAlpha(iFloatValue);
                c8145l.f34430d.setAlpha(iFloatValue);
                c8145l.f34445s.invalidate();
                break;
            default:
                RecyclerView recyclerView = (RecyclerView) this.f23005b;
                recyclerView.f2824q4 = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                recyclerView.invalidate();
                break;
        }
    }
}
