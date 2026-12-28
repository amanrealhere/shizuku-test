package p543x7;

import android.graphics.BlendMode;
import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import com.samsung.android.sdk.cover.ScoverState;
import com.samsung.android.sdk.routines.p070v3.data.result.CustomCodeBase;
import java.util.ArrayList;
import java.util.List;
import p009a8.C0171f;
import p031b8.C1078a;
import p031b8.C1079b;
import p048c8.AbstractC1583g;
import p048c8.C1594r;
import p048c8.EnumC1584h;
import p087d8.AbstractC3957c;
import p087d8.C3967m;
import p143f9.C4679l;
import p188h8.AbstractC5363f;
import p301m3.AbstractC7139b;
import p301m3.AbstractC7142e;
import p301m3.EnumC7138a;
import p498v7.AbstractC10693d;
import p498v7.C10718w;
import p498v7.EnumC10687a;
import p498v7.InterfaceC10721z;
import p576y7.AbstractC12280e;
import p576y7.C12281f;
import p576y7.C12283h;
import p576y7.C12293r;
import p576y7.InterfaceC12276a;

/* JADX INFO: renamed from: x7.g */
/* JADX INFO: loaded from: classes.dex */
public final class C11634g implements InterfaceC11632e, InterfaceC12276a, InterfaceC11638k {

    /* JADX INFO: renamed from: a */
    public final Path f45052a;

    /* JADX INFO: renamed from: b */
    public final C3967m f45053b;

    /* JADX INFO: renamed from: c */
    public final AbstractC3957c f45054c;

    /* JADX INFO: renamed from: d */
    public final String f45055d;

    /* JADX INFO: renamed from: e */
    public final boolean f45056e;

    /* JADX INFO: renamed from: f */
    public final ArrayList f45057f;

    /* JADX INFO: renamed from: g */
    public final C12281f f45058g;

    /* JADX INFO: renamed from: h */
    public final C12281f f45059h;

    /* JADX INFO: renamed from: i */
    public C12293r f45060i;

    /* JADX INFO: renamed from: j */
    public final C10718w f45061j;

    /* JADX INFO: renamed from: k */
    public AbstractC12280e f45062k;

    /* JADX INFO: renamed from: l */
    public float f45063l;

    /* JADX INFO: renamed from: m */
    public final C12283h f45064m;

