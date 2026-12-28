package p195hi;

import android.animation.ValueAnimator;
import android.view.View;
import com.samsung.android.app.smartcapture.aiassist.p061vi.renderer.OutlineRenderer;
import p474u9.AbstractC10177l0;

/* JADX INFO: renamed from: hi.d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C5424d implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f25116a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ OutlineRenderer f25117b;

    public /* synthetic */ C5424d(OutlineRenderer outlineRenderer, int i11) {
        this.f25116a = i11;
        this.f25117b = outlineRenderer;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i11 = this.f25116a;
        OutlineRenderer outlineRenderer = this.f25117b;
        switch (i11) {
            case 0:
                int i12 = OutlineRenderer.f12589I;
                outlineRenderer.m6129e(((Float) AbstractC10177l0.m19437c(valueAnimator, "animation", "null cannot be cast to non-null type kotlin.Float")).floatValue());
                break;
            default:
                int i13 = OutlineRenderer.f12589I;
                outlineRenderer.f12594E = ((Float) AbstractC10177l0.m19437c(valueAnimator, "it", "null cannot be cast to non-null type kotlin.Float")).floatValue();
                View view = (View) outlineRenderer.f12598a.get();
                if (view != null) {
                    view.invalidate();
                }
                break;
        }
    }
}
