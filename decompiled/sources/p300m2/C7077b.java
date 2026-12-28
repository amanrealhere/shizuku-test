package p300m2;

import android.graphics.Typeface;
import android.text.TextPaint;
import android.text.style.MetricAffectingSpan;

/* JADX INFO: renamed from: m2.b */
/* JADX INFO: loaded from: classes.dex */
public final class C7077b extends MetricAffectingSpan {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f30227a;

    /* JADX INFO: renamed from: b */
    public final Object f30228b;

    public /* synthetic */ C7077b(int i11, Object obj) {
        this.f30227a = i11;
        this.f30228b = obj;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        switch (this.f30227a) {
            case 0:
                textPaint.setFontFeatureSettings((String) this.f30228b);
                break;
            default:
                textPaint.setTypeface((Typeface) this.f30228b);
                break;
        }
    }

    @Override // android.text.style.MetricAffectingSpan
    public final void updateMeasureState(TextPaint textPaint) {
        switch (this.f30227a) {
            case 0:
                textPaint.setFontFeatureSettings((String) this.f30228b);
                break;
            default:
                textPaint.setTypeface((Typeface) this.f30228b);
                break;
        }
    }
}
