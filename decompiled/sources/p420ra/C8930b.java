package p420ra;

import android.animation.TimeInterpolator;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.ViewGroup;
import com.samsung.android.sdk.cover.ScoverState;
import p027b4.AbstractC0999g;
import p117ea.AbstractC4220a;
import p145fb.C4721b;
import p145fb.C4724e;
import p257k3.AbstractC6317a;
import p301m3.AbstractC7140c;
import p334o2.C7783n;
import p359ow.C8056e;
import p474u9.AbstractC10268t8;
import p496v4.C10683a;
import p545x9.AbstractC11660a6;

/* JADX INFO: renamed from: ra.b */
/* JADX INFO: loaded from: classes.dex */
public final class C8930b {

    /* JADX INFO: renamed from: A */
    public Typeface f37134A;

    /* JADX INFO: renamed from: B */
    public Typeface f37135B;

    /* JADX INFO: renamed from: C */
    public C4721b f37136C;

    /* JADX INFO: renamed from: D */
    public C4721b f37137D;

    /* JADX INFO: renamed from: F */
    public CharSequence f37139F;

    /* JADX INFO: renamed from: G */
    public CharSequence f37140G;

    /* JADX INFO: renamed from: H */
    public boolean f37141H;

    /* JADX INFO: renamed from: J */
    public float f37143J;

    /* JADX INFO: renamed from: K */
    public float f37144K;

    /* JADX INFO: renamed from: L */
    public float f37145L;

    /* JADX INFO: renamed from: M */
    public float f37146M;

    /* JADX INFO: renamed from: N */
    public float f37147N;

    /* JADX INFO: renamed from: O */
    public int f37148O;

    /* JADX INFO: renamed from: P */
    public int f37149P;

    /* JADX INFO: renamed from: Q */
    public int[] f37150Q;

    /* JADX INFO: renamed from: R */
    public boolean f37151R;

    /* JADX INFO: renamed from: S */
    public final TextPaint f37152S;

    /* JADX INFO: renamed from: T */
    public final TextPaint f37153T;

    /* JADX INFO: renamed from: U */
    public TimeInterpolator f37154U;

    /* JADX INFO: renamed from: V */
    public TimeInterpolator f37155V;

    /* JADX INFO: renamed from: W */
    public float f37156W;

    /* JADX INFO: renamed from: X */
    public float f37157X;

    /* JADX INFO: renamed from: Y */
    public float f37158Y;

    /* JADX INFO: renamed from: Z */
    public ColorStateList f37159Z;

    /* JADX INFO: renamed from: a */
    public final ViewGroup f37160a;

    /* JADX INFO: renamed from: a0 */
    public float f37161a0;

    /* JADX INFO: renamed from: b */
    public float f37162b;

    /* JADX INFO: renamed from: b0 */
    public float f37163b0;

    /* JADX INFO: renamed from: c */
    public boolean f37164c;

    /* JADX INFO: renamed from: c0 */
    public float f37165c0;

    /* JADX INFO: renamed from: d */
    public final float f37166d;

    /* JADX INFO: renamed from: d0 */
    public ColorStateList f37167d0;

    /* JADX INFO: renamed from: e */
    public final Rect f37168e;

    /* JADX INFO: renamed from: e0 */
    public float f37169e0;

    /* JADX INFO: renamed from: f */
    public final Rect f37170f;

    /* JADX INFO: renamed from: f0 */
    public float f37171f0;

    /* JADX INFO: renamed from: g */
    public Rect f37172g;

    /* JADX INFO: renamed from: g0 */
    public float f37173g0;

    /* JADX INFO: renamed from: h */
    public final RectF f37174h;

    /* JADX INFO: renamed from: h0 */
    public StaticLayout f37175h0;

    /* JADX INFO: renamed from: i0 */
    public float f37177i0;

    /* JADX INFO: renamed from: j0 */
    public float f37179j0;

    /* JADX INFO: renamed from: k0 */
    public float f37181k0;

    /* JADX INFO: renamed from: l0 */
    public CharSequence f37183l0;

    /* JADX INFO: renamed from: m */
    public ColorStateList f37184m;

