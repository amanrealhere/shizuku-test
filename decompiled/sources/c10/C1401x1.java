package c10;

import b50.AbstractC1064d;
import java.security.SecureRandom;
import o20.AbstractC7789a;
import p20.AbstractC8115e;
import p20.C8113c;

/* JADX INFO: renamed from: c10.x1 */
/* JADX INFO: loaded from: classes2.dex */
public final class C1401x1 extends AbstractC1333b {

    /* JADX INFO: renamed from: b */
    public final byte[] f5683b;

    public C1401x1(SecureRandom secureRandom) {
        super(true);
        byte[] bArr = new byte[56];
        this.f5683b = bArr;
        if (secureRandom == null) {
            throw new NullPointerException("'random' cannot be null");
        }
        if (bArr.length != 56) {
            throw new IllegalArgumentException("k");
        }
        secureRandom.nextBytes(bArr);
        if (bArr.length != 56) {
            throw new IllegalArgumentException("k");
        }
        bArr[0] = (byte) (bArr[0] & 252);
        bArr[55] = (byte) (bArr[55] | 128);
    }

    /* JADX INFO: renamed from: a */
    public final C1404y1 m3063a() {
        byte[] bArr = new byte[56];
        byte[] bArr2 = this.f5683b;
        AbstractC1064d.m2636X(0, 56, bArr2);
        AbstractC1064d.m2636X(0, 56, bArr);
        int[] iArr = new int[16];
        int[] iArr2 = new int[16];
        AbstractC1064d.m2636X(0, 56, bArr2);
        byte[] bArr3 = new byte[57];
        AbstractC8115e.m17222R(bArr2, bArr3);
        C8113c c8113c = new C8113c(1);
        AbstractC8115e.m17226V(bArr3, c8113c);
        int[] iArr3 = new int[16];
        int[] iArr4 = new int[16];
        int[] iArr5 = new int[16];
        int[] iArr6 = new int[16];
        AbstractC7789a.m16495O(c8113c.f34305a, iArr4);
        AbstractC7789a.m16495O(c8113c.f34306b, iArr5);
        AbstractC7789a.m16495O(c8113c.f34307c, iArr6);
        AbstractC7789a.m16486F(iArr4, iArr5, iArr3);
        AbstractC7789a.m16499b(iArr4, iArr5, iArr4);
        AbstractC7789a.m16486F(iArr4, iArr6, iArr4);
        AbstractC7789a.m16495O(iArr6, iArr6);
        AbstractC7789a.m16483C(39081, iArr3, iArr3);
        AbstractC7789a.m16497Q(iArr3, iArr6, iArr3);
        AbstractC7789a.m16499b(iArr3, iArr4, iArr3);
        AbstractC7789a.m16491K(1, iArr3);
        AbstractC7789a.m16491K(-1, iArr3);
        AbstractC7789a.m16491K(1, iArr5);
        AbstractC7789a.m16491K(-1, iArr5);
        AbstractC7789a.m16491K(1, iArr6);
        AbstractC7789a.m16491K(-1, iArr6);
        if ((AbstractC7789a.m16482B(iArr3) & (~AbstractC7789a.m16482B(iArr5)) & (~AbstractC7789a.m16482B(iArr6))) == 0) {
            throw new IllegalStateException();
        }
        AbstractC7789a.m16506i(0, 0, c8113c.f34305a, iArr);
        AbstractC7789a.m16506i(0, 0, c8113c.f34306b, iArr2);
        AbstractC7789a.m16523z(iArr, iArr);
        AbstractC7789a.m16486F(iArr, iArr2, iArr);
        AbstractC7789a.m16495O(iArr, iArr);
        AbstractC7789a.m16491K(1, iArr);
        AbstractC7789a.m16491K(-1, iArr);
        AbstractC7789a.m16516s(0, bArr, iArr);
        return new C1404y1(bArr, 0);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C1401x1(byte[] bArr) {
        this(bArr, 0);
        if (bArr.length == 56) {
            return;
        }
        throw new IllegalArgumentException("'buf' must have length 56");
    }

    public C1401x1(byte[] bArr, int i11) {
        super(true);
        byte[] bArr2 = new byte[56];
        this.f5683b = bArr2;
        System.arraycopy(bArr, 0, bArr2, 0, 56);
    }
}
