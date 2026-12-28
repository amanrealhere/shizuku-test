package p163g0;

import mu.C7340w;
import p003a2.AbstractC0055s0;
import p003a2.InterfaceC0032h0;
import p003a2.InterfaceC0037j0;
import p003a2.InterfaceC0039k0;
import p040c0.C1265a;
import p042c2.InterfaceC1483y;
import p135f1.AbstractC4518k;
import p578y9.AbstractC12324ba;

/* JADX INFO: renamed from: g0.l0 */
/* JADX INFO: loaded from: classes.dex */
public final class C4968l0 extends AbstractC4518k implements InterfaceC1483y {

    /* JADX INFO: renamed from: V1 */
    public float f23505V1;

    /* JADX INFO: renamed from: Z */
    public float f23506Z;

    /* JADX INFO: renamed from: h2 */
    public float f23507h2;

    /* JADX INFO: renamed from: i2 */
    public float f23508i2;

    /* JADX INFO: renamed from: j2 */
    public boolean f23509j2;

    @Override // p042c2.InterfaceC1483y
    /* JADX INFO: renamed from: e */
    public final InterfaceC0037j0 mo136e(InterfaceC0039k0 interfaceC0039k0, InterfaceC0032h0 interfaceC0032h0, long j11) {
        int iMo119T = interfaceC0039k0.mo119T(this.f23507h2) + interfaceC0039k0.mo119T(this.f23506Z);
        int iMo119T2 = interfaceC0039k0.mo119T(this.f23508i2) + interfaceC0039k0.mo119T(this.f23505V1);
        AbstractC0055s0 abstractC0055s0Mo94z = interfaceC0032h0.mo94z(AbstractC12324ba.m21855j(-iMo119T, j11, -iMo119T2));
        return interfaceC0039k0.mo109U(AbstractC12324ba.m21853h(abstractC0055s0Mo94z.f104a + iMo119T, j11), AbstractC12324ba.m21852g(abstractC0055s0Mo94z.f105b + iMo119T2, j11), C7340w.f30922a, new C1265a(this, abstractC0055s0Mo94z, interfaceC0039k0, 3));
    }
}
