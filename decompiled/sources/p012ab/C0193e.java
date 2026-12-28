package p012ab;

import android.view.View;
import androidx.core.widget.C0318h0;
import androidx.dynamicanimation.animation.DynamicAnimation;
import com.google.android.material.oneui.floatingdock.FloatingPaneLayout;

/* JADX INFO: renamed from: ab.e */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0193e implements DynamicAnimation.OnAnimationUpdateListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f564a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ View f565b;

    public /* synthetic */ C0193e(View view, int i11) {
        this.f564a = i11;
        this.f565b = view;
    }

    @Override // androidx.dynamicanimation.animation.DynamicAnimation.OnAnimationUpdateListener
    /* JADX INFO: renamed from: e */
    public final void mo464e(DynamicAnimation dynamicAnimation, float f11, float f12) {
        int i11 = this.f564a;
        View view = this.f565b;
        switch (i11) {
            case 0:
                FloatingPaneLayout floatingPaneLayout = (FloatingPaneLayout) view;
                floatingPaneLayout.f7128f = f11;
                floatingPaneLayout.invalidate();
                break;
            case 1:
                ((C0214z) view).f647o2.getClass();
                break;
            default:
                C0318h0 c0318h0 = (C0318h0) view;
                float f13 = f11 / 10000.0f;
                c0318h0.setScaleX(f13);
                c0318h0.setScaleY(f13);
                break;
        }
    }
}
