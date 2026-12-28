package l00;

import b50.AbstractC1064d;
import h00.AbstractC5254o;
import h00.C5231c0;
import h00.InterfaceC5264w;
import java.util.Arrays;

/* JADX INFO: renamed from: l00.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C6474a implements InterfaceC5264w {

    /* JADX INFO: renamed from: Y */
    public static final long[] f28282Y = {7640891576956012808L, -4942790177534073029L, 4354685564936845355L, -6534734903238641935L, 5840696475078001361L, -7276294671716946913L, 2270897969802886507L, 6620516959819538809L};

    /* JADX INFO: renamed from: Z */
    public static final byte[][] f28283Z = {new byte[]{0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15}, new byte[]{14, 10, 4, 8, 9, 15, 13, 6, 1, 12, 0, 2, 11, 7, 5, 3}, new byte[]{11, 8, 12, 0, 5, 2, 15, 13, 10, 14, 3, 6, 7, 1, 9, 4}, new byte[]{7, 9, 3, 1, 13, 12, 11, 14, 2, 6, 5, 10, 4, 0, 15, 8}, new byte[]{9, 0, 5, 7, 2, 4, 10, 15, 14, 1, 11, 12, 6, 8, 3, 13}, new byte[]{2, 12, 6, 10, 0, 11, 8, 3, 4, 13, 7, 5, 15, 14, 1, 9}, new byte[]{12, 5, 1, 15, 14, 13, 4, 10, 0, 7, 6, 3, 9, 2, 8, 11}, new byte[]{13, 11, 7, 14, 12, 1, 3, 9, 5, 0, 15, 4, 8, 6, 2, 10}, new byte[]{6, 15, 14, 9, 11, 3, 0, 8, 12, 2, 13, 7, 1, 4, 10, 5}, new byte[]{10, 2, 8, 4, 7, 6, 1, 5, 15, 11, 9, 14, 3, 12, 13, 0}, new byte[]{0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15}, new byte[]{14, 10, 4, 8, 9, 15, 13, 6, 1, 12, 0, 2, 11, 7, 5, 3}};

    /* JADX INFO: renamed from: H */
    public final long[] f28284H;

    /* JADX INFO: renamed from: L */
    public long f28285L;

    /* JADX INFO: renamed from: M */
    public long f28286M;

    /* JADX INFO: renamed from: Q */
    public long f28287Q;

    /* JADX INFO: renamed from: X */
    public long f28288X;

    /* JADX INFO: renamed from: a */
    public final int f28289a;

    /* JADX INFO: renamed from: b */
    public final byte[] f28290b;

    /* JADX INFO: renamed from: c */
    public final byte[] f28291c;

    /* JADX INFO: renamed from: d */
    public final byte[] f28292d;

    /* JADX INFO: renamed from: e */
    public final byte[] f28293e;

    /* JADX INFO: renamed from: f */
    public int f28294f;

    /* JADX INFO: renamed from: s */
    public final long[] f28295s;

    public C6474a(int i11) {
        this.f28289a = 64;
        this.f28290b = null;
        this.f28291c = null;
        this.f28292d = null;
        this.f28293e = new byte[128];
        this.f28294f = 0;
        this.f28295s = new long[16];
        this.f28284H = new long[8];
        this.f28285L = 0L;
        this.f28286M = 0L;
        this.f28287Q = 0L;
        this.f28288X = 0L;
        if (i11 < 8 || i11 > 512 || i11 % 8 != 0) {
            throw new IllegalArgumentException("BLAKE2b digest bit length must be a multiple of 8 and not greater than 512");
        }
        this.f28289a = i11 / 8;
        AbstractC6503o0.m14460a(this);
        AbstractC5254o.m12721a();
        m14380k();
    }

    /* JADX INFO: renamed from: a */
    public final void m14377a(long j11, long j12, int i11, int i12, int i13, int i14) {
        long[] jArr = this.f28295s;
        long j13 = jArr[i11] + jArr[i12] + j11;
        jArr[i11] = j13;
        long jRotateRight = Long.rotateRight(jArr[i14] ^ j13, 32);
        jArr[i14] = jRotateRight;
        long j14 = jArr[i13] + jRotateRight;
        jArr[i13] = j14;
        long jRotateRight2 = Long.rotateRight(jArr[i12] ^ j14, 24);
        jArr[i12] = jRotateRight2;
        long j15 = jArr[i11] + jRotateRight2 + j12;
        jArr[i11] = j15;
        long jRotateRight3 = Long.rotateRight(jArr[i14] ^ j15, 16);
        jArr[i14] = jRotateRight3;
        long j16 = jArr[i13] + jRotateRight3;
        jArr[i13] = j16;
        jArr[i12] = Long.rotateRight(jArr[i12] ^ j16, 63);
    }

    @Override // h00.InterfaceC5263v
    /* JADX INFO: renamed from: b */
    public final String mo11224b() {
        return "BLAKE2b";
    }

    @Override // h00.InterfaceC5263v
    /* JADX INFO: renamed from: c */
    public final int mo11225c(int i11, byte[] bArr) {
        long[] jArr;
        int length = bArr.length;
        int i12 = this.f28289a;
        if (i11 > length - i12) {
            throw new C5231c0("output buffer too short");
        }
        this.f28287Q = -1L;
        int i13 = this.f28294f;
        if (i13 > 0) {
            m14379j(i13);
        }
        int i14 = 0;
        m14378f(0, this.f28293e);
        int i15 = i12 >>> 3;
        int i16 = i12 & 7;
        int i17 = i11;
        while (true) {
            jArr = this.f28284H;
            if (i14 >= i15) {
                break;
            }
            AbstractC1064d.m2631S(jArr[i14], i17, bArr);
            i17 += 8;
            i14++;
        }
        if (i16 > 0) {
            long j11 = jArr[i15];
            int i18 = (i11 + i12) - i16;
            bArr[i18] = (byte) j11;
            for (int i19 = 1; i19 < i16; i19++) {
                j11 >>>= 8;
                bArr[i18 + i19] = (byte) j11;
            }
        }
        reset();
        return i12;
    }

    @Override // h00.InterfaceC5263v
    /* JADX INFO: renamed from: d */
    public final void mo11226d(byte b9) {
        int i11 = this.f28294f;
        int i12 = 128 - i11;
        byte[] bArr = this.f28293e;
        if (i12 != 0) {
            this.f28294f = i11 + 1;
            bArr[i11] = b9;
            return;
        }
        m14379j(128);
        m14378f(0, bArr);
        Arrays.fill(bArr, (byte) 0);
        bArr[0] = b9;
        this.f28294f = 1;
    }

    @Override // h00.InterfaceC5263v
    /* JADX INFO: renamed from: e */
    public final void mo11227e(int i11, int i12, byte[] bArr) {
        int i13;
        if (bArr == null || i12 == 0) {
            return;
        }
        int i14 = this.f28294f;
        byte[] bArr2 = this.f28293e;
        if (i14 != 0) {
            i13 = 128 - i14;
            if (i13 >= i12) {
                System.arraycopy(bArr, i11, bArr2, i14, i12);
                this.f28294f += i12;
                return;
            } else {
                System.arraycopy(bArr, i11, bArr2, i14, i13);
                m14379j(128);
                m14378f(0, bArr2);
                this.f28294f = 0;
                Arrays.fill(bArr2, (byte) 0);
            }
        } else {
            i13 = 0;
        }
        int i15 = i12 + i11;
        int i16 = i15 - 128;
        int i17 = i11 + i13;
        while (i17 < i16) {
            m14379j(128);
            m14378f(i17, bArr);
            i17 += 128;
        }
        int i18 = i15 - i17;
        System.arraycopy(bArr, i17, bArr2, 0, i18);
        this.f28294f += i18;
    }

    /* JADX INFO: renamed from: f */
    public final void m14378f(int i11, byte[] bArr) {
        C6474a c6474a = this;
        long[] jArr = c6474a.f28284H;
        int length = jArr.length;
        long[] jArr2 = c6474a.f28295s;
        System.arraycopy(jArr, 0, jArr2, 0, length);
        int length2 = jArr.length;
        long[] jArr3 = f28282Y;
        System.arraycopy(jArr3, 0, jArr2, length2, 4);
        jArr2[12] = c6474a.f28285L ^ jArr3[4];
        jArr2[13] = c6474a.f28286M ^ jArr3[5];
        jArr2[14] = c6474a.f28287Q ^ jArr3[6];
        jArr2[15] = jArr3[7] ^ c6474a.f28288X;
        long[] jArr4 = new long[16];
        AbstractC1064d.m2626N(i11, bArr, jArr4);
        int i12 = 0;
        while (i12 < 12) {
            byte[][] bArr2 = f28283Z;
            byte[] bArr3 = bArr2[i12];
            long[] jArr5 = jArr4;
            int i13 = i12;
            c6474a.m14377a(jArr4[bArr3[0]], jArr4[bArr3[1]], 0, 4, 8, 12);
            byte[] bArr4 = bArr2[i13];
            m14377a(jArr5[bArr4[2]], jArr5[bArr4[3]], 1, 5, 9, 13);
            byte[] bArr5 = bArr2[i13];
            m14377a(jArr5[bArr5[4]], jArr5[bArr5[5]], 2, 6, 10, 14);
            byte[] bArr6 = bArr2[i13];
            m14377a(jArr5[bArr6[6]], jArr5[bArr6[7]], 3, 7, 11, 15);
            byte[] bArr7 = bArr2[i13];
            m14377a(jArr5[bArr7[8]], jArr5[bArr7[9]], 0, 5, 10, 15);
            byte[] bArr8 = bArr2[i13];
            m14377a(jArr5[bArr8[10]], jArr5[bArr8[11]], 1, 6, 11, 12);
            byte[] bArr9 = bArr2[i13];
            m14377a(jArr5[bArr9[12]], jArr5[bArr9[13]], 2, 7, 8, 13);
            byte[] bArr10 = bArr2[i13];
            long j11 = jArr5[bArr10[14]];
            long j12 = jArr5[bArr10[15]];
            c6474a = this;
            c6474a.m14377a(j11, j12, 3, 4, 9, 14);
            i12 = i13 + 1;
            jArr4 = jArr5;
        }
        for (int i14 = 0; i14 < jArr.length; i14++) {
            jArr[i14] = (jArr[i14] ^ jArr2[i14]) ^ jArr2[i14 + 8];
        }
    }

    @Override // h00.InterfaceC5264w
    /* JADX INFO: renamed from: g */
    public final int mo12732g() {
        return 128;
    }

    @Override // h00.InterfaceC5263v
    /* JADX INFO: renamed from: i */
    public final int mo11228i() {
        return this.f28289a;
    }

    /* JADX INFO: renamed from: j */
    public final void m14379j(int i11) {
        long j11 = i11;
        long j12 = this.f28285L + j11;
        this.f28285L = j12;
        if (Long.compareUnsigned(j12, j11) < 0) {
            this.f28286M++;
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m14380k() {
        long[] jArr = f28282Y;
        long j11 = jArr[0] ^ ((long) (16842752 | this.f28289a));
        long[] jArr2 = this.f28284H;
        jArr2[0] = j11;
        jArr2[1] = jArr[1];
        jArr2[2] = jArr[2] ^ ((long) 0);
        jArr2[3] = jArr[3];
        long j12 = jArr[4];
        jArr2[4] = j12;
        jArr2[5] = jArr[5];
        byte[] bArr = this.f28290b;
        if (bArr != null) {
            jArr2[4] = j12 ^ AbstractC1064d.m2625M(0, bArr);
            jArr2[5] = jArr2[5] ^ AbstractC1064d.m2625M(8, bArr);
        }
        long j13 = jArr[6];
        jArr2[6] = j13;
        jArr2[7] = jArr[7];
        byte[] bArr2 = this.f28291c;
        if (bArr2 != null) {
            jArr2[6] = AbstractC1064d.m2625M(0, bArr2) ^ j13;
            jArr2[7] = jArr2[7] ^ AbstractC1064d.m2625M(8, bArr2);
        }
    }

    @Override // h00.InterfaceC5263v
    public final void reset() {
        this.f28294f = 0;
        this.f28287Q = 0L;
        this.f28288X = 0L;
        this.f28285L = 0L;
        this.f28286M = 0L;
        Arrays.fill(this.f28295s, 0L);
        byte[] bArr = this.f28293e;
        Arrays.fill(bArr, (byte) 0);
        byte[] bArr2 = this.f28292d;
        if (bArr2 != null) {
            System.arraycopy(bArr2, 0, bArr, 0, bArr2.length);
            this.f28294f = 128;
        }
        m14380k();
    }

    public C6474a(C6474a c6474a) {
        this.f28289a = 64;
        this.f28290b = null;
        this.f28291c = null;
        this.f28292d = null;
        byte[] bArr = new byte[128];
        this.f28293e = bArr;
        this.f28294f = 0;
        this.f28295s = new long[16];
        long[] jArr = new long[8];
        this.f28284H = jArr;
        this.f28285L = 0L;
        this.f28286M = 0L;
        this.f28287Q = 0L;
        this.f28288X = 0L;
        System.arraycopy(c6474a.f28284H, 0, jArr, 0, 8);
        System.arraycopy(c6474a.f28293e, 0, bArr, 0, 128);
        this.f28294f = c6474a.f28294f;
        this.f28292d = AbstractC1064d.m2647h(c6474a.f28292d);
        this.f28289a = c6474a.f28289a;
        this.f28291c = AbstractC1064d.m2647h(c6474a.f28291c);
        this.f28290b = AbstractC1064d.m2647h(c6474a.f28290b);
        this.f28285L = c6474a.f28285L;
        this.f28286M = c6474a.f28286M;
        this.f28287Q = c6474a.f28287Q;
    }
}
