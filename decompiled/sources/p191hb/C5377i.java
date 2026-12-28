package p191hb;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import android.os.Looper;
import android.util.AndroidRuntimeException;
import android.util.StateSet;
import androidx.dynamicanimation.animation.DynamicAnimation;
import androidx.dynamicanimation.animation.SpringAnimation;
import gb.C5128a;
import java.util.BitSet;
import java.util.Objects;
import p115e8.C4206c;
import p115e8.C4208e;
import p234j5.C6099a;
import p315n4.C7476g;
import pa.AbstractC8212a;
import qa.C8558a;

/* JADX INFO: renamed from: hb.i */
/* JADX INFO: loaded from: classes.dex */
public class C5377i extends Drawable implements InterfaceC5391w {

    /* JADX INFO: renamed from: v2 */
    public static final C5376h[] f24921v2;

    /* JADX INFO: renamed from: H */
    public final Matrix f24922H;

    /* JADX INFO: renamed from: L */
    public final Path f24923L;

    /* JADX INFO: renamed from: M */
    public final Path f24924M;

    /* JADX INFO: renamed from: Q */
    public final RectF f24925Q;

    /* JADX INFO: renamed from: V1 */
    public final Paint f24926V1;

    /* JADX INFO: renamed from: X */
    public final RectF f24927X;

    /* JADX INFO: renamed from: Y */
    public final Region f24928Y;

    /* JADX INFO: renamed from: Z */
    public final Region f24929Z;

    /* JADX INFO: renamed from: a */
    public final C4206c f24930a;

    /* JADX INFO: renamed from: b */
    public C5375g f24931b;

    /* JADX INFO: renamed from: c */
    public final AbstractC5389u[] f24932c;

    /* JADX INFO: renamed from: d */
    public final AbstractC5389u[] f24933d;

    /* JADX INFO: renamed from: e */
    public final BitSet f24934e;

    /* JADX INFO: renamed from: f */
    public boolean f24935f;

    /* JADX INFO: renamed from: h2 */
    public final Paint f24936h2;

    /* JADX INFO: renamed from: i2 */
    public final C4208e f24937i2;

    /* JADX INFO: renamed from: j2 */
    public final C5383o f24938j2;

    /* JADX INFO: renamed from: k2 */
    public PorterDuffColorFilter f24939k2;

    /* JADX INFO: renamed from: l2 */
    public PorterDuffColorFilter f24940l2;

    /* JADX INFO: renamed from: m2 */
    public int f24941m2;

    /* JADX INFO: renamed from: n2 */
    public final RectF f24942n2;

    /* JADX INFO: renamed from: o2 */
    public boolean f24943o2;

    /* JADX INFO: renamed from: p2 */
    public C5381m f24944p2;

    /* JADX INFO: renamed from: q2 */
    public C7476g f24945q2;

    /* JADX INFO: renamed from: r2 */
    public final SpringAnimation[] f24946r2;

    /* JADX INFO: renamed from: s */
    public boolean f24947s;

    /* JADX INFO: renamed from: s2 */
    public float[] f24948s2;

    /* JADX INFO: renamed from: t2 */
    public float[] f24949t2;

    /* JADX INFO: renamed from: u2 */
    public C6099a f24950u2;

    static {
        Paint paint = new Paint(1);
        paint.setColor(-1);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        f24921v2 = new C5376h[4];
        int i11 = 0;
        while (true) {
            C5376h[] c5376hArr = f24921v2;
            if (i11 >= c5376hArr.length) {
                return;
            }
            c5376hArr[i11] = new C5376h(i11);
            i11++;
        }
    }

    public C5377i() {
        this(new C5381m());
    }

    /* JADX INFO: renamed from: b */
    public static float m12873b(RectF rectF, C5381m c5381m, float[] fArr) {
        if (fArr == null) {
            if (c5381m.m12897e(rectF)) {
                return c5381m.f24968e.mo12868a(rectF);
            }
            return -1.0f;
        }
        if (fArr.length > 1) {
            float f11 = fArr[0];
            for (int i11 = 1; i11 < fArr.length; i11++) {
                if (fArr[i11] != f11) {
                    return -1.0f;
                }
            }
        }
        if (c5381m.m12896d()) {
            return fArr[0];
        }
        return -1.0f;
    }

    /* JADX INFO: renamed from: a */
    public final void m12874a(RectF rectF, Path path) {
        C5375g c5375g = this.f24931b;
        this.f24938j2.m12899a(c5375g.f24903a, this.f24948s2, c5375g.f24912j, rectF, this.f24937i2, path);
        if (this.f24931b.f24911i != 1.0f) {
            Matrix matrix = this.f24922H;
            matrix.reset();
            float f11 = this.f24931b.f24911i;
            matrix.setScale(f11, f11, rectF.width() / 2.0f, rectF.height() / 2.0f);
            path.transform(matrix);
        }
        path.computeBounds(this.f24942n2, true);
    }

