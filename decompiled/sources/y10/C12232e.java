package y10;

import h00.EnumC5241h0;
import javax.crypto.SecretKey;

/* JADX INFO: renamed from: y10.e */
/* JADX INFO: loaded from: classes2.dex */
public class C12232e implements SecretKey {

    /* JADX INFO: renamed from: a */
    public final char[] f46415a;

    /* JADX INFO: renamed from: b */
    public final EnumC5241h0 f46416b;

    public C12232e(char[] cArr, EnumC5241h0 enumC5241h0) {
        this.f46415a = cArr == null ? null : (char[]) cArr.clone();
        this.f46416b = enumC5241h0;
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        return "PBKDF2";
    }

    @Override // java.security.Key
    public final byte[] getEncoded() {
        return this.f46416b.mo12710a(this.f46415a);
    }

    @Override // java.security.Key
    public final String getFormat() {
        return this.f46416b.mo12711b();
    }
}
