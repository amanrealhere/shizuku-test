package p430rr;

import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.concurrent.atomic.AtomicReference;
import p316n5.C7480a;
import p403qr.AbstractC8618d;
import p403qr.AbstractC8622e0;
import p403qr.C8610b;
import p403qr.C8657q;
import p403qr.ExecutorC8686z1;
import p578y9.AbstractC12580pf;

/* JADX INFO: renamed from: rr.r2 */
/* JADX INFO: loaded from: classes2.dex */
public final class C9094r2 extends AbstractC8618d {

    /* JADX INFO: renamed from: k */
    public final String f37706k;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ C9122v2 f37708m;

    /* JADX INFO: renamed from: j */
    public final AtomicReference f37705j = new AtomicReference(C9122v2.f37808t0);

    /* JADX INFO: renamed from: l */
    public final C9073o2 f37707l = new C9073o2(this);

    public C9094r2(C9122v2 c9122v2, String str) {
        this.f37708m = c9122v2;
        AbstractC12580pf.m22112i(str, "authority");
        this.f37706k = str;
    }

    /* JADX INFO: renamed from: O */
    public final AbstractC8618d m18404O(C7480a c7480a, C8610b c8610b) {
        AbstractC8622e0 abstractC8622e0 = (AbstractC8622e0) this.f37705j.get();
        C9073o2 c9073o2 = this.f37707l;
        if (abstractC8622e0 == null) {
            return c9073o2.mo15618w(c7480a, c8610b);
        }
        if (!(abstractC8622e0 instanceof C8976a3)) {
            return new C9045k2(abstractC8622e0, c9073o2, this.f37708m.f37860s, c7480a, c8610b);
        }
        C8983b3 c8983b3 = ((C8976a3) abstractC8622e0).f37307b;
        C9146z2 c9146z2 = (C9146z2) c8983b3.f37335b.get(c7480a.f31295b);
        if (c9146z2 == null) {
            c9146z2 = (C9146z2) c8983b3.f37336c.get((String) c7480a.f31298e);
        }
        if (c9146z2 == null) {
            c9146z2 = c8983b3.f37334a;
        }
        if (c9146z2 != null) {
            c8610b = c8610b.m17687e(C9146z2.f37995g, c9146z2);
        }
        return c9073o2.mo15618w(c7480a, c8610b);
    }

    /* JADX INFO: renamed from: P */
    public final void m18405P(AbstractC8622e0 abstractC8622e0) {
        LinkedHashSet linkedHashSet;
        AtomicReference atomicReference = this.f37705j;
        AbstractC8622e0 abstractC8622e1 = (AbstractC8622e0) atomicReference.get();
        atomicReference.set(abstractC8622e0);
        if (abstractC8622e1 != C9122v2.f37808t0 || (linkedHashSet = this.f37708m.f37822L) == null) {
            return;
        }
        Iterator it = linkedHashSet.iterator();
        while (it.hasNext()) {
            ((C9087q2) it.next()).m18399R();
        }
    }

    @Override // p403qr.AbstractC8618d
    /* JADX INFO: renamed from: g */
    public final String mo15617g() {
        return this.f37706k;
    }

    @Override // p403qr.AbstractC8618d
    /* JADX INFO: renamed from: w */
    public final AbstractC8618d mo15618w(C7480a c7480a, C8610b c8610b) {
        C9122v2 c9122v2 = this.f37708m;
        ExecutorC8686z1 executorC8686z1 = c9122v2.f37865x;
        AtomicReference atomicReference = this.f37705j;
        Object obj = atomicReference.get();
        C9017g2 c9017g2 = C9122v2.f37808t0;
        if (obj != c9017g2) {
            return m18404O(c7480a, c8610b);
        }
        executorC8686z1.execute(new RunnableC9080p2(this, 2));
        if (atomicReference.get() != c9017g2) {
            return m18404O(c7480a, c8610b);
        }
        if (c9122v2.f37826P.get()) {
            return new C9029i0(2);
        }
        C9087q2 c9087q2 = new C9087q2(this, C8657q.m17821b(), c7480a, c8610b);
        executorC8686z1.execute(new RunnableC9043k0(12, this, c9087q2));
        return c9087q2;
    }
}
