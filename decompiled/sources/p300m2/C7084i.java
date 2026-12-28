package p300m2;

import android.text.TextPaint;
import android.text.style.CharacterStyle;

/* JADX INFO: renamed from: m2.i */
/* JADX INFO: loaded from: classes.dex */
public final class C7084i extends CharacterStyle {

    /* JADX INFO: renamed from: a */
    public final int f30247a;

    /* JADX INFO: renamed from: b */
    public final float f30248b;

    /* JADX INFO: renamed from: c */
    public final float f30249c;

    /* JADX INFO: renamed from: d */
    public final float f30250d;

    public C7084i(int i11, float f11, float f12, float f13) {
        this.f30247a = i11;
        this.f30248b = f11;
        this.f30249c = f12;
        this.f30250d = f13;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.setShadowLayer(this.f30250d, this.f30248b, this.f30249c, this.f30247a);
    }
}
