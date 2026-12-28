package p430rr;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import p306m8.C7238b;
import p367p5.RunnableC8139i;
import p403qr.AbstractC8618d;
import p403qr.C8606a;
import p403qr.C8615c0;
import p403qr.C8628g0;
import p403qr.EnumC8611b0;
import p403qr.InterfaceC8655p0;
import p578y9.AbstractC12580pf;
import q00.C8473c;

/* JADX INFO: renamed from: rr.u2 */
/* JADX INFO: loaded from: classes2.dex */
public final class C9115u2 extends AbstractC8618d {

    /* JADX INFO: renamed from: j */
    public final C7238b f37749j;

    /* JADX INFO: renamed from: k */
    public final C8628g0 f37750k;

    /* JADX INFO: renamed from: l */
    public final C9063n f37751l;

    /* JADX INFO: renamed from: m */
    public final C9084q f37752m;

    /* JADX INFO: renamed from: n */
    public List f37753n;

    /* JADX INFO: renamed from: o */
    public C9127w1 f37754o;

    /* JADX INFO: renamed from: p */
    public boolean f37755p;

    /* JADX INFO: renamed from: q */
    public boolean f37756q;

    /* JADX INFO: renamed from: r */
    public C8473c f37757r;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ C9122v2 f37758s;

    public C9115u2(C9122v2 c9122v2, C7238b c7238b) {
        this.f37758s = c9122v2;
        List list = (List) c7238b.f30697b;
        this.f37753n = list;
        InterfaceC9083p5 interfaceC9083p5 = c9122v2.f37864w;
        this.f37749j = c7238b;
        C8628g0 c8628g0 = new C8628g0("Subchannel", c9122v2.f37815E.mo15617g(), C8628g0.f36362d.incrementAndGet());
        this.f37750k = c8628g0;
        C9084q c9084q = new C9084q(c8628g0, interfaceC9083p5.mo18358c(), "Subchannel for " + list);
        this.f37752m = c9084q;
        this.f37751l = new C9063n(c9084q, interfaceC9083p5);
    }

    @Override // p403qr.AbstractC8618d
    /* JADX INFO: renamed from: G */
    public final void mo17701G() {
        this.f37758s.f37865x.m17848d();
        AbstractC12580pf.m22117n("not started", this.f37755p);
        if (this.f37756q) {
            return;
        }
        C9127w1 c9127w1 = this.f37754o;
        if (c9127w1.f37918x != null) {
            return;
        }
        c9127w1.f37907m.execute(new RunnableC9086q1(c9127w1, 1));
    }

    @Override // p403qr.AbstractC8618d
    /* JADX INFO: renamed from: I */
    public final void mo17702I() {
        C8473c c8473c;
        C9122v2 c9122v2 = this.f37758s;
        c9122v2.f37865x.m17848d();
        if (this.f37754o == null) {
            this.f37756q = true;
            return;
        }
        if (!this.f37756q) {
            this.f37756q = true;
        } else {
            if (!c9122v2.f37828R || (c8473c = this.f37757r) == null) {
                return;
            }
            c8473c.m17574i();
            this.f37757r = null;
        }
        if (!c9122v2.f37828R) {
            this.f37757r = c9122v2.f37865x.m17847c(new RunnableC9003e2(new RunnableC8139i(8, this)), 5L, TimeUnit.SECONDS, c9122v2.f37858q.f37571a.mo18264Q());
        } else {
            C9127w1 c9127w1 = this.f37754o;
            c9127w1.f37907m.execute(new RunnableC9093r1(c9127w1, C9122v2.f37805q0, 0));
        }
    }

    @Override // p403qr.AbstractC8618d
    /* JADX INFO: renamed from: L */
    public final void mo17704L(InterfaceC8655p0 interfaceC8655p0) {
        C9122v2 c9122v2 = this.f37758s;
        c9122v2.f37865x.m17848d();
        AbstractC12580pf.m22117n("already started", !this.f37755p);
        AbstractC12580pf.m22117n("already shutdown", !this.f37756q);
        AbstractC12580pf.m22117n("Channel is being terminated", !c9122v2.f37828R);
        this.f37755p = true;
        String strMo15617g = c9122v2.f37815E.mo15617g();
        C9035j c9035j = c9122v2.f37814D;
        C9049l c9049l = c9122v2.f37858q;
        C9127w1 c9127w1 = new C9127w1(this.f37749j, strMo15617g, c9035j, c9049l, c9049l.f37571a.mo18264Q(), c9122v2.f37811A, c9122v2.f37865x, new C8473c(20, this, interfaceC8655p0, false), c9122v2.f37835Y, c9122v2.f37831U.m16477n(), this.f37752m, this.f37750k, this.f37751l, c9122v2.f37816F, c9122v2.f37848k, c9122v2.f37819I.f37592k.f37855n0);
        C9084q c9084q = c9122v2.f37833W;
        EnumC8611b0 enumC8611b0 = EnumC8611b0.CT_INFO;
        long jMo18358c = c9122v2.f37864w.mo18358c();
        AbstractC12580pf.m22112i(enumC8611b0, "severity");
        c9084q.m18395b(new C8615c0("Child Subchannel started", enumC8611b0, jMo18358c, c9127w1));
        this.f37754o = c9127w1;
        c9122v2.f37821K.add(c9127w1);
    }

    @Override // p403qr.AbstractC8618d
    /* JADX INFO: renamed from: M */
    public final void mo17705M(List list) {
        this.f37758s.f37865x.m17848d();
        this.f37753n = list;
        C9127w1 c9127w1 = this.f37754o;
        c9127w1.getClass();
        AbstractC12580pf.m22112i(list, "newAddressGroups");
        Iterator it = list.iterator();
        while (it.hasNext()) {
            AbstractC12580pf.m22112i(it.next(), "newAddressGroups contains null entry");
        }
        AbstractC12580pf.m22108e(!list.isEmpty(), "newAddressGroups is empty");
        c9127w1.f37907m.execute(new RunnableC9043k0(10, c9127w1, Collections.unmodifiableList(new ArrayList(list))));
    }

    @Override // p403qr.AbstractC8618d
    public final C8606a getAttributes() {
        return (C8606a) this.f37749j.f30698c;
    }

    @Override // p403qr.AbstractC8618d
    /* JADX INFO: renamed from: k */
    public final List mo17710k() {
        this.f37758s.f37865x.m17848d();
        AbstractC12580pf.m22117n("not started", this.f37755p);
        return this.f37753n;
    }

    @Override // p403qr.AbstractC8618d
    /* JADX INFO: renamed from: l */
    public final AbstractC8618d mo17711l() {
        return this.f37751l;
    }

    @Override // p403qr.AbstractC8618d
    /* JADX INFO: renamed from: m */
    public final Object mo17712m() {
        AbstractC12580pf.m22117n("Subchannel is not started", this.f37755p);
        return this.f37754o;
    }

    public final String toString() {
        return this.f37750k.toString();
    }
}
