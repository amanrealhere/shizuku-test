package r00;

import b50.AbstractC1064d;
import b50.AbstractC1071k;
import c10.C1379q0;
import h00.InterfaceC5263v;
import l00.C6479c0;
import l00.C6481d0;
import l00.C6485f0;
import q00.C8483m;

/* JADX INFO: renamed from: r00.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C8820c {

    /* JADX INFO: renamed from: c */
    public static final byte[] f36779c = AbstractC1071k.m2676d("HPKE-v1");

    /* JADX INFO: renamed from: a */
    public final C8483m f36780a;

    /* JADX INFO: renamed from: b */
    public final int f36781b;

    public C8820c(short s5) {
        InterfaceC5263v c6479c0;
        if (s5 == 1) {
            c6479c0 = new C6479c0();
        } else if (s5 == 2) {
            c6479c0 = new C6481d0();
        } else {
            if (s5 != 3) {
                throw new IllegalArgumentException("invalid kdf id");
            }
            c6479c0 = new C6485f0();
        }
        this.f36780a = new C8483m(c6479c0);
        this.f36781b = c6479c0.mo11228i();
    }

    /* JADX INFO: renamed from: a */
    public final byte[] m18067a(int i11, String str, byte[] bArr, byte[] bArr2, byte[] bArr3) {
        if (i11 > 65536) {
            throw new IllegalArgumentException("Expand length cannot be larger than 2^16");
        }
        byte[] bArr4 = new byte[2];
        AbstractC1064d.m2634V((short) i11, bArr4, 0);
        C1379q0 c1379q0 = new C1379q0(bArr, true, null, AbstractC1064d.m2652m(AbstractC1064d.m2654o(bArr4, f36779c, bArr2, AbstractC1071k.m2676d(str)), bArr3));
        C8483m c8483m = this.f36780a;
        c8483m.mo535f(c1379q0);
        byte[] bArr5 = new byte[i11];
        c8483m.mo537h(i11, bArr5);
        return bArr5;
    }

    /* JADX INFO: renamed from: b */
    public final byte[] m18068b(byte[] bArr, byte[] bArr2, String str, byte[] bArr3) {
        if (bArr == null) {
            bArr = new byte[this.f36781b];
        }
        return this.f36780a.m17599b(bArr, AbstractC1064d.m2654o(f36779c, bArr2, AbstractC1071k.m2676d(str), bArr3));
    }
}
