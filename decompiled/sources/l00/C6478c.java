package l00;

import b50.AbstractC1064d;
import b50.InterfaceC1065e;
import h00.AbstractC5254o;
import h00.C5231c0;
import h00.InterfaceC5257p0;
import h00.InterfaceC5264w;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Stack;

/* JADX INFO: renamed from: l00.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C6478c implements InterfaceC5264w, InterfaceC1065e, InterfaceC5257p0 {

    /* JADX INFO: renamed from: i2 */
    public static final byte[] f28325i2 = {2, 6, 3, 10, 7, 0, 4, 13, 1, 11, 12, 5, 9, 14, 15, 8};

    /* JADX INFO: renamed from: j2 */
    public static final int[] f28326j2 = {1779033703, -1150833019, 1013904242, -1521486534, 1359893119, -1694144372, 528734635, 1541459225};

    /* JADX INFO: renamed from: H */
    public final int f28327H;

    /* JADX INFO: renamed from: L */
    public boolean f28328L;

    /* JADX INFO: renamed from: M */
    public long f28329M;

    /* JADX INFO: renamed from: Q */
    public int f28330Q;

    /* JADX INFO: renamed from: V1 */
    public int f28331V1;

    /* JADX INFO: renamed from: X */
    public int f28332X;

    /* JADX INFO: renamed from: Y */
    public int f28333Y;

    /* JADX INFO: renamed from: Z */
    public long f28334Z;

    /* JADX INFO: renamed from: a */
    public final byte[] f28335a;

    /* JADX INFO: renamed from: b */
    public final int[] f28336b;

    /* JADX INFO: renamed from: c */
    public final int[] f28337c;

    /* JADX INFO: renamed from: d */
    public final int[] f28338d;

    /* JADX INFO: renamed from: e */
    public final int[] f28339e;

    /* JADX INFO: renamed from: f */
    public final byte[] f28340f;

    /* JADX INFO: renamed from: h2 */
    public int f28341h2;

    /* JADX INFO: renamed from: s */
    public final Stack f28342s;

    public C6478c() {
        this.f28335a = new byte[64];
        int[] iArr = new int[8];
        this.f28336b = iArr;
        this.f28337c = new int[8];
        this.f28338d = new int[16];
        this.f28339e = new int[16];
        this.f28340f = new byte[16];
        this.f28342s = new Stack();
        this.f28327H = 32;
        AbstractC6503o0.m14460a(this);
        AbstractC5254o.m12721a();
        reset();
        System.arraycopy(f28326j2, 0, iArr, 0, 8);
        this.f28330Q = 0;
    }

    /* JADX INFO: renamed from: a */
    public final void m14393a() {
        byte[] bArr;
        byte b9 = 0;
        while (true) {
            bArr = this.f28340f;
            if (b9 >= bArr.length) {
                break;
            }
            bArr[b9] = b9;
            b9 = (byte) (b9 + 1);
        }
        int i11 = 0;
        while (true) {
            m14398n();
            if (i11 >= 6) {
                break;
            }
            for (byte b11 = 0; b11 < bArr.length; b11 = (byte) (b11 + 1)) {
                bArr[b11] = f28325i2[bArr[b11]];
            }
            i11++;
        }
        boolean z9 = this.f28328L;
        int[] iArr = this.f28337c;
        int[] iArr2 = this.f28338d;
        if (!z9) {
            for (int i12 = 0; i12 < 8; i12++) {
                iArr[i12] = iArr2[i12] ^ iArr2[i12 + 8];
            }
            return;
        }
        for (int i13 = 0; i13 < 8; i13++) {
            int i14 = i13 + 8;
            iArr2[i13] = iArr2[i13] ^ iArr2[i14];
            iArr2[i14] = iArr2[i14] ^ iArr[i13];
        }
        AbstractC1064d.m2619G(0, this.f28335a, iArr2);
        this.f28341h2 = 0;
    }

    @Override // h00.InterfaceC5263v
    /* JADX INFO: renamed from: b */
    public final String mo11224b() {
        return "BLAKE3";
    }

    @Override // h00.InterfaceC5263v
    /* JADX INFO: renamed from: c */
    public final int mo11225c(int i11, byte[] bArr) {
        int i12 = this.f28327H;
        mo12729h(i11, i12, bArr);
        return i12;
    }

    @Override // b50.InterfaceC1065e
    public final InterfaceC1065e copy() {
        return new C6478c(this);
    }

    @Override // h00.InterfaceC5263v
    /* JADX INFO: renamed from: d */
    public final void mo11226d(byte b9) {
        if (this.f28328L) {
            throw new IllegalStateException("Already outputting");
        }
        byte[] bArr = this.f28335a;
        if (bArr.length - this.f28341h2 == 0) {
            m14394j(0, bArr);
            Arrays.fill(bArr, (byte) 0);
            this.f28341h2 = 0;
        }
        int i11 = this.f28341h2;
        bArr[i11] = b9;
        this.f28341h2 = i11 + 1;
    }

    @Override // h00.InterfaceC5263v
    /* JADX INFO: renamed from: e */
    public final void mo11227e(int i11, int i12, byte[] bArr) {
        int i13;
        if (bArr == null || i12 == 0) {
            return;
        }
        if (this.f28328L) {
            throw new IllegalStateException("Already outputting");
        }
        int i14 = this.f28341h2;
        byte[] bArr2 = this.f28335a;
        if (i14 != 0) {
            i13 = 64 - i14;
            if (i13 >= i12) {
                System.arraycopy(bArr, i11, bArr2, i14, i12);
                this.f28341h2 += i12;
                return;
            } else {
                System.arraycopy(bArr, i11, bArr2, i14, i13);
                m14394j(0, bArr2);
                this.f28341h2 = 0;
                Arrays.fill(bArr2, (byte) 0);
            }
        } else {
            i13 = 0;
        }
        int i15 = (i11 + i12) - 64;
        int i16 = i13 + i11;
        while (i16 < i15) {
            m14394j(i16, bArr);
            i16 += 64;
        }
        int i17 = (i12 - i16) + i11;
        System.arraycopy(bArr, i16, bArr2, 0, i17);
        this.f28341h2 += i17;
    }

    @Override // b50.InterfaceC1065e
    /* JADX INFO: renamed from: f */
    public final void mo2666f(InterfaceC1065e interfaceC1065e) {
        C6478c c6478c = (C6478c) interfaceC1065e;
        this.f28334Z = c6478c.f28334Z;
        this.f28331V1 = c6478c.f28331V1;
        this.f28330Q = c6478c.f28330Q;
        this.f28328L = c6478c.f28328L;
        this.f28329M = c6478c.f28329M;
        this.f28332X = c6478c.f28332X;
        this.f28333Y = c6478c.f28333Y;
        int[] iArr = c6478c.f28337c;
        int[] iArr2 = this.f28337c;
        System.arraycopy(iArr, 0, iArr2, 0, iArr2.length);
        int[] iArr3 = c6478c.f28336b;
        int[] iArr4 = this.f28336b;
        System.arraycopy(iArr3, 0, iArr4, 0, iArr4.length);
        int[] iArr5 = c6478c.f28339e;
        int[] iArr6 = this.f28339e;
        System.arraycopy(iArr5, 0, iArr6, 0, iArr6.length);
        Stack stack = this.f28342s;
        stack.clear();
        Iterator it = c6478c.f28342s.iterator();
        while (it.hasNext()) {
            stack.push(AbstractC1064d.m2648i((int[]) it.next()));
        }
        byte[] bArr = c6478c.f28335a;
        byte[] bArr2 = this.f28335a;
        System.arraycopy(bArr, 0, bArr2, 0, bArr2.length);
        this.f28341h2 = c6478c.f28341h2;
    }

    @Override // h00.InterfaceC5264w
    /* JADX INFO: renamed from: g */
    public final int mo12732g() {
        return 64;
    }

    @Override // h00.InterfaceC5257p0
    /* JADX INFO: renamed from: h */
    public final int mo12729h(int i11, int i12, byte[] bArr) {
        int i13;
        if (i11 > bArr.length - i12) {
            throw new C5231c0("output buffer too short");
        }
        boolean z9 = this.f28328L;
        int[] iArr = this.f28337c;
        byte[] bArr2 = this.f28335a;
        if (!z9) {
            m14395k(this.f28341h2, true);
            int[] iArr2 = this.f28339e;
            AbstractC1064d.m2622J(0, bArr2, iArr2);
            m14393a();
            while (true) {
                Stack stack = this.f28342s;
                if (stack.isEmpty()) {
                    break;
                }
                System.arraycopy((int[]) stack.pop(), 0, iArr2, 0, 8);
                System.arraycopy(iArr, 0, iArr2, 8, 8);
                m14396l();
                if (stack.isEmpty()) {
                    m14399o();
                }
                m14393a();
            }
        }
        if (i12 >= 0) {
            long j11 = this.f28329M;
            if (j11 < 0 || i12 <= j11) {
                int i14 = this.f28341h2;
                if (i14 < 64) {
                    int iMin = Math.min(i12, 64 - i14);
                    System.arraycopy(bArr2, this.f28341h2, bArr, i11, iMin);
                    this.f28341h2 += iMin;
                    i11 += iMin;
                    i13 = i12 - iMin;
                } else {
                    i13 = i12;
                }
                while (i13 > 0) {
                    this.f28334Z++;
                    int[] iArr3 = this.f28338d;
                    System.arraycopy(iArr, 0, iArr3, 0, 8);
                    System.arraycopy(f28326j2, 0, iArr3, 8, 4);
                    long j12 = this.f28334Z;
                    iArr3[12] = (int) j12;
                    iArr3[13] = (int) (j12 >> 32);
                    iArr3[14] = this.f28333Y;
                    iArr3[15] = this.f28332X;
                    m14393a();
                    int iMin2 = Math.min(i13, 64);
                    System.arraycopy(bArr2, 0, bArr, i11, iMin2);
                    this.f28341h2 += iMin2;
                    i11 += iMin2;
                    i13 -= iMin2;
                }
                this.f28329M -= (long) i12;
                reset();
                return i12;
            }
        }
        throw new IllegalArgumentException("Insufficient bytes remaining");
    }

    @Override // h00.InterfaceC5263v
    /* JADX INFO: renamed from: i */
    public final int mo11228i() {
        return this.f28327H;
    }

    /* JADX INFO: renamed from: j */
    public final void m14394j(int i11, byte[] bArr) {
        int[] iArr;
        Stack stack;
        m14395k(64, false);
        int[] iArr2 = this.f28339e;
        AbstractC1064d.m2622J(i11, bArr, iArr2);
        m14393a();
        if (this.f28331V1 == 0) {
            long j11 = this.f28334Z;
            while (true) {
                iArr = this.f28337c;
                stack = this.f28342s;
                if (j11 <= 0 || (j11 & 1) == 1) {
                    break;
                }
                System.arraycopy((int[]) stack.pop(), 0, iArr2, 0, 8);
                System.arraycopy(iArr, 0, iArr2, 8, 8);
                m14396l();
                m14393a();
                j11 >>= 1;
            }
            int[] iArr3 = new int[8];
            System.arraycopy(iArr, 0, iArr3, 0, Math.min(iArr.length, 8));
            stack.push(iArr3);
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m14395k(int i11, boolean z9) {
        int[] iArr = this.f28331V1 == 0 ? this.f28336b : this.f28337c;
        int[] iArr2 = this.f28338d;
        System.arraycopy(iArr, 0, iArr2, 0, 8);
        System.arraycopy(f28326j2, 0, iArr2, 8, 4);
        long j11 = this.f28334Z;
        iArr2[12] = (int) j11;
        iArr2[13] = (int) (j11 >> 32);
        iArr2[14] = i11;
        int i12 = this.f28330Q;
        int i13 = this.f28331V1;
        int i14 = i12 + (i13 == 0 ? 1 : 0) + (z9 ? 2 : 0);
        iArr2[15] = i14;
        int i15 = i13 + i11;
        this.f28331V1 = i15;
        if (i15 >= 1024) {
            this.f28334Z = j11 + 1;
            this.f28331V1 = 0;
            iArr2[15] = i14 | 2;
        }
        if (z9 && this.f28342s.isEmpty()) {
            m14399o();
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m14396l() {
        int[] iArr = this.f28336b;
        int[] iArr2 = this.f28338d;
        System.arraycopy(iArr, 0, iArr2, 0, 8);
        System.arraycopy(f28326j2, 0, iArr2, 8, 4);
        iArr2[12] = 0;
        iArr2[13] = 0;
        iArr2[14] = 64;
        iArr2[15] = this.f28330Q | 4;
    }

    /* JADX INFO: renamed from: m */
    public final void m14397m(int i11, int i12, int i13, int i14, int i15) {
        int i16 = i11 << 1;
        int[] iArr = this.f28338d;
        int i17 = iArr[i12];
        int i18 = iArr[i13];
        int i19 = i16 + 1;
        byte[] bArr = this.f28340f;
        byte b9 = bArr[i16];
        int[] iArr2 = this.f28339e;
        int i21 = i18 + iArr2[b9] + i17;
        iArr[i12] = i21;
        int iRotateRight = Integer.rotateRight(iArr[i15] ^ i21, 16);
        iArr[i15] = iRotateRight;
        int i22 = iArr[i14] + iRotateRight;
        iArr[i14] = i22;
        int iRotateRight2 = Integer.rotateRight(iArr[i13] ^ i22, 12);
        iArr[i13] = iRotateRight2;
        int i23 = iRotateRight2 + iArr2[bArr[i19]] + iArr[i12];
        iArr[i12] = i23;
        int iRotateRight3 = Integer.rotateRight(iArr[i15] ^ i23, 8);
        iArr[i15] = iRotateRight3;
        int i24 = iArr[i14] + iRotateRight3;
        iArr[i14] = i24;
        iArr[i13] = Integer.rotateRight(iArr[i13] ^ i24, 7);
    }

    /* JADX INFO: renamed from: n */
    public final void m14398n() {
        m14397m(0, 0, 4, 8, 12);
        m14397m(1, 1, 5, 9, 13);
        m14397m(2, 2, 6, 10, 14);
        m14397m(3, 3, 7, 11, 15);
        m14397m(4, 0, 5, 10, 15);
        m14397m(5, 1, 6, 11, 12);
        m14397m(6, 2, 7, 8, 13);
        m14397m(7, 3, 4, 9, 14);
    }

    /* JADX INFO: renamed from: o */
    public final void m14399o() {
        int[] iArr = this.f28338d;
        int i11 = iArr[15] | 8;
        iArr[15] = i11;
        this.f28332X = i11;
        this.f28333Y = iArr[14];
        this.f28334Z = 0L;
        this.f28328L = true;
        this.f28329M = -1L;
        System.arraycopy(iArr, 0, this.f28337c, 0, 8);
    }

    @Override // h00.InterfaceC5263v
    public final void reset() {
        this.f28334Z = 0L;
        this.f28331V1 = 0;
        this.f28341h2 = 0;
        this.f28328L = false;
        Arrays.fill(this.f28335a, (byte) 0);
    }

    public C6478c(C6478c c6478c) {
        this.f28335a = new byte[64];
        this.f28336b = new int[8];
        this.f28337c = new int[8];
        this.f28338d = new int[16];
        this.f28339e = new int[16];
        this.f28340f = new byte[16];
        this.f28342s = new Stack();
        this.f28327H = c6478c.f28327H;
        mo2666f(c6478c);
    }
}
