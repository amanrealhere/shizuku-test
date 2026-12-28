package p163g0;

import kotlin.jvm.internal.AbstractC6406k;
import mu.C7340w;
import p003a2.AbstractC0055s0;
import p003a2.InterfaceC0032h0;
import p003a2.InterfaceC0037j0;
import p003a2.InterfaceC0039k0;
import p042c2.InterfaceC1483y;
import p135f1.AbstractC4518k;
import p494v2.C10640a;
import p522w9.AbstractC11346v1;
import p578y9.AbstractC12324ba;

/* JADX INFO: renamed from: g0.e1 */
/* JADX INFO: loaded from: classes.dex */
public final class C4954e1 extends AbstractC4518k implements InterfaceC1483y {

    /* JADX INFO: renamed from: V1 */
    public AbstractC6406k f23479V1;

    /* JADX INFO: renamed from: Z */
    public EnumC4989w f23480Z;

    @Override // p042c2.InterfaceC1483y
    /* JADX INFO: renamed from: e */
    public final InterfaceC0037j0 mo136e(InterfaceC0039k0 interfaceC0039k0, InterfaceC0032h0 interfaceC0032h0, long j11) {
        AbstractC0055s0 abstractC0055s0Mo94z = interfaceC0032h0.mo94z(AbstractC12324ba.m21846a(this.f23480Z != EnumC4989w.Vertical ? 0 : C10640a.m19967j(j11), C10640a.m19965h(j11), this.f23480Z == EnumC4989w.Horizontal ? C10640a.m19966i(j11) : 0, C10640a.m19964g(j11)));
        int iM20596c = AbstractC11346v1.m20596c(abstractC0055s0Mo94z.f104a, C10640a.m19967j(j11), C10640a.m19965h(j11));
        int iM20596c2 = AbstractC11346v1.m20596c(abstractC0055s0Mo94z.f105b, C10640a.m19966i(j11), C10640a.m19964g(j11));
        return interfaceC0039k0.mo109U(iM20596c, iM20596c2, C7340w.f30922a, new C4951d1(this, iM20596c, abstractC0055s0Mo94z, iM20596c2, interfaceC0039k0));
    }
}
