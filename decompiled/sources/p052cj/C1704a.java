package p052cj;

import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import com.samsung.android.sesl.visualeffect.surfaceeffects.ripple.RippleAnimation;
import kotlin.jvm.functions.Function1;
import p474u9.AbstractC10177l0;

/* JADX INFO: renamed from: cj.a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1704a implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f6734a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ float f6735b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ float f6736c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f6737d;

    public /* synthetic */ C1704a(float f11, float f12, Function1 function1) {
        this.f6734a = 3;
        this.f6735b = f11;
        this.f6736c = f12;
        this.f6737d = function1;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        switch (this.f6734a) {
            case 0:
                View view = (View) this.f6737d;
                float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                layoutParams.width = (int) (this.f6735b * fFloatValue);
                layoutParams.height = (int) (fFloatValue * this.f6736c);
                view.setLayoutParams(layoutParams);
                break;
            case 1:
                RippleAnimation.play$lambda$2((RippleAnimation) this.f6737d, this.f6735b, this.f6736c, valueAnimator);
                break;
            case 2:
                com.samsung.android.uikit.visualeffect.surfaceeffects.ripple.RippleAnimation.play$lambda$2((com.samsung.android.uikit.visualeffect.surfaceeffects.ripple.RippleAnimation) this.f6737d, this.f6735b, this.f6736c, valueAnimator);
                break;
            default:
                Function1 function1 = (Function1) this.f6737d;
                float fFloatValue2 = ((Float) AbstractC10177l0.m19437c(valueAnimator, "va", "null cannot be cast to non-null type kotlin.Float")).floatValue();
                float f11 = this.f6736c;
                float f12 = this.f6735b;
                function1.invoke(Float.valueOf(((f11 - f12) * fFloatValue2) + f12));
                break;
        }
    }

    public /* synthetic */ C1704a(Object obj, float f11, float f12, int i11) {
        this.f6734a = i11;
        this.f6737d = obj;
        this.f6735b = f11;
        this.f6736c = f12;
    }
}