    /* JADX INFO: renamed from: n */
    public ColorStateList f37186n;

    /* JADX INFO: renamed from: o */
    public int f37188o;

    /* JADX INFO: renamed from: p */
    public float f37190p;

    /* JADX INFO: renamed from: q */
    public float f37192q;

    /* JADX INFO: renamed from: r */
    public float f37194r;

    /* JADX INFO: renamed from: s */
    public float f37196s;

    /* JADX INFO: renamed from: t */
    public float f37198t;

    /* JADX INFO: renamed from: t0 */
    public boolean f37199t0;

    /* JADX INFO: renamed from: u */
    public float f37200u;

    /* JADX INFO: renamed from: v */
    public Typeface f37201v;

    /* JADX INFO: renamed from: w */
    public Typeface f37202w;

    /* JADX INFO: renamed from: x */
    public Typeface f37203x;

    /* JADX INFO: renamed from: y */
    public Typeface f37204y;

    /* JADX INFO: renamed from: z */
    public Typeface f37205z;

    /* JADX INFO: renamed from: i */
    public int f37176i = 16;

    /* JADX INFO: renamed from: j */
    public int f37178j = 16;

    /* JADX INFO: renamed from: k */
    public float f37180k = 15.0f;

    /* JADX INFO: renamed from: l */
    public float f37182l = 15.0f;

    /* JADX INFO: renamed from: E */
    public TextUtils.TruncateAt f37138E = TextUtils.TruncateAt.END;

    /* JADX INFO: renamed from: I */
    public boolean f37142I = true;

    /* JADX INFO: renamed from: m0 */
    public int f37185m0 = 1;

    /* JADX INFO: renamed from: n0 */
    public int f37187n0 = 1;

    /* JADX INFO: renamed from: o0 */
    public float f37189o0 = 0.0f;

    /* JADX INFO: renamed from: p0 */
    public float f37191p0 = 1.0f;

    /* JADX INFO: renamed from: q0 */
    public int f37193q0 = 1;

    /* JADX INFO: renamed from: r0 */
    public int f37195r0 = -1;

    /* JADX INFO: renamed from: s0 */
    public int f37197s0 = -1;

    public C8930b(ViewGroup viewGroup) {
        this.f37160a = viewGroup;
        TextPaint textPaint = new TextPaint(129);
        this.f37152S = textPaint;
        this.f37153T = new TextPaint(textPaint);
        this.f37170f = new Rect();
        this.f37168e = new Rect();
        this.f37174h = new RectF();
        this.f37166d = 0.5f;
        m18211k(viewGroup.getContext().getResources().getConfiguration());
    }

    /* JADX INFO: renamed from: a */
    public static int m18197a(float f11, int i11, int i12) {
        float f12 = 1.0f - f11;
        return Color.argb(Math.round((Color.alpha(i12) * f11) + (Color.alpha(i11) * f12)), Math.round((Color.red(i12) * f11) + (Color.red(i11) * f12)), Math.round((Color.green(i12) * f11) + (Color.green(i11) * f12)), Math.round((Color.blue(i12) * f11) + (Color.blue(i11) * f12)));
    }

    /* JADX INFO: renamed from: j */
    public static float m18198j(float f11, float f12, float f13, TimeInterpolator timeInterpolator) {
        if (timeInterpolator != null) {
            f13 = timeInterpolator.getInterpolation(f13);
        }
        return AbstractC4220a.m11687a(f11, f12, f13);
    }

    /* JADX INFO: renamed from: m */
    public static boolean m18199m(Rect rect, int i11, int i12, int i13, int i14) {
        return rect.left == i11 && rect.top == i12 && rect.right == i13 && rect.bottom == i14;
    }

    /* JADX INFO: renamed from: A */
    public final void m18200A(float f11) {
        float fM20946a = AbstractC11660a6.m20946a(f11, 0.0f, 1.0f);
        if (fM20946a != this.f37162b) {
            this.f37162b = fM20946a;
            m18203b();
        }
    }

    /* JADX INFO: renamed from: B */
    public final void m18201B(CharSequence charSequence) {
        if (charSequence == null || !TextUtils.equals(this.f37139F, charSequence)) {
            this.f37139F = charSequence;
            this.f37140G = null;
            m18212l(false);
        }
    }

