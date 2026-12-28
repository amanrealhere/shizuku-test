package p420ra;

import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.TextUtils;
import com.google.android.material.textfield.TextInputLayout;
import com.google.protobuf.EnumC1814f0;
import p234j5.C6099a;

/* JADX INFO: renamed from: ra.f */
/* JADX INFO: loaded from: classes.dex */
public final class C8934f {

    /* JADX INFO: renamed from: a */
    public CharSequence f37209a;

    /* JADX INFO: renamed from: b */
    public final TextPaint f37210b;

    /* JADX INFO: renamed from: c */
    public final int f37211c;

    /* JADX INFO: renamed from: d */
    public int f37212d;

    /* JADX INFO: renamed from: k */
    public boolean f37219k;

    /* JADX INFO: renamed from: m */
    public InterfaceC8935g f37221m;

    /* JADX INFO: renamed from: e */
    public Layout.Alignment f37213e = Layout.Alignment.ALIGN_NORMAL;

    /* JADX INFO: renamed from: f */
    public int f37214f = EnumC1814f0.EDITION_MAX_VALUE;

    /* JADX INFO: renamed from: g */
    public float f37215g = 0.0f;

    /* JADX INFO: renamed from: h */
    public float f37216h = 1.0f;

    /* JADX INFO: renamed from: i */
    public int f37217i = 1;

    /* JADX INFO: renamed from: j */
    public boolean f37218j = true;

    /* JADX INFO: renamed from: l */
    public TextUtils.TruncateAt f37220l = null;

    public C8934f(CharSequence charSequence, TextPaint textPaint, int i11) {
        this.f37209a = charSequence;
        this.f37210b = textPaint;
        this.f37211c = i11;
        this.f37212d = charSequence.length();
    }

    /* JADX INFO: renamed from: a */
    public final StaticLayout m18229a() {
        if (this.f37209a == null) {
            this.f37209a = "";
        }
        int iMax = Math.max(0, this.f37211c);
        CharSequence charSequenceEllipsize = this.f37209a;
        int i11 = this.f37214f;
        TextPaint textPaint = this.f37210b;
        if (i11 == 1) {
            charSequenceEllipsize = TextUtils.ellipsize(charSequenceEllipsize, textPaint, iMax, this.f37220l);
        }
        int iMin = Math.min(charSequenceEllipsize.length(), this.f37212d);
        this.f37212d = iMin;
        if (this.f37219k && this.f37214f == 1) {
            this.f37213e = Layout.Alignment.ALIGN_OPPOSITE;
        }
        StaticLayout.Builder builderObtain = StaticLayout.Builder.obtain(charSequenceEllipsize, 0, iMin, textPaint, iMax);
        builderObtain.setAlignment(this.f37213e);
        builderObtain.setIncludePad(this.f37218j);
        builderObtain.setTextDirection(this.f37219k ? TextDirectionHeuristics.RTL : TextDirectionHeuristics.LTR);
        TextUtils.TruncateAt truncateAt = this.f37220l;
        if (truncateAt != null) {
            builderObtain.setEllipsize(truncateAt);
        }
        builderObtain.setMaxLines(this.f37214f);
        float f11 = this.f37215g;
        if (f11 != 0.0f || this.f37216h != 1.0f) {
            builderObtain.setLineSpacing(f11, this.f37216h);
        }
        if (this.f37214f > 1) {
            builderObtain.setHyphenationFrequency(this.f37217i);
        }
        InterfaceC8935g interfaceC8935g = this.f37221m;
        if (interfaceC8935g != null) {
            builderObtain.setBreakStrategy(((TextInputLayout) ((C6099a) interfaceC8935g).f27184b).f7315p2.getBreakStrategy());
        }
        return builderObtain.build();
    }
}
