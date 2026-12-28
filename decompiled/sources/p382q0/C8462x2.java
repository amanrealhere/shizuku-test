package p382q0;

import androidx.compose.material3.AbstractC0296a;
import androidx.room.C0637e1;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.AbstractC6405j;
import mu.C7340w;
import p003a2.AbstractC0055s0;
import p003a2.InterfaceC0032h0;
import p003a2.InterfaceC0037j0;
import p003a2.InterfaceC0039k0;
import p021ay.AbstractC0878d0;
import p040c0.C1271d;
import p042c2.InterfaceC1483y;
import p108e0.C4140p1;
import p134f0.C4462i;
import p135f1.AbstractC4518k;
import p437s0.AbstractC9377p;
import p494v2.C10640a;
import p578y9.AbstractC12324ba;
import p578y9.AbstractC12360da;

/* JADX INFO: renamed from: q0.x2 */
/* JADX INFO: loaded from: classes.dex */
public final class C8462x2 extends AbstractC4518k implements InterfaceC1483y {

    /* JADX INFO: renamed from: V1 */
    public boolean f35897V1;

    /* JADX INFO: renamed from: Z */
    public C4462i f35898Z;

    /* JADX INFO: renamed from: h2 */
    public boolean f35899h2;

    /* JADX INFO: renamed from: i2 */
    public C1271d f35900i2;

    /* JADX INFO: renamed from: j2 */
    public C1271d f35901j2;

    /* JADX INFO: renamed from: k2 */
    public float f35902k2;

    /* JADX INFO: renamed from: l2 */
    public float f35903l2;

    @Override // p042c2.InterfaceC1483y
    /* JADX INFO: renamed from: e */
    public final InterfaceC0037j0 mo136e(InterfaceC0039k0 interfaceC0039k0, InterfaceC0032h0 interfaceC0032h0, long j11) {
        float f11;
        boolean z9 = (interfaceC0032h0.mo91d(C10640a.m19965h(j11)) == 0 || interfaceC0032h0.mo93x(C10640a.m19964g(j11)) == 0) ? false : true;
        if (this.f35899h2) {
            f11 = AbstractC9377p.f38573i;
        } else {
            f11 = (z9 || this.f35897V1) ? AbstractC0296a.f1384a : AbstractC0296a.f1385b;
        }
        float fMo118N = interfaceC0039k0.mo118N(f11);
        C1271d c1271d = this.f35901j2;
        int iFloatValue = (int) (c1271d != null ? ((Number) c1271d.m3001d()).floatValue() : fMo118N);
        Continuation continuation = null;
        if (iFloatValue < 0 || iFloatValue < 0) {
            AbstractC12360da.m21885a("width(" + iFloatValue + ") and height(" + iFloatValue + ") must be >= 0");
            throw null;
        }
        AbstractC0055s0 abstractC0055s0Mo94z = interfaceC0032h0.mo94z(AbstractC12324ba.m21854i(iFloatValue, iFloatValue, iFloatValue, iFloatValue));
        float fMo118N2 = interfaceC0039k0.mo118N((AbstractC0296a.f1387d - interfaceC0039k0.mo116E(fMo118N)) / 2.0f);
        float fMo118N3 = interfaceC0039k0.mo118N((AbstractC0296a.f1386c - AbstractC0296a.f1384a) - AbstractC0296a.f1388e);
        boolean z11 = this.f35899h2;
        if (z11 && this.f35897V1) {
            fMo118N2 = fMo118N3 - interfaceC0039k0.mo118N(AbstractC9377p.f38580p);
        } else if (z11 && !this.f35897V1) {
            fMo118N2 = interfaceC0039k0.mo118N(AbstractC9377p.f38580p);
        } else if (this.f35897V1) {
            fMo118N2 = fMo118N3;
        }
        C1271d c1271d2 = this.f35901j2;
        if (!AbstractC6405j.m14273a(c1271d2 != null ? (Float) c1271d2.f5273e.getValue() : null, fMo118N)) {
            AbstractC0878d0.m2345C(m11933j0(), null, null, new C8458w2(this, fMo118N, continuation, 0), 3);
        }
        C1271d c1271d3 = this.f35900i2;
        if (!AbstractC6405j.m14273a(c1271d3 != null ? (Float) c1271d3.f5273e.getValue() : null, fMo118N2)) {
            AbstractC0878d0.m2345C(m11933j0(), null, null, new C8458w2(this, fMo118N2, continuation, 1), 3);
        }
        if (Float.isNaN(this.f35903l2) && Float.isNaN(this.f35902k2)) {
            this.f35903l2 = fMo118N;
            this.f35902k2 = fMo118N2;
        }
        return interfaceC0039k0.mo109U(iFloatValue, iFloatValue, C7340w.f30922a, new C4140p1(abstractC0055s0Mo94z, this, fMo118N2));
    }

    @Override // p135f1.AbstractC4518k
    /* JADX INFO: renamed from: k0 */
    public final boolean mo114k0() {
        return false;
    }

    @Override // p135f1.AbstractC4518k
    /* JADX INFO: renamed from: n0 */
    public final void mo3097n0() {
        AbstractC0878d0.m2345C(m11933j0(), null, null, new C0637e1(this, null, 5), 3);
    }
}
