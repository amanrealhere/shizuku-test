package l00;

import b50.AbstractC1064d;
import java.lang.reflect.Array;

/* JADX INFO: renamed from: l00.l */
/* JADX INFO: loaded from: classes2.dex */
public final class C6496l extends AbstractC6498m {

    /* JADX INFO: renamed from: c */
    public final byte[] f28448c;

    /* JADX INFO: renamed from: d */
    public int f28449d;

    public C6496l() {
        this.f28448c = new byte[64];
    }

    /* JADX INFO: renamed from: k */
    public static void m14437k(byte[][] bArr, byte[][] bArr2) {
        System.arraycopy(bArr[0], 12, bArr2[0], 0, 4);
        System.arraycopy(bArr[2], 12, bArr2[0], 4, 4);
        System.arraycopy(bArr[1], 12, bArr2[0], 8, 4);
        System.arraycopy(bArr[3], 12, bArr2[0], 12, 4);
        System.arraycopy(bArr[2], 0, bArr2[1], 0, 4);
        System.arraycopy(bArr[0], 0, bArr2[1], 4, 4);
        System.arraycopy(bArr[3], 0, bArr2[1], 8, 4);
        System.arraycopy(bArr[1], 0, bArr2[1], 12, 4);
        System.arraycopy(bArr[2], 4, bArr2[2], 0, 4);
        System.arraycopy(bArr[0], 4, bArr2[2], 4, 4);
        System.arraycopy(bArr[3], 4, bArr2[2], 8, 4);
        System.arraycopy(bArr[1], 4, bArr2[2], 12, 4);
        System.arraycopy(bArr[0], 8, bArr2[3], 0, 4);
        System.arraycopy(bArr[2], 8, bArr2[3], 4, 4);
        System.arraycopy(bArr[1], 8, bArr2[3], 8, 4);
        System.arraycopy(bArr[3], 8, bArr2[3], 12, 4);
    }

    @Override // h00.InterfaceC5263v
    /* JADX INFO: renamed from: b */
    public final String mo11224b() {
        return "Haraka-512";
    }

