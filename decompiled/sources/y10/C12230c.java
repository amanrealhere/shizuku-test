package y10;

import b50.AbstractC1064d;
import f00.C4469b;
import f00.C4500s;
import f00.C4501t;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.security.PublicKey;
import p410qz.C8737a1;
import p410qz.C8738b;
import p410qz.C8756h;
import p410qz.C8778o0;
import p410qz.C8805x0;
import sz.C9593e;
import sz.InterfaceC9589a;

/* JADX INFO: renamed from: y10.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C12230c implements PublicKey {

    /* JADX INFO: renamed from: a */
    public final C4500s f46410a;

    /* JADX INFO: renamed from: b */
    public final C4469b f46411b;

    /* JADX INFO: renamed from: c */
    public final byte[] f46412c;

    public C12230c(C9593e c9593e) {
        C4500s c4500s = c9593e.f39639a.m11923r()[0];
        C4469b c4469b = c9593e.f39640b;
        byte[] bArrM2647h = AbstractC1064d.m2647h(c9593e.f39641c);
        this.f46410a = c4500s;
        this.f46411b = c4469b;
        this.f46412c = AbstractC1064d.m2647h(bArrM2647h);
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        return "ExternalKey";
    }

    @Override // java.security.Key
    public final byte[] getEncoded() {
        try {
            C4469b c4469b = new C4469b(InterfaceC9589a.f39388M0);
            C4500s c4500s = this.f46410a;
            C4469b c4469b2 = this.f46411b;
            byte[] bArr = this.f46412c;
            C4501t c4501t = new C4501t(c4500s);
            byte[] bArrM2647h = AbstractC1064d.m2647h(bArr);
            C8756h c8756h = new C8756h();
            c8756h.m17969a(c4501t);
            c8756h.m17969a(c4469b2);
            c8756h.m17969a(new C8805x0(bArrM2647h));
            C8737a1 c8737a1 = new C8737a1(c8756h);
            c8737a1.f36616c = -1;
            int iMo17942v = c8737a1.mo17942v(true) + 1;
            byte[] bArr2 = new byte[iMo17942v];
            C8738b c8738b = new C8738b(bArr2);
            c8737a1.m18031t(c8738b, "DER");
            if (c8738b.f36618b != iMo17942v) {
                throw new IllegalStateException("encoded length did not match actual encoding");
            }
            C8778o0 c8778o0 = new C8778o0(bArr2);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            C8737a1 c8737a2 = new C8737a1(c4469b, c8778o0);
            c8737a2.f36616c = -1;
            c8737a2.m18031t(byteArrayOutputStream, "DER");
            return byteArrayOutputStream.toByteArray();
        } catch (IOException e2) {
            throw AbstractC1064d.m2614B(e2, "unable to encode composite key");
        }
    }

    @Override // java.security.Key
    public final String getFormat() {
        return "X.509";
    }
}
