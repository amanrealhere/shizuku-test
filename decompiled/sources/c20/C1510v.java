package c20;

import java.security.spec.EncodedKeySpec;

/* JADX INFO: renamed from: c20.v */
/* JADX INFO: loaded from: classes2.dex */
public final class C1510v extends EncodedKeySpec {

    /* JADX INFO: renamed from: a */
    public final String f6062a;

    public C1510v(byte[] bArr) {
        String str;
        super(bArr);
        byte b9 = bArr[0];
        if (b9 == 48) {
            str = "ASN.1";
        } else {
            if (b9 != 111) {
                throw new IllegalArgumentException("unknown byte encoding");
            }
            str = "OpenSSH";
        }
        this.f6062a = str;
    }

    @Override // java.security.spec.EncodedKeySpec
    public final String getFormat() {
        return this.f6062a;
    }
}
