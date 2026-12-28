package p142f8;

import android.graphics.PointF;
import android.view.animation.BaseInterpolator;
import android.view.animation.LinearInterpolator;
import android.view.animation.PathInterpolator;
import az.C0948c;
import p143f9.C4679l;
import p171g8.AbstractC5092b;
import p171g8.EnumC5091a;
import p188h8.AbstractC5363f;
import p188h8.AbstractC5364g;
import p214i8.C5662a;
import p498v7.AbstractC10693d;
import p498v7.C10703i;
import p498v7.EnumC10687a;

/* JADX INFO: renamed from: f8.q */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4657q {

    /* JADX INFO: renamed from: a */
    public static final LinearInterpolator f22839a = new LinearInterpolator();

    /* JADX INFO: renamed from: b */
    public static final C4679l f22840b = C4679l.m12128I("t", "s", "e", "o", "i", "h", "to", "ti");

    /* JADX INFO: renamed from: c */
    public static final C4679l f22841c = C4679l.m12128I("x", "y");

    /* JADX INFO: renamed from: a */
    public static BaseInterpolator m12104a(PointF pointF, PointF pointF2) {
        BaseInterpolator pathInterpolator;
        pointF.x = AbstractC5363f.m12849b(pointF.x, -1.0f, 1.0f);
        pointF.y = AbstractC5363f.m12849b(pointF.y, -100.0f, 100.0f);
        pointF2.x = AbstractC5363f.m12849b(pointF2.x, -1.0f, 1.0f);
        float fM12849b = AbstractC5363f.m12849b(pointF2.y, -100.0f, 100.0f);
        pointF2.y = fM12849b;
        C0948c c0948c = AbstractC5364g.f24836a;
        EnumC10687a enumC10687a = AbstractC10693d.f42680a;
        try {
            pathInterpolator = new PathInterpolator(pointF.x, pointF.y, pointF2.x, fM12849b);
        } catch (IllegalArgumentException e2) {
            pathInterpolator = "The Path cannot loop back on itself.".equals(e2.getMessage()) ? new PathInterpolator(Math.min(pointF.x, 1.0f), pointF.y, Math.max(pointF2.x, 0.0f), pointF2.y) : new LinearInterpolator();
        }
        EnumC10687a enumC10687a2 = AbstractC10693d.f42680a;
        return pathInterpolator;
    }

    /* JADX WARN: Code duplicated, block: B:96:0x0227  */
    /* JADX INFO: renamed from: b */
    public static C5662a m12105b(AbstractC5092b abstractC5092b, C10703i c10703i, float f11, InterfaceC4647g0 interfaceC4647g0, boolean z9, boolean z11) {
        Object obj;
        BaseInterpolator baseInterpolatorM12104a;
        BaseInterpolator baseInterpolatorM12104a2;
        BaseInterpolator baseInterpolatorM12104a3;
        Object obj2;
        C5662a c5662a;
        C4679l c4679l;
        LinearInterpolator linearInterpolator;
        C4679l c4679l2;
        PointF pointF;
        float f12;
        C4679l c4679l3 = f22840b;
        LinearInterpolator linearInterpolator2 = f22839a;
        if (!z9 || !z11) {
            C4679l c4679l4 = c4679l3;
            if (!z9) {
                return new C5662a(interfaceC4647g0.mo12093a(abstractC5092b, f11));
            }
            abstractC5092b.mo12556d();
            PointF pointFM12101b = null;
            PointF pointFM12101b2 = null;
            PointF pointFM12101b3 = null;
            PointF pointFM12101b4 = null;
            boolean z12 = false;
            Object objMo12093a = null;
            float fMo12562s = 0.0f;
            Object objMo12093a2 = null;
            while (abstractC5092b.mo12560l()) {
                c4679l4 = c4679l4;
                switch (abstractC5092b.mo12551F(c4679l4)) {
                    case 0:
                        fMo12562s = (float) abstractC5092b.mo12562s();
                        continue;
                    case 1:
                        objMo12093a = interfaceC4647g0.mo12093a(abstractC5092b, f11);
                        break;
                    case 2:
                        objMo12093a2 = interfaceC4647g0.mo12093a(abstractC5092b, f11);
                        break;
                    case 3:
                        pointFM12101b4 = AbstractC4656p.m12101b(abstractC5092b, 1.0f);
                        break;
                    case 4:
                        pointFM12101b = AbstractC4656p.m12101b(abstractC5092b, 1.0f);
                        break;
                    case 5:
                        z12 = abstractC5092b.mo12563t() == 1;
                        break;
                    case 6:
                        pointFM12101b2 = AbstractC4656p.m12101b(abstractC5092b, f11);
                        break;
                    case 7:
                        pointFM12101b3 = AbstractC4656p.m12101b(abstractC5092b, f11);
                        break;
                    default:
                        abstractC5092b.mo12553L();
                        break;
                }
            }
            abstractC5092b.mo12558h();
            if (!z12) {
                if (pointFM12101b4 == null || pointFM12101b == null) {
                    obj = objMo12093a2;
                } else {
                    baseInterpolatorM12104a = m12104a(pointFM12101b4, pointFM12101b);
                    obj = objMo12093a2;
                }
                C5662a c5662a2 = new C5662a(c10703i, objMo12093a, obj, baseInterpolatorM12104a, fMo12562s, (Float) null);
                c5662a2.f25783o = pointFM12101b2;
                c5662a2.f25784p = pointFM12101b3;
                return c5662a2;
            }
            obj = objMo12093a;
            baseInterpolatorM12104a = linearInterpolator2;
            C5662a c5662a3 = new C5662a(c10703i, objMo12093a, obj, baseInterpolatorM12104a, fMo12562s, (Float) null);
            c5662a3.f25783o = pointFM12101b2;
            c5662a3.f25784p = pointFM12101b3;
            return c5662a3;
        }
        abstractC5092b.mo12556d();
        PointF pointF2 = null;
        PointF pointFM12101b5 = null;
        PointF pointFM12101b6 = null;
        boolean z13 = false;
        PointF pointFM12101b7 = null;
        PointF pointFM12101b8 = null;
        PointF pointF3 = null;
        Object objMo12093a3 = null;
        PointF pointF4 = null;
        PointF pointF5 = null;
        float fMo12562s2 = 0.0f;
        Object objMo12093a4 = null;
        while (abstractC5092b.mo12560l()) {
            int iMo12551F = abstractC5092b.mo12551F(c4679l3);
            C4679l c4679l5 = f22841c;
            switch (iMo12551F) {
                case 0:
                    c4679l = c4679l3;
                    linearInterpolator = linearInterpolator2;
                    fMo12562s2 = (float) abstractC5092b.mo12562s();
                    break;
                case 1:
                    objMo12093a3 = interfaceC4647g0.mo12093a(abstractC5092b, f11);
                    continue;
                case 2:
                    objMo12093a4 = interfaceC4647g0.mo12093a(abstractC5092b, f11);
                    continue;
                case 3:
                    C4679l c4679l6 = c4679l3;
                    PointF pointF6 = pointFM12101b5;
                    LinearInterpolator linearInterpolator3 = linearInterpolator2;
                    boolean z14 = z13;
                    Object obj3 = objMo12093a3;
                    if (abstractC5092b.mo12565y() == EnumC5091a.BEGIN_OBJECT) {
                        abstractC5092b.mo12556d();
                        float fMo12562s3 = 0.0f;
                        float fMo12562s4 = 0.0f;
                        float fMo12562s5 = 0.0f;
                        float fMo12562s6 = 0.0f;
                        while (abstractC5092b.mo12560l()) {
                            int iMo12551F2 = abstractC5092b.mo12551F(c4679l5);
                            if (iMo12551F2 == 0) {
                                EnumC5091a enumC5091aMo12565y = abstractC5092b.mo12565y();
                                EnumC5091a enumC5091a = EnumC5091a.NUMBER;
                                if (enumC5091aMo12565y == enumC5091a) {
                                    fMo12562s5 = (float) abstractC5092b.mo12562s();
                                    fMo12562s3 = fMo12562s5;
                                } else {
                                    abstractC5092b.mo12555a();
                                    fMo12562s3 = (float) abstractC5092b.mo12562s();
                                    fMo12562s5 = abstractC5092b.mo12565y() == enumC5091a ? (float) abstractC5092b.mo12562s() : fMo12562s3;
                                    abstractC5092b.mo12557e();
                                }
                            } else if (iMo12551F2 != 1) {
                                abstractC5092b.mo12553L();
                            } else {
                                EnumC5091a enumC5091aMo12565y2 = abstractC5092b.mo12565y();
                                EnumC5091a enumC5091a2 = EnumC5091a.NUMBER;
                                if (enumC5091aMo12565y2 == enumC5091a2) {
                                    fMo12562s6 = (float) abstractC5092b.mo12562s();
                                    fMo12562s4 = fMo12562s6;
                                } else {
                                    abstractC5092b.mo12555a();
                                    fMo12562s4 = (float) abstractC5092b.mo12562s();
                                    fMo12562s6 = abstractC5092b.mo12565y() == enumC5091a2 ? (float) abstractC5092b.mo12562s() : fMo12562s4;
                                    abstractC5092b.mo12557e();
                                }
                            }
                        }
                        pointF3 = new PointF(fMo12562s3, fMo12562s4);
                        pointF4 = new PointF(fMo12562s5, fMo12562s6);
                        abstractC5092b.mo12558h();
                    } else {
                        pointFM12101b7 = AbstractC4656p.m12101b(abstractC5092b, f11);
                    }
                    z13 = z14;
                    objMo12093a3 = obj3;
                    linearInterpolator2 = linearInterpolator3;
                    c4679l3 = c4679l6;
                    pointFM12101b5 = pointF6;
                    continue;
                case 4:
                    linearInterpolator = linearInterpolator2;
                    boolean z15 = z13;
                    if (abstractC5092b.mo12565y() == EnumC5091a.BEGIN_OBJECT) {
                        abstractC5092b.mo12556d();
                        float f13 = 0.0f;
                        float f14 = 0.0f;
                        float fMo12562s7 = 0.0f;
                        float fMo12562s8 = 0.0f;
                        while (abstractC5092b.mo12560l()) {
                            objMo12093a3 = objMo12093a3;
                            int iMo12551F3 = abstractC5092b.mo12551F(c4679l5);
                            if (iMo12551F3 != 0) {
                                c4679l2 = c4679l3;
                                if (iMo12551F3 != 1) {
                                    abstractC5092b.mo12553L();
                                    objMo12093a3 = objMo12093a3;
                                    c4679l3 = c4679l2;
                                } else {
                                    EnumC5091a enumC5091aMo12565y3 = abstractC5092b.mo12565y();
                                    EnumC5091a enumC5091a3 = EnumC5091a.NUMBER;
                                    if (enumC5091aMo12565y3 == enumC5091a3) {
                                        pointF = pointFM12101b5;
                                        fMo12562s8 = (float) abstractC5092b.mo12562s();
                                        pointFM12101b6 = pointFM12101b6;
                                        f14 = fMo12562s8;
                                    } else {
                                        pointF = pointFM12101b5;
                                        PointF pointF7 = pointFM12101b6;
                                        abstractC5092b.mo12555a();
                                        float fMo12562s9 = (float) abstractC5092b.mo12562s();
                                        if (abstractC5092b.mo12565y() == enumC5091a3) {
                                            f14 = fMo12562s9;
                                            fMo12562s8 = (float) abstractC5092b.mo12562s();
                                        } else {
                                            f14 = fMo12562s9;
                                            fMo12562s8 = f14;
                                        }
                                        abstractC5092b.mo12557e();
                                        pointFM12101b6 = pointF7;
                                    }
                                }
                            } else {
                                c4679l2 = c4679l3;
                                pointF = pointFM12101b5;
                                PointF pointF8 = pointFM12101b6;
                                EnumC5091a enumC5091aMo12565y4 = abstractC5092b.mo12565y();
                                EnumC5091a enumC5091a4 = EnumC5091a.NUMBER;
                                if (enumC5091aMo12565y4 == enumC5091a4) {
                                    fMo12562s7 = (float) abstractC5092b.mo12562s();
                                    pointFM12101b6 = pointF8;
                                    f13 = fMo12562s7;
                                } else {
                                    abstractC5092b.mo12555a();
                                    pointFM12101b6 = pointF8;
                                    float fMo12562s10 = (float) abstractC5092b.mo12562s();
                                    if (abstractC5092b.mo12565y() == enumC5091a4) {
                                        f12 = fMo12562s10;
                                        fMo12562s7 = (float) abstractC5092b.mo12562s();
                                    } else {
                                        f12 = fMo12562s10;
                                        fMo12562s7 = f12;
                                    }
                                    abstractC5092b.mo12557e();
                                    f13 = f12;
                                }
                            }
                            c4679l3 = c4679l2;
                            pointFM12101b5 = pointF;
                        }
                        c4679l = c4679l3;
                        PointF pointF9 = new PointF(f13, f14);
                        pointF2 = new PointF(fMo12562s7, fMo12562s8);
                        abstractC5092b.mo12558h();
                        z13 = z15;
                        pointF5 = pointF9;
                    } else {
                        pointFM12101b8 = AbstractC4656p.m12101b(abstractC5092b, f11);
                        z13 = z15;
                        linearInterpolator2 = linearInterpolator;
                    }
                    break;
                case 5:
                    if (abstractC5092b.mo12563t() == 1) {
                        z13 = true;
                    } else {
                        z13 = false;
                        continue;
                    }
                    break;
                case 6:
                    pointFM12101b5 = AbstractC4656p.m12101b(abstractC5092b, f11);
                    continue;
                case 7:
                    pointFM12101b6 = AbstractC4656p.m12101b(abstractC5092b, f11);
                    continue;
                default:
                    abstractC5092b.mo12553L();
                    continue;
            }
            linearInterpolator2 = linearInterpolator;
            c4679l3 = c4679l;
        }
        PointF pointF10 = pointFM12101b5;
        BaseInterpolator baseInterpolatorM12104a4 = linearInterpolator2;
        boolean z16 = z13;
        Object obj4 = objMo12093a3;
        abstractC5092b.mo12558h();
        if (z16) {
            obj2 = obj4;
        } else {
            if (pointFM12101b7 == null || pointFM12101b8 == null) {
                if (pointF3 != null && pointF4 != null && pointF5 != null && pointF2 != null) {
                    baseInterpolatorM12104a2 = m12104a(pointF3, pointF5);
                    baseInterpolatorM12104a3 = m12104a(pointF4, pointF2);
                    obj2 = objMo12093a4;
                    baseInterpolatorM12104a4 = null;
                }
                if (baseInterpolatorM12104a2 != null || baseInterpolatorM12104a3 == null) {
                    c5662a = new C5662a(c10703i, obj4, obj2, baseInterpolatorM12104a4, fMo12562s2, (Float) null);
                } else {
                    c5662a = new C5662a(c10703i, obj4, obj2, baseInterpolatorM12104a2, baseInterpolatorM12104a3, fMo12562s2);
                }
                c5662a.f25783o = pointF10;
                c5662a.f25784p = pointFM12101b6;
                return c5662a;
            }
            baseInterpolatorM12104a4 = m12104a(pointFM12101b7, pointFM12101b8);
            obj2 = objMo12093a4;
        }
        baseInterpolatorM12104a2 = null;
        baseInterpolatorM12104a3 = null;
        if (baseInterpolatorM12104a2 != null) {
            c5662a = new C5662a(c10703i, obj4, obj2, baseInterpolatorM12104a4, fMo12562s2, (Float) null);
        } else {
            c5662a = new C5662a(c10703i, obj4, obj2, baseInterpolatorM12104a4, fMo12562s2, (Float) null);
        }
        c5662a.f25783o = pointF10;
        c5662a.f25784p = pointFM12101b6;
        return c5662a;
    }
}
