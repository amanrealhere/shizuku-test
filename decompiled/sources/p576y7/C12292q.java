package p576y7;

import android.graphics.Matrix;
import android.graphics.PointF;
import java.util.Collections;
import p031b8.C1078a;
import p031b8.C1079b;
import p031b8.C1080c;
import p031b8.C1082e;
import p031b8.InterfaceC1083f;
import p087d8.AbstractC3957c;
import p143f9.C4679l;
import p214i8.C5662a;
import p214i8.C5663b;
import p498v7.InterfaceC10721z;

/* JADX INFO: renamed from: y7.q */
/* JADX INFO: loaded from: classes.dex */
public final class C12292q {

    /* JADX INFO: renamed from: a */
    public final Matrix f46581a = new Matrix();

    /* JADX INFO: renamed from: b */
    public final Matrix f46582b;

    /* JADX INFO: renamed from: c */
    public final Matrix f46583c;

    /* JADX INFO: renamed from: d */
    public final Matrix f46584d;

    /* JADX INFO: renamed from: e */
    public final float[] f46585e;

    /* JADX INFO: renamed from: f */
    public AbstractC12280e f46586f;

    /* JADX INFO: renamed from: g */
    public AbstractC12280e f46587g;

    /* JADX INFO: renamed from: h */
    public AbstractC12280e f46588h;

    /* JADX INFO: renamed from: i */
    public AbstractC12280e f46589i;

    /* JADX INFO: renamed from: j */
    public AbstractC12280e f46590j;

    /* JADX INFO: renamed from: k */
    public C12284i f46591k;

    /* JADX INFO: renamed from: l */
    public C12284i f46592l;

    /* JADX INFO: renamed from: m */
    public AbstractC12280e f46593m;

    /* JADX INFO: renamed from: n */
    public AbstractC12280e f46594n;

    /* JADX INFO: renamed from: o */
    public final boolean f46595o;

