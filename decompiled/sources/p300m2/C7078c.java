package p300m2;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.Layout;
import android.text.style.LeadingMarginSpan;
import kotlin.jvm.internal.AbstractC6405j;
import p275l2.AbstractC6545v;
import p275l2.C6543t;
import p522w9.AbstractC11022df;

/* JADX INFO: renamed from: m2.c */
/* JADX INFO: loaded from: classes.dex */
public final class C7078c implements LeadingMarginSpan {
    @Override // android.text.style.LeadingMarginSpan
    public final void drawLeadingMargin(Canvas canvas, Paint paint, int i11, int i12, int i13, int i14, int i15, CharSequence charSequence, int i16, int i17, boolean z9, Layout layout) {
        int lineForOffset;
        if (layout == null || paint == null || (lineForOffset = layout.getLineForOffset(i16)) != layout.getLineCount() - 1) {
            return;
        }
        C6543t c6543t = AbstractC6545v.f28668a;
        if (layout.getEllipsisCount(lineForOffset) > 0) {
            float fM20363b = AbstractC11022df.m20363b(layout, lineForOffset, paint) + AbstractC11022df.m20362a(layout, lineForOffset, paint);
            if (fM20363b == 0.0f) {
                return;
            }
            AbstractC6405j.m14275c(canvas);
            canvas.translate(fM20363b, 0.0f);
        }
    }

    @Override // android.text.style.LeadingMarginSpan
    public final int getLeadingMargin(boolean z9) {
        return 0;
    }
}
