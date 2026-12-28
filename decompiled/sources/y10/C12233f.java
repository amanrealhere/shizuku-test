package y10;

import h00.AbstractC5233d0;
import javax.crypto.SecretKey;

/* JADX INFO: renamed from: y10.f */
/* JADX INFO: loaded from: classes2.dex */
public class C12233f implements SecretKey {

    /* JADX INFO: renamed from: a */
    public final char[] f46417a;

    /* JADX INFO: renamed from: b */
    public final boolean f46418b;

    public C12233f(char[] cArr, boolean z9) {
        cArr = cArr == null ? new char[0] : cArr;
        char[] cArr2 = new char[cArr.length];
        this.f46417a = cArr2;
        this.f46418b = z9;
        System.arraycopy(cArr, 0, cArr2, 0, cArr.length);
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        return "PKCS12";
    }

    @Override // java.security.Key
    public final byte[] getEncoded() {
        boolean z9 = this.f46418b;
        char[] cArr = this.f46417a;
        return (z9 && cArr.length == 0) ? new byte[2] : AbstractC5233d0.m12684a(cArr);
    }

    @Override // java.security.Key
    public final String getFormat() {
        return "PKCS12";
    }
}
