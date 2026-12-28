package p522w9;

import android.graphics.Paint;
import android.text.Layout;
import p275l2.AbstractC6545v;
import p275l2.C6543t;
import p300m2.AbstractC7079d;

/* JADX INFO: renamed from: w9.df */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC11022df {
    /* JADX INFO: renamed from: a */
    public static final float m20362a(Layout layout, int i11, Paint paint) {
        float fAbs;
        float width;
        float lineLeft = layout.getLineLeft(i11);
        C6543t c6543t = AbstractC6545v.f28668a;
        if (layout.getEllipsisCount(i11) <= 0 || layout.getParagraphDirection(i11) != 1 || lineLeft >= 0.0f) {
            return 0.0f;
        }
        float fMeasureText = paint.measureText("…") + (layout.getPrimaryHorizontal(layout.getEllipsisStart(i11) + layout.getLineStart(i11)) - lineLeft);
        Layout.Alignment paragraphAlignment = layout.getParagraphAlignment(i11);
        if ((paragraphAlignment == null ? -1 : AbstractC7079d.f30229a[paragraphAlignment.ordinal()]) == 1) {
            fAbs = Math.abs(lineLeft);
            width = (layout.getWidth() - fMeasureText) / 2.0f;
        } else {
            fAbs = Math.abs(lineLeft);
            width = layout.getWidth() - fMeasureText;
        }
        return width + fAbs;
    }

    /* JADX INFO: renamed from: b */
    public static final float m20363b(Layout layout, int i11, Paint paint) {
        float width;
        float width2;
        C6543t c6543t = AbstractC6545v.f28668a;
        if (layout.getEllipsisCount(i11) <= 0) {
            return 0.0f;
        }
        if (layout.getParagraphDirection(i11) != -1 || layout.getWidth() >= layout.getLineRight(i11)) {
            return 0.0f;
        }
        float fMeasureText = paint.measureText("…") + (layout.getLineRight(i11) - layout.getPrimaryHorizontal(layout.getEllipsisStart(i11) + layout.getLineStart(i11)));
        Layout.Alignment paragraphAlignment = layout.getParagraphAlignment(i11);
        if ((paragraphAlignment != null ? AbstractC7079d.f30229a[paragraphAlignment.ordinal()] : -1) == 1) {
            width = layout.getWidth() - layout.getLineRight(i11);
            width2 = (layout.getWidth() - fMeasureText) / 2.0f;
        } else {
            width = layout.getWidth() - layout.getLineRight(i11);
            width2 = layout.getWidth() - fMeasureText;
        }
        return width - width2;
    }
}
