package sj;

import android.animation.ValueAnimator;
import android.view.WindowManager;
import android.widget.LinearLayout;
import com.samsung.android.app.smartcapture.screenrecorder.view.FloatingButtonView;

/* JADX INFO: renamed from: sj.d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C9457d implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f38882a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ FloatingButtonView f38883b;

    public /* synthetic */ C9457d(FloatingButtonView floatingButtonView, int i11) {
        this.f38882a = i11;
        this.f38883b = floatingButtonView;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i11 = this.f38882a;
        FloatingButtonView floatingButtonView = this.f38883b;
        switch (i11) {
            case 0:
                floatingButtonView.getClass();
                int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) floatingButtonView.f14573s.getLayoutParams();
                layoutParams.setMarginStart(iIntValue);
                floatingButtonView.f14573s.setLayoutParams(layoutParams);
                break;
            case 1:
                floatingButtonView.f14511H.setTranslationX(((Integer) valueAnimator.getAnimatedValue()).intValue());
                break;
            default:
                floatingButtonView.getClass();
                int iIntValue2 = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                WindowManager.LayoutParams layoutParams2 = floatingButtonView.f14540b;
                layoutParams2.x = iIntValue2;
                floatingButtonView.f14531W2.updateViewLayout(floatingButtonView.f14542c, layoutParams2);
                break;
        }
    }
}
