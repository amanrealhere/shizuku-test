package p587yj;

import android.animation.ValueAnimator;
import com.samsung.android.app.smartcapture.screenshot.toolbar.VisionTextBackgroundView;
import p474u9.AbstractC10177l0;

/* JADX INFO: renamed from: yj.b */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C12810b implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f47384a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ VisionTextBackgroundView f47385b;

    public /* synthetic */ C12810b(VisionTextBackgroundView visionTextBackgroundView, int i11) {
        this.f47384a = i11;
        this.f47385b = visionTextBackgroundView;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i11 = this.f47384a;
        VisionTextBackgroundView visionTextBackgroundView = this.f47385b;
        switch (i11) {
            case 0:
                int i12 = VisionTextBackgroundView.f15221H;
                visionTextBackgroundView.f15225d.setAlpha(VisionTextBackgroundView.m7449a(((Float) AbstractC10177l0.m19437c(valueAnimator, "animator", "null cannot be cast to non-null type kotlin.Float")).floatValue()));
                break;
            case 1:
                int i13 = VisionTextBackgroundView.f15221H;
                visionTextBackgroundView.f15224c.setAlpha(VisionTextBackgroundView.m7449a(((Float) AbstractC10177l0.m19437c(valueAnimator, "animator", "null cannot be cast to non-null type kotlin.Float")).floatValue()));
                break;
            case 2:
                int i14 = VisionTextBackgroundView.f15221H;
                visionTextBackgroundView.f15224c.setShadowLayer(VisionTextBackgroundView.m7450b(((Float) AbstractC10177l0.m19437c(valueAnimator, "animator", "null cannot be cast to non-null type kotlin.Float")).floatValue()), 0.0f, 0.0f, -1);
                visionTextBackgroundView.invalidate();
                break;
            case 3:
                int i15 = VisionTextBackgroundView.f15221H;
                visionTextBackgroundView.setAlpha(((Float) AbstractC10177l0.m19437c(valueAnimator, "animator", "null cannot be cast to non-null type kotlin.Float")).floatValue());
                visionTextBackgroundView.invalidate();
                break;
            case 4:
                int i16 = VisionTextBackgroundView.f15221H;
                visionTextBackgroundView.f15223b.setAlpha(VisionTextBackgroundView.m7449a(((Float) AbstractC10177l0.m19437c(valueAnimator, "animator", "null cannot be cast to non-null type kotlin.Float")).floatValue()));
                break;
            case 5:
                int i17 = VisionTextBackgroundView.f15221H;
                visionTextBackgroundView.f15224c.setAlpha(VisionTextBackgroundView.m7449a(((Float) AbstractC10177l0.m19437c(valueAnimator, "animator", "null cannot be cast to non-null type kotlin.Float")).floatValue()));
                visionTextBackgroundView.invalidate();
                break;
            case 6:
                int i18 = VisionTextBackgroundView.f15221H;
                visionTextBackgroundView.f15225d.setAlpha(VisionTextBackgroundView.m7449a(((Float) AbstractC10177l0.m19437c(valueAnimator, "animator", "null cannot be cast to non-null type kotlin.Float")).floatValue()));
                visionTextBackgroundView.invalidate();
                break;
            default:
                int i19 = VisionTextBackgroundView.f15221H;
                float fFloatValue = ((Float) AbstractC10177l0.m19437c(valueAnimator, "animator", "null cannot be cast to non-null type kotlin.Float")).floatValue();
                visionTextBackgroundView.f15224c.setShadowLayer(VisionTextBackgroundView.m7450b(fFloatValue), 0.0f, 0.0f, -1);
                visionTextBackgroundView.f15223b.setShadowLayer(VisionTextBackgroundView.m7450b(fFloatValue), 0.0f, 0.0f, visionTextBackgroundView.f15222a);
                visionTextBackgroundView.invalidate();
                break;
        }
    }
}
