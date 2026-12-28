package p300m2;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.style.ReplacementSpan;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: m2.h */
/* JADX INFO: loaded from: classes.dex */
public final class C7083h extends ReplacementSpan {

    /* JADX INFO: renamed from: a */
    public Paint.FontMetricsInt f30243a;

    /* JADX INFO: renamed from: b */
    public int f30244b;

    /* JADX INFO: renamed from: c */
    public int f30245c;

    /* JADX INFO: renamed from: d */
    public boolean f30246d;

    /* JADX INFO: renamed from: a */
    public final Paint.FontMetricsInt m15317a() {
        Paint.FontMetricsInt fontMetricsInt = this.f30243a;
        if (fontMetricsInt != null) {
            return fontMetricsInt;
        }
        AbstractC6405j.m14283k("fontMetrics");
        throw null;
    }

    /* JADX INFO: renamed from: b */
    public final int m15318b() {
        if (this.f30246d) {
            return this.f30245c;
        }
        throw new IllegalStateException("PlaceholderSpan is not laid out yet.");
    }

    @Override // android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i11, int i12, float f11, int i13, int i14, int i15, Paint paint) {
    }

    @Override // android.text.style.ReplacementSpan
    public final int getSize(Paint paint, CharSequence charSequence, int i11, int i12, Paint.FontMetricsInt fontMetricsInt) {
        this.f30246d = true;
        paint.getTextSize();
        this.f30243a = paint.getFontMetricsInt();
        if (m15317a().descent <= m15317a().ascent) {
            throw new IllegalArgumentException("Invalid fontMetrics: line height can not be negative.");
        }
        this.f30244b = (int) Math.ceil(0.0f);
        this.f30245c = (int) Math.ceil(0.0f);
        if (fontMetricsInt != null) {
            fontMetricsInt.ascent = m15317a().ascent;
            fontMetricsInt.descent = m15317a().descent;
            fontMetricsInt.leading = m15317a().leading;
            if (fontMetricsInt.ascent > (-m15318b())) {
                fontMetricsInt.ascent = -m15318b();
            }
            fontMetricsInt.top = Math.min(m15317a().top, fontMetricsInt.ascent);
            fontMetricsInt.bottom = Math.max(m15317a().bottom, fontMetricsInt.descent);
        }
        if (this.f30246d) {
            return this.f30244b;
        }
        throw new IllegalStateException("PlaceholderSpan is not laid out yet.");
    }
}
