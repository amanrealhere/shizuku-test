package gi;

import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.PathInterpolator;
import android.widget.LinearLayout;
import com.samsung.android.app.sdk.deepsky.textextraction.util.AnimationUtil;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.CapsuleAnimationHandler;
import com.samsung.android.app.smartcapture.aiassist.p061vi.AiSelectAnimator;
import com.samsung.android.app.smartcapture.screenshot.toolbar.ToolbarAnimator$showCapsule$1;
import kotlin.jvm.internal.AbstractC6405j;
import p474u9.AbstractC10177l0;

/* JADX INFO: renamed from: gi.a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C5136a implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f24074a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ View f24075b;

    public /* synthetic */ C5136a(View view, int i11) {
        this.f24074a = i11;
        this.f24075b = view;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator animation) {
        int i11 = this.f24074a;
        View view = this.f24075b;
        switch (i11) {
            case 0:
                AiSelectAnimator aiSelectAnimator = AiSelectAnimator.f12476a;
                AbstractC6405j.m14278f(animation, "animation");
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                AbstractC6405j.m14276d(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
                LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
                Object animatedValue = animation.getAnimatedValue();
                AbstractC6405j.m14276d(animatedValue, "null cannot be cast to non-null type kotlin.Int");
                layoutParams2.height = ((Integer) animatedValue).intValue();
                view.setLayoutParams(layoutParams2);
                break;
            case 1:
                AiSelectAnimator aiSelectAnimator2 = AiSelectAnimator.f12476a;
                AbstractC6405j.m14278f(animation, "animation");
                ViewGroup.LayoutParams layoutParams3 = view.getLayoutParams();
                AbstractC6405j.m14276d(layoutParams3, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
                LinearLayout.LayoutParams layoutParams4 = (LinearLayout.LayoutParams) layoutParams3;
                Object animatedValue2 = animation.getAnimatedValue();
                AbstractC6405j.m14276d(animatedValue2, "null cannot be cast to non-null type kotlin.Int");
                layoutParams4.width = ((Integer) animatedValue2).intValue();
                view.setLayoutParams(layoutParams4);
                break;
            case 2:
                AnimationUtil.getValueAnimatorAlongWidth$lambda$1$lambda$0(view, animation);
                break;
            case 3:
                AnimationUtil.getValueAnimatorAlongHeight$lambda$3$lambda$2(view, animation);
                break;
            case 4:
                PathInterpolator pathInterpolator = CapsuleAnimationHandler.f10729h;
                AbstractC6405j.m14278f(animation, "animation");
                if (view.isAttachedToWindow()) {
                    Object animatedValue3 = animation.getAnimatedValue();
                    AbstractC6405j.m14276d(animatedValue3, "null cannot be cast to non-null type kotlin.Float");
                    view.setAlpha(((Float) animatedValue3).floatValue());
                }
                break;
            case 5:
                int i12 = ToolbarAnimator$showCapsule$1.f15211f;
                view.setY(((Float) AbstractC10177l0.m19437c(animation, "animator", "null cannot be cast to non-null type kotlin.Float")).floatValue());
                view.invalidate();
                break;
            default:
                int i13 = ToolbarAnimator$showCapsule$1.f15211f;
                view.getLayoutParams().width = ((Integer) AbstractC10177l0.m19437c(animation, "animation", "null cannot be cast to non-null type kotlin.Int")).intValue();
                view.requestLayout();
                break;
        }
    }
}
