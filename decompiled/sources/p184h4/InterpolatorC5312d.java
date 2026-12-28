package p184h4;

import android.view.animation.Interpolator;

/* JADX INFO: renamed from: h4.d */
/* JADX INFO: loaded from: classes.dex */
public final class InterpolatorC5312d implements Interpolator {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C5313e f24635a;

    public InterpolatorC5312d(C5313e c5313e) {
        this.f24635a = c5313e;
    }

    @Override // android.animation.TimeInterpolator
    public final float getInterpolation(float f11) {
        return this.f24635a.f24657u.getInterpolation(f11);
    }
}
