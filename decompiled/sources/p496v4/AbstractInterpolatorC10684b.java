package p496v4;

import android.view.animation.Interpolator;
import com.samsung.android.ocr.AbstractC2834b;

/* JADX INFO: renamed from: v4.b */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractInterpolatorC10684b implements Interpolator {

    /* JADX INFO: renamed from: a */
    public final float[] f42669a;

    /* JADX INFO: renamed from: b */
    public final float f42670b;

    public AbstractInterpolatorC10684b(float[] fArr) {
        this.f42669a = fArr;
        this.f42670b = 1.0f / (fArr.length - 1);
    }

    @Override // android.animation.TimeInterpolator
    public final float getInterpolation(float f11) {
        if (f11 >= 1.0f) {
            return 1.0f;
        }
        if (f11 <= 0.0f) {
            return 0.0f;
        }
        float[] fArr = this.f42669a;
        int iMin = Math.min((int) ((fArr.length - 1) * f11), fArr.length - 2);
        float f12 = this.f42670b;
        float f13 = (f11 - (iMin * f12)) / f12;
        float f14 = fArr[iMin];
        return AbstractC2834b.m8484a(fArr[iMin + 1], f14, f13, f14);
    }
}
