package p430rr;

import ac.AbstractC0220f;
import p016an.C0275a;
import p403qr.C8672v;
import p403qr.EnumC8645m;
import p403qr.EnumC8659q1;
import p578y9.AbstractC12580pf;

/* JADX INFO: renamed from: rr.u1 */
/* JADX INFO: loaded from: classes2.dex */
public final class RunnableC9114u1 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f37747a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C0275a f37748b;

    public /* synthetic */ RunnableC9114u1(C0275a c0275a, int i11) {
        this.f37747a = i11;
        this.f37748b = c0275a;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f37747a) {
            case 0:
                C0275a c0275a = this.f37748b;
                C9127w1 c9127w1 = (C9127w1) c0275a.f813d;
                c9127w1.f37910p = null;
                if (c9127w1.f37920z == null) {
                    C9107t1 c9107t1 = c9127w1.f37917w;
                    C9107t1 c9107t2 = (C9107t1) c0275a.f812c;
                    if (c9107t1 == c9107t2) {
                        c9127w1.f37918x = c9107t2;
                        C9127w1 c9127w2 = (C9127w1) this.f37748b.f813d;
                        c9127w2.f37917w = null;
                        c9127w2.f37908n.m10822a();
                        C9127w1.m18439f((C9127w1) this.f37748b.f813d, EnumC8645m.READY);
                        C0275a c0275a2 = this.f37748b;
                        C9127w1 c9127w3 = (C9127w1) c0275a2.f813d;
                        C9076o5 c9076o5 = c9127w3.f37893A;
                        String str = c9127w3.f37894B;
                        String strM577c = C0275a.m577c(c0275a2, c9127w3.f37908n.m10822a());
                        String str2 = (String) ((C9127w1) this.f37748b.f813d).f37908n.m10822a().f36291a.get(C8672v.f36466e);
                        if (str2 == null) {
                            str2 = "";
                        }
                        C0275a c0275a3 = this.f37748b;
                        String strM578d = C0275a.m578d(c0275a3, (EnumC8659q1) ((C9127w1) c0275a3.f813d).f37908n.m10822a().f36291a.get(AbstractC9027h5.f37465a));
                        c9076o5.f37650a.mo17133b(C9076o5.f37647c, AbstractC0220f.m523v(str), AbstractC0220f.m521r(strM577c, str2));
                        c9076o5.f37650a.mo17137i(C9076o5.f37649e, 1L, AbstractC0220f.m523v(str), AbstractC0220f.m521r(strM578d, strM577c, str2));
                    }
                } else {
                    AbstractC12580pf.m22117n("Unexpected non-null activeTransport", c9127w1.f37918x == null);
                    C0275a c0275a4 = this.f37748b;
                    ((C9107t1) c0275a4.f812c).mo18266a(((C9127w1) c0275a4.f813d).f37920z);
                }
                break;
            default:
                C0275a c0275a5 = this.f37748b;
                ((C9127w1) c0275a5.f813d).f37915u.remove((C9107t1) c0275a5.f812c);
                if (((C9127w1) this.f37748b.f813d).f37919y.f36413a == EnumC8645m.SHUTDOWN && ((C9127w1) this.f37748b.f813d).f37915u.isEmpty()) {
                    C9127w1 c9127w4 = (C9127w1) this.f37748b.f813d;
                    c9127w4.f37907m.execute(new RunnableC9086q1(c9127w4, 3));
                    break;
                }
                break;
        }
    }
}
