package p163g0;

import mu.C7340w;
import p003a2.AbstractC0055s0;
import p003a2.C0061v0;
import p003a2.InterfaceC0032h0;
import p003a2.InterfaceC0037j0;
import p003a2.InterfaceC0039k0;
import p042c2.AbstractC1475v0;
import p042c2.InterfaceC1483y;
import p135f1.AbstractC4518k;
import p578y9.AbstractC12324ba;

/* JADX INFO: renamed from: g0.h0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4960h0 extends AbstractC4518k implements InterfaceC1483y {
    @Override // p042c2.InterfaceC1483y
    /* JADX INFO: renamed from: G */
    public int mo3083G(AbstractC1475v0 abstractC1475v0, InterfaceC0032h0 interfaceC0032h0, int i11) {
        return interfaceC0032h0.mo92w(i11);
    }

    /* JADX INFO: renamed from: P */
    public int mo3085P(AbstractC1475v0 abstractC1475v0, InterfaceC0032h0 interfaceC0032h0, int i11) {
        return interfaceC0032h0.mo91d(i11);
    }

    @Override // p042c2.InterfaceC1483y
    /* JADX INFO: renamed from: e */
    public final InterfaceC0037j0 mo136e(InterfaceC0039k0 interfaceC0039k0, InterfaceC0032h0 interfaceC0032h0, long j11) {
        long jMo12387v0 = mo12387v0(interfaceC0032h0, j11);
        if (mo12388w0()) {
            jMo12387v0 = AbstractC12324ba.m21851f(j11, jMo12387v0);
        }
        AbstractC0055s0 abstractC0055s0Mo94z = interfaceC0032h0.mo94z(jMo12387v0);
        return interfaceC0039k0.mo109U(abstractC0055s0Mo94z.f104a, abstractC0055s0Mo94z.f105b, C7340w.f30922a, new C0061v0(abstractC0055s0Mo94z, 2));
    }

    /* JADX INFO: renamed from: f0 */
    public int mo3093f0(AbstractC1475v0 abstractC1475v0, InterfaceC0032h0 interfaceC0032h0, int i11) {
        return interfaceC0032h0.mo90R(i11);
    }

    @Override // p042c2.InterfaceC1483y
    /* JADX INFO: renamed from: v */
    public int mo3100v(AbstractC1475v0 abstractC1475v0, InterfaceC0032h0 interfaceC0032h0, int i11) {
        return interfaceC0032h0.mo93x(i11);
    }

    /* JADX INFO: renamed from: v0 */
    public abstract long mo12387v0(InterfaceC0032h0 interfaceC0032h0, long j11);

    /* JADX INFO: renamed from: w0 */
    public abstract boolean mo12388w0();
}
