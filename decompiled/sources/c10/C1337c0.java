package c10;

import b50.AbstractC1064d;
import o20.AbstractC7789a;
import p115e8.C4206c;
import p20.AbstractC8115e;
import p20.C8111a;

/* JADX INFO: renamed from: c10.c0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C1337c0 extends AbstractC1333b {

    /* JADX INFO: renamed from: b */
    public final C4206c f5485b;

    public C1337c0(C4206c c4206c) {
        super(false);
        this.f5485b = c4206c;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m3047a(int i11, int i12, byte[] bArr, byte[] bArr2, byte[] bArr3) {
        if (i11 == 0) {
            if (bArr == null) {
                throw new NullPointerException("'ctx' cannot be null");
            }
            if (bArr.length <= 255) {
                return AbstractC8115e.m17252x(bArr3, this.f5485b, bArr, (byte) 0, bArr2, i12);
            }
            throw new IllegalArgumentException("ctx");
        }
        if (i11 != 1) {
            throw new IllegalArgumentException("algorithm");
        }
        if (bArr == null) {
            throw new NullPointerException("'ctx' cannot be null");
        }
        if (bArr.length > 255) {
            throw new IllegalArgumentException("ctx");
        }
        if (64 == i12) {
            return AbstractC8115e.m17252x(bArr3, this.f5485b, bArr, (byte) 1, bArr2, 64);
        }
        throw new IllegalArgumentException("msgLen");
    }

    public final byte[] getEncoded() {
        byte[] bArr = new byte[57];
        AbstractC8115e.m17243o(this.f5485b, bArr, 0);
        return bArr;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C1337c0(byte[] bArr) {
        this(bArr, 0);
        if (bArr.length != 57) {
            throw new IllegalArgumentException("'buf' must have length 57");
        }
    }

    public C1337c0(byte[] bArr, int i11) {
        super(false);
        AbstractC1064d.m2636X(i11, 57, bArr);
        byte[] bArr2 = new byte[57];
        System.arraycopy(bArr, i11, bArr2, 0, 57);
        int[] iArr = AbstractC8115e.f34329q;
        C4206c c4206c = null;
        if ((bArr2[56] & 127) == 0) {
            int iM17234f = AbstractC8115e.m17234f(52, bArr2);
            int i12 = iArr[13] ^ iM17234f;
            int i13 = 12;
            while (true) {
                if (i13 <= 0) {
                    int iM17234f2 = AbstractC8115e.m17234f(0, bArr2);
                    if ((iM17234f == 0 && AbstractC1064d.m2651l(iM17234f2, 1) <= 0) || (i12 == 0 && AbstractC1064d.m2651l(iM17234f2, iArr[0] - 1) >= 0)) {
                        break;
                        break;
                    }
                    C8111a c8111a = new C8111a(2);
                    if (!AbstractC8115e.m17237i(bArr2, false, c8111a)) {
                        break;
                    }
                    int[] iArr2 = new int[32];
                    AbstractC7789a.m16506i(0, 0, c8111a.f34299a, iArr2);
                    AbstractC7789a.m16506i(0, 16, c8111a.f34300b, iArr2);
                    c4206c = new C4206c(25, iArr2);
                    break;
                }
                int iM17234f3 = AbstractC8115e.m17234f(i13 * 4, bArr2);
                if (i12 == 0 && AbstractC1064d.m2651l(iM17234f3, iArr[i13]) > 0) {
                    break;
                }
                iM17234f |= iM17234f3;
                i12 |= iM17234f3 ^ iArr[i13];
                i13--;
            }
        }
        if (c4206c != null) {
            this.f5485b = c4206c;
            return;
        }
        throw new IllegalArgumentException("invalid public key");
    }
}