    @Override // h00.InterfaceC5263v
    /* JADX INFO: renamed from: c */
    public final int mo11225c(int i11, byte[] bArr) {
        if (this.f28449d != 64) {
            throw new IllegalStateException("input must be exactly 64 bytes");
        }
        if (bArr.length - i11 < 32) {
            throw new IllegalArgumentException("output too short to receive digest");
        }
        Class cls = Byte.TYPE;
        byte[][] bArr2 = (byte[][]) Array.newInstance((Class<?>) cls, 4, 16);
        byte[][] bArr3 = (byte[][]) Array.newInstance((Class<?>) cls, 4, 16);
        byte[] bArr4 = bArr2[0];
        byte[] bArr5 = this.f28448c;
        System.arraycopy(bArr5, 0, bArr4, 0, 16);
        System.arraycopy(bArr5, 16, bArr2[1], 0, 16);
        System.arraycopy(bArr5, 32, bArr2[2], 0, 16);
        System.arraycopy(bArr5, 48, bArr2[3], 0, 16);
        byte[] bArr6 = bArr2[0];
        byte[][] bArr7 = AbstractC6498m.f28463a;
        bArr2[0] = AbstractC6498m.m14443a(bArr6, bArr7[0]);
        bArr2[1] = AbstractC6498m.m14443a(bArr2[1], bArr7[1]);
        bArr2[2] = AbstractC6498m.m14443a(bArr2[2], bArr7[2]);
        bArr2[3] = AbstractC6498m.m14443a(bArr2[3], bArr7[3]);
        bArr2[0] = AbstractC6498m.m14443a(bArr2[0], bArr7[4]);
        bArr2[1] = AbstractC6498m.m14443a(bArr2[1], bArr7[5]);
        bArr2[2] = AbstractC6498m.m14443a(bArr2[2], bArr7[6]);
        bArr2[3] = AbstractC6498m.m14443a(bArr2[3], bArr7[7]);
        m14437k(bArr2, bArr3);
        bArr2[0] = AbstractC6498m.m14443a(bArr3[0], bArr7[8]);
        bArr2[1] = AbstractC6498m.m14443a(bArr3[1], bArr7[9]);
        bArr2[2] = AbstractC6498m.m14443a(bArr3[2], bArr7[10]);
        bArr2[3] = AbstractC6498m.m14443a(bArr3[3], bArr7[11]);
        bArr2[0] = AbstractC6498m.m14443a(bArr2[0], bArr7[12]);
        bArr2[1] = AbstractC6498m.m14443a(bArr2[1], bArr7[13]);
        bArr2[2] = AbstractC6498m.m14443a(bArr2[2], bArr7[14]);
        bArr2[3] = AbstractC6498m.m14443a(bArr2[3], bArr7[15]);
        m14437k(bArr2, bArr3);
        bArr2[0] = AbstractC6498m.m14443a(bArr3[0], bArr7[16]);
        bArr2[1] = AbstractC6498m.m14443a(bArr3[1], bArr7[17]);
        bArr2[2] = AbstractC6498m.m14443a(bArr3[2], bArr7[18]);
        bArr2[3] = AbstractC6498m.m14443a(bArr3[3], bArr7[19]);
        bArr2[0] = AbstractC6498m.m14443a(bArr2[0], bArr7[20]);
        bArr2[1] = AbstractC6498m.m14443a(bArr2[1], bArr7[21]);
        bArr2[2] = AbstractC6498m.m14443a(bArr2[2], bArr7[22]);
        bArr2[3] = AbstractC6498m.m14443a(bArr2[3], bArr7[23]);
        m14437k(bArr2, bArr3);
        bArr2[0] = AbstractC6498m.m14443a(bArr3[0], bArr7[24]);
        bArr2[1] = AbstractC6498m.m14443a(bArr3[1], bArr7[25]);
        bArr2[2] = AbstractC6498m.m14443a(bArr3[2], bArr7[26]);
        bArr2[3] = AbstractC6498m.m14443a(bArr3[3], bArr7[27]);
        bArr2[0] = AbstractC6498m.m14443a(bArr2[0], bArr7[28]);
        bArr2[1] = AbstractC6498m.m14443a(bArr2[1], bArr7[29]);
        bArr2[2] = AbstractC6498m.m14443a(bArr2[2], bArr7[30]);
        bArr2[3] = AbstractC6498m.m14443a(bArr2[3], bArr7[31]);
        m14437k(bArr2, bArr3);
        bArr2[0] = AbstractC6498m.m14443a(bArr3[0], bArr7[32]);
        bArr2[1] = AbstractC6498m.m14443a(bArr3[1], bArr7[33]);
        bArr2[2] = AbstractC6498m.m14443a(bArr3[2], bArr7[34]);
        bArr2[3] = AbstractC6498m.m14443a(bArr3[3], bArr7[35]);
        bArr2[0] = AbstractC6498m.m14443a(bArr2[0], bArr7[36]);
        bArr2[1] = AbstractC6498m.m14443a(bArr2[1], bArr7[37]);
        bArr2[2] = AbstractC6498m.m14443a(bArr2[2], bArr7[38]);
        bArr2[3] = AbstractC6498m.m14443a(bArr2[3], bArr7[39]);
        m14437k(bArr2, bArr3);
        AbstractC1064d.m2637Y(0, 0, bArr3[0], bArr5, bArr2[0]);
        AbstractC1064d.m2637Y(16, 0, bArr3[1], bArr5, bArr2[1]);
        AbstractC1064d.m2637Y(32, 0, bArr3[2], bArr5, bArr2[2]);
        AbstractC1064d.m2637Y(48, 0, bArr3[3], bArr5, bArr2[3]);
        System.arraycopy(bArr2[0], 8, bArr, i11, 8);
        System.arraycopy(bArr2[1], 8, bArr, i11 + 8, 8);
        System.arraycopy(bArr2[2], 0, bArr, i11 + 16, 8);
        System.arraycopy(bArr2[3], 0, bArr, i11 + 24, 8);
        reset();
        return 32;
    }

    @Override // h00.InterfaceC5263v
    /* JADX INFO: renamed from: d */
    public final void mo11226d(byte b9) {
        int i11 = this.f28449d;
        if (i11 > 63) {
            throw new IllegalArgumentException("total input cannot be more than 64 bytes");
        }
        this.f28449d = i11 + 1;
        this.f28448c[i11] = b9;
    }

    @Override // h00.InterfaceC5263v
    /* JADX INFO: renamed from: e */
    public final void mo11227e(int i11, int i12, byte[] bArr) {
        int i13 = this.f28449d;
        if (i13 > 64 - i12) {
            throw new IllegalArgumentException("total input cannot be more than 64 bytes");
        }
        System.arraycopy(bArr, i11, this.f28448c, i13, i12);
        this.f28449d += i12;
    }

    @Override // h00.InterfaceC5263v
    public final void reset() {
        this.f28449d = 0;
        AbstractC1064d.m2646g(this.f28448c);
    }

    public C6496l(C6496l c6496l) {
        c6496l.getClass();
        this.f28448c = AbstractC1064d.m2647h(c6496l.f28448c);
        this.f28449d = c6496l.f28449d;
    }
}
