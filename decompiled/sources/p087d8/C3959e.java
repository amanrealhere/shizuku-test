package p087d8;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import androidx.collection.LongSparseArray;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p009a8.C0171f;
import p031b8.C1079b;
import p143f9.C4679l;
import p188h8.AbstractC5359b;
import p188h8.AbstractC5364g;
import p498v7.AbstractC10693d;
import p498v7.C10703i;
import p498v7.C10718w;
import p498v7.EnumC10687a;
import p498v7.InterfaceC10721z;
import p576y7.AbstractC12280e;
import p576y7.C12293r;

/* JADX INFO: renamed from: d8.e */
/* JADX INFO: loaded from: classes.dex */
public final class C3959e extends AbstractC3957c {

    /* JADX INFO: renamed from: C */
    public AbstractC12280e f20607C;

    /* JADX INFO: renamed from: D */
    public final ArrayList f20608D;

    /* JADX INFO: renamed from: E */
    public final RectF f20609E;

    /* JADX INFO: renamed from: F */
    public final RectF f20610F;

    /* JADX INFO: renamed from: G */
    public final Paint f20611G;

    /* JADX INFO: renamed from: H */
    public float f20612H;

    /* JADX INFO: renamed from: I */
    public boolean f20613I;

    public C3959e(C10718w c10718w, C3963i c3963i, List list, C10703i c10703i) {
        AbstractC3957c abstractC3957c;
        AbstractC3957c c3965k;
        super(c10718w, c3963i);
        this.f20608D = new ArrayList();
        this.f20609E = new RectF();
        this.f20610F = new RectF();
        this.f20611G = new Paint();
        this.f20613I = true;
        C1079b c1079b = c3963i.f20638s;
        if (c1079b != null) {
            AbstractC12280e abstractC12280eMo2684u0 = c1079b.mo2684u0();
            this.f20607C = abstractC12280eMo2684u0;
            m11385d(abstractC12280eMo2684u0);
            this.f20607C.m21809a(this);
        } else {
            this.f20607C = null;
        }
        LongSparseArray longSparseArray = new LongSparseArray(c10703i.f42706j.size());
        int size = list.size() - 1;
        AbstractC3957c abstractC3957c2 = null;
        while (true) {
            if (size < 0) {
                for (int i11 = 0; i11 < longSparseArray.size(); i11++) {
                    AbstractC3957c abstractC3957c3 = (AbstractC3957c) longSparseArray.get(longSparseArray.keyAt(i11));
                    if (abstractC3957c3 != null && (abstractC3957c = (AbstractC3957c) longSparseArray.get(abstractC3957c3.f20595p.f20625f)) != null) {
                        abstractC3957c3.f20599t = abstractC3957c;
                    }
                }
                return;
            }
            C3963i c3963i2 = (C3963i) list.get(size);
            switch (AbstractC3956b.f20576a[c3963i2.f20624e.ordinal()]) {
                case 1:
                    c3965k = new C3965k(c10718w, c3963i2, this, c10703i);
                    break;
                case 2:
                    c3965k = new C3959e(c10718w, c3963i2, (List) c10703i.f42699c.get(c3963i2.f20626g), c10703i);
                    break;
                case 3:
                    c3965k = new C3966l(c10718w, c3963i2);
                    break;
                case 4:
                    c3965k = new C3960f(c10718w, c3963i2);
                    break;
                case 5:
                    c3965k = new C3964j(c10718w, c3963i2);
                    break;
                case 6:
                    c3965k = new C3970p(c10718w, c3963i2);
                    break;
                default:
                    AbstractC5359b.m12837b("Unknown layer type " + c3963i2.f20624e);
                    c3965k = null;
                    break;
            }
            if (c3965k != null) {
                longSparseArray.put(c3965k.f20595p.f20623d, c3965k);
                if (abstractC3957c2 != null) {
                    abstractC3957c2.f20598s = c3965k;
                    abstractC3957c2 = null;
                } else {
                    this.f20608D.add(0, c3965k);
                    int i12 = AbstractC3958d.f20606a[c3963i2.f20640u.ordinal()];
                    if (i12 == 1 || i12 == 2) {
                        abstractC3957c2 = c3965k;
                    }
                }
            }
            size--;
        }
    }

