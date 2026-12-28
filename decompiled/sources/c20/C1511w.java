package c20;

import b50.AbstractC1064d;
import b50.AbstractC1071k;
import java.security.spec.EncodedKeySpec;

/* JADX INFO: renamed from: c20.w */
/* JADX INFO: loaded from: classes2.dex */
public final class C1511w extends EncodedKeySpec {

    /* JADX INFO: renamed from: b */
    public static final String[] f6063b = {"ssh-rsa", "ssh-ed25519", "ssh-dss"};

    /* JADX INFO: renamed from: a */
    public final String f6064a;

    public C1511w(byte[] bArr) {
        super(bArr);
        int i11 = (((bArr[0] & 255) << 24) | ((bArr[1] & 255) << 16) | ((bArr[2] & 255) << 8) | (bArr[3] & 255)) + 4;
        if (i11 >= bArr.length) {
            throw new IllegalArgumentException("invalid public key blob: type field longer than blob");
        }
        String strM2673a = AbstractC1071k.m2673a(AbstractC1064d.m2659t(4, i11, bArr));
        this.f6064a = strM2673a;
        if (strM2673a.startsWith("ecdsa")) {
            return;
        }
        for (int i12 = 0; i12 < 3; i12++) {
            if (f6063b[i12].equals(this.f6064a)) {
                return;
            }
        }
        throw new IllegalArgumentException("unrecognised public key type " + this.f6064a);
    }

    @Override // java.security.spec.EncodedKeySpec
    public final String getFormat() {
        return "OpenSSH";
    }
}
