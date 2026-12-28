package p275l2;

import android.graphics.Paint;
import android.graphics.Rect;
import android.os.Trace;
import android.text.BoringLayout;
import android.text.Layout;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristic;
import android.text.TextPaint;
import android.text.TextUtils;
import com.google.protobuf.EnumC1814f0;
import com.samsung.android.sesl.token.SeslTokenColorPrimitives;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7329l;
import p010a9.C0179d;
import p300m2.C7076a;
import p300m2.C7082g;
import p522w9.AbstractC11022df;

/* JADX INFO: renamed from: l2.u */
/* JADX INFO: loaded from: classes.dex */
public final class C6544u {

    /* JADX INFO: renamed from: a */
    public final TextPaint f28653a;

    /* JADX INFO: renamed from: b */
    public final boolean f28654b;

    /* JADX INFO: renamed from: c */
    public final boolean f28655c;

    /* JADX INFO: renamed from: d */
    public final Layout f28656d;

    /* JADX INFO: renamed from: e */
    public final int f28657e;

    /* JADX INFO: renamed from: f */
    public final int f28658f;

    /* JADX INFO: renamed from: g */
    public final int f28659g;

    /* JADX INFO: renamed from: h */
    public final float f28660h;

    /* JADX INFO: renamed from: i */
    public final float f28661i;

    /* JADX INFO: renamed from: j */
    public final boolean f28662j;

    /* JADX INFO: renamed from: k */
    public final Paint.FontMetricsInt f28663k;

    /* JADX INFO: renamed from: l */
    public final int f28664l;

    /* JADX INFO: renamed from: m */
    public final C7082g[] f28665m;

    /* JADX INFO: renamed from: n */
    public final Rect f28666n = new Rect();

    /* JADX INFO: renamed from: o */
    public C0179d f28667o;

