package p120ef;

import android.animation.ValueAnimator;
import android.view.ViewGroup;
import android.view.animation.PathInterpolator;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.samsung.android.aidrawing.view.anim.StyleSpinnerAnimator;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.CapsuleAnimationHandler;
import com.samsung.android.app.smartcapture.smartselect.util.SmartSelectAnimator;
import kotlin.jvm.internal.AbstractC6405j;
import p474u9.AbstractC10177l0;

/* JADX INFO: renamed from: ef.c */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C4262c implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f21501a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ LinearLayout f21502b;

    public /* synthetic */ C4262c(LinearLayout linearLayout, int i11) {
        this.f21501a = i11;
        this.f21502b = linearLayout;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i11 = this.f21501a;
        LinearLayout linearLayout = this.f21502b;
        switch (i11) {
            case 0:
                int i12 = StyleSpinnerAnimator.f9655g;
                int iIntValue = ((Integer) AbstractC10177l0.m19437c(valueAnimator, "animation", "null cannot be cast to non-null type kotlin.Int")).intValue();
                ViewGroup.LayoutParams layoutParams = linearLayout.getLayoutParams();
                AbstractC6405j.m14276d(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                layoutParams.width = iIntValue;
                linearLayout.setLayoutParams(layoutParams);
                break;
            case 1:
                SmartSelectAnimator smartSelectAnimator = SmartSelectAnimator.f16135a;
                int iIntValue2 = ((Integer) AbstractC10177l0.m19437c(valueAnimator, "animation", "null cannot be cast to non-null type kotlin.Int")).intValue();
                ViewGroup.LayoutParams layoutParams2 = linearLayout.getLayoutParams();
                AbstractC6405j.m14276d(layoutParams2, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
                FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) layoutParams2;
                layoutParams3.width = iIntValue2 * 2;
                linearLayout.setLayoutParams(layoutParams3);
                break;
            default:
                PathInterpolator pathInterpolator = CapsuleAnimationHandler.f10729h;
                int iIntValue3 = ((Integer) AbstractC10177l0.m19437c(valueAnimator, "animation", "null cannot be cast to non-null type kotlin.Int")).intValue();
                ViewGroup.LayoutParams layoutParams4 = linearLayout.getLayoutParams();
                layoutParams4.width = iIntValue3;
                linearLayout.setLayoutParams(layoutParams4);
                break;
        }
    }
}
