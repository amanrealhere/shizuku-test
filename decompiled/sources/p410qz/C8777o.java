package p410qz;

import b50.AbstractC1064d;
import java.io.IOException;
import p334o2.C7783n;

/* JADX INFO: renamed from: qz.o */
/* JADX INFO: loaded from: classes2.dex */
public final class C8777o extends AbstractC8792t {

    /* JADX INFO: renamed from: b */
    public static final C8735a f36692b = new C8735a(12, C8777o.class);

    /* JADX INFO: renamed from: a */
    public final C8793t0 f36693a;

    public C8777o(C8793t0 c8793t0) {
        this.f36693a = c8793t0;
    }

    @Override // p410qz.AbstractC8792t
    /* JADX INFO: renamed from: A */
    public final AbstractC8792t mo17944A() {
        this.f36693a.getClass();
        return this;
    }

    @Override // p410qz.AbstractC8792t, p410qz.AbstractC8774n
    public final int hashCode() {
        return ~AbstractC1064d.m2664y(this.f36693a.f36722a);
    }

    @Override // p410qz.AbstractC8792t
    /* JADX INFO: renamed from: q */
    public final boolean mo17939q(AbstractC8792t abstractC8792t) {
        if (abstractC8792t instanceof C8777o) {
            return this.f36693a.mo17939q(((C8777o) abstractC8792t).f36693a);
        }
        return false;
    }

    @Override // p410qz.AbstractC8792t
    /* JADX INFO: renamed from: r */
    public final void mo17940r(C7783n c7783n, boolean z9) throws IOException {
        c7783n.m16468L(7, z9);
        c7783n.m16465H(25, false, this.f36693a.f36722a);
    }

    @Override // p410qz.AbstractC8792t
    /* JADX INFO: renamed from: s */
    public final boolean mo17941s() {
        return false;
    }

    @Override // p410qz.AbstractC8792t
    /* JADX INFO: renamed from: v */
    public final int mo17942v(boolean z9) {
        return this.f36693a.mo17942v(z9);
    }

    @Override // p410qz.AbstractC8792t
    /* JADX INFO: renamed from: z */
    public final AbstractC8792t mo17943z() {
        this.f36693a.getClass();
        return this;
    }
}
