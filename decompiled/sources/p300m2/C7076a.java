package p300m2;

import android.text.TextPaint;
import android.text.style.MetricAffectingSpan;

/* JADX INFO: renamed from: m2.a */
/* JADX INFO: loaded from: classes.dex */
public final class C7076a extends MetricAffectingSpan {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f30225a;

    /* JADX INFO: renamed from: b */
    public final float f30226b;

    public /* synthetic */ C7076a(float f11, int i11) {
        this.f30225a = i11;
        this.f30226b = f11;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        switch (this.f30225a) {
            case 0:
                textPaint.baselineShift += (int) Math.ceil(textPaint.ascent() * this.f30226b);
                break;
            default:
                textPaint.setTextSkewX(textPaint.getTextSkewX() + this.f30226b);
                break;
        }
    }

    @Override // android.text.style.MetricAffectingSpan
    public final void updateMeasureState(TextPaint textPaint) {
        switch (this.f30225a) {
            case 0:
                textPaint.baselineShift += (int) Math.ceil(textPaint.ascent() * this.f30226b);
                break;
            default:
                textPaint.setTextSkewX(textPaint.getTextSkewX() + this.f30226b);
                break;
        }
    }
}