    /* JADX INFO: renamed from: C */
    public final boolean m18202C() {
        return this.f37187n0 == 1;
    }

    /* JADX INFO: renamed from: b */
    public final void m18203b() {
        float f11;
        float f12 = this.f37162b;
        boolean z9 = this.f37164c;
        float f13 = this.f37166d;
        Rect rect = this.f37170f;
        Rect rect2 = this.f37168e;
        RectF rectF = this.f37174h;
        if (z9) {
            if (f12 < f13) {
                rect = rect2;
            }
            rectF.set(rect);
        } else {
            rectF.left = m18198j(rect2.left, rect.left, f12, this.f37154U);
            rectF.top = m18198j(this.f37190p, this.f37192q, f12, this.f37154U);
            rectF.right = m18198j(rect2.right, rect.right, f12, this.f37154U);
            rectF.bottom = m18198j(rect2.bottom, rect.bottom, f12, this.f37154U);
        }
        boolean z11 = this.f37164c;
        ViewGroup viewGroup = this.f37160a;
        if (!z11) {
            this.f37198t = m18198j(this.f37194r, this.f37196s, f12, this.f37154U);
            this.f37200u = m18198j(this.f37190p, this.f37192q, f12, this.f37154U);
            m18205d(f12, false);
            viewGroup.postInvalidateOnAnimation();
            f11 = f12;
        } else if (f12 < f13) {
            this.f37198t = this.f37194r;
            this.f37200u = this.f37190p;
            m18205d(0.0f, false);
            viewGroup.postInvalidateOnAnimation();
            f11 = 0.0f;
        } else {
            this.f37198t = this.f37196s;
            this.f37200u = this.f37192q - Math.max(0, 0);
            m18205d(1.0f, false);
            viewGroup.postInvalidateOnAnimation();
            f11 = 1.0f;
        }
        C10683a c10683a = AbstractC4220a.f21340b;
        this.f37179j0 = 1.0f - m18198j(0.0f, 1.0f, 1.0f - f12, c10683a);
        viewGroup.postInvalidateOnAnimation();
        this.f37181k0 = m18198j(1.0f, 0.0f, f12, c10683a);
        viewGroup.postInvalidateOnAnimation();
        ColorStateList colorStateList = this.f37186n;
        ColorStateList colorStateList2 = this.f37184m;
        TextPaint textPaint = this.f37152S;
        if (colorStateList != colorStateList2) {
            textPaint.setColor(m18197a(f11, m18209h(colorStateList2), m18209h(this.f37186n)));
        } else {
            textPaint.setColor(m18209h(colorStateList));
        }
        float f14 = this.f37169e0;
        float f15 = this.f37171f0;
        if (f14 != f15) {
            textPaint.setLetterSpacing(m18198j(f15, f14, f12, c10683a));
        } else {
            textPaint.setLetterSpacing(f14);
        }
        this.f37145L = AbstractC4220a.m11687a(this.f37161a0, this.f37156W, f12);
        this.f37146M = AbstractC4220a.m11687a(this.f37163b0, this.f37157X, f12);
        this.f37147N = AbstractC4220a.m11687a(this.f37165c0, this.f37158Y, f12);
        int iM18197a = m18197a(f12, m18209h(this.f37167d0), m18209h(this.f37159Z));
        this.f37148O = iM18197a;
        textPaint.setShadowLayer(this.f37145L, this.f37146M, this.f37147N, iM18197a);
        if (this.f37164c) {
            textPaint.setAlpha((int) ((f12 <= f13 ? AbstractC4220a.m11688b(1.0f, 0.0f, 0.0f, f13, f12) : AbstractC4220a.m11688b(0.0f, 1.0f, f13, 1.0f, f12)) * textPaint.getAlpha()));
            float f16 = this.f37145L;
            float f17 = this.f37146M;
            float f18 = this.f37147N;
            int i11 = this.f37148O;
            textPaint.setShadowLayer(f16, f17, f18, AbstractC7140c.m15475i(i11, (Color.alpha(i11) * textPaint.getAlpha()) / ScoverState.TYPE_NFC_SMART_COVER));
        }
        viewGroup.postInvalidateOnAnimation();
    }

