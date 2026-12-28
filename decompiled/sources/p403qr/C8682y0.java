package p403qr;

import p578y9.AbstractC12580pf;

/* JADX INFO: renamed from: qr.y0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C8682y0 extends AbstractC8608a1 {

    /* JADX INFO: renamed from: e */
    public final InterfaceC8685z0 f36487e;

    public C8682y0(String str, InterfaceC8685z0 interfaceC8685z0) {
        super(str, interfaceC8685z0, false);
        AbstractC12580pf.m22110g(str.endsWith("-bin"), "Binary header is named %s. It must end with %s", str, "-bin");
        AbstractC12580pf.m22108e(str.length() > 4, "empty key name");
        AbstractC12580pf.m22112i(interfaceC8685z0, "marshaller is null");
        this.f36487e = interfaceC8685z0;
    }

    @Override // p403qr.AbstractC8608a1
    /* JADX INFO: renamed from: a */
    public final Object mo17681a(byte[] bArr) {
        return this.f36487e.mo17775n(bArr);
    }

    @Override // p403qr.AbstractC8608a1
    /* JADX INFO: renamed from: b */
    public final byte[] mo17682b(Object obj) {
        byte[] bArrMo17768c = this.f36487e.mo17768c(obj);
        AbstractC12580pf.m22112i(bArrMo17768c, "null marshaller.toBytes()");
        return bArrMo17768c;
    }
}
