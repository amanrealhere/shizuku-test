package p543x7;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PointF;
import p048c8.AbstractC1597u;
import p048c8.C1600x;
import p048c8.EnumC1598v;
import p048c8.EnumC1599w;
import p087d8.AbstractC3957c;
import p087d8.C3967m;
import p143f9.C4679l;
import p498v7.C10718w;
import p498v7.InterfaceC10721z;
import p576y7.AbstractC12280e;
import p576y7.C12281f;
import p576y7.C12293r;

/* JADX INFO: renamed from: x7.u */
/* JADX INFO: loaded from: classes.dex */
public final class C11648u extends AbstractC11629b {

    /* JADX INFO: renamed from: r */
    public final AbstractC3957c f45153r;

    /* JADX INFO: renamed from: s */
    public final String f45154s;

    /* JADX INFO: renamed from: t */
    public final boolean f45155t;

    /* JADX INFO: renamed from: u */
    public final C12281f f45156u;

    /* JADX INFO: renamed from: v */
    public C12293r f45157v;

    /* JADX WARN: Illegal instructions before constructor call */
    public C11648u(C10718w c10718w, AbstractC3957c abstractC3957c, C1600x c1600x) {
        EnumC1598v enumC1598v = c1600x.f6525g;
        enumC1598v.getClass();
        int i11 = AbstractC1597u.f6517a[enumC1598v.ordinal()];
        Paint.Cap cap = i11 != 1 ? i11 != 2 ? Paint.Cap.SQUARE : Paint.Cap.ROUND : Paint.Cap.BUTT;
        EnumC1599w enumC1599w = c1600x.f6526h;
        enumC1599w.getClass();
        int i12 = AbstractC1597u.f6518b[enumC1599w.ordinal()];
        super(c10718w, abstractC3957c, cap, i12 != 1 ? i12 != 2 ? i12 != 3 ? null : Paint.Join.ROUND : Paint.Join.MITER : Paint.Join.BEVEL, c1600x.f6527i, c1600x.f6523e, c1600x.f6524f, c1600x.f6521c, c1600x.f6520b);
        this.f45153r = abstractC3957c;
        this.f45154s = c1600x.f6519a;
        this.f45155t = c1600x.f6528j;
        AbstractC12280e abstractC12280eMo2684u0 = c1600x.f6522d.mo2684u0();
        this.f45156u = (C12281f) abstractC12280eMo2684u0;
        abstractC12280eMo2684u0.m21809a(this);
        abstractC3957c.m11385d(abstractC12280eMo2684u0);
    }

    @Override // p543x7.AbstractC11629b, p543x7.InterfaceC11632e
    /* JADX INFO: renamed from: e */
    public final void mo11386e(Canvas canvas, Matrix matrix, int i11) {
        if (this.f45155t) {
            return;
        }
        C12281f c12281f = this.f45156u;
        int iM21820l = c12281f.m21820l(c12281f.m21810b(), c12281f.m21812d());
        C3967m c3967m = this.f45024i;
        c3967m.setColor(iM21820l);
        C12293r c12293r = this.f45157v;
        if (c12293r != null) {
            c3967m.setColorFilter((ColorFilter) c12293r.mo21814f());
        }
        super.mo11386e(canvas, matrix, i11);
    }

    @Override // p543x7.InterfaceC11630c
    public final String getName() {
        return this.f45154s;
    }

    @Override // p543x7.AbstractC11629b, p009a8.InterfaceC0172g
    /* JADX INFO: renamed from: h */
    public final void mo406h(C4679l c4679l, Object obj) {
        super.mo406h(c4679l, obj);
        PointF pointF = InterfaceC10721z.f42806a;
        C12281f c12281f = this.f45156u;
        if (obj == 2) {
            c12281f.m21819k(c4679l);
            return;
        }
        if (obj == InterfaceC10721z.f42800F) {
            C12293r c12293r = this.f45157v;
            AbstractC3957c abstractC3957c = this.f45153r;
            if (c12293r != null) {
                abstractC3957c.m11393o(c12293r);
            }
            C12293r c12293r2 = new C12293r(c4679l, null);
            this.f45157v = c12293r2;
            c12293r2.m21809a(this);
            abstractC3957c.m11385d(c12281f);
        }
    }
}
