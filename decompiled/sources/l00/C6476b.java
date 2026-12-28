package l00;

import b50.AbstractC1064d;
import h00.AbstractC5254o;
import h00.C5231c0;
import h00.InterfaceC5264w;
import java.util.Arrays;

/* JADX INFO: renamed from: l00.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C6476b implements InterfaceC5264w {

    /* JADX INFO: renamed from: h2 */
    public static final int[] f28297h2 = {1779033703, -1150833019, 1013904242, -1521486534, 1359893119, -1694144372, 528734635, 1541459225};

    /* JADX INFO: renamed from: i2 */
    public static final byte[][] f28298i2 = {new byte[]{0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15}, new byte[]{14, 10, 4, 8, 9, 15, 13, 6, 1, 12, 0, 2, 11, 7, 5, 3}, new byte[]{11, 8, 12, 0, 5, 2, 15, 13, 10, 14, 3, 6, 7, 1, 9, 4}, new byte[]{7, 9, 3, 1, 13, 12, 11, 14, 2, 6, 5, 10, 4, 0, 15, 8}, new byte[]{9, 0, 5, 7, 2, 4, 10, 15, 14, 1, 11, 12, 6, 8, 3, 13}, new byte[]{2, 12, 6, 10, 0, 11, 8, 3, 4, 13, 7, 5, 15, 14, 1, 9}, new byte[]{12, 5, 1, 15, 14, 13, 4, 10, 0, 7, 6, 3, 9, 2, 8, 11}, new byte[]{13, 11, 7, 14, 12, 1, 3, 9, 5, 0, 15, 4, 8, 6, 2, 10}, new byte[]{6, 15, 14, 9, 11, 3, 0, 8, 12, 2, 13, 7, 1, 4, 10, 5}, new byte[]{10, 2, 8, 4, 7, 6, 1, 5, 15, 11, 9, 14, 3, 12, 13, 0}};

    /* JADX INFO: renamed from: H */
    public final byte[] f28299H;

    /* JADX INFO: renamed from: L */
    public int f28300L;

    /* JADX INFO: renamed from: M */
    public final int[] f28301M;

    /* JADX INFO: renamed from: Q */
    public final int[] f28302Q;

    /* JADX INFO: renamed from: V1 */
    public int f28303V1;

    /* JADX INFO: renamed from: X */
    public int f28304X;

    /* JADX INFO: renamed from: Y */
    public int f28305Y;

    /* JADX INFO: renamed from: Z */
    public int f28306Z;

    /* JADX INFO: renamed from: a */
    public final int f28307a;

    /* JADX INFO: renamed from: b */
    public int f28308b;

    /* JADX INFO: renamed from: c */
    public byte[] f28309c;

    /* JADX INFO: renamed from: d */
    public byte[] f28310d;

    /* JADX INFO: renamed from: e */
    public byte[] f28311e;

    /* JADX INFO: renamed from: f */
    public final int f28312f;

    /* JADX INFO: renamed from: s */
    public final int f28313s;

    public C6476b(int i11) {
        this.f28307a = 32;
        this.f28308b = 0;
        this.f28309c = null;
        this.f28310d = null;
        this.f28311e = null;
        this.f28312f = 1;
        this.f28313s = 1;
        this.f28299H = new byte[64];
        this.f28300L = 0;
        this.f28301M = new int[16];
        this.f28302Q = new int[8];
        this.f28304X = 0;
        this.f28305Y = 0;
        this.f28306Z = 0;
        this.f28303V1 = 0;
        if (i11 < 8 || i11 > 256 || i11 % 8 != 0) {
            throw new IllegalArgumentException("BLAKE2s digest bit length must be a multiple of 8 and not greater than 256");
        }
        this.f28307a = i11 / 8;
        AbstractC6503o0.m14460a(this);
        AbstractC5254o.m12721a();
        m14384k(null, null, null);
    }

    /* JADX INFO: renamed from: a */
    public final void m14381a(int i11, int i12, int i13, int i14, int i15, int i16) {
        int[] iArr = this.f28301M;
        int i17 = iArr[i13] + iArr[i14] + i11;
        iArr[i13] = i17;
        int iRotateRight = Integer.rotateRight(iArr[i16] ^ i17, 16);
        iArr[i16] = iRotateRight;
        int i18 = iArr[i15] + iRotateRight;
        iArr[i15] = i18;
        int iRotateRight2 = Integer.rotateRight(iArr[i14] ^ i18, 12);
        iArr[i14] = iRotateRight2;
        int i19 = iArr[i13] + iRotateRight2 + i12;
        iArr[i13] = i19;
        int iRotateRight3 = Integer.rotateRight(iArr[i16] ^ i19, 8);
        iArr[i16] = iRotateRight3;
        int i21 = iArr[i15] + iRotateRight3;
        iArr[i15] = i21;
        iArr[i14] = Integer.rotateRight(iArr[i14] ^ i21, 7);
    }

    @Override // h00.InterfaceC5263v
    /* JADX INFO: renamed from: b */
    public final String mo11224b() {
        return "BLAKE2s";
    }

    @Override // h00.InterfaceC5263v
    /* JADX INFO: renamed from: c */
    public final int mo11225c(int i11, byte[] bArr) {
        int[] iArr;
        int length = bArr.length;
        int i12 = this.f28307a;
        if (i11 > length - i12) {
            throw new C5231c0("output buffer too short");
        }
        this.f28306Z = -1;
        int i13 = this.f28300L;
        if (i13 > 0) {
            m14383j(i13);
        }
        int i14 = 0;
        m14382f(0, this.f28299H);
        int i15 = i12 >>> 2;
        int i16 = i12 & 3;
        int i17 = i11;
        while (true) {
            iArr = this.f28302Q;
            if (i14 >= i15) {
                break;
            }
            AbstractC1064d.m2618F(iArr[i14], i17, bArr);
            i17 += 4;
            i14++;
        }
        if (i16 > 0) {
            int i18 = iArr[i15];
            int i19 = (i11 + i12) - i16;
            bArr[i19] = (byte) i18;
            for (int i21 = 1; i21 < i16; i21++) {
                i18 >>>= 8;
                bArr[i19 + i21] = (byte) i18;
            }
        }
        reset();
        return i12;
    }

    @Override // h00.InterfaceC5263v
    /* JADX INFO: renamed from: d */
    public final void mo11226d(byte b9) {
        int i11 = this.f28300L;
        int i12 = 64 - i11;
        byte[] bArr = this.f28299H;
        if (i12 != 0) {
            this.f28300L = i11 + 1;
            bArr[i11] = b9;
            return;
        }
        m14383j(64);
        m14382f(0, bArr);
        Arrays.fill(bArr, (byte) 0);
        bArr[0] = b9;
        this.f28300L = 1;
    }

    @Override // h00.InterfaceC5263v
    /* JADX INFO: renamed from: e */
    public final void mo11227e(int i11, int i12, byte[] bArr) {
        int i13;
        if (bArr == null || i12 == 0) {
            return;
        }
        int i14 = this.f28300L;
        byte[] bArr2 = this.f28299H;
        if (i14 != 0) {
            i13 = 64 - i14;
            if (i13 >= i12) {
                System.arraycopy(bArr, i11, bArr2, i14, i12);
                this.f28300L += i12;
                return;
            } else {
                System.arraycopy(bArr, i11, bArr2, i14, i13);
                m14383j(64);
                m14382f(0, bArr2);
                this.f28300L = 0;
                Arrays.fill(bArr2, (byte) 0);
            }
        } else {
            i13 = 0;
        }
        int i15 = i12 + i11;
        int i16 = i15 - 64;
        int i17 = i11 + i13;
        while (i17 < i16) {
            m14383j(64);
            m14382f(i17, bArr);
            i17 += 64;
        }
        int i18 = i15 - i17;
        System.arraycopy(bArr, i17, bArr2, 0, i18);
        this.f28300L += i18;
    }

    /* JADX INFO: renamed from: f */
    public final void m14382f(int i11, byte[] bArr) {
        C6476b c6476b = this;
        int[] iArr = c6476b.f28302Q;
        int length = iArr.length;
        int[] iArr2 = c6476b.f28301M;
        System.arraycopy(iArr, 0, iArr2, 0, length);
        int length2 = iArr.length;
        int[] iArr3 = f28297h2;
        System.arraycopy(iArr3, 0, iArr2, length2, 4);
        iArr2[12] = c6476b.f28304X ^ iArr3[4];
        iArr2[13] = c6476b.f28305Y ^ iArr3[5];
        iArr2[14] = c6476b.f28306Z ^ iArr3[6];
        iArr2[15] = c6476b.f28303V1 ^ iArr3[7];
        int[] iArr4 = new int[16];
        AbstractC1064d.m2622J(i11, bArr, iArr4);
        int i12 = 0;
        while (i12 < 10) {
            byte[][] bArr2 = f28298i2;
            byte[] bArr3 = bArr2[i12];
            int[] iArr5 = iArr4;
            int i13 = i12;
            c6476b.m14381a(iArr4[bArr3[0]], iArr4[bArr3[1]], 0, 4, 8, 12);
            byte[] bArr4 = bArr2[i13];
            m14381a(iArr5[bArr4[2]], iArr5[bArr4[3]], 1, 5, 9, 13);
            byte[] bArr5 = bArr2[i13];
            m14381a(iArr5[bArr5[4]], iArr5[bArr5[5]], 2, 6, 10, 14);
            byte[] bArr6 = bArr2[i13];
            m14381a(iArr5[bArr6[6]], iArr5[bArr6[7]], 3, 7, 11, 15);
            byte[] bArr7 = bArr2[i13];
            m14381a(iArr5[bArr7[8]], iArr5[bArr7[9]], 0, 5, 10, 15);
            byte[] bArr8 = bArr2[i13];
            m14381a(iArr5[bArr8[10]], iArr5[bArr8[11]], 1, 6, 11, 12);
            byte[] bArr9 = bArr2[i13];
            m14381a(iArr5[bArr9[12]], iArr5[bArr9[13]], 2, 7, 8, 13);
            byte[] bArr10 = bArr2[i13];
            int i14 = iArr5[bArr10[14]];
            int i15 = iArr5[bArr10[15]];
            c6476b = this;
            c6476b.m14381a(i14, i15, 3, 4, 9, 14);
            i12 = i13 + 1;
            iArr4 = iArr5;
        }
        for (int i16 = 0; i16 < iArr.length; i16++) {
            iArr[i16] = (iArr[i16] ^ iArr2[i16]) ^ iArr2[i16 + 8];
        }
    }

    @Override // h00.InterfaceC5264w
    /* JADX INFO: renamed from: g */
    public final int mo12732g() {
        return 64;
    }

    @Override // h00.InterfaceC5263v
    /* JADX INFO: renamed from: i */
    public final int mo11228i() {
        return this.f28307a;
    }

    /* JADX INFO: renamed from: j */
    public final void m14383j(int i11) {
        int i12 = this.f28304X + i11;
        this.f28304X = i12;
        if (AbstractC1064d.m2651l(i12, i11) < 0) {
            this.f28305Y++;
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m14384k(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        if (bArr3 != null && bArr3.length > 0) {
            int length = bArr3.length;
            this.f28308b = length;
            if (length > 32) {
                throw new IllegalArgumentException("Keys > 32 bytes are not supported");
            }
            byte[] bArr4 = new byte[length];
            this.f28311e = bArr4;
            System.arraycopy(bArr3, 0, bArr4, 0, length);
            System.arraycopy(bArr3, 0, this.f28299H, 0, this.f28308b);
            this.f28300L = 64;
        }
        int[] iArr = f28297h2;
        int i11 = iArr[0] ^ (((this.f28308b << 8) | this.f28307a) | ((this.f28312f << 16) | (this.f28313s << 24)));
        int[] iArr2 = this.f28302Q;
        iArr2[0] = i11;
        iArr2[1] = iArr[1];
        iArr2[2] = ((int) 0) ^ iArr[2];
        iArr2[3] = ((int) 0) ^ iArr[3];
        iArr2[4] = iArr[4];
        iArr2[5] = iArr[5];
        if (bArr != null) {
            if (bArr.length != 8) {
                throw new IllegalArgumentException("Salt length must be exactly 8 bytes");
            }
            byte[] bArr5 = new byte[8];
            this.f28309c = bArr5;
            System.arraycopy(bArr, 0, bArr5, 0, bArr.length);
            iArr2[4] = iArr2[4] ^ AbstractC1064d.m2621I(0, bArr);
            iArr2[5] = AbstractC1064d.m2621I(4, bArr) ^ iArr2[5];
        }
        iArr2[6] = iArr[6];
        iArr2[7] = iArr[7];
        if (bArr2 != null) {
            if (bArr2.length != 8) {
                throw new IllegalArgumentException("Personalization length must be exactly 8 bytes");
            }
            byte[] bArr6 = new byte[8];
            this.f28310d = bArr6;
            System.arraycopy(bArr2, 0, bArr6, 0, bArr2.length);
            iArr2[6] = iArr2[6] ^ AbstractC1064d.m2621I(0, bArr2);
            iArr2[7] = iArr2[7] ^ AbstractC1064d.m2621I(4, bArr2);
        }
    }

    @Override // h00.InterfaceC5263v
    public final void reset() {
        this.f28300L = 0;
        this.f28306Z = 0;
        this.f28303V1 = 0;
        this.f28304X = 0;
        this.f28305Y = 0;
        Arrays.fill(this.f28301M, 0);
        byte[] bArr = this.f28299H;
        Arrays.fill(bArr, (byte) 0);
        byte[] bArr2 = this.f28311e;
        if (bArr2 != null) {
            System.arraycopy(bArr2, 0, bArr, 0, bArr2.length);
            this.f28300L = 64;
        }
        m14384k(this.f28309c, this.f28310d, this.f28311e);
    }

    public C6476b(C6476b c6476b) {
        this.f28307a = 32;
        this.f28308b = 0;
        this.f28309c = null;
        this.f28310d = null;
        this.f28311e = null;
        this.f28312f = 1;
        this.f28313s = 1;
        byte[] bArr = new byte[64];
        this.f28299H = bArr;
        this.f28300L = 0;
        this.f28301M = new int[16];
        int[] iArr = new int[8];
        this.f28302Q = iArr;
        this.f28304X = 0;
        this.f28305Y = 0;
        this.f28306Z = 0;
        this.f28303V1 = 0;
        System.arraycopy(c6476b.f28302Q, 0, iArr, 0, 8);
        System.arraycopy(c6476b.f28299H, 0, bArr, 0, 64);
        this.f28300L = c6476b.f28300L;
        this.f28308b = c6476b.f28308b;
        this.f28311e = AbstractC1064d.m2647h(c6476b.f28311e);
        this.f28307a = c6476b.f28307a;
        this.f28304X = c6476b.f28304X;
        this.f28305Y = c6476b.f28305Y;
        this.f28306Z = c6476b.f28306Z;
        this.f28309c = AbstractC1064d.m2647h(c6476b.f28309c);
        this.f28310d = AbstractC1064d.m2647h(c6476b.f28310d);
        this.f28312f = c6476b.f28312f;
        this.f28313s = c6476b.f28313s;
    }
}
