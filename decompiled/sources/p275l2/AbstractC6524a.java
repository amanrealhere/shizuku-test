package p275l2;

import android.text.BoringLayout;
import android.text.Layout;
import android.text.TextDirectionHeuristic;
import android.text.TextPaint;
import android.text.TextUtils;

/* JADX INFO: renamed from: l2.a */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC6524a {
    /* JADX INFO: renamed from: a */
    public static final BoringLayout m14546a(CharSequence charSequence, TextPaint textPaint, int i11, Layout.Alignment alignment, float f11, float f12, BoringLayout.Metrics metrics, boolean z9, boolean z11, TextUtils.TruncateAt truncateAt, int i12) {
        return new BoringLayout(charSequence, textPaint, i11, alignment, f11, f12, metrics, z9, truncateAt, i12, z11);
    }

    /* JADX INFO: renamed from: b */
    public static final BoringLayout.Metrics m14547b(CharSequence charSequence, TextPaint textPaint, TextDirectionHeuristic textDirectionHeuristic) {
        return BoringLayout.isBoring(charSequence, textPaint, textDirectionHeuristic, true, null);
    }

    /* JADX INFO: renamed from: c */
    public static final boolean m14548c(BoringLayout boringLayout) {
        return boringLayout.isFallbackLineSpacingEnabled();
    }
}
