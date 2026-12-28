package p430rr;

import java.util.ArrayList;
import java.util.Iterator;
import p403qr.C8668t1;
import p403qr.EnumC8645m;
import q00.C8473c;

/* JADX INFO: renamed from: rr.r1 */
/* JADX INFO: loaded from: classes2.dex */
public final class RunnableC9093r1 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f37702a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C8668t1 f37703b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C9127w1 f37704c;

    public /* synthetic */ RunnableC9093r1(C9127w1 c9127w1, C8668t1 c8668t1, int i11) {
        this.f37702a = i11;
        this.f37704c = c9127w1;
        this.f37703b = c8668t1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f37702a) {
            case 0:
                EnumC8645m enumC8645m = this.f37704c.f37919y.f36413a;
                EnumC8645m enumC8645m2 = EnumC8645m.SHUTDOWN;
                if (enumC8645m != enumC8645m2) {
                    C9127w1 c9127w1 = this.f37704c;
                    c9127w1.f37920z = this.f37703b;
                    C9107t1 c9107t1 = c9127w1.f37918x;
                    C9127w1 c9127w2 = this.f37704c;
                    C9107t1 c9107t2 = c9127w2.f37917w;
                    c9127w2.f37918x = null;
                    C9127w1 c9127w3 = this.f37704c;
                    c9127w3.f37917w = null;
                    C9127w1.m18439f(c9127w3, enumC8645m2);
                    this.f37704c.f37908n.m10823b();
                    if (this.f37704c.f37915u.isEmpty()) {
                        C9127w1 c9127w4 = this.f37704c;
                        c9127w4.f37907m.execute(new RunnableC9086q1(c9127w4, 3));
                    }
                    C9127w1 c9127w5 = this.f37704c;
                    c9127w5.f37907m.m17848d();
                    C8473c c8473c = c9127w5.f37912r;
                    if (c8473c != null) {
                        c8473c.m17574i();
                        c9127w5.f37912r = null;
                        c9127w5.f37910p = null;
                    }
                    C8473c c8473c2 = this.f37704c.f37913s;
                    if (c8473c2 != null) {
                        c8473c2.m17574i();
                        this.f37704c.f37914t.mo18266a(this.f37703b);
                        C9127w1 c9127w6 = this.f37704c;
                        c9127w6.f37913s = null;
                        c9127w6.f37914t = null;
                    }
                    if (c9107t1 != null) {
                        c9107t1.mo18266a(this.f37703b);
                    }
                    if (c9107t2 != null) {
                        c9107t2.mo18266a(this.f37703b);
                    }
                    break;
                }
                break;
            default:
                Iterator it = new ArrayList(this.f37704c.f37915u).iterator();
                while (it.hasNext()) {
                    ((InterfaceC8997d3) it.next()).mo18267b(this.f37703b);
                }
                break;
        }
    }
}