    /* JADX INFO: renamed from: c */
    public final boolean m18204c(CharSequence charSequence) {
        boolean z9 = this.f37160a.getLayoutDirection() == 1;
        if (this.f37142I) {
            return (z9 ? AbstractC0999g.f4153d : AbstractC0999g.f4152c).m2563q(charSequence, charSequence.length());
        }
        return z9;
    }

    /* JADX INFO: renamed from: d */
    public final void m18205d(float f11, boolean z9) {
        float f12;
        Typeface typeface;
        float f13;
        if (this.f37139F == null) {
            return;
        }
        float fWidth = this.f37170f.width();
        float fWidth2 = this.f37168e.width();
        if (Math.abs(f11 - 1.0f) < 1.0E-5f) {
            f12 = m18202C() ? this.f37182l : this.f37180k;
            f13 = m18202C() ? this.f37169e0 : this.f37171f0;
            this.f37143J = m18202C() ? 1.0f : m18198j(this.f37180k, this.f37182l, f11, this.f37155V) / this.f37180k;
            if (!m18202C()) {
                fWidth = fWidth2;
            }
            typeface = this.f37201v;
            fWidth2 = fWidth;
        } else {
            f12 = this.f37180k;
            float f14 = this.f37171f0;
            typeface = this.f37204y;
            if (Math.abs(f11 - 0.0f) < 1.0E-5f) {
                this.f37143J = 1.0f;
            } else {
                this.f37143J = m18198j(this.f37180k, this.f37182l, f11, this.f37155V) / this.f37180k;
            }
            float f15 = this.f37182l / this.f37180k;
            float f16 = fWidth2 * f15;
            if (!z9 && !this.f37164c && f16 > fWidth && m18202C()) {
                fWidth2 = Math.min(fWidth / f15, fWidth2);
            }
            f13 = f14;
        }
        int i11 = f11 < 0.5f ? this.f37185m0 : this.f37187n0;
        TextPaint textPaint = this.f37152S;
        boolean z11 = false;
        if (fWidth2 > 0.0f) {
            boolean z12 = this.f37144K != f12;
            boolean z13 = this.f37173g0 != f13;
            boolean z14 = this.f37135B != typeface;
            StaticLayout staticLayout = this.f37175h0;
            boolean z15 = z12 || z13 || (staticLayout != null && (fWidth2 > ((float) staticLayout.getWidth()) ? 1 : (fWidth2 == ((float) staticLayout.getWidth()) ? 0 : -1)) != 0) || z14 || (this.f37149P != i11) || this.f37151R;
            this.f37144K = f12;
            this.f37173g0 = f13;
            this.f37135B = typeface;
            this.f37151R = false;
            this.f37149P = i11;
            textPaint.setLinearText(this.f37143J != 1.0f);
            z11 = z15;
        }
        if (this.f37140G == null || z11) {
            textPaint.setTextSize(this.f37144K);
            textPaint.setTypeface(this.f37135B);
            textPaint.setLetterSpacing(this.f37173g0);
            boolean zM18204c = m18204c(this.f37139F);
            this.f37141H = zM18204c;
            StaticLayout staticLayoutM18206e = m18206e(((this.f37185m0 > 1 || this.f37187n0 > 1) && (!zM18204c || this.f37164c)) ? i11 : 1, textPaint, this.f37139F, fWidth2 * (m18202C() ? 1.0f : this.f37143J), this.f37141H);
            this.f37175h0 = staticLayoutM18206e;
            this.f37140G = staticLayoutM18206e.getText();
        }
    }

