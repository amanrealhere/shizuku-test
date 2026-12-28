package c20;

import b50.AbstractC1064d;
import java.security.spec.AlgorithmParameterSpec;
import o10.InterfaceC7769a;

/* JADX INFO: renamed from: c20.e */
/* JADX INFO: loaded from: classes2.dex */
public final class C1493e implements AlgorithmParameterSpec {

    /* JADX INFO: renamed from: a */
    public final String f6009a;

    /* JADX INFO: renamed from: b */
    public final byte[] f6010b;

    /* JADX WARN: Code duplicated, block: B:4:0x000b  */
    public C1493e(String str, byte[] bArr) {
        if (str.equalsIgnoreCase("Ed25519")) {
            this.f6009a = "Ed25519";
        } else {
            if (!str.equalsIgnoreCase("Ed448")) {
                if (str.equals(InterfaceC7769a.f32526c.m18019E())) {
                    this.f6009a = "Ed25519";
                } else if (!str.equals(InterfaceC7769a.f32527d.m18019E())) {
                    throw new IllegalArgumentException("unrecognized curve name: ".concat(str));
                }
            }
            this.f6009a = "Ed448";
        }
        if (bArr != null && bArr.length > 255) {
            throw new IllegalArgumentException("context too long - must be at most 255 bytes");
        }
        this.f6010b = AbstractC1064d.m2647h(bArr);
    }
}