    /* JADX INFO: renamed from: c */
    public void mo12875c(Canvas canvas) {
        C5381m c5381m = this.f24944p2;
        float[] fArr = this.f24949t2;
        RectF rectFM12876d = m12876d();
        RectF rectF = this.f24927X;
        rectF.set(rectFM12876d);
        float fM12877e = m12877e();
        rectF.inset(fM12877e, fM12877e);
        float fM12873b = m12873b(rectF, c5381m, fArr);
        Paint paint = this.f24936h2;
        if (fM12873b < 0.0f) {
            canvas.drawPath(this.f24924M, paint);
        } else {
            float f11 = fM12873b * this.f24931b.f24912j;
            canvas.drawRoundRect(rectF, f11, f11, paint);
        }
    }

    /* JADX INFO: renamed from: d */
    public final RectF m12876d() {
        Rect bounds = getBounds();
        RectF rectF = this.f24925Q;
        rectF.set(bounds);
        return rectF;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0090  */
    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        PorterDuffColorFilter porterDuffColorFilter = this.f24939k2;
        Paint paint = this.f24926V1;
        paint.setColorFilter(porterDuffColorFilter);
        int alpha = paint.getAlpha();
        int i11 = this.f24931b.f24914l;
        paint.setAlpha(((i11 + (i11 >>> 7)) * alpha) >>> 8);
        PorterDuffColorFilter porterDuffColorFilter2 = this.f24940l2;
        Paint paint2 = this.f24936h2;
        paint2.setColorFilter(porterDuffColorFilter2);
        paint2.setStrokeWidth(this.f24931b.f24913k);
        int alpha2 = paint2.getAlpha();
        int i12 = this.f24931b.f24914l;
        paint2.setAlpha(((i12 + (i12 >>> 7)) * alpha2) >>> 8);
        Paint.Style style = this.f24931b.f24919q;
        if (style == Paint.Style.FILL_AND_STROKE || style == Paint.Style.FILL) {
            boolean z9 = this.f24935f;
            Path path = this.f24923L;
            if (z9) {
                m12874a(m12876d(), path);
                this.f24935f = false;
            }
            C5375g c5375g = this.f24931b;
            c5375g.getClass();
            if (c5375g.f24917o > 0 && !c5375g.f24903a.m12897e(m12876d())) {
                float[] fArr = this.f24948s2;
                if (fArr != null) {
                    int i13 = 1;
                    if (fArr.length > 1) {
                        float f11 = fArr[0];
                        while (true) {
                            if (i13 < fArr.length) {
                                if (fArr[i13] == f11) {
                                    i13++;
                                }
                            } else if (!this.f24931b.f24903a.m12896d()) {
                            }
                            path.isConvex();
                        }
                    } else if (!this.f24931b.f24903a.m12896d()) {
                        path.isConvex();
                    }
                } else {
                    path.isConvex();
                }
            }
            C5381m c5381m = this.f24931b.f24903a;
            float[] fArr2 = this.f24948s2;
            RectF rectFM12876d = m12876d();
            float fM12873b = m12873b(rectFM12876d, c5381m, fArr2);
            if (fM12873b >= 0.0f) {
                float f12 = fM12873b * this.f24931b.f24912j;
                canvas.drawRoundRect(rectFM12876d, f12, f12, paint);
            } else {
                canvas.drawPath(path, paint);
            }
        }
        if (m12878f()) {
            if (this.f24947s) {
                C5381m c5381m2 = this.f24931b.f24903a;
                C5380l c5380lM12898f = c5381m2.m12898f();
                InterfaceC5372d interfaceC5372d = c5381m2.f24968e;
                C4206c c4206c = this.f24930a;
                c5380lM12898f.f24956e = c4206c.m11600F(interfaceC5372d);
                c5380lM12898f.f24957f = c4206c.m11600F(c5381m2.f24969f);
                c5380lM12898f.f24959h = c4206c.m11600F(c5381m2.f24971h);
                c5380lM12898f.f24958g = c4206c.m11600F(c5381m2.f24970g);
                this.f24944p2 = c5380lM12898f.m12889a();
                float[] fArr3 = this.f24948s2;
                if (fArr3 != null) {
                    if (this.f24949t2 == null) {
                        this.f24949t2 = new float[fArr3.length];
                    }
                    float fM12877e = m12877e();
                    int i14 = 0;
                    while (true) {
                        float[] fArr4 = this.f24948s2;
                        if (i14 >= fArr4.length) {
                            break;
                        }
                        this.f24949t2[i14] = Math.max(0.0f, fArr4[i14] - fM12877e);
                        i14++;
                    }
                } else {
                    this.f24949t2 = null;
                }
                C5381m c5381m3 = this.f24944p2;
                float[] fArr5 = this.f24949t2;
                float f13 = this.f24931b.f24912j;
                RectF rectFM12876d2 = m12876d();
                RectF rectF = this.f24927X;
                rectF.set(rectFM12876d2);
                float fM12877e2 = m12877e();
                rectF.inset(fM12877e2, fM12877e2);
                this.f24938j2.m12899a(c5381m3, fArr5, f13, rectF, null, this.f24924M);
                this.f24947s = false;
            }
            mo12875c(canvas);
        }
        paint.setAlpha(alpha);
        paint2.setAlpha(alpha2);
    }

