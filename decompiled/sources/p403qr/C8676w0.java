package p403qr;

import java.nio.charset.StandardCharsets;
import p578y9.AbstractC12580pf;

/* JADX INFO: renamed from: qr.w0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C8676w0 extends AbstractC8608a1 {

    /* JADX INFO: renamed from: e */
    public final InterfaceC8679x0 f36479e;

    public C8676w0(String str, InterfaceC8679x0 interfaceC8679x0) {
        super(str, interfaceC8679x0, false);
        AbstractC12580pf.m22110g(!str.endsWith("-bin"), "ASCII header is named %s.  Only binary headers may end with %s", str, "-bin");
        AbstractC12580pf.m22112i(interfaceC8679x0, "marshaller");
        this.f36479e = interfaceC8679x0;
    }

    @Override // p403qr.AbstractC8608a1
    /* JADX INFO: renamed from: a */
    public final Object mo17681a(byte[] bArr) {
        return this.f36479e.mo17772g(new String(bArr, StandardCharsets.US_ASCII));
    }

    @Override // p403qr.AbstractC8608a1
    /* JADX INFO: renamed from: b */
    public final byte[] mo17682b(Object obj) {
        String strMo17767a = this.f36479e.mo17767a(obj);
        AbstractC12580pf.m22112i(strMo17767a, "null marshaller.toAsciiString()");
        return strMo17767a.getBytes(StandardCharsets.US_ASCII);
    }
}