    /* JADX INFO: renamed from: e */
    public final StaticLayout m18206e(int i11, TextPaint textPaint, CharSequence charSequence, float f11, boolean z9) {
        Layout.Alignment alignment;
        if (i11 == 1) {
            alignment = Layout.Alignment.ALIGN_NORMAL;
        } else {
            int absoluteGravity = Gravity.getAbsoluteGravity(this.f37176i, this.f37141H ? 1 : 0) & 7;
            if (absoluteGravity == 1) {
                alignment = Layout.Alignment.ALIGN_CENTER;
            } else if (absoluteGravity != 5) {
                alignment = this.f37141H ? Layout.Alignment.ALIGN_OPPOSITE : Layout.Alignment.ALIGN_NORMAL;
            } else {
                alignment = this.f37141H ? Layout.Alignment.ALIGN_NORMAL : Layout.Alignment.ALIGN_OPPOSITE;
            }
        }
        C8934f c8934f = new C8934f(charSequence, textPaint, (int) f11);
        c8934f.f37220l = this.f37138E;
        c8934f.f37219k = z9;
        c8934f.f37213e = alignment;
        c8934f.f37218j = false;
        c8934f.f37214f = i11;
        float f12 = this.f37189o0;
        float f13 = this.f37191p0;
        c8934f.f37215g = f12;
        c8934f.f37216h = f13;
        c8934f.f37217i = this.f37193q0;
        c8934f.f37221m = null;
        StaticLayout staticLayoutM18229a = c8934f.m18229a();
        staticLayoutM18229a.getClass();
        return staticLayoutM18229a;
    }

    /* JADX INFO: renamed from: f */
    public final void m18207f(Canvas canvas) {
        int iSave = canvas.save();
        if (this.f37140G != null) {
            RectF rectF = this.f37174h;
            if (rectF.width() <= 0.0f || rectF.height() <= 0.0f) {
                return;
            }
            float f11 = this.f37144K;
            TextPaint textPaint = this.f37152S;
            textPaint.setTextSize(f11);
            float f12 = this.f37198t;
            float f13 = this.f37200u;
            float f14 = this.f37143J;
            if (f14 != 1.0f && !this.f37164c) {
                canvas.scale(f14, f14, f12, f13);
            }
            if ((this.f37185m0 > 1 || this.f37187n0 > 1) && ((!this.f37141H || this.f37164c) && m18202C() && (!this.f37164c || this.f37162b > this.f37166d))) {
                float lineStart = this.f37198t - this.f37175h0.getLineStart(0);
                int alpha = textPaint.getAlpha();
                canvas.translate(lineStart, f13);
                if (!this.f37164c) {
                    textPaint.setAlpha((int) (this.f37181k0 * alpha));
                    float f15 = this.f37145L;
                    float f16 = this.f37146M;
                    float f17 = this.f37147N;
                    int i11 = this.f37148O;
                    textPaint.setShadowLayer(f15, f16, f17, AbstractC7140c.m15475i(i11, (Color.alpha(i11) * textPaint.getAlpha()) / ScoverState.TYPE_NFC_SMART_COVER));
                    this.f37175h0.draw(canvas);
                }
                if (!this.f37164c) {
                    textPaint.setAlpha((int) (this.f37179j0 * alpha));
                }
                float f18 = this.f37145L;
                float f19 = this.f37146M;
                float f21 = this.f37147N;
                int i12 = this.f37148O;
                textPaint.setShadowLayer(f18, f19, f21, AbstractC7140c.m15475i(i12, (Color.alpha(i12) * textPaint.getAlpha()) / ScoverState.TYPE_NFC_SMART_COVER));
                int lineBaseline = this.f37175h0.getLineBaseline(0);
                CharSequence charSequence = this.f37183l0;
                float f22 = lineBaseline;
                canvas.drawText(charSequence, 0, charSequence.length(), 0.0f, f22, textPaint);
                textPaint.setShadowLayer(this.f37145L, this.f37146M, this.f37147N, this.f37148O);
                if (!this.f37164c) {
                    String strTrim = this.f37183l0.toString().trim();
                    if (strTrim.endsWith("…")) {
                        strTrim = AbstractC6317a.m14162f(1, 0, strTrim);
                    }
                    String str = strTrim;
                    textPaint.setAlpha(alpha);
                    canvas.drawText(str, 0, Math.min(this.f37175h0.getLineEnd(0), str.length()), 0.0f, f22, (Paint) textPaint);
                }
                canvas = canvas;
            } else {
                canvas.translate(f12, f13);
                this.f37175h0.draw(canvas);
            }
            canvas.restoreToCount(iSave);
        }
    }

