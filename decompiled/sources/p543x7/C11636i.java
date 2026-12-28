package p543x7;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import androidx.collection.LongSparseArray;
import p048c8.AbstractC1597u;
import p048c8.C1579c;
import p048c8.C1581e;
import p048c8.EnumC1582f;
import p048c8.EnumC1598v;
import p048c8.EnumC1599w;
import p087d8.AbstractC3957c;
import p143f9.C4679l;
import p498v7.C10718w;
import p498v7.InterfaceC10721z;
import p576y7.AbstractC12280e;
import p576y7.C12285j;
import p576y7.C12293r;

/* JADX INFO: renamed from: x7.i */
/* JADX INFO: loaded from: classes.dex */
public final class C11636i extends AbstractC11629b {

    /* JADX INFO: renamed from: A */
    public final C12285j f45086A;

    /* JADX INFO: renamed from: B */
    public C12293r f45087B;

    /* JADX INFO: renamed from: r */
    public final String f45088r;

    /* JADX INFO: renamed from: s */
    public final boolean f45089s;

    /* JADX INFO: renamed from: t */
    public final LongSparseArray f45090t;

    /* JADX INFO: renamed from: u */
    public final LongSparseArray f45091u;

    /* JADX INFO: renamed from: v */
    public final RectF f45092v;

    /* JADX INFO: renamed from: w */
    public final EnumC1582f f45093w;

    /* JADX INFO: renamed from: x */
    public final int f45094x;

    /* JADX INFO: renamed from: y */
    public final C12285j f45095y;

    /* JADX INFO: renamed from: z */
    public final C12285j f45096z;

    /* JADX WARN: Illegal instructions before constructor call */
    public C11636i(C10718w c10718w, AbstractC3957c abstractC3957c, C1581e c1581e) {
        EnumC1598v enumC1598v = c1581e.f6470h;
        enumC1598v.getClass();
        int i11 = AbstractC1597u.f6517a[enumC1598v.ordinal()];
        Paint.Cap cap = i11 != 1 ? i11 != 2 ? Paint.Cap.SQUARE : Paint.Cap.ROUND : Paint.Cap.BUTT;
        EnumC1599w enumC1599w = c1581e.f6471i;
        enumC1599w.getClass();
        int i12 = AbstractC1597u.f6518b[enumC1599w.ordinal()];
        super(c10718w, abstractC3957c, cap, i12 != 1 ? i12 != 2 ? i12 != 3 ? null : Paint.Join.ROUND : Paint.Join.MITER : Paint.Join.BEVEL, c1581e.f6472j, c1581e.f6466d, c1581e.f6469g, c1581e.f6473k, c1581e.f6474l);
        this.f45090t = new LongSparseArray();
        this.f45091u = new LongSparseArray();
        this.f45092v = new RectF();
        this.f45088r = c1581e.f6463a;
        this.f45093w = c1581e.f6464b;
        this.f45089s = c1581e.f6475m;
        this.f45094x = (int) (c10718w.f42763a.m20027b() / 32.0f);
        AbstractC12280e abstractC12280eMo2684u0 = c1581e.f6465c.mo2684u0();
        this.f45095y = (C12285j) abstractC12280eMo2684u0;
        abstractC12280eMo2684u0.m21809a(this);
        abstractC3957c.m11385d(abstractC12280eMo2684u0);
        AbstractC12280e abstractC12280eMo2684u1 = c1581e.f6467e.mo2684u0();
        this.f45096z = (C12285j) abstractC12280eMo2684u1;
        abstractC12280eMo2684u1.m21809a(this);
        abstractC3957c.m11385d(abstractC12280eMo2684u1);
        AbstractC12280e abstractC12280eMo2684u2 = c1581e.f6468f.mo2684u0();
        this.f45086A = (C12285j) abstractC12280eMo2684u2;
        abstractC12280eMo2684u2.m21809a(this);
        abstractC3957c.m11385d(abstractC12280eMo2684u2);
    }