    @Override // p087d8.AbstractC3957c, p543x7.InterfaceC11632e
    /* JADX INFO: renamed from: c */
    public final void mo11384c(RectF rectF, Matrix matrix, boolean z9) {
        super.mo11384c(rectF, matrix, z9);
        ArrayList arrayList = this.f20608D;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            RectF rectF2 = this.f20609E;
            rectF2.set(0.0f, 0.0f, 0.0f, 0.0f);
            ((AbstractC3957c) arrayList.get(size)).mo11384c(rectF2, this.f20593n, true);
            rectF.union(rectF2);
        }
    }

    @Override // p087d8.AbstractC3957c, p009a8.InterfaceC0172g
    /* JADX INFO: renamed from: h */
    public final void mo406h(C4679l c4679l, Object obj) {
        super.mo406h(c4679l, obj);
        if (obj == InterfaceC10721z.f42831z) {
            C12293r c12293r = new C12293r(c4679l, null);
            this.f20607C = c12293r;
            c12293r.m21809a(this);
            m11385d(this.f20607C);
        }
    }

    @Override // p087d8.AbstractC3957c
    /* JADX INFO: renamed from: j */
    public final void mo11388j(Canvas canvas, Matrix matrix, int i11) {
        EnumC10687a enumC10687a = AbstractC10693d.f42680a;
        C3963i c3963i = this.f20595p;
        float f11 = c3963i.f20634o;
        float f12 = c3963i.f20635p;
        RectF rectF = this.f20610F;
        rectF.set(0.0f, 0.0f, f11, f12);
        matrix.mapRect(rectF);
        boolean z9 = this.f20594o.f42773l2;
        ArrayList arrayList = this.f20608D;
        boolean z11 = z9 && arrayList.size() > 1 && i11 != 255;
        if (z11) {
            Paint paint = this.f20611G;
            paint.setAlpha(i11);
            AbstractC5364g.m12858e(canvas, rectF, paint);
        } else {
            canvas.save();
        }
        if (z11) {
            i11 = 255;
        }
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (((this.f20613I || !"__container".equals(c3963i.f20622c)) && !rectF.isEmpty()) ? canvas.clipRect(rectF) : true) {
                ((AbstractC3957c) arrayList.get(size)).mo11386e(canvas, matrix, i11);
            }
        }
        canvas.restore();
        EnumC10687a enumC10687a2 = AbstractC10693d.f42680a;
    }

    @Override // p087d8.AbstractC3957c
    /* JADX INFO: renamed from: p */
    public final void mo11394p(C0171f c0171f, int i11, ArrayList arrayList, C0171f c0171f2) {
        int i12 = 0;
        while (true) {
            ArrayList arrayList2 = this.f20608D;
            if (i12 >= arrayList2.size()) {
                return;
            }
            ((AbstractC3957c) arrayList2.get(i12)).mo405f(c0171f, i11, arrayList, c0171f2);
            i12++;
        }
    }

    @Override // p087d8.AbstractC3957c
    /* JADX INFO: renamed from: q */
    public final void mo11395q(boolean z9) {
        super.mo11395q(z9);
        Iterator it = this.f20608D.iterator();
        while (it.hasNext()) {
            ((AbstractC3957c) it.next()).mo11395q(z9);
        }
    }

    @Override // p087d8.AbstractC3957c
    /* JADX INFO: renamed from: r */
    public final void mo11396r(float f11) {
        EnumC10687a enumC10687a = AbstractC10693d.f42680a;
        this.f20612H = f11;
        super.mo11396r(f11);
        AbstractC12280e abstractC12280e = this.f20607C;
        C3963i c3963i = this.f20595p;
        if (abstractC12280e != null) {
            C10703i c10703i = this.f20594o.f42763a;
            f11 = ((((Float) abstractC12280e.mo21814f()).floatValue() * c3963i.f20621b.f42710n) - c3963i.f20621b.f42708l) / ((c10703i.f42709m - c10703i.f42708l) + 0.01f);
        }
        if (this.f20607C == null) {
            float f12 = c3963i.f20633n;
            C10703i c10703i2 = c3963i.f20621b;
            f11 -= f12 / (c10703i2.f42709m - c10703i2.f42708l);
        }
        if (c3963i.f20632m != 0.0f && !"__container".equals(c3963i.f20622c)) {
            f11 /= c3963i.f20632m;
        }
        ArrayList arrayList = this.f20608D;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            ((AbstractC3957c) arrayList.get(size)).mo11396r(f11);
        }
        EnumC10687a enumC10687a2 = AbstractC10693d.f42680a;
    }
}