    /* JADX WARN: Code duplicated, block: B:104:0x020c  */
    /* JADX WARN: Code duplicated, block: B:110:0x0245  */
    /* JADX WARN: Code duplicated, block: B:119:0x02d0  */
    /* JADX WARN: Code duplicated, block: B:120:0x02df  */
    /* JADX WARN: Code duplicated, block: B:129:0x0201 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:59:0x0130  */
    /* JADX WARN: Code duplicated, block: B:91:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:93:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:95:0x01ed  */
    /* JADX WARN: Code duplicated, block: B:98:0x01f9  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v17 */
    /* JADX WARN: Type inference failed for: r15v6 */
    /* JADX WARN: Type inference failed for: r15v8 */
    /* JADX WARN: Type inference failed for: r29v1, types: [boolean] */
    public C6544u(CharSequence charSequence, float f11, TextPaint textPaint, int i11, TextUtils.TruncateAt truncateAt, int i12, boolean z9, int i13, int i14, int i15, int i16, int i17, int i18, C6533j c6533j) {
        int i19;
        TextDirectionHeuristic textDirectionHeuristic;
        C6535l c6535l;
        Layout layoutMo14573a;
        C6544u c6544u;
        char c11;
        int i21;
        int i22;
        long j11;
        long j12;
        C7082g[] c7082gArr;
        int i23;
        Layout layout;
        int i24;
        int iM14582d;
        int length;
        int iMax;
        int iMax2;
        int i25;
        long j13;
        int i26;
        this.f28653a = textPaint;
        this.f28654b = z9;
        int length2 = charSequence.length();
        TextDirectionHeuristic textDirectionHeuristicM14587a = AbstractC6545v.m14587a(i12);
        Layout.Alignment alignment = AbstractC6542s.f28650a;
        Layout.Alignment alignment2 = i11 != 0 ? i11 != 1 ? i11 != 2 ? i11 != 3 ? i11 != 4 ? Layout.Alignment.ALIGN_NORMAL : AbstractC6542s.f28651b : AbstractC6542s.f28650a : Layout.Alignment.ALIGN_CENTER : Layout.Alignment.ALIGN_OPPOSITE : Layout.Alignment.ALIGN_NORMAL;
        boolean z11 = (charSequence instanceof Spanned) && ((Spanned) charSequence).nextSpanTransition(-1, length2, C7076a.class) < length2;
        Trace.beginSection("TextLayout:initLayout");
        try {
            if (!c6533j.f28633g) {
                c6533j.f28632f = AbstractC6524a.m14547b(c6533j.f28627a, c6533j.f28628b, AbstractC6545v.m14587a(c6533j.f28629c));
                c6533j.f28633g = true;
            }
            BoringLayout.Metrics metrics = c6533j.f28632f;
            double d11 = f11;
            int iCeil = (int) Math.ceil(d11);
            C6535l c6535l2 = AbstractC6539p.f28634a;
            if (metrics == null || c6533j.m14571a() > f11 || z11) {
                this.f28662j = false;
                i19 = i13;
                textDirectionHeuristic = textDirectionHeuristicM14587a;
                c6535l = c6535l2;
                layoutMo14573a = c6535l.mo14573a(new C6541r(charSequence, charSequence.length(), textPaint, iCeil, textDirectionHeuristic, alignment2, i19, truncateAt, (int) Math.ceil(d11), i18, z9, i14, i15, i16, i17));
                c6544u = this;
            } else {
                this.f28662j = true;
                if (iCeil < 0) {
                    throw new IllegalArgumentException("negative width");
                }
                if (iCeil < 0) {
                    throw new IllegalArgumentException("negative ellipsized width");
                }
                layoutMo14573a = AbstractC6524a.m14546a(charSequence, textPaint, iCeil, alignment2, 1.0f, 0.0f, metrics, z9, true, truncateAt, iCeil);
                i19 = i13;
                c6544u = this;
                textDirectionHeuristic = textDirectionHeuristicM14587a;
                c6535l = c6535l2;
            }
            c6544u.f28656d = layoutMo14573a;
            Trace.endSection();
            int iMin = Math.min(layoutMo14573a.getLineCount(), i19);
            c6544u.f28657e = iMin;
            int i27 = iMin - 1;
            c6544u.f28655c = iMin >= i19 && (layoutMo14573a.getEllipsisCount(i27) > 0 || layoutMo14573a.getLineEnd(i27) != charSequence.length());
            long j14 = AbstractC6545v.f28669b;
            if (z9) {
                c11 = ' ';
                i21 = 1;
                i22 = 0;
                j11 = j14;
            } else {
                if (c6544u.f28662j ? AbstractC6524a.m14548c((BoringLayout) layoutMo14573a) : AbstractC6538o.m14576a((StaticLayout) layoutMo14573a)) {
                    c11 = ' ';
                    i21 = 1;
                    i22 = 0;
                } else {
                    TextPaint paint = layoutMo14573a.getPaint();
                    CharSequence text = layoutMo14573a.getText();
                    i22 = 0;
                    Rect rectM14578a = AbstractC6539p.m14578a(paint, text, layoutMo14573a.getLineStart(0), layoutMo14573a.getLineEnd(0));
                    int lineAscent = layoutMo14573a.getLineAscent(0);
                    c11 = ' ';
                    int i28 = rectM14578a.top;
                    int topPadding = i28 < lineAscent ? lineAscent - i28 : layoutMo14573a.getTopPadding();
                    i21 = 1;
                    rectM14578a = iMin != 1 ? AbstractC6539p.m14578a(paint, text, layoutMo14573a.getLineStart(i27), layoutMo14573a.getLineEnd(i27)) : rectM14578a;
                    int lineDescent = layoutMo14573a.getLineDescent(i27);
                    int i29 = rectM14578a.bottom;
                    int bottomPadding = i29 > lineDescent ? i29 - lineDescent : layoutMo14573a.getBottomPadding();
                    j11 = (topPadding == 0 && bottomPadding == 0) ? j11 : (((long) bottomPadding) & SeslTokenColorPrimitives.basic_token_gray_white) | (((long) topPadding) << 32);
                }
                j11 = j14;
            }
            Paint.FontMetricsInt fontMetricsInt = null;
            if (layoutMo14573a.getText() instanceof Spanned) {
                CharSequence text2 = layoutMo14573a.getText();
                AbstractC6405j.m14276d(text2, "null cannot be cast to non-null type android.text.Spanned");
                Spanned spanned = (Spanned) text2;
                j12 = 4294967295L;
                if ((spanned.nextSpanTransition(-1, spanned.length(), C7082g.class) != spanned.length() ? i21 : i22) != 0 || layoutMo14573a.getText().length() <= 0) {
                    CharSequence text3 = layoutMo14573a.getText();
                    AbstractC6405j.m14276d(text3, "null cannot be cast to non-null type android.text.Spanned");
                    c7082gArr = (C7082g[]) ((Spanned) text3).getSpans(i22, layoutMo14573a.getText().length(), C7082g.class);
                }
                c6544u.f28665m = c7082gArr;
                if (c7082gArr != null) {
                    length = c7082gArr.length;
                    iMax = i22;
                    iMax2 = iMax;
                    for (i25 = iMax2; i25 < length; i25++) {
                        C7082g c7082g = c7082gArr[i25];
                        int i31 = c7082g.f30234M;
                        iMax = i31 < 0 ? Math.max(iMax, Math.abs(i31)) : iMax;
                        i26 = c7082g.f30235Q;
                        if (i26 < 0) {
                            iMax2 = Math.max(iMax, Math.abs(i26));
                        }
                    }
                    if (iMax == 0 || iMax2 != 0) {
                        j13 = (((long) iMax) << c11) | (((long) iMax2) & j12);
                    } else {
                        j13 = AbstractC6545v.f28669b;
                    }
                    j14 = j13;
                }
                c6544u.f28658f = Math.max((int) (j11 >> c11), (int) (j14 >> c11));
                c6544u.f28659g = Math.max((int) (j11 & j12), (int) (j14 & j12));
                TextPaint textPaint2 = c6544u.f28653a;
                C7082g[] c7082gArr2 = c6544u.f28665m;
                i23 = c6544u.f28657e - 1;
                layout = c6544u.f28656d;
                if (layout.getLineStart(i23) == layout.getLineEnd(i23) || c7082gArr2 == null || c7082gArr2.length == 0) {
                    i24 = i22;
                } else {
                    SpannableString spannableString = new SpannableString("\u200b");
                    C7082g c7082g2 = (C7082g) AbstractC7329l.m15705v(c7082gArr2);
                    spannableString.setSpan(new C7082g(c7082g2.f30236a, spannableString.length(), (i23 == 0 || !c7082g2.f30239d) ? c7082g2.f30239d : i22, c7082g2.f30239d, c7082g2.f30240e), i22, spannableString.length(), 33);
                    i24 = i22;
                    StaticLayout staticLayoutMo14573a = c6535l.mo14573a(new C6541r(spannableString, spannableString.length(), textPaint2, EnumC1814f0.EDITION_MAX_VALUE, textDirectionHeuristic, AbstractC6531h.f28623a, EnumC1814f0.EDITION_MAX_VALUE, null, EnumC1814f0.EDITION_MAX_VALUE, 0, c6544u.f28654b, 0, 0, 0, 0));
                    fontMetricsInt = new Paint.FontMetricsInt();
                    fontMetricsInt.ascent = staticLayoutMo14573a.getLineAscent(i24);
                    fontMetricsInt.descent = staticLayoutMo14573a.getLineDescent(i24);
                    fontMetricsInt.top = staticLayoutMo14573a.getLineTop(i24);
                    fontMetricsInt.bottom = staticLayoutMo14573a.getLineBottom(i24);
                }
                if (fontMetricsInt != null) {
                    iM14582d = fontMetricsInt.bottom - ((int) (c6544u.m14582d(i27) - c6544u.m14584f(i27)));
                } else {
                    iM14582d = i24;
                }
                c6544u.f28664l = iM14582d;
                c6544u.f28663k = fontMetricsInt;
                Layout layout2 = c6544u.f28656d;
                c6544u.f28660h = AbstractC11022df.m20362a(layout2, i27, layout2.getPaint());
                Layout layout3 = c6544u.f28656d;
                c6544u.f28661i = AbstractC11022df.m20363b(layout3, i27, layout3.getPaint());
            }
            j12 = 4294967295L;
            c7082gArr = null;
            c6544u.f28665m = c7082gArr;
            if (c7082gArr != null) {
                length = c7082gArr.length;
                iMax = i22;
                iMax2 = iMax;
                while (i25 < length) {
                    C7082g c7082g3 = c7082gArr[i25];
                    int i32 = c7082g3.f30234M;
                    if (i32 < 0) {
                    }
                    i26 = c7082g3.f30235Q;
                    if (i26 < 0) {
                        iMax2 = Math.max(iMax, Math.abs(i26));
                    }
                }
                if (iMax == 0) {
                    j13 = (((long) iMax) << c11) | (((long) iMax2) & j12);
                } else {
                    j13 = (((long) iMax) << c11) | (((long) iMax2) & j12);
                }
                j14 = j13;
            }
            c6544u.f28658f = Math.max((int) (j11 >> c11), (int) (j14 >> c11));
            c6544u.f28659g = Math.max((int) (j11 & j12), (int) (j14 & j12));
            TextPaint textPaint3 = c6544u.f28653a;
            C7082g[] c7082gArr3 = c6544u.f28665m;
            i23 = c6544u.f28657e - 1;
            layout = c6544u.f28656d;
            if (layout.getLineStart(i23) == layout.getLineEnd(i23)) {
                i24 = i22;
            } else {
                i24 = i22;
            }
            if (fontMetricsInt != null) {
                iM14582d = fontMetricsInt.bottom - ((int) (c6544u.m14582d(i27) - c6544u.m14584f(i27)));
            } else {
                iM14582d = i24;
            }
            c6544u.f28664l = iM14582d;
            c6544u.f28663k = fontMetricsInt;
            Layout layout4 = c6544u.f28656d;
            c6544u.f28660h = AbstractC11022df.m20362a(layout4, i27, layout4.getPaint());
            Layout layout5 = c6544u.f28656d;
            c6544u.f28661i = AbstractC11022df.m20363b(layout5, i27, layout5.getPaint());
        } catch (Throwable th2) {
            Trace.endSection();
            throw th2;
        }
    }

