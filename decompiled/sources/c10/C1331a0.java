package c10;

import b50.AbstractC1064d;
import com.google.protobuf.EnumC1814f0;
import o20.AbstractC7789a;
import p20.AbstractC8115e;
import p20.C8111a;
import p20.C8114d;

/* JADX INFO: renamed from: c10.a0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C1331a0 extends AbstractC1333b {

    /* JADX INFO: renamed from: b */
    public final C8114d f5468b;

    public C1331a0(C8114d c8114d) {
        super(false);
        this.f5468b = c8114d;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m3043a(int i11, int i12, byte[] bArr, byte[] bArr2, byte[] bArr3) {
        if (i11 == 0) {
            if (bArr == null) {
                return AbstractC8115e.m17253y(bArr3, this.f5468b, null, (byte) 0, bArr2, i12);
            }
            throw new IllegalArgumentException("ctx");
        }
        if (i11 == 1) {
            if (bArr == null) {
                throw new NullPointerException("'ctx' cannot be null");
            }
            if (bArr.length <= 255) {
                return AbstractC8115e.m17253y(bArr3, this.f5468b, bArr, (byte) 0, bArr2, i12);
            }
            throw new IllegalArgumentException("ctx");
        }
        if (i11 != 2) {
            throw new IllegalArgumentException("algorithm");
        }
        if (bArr == null) {
            throw new NullPointerException("'ctx' cannot be null");
        }
        if (bArr.length > 255) {
            throw new IllegalArgumentException("ctx");
        }
        if (64 == i12) {
            return AbstractC8115e.m17253y(bArr3, this.f5468b, bArr, (byte) 1, bArr2, 64);
        }
        throw new IllegalArgumentException("msgLen");
    }

    public final byte[] getEncoded() {
        byte[] bArr = new byte[32];
        AbstractC8115e.m17244p(this.f5468b, bArr, 0);
        return bArr;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C1331a0(byte[] bArr) {
        this(bArr, 0);
        if (bArr.length != 32) {
            throw new IllegalArgumentException("'buf' must have length 32");
        }
    }

    public C1331a0(byte[] bArr, int i11) {
        boolean z9;
        super(false);
        AbstractC1064d.m2636X(i11, 32, bArr);
        byte[] bArr2 = new byte[32];
        System.arraycopy(bArr, i11, bArr2, 0, 32);
        int iM17234f = AbstractC8115e.m17234f(28, bArr2) & EnumC1814f0.EDITION_MAX_VALUE;
        int[] iArr = AbstractC8115e.f34314b;
        int i12 = iArr[7] ^ iM17234f;
        int[] iArr2 = AbstractC8115e.f34315c;
        int i13 = iArr2[7] ^ iM17234f;
        int[] iArr3 = AbstractC8115e.f34316d;
        int i14 = iArr3[7] ^ iM17234f;
        for (int i15 = 6; i15 > 0; i15--) {
            int iM17234f2 = AbstractC8115e.m17234f(i15 * 4, bArr2);
            iM17234f |= iM17234f2;
            i12 |= iArr[i15] ^ iM17234f2;
            i13 |= iArr2[i15] ^ iM17234f2;
            i14 |= iM17234f2 ^ iArr3[i15];
        }
        int iM17234f3 = AbstractC8115e.m17234f(0, bArr2);
        if ((iM17234f != 0 || AbstractC1064d.m2651l(iM17234f3, 1) > 0) && (i12 != 0 || AbstractC1064d.m2651l(iM17234f3, iArr[0] - 1) < 0)) {
            z9 = (((iArr2[0] ^ iM17234f3) | i13) != 0) & (((iArr3[0] ^ iM17234f3) | i14) != 0);
        } else {
            z9 = false;
        }
        C8114d c8114d = null;
        if (z9) {
            C8111a c8111a = new C8111a(0);
            if (AbstractC8115e.m17236h(bArr2, false, c8111a)) {
                int[] iArr4 = new int[20];
                AbstractC7789a.m16505h(0, 0, c8111a.f34299a, iArr4);
                AbstractC7789a.m16505h(0, 10, c8111a.f34300b, iArr4);
                c8114d = new C8114d(0, iArr4);
            }
        }
        if (c8114d != null) {
            this.f5468b = c8114d;
            return;
        }
        throw new IllegalArgumentException("invalid public key");
    }
}
