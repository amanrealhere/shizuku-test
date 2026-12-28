package p323nk;

import android.animation.ValueAnimator;
import com.samsung.android.app.smartcapture.smartselect.view.GifResizableCropView;

/* JADX INFO: renamed from: nk.b */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C7555b implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f31642a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ GifResizableCropView f31643b;

    public /* synthetic */ C7555b(GifResizableCropView gifResizableCropView, int i11) {
        this.f31642a = i11;
        this.f31643b = gifResizableCropView;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i11 = this.f31642a;
        GifResizableCropView gifResizableCropView = this.f31643b;
        switch (i11) {
            case 0:
                int i12 = GifResizableCropView.f16147D3;
                gifResizableCropView.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                gifResizableCropView.invalidate();
                break;
            default:
                int i13 = GifResizableCropView.f16147D3;
                gifResizableCropView.getClass();
                gifResizableCropView.f16148A3 = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                gifResizableCropView.invalidate();
                break;
        }
    }
}
