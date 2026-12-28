package la;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import com.samsung.android.app.smartcapture.R;
import p191hb.C5375g;
import p191hb.C5377i;
import p191hb.C5381m;
import p191hb.C5392x;
import p191hb.InterfaceC5391w;
import p234j5.C6099a;
import p315n4.C7476g;
import p545x9.AbstractC11845q;

/* JADX INFO: renamed from: la.e */
/* JADX INFO: loaded from: classes.dex */
public final class C6667e {

    /* JADX INFO: renamed from: a */
    public final C6666d f29088a;

    /* JADX INFO: renamed from: b */
    public C5381m f29089b;

    /* JADX INFO: renamed from: c */
    public C5392x f29090c;

    /* JADX INFO: renamed from: d */
    public C7476g f29091d;

    /* JADX INFO: renamed from: e */
    public C6099a f29092e;

    /* JADX INFO: renamed from: f */
    public int f29093f;

    /* JADX INFO: renamed from: g */
    public int f29094g;

    /* JADX INFO: renamed from: h */
    public int f29095h;

    /* JADX INFO: renamed from: i */
    public int f29096i;

    /* JADX INFO: renamed from: j */
    public int f29097j;

    /* JADX INFO: renamed from: k */
    public int f29098k;

    /* JADX INFO: renamed from: l */
    public PorterDuff.Mode f29099l;

    /* JADX INFO: renamed from: m */
    public ColorStateList f29100m;

    /* JADX INFO: renamed from: n */
    public ColorStateList f29101n;

    /* JADX INFO: renamed from: o */
    public ColorStateList f29102o;

    /* JADX INFO: renamed from: p */
    public C5377i f29103p;

    /* JADX INFO: renamed from: t */
    public boolean f29107t;

    /* JADX INFO: renamed from: v */
    public RippleDrawable f29109v;

    /* JADX INFO: renamed from: w */
    public int f29110w;

    /* JADX INFO: renamed from: q */
    public boolean f29104q = false;

    /* JADX INFO: renamed from: r */
    public boolean f29105r = false;

    /* JADX INFO: renamed from: s */
    public boolean f29106s = false;

    /* JADX INFO: renamed from: u */
    public boolean f29108u = true;

    public C6667e(C6666d c6666d, C5381m c5381m) {
        this.f29088a = c6666d;
        this.f29089b = c5381m;
    }

    /* JADX INFO: renamed from: a */
    public final C5377i m14758a(boolean z9) {
        RippleDrawable rippleDrawable = this.f29109v;
        if (rippleDrawable == null || rippleDrawable.getNumberOfLayers() <= 0) {
            return null;
        }
        return (C5377i) ((LayerDrawable) ((InsetDrawable) this.f29109v.getDrawable(0)).getDrawable()).getDrawable(!z9 ? 1 : 0);
    }

    /* JADX INFO: renamed from: b */
    public final void m14759b(int i11, int i12) {
        C6666d c6666d = this.f29088a;
        int paddingStart = c6666d.getPaddingStart();
        int paddingTop = c6666d.getPaddingTop();
        int paddingEnd = c6666d.getPaddingEnd();
        int paddingBottom = c6666d.getPaddingBottom();
        int i13 = this.f29095h;
        int i14 = this.f29096i;
        this.f29096i = i12;
        this.f29095h = i11;
        if (!this.f29105r) {
            m14760c();
        }
        c6666d.setPaddingRelative(paddingStart, (paddingTop + i11) - i13, paddingEnd, (paddingBottom + i12) - i14);
    }

