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

/* JADX INFO: renamed from: g0.v0 */
/* JADX INFO: loaded from: classes.dex */
public final class C4988v0 extends AbstractC4518k implements InterfaceC1483y {

    /* JADX INFO: renamed from: V1 */
    public float f23555V1;

    /* JADX INFO: renamed from: Z */
    public float f23556Z;

    /* JADX INFO: renamed from: h2 */
    public float f23557h2;

    /* JADX INFO: renamed from: i2 */
    public float f23558i2;

    /* JADX INFO: renamed from: j2 */
    public boolean f23559j2;

    @Override // p042c2.InterfaceC1483y
    /* JADX INFO: renamed from: G */
    public final int mo3083G(AbstractC1475v0 abstractC1475v0, InterfaceC0032h0 interfaceC0032h0, int i11) {
        long jM12411v0 = m12411v0(abstractC1475v0);
        return C10640a.m19963f(jM12411v0) ? C10640a.m19965h(jM12411v0) : AbstractC12324ba.m21853h(interfaceC0032h0.mo92w(i11), jM12411v0);
    }

    @Override // p042c2.InterfaceC1483y
    /* JADX INFO: renamed from: P */
    public final int mo3085P(AbstractC1475v0 abstractC1475v0, InterfaceC0032h0 interfaceC0032h0, int i11) {
        long jM12411v0 = m12411v0(abstractC1475v0);
        return C10640a.m19962e(jM12411v0) ? C10640a.m19964g(jM12411v0) : AbstractC12324ba.m21852g(interfaceC0032h0.mo91d(i11), jM12411v0);
    }

    @Override // p042c2.InterfaceC1483y
    /* JADX INFO: renamed from: e */
    public final InterfaceC0037j0 mo136e(InterfaceC0039k0 interfaceC0039k0, InterfaceC0032h0 interfaceC0032h0, long j11) {
        int iM19967j;
        int iM19965h;
        int iM19966i;
        int iM19964g;
        long jM21846a;
        long jM12411v0 = m12411v0(interfaceC0039k0);
        if (this.f23559j2) {
            jM21846a = AbstractC12324ba.m21851f(j11, jM12411v0);
        } else {
            if (C10644e.m19969a(this.f23556Z, Float.NaN)) {
                iM19967j = C10640a.m19967j(j11);
                int iM19965h2 = C10640a.m19965h(jM12411v0);
                if (iM19967j > iM19965h2) {
                    iM19967j = iM19965h2;
                }
            } else {
                iM19967j = C10640a.m19967j(jM12411v0);
            }
            if (C10644e.m19969a(this.f23557h2, Float.NaN)) {
                iM19965h = C10640a.m19965h(j11);
                int iM19967j2 = C10640a.m19967j(jM12411v0);
                if (iM19965h < iM19967j2) {
                    iM19965h = iM19967j2;
                }
            } else {
                iM19965h = C10640a.m19965h(jM12411v0);
            }
            if (C10644e.m19969a(this.f23555V1, Float.NaN)) {
                iM19966i = C10640a.m19966i(j11);
                int iM19964g2 = C10640a.m19964g(jM12411v0);
                if (iM19966i > iM19964g2) {
                    iM19966i = iM19964g2;
                }
            } else {
                iM19966i = C10640a.m19966i(jM12411v0);
            }
            if (C10644e.m19969a(this.f23558i2, Float.NaN)) {
                iM19964g = C10640a.m19964g(j11);
                int iM19966i2 = C10640a.m19966i(jM12411v0);
                if (iM19964g < iM19966i2) {
                    iM19964g = iM19966i2;
                }
            } else {
                iM19964g = C10640a.m19964g(jM12411v0);
            }
            jM21846a = AbstractC12324ba.m21846a(iM19967j, iM19965h, iM19966i, iM19964g);
        }
        AbstractC0055s0 abstractC0055s0Mo94z = interfaceC0032h0.mo94z(jM21846a);
        return interfaceC0039k0.mo109U(abstractC0055s0Mo94z.f104a, abstractC0055s0Mo94z.f105b, C7340w.f30922a, new C0061v0(abstractC0055s0Mo94z, 3));
    }

    @Override // p042c2.InterfaceC1483y
    /* JADX INFO: renamed from: f0 */
    public final int mo3093f0(AbstractC1475v0 abstractC1475v0, InterfaceC0032h0 interfaceC0032h0, int i11) {
        long jM12411v0 = m12411v0(abstractC1475v0);
        return C10640a.m19962e(jM12411v0) ? C10640a.m19964g(jM12411v0) : AbstractC12324ba.m21852g(interfaceC0032h0.mo90R(i11), jM12411v0);
    }

    @Override // p042c2.InterfaceC1483y
    /* JADX INFO: renamed from: v */
    public final int mo3100v(AbstractC1475v0 abstractC1475v0, InterfaceC0032h0 interfaceC0032h0, int i11) {
        long jM12411v0 = m12411v0(abstractC1475v0);
        return C10640a.m19963f(jM12411v0) ? C10640a.m19965h(jM12411v0) : AbstractC12324ba.m21853h(interfaceC0032h0.mo93x(i11), jM12411v0);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0043  */
    /* JADX INFO: renamed from: v0 */
    public final long m12411v0(InterfaceC0039k0 interfaceC0039k0) {
        int iMo119T;
        int iMo119T2;
        int iMo119T3;
        int i11 = 0;
        if (C10644e.m19969a(this.f23557h2, Float.NaN)) {
            iMo119T = Integer.MAX_VALUE;
        } else {
            iMo119T = interfaceC0039k0.mo119T(this.f23557h2);
            if (iMo119T < 0) {
                iMo119T = 0;
            }
        }
        if (C10644e.m19969a(this.f23558i2, Float.NaN)) {
            iMo119T2 = Integer.MAX_VALUE;
        } else {
            iMo119T2 = interfaceC0039k0.mo119T(this.f23558i2);
            if (iMo119T2 < 0) {
                iMo119T2 = 0;
            }
        }
        if (C10644e.m19969a(this.f23556Z, Float.NaN)) {
            iMo119T3 = 0;
        } else {
            iMo119T3 = interfaceC0039k0.mo119T(this.f23556Z);
            if (iMo119T3 > iMo119T) {
                iMo119T3 = iMo119T;
            }
            if (iMo119T3 < 0) {
                iMo119T3 = 0;
            }
            if (iMo119T3 == Integer.MAX_VALUE) {
                iMo119T3 = 0;
            }
        }
        if (!C10644e.m19969a(this.f23555V1, Float.NaN)) {
            int iMo119T4 = interfaceC0039k0.mo119T(this.f23555V1);
            if (iMo119T4 > iMo119T2) {
                iMo119T4 = iMo119T2;
            }
            if (iMo119T4 < 0) {
                iMo119T4 = 0;
            }
            if (iMo119T4 != Integer.MAX_VALUE) {
                i11 = iMo119T4;
            }
        }
        return AbstractC12324ba.m21846a(iMo119T3, iMo119T, i11, iMo119T2);
    }
}
