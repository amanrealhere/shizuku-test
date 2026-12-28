package p278l5;

import android.animation.ValueAnimator;
import androidx.picker.widget.C0581a;
import androidx.picker.widget.SeslNumberPicker;

/* JADX INFO: renamed from: l5.z */
/* JADX INFO: loaded from: classes.dex */
public final class C6617z implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f28922a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C0581a f28923b;

    public /* synthetic */ C6617z(C0581a c0581a, int i11) {
        this.f28922a = i11;
        this.f28923b = c0581a;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        switch (this.f28922a) {
            case 0:
                float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                C0581a c0581a = this.f28923b;
                c0581a.f2448R0 = fFloatValue;
                ((SeslNumberPicker) c0581a.f19914b).invalidate();
                break;
            default:
                int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                C0581a c0581a2 = this.f28923b;
                c0581a2.f2515w0 = iIntValue;
                ((SeslNumberPicker) c0581a2.f19914b).invalidate();
                break;
        }
    }
}