    /* JADX INFO: renamed from: g */
    public final float m18208g() {
        int i11 = this.f37195r0;
        if (i11 != -1) {
            return i11;
        }
        float f11 = this.f37182l;
        TextPaint textPaint = this.f37153T;
        textPaint.setTextSize(f11);
        textPaint.setTypeface(this.f37201v);
        textPaint.setLetterSpacing(this.f37169e0);
        return -textPaint.ascent();
    }

    /* JADX INFO: renamed from: h */
    public final int m18209h(ColorStateList colorStateList) {
        if (colorStateList == null) {
            return 0;
        }
        int[] iArr = this.f37150Q;
        return iArr != null ? colorStateList.getColorForState(iArr, 0) : colorStateList.getDefaultColor();
    }

    /* JADX INFO: renamed from: i */
    public final float m18210i() {
        float f11 = this.f37180k;
        TextPaint textPaint = this.f37153T;
        textPaint.setTextSize(f11);
        textPaint.setTypeface(this.f37204y);
        textPaint.setLetterSpacing(this.f37171f0);
        return textPaint.descent() + (-textPaint.ascent());
    }

    /* JADX INFO: renamed from: k */
    public final void m18211k(Configuration configuration) {
        Typeface typeface = this.f37203x;
        if (typeface != null) {
            this.f37202w = AbstractC10268t8.m19539a(configuration, typeface);
        }
        Typeface typeface2 = this.f37134A;
        if (typeface2 != null) {
            this.f37205z = AbstractC10268t8.m19539a(configuration, typeface2);
        }
        Typeface typeface3 = this.f37202w;
        if (typeface3 == null) {
            typeface3 = this.f37203x;
        }
        this.f37201v = typeface3;
        Typeface typeface4 = this.f37205z;
        if (typeface4 == null) {
            typeface4 = this.f37134A;
        }
        this.f37204y = typeface4;
        m18212l(true);
    }

    /* JADX INFO: renamed from: l */
    public final void m18212l(boolean z9) {
        float fMeasureText;
        ViewGroup viewGroup = this.f37160a;
        if ((viewGroup.getHeight() <= 0 || viewGroup.getWidth() <= 0) && !z9) {
            return;
        }
        m18205d(1.0f, z9);
        CharSequence charSequence = this.f37140G;
        TextPaint textPaint = this.f37152S;
        if (charSequence != null && this.f37175h0 != null) {
            this.f37183l0 = m18202C() ? TextUtils.ellipsize(this.f37140G, textPaint, this.f37175h0.getWidth(), this.f37138E) : this.f37140G;
        }
        CharSequence charSequence2 = this.f37183l0;
        if (charSequence2 != null) {
            this.f37177i0 = textPaint.measureText(charSequence2, 0, charSequence2.length());
        } else {
            this.f37177i0 = 0.0f;
        }
        int absoluteGravity = Gravity.getAbsoluteGravity(this.f37178j, this.f37141H ? 1 : 0);
        Rect rect = this.f37172g;
        Rect rect2 = this.f37170f;
        if (rect == null) {
            rect = rect2;
        }
        int i11 = absoluteGravity & 112;
        if (i11 == 48) {
            this.f37192q = rect.top;
        } else if (i11 != 80) {
            this.f37192q = rect.centerY() - ((textPaint.descent() - textPaint.ascent()) / 2.0f);
        } else {
            this.f37192q = textPaint.ascent() + rect.bottom;
        }
        int i12 = absoluteGravity & 8388615;
        if (i12 == 1) {
            this.f37196s = rect.centerX() - (this.f37177i0 / 2.0f);
        } else if (i12 != 5) {
            this.f37196s = rect.left;
        } else {
            this.f37196s = rect.right - this.f37177i0;
        }
        if (this.f37177i0 <= rect2.width()) {
            float f11 = this.f37196s;
            float fMax = Math.max(0.0f, rect2.left - f11) + f11;
            this.f37196s = fMax;
            this.f37196s = Math.min(0.0f, rect2.right - (this.f37177i0 + fMax)) + fMax;
        }
        float f12 = this.f37182l;
        TextPaint textPaint2 = this.f37153T;
        textPaint2.setTextSize(f12);
        textPaint2.setTypeface(this.f37201v);
        textPaint2.setLetterSpacing(this.f37169e0);
        if (textPaint2.descent() + (-textPaint2.ascent()) <= rect2.height()) {
            float f13 = this.f37192q;
            float fMax2 = Math.max(0.0f, rect2.top - f13) + f13;
            this.f37192q = fMax2;
            this.f37192q = Math.min(0.0f, rect2.bottom - (m18208g() + fMax2)) + fMax2;
        }
        m18205d(0.0f, z9);
        StaticLayout staticLayout = this.f37175h0;
        float height = staticLayout != null ? staticLayout.getHeight() : 0.0f;
        StaticLayout staticLayout2 = this.f37175h0;
        if (staticLayout2 == null || this.f37185m0 <= 1) {
            CharSequence charSequence3 = this.f37140G;
            fMeasureText = charSequence3 != null ? textPaint.measureText(charSequence3, 0, charSequence3.length()) : 0.0f;
        } else {
            fMeasureText = staticLayout2.getWidth();
        }
        StaticLayout staticLayout3 = this.f37175h0;
        this.f37188o = staticLayout3 != null ? staticLayout3.getLineCount() : 0;
        int absoluteGravity2 = Gravity.getAbsoluteGravity(this.f37176i, this.f37141H ? 1 : 0);
        int i13 = absoluteGravity2 & 112;
        Rect rect3 = this.f37168e;
        if (i13 == 48) {
            this.f37190p = rect3.top;
        } else if (i13 != 80) {
            this.f37190p = rect3.centerY() - (height / 2.0f);
        } else {
            this.f37190p = (rect3.bottom - height) + (this.f37199t0 ? textPaint.descent() : 0.0f);
        }
        int i14 = absoluteGravity2 & 8388615;
        if (i14 == 1) {
            this.f37194r = rect3.centerX() - (fMeasureText / 2.0f);
        } else if (i14 != 5) {
            this.f37194r = rect3.left;
        } else {
            this.f37194r = rect3.right - fMeasureText;
        }
        m18205d(this.f37162b, false);
        viewGroup.postInvalidateOnAnimation();
        m18203b();
    }

