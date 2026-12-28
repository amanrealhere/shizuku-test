package p142f8;

import android.graphics.Color;
import android.graphics.PointF;
import p171g8.AbstractC5092b;
import p171g8.EnumC5091a;
import p214i8.C5663b;

/* JADX INFO: renamed from: f8.f */
/* JADX INFO: loaded from: classes.dex */
public final class C4644f implements InterfaceC4647g0 {

    /* JADX INFO: renamed from: b */
    public static final C4644f f22809b = new C4644f(0);

    /* JADX INFO: renamed from: c */
    public static final C4644f f22810c = new C4644f(1);

    /* JADX INFO: renamed from: d */
    public static final C4644f f22811d = new C4644f(2);

    /* JADX INFO: renamed from: e */
    public static final C4644f f22812e = new C4644f(3);

    /* JADX INFO: renamed from: f */
    public static final C4644f f22813f = new C4644f(4);

    /* JADX INFO: renamed from: s */
    public static final C4644f f22814s = new C4644f(5);

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f22815a;

    public /* synthetic */ C4644f(int i11) {
        this.f22815a = i11;
    }

    @Override // p142f8.InterfaceC4647g0
    /* JADX INFO: renamed from: a */
    public final Object mo12093a(AbstractC5092b abstractC5092b, float f11) {
        switch (this.f22815a) {
            case 0:
                boolean z9 = abstractC5092b.mo12565y() == EnumC5091a.BEGIN_ARRAY;
                if (z9) {
                    abstractC5092b.mo12555a();
                }
                double dMo12562s = abstractC5092b.mo12562s();
                double dMo12562s2 = abstractC5092b.mo12562s();
                double dMo12562s3 = abstractC5092b.mo12562s();
                double dMo12562s4 = abstractC5092b.mo12565y() == EnumC5091a.NUMBER ? abstractC5092b.mo12562s() : 1.0d;
                if (z9) {
                    abstractC5092b.mo12557e();
                }
                if (dMo12562s <= 1.0d && dMo12562s2 <= 1.0d && dMo12562s3 <= 1.0d) {
                    dMo12562s *= 255.0d;
                    dMo12562s2 *= 255.0d;
                    dMo12562s3 *= 255.0d;
                    if (dMo12562s4 <= 1.0d) {
                        dMo12562s4 *= 255.0d;
                    }
                }
                return Integer.valueOf(Color.argb((int) dMo12562s4, (int) dMo12562s, (int) dMo12562s2, (int) dMo12562s3));
            case 1:
                return Float.valueOf(AbstractC4656p.m12103d(abstractC5092b) * f11);
            case 2:
                return Integer.valueOf(Math.round(AbstractC4656p.m12103d(abstractC5092b) * f11));
            case 3:
                return AbstractC4656p.m12101b(abstractC5092b, f11);
            case 4:
                EnumC5091a enumC5091aMo12565y = abstractC5092b.mo12565y();
                if (enumC5091aMo12565y != EnumC5091a.BEGIN_ARRAY && enumC5091aMo12565y != EnumC5091a.BEGIN_OBJECT) {
                    if (enumC5091aMo12565y != EnumC5091a.NUMBER) {
                        throw new IllegalArgumentException("Cannot convert json to point. Next token is " + enumC5091aMo12565y);
                    }
                    PointF pointF = new PointF(((float) abstractC5092b.mo12562s()) * f11, ((float) abstractC5092b.mo12562s()) * f11);
                    while (abstractC5092b.mo12560l()) {
                        abstractC5092b.mo12553L();
                    }
                    return pointF;
                }
                return AbstractC4656p.m12101b(abstractC5092b, f11);
            default:
                boolean z11 = abstractC5092b.mo12565y() == EnumC5091a.BEGIN_ARRAY;
                if (z11) {
                    abstractC5092b.mo12555a();
                }
                float fMo12562s = (float) abstractC5092b.mo12562s();
                float fMo12562s2 = (float) abstractC5092b.mo12562s();
                while (abstractC5092b.mo12560l()) {
                    abstractC5092b.mo12553L();
                }
                if (z11) {
                    abstractC5092b.mo12557e();
                }
                return new C5663b((fMo12562s / 100.0f) * f11, (fMo12562s2 / 100.0f) * f11);
        }
    }
}
