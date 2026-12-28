package p142f8;

import android.graphics.PointF;
import p009a8.C0168c;
import p009a8.EnumC0167b;
import p143f9.C4679l;
import p171g8.AbstractC5092b;

/* JADX INFO: renamed from: f8.h */
/* JADX INFO: loaded from: classes.dex */
public final class C4648h implements InterfaceC4647g0 {

    /* JADX INFO: renamed from: a */
    public static final C4648h f22818a = new C4648h();

    /* JADX INFO: renamed from: b */
    public static final C4679l f22819b = C4679l.m12128I("t", "f", "s", "j", "tr", "lh", "ls", "fc", "sc", "sw", "of", "ps", "sz");

    @Override // p142f8.InterfaceC4647g0
    /* JADX INFO: renamed from: a */
    public final Object mo12093a(AbstractC5092b abstractC5092b, float f11) {
        EnumC0167b enumC0167b = EnumC0167b.CENTER;
        abstractC5092b.mo12556d();
        String strMo12564x = null;
        float fMo12562s = 0.0f;
        float fMo12562s2 = 0.0f;
        float fMo12562s3 = 0.0f;
        float fMo12562s4 = 0.0f;
        int iMo12563t = 0;
        int iM12100a = 0;
        int iM12100a2 = 0;
        boolean zMo12561r = true;
        String strMo12564x2 = null;
        PointF pointF = null;
        PointF pointF2 = null;
        while (abstractC5092b.mo12560l()) {
            switch (abstractC5092b.mo12551F(f22819b)) {
                case 0:
                    strMo12564x = abstractC5092b.mo12564x();
                    break;
                case 1:
                    strMo12564x2 = abstractC5092b.mo12564x();
                    break;
                case 2:
                    fMo12562s = (float) abstractC5092b.mo12562s();
                    break;
                case 3:
                    int iMo12563t2 = abstractC5092b.mo12563t();
                    EnumC0167b enumC0167b2 = EnumC0167b.CENTER;
                    enumC0167b = (iMo12563t2 <= enumC0167b2.ordinal() && iMo12563t2 >= 0) ? EnumC0167b.values()[iMo12563t2] : enumC0167b2;
                    break;
                case 4:
                    iMo12563t = abstractC5092b.mo12563t();
                    break;
                case 5:
                    fMo12562s2 = (float) abstractC5092b.mo12562s();
                    break;
                case 6:
                    fMo12562s3 = (float) abstractC5092b.mo12562s();
                    break;
                case 7:
                    iM12100a = AbstractC4656p.m12100a(abstractC5092b);
                    break;
                case 8:
                    iM12100a2 = AbstractC4656p.m12100a(abstractC5092b);
                    break;
                case 9:
                    fMo12562s4 = (float) abstractC5092b.mo12562s();
                    break;
                case 10:
                    zMo12561r = abstractC5092b.mo12561r();
                    break;
                case 11:
                    abstractC5092b.mo12555a();
                    pointF = new PointF(((float) abstractC5092b.mo12562s()) * f11, ((float) abstractC5092b.mo12562s()) * f11);
                    abstractC5092b.mo12557e();
                    break;
                case 12:
                    abstractC5092b.mo12555a();
                    pointF2 = new PointF(((float) abstractC5092b.mo12562s()) * f11, ((float) abstractC5092b.mo12562s()) * f11);
                    abstractC5092b.mo12557e();
                    break;
                default:
                    abstractC5092b.mo12552J();
                    abstractC5092b.mo12553L();
                    break;
            }
        }
        abstractC5092b.mo12558h();
        C0168c c0168c = new C0168c();
        c0168c.f474a = strMo12564x;
        c0168c.f475b = strMo12564x2;
        c0168c.f476c = fMo12562s;
        c0168c.f477d = enumC0167b;
        c0168c.f478e = iMo12563t;
        c0168c.f479f = fMo12562s2;
        c0168c.f480g = fMo12562s3;
        c0168c.f481h = iM12100a;
        c0168c.f482i = iM12100a2;
        c0168c.f483j = fMo12562s4;
        c0168c.f484k = zMo12561r;
        c0168c.f485l = pointF;
        c0168c.f486m = pointF2;
        return c0168c;
    }
}