    /* JADX INFO: renamed from: n */
    public final void m18213n(ColorStateList colorStateList) {
        if (this.f37186n == colorStateList && this.f37184m == colorStateList) {
            return;
        }
        this.f37186n = colorStateList;
        this.f37184m = colorStateList;
        m18212l(false);
    }

    /* JADX INFO: renamed from: o */
    public final void m18214o(int i11, int i12, int i13, int i14) {
        Rect rect = this.f37170f;
        if (m18199m(rect, i11, i12, i13, i14)) {
            return;
        }
        rect.set(i11, i12, i13, i14);
        this.f37151R = true;
    }

    /* JADX INFO: renamed from: p */
    public final void m18215p(int i11, int i12, int i13, int i14) {
        if (this.f37172g == null) {
            this.f37172g = new Rect(i11, i12, i13, i14);
            this.f37151R = true;
        }
        if (m18199m(this.f37172g, i11, i12, i13, i14)) {
            return;
        }
        this.f37172g.set(i11, i12, i13, i14);
        this.f37151R = true;
    }

    /* JADX INFO: renamed from: q */
    public final void m18216q(int i11) {
        ViewGroup viewGroup = this.f37160a;
        C4724e c4724e = new C4724e(viewGroup.getContext(), i11);
        ColorStateList colorStateList = c4724e.f23054k;
        if (colorStateList != null) {
            this.f37186n = colorStateList;
        }
        float f11 = c4724e.f23055l;
        if (f11 != 0.0f) {
            this.f37182l = f11;
        }
        ColorStateList colorStateList2 = c4724e.f23044a;
        if (colorStateList2 != null) {
            this.f37159Z = colorStateList2;
        }
        this.f37157X = c4724e.f23049f;
        this.f37158Y = c4724e.f23050g;
        this.f37156W = c4724e.f23051h;
        this.f37169e0 = c4724e.f23053j;
        C4721b c4721b = this.f37137D;
        if (c4721b != null) {
            c4721b.f23037c = true;
        }
        C8056e c8056e = new C8056e(9, this);
        c4724e.m12208a();
        this.f37137D = new C4721b(c8056e, c4724e.f23059p);
        c4724e.m12209b(viewGroup.getContext(), this.f37137D);
        m18212l(false);
    }