    /* JADX INFO: renamed from: d */
    public final int[] m20936d(int[] iArr) {
        C12293r c12293r = this.f45087B;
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

    @Override // p543x7.AbstractC11629b, p543x7.InterfaceC11632e
    /* JADX INFO: renamed from: e */
    public final void mo11386e(Canvas canvas, Matrix matrix, int i11) {
        Shader shader;
        Shader radialGradient;
        if (this.f45089s) {
            return;
        }
        mo11384c(this.f45092v, matrix, false);
        EnumC1582f enumC1582f = this.f45093w;
        EnumC1582f enumC1582f2 = EnumC1582f.LINEAR;
        C12285j c12285j = this.f45095y;
        C12285j c12285j2 = this.f45086A;
        C12285j c12285j3 = this.f45096z;
        if (enumC1582f == enumC1582f2) {
            long jM20937i = m20937i();
            LongSparseArray longSparseArray = this.f45090t;
            shader = (LinearGradient) longSparseArray.get(jM20937i);
            if (shader == null) {
                PointF pointF = (PointF) c12285j3.mo21814f();
                PointF pointF2 = (PointF) c12285j2.mo21814f();
                C1579c c1579c = (C1579c) c12285j.mo21814f();
                radialGradient = new LinearGradient(pointF.x, pointF.y, pointF2.x, pointF2.y, m20936d(c1579c.f6454b), c1579c.f6453a, Shader.TileMode.CLAMP);
                longSparseArray.put(jM20937i, radialGradient);
                shader = radialGradient;
            }
        } else {
            long jM20937i2 = m20937i();
            LongSparseArray longSparseArray2 = this.f45091u;
            shader = (RadialGradient) longSparseArray2.get(jM20937i2);
            if (shader == null) {
                PointF pointF3 = (PointF) c12285j3.mo21814f();
                PointF pointF4 = (PointF) c12285j2.mo21814f();
                C1579c c1579c2 = (C1579c) c12285j.mo21814f();
                int[] iArrM20936d = m20936d(c1579c2.f6454b);
                float[] fArr = c1579c2.f6453a;
                float f11 = pointF3.x;
                float f12 = pointF3.y;
                radialGradient = new RadialGradient(f11, f12, (float) Math.hypot(pointF4.x - f11, pointF4.y - f12), iArrM20936d, fArr, Shader.TileMode.CLAMP);
                longSparseArray2.put(jM20937i2, radialGradient);
                shader = radialGradient;
            }
        }
        shader.setLocalMatrix(matrix);
        this.f45024i.setShader(shader);
        super.mo11386e(canvas, matrix, i11);
    }

    @Override // p543x7.InterfaceC11630c
    public final String getName() {
        return this.f45088r;
    }

    @Override // p543x7.AbstractC11629b, p009a8.InterfaceC0172g
    /* JADX INFO: renamed from: h */
    public final void mo406h(C4679l c4679l, Object obj) {
        super.mo406h(c4679l, obj);
        if (obj == InterfaceC10721z.f42801G) {
            C12293r c12293r = this.f45087B;
            AbstractC3957c abstractC3957c = this.f45021f;
            if (c12293r != null) {
                abstractC3957c.m11393o(c12293r);
            }
            C12293r c12293r2 = new C12293r(c4679l, null);
            this.f45087B = c12293r2;
            c12293r2.m21809a(this);
            abstractC3957c.m11385d(this.f45087B);
        }
    }

    /* JADX INFO: renamed from: i */
    public final int m20937i() {
        float f11 = this.f45096z.f46544d;
        float f12 = this.f45094x;
        int iRound = Math.round(f11 * f12);
        int iRound2 = Math.round(this.f45086A.f46544d * f12);
        int iRound3 = Math.round(this.f45095y.f46544d * f12);
        int i11 = iRound != 0 ? 527 * iRound : 17;
        if (iRound2 != 0) {
            i11 = i11 * 31 * iRound2;
        }
        return iRound3 != 0 ? i11 * 31 * iRound3 : i11;
    }
}