    public C11634g(C10718w c10718w, AbstractC3957c abstractC3957c, C1594r c1594r) {
        Path path = new Path();
        this.f45052a = path;
        C3967m c3967m = new C3967m(1, 2);
        this.f45053b = c3967m;
        this.f45057f = new ArrayList();
        this.f45054c = abstractC3957c;
        String str = c1594r.f6506c;
        C1078a c1078a = c1594r.f6508e;
        C1078a c1078a2 = c1594r.f6507d;
        this.f45055d = str;
        this.f45056e = c1594r.f6509f;
        this.f45061j = c10718w;
        if (abstractC3957c.mo11389k() != null) {
            AbstractC12280e abstractC12280eMo2684u0 = ((C1079b) abstractC3957c.mo11389k().f21320b).mo2684u0();
            this.f45062k = abstractC12280eMo2684u0;
            abstractC12280eMo2684u0.m21809a(this);
            abstractC3957c.m11385d(this.f45062k);
        }
        if (abstractC3957c.mo11390l() != null) {
            this.f45064m = new C12283h(this, abstractC3957c, abstractC3957c.mo11390l());
        }
        BlendMode blendMode = null;
        if (c1078a2 == null) {
            this.f45058g = null;
            this.f45059h = null;
            return;
        }
        EnumC1584h enumC1584h = abstractC3957c.f20595p.f20644y;
        enumC1584h.getClass();
        int i11 = AbstractC1583g.f6476a[enumC1584h.ordinal()];
        EnumC7138a enumC7138a = i11 != 2 ? i11 != 3 ? i11 != 4 ? i11 != 5 ? i11 != 6 ? null : EnumC7138a.PLUS : EnumC7138a.LIGHTEN : EnumC7138a.DARKEN : EnumC7138a.OVERLAY : EnumC7138a.SCREEN;
        int i12 = AbstractC7142e.f30404a;
        if (enumC7138a != null) {
            switch (AbstractC7139b.f30397a[enumC7138a.ordinal()]) {
                case 1:
                    blendMode = BlendMode.CLEAR;
                    break;
                case 2:
                    blendMode = BlendMode.SRC;
                    break;
                case 3:
                    blendMode = BlendMode.DST;
                    break;
                case 4:
                    blendMode = BlendMode.SRC_OVER;
                    break;
                case 5:
                    blendMode = BlendMode.DST_OVER;
                    break;
                case 6:
                    blendMode = BlendMode.SRC_IN;
                    break;
                case 7:
                    blendMode = BlendMode.DST_IN;
                    break;
                case 8:
                    blendMode = BlendMode.SRC_OUT;
                    break;
                case 9:
                    blendMode = BlendMode.DST_OUT;
                    break;
                case 10:
                    blendMode = BlendMode.SRC_ATOP;
                    break;
                case 11:
                    blendMode = BlendMode.DST_ATOP;
                    break;
                case 12:
                    blendMode = BlendMode.XOR;
                    break;
                case 13:
                    blendMode = BlendMode.PLUS;
                    break;
                case 14:
                    blendMode = BlendMode.MODULATE;
                    break;
                case 15:
                    blendMode = BlendMode.SCREEN;
                    break;
                case 16:
                    blendMode = BlendMode.OVERLAY;
                    break;
                case 17:
                    blendMode = BlendMode.DARKEN;
                    break;
                case 18:
                    blendMode = BlendMode.LIGHTEN;
                    break;
                case 19:
                    blendMode = BlendMode.COLOR_DODGE;
                    break;
                case 20:
                    blendMode = BlendMode.COLOR_BURN;
                    break;
                case 21:
                    blendMode = BlendMode.HARD_LIGHT;
                    break;
                case 22:
                    blendMode = BlendMode.SOFT_LIGHT;
                    break;
                case 23:
                    blendMode = BlendMode.DIFFERENCE;
                    break;
                case 24:
                    blendMode = BlendMode.EXCLUSION;
                    break;
                case 25:
                    blendMode = BlendMode.MULTIPLY;
                    break;
                case 26:
                    blendMode = BlendMode.HUE;
                    break;
                case 27:
                    blendMode = BlendMode.SATURATION;
                    break;
                case 28:
                    blendMode = BlendMode.COLOR;
                    break;
                case 29:
                    blendMode = BlendMode.LUMINOSITY;
                    break;
            }
        }
        c3967m.setBlendMode(blendMode);
        path.setFillType(c1594r.f6505b);
        AbstractC12280e abstractC12280eMo2684u1 = c1078a2.mo2684u0();
        this.f45058g = (C12281f) abstractC12280eMo2684u1;
        abstractC12280eMo2684u1.m21809a(this);
        abstractC3957c.m11385d(abstractC12280eMo2684u1);
        AbstractC12280e abstractC12280eMo2684u2 = c1078a.mo2684u0();
        this.f45059h = (C12281f) abstractC12280eMo2684u2;
        abstractC12280eMo2684u2.m21809a(this);
        abstractC3957c.m11385d(abstractC12280eMo2684u2);
    }

    @Override // p576y7.InterfaceC12276a
    /* JADX INFO: renamed from: a */
    public final void mo11382a() {
        this.f45061j.invalidateSelf();
    }

    @Override // p543x7.InterfaceC11630c
    /* JADX INFO: renamed from: b */
    public final void mo11383b(List list, List list2) {
        for (int i11 = 0; i11 < list2.size(); i11++) {
            InterfaceC11630c interfaceC11630c = (InterfaceC11630c) list2.get(i11);
            if (interfaceC11630c instanceof InterfaceC11641n) {
                this.f45057f.add((InterfaceC11641n) interfaceC11630c);
            }
        }
    }