    /* JADX INFO: renamed from: a */
    public final int m14579a() {
        boolean z9 = this.f28655c;
        Layout layout = this.f28656d;
        return (z9 ? layout.getLineBottom(this.f28657e - 1) : layout.getHeight()) + this.f28658f + this.f28659g + this.f28664l;
    }

    /* JADX INFO: renamed from: b */
    public final C0179d m14580b() {
        C0179d c0179d = this.f28667o;
        if (c0179d != null) {
            return c0179d;
        }
        C0179d c0179d2 = new C0179d(this.f28656d);
        this.f28667o = c0179d2;
        return c0179d2;
    }

    /* JADX INFO: renamed from: c */
    public final float m14581c(int i11) {
        Paint.FontMetricsInt fontMetricsInt;
        return this.f28658f + ((i11 != this.f28657e + (-1) || (fontMetricsInt = this.f28663k) == null) ? this.f28656d.getLineBaseline(i11) : m14584f(i11) - fontMetricsInt.ascent);
    }

    /* JADX INFO: renamed from: d */
    public final float m14582d(int i11) {
        Paint.FontMetricsInt fontMetricsInt;
        int i12 = this.f28657e;
        int i13 = i12 - 1;
        Layout layout = this.f28656d;
        if (i11 != i13 || (fontMetricsInt = this.f28663k) == null) {
            return this.f28658f + layout.getLineBottom(i11) + (i11 == i12 + (-1) ? this.f28659g : 0);
        }
        return layout.getLineBottom(i11 - 1) + fontMetricsInt.bottom;
    }

    /* JADX INFO: renamed from: e */
    public final int m14583e(int i11) {
        Layout layout = this.f28656d;
        return layout.getEllipsisStart(i11) == 0 ? layout.getLineEnd(i11) : layout.getText().length();
    }

    /* JADX INFO: renamed from: f */
    public final float m14584f(int i11) {
        return this.f28656d.getLineTop(i11) + (i11 == 0 ? 0 : this.f28658f);
    }

    /* JADX INFO: renamed from: g */
    public final float m14585g(int i11, boolean z9) {
        return (this.f28656d.getLineForOffset(i11) == this.f28657e - 1 ? this.f28660h + this.f28661i : 0.0f) + m14580b().m449v(i11, true, z9);
    }

    /* JADX INFO: renamed from: h */
    public final float m14586h(int i11, boolean z9) {
        return (this.f28656d.getLineForOffset(i11) == this.f28657e + (-1) ? this.f28660h + this.f28661i : 0.0f) + m14580b().m449v(i11, false, z9);
    }
}
