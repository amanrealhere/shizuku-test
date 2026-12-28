package p300m2;

import android.text.TextPaint;
import android.text.style.CharacterStyle;

/* JADX INFO: renamed from: m2.j */
/* JADX INFO: loaded from: classes.dex */
public final class C7085j extends CharacterStyle {

    /* JADX INFO: renamed from: a */
    public final boolean f30251a;

    /* JADX INFO: renamed from: b */
    public final boolean f30252b;

    public C7085j(boolean z9, boolean z11) {
        this.f30251a = z9;
        this.f30252b = z11;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.setUnderlineText(this.f30251a);
        textPaint.setStrikeThruText(this.f30252b);
    }
}
