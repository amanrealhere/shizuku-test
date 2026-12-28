package c10;

import b50.AbstractC1064d;
import java.security.SecureRandom;
import o20.AbstractC7789a;
import p010a9.C0179d;
import p20.AbstractC8115e;

/* JADX INFO: renamed from: c10.v1 */
/* JADX INFO: loaded from: classes2.dex */
public final class C1395v1 extends AbstractC1333b {

    /* JADX INFO: renamed from: b */
    public final byte[] f5661b;

    public C1395v1(SecureRandom secureRandom) {
        super(true);
        byte[] bArr = new byte[32];
        this.f5661b = bArr;
        if (secureRandom == null) {
            throw new NullPointerException("'random' cannot be null");
        }
        if (bArr.length != 32) {
            throw new IllegalArgumentException("k");
        }
        secureRandom.nextBytes(bArr);
        if (bArr.length != 32) {
            throw new IllegalArgumentException("k");
        }
        bArr[0] = (byte) (bArr[0] & 248);
        byte b9 = (byte) (bArr[31] & 127);
        bArr[31] = b9;
        bArr[31] = (byte) (b9 | 64);
    }

    /* JADX INFO: renamed from: a */
    public final C1398w1 m3061a() {
        byte[] bArr = new byte[32];
        byte[] bArr2 = this.f5661b;
        AbstractC1064d.m2636X(0, 32, bArr2);
        AbstractC1064d.m2636X(0, 32, bArr);
        int[] iArr = new int[10];
        int[] iArr2 = new int[10];
        AbstractC1064d.m2636X(0, 32, bArr2);
        byte[] bArr3 = new byte[32];
        AbstractC8115e.m17221Q(bArr2, bArr3);
        C0179d c0179d = new C0179d(12);
        AbstractC8115e.m17225U(bArr3, c0179d);
        int[] iArr3 = new int[10];
        int[] iArr4 = new int[10];
        int[] iArr5 = new int[10];
        int[] iArr6 = new int[10];
        AbstractC7789a.m16493M((int[]) c0179d.f525d, iArr4);
        AbstractC7789a.m16493M((int[]) c0179d.f523b, iArr5);
        AbstractC7789a.m16493M((int[]) c0179d.f524c, iArr6);
        AbstractC7789a.m16485E(iArr4, iArr5, iArr3);
        AbstractC7789a.m16496P(iArr4, iArr5, iArr4);
        AbstractC7789a.m16485E(iArr4, iArr6, iArr4);
        AbstractC7789a.m16493M(iArr6, iArr6);
        AbstractC7789a.m16485E(iArr3, AbstractC8115e.f34321i, iArr3);
        AbstractC7789a.m16498a(iArr3, iArr6, iArr3);
        AbstractC7789a.m16498a(iArr3, iArr4, iArr3);
        AbstractC7789a.m16488H(iArr3);
        AbstractC7789a.m16488H(iArr5);
        AbstractC7789a.m16488H(iArr6);
        if ((AbstractC7789a.m16481A(iArr3) & (~AbstractC7789a.m16481A(iArr5)) & (~AbstractC7789a.m16481A(iArr6))) == 0) {
            throw new IllegalStateException();
        }
        AbstractC7789a.m16505h(0, 0, (int[]) c0179d.f523b, iArr);
        AbstractC7789a.m16505h(0, 0, (int[]) c0179d.f524c, iArr2);
        AbstractC7789a.m16500c(iArr2, iArr, iArr, iArr2);
        AbstractC7789a.m16522y(iArr2, iArr2);
        AbstractC7789a.m16485E(iArr, iArr2, iArr);
        AbstractC7789a.m16488H(iArr);
        AbstractC7789a.m16518u(bArr, 0, 0, iArr);
        AbstractC7789a.m16518u(bArr, 5, 16, iArr);
        return new C1398w1(bArr, 0);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C1395v1(byte[] bArr) {
        this(bArr, 0);
        if (bArr.length == 32) {
            return;
        }
        throw new IllegalArgumentException("'buf' must have length 32");
    }

    public C1395v1(byte[] bArr, int i11) {
        super(true);
        byte[] bArr2 = new byte[32];
        this.f5661b = bArr2;
        System.arraycopy(bArr, 0, bArr2, 0, 32);
    }
}
