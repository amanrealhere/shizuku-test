package p163g0;

import com.google.protobuf.EnumC1814f0;
import p003a2.InterfaceC0032h0;
import p042c2.AbstractC1475v0;
import p494v2.C10640a;
import p578y9.AbstractC12324ba;
import p578y9.AbstractC12360da;

/* JADX INFO: renamed from: g0.f0 */
/* JADX INFO: loaded from: classes.dex */
public final class C4956f0 extends AbstractC4960h0 {

    /* JADX INFO: renamed from: V1 */
    public boolean f23483V1;

    /* JADX INFO: renamed from: Z */
    public EnumC4958g0 f23484Z;

    @Override // p163g0.AbstractC4960h0, p042c2.InterfaceC1483y
    /* JADX INFO: renamed from: P */
    public final int mo3085P(AbstractC1475v0 abstractC1475v0, InterfaceC0032h0 interfaceC0032h0, int i11) {
        return this.f23484Z == EnumC4958g0.Min ? interfaceC0032h0.mo90R(i11) : interfaceC0032h0.mo91d(i11);
    }

    @Override // p163g0.AbstractC4960h0, p042c2.InterfaceC1483y
    /* JADX INFO: renamed from: f0 */
    public final int mo3093f0(AbstractC1475v0 abstractC1475v0, InterfaceC0032h0 interfaceC0032h0, int i11) {
        return this.f23484Z == EnumC4958g0.Min ? interfaceC0032h0.mo90R(i11) : interfaceC0032h0.mo91d(i11);
    }

    @Override // p163g0.AbstractC4960h0
    /* JADX INFO: renamed from: v0 */
    public final long mo12387v0(InterfaceC0032h0 interfaceC0032h0, long j11) {
        int iMo90R = this.f23484Z == EnumC4958g0.Min ? interfaceC0032h0.mo90R(C10640a.m19965h(j11)) : interfaceC0032h0.mo91d(C10640a.m19965h(j11));
        if (iMo90R < 0) {
            iMo90R = 0;
        }
        if (iMo90R >= 0) {
            return AbstractC12324ba.m21854i(0, EnumC1814f0.EDITION_MAX_VALUE, iMo90R, iMo90R);
        }
        AbstractC12360da.m21885a("height(" + iMo90R + ") must be >= 0");
        throw null;
    }

    @Override // p163g0.AbstractC4960h0
    /* JADX INFO: renamed from: w0 */
    public final boolean mo12388w0() {
        return this.f23483V1;
    }
}
