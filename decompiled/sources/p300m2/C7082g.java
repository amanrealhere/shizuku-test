package p300m2;

import android.graphics.Paint;
import android.text.style.LineHeightSpan;

/* JADX INFO: renamed from: m2.g */
/* JADX INFO: loaded from: classes.dex */
public final class C7082g implements LineHeightSpan {

    /* JADX INFO: renamed from: M */
    public int f30234M;

    /* JADX INFO: renamed from: Q */
    public int f30235Q;

    /* JADX INFO: renamed from: a */
    public final float f30236a;

    /* JADX INFO: renamed from: b */
    public final int f30237b;

    /* JADX INFO: renamed from: c */
    public final boolean f30238c;

    /* JADX INFO: renamed from: d */
    public final boolean f30239d;

    /* JADX INFO: renamed from: e */
    public final float f30240e;

    /* JADX INFO: renamed from: f */
    public int f30241f = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: s */
    public int f30242s = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: H */
    public int f30232H = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: L */
    public int f30233L = Integer.MIN_VALUE;

    public C7082g(float f11, int i11, boolean z9, boolean z11, float f12) {
        this.f30236a = f11;
        this.f30237b = i11;
        this.f30238c = z9;
        this.f30239d = z11;
        this.f30240e = f12;
        if ((0.0f > f12 || f12 > 1.0f) && f12 != -1.0f) {
            throw new IllegalStateException("topRatio should be in [0..1] range or -1");
        }
    }

    @Override // android.text.style.LineHeightSpan
    public final void chooseHeight(CharSequence charSequence, int i11, int i12, int i13, int i14, Paint.FontMetricsInt fontMetricsInt) {
        int i15 = fontMetricsInt.descent;
        int i16 = fontMetricsInt.ascent;
        if (i15 - i16 <= 0) {
            return;
        }
        boolean z9 = i11 == 0;
        boolean z11 = i12 == this.f30237b;
        boolean z12 = this.f30239d;
        boolean z13 = this.f30238c;
        if (z9 && z11 && z13 && z12) {
            return;
        }
        if (this.f30241f == Integer.MIN_VALUE) {
            int i17 = i15 - i16;
            int iCeil = (int) Math.ceil(this.f30236a);
            int i18 = iCeil - i17;
            float fAbs = this.f30240e;
            if (fAbs == -1.0f) {
                fAbs = Math.abs(fontMetricsInt.ascent) / (fontMetricsInt.descent - fontMetricsInt.ascent);
            }
            int iCeil2 = (int) (i18 <= 0 ? Math.ceil(i18 * fAbs) : Math.ceil((1.0f - fAbs) * i18));
            int i19 = fontMetricsInt.descent;
            int i21 = iCeil2 + i19;
            this.f30232H = i21;
            int i22 = i21 - iCeil;
            this.f30242s = i22;
            if (z13) {
                i22 = fontMetricsInt.ascent;
            }
            this.f30241f = i22;
            if (z12) {
                i21 = i19;
            }
            this.f30233L = i21;
            this.f30234M = fontMetricsInt.ascent - i22;
            this.f30235Q = i21 - i19;
        }
        fontMetricsInt.ascent = z9 ? this.f30241f : this.f30242s;
        fontMetricsInt.descent = z11 ? this.f30233L : this.f30232H;
    }
}
