package b30;

import a30.AbstractC0084a;
import b50.AbstractC1064d;

/* JADX INFO: renamed from: b30.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C0991b extends AbstractC0084a {

    /* JADX INFO: renamed from: c */
    public final byte[] f4130c;

    public C0991b(C0990a c0990a, byte[] bArr, int i11) {
        super((Object) c0990a, true);
        if (i11 != (11 << (c0990a.f4129b - 5)) + 8) {
            throw new IllegalArgumentException("'len' does not match private key size");
        }
        this.f4130c = AbstractC1064d.m2659t(0, i11, bArr);
    }
}
