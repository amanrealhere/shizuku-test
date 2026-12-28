package p543x7;

import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import androidx.collection.LongSparseArray;
import com.samsung.android.sdk.cover.ScoverState;
import java.util.ArrayList;
import java.util.List;
import p009a8.C0171f;
import p031b8.C1079b;
import p048c8.C1579c;
import p048c8.C1580d;
import p048c8.EnumC1582f;
import p087d8.AbstractC3957c;
import p087d8.C3967m;
import p143f9.C4679l;
import p188h8.AbstractC5363f;
import p498v7.AbstractC10693d;
import p498v7.C10703i;
import p498v7.C10718w;
import p498v7.EnumC10687a;
import p498v7.InterfaceC10721z;
import p576y7.AbstractC12280e;
import p576y7.C12281f;
import p576y7.C12283h;
import p576y7.C12285j;
import p576y7.C12293r;
import p576y7.InterfaceC12276a;

/* JADX INFO: renamed from: x7.h */
/* JADX INFO: loaded from: classes.dex */
public final class C11635h implements InterfaceC11632e, InterfaceC12276a, InterfaceC11638k {

    /* JADX INFO: renamed from: a */
    public final String f45065a;

    /* JADX INFO: renamed from: b */
    public final boolean f45066b;

    /* JADX INFO: renamed from: c */
    public final AbstractC3957c f45067c;

    /* JADX INFO: renamed from: d */
    public final LongSparseArray f45068d = new LongSparseArray();

    /* JADX INFO: renamed from: e */
    public final LongSparseArray f45069e = new LongSparseArray();

    /* JADX INFO: renamed from: f */
    public final Path f45070f;

    /* JADX INFO: renamed from: g */
    public final C3967m f45071g;

    /* JADX INFO: renamed from: h */
    public final RectF f45072h;

    /* JADX INFO: renamed from: i */
    public final ArrayList f45073i;

    /* JADX INFO: renamed from: j */
    public final EnumC1582f f45074j;

    /* JADX INFO: renamed from: k */
    public final C12285j f45075k;

    /* JADX INFO: renamed from: l */
    public final C12281f f45076l;

    /* JADX INFO: renamed from: m */
    public final C12285j f45077m;

    /* JADX INFO: renamed from: n */
    public final C12285j f45078n;

    /* JADX INFO: renamed from: o */
    public C12293r f45079o;

    /* JADX INFO: renamed from: p */
    public C12293r f45080p;

    /* JADX INFO: renamed from: q */
    public final C10718w f45081q;

    /* JADX INFO: renamed from: r */
    public final int f45082r;

    /* JADX INFO: renamed from: s */
    public AbstractC12280e f45083s;

    /* JADX INFO: renamed from: t */
    public float f45084t;

    /* JADX INFO: renamed from: u */
    public final C12283h f45085u;

    public C11635h(C10718w c10718w, C10703i c10703i, AbstractC3957c abstractC3957c, C1580d c1580d) {
        Path path = new Path();
        this.f45070f = path;
        this.f45071g = new C3967m(1, 2);
        this.f45072h = new RectF();
        this.f45073i = new ArrayList();
        this.f45084t = 0.0f;
        this.f45067c = abstractC3957c;
        this.f45065a = c1580d.f6461g;
        this.f45066b = c1580d.f6462h;
        this.f45081q = c10718w;
        this.f45074j = c1580d.f6455a;
        path.setFillType(c1580d.f6456b);
        this.f45082r = (int) (c10703i.m20027b() / 32.0f);
        AbstractC12280e abstractC12280eMo2684u0 = c1580d.f6457c.mo2684u0();
        this.f45075k = (C12285j) abstractC12280eMo2684u0;
        abstractC12280eMo2684u0.m21809a(this);
        abstractC3957c.m11385d(abstractC12280eMo2684u0);
        AbstractC12280e abstractC12280eMo2684u1 = c1580d.f6458d.mo2684u0();
        this.f45076l = (C12281f) abstractC12280eMo2684u1;
        abstractC12280eMo2684u1.m21809a(this);
        abstractC3957c.m11385d(abstractC12280eMo2684u1);
        AbstractC12280e abstractC12280eMo2684u2 = c1580d.f6459e.mo2684u0();
        this.f45077m = (C12285j) abstractC12280eMo2684u2;
        abstractC12280eMo2684u2.m21809a(this);
        abstractC3957c.m11385d(abstractC12280eMo2684u2);
        AbstractC12280e abstractC12280eMo2684u3 = c1580d.f6460f.mo2684u0();
        this.f45078n = (C12285j) abstractC12280eMo2684u3;
        abstractC12280eMo2684u3.m21809a(this);
        abstractC3957c.m11385d(abstractC12280eMo2684u3);
        if (abstractC3957c.mo11389k() != null) {
            AbstractC12280e abstractC12280eMo2684u4 = ((C1079b) abstractC3957c.mo11389k().f21320b).mo2684u0();
            this.f45083s = abstractC12280eMo2684u4;
            abstractC12280eMo2684u4.m21809a(this);
            abstractC3957c.m11385d(this.f45083s);
        }
        if (abstractC3957c.mo11390l() != null) {
            this.f45085u = new C12283h(this, abstractC3957c, abstractC3957c.mo11390l());
        }
    }

