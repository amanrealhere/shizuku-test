package p195hi;

import android.animation.ValueAnimator;
import android.view.View;
import com.samsung.android.app.smartcapture.aiassist.p061vi.renderer.CircleRenderer;
import kotlin.jvm.internal.AbstractC6405j;
import p474u9.AbstractC10177l0;

/* JADX INFO: renamed from: hi.a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C5421a implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f25108a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ CircleRenderer f25109b;

    public /* synthetic */ C5421a(CircleRenderer circleRenderer, int i11) {
        this.f25108a = i11;
        this.f25109b = circleRenderer;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator it) {
        int i11 = this.f25108a;
        CircleRenderer circleRenderer = this.f25109b;
        switch (i11) {
            case 0:
                int i12 = CircleRenderer.f12549l;
                AbstractC6405j.m14278f(it, "it");
                View view = (View) circleRenderer.f12550a.get();
                if (view != null) {
                    view.invalidate();
                }
                break;
            case 1:
                int i13 = CircleRenderer.f12549l;
                float fFloatValue = ((Float) AbstractC10177l0.m19437c(it, "animation", "null cannot be cast to non-null type kotlin.Float")).floatValue();
                circleRenderer.f12558i = fFloatValue;
                circleRenderer.f12551b.setFloatUniform("uScale", fFloatValue);
                break;
            case 2:
                int i14 = CircleRenderer.f12549l;
                float fFloatValue2 = ((Float) AbstractC10177l0.m19437c(it, "animation", "null cannot be cast to non-null type kotlin.Float")).floatValue();
                circleRenderer.f12559j = fFloatValue2;
                circleRenderer.f12551b.setFloatUniform("uOpacity", fFloatValue2);
                break;
            case 3:
                int i15 = CircleRenderer.f12549l;
                AbstractC6405j.m14278f(it, "animation");
                View view2 = (View) circleRenderer.f12550a.get();
                if (view2 != null) {
                    view2.invalidate();
                }
                break;
            case 4:
                int i16 = CircleRenderer.f12549l;
                float fFloatValue3 = ((Float) AbstractC10177l0.m19437c(it, "animation", "null cannot be cast to non-null type kotlin.Float")).floatValue();
                circleRenderer.f12558i = fFloatValue3;
                circleRenderer.f12551b.setFloatUniform("uScale", fFloatValue3);
                break;
            default:
                int i17 = CircleRenderer.f12549l;
                float fFloatValue4 = ((Float) AbstractC10177l0.m19437c(it, "animation", "null cannot be cast to non-null type kotlin.Float")).floatValue();
                circleRenderer.f12559j = fFloatValue4;
                circleRenderer.f12551b.setFloatUniform("uOpacity", fFloatValue4);
                break;
        }
    }
}