    public C12292q(C1082e c1082e) {
        C1080c c1080c = c1082e.f4840a;
        this.f46586f = c1080c == null ? null : c1080c.mo2684u0();
        InterfaceC1083f interfaceC1083f = c1082e.f4841b;
        this.f46587g = interfaceC1083f == null ? null : interfaceC1083f.mo2684u0();
        C1078a c1078a = c1082e.f4842c;
        this.f46588h = c1078a == null ? null : c1078a.mo2684u0();
        C1079b c1079b = c1082e.f4843d;
        this.f46589i = c1079b == null ? null : c1079b.mo2684u0();
        C1079b c1079b2 = c1082e.f4845f;
        C12284i c12284i = c1079b2 == null ? null : (C12284i) c1079b2.mo2684u0();
        this.f46591k = c12284i;
        this.f46595o = c1082e.f4849j;
        if (c12284i != null) {
            this.f46582b = new Matrix();
            this.f46583c = new Matrix();
            this.f46584d = new Matrix();
            this.f46585e = new float[9];
        } else {
            this.f46582b = null;
            this.f46583c = null;
            this.f46584d = null;
            this.f46585e = null;
        }
        C1079b c1079b3 = c1082e.f4846g;
        this.f46592l = c1079b3 == null ? null : (C12284i) c1079b3.mo2684u0();
        C1078a c1078a2 = c1082e.f4844e;
        if (c1078a2 != null) {
            this.f46590j = c1078a2.mo2684u0();
        }
        C1079b c1079b4 = c1082e.f4847h;
        if (c1079b4 != null) {
            this.f46593m = c1079b4.mo2684u0();
        } else {
            this.f46593m = null;
        }
        C1079b c1079b5 = c1082e.f4848i;
        if (c1079b5 != null) {
            this.f46594n = c1079b5.mo2684u0();
        } else {
            this.f46594n = null;
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m21828a(AbstractC3957c abstractC3957c) {
        abstractC3957c.m11385d(this.f46590j);
        abstractC3957c.m11385d(this.f46593m);
        abstractC3957c.m11385d(this.f46594n);
        abstractC3957c.m11385d(this.f46586f);
        abstractC3957c.m11385d(this.f46587g);
        abstractC3957c.m11385d(this.f46588h);
        abstractC3957c.m11385d(this.f46589i);
        abstractC3957c.m11385d(this.f46591k);
        abstractC3957c.m11385d(this.f46592l);
    }

    /* JADX INFO: renamed from: b */
    public final void m21829b(InterfaceC12276a interfaceC12276a) {
        AbstractC12280e abstractC12280e = this.f46590j;
        if (abstractC12280e != null) {
            abstractC12280e.m21809a(interfaceC12276a);
        }
        AbstractC12280e abstractC12280e2 = this.f46593m;
        if (abstractC12280e2 != null) {
            abstractC12280e2.m21809a(interfaceC12276a);
        }
        AbstractC12280e abstractC12280e3 = this.f46594n;
        if (abstractC12280e3 != null) {
            abstractC12280e3.m21809a(interfaceC12276a);
        }
        AbstractC12280e abstractC12280e4 = this.f46586f;
        if (abstractC12280e4 != null) {
            abstractC12280e4.m21809a(interfaceC12276a);
        }
        AbstractC12280e abstractC12280e5 = this.f46587g;
        if (abstractC12280e5 != null) {
            abstractC12280e5.m21809a(interfaceC12276a);
        }
        AbstractC12280e abstractC12280e6 = this.f46588h;
        if (abstractC12280e6 != null) {
            abstractC12280e6.m21809a(interfaceC12276a);
        }
        AbstractC12280e abstractC12280e7 = this.f46589i;
        if (abstractC12280e7 != null) {
            abstractC12280e7.m21809a(interfaceC12276a);
        }
        C12284i c12284i = this.f46591k;
        if (c12284i != null) {
            c12284i.m21809a(interfaceC12276a);
        }
        C12284i c12284i2 = this.f46592l;
        if (c12284i2 != null) {
            c12284i2.m21809a(interfaceC12276a);
        }
    }

    /* JADX INFO: renamed from: c */
    public final boolean m21830c(C4679l c4679l, Object obj) {
        Float fValueOf = Float.valueOf(100.0f);
        Float fValueOf2 = Float.valueOf(0.0f);
        if (obj == InterfaceC10721z.f42806a) {
            AbstractC12280e abstractC12280e = this.f46586f;
            if (abstractC12280e == null) {
                this.f46586f = new C12293r(c4679l, new PointF());
                return true;
            }
            abstractC12280e.m21819k(c4679l);
            return true;
        }
        if (obj == InterfaceC10721z.f42807b) {
            AbstractC12280e abstractC12280e2 = this.f46587g;
            if (abstractC12280e2 == null) {
                this.f46587g = new C12293r(c4679l, new PointF());
                return true;
            }
            abstractC12280e2.m21819k(c4679l);
            return true;
        }
        if (obj == InterfaceC10721z.f42808c) {
            AbstractC12280e abstractC12280e3 = this.f46587g;
            if (abstractC12280e3 instanceof C12290o) {
                ((C12290o) abstractC12280e3).f46576m = c4679l;
                return true;
            }
        }
        if (obj == InterfaceC10721z.f42809d) {
            AbstractC12280e abstractC12280e4 = this.f46587g;
            if (abstractC12280e4 instanceof C12290o) {
                ((C12290o) abstractC12280e4).f46577n = c4679l;
                return true;
            }
        }
        if (obj == InterfaceC10721z.f42815j) {
            AbstractC12280e abstractC12280e5 = this.f46588h;
            if (abstractC12280e5 == null) {
                this.f46588h = new C12293r(c4679l, new C5663b());
                return true;
            }
            abstractC12280e5.m21819k(c4679l);
            return true;
        }
        if (obj == InterfaceC10721z.f42816k) {
            AbstractC12280e abstractC12280e6 = this.f46589i;
            if (abstractC12280e6 == null) {
                this.f46589i = new C12293r(c4679l, fValueOf2);
                return true;
            }
            abstractC12280e6.m21819k(c4679l);
            return true;
        }
        if (obj == 3) {
            AbstractC12280e abstractC12280e7 = this.f46590j;
            if (abstractC12280e7 == null) {
                this.f46590j = new C12293r(c4679l, 100);
                return true;
            }
            abstractC12280e7.m21819k(c4679l);
            return true;
        }
        if (obj == InterfaceC10721z.f42829x) {
            AbstractC12280e abstractC12280e8 = this.f46593m;
            if (abstractC12280e8 == null) {
                this.f46593m = new C12293r(c4679l, fValueOf);
                return true;
            }
            abstractC12280e8.m21819k(c4679l);
            return true;
        }
        if (obj == InterfaceC10721z.f42830y) {
            AbstractC12280e abstractC12280e9 = this.f46594n;
            if (abstractC12280e9 == null) {
                this.f46594n = new C12293r(c4679l, fValueOf);
                return true;
            }
            abstractC12280e9.m21819k(c4679l);
            return true;
        }
        if (obj == InterfaceC10721z.f42817l) {
            if (this.f46591k == null) {
                this.f46591k = new C12284i(Collections.singletonList(new C5662a(fValueOf2)));
            }
            this.f46591k.m21819k(c4679l);
            return true;
        }
        if (obj != InterfaceC10721z.f42818m) {
            return false;
        }
        if (this.f46592l == null) {
            this.f46592l = new C12284i(Collections.singletonList(new C5662a(fValueOf2)));
        }
        this.f46592l.m21819k(c4679l);
        return true;
    }

    /* JADX INFO: renamed from: d */
    public final void m21831d() {
        for (int i11 = 0; i11 < 9; i11++) {
            this.f46585e[i11] = 0.0f;
        }
    }

    /* JADX INFO: renamed from: e */
    public final Matrix m21832e() {
        PointF pointF;
        C5663b c5663b;
        PointF pointF2;
        Matrix matrix = this.f46581a;
        matrix.reset();
        AbstractC12280e abstractC12280e = this.f46587g;
        if (abstractC12280e != null && (pointF2 = (PointF) abstractC12280e.mo21814f()) != null) {
            float f11 = pointF2.x;
            if (f11 != 0.0f || pointF2.y != 0.0f) {
                matrix.preTranslate(f11, pointF2.y);
            }
        }
        if (!this.f46595o) {
            AbstractC12280e abstractC12280e2 = this.f46589i;
            if (abstractC12280e2 != null) {
                float fFloatValue = abstractC12280e2 instanceof C12293r ? ((Float) abstractC12280e2.mo21814f()).floatValue() : ((C12284i) abstractC12280e2).m21823l();
                if (fFloatValue != 0.0f) {
                    matrix.preRotate(fFloatValue);
                }
            }
        } else if (abstractC12280e != null) {
            float f12 = abstractC12280e.f46544d;
            PointF pointF3 = (PointF) abstractC12280e.mo21814f();
            float f13 = pointF3.x;
            float f14 = pointF3.y;
            abstractC12280e.mo21818j(1.0E-4f + f12);
            PointF pointF4 = (PointF) abstractC12280e.mo21814f();
            abstractC12280e.mo21818j(f12);
            matrix.preRotate((float) Math.toDegrees(Math.atan2(pointF4.y - f14, pointF4.x - f13)));
        }
        C12284i c12284i = this.f46591k;
        if (c12284i != null) {
            C12284i c12284i2 = this.f46592l;
            float fCos = c12284i2 == null ? 0.0f : (float) Math.cos(Math.toRadians((-c12284i2.m21823l()) + 90.0f));
            C12284i c12284i3 = this.f46592l;
            float fSin = c12284i3 == null ? 1.0f : (float) Math.sin(Math.toRadians((-c12284i3.m21823l()) + 90.0f));
            float fTan = (float) Math.tan(Math.toRadians(c12284i.m21823l()));
            m21831d();
            float[] fArr = this.f46585e;
            fArr[0] = fCos;
            fArr[1] = fSin;
            float f15 = -fSin;
            fArr[3] = f15;
            fArr[4] = fCos;
            fArr[8] = 1.0f;
            Matrix matrix2 = this.f46582b;
            matrix2.setValues(fArr);
            m21831d();
            fArr[0] = 1.0f;
            fArr[3] = fTan;
            fArr[4] = 1.0f;
            fArr[8] = 1.0f;
            Matrix matrix3 = this.f46583c;
            matrix3.setValues(fArr);
            m21831d();
            fArr[0] = fCos;
            fArr[1] = f15;
            fArr[3] = fSin;
            fArr[4] = fCos;
            fArr[8] = 1.0f;
            Matrix matrix4 = this.f46584d;
            matrix4.setValues(fArr);
            matrix3.preConcat(matrix2);
            matrix4.preConcat(matrix3);
            matrix.preConcat(matrix4);
        }
        AbstractC12280e abstractC12280e3 = this.f46588h;
        if (abstractC12280e3 != null && (c5663b = (C5663b) abstractC12280e3.mo21814f()) != null) {
            float f16 = c5663b.f25785a;
            if (f16 != 1.0f || c5663b.f25786b != 1.0f) {
                matrix.preScale(f16, c5663b.f25786b);
            }
        }
        AbstractC12280e abstractC12280e4 = this.f46586f;
        if (abstractC12280e4 != null && (pointF = (PointF) abstractC12280e4.mo21814f()) != null) {
            float f17 = pointF.x;
            if (f17 != 0.0f || pointF.y != 0.0f) {
                matrix.preTranslate(-f17, -pointF.y);
            }
        }
        return matrix;
    }

    /* JADX INFO: renamed from: f */
    public final Matrix m21833f(float f11) {
        AbstractC12280e abstractC12280e = this.f46587g;
        PointF pointF = abstractC12280e == null ? null : (PointF) abstractC12280e.mo21814f();
        AbstractC12280e abstractC12280e2 = this.f46588h;
        C5663b c5663b = abstractC12280e2 == null ? null : (C5663b) abstractC12280e2.mo21814f();
        Matrix matrix = this.f46581a;
        matrix.reset();
        if (pointF != null) {
            matrix.preTranslate(pointF.x * f11, pointF.y * f11);
        }
        if (c5663b != null) {
            double d11 = f11;
            matrix.preScale((float) Math.pow(c5663b.f25785a, d11), (float) Math.pow(c5663b.f25786b, d11));
        }
        AbstractC12280e abstractC12280e3 = this.f46589i;
        if (abstractC12280e3 != null) {
            float fFloatValue = ((Float) abstractC12280e3.mo21814f()).floatValue();
            AbstractC12280e abstractC12280e4 = this.f46586f;
            PointF pointF2 = abstractC12280e4 != null ? (PointF) abstractC12280e4.mo21814f() : null;
            matrix.preRotate(fFloatValue * f11, pointF2 == null ? 0.0f : pointF2.x, pointF2 != null ? pointF2.y : 0.0f);
        }
        return matrix;
    }
}