    /* JADX INFO: renamed from: c */
    public final void m14760c() {
        C5377i c5377i = new C5377i(this.f29089b);
        C5392x c5392x = this.f29090c;
        if (c5392x != null) {
            c5377i.m12883k(c5392x);
        }
        C7476g c7476g = this.f29091d;
        if (c7476g != null) {
            c5377i.m12880h(c7476g);
        }
        C6099a c6099a = this.f29092e;
        if (c6099a != null) {
            c5377i.f24950u2 = c6099a;
        }
        C6666d c6666d = this.f29088a;
        c5377i.m12879g(c6666d.getContext());
        c5377i.setTintList(this.f29100m);
        PorterDuff.Mode mode = this.f29099l;
        if (mode != null) {
            c5377i.setTintMode(mode);
        }
        float f11 = this.f29098k;
        ColorStateList colorStateList = this.f29101n;
        c5377i.f24931b.f24913k = f11;
        c5377i.invalidateSelf();
        C5375g c5375g = c5377i.f24931b;
        if (c5375g.f24907e != colorStateList) {
            c5375g.f24907e = colorStateList;
            c5377i.onStateChange(c5377i.getState());
        }
        C5377i c5377i2 = new C5377i(this.f29089b);
        C5392x c5392x2 = this.f29090c;
        if (c5392x2 != null) {
            c5377i2.m12883k(c5392x2);
        }
        C7476g c7476g2 = this.f29091d;
        if (c7476g2 != null) {
            c5377i2.m12880h(c7476g2);
        }
        c5377i2.setTint(0);
        float f12 = this.f29098k;
        int iM21166a = this.f29104q ? AbstractC11845q.m21166a(c6666d, R.attr.colorSurface) : 0;
        c5377i2.f24931b.f24913k = f12;
        c5377i2.invalidateSelf();
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(iM21166a);
        C5375g c5375g2 = c5377i2.f24931b;
        if (c5375g2.f24907e != colorStateListValueOf) {
            c5375g2.f24907e = colorStateListValueOf;
            c5377i2.onStateChange(c5377i2.getState());
        }
        C5377i c5377i3 = new C5377i(this.f29089b);
        this.f29103p = c5377i3;
        C5392x c5392x3 = this.f29090c;
        if (c5392x3 != null) {
            c5377i3.m12883k(c5392x3);
        }
        C7476g c7476g3 = this.f29091d;
        if (c7476g3 != null) {
            this.f29103p.m12880h(c7476g3);
        }
        this.f29103p.setTint(-1);
        ColorStateList colorStateListValueOf2 = this.f29102o;
        if (colorStateListValueOf2 == null) {
            colorStateListValueOf2 = ColorStateList.valueOf(0);
        }
        RippleDrawable rippleDrawable = new RippleDrawable(colorStateListValueOf2, new InsetDrawable((Drawable) new LayerDrawable(new Drawable[]{c5377i2, c5377i}), this.f29093f, this.f29095h, this.f29094g, this.f29096i), this.f29103p);
        this.f29109v = rippleDrawable;
        c6666d.setInternalBackground(rippleDrawable);
        C5377i c5377iM14758a = m14758a(false);
        if (c5377iM14758a != null) {
            c5377iM14758a.m12881i(this.f29110w);
            c5377iM14758a.setState(c6666d.getDrawableState());
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m14761d() {
        InterfaceC5391w interfaceC5391w;
        C5377i c5377iM14758a = m14758a(false);
        if (c5377iM14758a != null) {
            C5392x c5392x = this.f29090c;
            if (c5392x != null) {
                c5377iM14758a.m12883k(c5392x);
            } else {
                c5377iM14758a.setShapeAppearanceModel(this.f29089b);
            }
            C7476g c7476g = this.f29091d;
            if (c7476g != null) {
                c5377iM14758a.m12880h(c7476g);
            }
        }
        C5377i c5377iM14758a2 = m14758a(true);
        if (c5377iM14758a2 != null) {
            C5392x c5392x2 = this.f29090c;
            if (c5392x2 != null) {
                c5377iM14758a2.m12883k(c5392x2);
            } else {
                c5377iM14758a2.setShapeAppearanceModel(this.f29089b);
            }
            C7476g c7476g2 = this.f29091d;
            if (c7476g2 != null) {
                c5377iM14758a2.m12880h(c7476g2);
            }
        }
        RippleDrawable rippleDrawable = this.f29109v;
        if (rippleDrawable == null || rippleDrawable.getNumberOfLayers() <= 1) {
            interfaceC5391w = null;
        } else {
            interfaceC5391w = this.f29109v.getNumberOfLayers() > 2 ? (InterfaceC5391w) this.f29109v.getDrawable(2) : (InterfaceC5391w) this.f29109v.getDrawable(1);
        }
        if (interfaceC5391w != null) {
            interfaceC5391w.setShapeAppearanceModel(this.f29089b);
            if (interfaceC5391w instanceof C5377i) {
                C5377i c5377i = (C5377i) interfaceC5391w;
                C5392x c5392x3 = this.f29090c;
                if (c5392x3 != null) {
                    c5377i.m12883k(c5392x3);
                }
                C7476g c7476g3 = this.f29091d;
                if (c7476g3 != null) {
                    c5377i.m12880h(c7476g3);
                }
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m14762e() {
        C5377i c5377iM14758a = m14758a(false);
        C5377i c5377iM14758a2 = m14758a(true);
        if (c5377iM14758a != null) {
            float f11 = this.f29098k;
            ColorStateList colorStateList = this.f29101n;
            c5377iM14758a.f24931b.f24913k = f11;
            c5377iM14758a.invalidateSelf();
            C5375g c5375g = c5377iM14758a.f24931b;
            if (c5375g.f24907e != colorStateList) {
                c5375g.f24907e = colorStateList;
                c5377iM14758a.onStateChange(c5377iM14758a.getState());
            }
            if (c5377iM14758a2 != null) {
                float f12 = this.f29098k;
                int iM21166a = this.f29104q ? AbstractC11845q.m21166a(this.f29088a, R.attr.colorSurface) : 0;
                c5377iM14758a2.f24931b.f24913k = f12;
                c5377iM14758a2.invalidateSelf();
                ColorStateList colorStateListValueOf = ColorStateList.valueOf(iM21166a);
                C5375g c5375g2 = c5377iM14758a2.f24931b;
                if (c5375g2.f24907e != colorStateListValueOf) {
                    c5375g2.f24907e = colorStateListValueOf;
                    c5377iM14758a2.onStateChange(c5377iM14758a2.getState());
                }
            }
        }
    }
}
