package p543x7;

import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.DashPathEffect;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;
import android.graphics.RectF;
import com.samsung.android.sdk.cover.ScoverState;
import java.util.ArrayList;
import java.util.List;
import p009a8.C0171f;
import p031b8.C1078a;
import p031b8.C1079b;
import p048c8.EnumC1601y;
import p087d8.AbstractC3957c;
import p087d8.C3967m;
import p143f9.C4679l;
import p188h8.AbstractC5363f;
import p188h8.AbstractC5364g;
import p498v7.AbstractC10693d;
import p498v7.C10718w;
import p498v7.EnumC10687a;
import p498v7.InterfaceC10721z;
import p576y7.AbstractC12280e;
import p576y7.C12281f;
import p576y7.C12283h;
import p576y7.C12284i;
import p576y7.C12293r;
import p576y7.InterfaceC12276a;

/* JADX INFO: renamed from: x7.b */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC11629b implements InterfaceC12276a, InterfaceC11638k, InterfaceC11632e {

    /* JADX INFO: renamed from: e */
    public final C10718w f45020e;

    /* JADX INFO: renamed from: f */
    public final AbstractC3957c f45021f;

    /* JADX INFO: renamed from: h */
    public final float[] f45023h;

    /* JADX INFO: renamed from: i */
    public final C3967m f45024i;

    /* JADX INFO: renamed from: j */
    public final C12284i f45025j;

    /* JADX INFO: renamed from: k */
    public final C12281f f45026k;

    /* JADX INFO: renamed from: l */
    public final ArrayList f45027l;

    /* JADX INFO: renamed from: m */
    public final C12284i f45028m;

    /* JADX INFO: renamed from: n */
    public C12293r f45029n;

    /* JADX INFO: renamed from: o */
    public AbstractC12280e f45030o;

    /* JADX INFO: renamed from: p */
    public float f45031p;

    /* JADX INFO: renamed from: q */
    public final C12283h f45032q;

    /* JADX INFO: renamed from: a */
    public final PathMeasure f45016a = new PathMeasure();

    /* JADX INFO: renamed from: b */
    public final Path f45017b = new Path();

    /* JADX INFO: renamed from: c */
    public final Path f45018c = new Path();

    /* JADX INFO: renamed from: d */
    public final RectF f45019d = new RectF();

    /* JADX INFO: renamed from: g */
    public final ArrayList f45022g = new ArrayList();

    public AbstractC11629b(C10718w c10718w, AbstractC3957c abstractC3957c, Paint.Cap cap, Paint.Join join, float f11, C1078a c1078a, C1079b c1079b, ArrayList arrayList, C1079b c1079b2) {
        C3967m c3967m = new C3967m(1, 2);
        this.f45024i = c3967m;
        this.f45031p = 0.0f;
        this.f45020e = c10718w;
        this.f45021f = abstractC3957c;
        c3967m.setStyle(Paint.Style.STROKE);
        c3967m.setStrokeCap(cap);
        c3967m.setStrokeJoin(join);
        c3967m.setStrokeMiter(f11);
        this.f45026k = (C12281f) c1078a.mo2684u0();
        this.f45025j = (C12284i) c1079b.mo2684u0();
        if (c1079b2 == null) {
            this.f45028m = null;
        } else {
            this.f45028m = (C12284i) c1079b2.mo2684u0();
        }
        this.f45027l = new ArrayList(arrayList.size());
        this.f45023h = new float[arrayList.size()];
        for (int i11 = 0; i11 < arrayList.size(); i11++) {
            this.f45027l.add(((C1079b) arrayList.get(i11)).mo2684u0());
        }
        abstractC3957c.m11385d(this.f45026k);
        abstractC3957c.m11385d(this.f45025j);
        for (int i12 = 0; i12 < this.f45027l.size(); i12++) {
            abstractC3957c.m11385d((AbstractC12280e) this.f45027l.get(i12));
        }
        C12284i c12284i = this.f45028m;
        if (c12284i != null) {
            abstractC3957c.m11385d(c12284i);
        }
        this.f45026k.m21809a(this);
        this.f45025j.m21809a(this);
        for (int i13 = 0; i13 < arrayList.size(); i13++) {
            ((AbstractC12280e) this.f45027l.get(i13)).m21809a(this);
        }
        C12284i c12284i2 = this.f45028m;
        if (c12284i2 != null) {
            c12284i2.m21809a(this);
        }
        if (abstractC3957c.mo11389k() != null) {
            AbstractC12280e abstractC12280eMo2684u0 = ((C1079b) abstractC3957c.mo11389k().f21320b).mo2684u0();
            this.f45030o = abstractC12280eMo2684u0;
            abstractC12280eMo2684u0.m21809a(this);
            abstractC3957c.m11385d(this.f45030o);
        }
        if (abstractC3957c.mo11390l() != null) {
            this.f45032q = new C12283h(this, abstractC3957c, abstractC3957c.mo11390l());
        }
    }

    @Override // p576y7.InterfaceC12276a
    /* JADX INFO: renamed from: a */
    public final void mo11382a() {
        this.f45020e.invalidateSelf();
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0053  */
    /* JADX WARN: Code duplicated, block: B:24:0x0057 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:25:0x0059  */
    /* JADX WARN: Code duplicated, block: B:38:0x0065 A[SYNTHETIC] */
    @Override // p543x7.InterfaceC11630c
    /* JADX INFO: renamed from: b */
    public final void mo11383b(List list, List list2) {
        ArrayList arrayList;
        ArrayList arrayList2 = (ArrayList) list;
        C11628a c11628a = null;
        C11649v c11649v = null;
        for (int size = arrayList2.size() - 1; size >= 0; size--) {
            InterfaceC11630c interfaceC11630c = (InterfaceC11630c) arrayList2.get(size);
            if (interfaceC11630c instanceof C11649v) {
                C11649v c11649v2 = (C11649v) interfaceC11630c;
                if (c11649v2.f45160c == EnumC1601y.INDIVIDUALLY) {
                    c11649v = c11649v2;
                }
            }
        }
        if (c11649v != null) {
            c11649v.m20941d(this);
        }
        int size2 = list2.size();
        while (true) {
            size2--;
            arrayList = this.f45022g;
            if (size2 < 0) {
                break;
            }
            InterfaceC11630c interfaceC11630c2 = (InterfaceC11630c) list2.get(size2);
            if (interfaceC11630c2 instanceof C11649v) {
                C11649v c11649v3 = (C11649v) interfaceC11630c2;
                if (c11649v3.f45160c == EnumC1601y.INDIVIDUALLY) {
                    if (c11628a != null) {
                        arrayList.add(c11628a);
                    }
                    C11628a c11628a2 = new C11628a(c11649v3);
                    c11649v3.m20941d(this);
                    c11628a = c11628a2;
                } else if (!(interfaceC11630c2 instanceof InterfaceC11641n)) {
                    if (c11628a == null) {
                        c11628a = new C11628a(c11649v);
                    }
                    c11628a.f45014a.add((InterfaceC11641n) interfaceC11630c2);
                }
            } else if (!(interfaceC11630c2 instanceof InterfaceC11641n)) {
                if (c11628a == null) {
                    c11628a = new C11628a(c11649v);
                }
                c11628a.f45014a.add((InterfaceC11641n) interfaceC11630c2);
            }
        }
        if (c11628a != null) {
            arrayList.add(c11628a);
        }
    }

    @Override // p543x7.InterfaceC11632e
    /* JADX INFO: renamed from: c */
    public final void mo11384c(RectF rectF, Matrix matrix, boolean z9) {
        EnumC10687a enumC10687a = AbstractC10693d.f42680a;
        Path path = this.f45017b;
        path.reset();
        int i11 = 0;
        while (true) {
            ArrayList arrayList = this.f45022g;
            if (i11 >= arrayList.size()) {
                RectF rectF2 = this.f45019d;
                path.computeBounds(rectF2, false);
                float fM21823l = this.f45025j.m21823l() / 2.0f;
                rectF2.set(rectF2.left - fM21823l, rectF2.top - fM21823l, rectF2.right + fM21823l, rectF2.bottom + fM21823l);
                rectF.set(rectF2);
                rectF.set(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f);
                EnumC10687a enumC10687a2 = AbstractC10693d.f42680a;
                return;
            }
            C11628a c11628a = (C11628a) arrayList.get(i11);
            for (int i12 = 0; i12 < c11628a.f45014a.size(); i12++) {
                path.addPath(((InterfaceC11641n) c11628a.f45014a.get(i12)).mo20933g(), matrix);
            }
            i11++;
        }
    }

    /* JADX WARN: Code duplicated, block: B:79:0x0210  */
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
    public void mo11386e(Canvas canvas, Matrix matrix, int i11) {
        int i12;
        float f11;
        BlurMaskFilter blurMaskFilter;
        float[] fArr;
        AbstractC11629b abstractC11629b = this;
        EnumC10687a enumC10687a = AbstractC10693d.f42680a;
        float[] fArr2 = (float[]) AbstractC5364g.f24839d.get();
        boolean z9 = false;
        fArr2[0] = 0.0f;
        int i13 = 1;
        fArr2[1] = 0.0f;
        fArr2[2] = 37394.73f;
        fArr2[3] = 39575.234f;
        matrix.mapPoints(fArr2);
        if (fArr2[0] == fArr2[2] || fArr2[1] == fArr2[3]) {
            return;
        }
        C12281f c12281f = abstractC11629b.f45026k;
        float fM21820l = (i11 / 255.0f) * c12281f.m21820l(c12281f.m21810b(), c12281f.m21812d());
        float f12 = 100.0f;
        PointF pointF = AbstractC5363f.f24835a;
        int iMax = Math.max(0, Math.min(ScoverState.TYPE_NFC_SMART_COVER, (int) ((fM21820l / 100.0f) * 255.0f)));
        C3967m c3967m = abstractC11629b.f45024i;
        c3967m.setAlpha(iMax);
        c3967m.setStrokeWidth(AbstractC5364g.m12857d(matrix) * abstractC11629b.f45025j.m21823l());
        if (c3967m.getStrokeWidth() <= 0.0f) {
            return;
        }
        ArrayList arrayList = abstractC11629b.f45027l;
        if (!arrayList.isEmpty()) {
            float fM12857d = AbstractC5364g.m12857d(matrix);
            int i14 = 0;
            while (true) {
                int size = arrayList.size();
                fArr = abstractC11629b.f45023h;
                if (i14 >= size) {
                    break;
                }
                float fFloatValue = ((Float) ((AbstractC12280e) arrayList.get(i14)).mo21814f()).floatValue();
                fArr[i14] = fFloatValue;
                if (i14 % 2 == 0) {
                    if (fFloatValue < 1.0f) {
                        fArr[i14] = 1.0f;
                    }
                } else if (fFloatValue < 0.1f) {
                    fArr[i14] = 0.1f;
                }
                fArr[i14] = fArr[i14] * fM12857d;
                i14++;
            }
            C12284i c12284i = abstractC11629b.f45028m;
            c3967m.setPathEffect(new DashPathEffect(fArr, c12284i == null ? 0.0f : ((Float) c12284i.mo21814f()).floatValue() * fM12857d));
            EnumC10687a enumC10687a2 = AbstractC10693d.f42680a;
        }
        C12293r c12293r = abstractC11629b.f45029n;
        if (c12293r != null) {
            c3967m.setColorFilter((ColorFilter) c12293r.mo21814f());
        }
        AbstractC12280e abstractC12280e = abstractC11629b.f45030o;
        if (abstractC12280e != null) {
            float fFloatValue2 = ((Float) abstractC12280e.mo21814f()).floatValue();
            if (fFloatValue2 == 0.0f) {
                c3967m.setMaskFilter(null);
            } else if (fFloatValue2 != abstractC11629b.f45031p) {
                AbstractC3957c abstractC3957c = abstractC11629b.f45021f;
                if (abstractC3957c.f20578A == fFloatValue2) {
                    blurMaskFilter = abstractC3957c.f20579B;
                } else {
                    BlurMaskFilter blurMaskFilter2 = new BlurMaskFilter(fFloatValue2 / 2.0f, BlurMaskFilter.Blur.NORMAL);
                    abstractC3957c.f20579B = blurMaskFilter2;
                    abstractC3957c.f20578A = fFloatValue2;
                    blurMaskFilter = blurMaskFilter2;
                }
                c3967m.setMaskFilter(blurMaskFilter);
            }
            abstractC11629b.f45031p = fFloatValue2;
        }
        C12283h c12283h = abstractC11629b.f45032q;
        if (c12283h != null) {
            c12283h.m21821b(c3967m);
        }
        int i15 = 0;
        while (true) {
            ArrayList arrayList2 = abstractC11629b.f45022g;
            if (i15 >= arrayList2.size()) {
                EnumC10687a enumC10687a3 = AbstractC10693d.f42680a;
                return;
            }
            C11628a c11628a = (C11628a) arrayList2.get(i15);
            C11649v c11649v = c11628a.f45015b;
            ArrayList arrayList3 = c11628a.f45014a;
            Path path = abstractC11629b.f45017b;
            if (c11649v != null) {
                EnumC10687a enumC10687a4 = AbstractC10693d.f42680a;
                path.reset();
                for (int size2 = arrayList3.size() - i13; size2 >= 0; size2--) {
                    path.addPath(((InterfaceC11641n) arrayList3.get(size2)).mo20933g(), matrix);
                }
                float fFloatValue3 = ((Float) c11649v.f45161d.mo21814f()).floatValue() / f12;
                float fFloatValue4 = ((Float) c11649v.f45162e.mo21814f()).floatValue() / f12;
                float fFloatValue5 = ((Float) c11649v.f45163f.mo21814f()).floatValue() / 360.0f;
                if (fFloatValue3 >= 0.01f || fFloatValue4 <= 0.99f) {
                    PathMeasure pathMeasure = abstractC11629b.f45016a;
                    pathMeasure.setPath(path, z9);
                    float length = pathMeasure.getLength();
                    while (pathMeasure.nextContour()) {
                        length = pathMeasure.getLength() + length;
                    }
                    float f13 = fFloatValue5 * length;
                    float f14 = (fFloatValue3 * length) + f13;
                    float fMin = Math.min((fFloatValue4 * length) + f13, (f14 + length) - 1.0f);
                    int size3 = arrayList3.size() - i13;
                    float f15 = 0.0f;
                    while (size3 >= 0) {
                        int i16 = i13;
                        Path pathMo20933g = ((InterfaceC11641n) arrayList3.get(size3)).mo20933g();
                        Path path2 = abstractC11629b.f45018c;
                        path2.set(pathMo20933g);
                        path2.transform(matrix);
                        pathMeasure.setPath(path2, z9);
                        float length2 = pathMeasure.getLength();
                        if (fMin > length) {
                            float f16 = fMin - length;
                            if (f16 >= f15 + length2 || f15 >= f16) {
                                f11 = f15 + length2;
                                if (f11 < f14 && f15 <= fMin) {
                                    if (f11 > fMin || f14 >= f15) {
                                        AbstractC5364g.m12854a(f14 < f15 ? 0.0f : (f14 - f15) / length2, fMin > f11 ? 1.0f : (fMin - f15) / length2, 0.0f, path2);
                                        canvas.drawPath(path2, c3967m);
                                    } else {
                                        canvas.drawPath(path2, c3967m);
                                    }
                                }
                            } else {
                                AbstractC5364g.m12854a(f14 > length ? (f14 - length) / length2 : 0.0f, Math.min(f16 / length2, 1.0f), 0.0f, path2);
                                canvas.drawPath(path2, c3967m);
                            }
                        } else {
                            f11 = f15 + length2;
                            if (f11 < f14) {
                            }
                        }
                        f15 += length2;
                        size3--;
                        abstractC11629b = this;
                        i13 = i16;
                        z9 = false;
                    }
                    i12 = i13;
                    EnumC10687a enumC10687a5 = AbstractC10693d.f42680a;
                } else {
                    canvas.drawPath(path, c3967m);
                    EnumC10687a enumC10687a6 = AbstractC10693d.f42680a;
                    i12 = i13;
                }
            } else {
                i12 = i13;
                EnumC10687a enumC10687a7 = AbstractC10693d.f42680a;
                path.reset();
                for (int size4 = arrayList3.size() - 1; size4 >= 0; size4--) {
                    path.addPath(((InterfaceC11641n) arrayList3.get(size4)).mo20933g(), matrix);
                }
                EnumC10687a enumC10687a8 = AbstractC10693d.f42680a;
                canvas.drawPath(path, c3967m);
            }
            i15++;
            abstractC11629b = this;
            i13 = i12;
            z9 = false;
            f12 = 100.0f;
        }
    }

    @Override // p009a8.InterfaceC0172g
    /* JADX INFO: renamed from: f */
    public final void mo405f(C0171f c0171f, int i11, ArrayList arrayList, C0171f c0171f2) {
        AbstractC5363f.m12853f(c0171f, i11, arrayList, c0171f2, this);
    }

    @Override // p009a8.InterfaceC0172g
    /* JADX INFO: renamed from: h */
    public void mo406h(C4679l c4679l, Object obj) {
        PointF pointF = InterfaceC10721z.f42806a;
        if (obj == 4) {
            this.f45026k.m21819k(c4679l);
            return;
        }
        if (obj == InterfaceC10721z.f42819n) {
            this.f45025j.m21819k(c4679l);
            return;
        }
        ColorFilter colorFilter = InterfaceC10721z.f42800F;
        AbstractC3957c abstractC3957c = this.f45021f;
        if (obj == colorFilter) {
            C12293r c12293r = this.f45029n;
            if (c12293r != null) {
                abstractC3957c.m11393o(c12293r);
            }
            C12293r c12293r2 = new C12293r(c4679l, null);
            this.f45029n = c12293r2;
            c12293r2.m21809a(this);
            abstractC3957c.m11385d(this.f45029n);
            return;
        }
        if (obj == InterfaceC10721z.f42810e) {
            AbstractC12280e abstractC12280e = this.f45030o;
            if (abstractC12280e != null) {
                abstractC12280e.m21819k(c4679l);
                return;
            }
            C12293r c12293r3 = new C12293r(c4679l, null);
            this.f45030o = c12293r3;
            c12293r3.m21809a(this);
            abstractC3957c.m11385d(this.f45030o);
            return;
        }
        C12283h c12283h = this.f45032q;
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
