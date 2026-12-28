package p184h4;

import android.view.animation.Interpolator;

/* JADX INFO: renamed from: h4.c */
/* JADX INFO: loaded from: classes.dex */
public final class InterpolatorC5311c implements Interpolator {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f24634a;

    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0002. Please report as an issue. */
    @Override // android.animation.TimeInterpolator
    public final float getInterpolation(float f11) {
        switch (this.f24634a) {
        }
        float f12 = f11 - 1.0f;
        return (f12 * f12 * f12 * f12 * f12) + 1.0f;
    }
}
