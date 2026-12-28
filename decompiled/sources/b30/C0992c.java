package b30;

import a30.AbstractC0084a;
import b50.AbstractC1064d;

/* JADX INFO: renamed from: b30.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C0992c extends AbstractC0084a {

    /* JADX INFO: renamed from: c */
    public final byte[] f4131c;

    public C0992c(C0990a c0990a, byte[] bArr, int i11) {
        super((Object) c0990a, false);
        int i12 = 10 - c0990a.f4129b;
        if (i11 != ((1 >> i12) * 842) + ((2 >> i12) * 574) + 450) {
            throw new IllegalArgumentException("'len' does not match public key size");
        }
        this.f4131c = AbstractC1064d.m2659t(0, i11, bArr);
    }
}
