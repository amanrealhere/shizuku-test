package p163g0;

import com.google.protobuf.EnumC1814f0;
import p003a2.InterfaceC0032h0;
import p042c2.AbstractC1475v0;
import p494v2.C10640a;
import p578y9.AbstractC12324ba;
import p578y9.AbstractC12360da;

/* JADX INFO: renamed from: g0.i0 */
/* JADX INFO: loaded from: classes.dex */
public final class C4962i0 extends AbstractC4960h0 {

    /* JADX INFO: renamed from: V1 */
    public boolean f23491V1;

    /* JADX INFO: renamed from: Z */
    public EnumC4958g0 f23492Z;

    @Override // p163g0.AbstractC4960h0, p042c2.InterfaceC1483y
    /* JADX INFO: renamed from: G */
    public final int mo3083G(AbstractC1475v0 abstractC1475v0, InterfaceC0032h0 interfaceC0032h0, int i11) {
        return this.f23492Z == EnumC4958g0.Min ? interfaceC0032h0.mo92w(i11) : interfaceC0032h0.mo93x(i11);
    }

    @Override // p163g0.AbstractC4960h0, p042c2.InterfaceC1483y
    /* JADX INFO: renamed from: v */
    public final int mo3100v(AbstractC1475v0 abstractC1475v0, InterfaceC0032h0 interfaceC0032h0, int i11) {
        return this.f23492Z == EnumC4958g0.Min ? interfaceC0032h0.mo92w(i11) : interfaceC0032h0.mo93x(i11);
    }

    @Override // p163g0.AbstractC4960h0
    /* JADX INFO: renamed from: v0 */
    public final long mo12387v0(InterfaceC0032h0 interfaceC0032h0, long j11) {
        int iMo92w = this.f23492Z == EnumC4958g0.Min ? interfaceC0032h0.mo92w(C10640a.m19964g(j11)) : interfaceC0032h0.mo93x(C10640a.m19964g(j11));
        if (iMo92w < 0) {
            iMo92w = 0;
        }
        if (iMo92w >= 0) {
            return AbstractC12324ba.m21854i(iMo92w, iMo92w, 0, EnumC1814f0.EDITION_MAX_VALUE);
        }
        AbstractC12360da.m21885a("width(" + iMo92w + ") must be >= 0");
        throw null;
    }

    @Override // p163g0.AbstractC4960h0
    /* JADX INFO: renamed from: w0 */
    public final boolean mo12388w0() {
        return this.f23491V1;
    }
}
