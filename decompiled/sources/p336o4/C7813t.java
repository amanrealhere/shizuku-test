package p336o4;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.ReplacementSpan;
import aq.C0726b0;
import java.nio.ByteBuffer;
import p366p4.C8119a;
import p474u9.AbstractC10299x;

/* JADX INFO: renamed from: o4.t */
/* JADX INFO: loaded from: classes.dex */
public final class C7813t extends ReplacementSpan {

    /* JADX INFO: renamed from: b */
    public final C7812s f32627b;

    /* JADX INFO: renamed from: e */
    public TextPaint f32630e;

    /* JADX INFO: renamed from: a */
    public final Paint.FontMetricsInt f32626a = new Paint.FontMetricsInt();

    /* JADX INFO: renamed from: c */
    public short f32628c = -1;

    /* JADX INFO: renamed from: d */
    public float f32629d = 1.0f;

    public C7813t(C7812s c7812s) {
        AbstractC10299x.m19558a(c7812s, "rasterizer cannot be null");
        this.f32627b = c7812s;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0042  */
    /* JADX WARN: Code duplicated, block: B:21:0x0046  */
    @Override // android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i11, int i12, float f11, int i13, int i14, int i15, Paint paint) {
        TextPaint textPaint = null;
        if (charSequence instanceof Spanned) {
            CharacterStyle[] characterStyleArr = (CharacterStyle[]) ((Spanned) charSequence).getSpans(i11, i12, CharacterStyle.class);
            if (characterStyleArr.length != 0) {
                if (characterStyleArr.length != 1 || characterStyleArr[0] != this) {
                    TextPaint textPaint2 = this.f32630e;
                    if (textPaint2 == null) {
                        textPaint2 = new TextPaint();
                        this.f32630e = textPaint2;
                    }
                    textPaint = textPaint2;
                    textPaint.set(paint);
                    for (CharacterStyle characterStyle : characterStyleArr) {
                        characterStyle.updateDrawState(textPaint);
                    }
                } else if (paint instanceof TextPaint) {
                    textPaint = (TextPaint) paint;
                }
            } else if (paint instanceof TextPaint) {
                textPaint = (TextPaint) paint;
            }
        } else if (paint instanceof TextPaint) {
            textPaint = (TextPaint) paint;
        }
        TextPaint textPaint3 = textPaint;
        if (textPaint3 != null && textPaint3.bgColor != 0) {
            int color = textPaint3.getColor();
            Paint.Style style = textPaint3.getStyle();
            textPaint3.setColor(textPaint3.bgColor);
            textPaint3.setStyle(Paint.Style.FILL);
            canvas.drawRect(f11, i13, f11 + this.f32628c, i15, textPaint3);
            textPaint3.setStyle(style);
            textPaint3.setColor(color);
        }
        C7801h.m16533a().getClass();
        float f12 = i14;
        Paint paint2 = textPaint3;
        if (textPaint3 == null) {
            paint2 = paint;
        }
        C7812s c7812s = this.f32627b;
        C0726b0 c0726b0 = c7812s.f32624b;
        Typeface typeface = (Typeface) c0726b0.f3522e;
        Typeface typeface2 = paint2.getTypeface();
        paint2.setTypeface(typeface);
        canvas.drawText((char[]) c0726b0.f3520c, c7812s.f32623a * 2, 2, f11, f12, paint2);
        paint2.setTypeface(typeface2);
    }

    @Override // android.text.style.ReplacementSpan
    public final int getSize(Paint paint, CharSequence charSequence, int i11, int i12, Paint.FontMetricsInt fontMetricsInt) {
        Paint.FontMetricsInt fontMetricsInt2 = this.f32626a;
        paint.getFontMetricsInt(fontMetricsInt2);
        float fAbs = Math.abs(fontMetricsInt2.descent - fontMetricsInt2.ascent) * 1.0f;
        C7812s c7812s = this.f32627b;
        C8119a c8119aM16550b = c7812s.m16550b();
        int iM11258a = c8119aM16550b.m11258a(14);
        this.f32629d = fAbs / (iM11258a != 0 ? ((ByteBuffer) c8119aM16550b.f20443d).getShort(iM11258a + c8119aM16550b.f20440a) : (short) 0);
        C8119a c8119aM16550b2 = c7812s.m16550b();
        int iM11258a2 = c8119aM16550b2.m11258a(14);
        if (iM11258a2 != 0) {
            ((ByteBuffer) c8119aM16550b2.f20443d).getShort(iM11258a2 + c8119aM16550b2.f20440a);
        }
        C8119a c8119aM16550b3 = c7812s.m16550b();
        int iM11258a3 = c8119aM16550b3.m11258a(12);
        short s5 = (short) ((iM11258a3 != 0 ? ((ByteBuffer) c8119aM16550b3.f20443d).getShort(iM11258a3 + c8119aM16550b3.f20440a) : (short) 0) * this.f32629d);
        this.f32628c = s5;
        if (fontMetricsInt != null) {
            fontMetricsInt.ascent = fontMetricsInt2.ascent;
            fontMetricsInt.descent = fontMetricsInt2.descent;
            fontMetricsInt.top = fontMetricsInt2.top;
            fontMetricsInt.bottom = fontMetricsInt2.bottom;
        }
        return s5;
    }
}
