package p027b4;

import android.text.PrecomputedText;
import android.text.TextDirectionHeuristic;
import android.text.TextPaint;
import android.text.TextUtils;
import com.samsung.android.sdk.routines.p070v3.data.parameter.representation.ParameterRepresentation;
import java.util.Objects;

/* JADX INFO: renamed from: b4.c */
/* JADX INFO: loaded from: classes.dex */
public final class C0995c {

    /* JADX INFO: renamed from: a */
    public final TextPaint f4142a;

    /* JADX INFO: renamed from: b */
    public final TextDirectionHeuristic f4143b;

    /* JADX INFO: renamed from: c */
    public final int f4144c;

    /* JADX INFO: renamed from: d */
    public final int f4145d;

    public C0995c(PrecomputedText.Params params) {
        this.f4142a = params.getTextPaint();
        this.f4143b = params.getTextDirection();
        this.f4144c = params.getBreakStrategy();
        this.f4145d = params.getHyphenationFrequency();
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C0995c)) {
            return false;
        }
        C0995c c0995c = (C0995c) obj;
        if (this.f4144c != c0995c.f4144c || this.f4145d != c0995c.f4145d) {
            return false;
        }
        TextPaint textPaint = this.f4142a;
        float textSize = textPaint.getTextSize();
        TextPaint textPaint2 = c0995c.f4142a;
        if (textSize != textPaint2.getTextSize() || textPaint.getTextScaleX() != textPaint2.getTextScaleX() || textPaint.getTextSkewX() != textPaint2.getTextSkewX() || textPaint.getLetterSpacing() != textPaint2.getLetterSpacing() || !TextUtils.equals(textPaint.getFontFeatureSettings(), textPaint2.getFontFeatureSettings()) || textPaint.getFlags() != textPaint2.getFlags() || !textPaint.getTextLocales().equals(textPaint2.getTextLocales())) {
            return false;
        }
        if (textPaint.getTypeface() == null) {
            if (textPaint2.getTypeface() != null) {
                return false;
            }
        } else if (!textPaint.getTypeface().equals(textPaint2.getTypeface())) {
            return false;
        }
        return this.f4143b == c0995c.f4143b;
    }

    public final int hashCode() {
        TextPaint textPaint = this.f4142a;
        return Objects.hash(Float.valueOf(textPaint.getTextSize()), Float.valueOf(textPaint.getTextScaleX()), Float.valueOf(textPaint.getTextSkewX()), Float.valueOf(textPaint.getLetterSpacing()), Integer.valueOf(textPaint.getFlags()), textPaint.getTextLocales(), textPaint.getTypeface(), Boolean.valueOf(textPaint.isElegantTextHeight()), this.f4143b, Integer.valueOf(this.f4144c), Integer.valueOf(this.f4145d));
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("{");
        StringBuilder sb3 = new StringBuilder("textSize=");
        TextPaint textPaint = this.f4142a;
        sb3.append(textPaint.getTextSize());
        sb2.append(sb3.toString());
        sb2.append(", textScaleX=" + textPaint.getTextScaleX());
        sb2.append(", textSkewX=" + textPaint.getTextSkewX());
        sb2.append(", letterSpacing=" + textPaint.getLetterSpacing());
        sb2.append(", elegantTextHeight=" + textPaint.isElegantTextHeight());
        sb2.append(", textLocale=" + textPaint.getTextLocales());
        sb2.append(", typeface=" + textPaint.getTypeface());
        sb2.append(", variationSettings=" + textPaint.getFontVariationSettings());
        sb2.append(", textDir=" + this.f4143b);
        sb2.append(", breakStrategy=" + this.f4144c);
        sb2.append(", hyphenationFrequency=" + this.f4145d);
        sb2.append(ParameterRepresentation.LINKED_PATTERN_SUBSEQUENT);
        return sb2.toString();
    }
}
