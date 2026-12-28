package p300m2;

import android.text.TextPaint;
import android.text.style.MetricAffectingSpan;

/* JADX INFO: renamed from: m2.e */
/* JADX INFO: loaded from: classes.dex */
public final class C7080e extends MetricAffectingSpan {

    /* JADX INFO: renamed from: a */
    public final float f30230a;

    public C7080e(float f11) {
        this.f30230a = f11;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.setLetterSpacing(this.f30230a);
    }

    @Override // android.text.style.MetricAffectingSpan
    public final void updateMeasureState(TextPaint textPaint) {
        textPaint.setLetterSpacing(this.f30230a);
    }
}
