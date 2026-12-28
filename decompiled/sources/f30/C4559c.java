package f30;

import a30.AbstractC0084a;
import b50.AbstractC1064d;
import l00.C6489h0;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: f30.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C4559c extends AbstractC0084a {

    /* JADX INFO: renamed from: c */
    public final byte[] f22452c;

    /* JADX INFO: renamed from: d */
    public final byte[] f22453d;

    public C4559c(C4557a c4557a, byte[] bArr) {
        int i11;
        char c11;
        super((Object) c4557a, false);
        int i12 = c4557a.f22441a;
        new C6489h0(256);
        if (i12 != 2) {
            if (i12 == 3) {
                i11 = 6;
            } else {
                if (i12 != 5) {
                    throw new IllegalArgumentException(AbstractC8471a.m17546g(i12, "The mode ", "is not supported by Crystals Dilithium!"));
                }
                i11 = 8;
            }
            c11 = 0;
        } else {
            i11 = 4;
            c11 = 0;
        }
        new C4561e(0);
        int i13 = (i11 * 320) + 32;
        if (c11 != 0 && c11 != 0) {
            throw new RuntimeException("Wrong Dilithium Gamma1!");
        }
        if (bArr.length != i13) {
            throw new IllegalArgumentException("'encoding' has invalid length");
        }
        this.f22452c = AbstractC1064d.m2659t(0, 32, bArr);
        this.f22453d = AbstractC1064d.m2659t(32, bArr.length, bArr);
    }

    public C4559c(C4557a c4557a, byte[] bArr, byte[] bArr2) {
        super((Object) c4557a, false);
        if (bArr == null) {
            throw new NullPointerException("rho cannot be null");
        }
        if (bArr2 == null) {
            throw new NullPointerException("t1 cannot be null");
        }
        this.f22452c = AbstractC1064d.m2647h(bArr);
        this.f22453d = AbstractC1064d.m2647h(bArr2);
    }
}
