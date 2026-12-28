package p163g0;

import mu.C7340w;
import p003a2.AbstractC0055s0;
import p003a2.C0061v0;
import p003a2.InterfaceC0032h0;
import p003a2.InterfaceC0037j0;
import p003a2.InterfaceC0039k0;
import p042c2.InterfaceC1483y;
import p135f1.AbstractC4518k;
import p494v2.C10640a;
import p522w9.AbstractC11346v1;
import p578y9.AbstractC12324ba;

/* JADX INFO: renamed from: g0.y */
/* JADX INFO: loaded from: classes.dex */
public final class C4993y extends AbstractC4518k implements InterfaceC1483y {

    /* JADX INFO: renamed from: V1 */
    public float f23566V1;

    /* JADX INFO: renamed from: Z */
    public EnumC4989w f23567Z;

    @Override // p042c2.InterfaceC1483y
    /* JADX INFO: renamed from: e */
    public final InterfaceC0037j0 mo136e(InterfaceC0039k0 interfaceC0039k0, InterfaceC0032h0 interfaceC0032h0, long j11) {
        int iM19967j;
        int iM19965h;
        int iM19966i;
        int iM19964g;
        if (!C10640a.m19961d(j11) || this.f23567Z == EnumC4989w.Vertical) {
            iM19967j = C10640a.m19967j(j11);
            iM19965h = C10640a.m19965h(j11);
        } else {
            iM19967j = AbstractC11346v1.m20596c(Math.round(C10640a.m19965h(j11) * this.f23566V1), C10640a.m19967j(j11), C10640a.m19965h(j11));
            iM19965h = iM19967j;
        }
        if (!C10640a.m19960c(j11) || this.f23567Z == EnumC4989w.Horizontal) {
            iM19966i = C10640a.m19966i(j11);
            iM19964g = C10640a.m19964g(j11);
        } else {
            iM19966i = AbstractC11346v1.m20596c(Math.round(C10640a.m19964g(j11) * this.f23566V1), C10640a.m19966i(j11), C10640a.m19964g(j11));
            iM19964g = iM19966i;
        }
        AbstractC0055s0 abstractC0055s0Mo94z = interfaceC0032h0.mo94z(AbstractC12324ba.m21846a(iM19967j, iM19965h, iM19966i, iM19964g));
        return interfaceC0039k0.mo109U(abstractC0055s0Mo94z.f104a, abstractC0055s0Mo94z.f105b, C7340w.f30922a, new C0061v0(abstractC0055s0Mo94z, 1));
    }
}
