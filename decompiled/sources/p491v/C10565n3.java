package p491v;

import android.view.animation.Animation;
import android.view.animation.Transformation;
import androidx.appcompat.widget.SwitchCompat;

/* JADX INFO: renamed from: v.n3 */
/* JADX INFO: loaded from: classes.dex */
public final class C10565n3 extends Animation {

    /* JADX INFO: renamed from: a */
    public final float f42240a;

    /* JADX INFO: renamed from: b */
    public final float f42241b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ SwitchCompat f42242c;

    public C10565n3(SwitchCompat switchCompat, float f11, float f12) {
        this.f42242c = switchCompat;
        this.f42240a = f11;
        this.f42241b = f12 - f11;
    }

    @Override // android.view.animation.Animation
    public final void applyTransformation(float f11, Transformation transformation) {
        this.f42242c.setThumbPosition((this.f42241b * f11) + this.f42240a);
    }
}
