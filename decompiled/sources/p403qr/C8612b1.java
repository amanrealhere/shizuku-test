package p403qr;

import p578y9.AbstractC12580pf;

/* JADX INFO: renamed from: qr.b1 */
/* JADX INFO: loaded from: classes2.dex */
public final class C8612b1 extends AbstractC8608a1 {

    /* JADX INFO: renamed from: e */
    public final InterfaceC8616c1 f36312e;

    public C8612b1(String str, boolean z9, InterfaceC8616c1 interfaceC8616c1) {
        super(str, interfaceC8616c1, z9);
        AbstractC12580pf.m22110g(!str.endsWith("-bin"), "ASCII header is named %s.  Only binary headers may end with %s", str, "-bin");
        this.f36312e = interfaceC8616c1;
    }

    @Override // p403qr.AbstractC8608a1
    /* JADX INFO: renamed from: a */
    public final Object mo17681a(byte[] bArr) {
        return this.f36312e.mo17689j(bArr);
    }

    @Override // p403qr.AbstractC8608a1
    /* JADX INFO: renamed from: b */
    public final byte[] mo17682b(Object obj) {
        byte[] bArrMo17688a = this.f36312e.mo17688a(obj);
        AbstractC12580pf.m22112i(bArrMo17688a, "null marshaller.toAsciiString()");
        return bArrMo17688a;
    }
}
