package p420ra;

import android.animation.TypeEvaluator;
import android.graphics.Rect;

/* JADX INFO: renamed from: ra.d */
/* JADX INFO: loaded from: classes.dex */
public final class C8932d implements TypeEvaluator {

    /* JADX INFO: renamed from: a */
    public final Rect f37208a;

    public C8932d(Rect rect) {
        this.f37208a = rect;
    }

    @Override // android.animation.TypeEvaluator
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final Rect evaluate(Rect rect, Rect rect2, float f11) {
        int i11 = rect.left;
        int i12 = i11 + ((int) ((rect2.left - i11) * f11));
        int i13 = rect.top;
        int i14 = i13 + ((int) ((rect2.top - i13) * f11));
        int i15 = rect.right;
        int i16 = i15 + ((int) ((rect2.right - i15) * f11));
        int i17 = rect.bottom;
        int i18 = i17 + ((int) ((rect2.bottom - i17) * f11));
        Rect rect3 = this.f37208a;
        rect3.set(i12, i14, i16, i18);
        return rect3;
    }
}
