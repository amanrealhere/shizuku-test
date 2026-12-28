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
import p494v2.C10640a;
import p494v2.C10644e;
import p578y9.AbstractC12324ba;

/* JADX INFO: renamed from: g0.x0 */
/* JADX INFO: loaded from: classes.dex */
public final class C4992x0 extends AbstractC4518k implements InterfaceC1483y {

    /* JADX INFO: renamed from: V1 */
    public float f23564V1;

    /* JADX INFO: renamed from: Z */
    public float f23565Z;

    @Override // p042c2.InterfaceC1483y
    /* JADX INFO: renamed from: G */
    public final int mo3083G(AbstractC1475v0 abstractC1475v0, InterfaceC0032h0 interfaceC0032h0, int i11) {
        int iMo92w = interfaceC0032h0.mo92w(i11);
        int iMo119T = !C10644e.m19969a(this.f23565Z, Float.NaN) ? abstractC1475v0.mo119T(this.f23565Z) : 0;
        return iMo92w < iMo119T ? iMo119T : iMo92w;
    }

    @Override // p042c2.InterfaceC1483y
    /* JADX INFO: renamed from: P */
    public final int mo3085P(AbstractC1475v0 abstractC1475v0, InterfaceC0032h0 interfaceC0032h0, int i11) {
        int iMo91d = interfaceC0032h0.mo91d(i11);
        int iMo119T = !C10644e.m19969a(this.f23564V1, Float.NaN) ? abstractC1475v0.mo119T(this.f23564V1) : 0;
        return iMo91d < iMo119T ? iMo119T : iMo91d;
    }

    @Override // p042c2.InterfaceC1483y
    /* JADX INFO: renamed from: e */
    public final InterfaceC0037j0 mo136e(InterfaceC0039k0 interfaceC0039k0, InterfaceC0032h0 interfaceC0032h0, long j11) {
        int iM19967j;
        int iM19966i = 0;
        if (C10644e.m19969a(this.f23565Z, Float.NaN) || C10640a.m19967j(j11) != 0) {
            iM19967j = C10640a.m19967j(j11);
        } else {
            iM19967j = interfaceC0039k0.mo119T(this.f23565Z);
            int iM19965h = C10640a.m19965h(j11);
            if (iM19967j > iM19965h) {
                iM19967j = iM19965h;
            }
            if (iM19967j < 0) {
                iM19967j = 0;
            }
        }
        int iM19965h2 = C10640a.m19965h(j11);
        if (C10644e.m19969a(this.f23564V1, Float.NaN) || C10640a.m19966i(j11) != 0) {
            iM19966i = C10640a.m19966i(j11);
        } else {
            int iMo119T = interfaceC0039k0.mo119T(this.f23564V1);
            int iM19964g = C10640a.m19964g(j11);
            if (iMo119T > iM19964g) {
                iMo119T = iM19964g;
            }
            if (iMo119T >= 0) {
                iM19966i = iMo119T;
            }
        }
        AbstractC0055s0 abstractC0055s0Mo94z = interfaceC0032h0.mo94z(AbstractC12324ba.m21846a(iM19967j, iM19965h2, iM19966i, C10640a.m19964g(j11)));
        return interfaceC0039k0.mo109U(abstractC0055s0Mo94z.f104a, abstractC0055s0Mo94z.f105b, C7340w.f30922a, new C0061v0(abstractC0055s0Mo94z, 4));
    }

    @Override // p042c2.InterfaceC1483y
    /* JADX INFO: renamed from: f0 */
    public final int mo3093f0(AbstractC1475v0 abstractC1475v0, InterfaceC0032h0 interfaceC0032h0, int i11) {
        int iMo90R = interfaceC0032h0.mo90R(i11);
        int iMo119T = !C10644e.m19969a(this.f23564V1, Float.NaN) ? abstractC1475v0.mo119T(this.f23564V1) : 0;
        return iMo90R < iMo119T ? iMo119T : iMo90R;
    }

    @Override // p042c2.InterfaceC1483y
    /* JADX INFO: renamed from: v */
    public final int mo3100v(AbstractC1475v0 abstractC1475v0, InterfaceC0032h0 interfaceC0032h0, int i11) {
        int iMo93x = interfaceC0032h0.mo93x(i11);
        int iMo119T = !C10644e.m19969a(this.f23565Z, Float.NaN) ? abstractC1475v0.mo119T(this.f23565Z) : 0;
        return iMo93x < iMo119T ? iMo119T : iMo93x;
    }
}
