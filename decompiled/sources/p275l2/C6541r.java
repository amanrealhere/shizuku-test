package p275l2;

import android.text.Layout;
import android.text.TextDirectionHeuristic;
import android.text.TextPaint;
import android.text.TextUtils;

/* JADX INFO: renamed from: l2.r */
/* JADX INFO: loaded from: classes.dex */
public final class C6541r {

    /* JADX INFO: renamed from: a */
    public final CharSequence f28635a;

    /* JADX INFO: renamed from: b */
    public final int f28636b;

    /* JADX INFO: renamed from: c */
    public final TextPaint f28637c;

    /* JADX INFO: renamed from: d */
    public final int f28638d;

    /* JADX INFO: renamed from: e */
    public final TextDirectionHeuristic f28639e;

    /* JADX INFO: renamed from: f */
    public final Layout.Alignment f28640f;

    /* JADX INFO: renamed from: g */
    public final int f28641g;

    /* JADX INFO: renamed from: h */
    public final TextUtils.TruncateAt f28642h;

    /* JADX INFO: renamed from: i */
    public final int f28643i;

    /* JADX INFO: renamed from: j */
    public final int f28644j;

    /* JADX INFO: renamed from: k */
    public final boolean f28645k;

    /* JADX INFO: renamed from: l */
    public final int f28646l;

    /* JADX INFO: renamed from: m */
    public final int f28647m;

    /* JADX INFO: renamed from: n */
    public final int f28648n;

    /* JADX INFO: renamed from: o */
    public final int f28649o;

    public C6541r(CharSequence charSequence, int i11, TextPaint textPaint, int i12, TextDirectionHeuristic textDirectionHeuristic, Layout.Alignment alignment, int i13, TextUtils.TruncateAt truncateAt, int i14, int i15, boolean z9, int i16, int i17, int i18, int i19) {
        this.f28635a = charSequence;
        this.f28636b = i11;
        this.f28637c = textPaint;
        this.f28638d = i12;
        this.f28639e = textDirectionHeuristic;
        this.f28640f = alignment;
        this.f28641g = i13;
        this.f28642h = truncateAt;
        this.f28643i = i14;
        this.f28644j = i15;
        this.f28645k = z9;
        this.f28646l = i16;
        this.f28647m = i17;
        this.f28648n = i18;
        this.f28649o = i19;
        if (i11 < 0) {
            throw new IllegalArgumentException("invalid start value");
        }
        int length = charSequence.length();
        if (i11 < 0 || i11 > length) {
            throw new IllegalArgumentException("invalid end value");
        }
        if (i13 < 0) {
            throw new IllegalArgumentException("invalid maxLines value");
        }
        if (i12 < 0) {
            throw new IllegalArgumentException("invalid width value");
        }
        if (i14 < 0) {
            throw new IllegalArgumentException("invalid ellipsizedWidth value");
        }
    }
}