    /* JADX INFO: renamed from: r */
    public final void m18217r(ColorStateList colorStateList) {
        if (this.f37186n != colorStateList) {
            this.f37186n = colorStateList;
            m18212l(false);
        }
    }

    /* JADX INFO: renamed from: s */
    public final void m18218s(int i11) {
        if (this.f37178j != i11) {
            this.f37178j = i11;
            m18212l(false);
        }
    }

    /* JADX INFO: renamed from: t */
    public final boolean m18219t(Typeface typeface) {
        C4721b c4721b = this.f37137D;
        if (c4721b != null) {
            c4721b.f23037c = true;
        }
        if (this.f37203x == typeface) {
            return false;
        }
        this.f37203x = typeface;
        Typeface typefaceM19539a = AbstractC10268t8.m19539a(this.f37160a.getContext().getResources().getConfiguration(), typeface);
        this.f37202w = typefaceM19539a;
        if (typefaceM19539a == null) {
            typefaceM19539a = this.f37203x;
        }
        this.f37201v = typefaceM19539a;
        return true;
    }

    /* JADX INFO: renamed from: u */
    public final void m18220u(int i11, int i12, int i13, int i14, boolean z9) {
        Rect rect = this.f37168e;
        if (m18199m(rect, i11, i12, i13, i14) && z9 == this.f37199t0) {
            return;
        }
        rect.set(i11, i12, i13, i14);
        this.f37151R = true;
        this.f37199t0 = z9;
    }

    /* JADX INFO: renamed from: v */
    public final void m18221v(int i11) {
        if (i11 != this.f37185m0) {
            this.f37185m0 = i11;
            m18212l(false);
        }
    }

    /* JADX INFO: renamed from: w */
    public final void m18222w(int i11) {
        ViewGroup viewGroup = this.f37160a;
        C4724e c4724e = new C4724e(viewGroup.getContext(), i11);
        ColorStateList colorStateList = c4724e.f23054k;
        if (colorStateList != null) {
            this.f37184m = colorStateList;
        }
        float f11 = c4724e.f23055l;
        if (f11 != 0.0f) {
            this.f37180k = f11;
        }
        ColorStateList colorStateList2 = c4724e.f23044a;
        if (colorStateList2 != null) {
            this.f37167d0 = colorStateList2;
        }
        this.f37163b0 = c4724e.f23049f;
        this.f37165c0 = c4724e.f23050g;
        this.f37161a0 = c4724e.f23051h;
        this.f37171f0 = c4724e.f23053j;
        C4721b c4721b = this.f37136C;
        if (c4721b != null) {
            c4721b.f23037c = true;
        }
        C7783n c7783n = new C7783n(this);
        c4724e.m12208a();
        this.f37136C = new C4721b(c7783n, c4724e.f23059p);
        c4724e.m12209b(viewGroup.getContext(), this.f37136C);
        m18212l(false);
    }

    /* JADX INFO: renamed from: x */
    public final void m18223x(int i11) {
        if (this.f37176i != i11) {
            this.f37176i = i11;
            m18212l(false);
        }
    }

    /* JADX INFO: renamed from: y */
    public final void m18224y(float f11) {
        if (this.f37180k != f11) {
            this.f37180k = f11;
            m18212l(false);
        }
    }

    /* JADX INFO: renamed from: z */
    public final boolean m18225z(Typeface typeface) {
        C4721b c4721b = this.f37136C;
        if (c4721b != null) {
            c4721b.f23037c = true;
        }
        if (this.f37134A == typeface) {
            return false;
        }
        this.f37134A = typeface;
        Typeface typefaceM19539a = AbstractC10268t8.m19539a(this.f37160a.getContext().getResources().getConfiguration(), typeface);
        this.f37205z = typefaceM19539a;
        if (typefaceM19539a == null) {
            typefaceM19539a = this.f37134A;
        }
        this.f37204y = typefaceM19539a;
        return true;
    }
}