    @Override // p576y7.InterfaceC12276a
    /* JADX INFO: renamed from: a */
    public final void mo11382a() {
        this.f45081q.invalidateSelf();
    }

    @Override // p543x7.InterfaceC11630c
    /* JADX INFO: renamed from: b */
    public final void mo11383b(List list, List list2) {
        for (int i11 = 0; i11 < list2.size(); i11++) {
            InterfaceC11630c interfaceC11630c = (InterfaceC11630c) list2.get(i11);
            if (interfaceC11630c instanceof InterfaceC11641n) {
                this.f45073i.add((InterfaceC11641n) interfaceC11630c);
            }
        }
    }

    @Override // p543x7.InterfaceC11632e
    /* JADX INFO: renamed from: c */
    public final void mo11384c(RectF rectF, Matrix matrix, boolean z9) {
        Path path = this.f45070f;
        path.reset();
        int i11 = 0;
        while (true) {
            ArrayList arrayList = this.f45073i;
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

    /* JADX INFO: renamed from: d */
    public final int[] m20934d(int[] iArr) {
        C12293r c12293r = this.f45080p;
        if (c12293r != null) {
            Integer[] numArr = (Integer[]) c12293r.mo21814f();
            int i11 = 0;
            if (iArr.length == numArr.length) {
                while (i11 < iArr.length) {
                    iArr[i11] = numArr[i11].intValue();
                    i11++;
                }
            } else {
                iArr = new int[numArr.length];
                while (i11 < numArr.length) {
                    iArr[i11] = numArr[i11].intValue();
                    i11++;
                }
            }
        }
        return iArr;
    }

    @Override // p543x7.InterfaceC11632e
    /* JADX INFO: renamed from: e */
    public final void mo11386e(Canvas canvas, Matrix matrix, int i11) {
        Shader shader;
        Shader radialGradient;
        if (this.f45066b) {
            return;
        }
        EnumC10687a enumC10687a = AbstractC10693d.f42680a;
        Path path = this.f45070f;
        path.reset();
        int i12 = 0;
        while (true) {
            ArrayList arrayList = this.f45073i;
            if (i12 >= arrayList.size()) {
                break;
            }
            path.addPath(((InterfaceC11641n) arrayList.get(i12)).mo20933g(), matrix);
            i12++;
        }
        path.computeBounds(this.f45072h, false);
        EnumC1582f enumC1582f = this.f45074j;
        EnumC1582f enumC1582f2 = EnumC1582f.LINEAR;
        C12285j c12285j = this.f45075k;
        C12285j c12285j2 = this.f45078n;
        C12285j c12285j3 = this.f45077m;
        if (enumC1582f == enumC1582f2) {
            long jM20935i = m20935i();
            LongSparseArray longSparseArray = this.f45068d;
            shader = (LinearGradient) longSparseArray.get(jM20935i);
            if (shader == null) {
                PointF pointF = (PointF) c12285j3.mo21814f();
                PointF pointF2 = (PointF) c12285j2.mo21814f();
                C1579c c1579c = (C1579c) c12285j.mo21814f();
                radialGradient = new LinearGradient(pointF.x, pointF.y, pointF2.x, pointF2.y, m20934d(c1579c.f6454b), c1579c.f6453a, Shader.TileMode.CLAMP);
                longSparseArray.put(jM20935i, radialGradient);
                shader = radialGradient;
            }
        } else {
            long jM20935i2 = m20935i();
            LongSparseArray longSparseArray2 = this.f45069e;
            shader = (RadialGradient) longSparseArray2.get(jM20935i2);
            if (shader == null) {
                PointF pointF3 = (PointF) c12285j3.mo21814f();
                PointF pointF4 = (PointF) c12285j2.mo21814f();
                C1579c c1579c2 = (C1579c) c12285j.mo21814f();
                int[] iArrM20934d = m20934d(c1579c2.f6454b);
                float[] fArr = c1579c2.f6453a;
                float f11 = pointF3.x;
                float f12 = pointF3.y;
                float fHypot = (float) Math.hypot(pointF4.x - f11, pointF4.y - f12);
                if (fHypot <= 0.0f) {
                    fHypot = 0.001f;
                }
                radialGradient = new RadialGradient(f11, f12, fHypot, iArrM20934d, fArr, Shader.TileMode.CLAMP);
                longSparseArray2.put(jM20935i2, radialGradient);
                shader = radialGradient;
            }
        }
        shader.setLocalMatrix(matrix);
        C3967m c3967m = this.f45071g;
        c3967m.setShader(shader);
        C12293r c12293r = this.f45079o;
        if (c12293r != null) {
            c3967m.setColorFilter((ColorFilter) c12293r.mo21814f());
        }
        AbstractC12280e abstractC12280e = this.f45083s;
        if (abstractC12280e != null) {
            float fFloatValue = ((Float) abstractC12280e.mo21814f()).floatValue();
            if (fFloatValue == 0.0f) {
                c3967m.setMaskFilter(null);
            } else if (fFloatValue != this.f45084t) {
                c3967m.setMaskFilter(new BlurMaskFilter(fFloatValue, BlurMaskFilter.Blur.NORMAL));
            }
            this.f45084t = fFloatValue;
        }
        C12283h c12283h = this.f45085u;
        if (c12283h != null) {
            c12283h.m21821b(c3967m);
        }
        int iIntValue = (int) ((((i11 / 255.0f) * ((Integer) this.f45076l.mo21814f()).intValue()) / 100.0f) * 255.0f);
        PointF pointF5 = AbstractC5363f.f24835a;
        c3967m.setAlpha(Math.max(0, Math.min(ScoverState.TYPE_NFC_SMART_COVER, iIntValue)));
        canvas.drawPath(path, c3967m);
        EnumC10687a enumC10687a2 = AbstractC10693d.f42680a;
    }

    @Override // p009a8.InterfaceC0172g
    /* JADX INFO: renamed from: f */
    public final void mo405f(C0171f c0171f, int i11, ArrayList arrayList, C0171f c0171f2) {
        AbstractC5363f.m12853f(c0171f, i11, arrayList, c0171f2, this);
    }

    @Override // p543x7.InterfaceC11630c
    public final String getName() {
        return this.f45065a;
    }

    @Override // p009a8.InterfaceC0172g
    /* JADX INFO: renamed from: h */
    public final void mo406h(C4679l c4679l, Object obj) {
        PointF pointF = InterfaceC10721z.f42806a;
        if (obj == 4) {
            this.f45076l.m21819k(c4679l);
            return;
        }
        ColorFilter colorFilter = InterfaceC10721z.f42800F;
        AbstractC3957c abstractC3957c = this.f45067c;
        if (obj == colorFilter) {
            C12293r c12293r = this.f45079o;
            if (c12293r != null) {
                abstractC3957c.m11393o(c12293r);
            }
            C12293r c12293r2 = new C12293r(c4679l, null);
            this.f45079o = c12293r2;
            c12293r2.m21809a(this);
            abstractC3957c.m11385d(this.f45079o);
            return;
        }
        if (obj == InterfaceC10721z.f42801G) {
            C12293r c12293r3 = this.f45080p;
            if (c12293r3 != null) {
                abstractC3957c.m11393o(c12293r3);
            }
            this.f45068d.clear();
            this.f45069e.clear();
            C12293r c12293r4 = new C12293r(c4679l, null);
            this.f45080p = c12293r4;
            c12293r4.m21809a(this);
            abstractC3957c.m11385d(this.f45080p);
            return;
        }
        if (obj == InterfaceC10721z.f42810e) {
            AbstractC12280e abstractC12280e = this.f45083s;
            if (abstractC12280e != null) {
                abstractC12280e.m21819k(c4679l);
                return;
            }
            C12293r c12293r5 = new C12293r(c4679l, null);
            this.f45083s = c12293r5;
            c12293r5.m21809a(this);
            abstractC3957c.m11385d(this.f45083s);
            return;
        }
        C12283h c12283h = this.f45085u;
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

    /* JADX INFO: renamed from: i */
    public final int m20935i() {
        float f11 = this.f45077m.f46544d;
        float f12 = this.f45082r;
        int iRound = Math.round(f11 * f12);
        int iRound2 = Math.round(this.f45078n.f46544d * f12);
        int iRound3 = Math.round(this.f45075k.f46544d * f12);
        int i11 = iRound != 0 ? 527 * iRound : 17;
        if (iRound2 != 0) {
            i11 = i11 * 31 * iRound2;
        }
        return iRound3 != 0 ? i11 * 31 * iRound3 : i11;
    }
}
