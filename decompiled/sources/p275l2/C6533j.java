package p275l2;

import android.text.BoringLayout;
import android.text.Layout;
import android.text.Spanned;
import android.text.TextPaint;
import p300m2.C7080e;
import p300m2.C7081f;

/* JADX INFO: renamed from: l2.j */
/* JADX INFO: loaded from: classes.dex */
public final class C6533j {

    /* JADX INFO: renamed from: a */
    public final CharSequence f28627a;

    /* JADX INFO: renamed from: b */
    public final TextPaint f28628b;

    /* JADX INFO: renamed from: c */
    public final int f28629c;

    /* JADX INFO: renamed from: d */
    public float f28630d = Float.NaN;

    /* JADX INFO: renamed from: e */
    public float f28631e = Float.NaN;

    /* JADX INFO: renamed from: f */
    public BoringLayout.Metrics f28632f;

    /* JADX INFO: renamed from: g */
    public boolean f28633g;

    public C6533j(CharSequence charSequence, TextPaint textPaint, int i11) {
        this.f28627a = charSequence;
        this.f28628b = textPaint;
        this.f28629c = i11;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x006d  */
    /* JADX WARN: Code duplicated, block: B:30:0x0076  */
    /* JADX INFO: renamed from: a */
    public final float m14571a() {
        if (!Float.isNaN(this.f28630d)) {
            return this.f28630d;
        }
        boolean z9 = this.f28633g;
        TextPaint textPaint = this.f28628b;
        CharSequence charSequence = this.f28627a;
        if (!z9) {
            this.f28632f = AbstractC6524a.m14547b(charSequence, textPaint, AbstractC6545v.m14587a(this.f28629c));
            this.f28633g = true;
        }
        BoringLayout.Metrics metrics = this.f28632f;
        float fCeil = metrics != null ? metrics.width : -1;
        if (fCeil < 0.0f) {
            fCeil = (float) Math.ceil(Layout.getDesiredWidth(charSequence, 0, charSequence.length(), textPaint));
        }
        if (fCeil != 0.0f) {
            if (charSequence instanceof Spanned) {
                Spanned spanned = (Spanned) charSequence;
                if (spanned.nextSpanTransition(-1, spanned.length(), C7081f.class) != spanned.length() || spanned.nextSpanTransition(-1, spanned.length(), C7080e.class) != spanned.length()) {
                    fCeil += 0.5f;
                } else if (textPaint.getLetterSpacing() != 0.0f) {
                    fCeil += 0.5f;
                }
            } else if (textPaint.getLetterSpacing() != 0.0f) {
                fCeil += 0.5f;
            }
        }
        this.f28630d = fCeil;
        return fCeil;
    }
}