    /* JADX INFO: renamed from: e */
    public final float m12877e() {
        if (m12878f()) {
            return this.f24936h2.getStrokeWidth() / 2.0f;
        }
        return 0.0f;
    }

    /* JADX INFO: renamed from: f */
    public final boolean m12878f() {
        Paint.Style style = this.f24931b.f24919q;
        return (style == Paint.Style.FILL_AND_STROKE || style == Paint.Style.STROKE) && this.f24936h2.getStrokeWidth() > 0.0f;
    }

    /* JADX INFO: renamed from: g */
    public final void m12879g(Context context) {
        this.f24931b.f24905c = new C8558a(context);
        m12887o();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        return this.f24931b.f24914l;
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        return this.f24931b;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void getOutline(Outline outline) {
        this.f24931b.getClass();
        RectF rectFM12876d = m12876d();
        if (rectFM12876d.isEmpty()) {
            return;
        }
        float fM12873b = m12873b(rectFM12876d, this.f24931b.f24903a, this.f24948s2);
        if (fM12873b >= 0.0f) {
            outline.setRoundRect(getBounds(), fM12873b * this.f24931b.f24912j);
            return;
        }
        boolean z9 = this.f24935f;
        Path path = this.f24923L;
        if (z9) {
            m12874a(rectFM12876d, path);
            this.f24935f = false;
        }
        AbstractC8212a.m17310a(outline, path);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean getPadding(Rect rect) {
        Rect rect2 = this.f24931b.f24910h;
        if (rect2 == null) {
            return super.getPadding(rect);
        }
        rect.set(rect2);
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final Region getTransparentRegion() {
        Rect bounds = getBounds();
        Region region = this.f24928Y;
        region.set(bounds);
        RectF rectFM12876d = m12876d();
        Path path = this.f24923L;
        m12874a(rectFM12876d, path);
        Region region2 = this.f24929Z;
        region2.setPath(path, region);
        region.op(region2, Region.Op.DIFFERENCE);
        return region;
    }

    /* JADX INFO: renamed from: h */
    public final void m12880h(C7476g c7476g) {
        if (this.f24945q2 == c7476g) {
            return;
        }
        this.f24945q2 = c7476g;
        int i11 = 0;
        while (true) {
            SpringAnimation[] springAnimationArr = this.f24946r2;
            if (i11 >= springAnimationArr.length) {
                m12885m(getState(), true);
                invalidateSelf();
                return;
            }
            if (springAnimationArr[i11] == null) {
                springAnimationArr[i11] = new SpringAnimation(this, f24921v2[i11]);
            }
            SpringAnimation springAnimation = springAnimationArr[i11];
            C7476g c7476g2 = new C7476g();
            c7476g2.m16001a((float) c7476g.f31281b);
            double d11 = c7476g.f31280a;
            c7476g2.m16002b((float) (d11 * d11));
            springAnimation.f1774u = c7476g2;
            i11++;
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m12881i(float f11) {
        C5375g c5375g = this.f24931b;
        if (c5375g.f24916n != f11) {
            c5375g.f24916n = f11;
            m12887o();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void invalidateSelf() {
        this.f24935f = true;
        this.f24947s = true;
        super.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        C5392x c5392x;
        if (!super.isStateful() && ((colorStateList = this.f24931b.f24908f) == null || !colorStateList.isStateful())) {
            this.f24931b.getClass();
            ColorStateList colorStateList3 = this.f24931b.f24907e;
            if ((colorStateList3 == null || !colorStateList3.isStateful()) && (((colorStateList2 = this.f24931b.f24906d) == null || !colorStateList2.isStateful()) && ((c5392x = this.f24931b.f24904b) == null || c5392x.f25009a <= 1))) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: j */
    public final void m12882j(ColorStateList colorStateList) {
        C5375g c5375g = this.f24931b;
        if (c5375g.f24906d != colorStateList) {
            c5375g.f24906d = colorStateList;
            onStateChange(getState());
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m12883k(C5392x c5392x) {
        C5375g c5375g = this.f24931b;
        if (c5375g.f24904b != c5392x) {
            c5375g.f24904b = c5392x;
            m12885m(getState(), true);
            invalidateSelf();
        }
    }

    /* JADX INFO: renamed from: l */
    public final boolean m12884l(int[] iArr) {
        boolean z9;
        Paint paint;
        int color;
        int colorForState;
        Paint paint2;
        int color2;
        int colorForState2;
        if (this.f24931b.f24906d == null || color2 == (colorForState2 = this.f24931b.f24906d.getColorForState(iArr, (color2 = (paint2 = this.f24926V1).getColor())))) {
            z9 = false;
        } else {
            paint2.setColor(colorForState2);
            z9 = true;
        }
        if (this.f24931b.f24907e == null || color == (colorForState = this.f24931b.f24907e.getColorForState(iArr, (color = (paint = this.f24936h2).getColor())))) {
            return z9;
        }
        paint.setColor(colorForState);
        return true;
    }

    /* JADX INFO: renamed from: m */
    public final void m12885m(int[] iArr, boolean z9) {
        int i11;
        InterfaceC5372d interfaceC5372d;
        RectF rectFM12876d = m12876d();
        if (this.f24931b.f24904b == null || rectFM12876d.isEmpty()) {
            return;
        }
        int i12 = 0;
        boolean z11 = z9 | (this.f24945q2 == null);
        if (this.f24948s2 == null) {
            this.f24948s2 = new float[4];
        }
        C5392x c5392x = this.f24931b.f24904b;
        int[][] iArr2 = c5392x.f25011c;
        int i13 = c5392x.f25009a;
        int i14 = 0;
        while (true) {
            i11 = -1;
            if (i14 >= i13) {
                i14 = -1;
                break;
            } else if (StateSet.stateSetMatches(iArr2[i14], iArr)) {
                break;
            } else {
                i14++;
            }
        }
        if (i14 < 0) {
            int[] iArr3 = StateSet.WILD_CARD;
            int[][] iArr4 = c5392x.f25011c;
            for (int i15 = 0; i15 < i13; i15++) {
                if (StateSet.stateSetMatches(iArr4[i15], iArr3)) {
                    i11 = i15;
                    break;
                }
            }
            i14 = i11;
        }
        C5381m c5381m = c5392x.f25012d[i14];
        while (i12 < 4) {
            this.f24938j2.getClass();
            if (i12 == 1) {
                interfaceC5372d = c5381m.f24970g;
            } else if (i12 != 2) {
                interfaceC5372d = i12 != 3 ? c5381m.f24969f : c5381m.f24968e;
            } else {
                interfaceC5372d = c5381m.f24971h;
            }
            float fMo12868a = interfaceC5372d.mo12868a(rectFM12876d);
            if (z11) {
                this.f24948s2[i12] = fMo12868a;
            }
            SpringAnimation[] springAnimationArr = this.f24946r2;
            SpringAnimation springAnimation = springAnimationArr[i12];
            if (springAnimation != null) {
                springAnimation.m1242j(fMo12868a);
                if (z11) {
                    SpringAnimation springAnimation2 = springAnimationArr[i12];
                    if (springAnimation2.f1774u.f31281b <= 0.0d) {
                        throw new UnsupportedOperationException("Spring animations can only come to an end when there is damping");
                    }
                    if (!DynamicAnimation.m1233e().m16000a()) {
                        throw new AndroidRuntimeException("Animations may only be started on the same thread as the animation handler");
                    }
                    if (springAnimation2.f1767f) {
                        springAnimation2.f1776w = true;
                    }
                } else {
                    continue;
                }
            }
            i12++;
        }
        if (z11) {
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        this.f24931b = new C5375g(this.f24931b);
        return this;
    }

    /* JADX INFO: renamed from: n */
    public final boolean m12886n() {
        PorterDuffColorFilter porterDuffColorFilter;
        PorterDuffColorFilter porterDuffColorFilter2 = this.f24939k2;
        PorterDuffColorFilter porterDuffColorFilter3 = this.f24940l2;
        C5375g c5375g = this.f24931b;
        ColorStateList colorStateList = c5375g.f24908f;
        PorterDuff.Mode mode = c5375g.f24909g;
        if (colorStateList == null || mode == null) {
            int color = this.f24926V1.getColor();
            C5375g c5375g2 = this.f24931b;
            float f11 = c5375g2.f24916n + 0.0f + c5375g2.f24915m;
            C8558a c8558a = c5375g2.f24905c;
            int iM17656a = c8558a != null ? c8558a.m17656a(f11, color) : color;
            this.f24941m2 = iM17656a;
            porterDuffColorFilter = iM17656a != color ? new PorterDuffColorFilter(iM17656a, PorterDuff.Mode.SRC_IN) : null;
        } else {
            int colorForState = colorStateList.getColorForState(getState(), 0);
            C5375g c5375g3 = this.f24931b;
            float f12 = c5375g3.f24916n + 0.0f + c5375g3.f24915m;
            C8558a c8558a2 = c5375g3.f24905c;
            if (c8558a2 != null) {
                colorForState = c8558a2.m17656a(f12, colorForState);
            }
            this.f24941m2 = colorForState;
            porterDuffColorFilter = new PorterDuffColorFilter(colorForState, mode);
        }
        this.f24939k2 = porterDuffColorFilter;
        this.f24931b.getClass();
        this.f24940l2 = null;
        this.f24931b.getClass();
        return (Objects.equals(porterDuffColorFilter2, this.f24939k2) && Objects.equals(porterDuffColorFilter3, this.f24940l2)) ? false : true;
    }

    /* JADX INFO: renamed from: o */
    public final void m12887o() {
        C5375g c5375g = this.f24931b;
        float f11 = c5375g.f24916n + 0.0f;
        c5375g.f24917o = (int) Math.ceil(0.75f * f11);
        this.f24931b.f24918p = (int) Math.ceil(f11 * 0.25f);
        m12886n();
        super.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        this.f24935f = true;
        this.f24947s = true;
        super.onBoundsChange(rect);
        if (this.f24931b.f24904b != null && !rect.isEmpty()) {
            m12885m(getState(), this.f24943o2);
        }
        this.f24943o2 = rect.isEmpty();
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onStateChange(int[] iArr) {
        if (this.f24931b.f24904b != null) {
            m12885m(iArr, false);
        }
        boolean z9 = m12884l(iArr) || m12886n();
        if (z9) {
            invalidateSelf();
        }
        return z9;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i11) {
        C5375g c5375g = this.f24931b;
        if (c5375g.f24914l != i11) {
            c5375g.f24914l = i11;
            super.invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.f24931b.getClass();
        super.invalidateSelf();
    }

    @Override // p191hb.InterfaceC5391w
    public final void setShapeAppearanceModel(C5381m c5381m) {
        C5375g c5375g = this.f24931b;
        c5375g.f24903a = c5381m;
        c5375g.f24904b = null;
        this.f24948s2 = null;
        this.f24949t2 = null;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTint(int i11) {
        setTintList(ColorStateList.valueOf(i11));
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintList(ColorStateList colorStateList) {
        this.f24931b.f24908f = colorStateList;
        m12886n();
        super.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintMode(PorterDuff.Mode mode) {
        C5375g c5375g = this.f24931b;
        if (c5375g.f24909g != mode) {
            c5375g.f24909g = mode;
            m12886n();
            super.invalidateSelf();
        }
    }

    public C5377i(C5381m c5381m) {
        this(new C5375g(c5381m));
    }

    public C5377i(C5375g c5375g) {
        C5383o c5383o;
        this.f24930a = new C4206c(11, this);
        this.f24932c = new AbstractC5389u[4];
        this.f24933d = new AbstractC5389u[4];
        this.f24934e = new BitSet(8);
        this.f24922H = new Matrix();
        this.f24923L = new Path();
        this.f24924M = new Path();
        this.f24925Q = new RectF();
        this.f24927X = new RectF();
        this.f24928Y = new Region();
        this.f24929Z = new Region();
        Paint paint = new Paint(1);
        this.f24926V1 = paint;
        Paint paint2 = new Paint(1);
        this.f24936h2 = paint2;
        new C5128a();
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            c5383o = AbstractC5382n.f24976a;
        } else {
            c5383o = new C5383o();
        }
        this.f24938j2 = c5383o;
        this.f24942n2 = new RectF();
        this.f24943o2 = true;
        this.f24946r2 = new SpringAnimation[4];
        this.f24931b = c5375g;
        paint2.setStyle(Paint.Style.STROKE);
        paint.setStyle(Paint.Style.FILL);
        m12886n();
        m12884l(getState());
        this.f24937i2 = new C4208e(14, this);
    }
}
