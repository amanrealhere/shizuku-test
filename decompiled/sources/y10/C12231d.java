package y10;

import h00.EnumC5241h0;
import javax.crypto.SecretKey;

/* JADX INFO: renamed from: y10.d */
/* JADX INFO: loaded from: classes2.dex */
public class C12231d implements SecretKey {

    /* JADX INFO: renamed from: a */
    public final char[] f46413a;

    /* JADX INFO: renamed from: b */
    public final EnumC5241h0 f46414b;

    public C12231d(char[] cArr, EnumC5241h0 enumC5241h0) {
        char[] cArr2 = new char[cArr.length];
        this.f46413a = cArr2;
        this.f46414b = enumC5241h0;
        System.arraycopy(cArr, 0, cArr2, 0, cArr.length);
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        return "PBKDF1";
    }

    @Override // java.security.Key
    public final byte[] getEncoded() {
        return this.f46414b.mo12710a(this.f46413a);
    }

    @Override // java.security.Key
    public final String getFormat() {
        return this.f46414b.mo12711b();
    }
}