    @Override // p543x7.InterfaceC11632e
    /* JADX INFO: renamed from: c */
    public final void mo11384c(RectF rectF, Matrix matrix, boolean z9) {
        Path path = this.f45052a;
        path.reset();
        int i11 = 0;
        while (true) {
            ArrayList arrayList = this.f45057f;
            if (i11 >= arrayList.size()) {
                path.computeBounds(rectF, false);
                rectF.set(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f);
                return;
            } else {
                path.addPath(((InterfaceC11641n) arrayList.get(i11)).mo20933g(), matrix);
                i11++;
            }
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // p543x7.InterfaceC11632e
    /* JADX INFO: renamed from: e */
    public final void mo11386e(Canvas canvas, Matrix matrix, int i11) {
        BlurMaskFilter blurMaskFilter;
        if (this.f45056e) {
            return;
        }
        EnumC10687a enumC10687a = AbstractC10693d.f42680a;
        C12281f c12281f = this.f45058g;
        int iM21820l = c12281f.m21820l(c12281f.m21810b(), c12281f.m21812d());
        int iIntValue = (int) ((((i11 / 255.0f) * ((Integer) this.f45059h.mo21814f()).intValue()) / 100.0f) * 255.0f);
        PointF pointF = AbstractC5363f.f24835a;
        int i12 = 0;
        int iMax = (Math.max(0, Math.min(ScoverState.TYPE_NFC_SMART_COVER, iIntValue)) << 24) | (iM21820l & CustomCodeBase.CUSTOM_CODE_VALUE_MASK);
        C3967m c3967m = this.f45053b;
        c3967m.setColor(iMax);
        C12293r c12293r = this.f45060i;
        if (c12293r != null) {
            c3967m.setColorFilter((ColorFilter) c12293r.mo21814f());
        }
        AbstractC12280e abstractC12280e = this.f45062k;
        if (abstractC12280e != null) {
            float fFloatValue = ((Float) abstractC12280e.mo21814f()).floatValue();
            if (fFloatValue == 0.0f) {
                c3967m.setMaskFilter(null);
            } else if (fFloatValue != this.f45063l) {
                AbstractC3957c abstractC3957c = this.f45054c;
                if (abstractC3957c.f20578A == fFloatValue) {
                    blurMaskFilter = abstractC3957c.f20579B;
                } else {
                    BlurMaskFilter blurMaskFilter2 = new BlurMaskFilter(fFloatValue / 2.0f, BlurMaskFilter.Blur.NORMAL);
                    abstractC3957c.f20579B = blurMaskFilter2;
                    abstractC3957c.f20578A = fFloatValue;
                    blurMaskFilter = blurMaskFilter2;
                }
                c3967m.setMaskFilter(blurMaskFilter);
            }
            this.f45063l = fFloatValue;
        }
        C12283h c12283h = this.f45064m;
        if (c12283h != null) {
            c12283h.m21821b(c3967m);
        }
        Path path = this.f45052a;
        path.reset();
        while (true) {
            ArrayList arrayList = this.f45057f;
            if (i12 >= arrayList.size()) {
                canvas.drawPath(path, c3967m);
                EnumC10687a enumC10687a2 = AbstractC10693d.f42680a;
                return;
            } else {
                path.addPath(((InterfaceC11641n) arrayList.get(i12)).mo20933g(), matrix);
                i12++;
            }
        }
    }

    @Override // p009a8.InterfaceC0172g
    /* JADX INFO: renamed from: f */
    public final void mo405f(C0171f c0171f, int i11, ArrayList arrayList, C0171f c0171f2) {
        AbstractC5363f.m12853f(c0171f, i11, arrayList, c0171f2, this);
    }

    @Override // p543x7.InterfaceC11630c
    public final String getName() {
        return this.f45055d;
    }

    @Override // p009a8.InterfaceC0172g
    /* JADX INFO: renamed from: h */
    public final void mo406h(C4679l c4679l, Object obj) {
        PointF pointF = InterfaceC10721z.f42806a;
        if (obj == 1) {
            this.f45058g.m21819k(c4679l);
            return;
        }
        if (obj == 4) {
            this.f45059h.m21819k(c4679l);
            return;
        }
        ColorFilter colorFilter = InterfaceC10721z.f42800F;
        AbstractC3957c abstractC3957c = this.f45054c;
        if (obj == colorFilter) {
            C12293r c12293r = this.f45060i;
            if (c12293r != null) {
                abstractC3957c.m11393o(c12293r);
            }
            C12293r c12293r2 = new C12293r(c4679l, null);
            this.f45060i = c12293r2;
            c12293r2.m21809a(this);
            abstractC3957c.m11385d(this.f45060i);
            return;
        }
        if (obj == InterfaceC10721z.f42810e) {
            AbstractC12280e abstractC12280e = this.f45062k;
            if (abstractC12280e != null) {
                abstractC12280e.m21819k(c4679l);
                return;
            }
            C12293r c12293r3 = new C12293r(c4679l, null);
            this.f45062k = c12293r3;
            c12293r3.m21809a(this);
            abstractC3957c.m11385d(this.f45062k);
            return;
        }
        C12283h c12283h = this.f45064m;
        if (obj == 5 && c12283h != null) {
            c12283h.f46552b.m21819k(c4679l);
            return;
        }
        if (obj == InterfaceC10721z.f42796B && c12283h != null) {
            c12283h.m21822c(c4679l);
            return;
        }
        if (obj == InterfaceC10721z.f42797C && c12283h != null) {
            c12283h.f46554d.m21819k(c4679l);
            return;
        }
        if (obj == InterfaceC10721z.f42798D && c12283h != null) {
            c12283h.f46555e.m21819k(c4679l);
        } else {
            if (obj != InterfaceC10721z.f42799E || c12283h == null) {
                return;
            }
            c12283h.f46556f.m21819k(c4679l);
        }
    }
}
