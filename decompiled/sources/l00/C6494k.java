package l00;

import b50.AbstractC1064d;
import h00.AbstractC5254o;
import h00.EnumC5244j;
import java.lang.reflect.Array;

/* JADX INFO: renamed from: l00.k */
/* JADX INFO: loaded from: classes2.dex */
public final class C6494k extends AbstractC6498m {

    /* JADX INFO: renamed from: c */
    public final byte[] f28435c;

    /* JADX INFO: renamed from: d */
    public int f28436d;

    /* JADX INFO: renamed from: e */
    public final EnumC5244j f28437e;

    public C6494k() {
        this.f28437e = EnumC5244j.ANY;
        this.f28435c = new byte[32];
        AbstractC6503o0.m14460a(this);
        AbstractC5254o.m12721a();
    }

    /* JADX INFO: renamed from: k */
    public static void m14429k(byte[][] bArr, byte[][] bArr2) {
        System.arraycopy(bArr[0], 0, bArr2[0], 0, 4);
        System.arraycopy(bArr[1], 0, bArr2[0], 4, 4);
        System.arraycopy(bArr[0], 4, bArr2[0], 8, 4);
        System.arraycopy(bArr[1], 4, bArr2[0], 12, 4);
        System.arraycopy(bArr[0], 8, bArr2[1], 0, 4);
        System.arraycopy(bArr[1], 8, bArr2[1], 4, 4);
        System.arraycopy(bArr[0], 12, bArr2[1], 8, 4);
        System.arraycopy(bArr[1], 12, bArr2[1], 12, 4);
    }

    @Override // h00.InterfaceC5263v
    /* JADX INFO: renamed from: b */
    public final String mo11224b() {
        return "Haraka-256";
    }

    @Override // h00.InterfaceC5263v
    /* JADX INFO: renamed from: c */
    public final int mo11225c(int i11, byte[] bArr) {
        if (this.f28436d != 32) {
            throw new IllegalStateException("input must be exactly 32 bytes");
        }
        if (bArr.length - i11 < 32) {
            throw new IllegalArgumentException("output too short to receive digest");
        }
        Class cls = Byte.TYPE;
        byte[][] bArr2 = (byte[][]) Array.newInstance((Class<?>) cls, 2, 16);
        byte[][] bArr3 = (byte[][]) Array.newInstance((Class<?>) cls, 2, 16);
        byte[] bArr4 = bArr2[0];
        byte[] bArr5 = this.f28435c;
        System.arraycopy(bArr5, 0, bArr4, 0, 16);
        System.arraycopy(bArr5, 16, bArr2[1], 0, 16);
        byte[] bArr6 = bArr2[0];
        byte[][] bArr7 = AbstractC6498m.f28463a;
        bArr2[0] = AbstractC6498m.m14443a(bArr6, bArr7[0]);
        bArr2[1] = AbstractC6498m.m14443a(bArr2[1], bArr7[1]);
        bArr2[0] = AbstractC6498m.m14443a(bArr2[0], bArr7[2]);
        bArr2[1] = AbstractC6498m.m14443a(bArr2[1], bArr7[3]);
        m14429k(bArr2, bArr3);
        bArr2[0] = AbstractC6498m.m14443a(bArr3[0], bArr7[4]);
        bArr2[1] = AbstractC6498m.m14443a(bArr3[1], bArr7[5]);
        bArr2[0] = AbstractC6498m.m14443a(bArr2[0], bArr7[6]);
        bArr2[1] = AbstractC6498m.m14443a(bArr2[1], bArr7[7]);
        m14429k(bArr2, bArr3);
        bArr2[0] = AbstractC6498m.m14443a(bArr3[0], bArr7[8]);
        bArr2[1] = AbstractC6498m.m14443a(bArr3[1], bArr7[9]);
        bArr2[0] = AbstractC6498m.m14443a(bArr2[0], bArr7[10]);
        bArr2[1] = AbstractC6498m.m14443a(bArr2[1], bArr7[11]);
        m14429k(bArr2, bArr3);
        bArr2[0] = AbstractC6498m.m14443a(bArr3[0], bArr7[12]);
        bArr2[1] = AbstractC6498m.m14443a(bArr3[1], bArr7[13]);
        bArr2[0] = AbstractC6498m.m14443a(bArr2[0], bArr7[14]);
        bArr2[1] = AbstractC6498m.m14443a(bArr2[1], bArr7[15]);
        m14429k(bArr2, bArr3);
        bArr2[0] = AbstractC6498m.m14443a(bArr3[0], bArr7[16]);
        bArr2[1] = AbstractC6498m.m14443a(bArr3[1], bArr7[17]);
        bArr2[0] = AbstractC6498m.m14443a(bArr2[0], bArr7[18]);
        bArr2[1] = AbstractC6498m.m14443a(bArr2[1], bArr7[19]);
        m14429k(bArr2, bArr3);
        AbstractC1064d.m2637Y(0, i11, bArr3[0], bArr5, bArr);
        AbstractC1064d.m2637Y(16, i11 + 16, bArr3[1], bArr5, bArr);
        reset();
        return 32;
    }

    @Override // h00.InterfaceC5263v
    /* JADX INFO: renamed from: d */
    public final void mo11226d(byte b9) {
        int i11 = this.f28436d;
        if (i11 > 31) {
            throw new IllegalArgumentException("total input cannot be more than 32 bytes");
        }
        this.f28436d = i11 + 1;
        this.f28435c[i11] = b9;
    }

    @Override // h00.InterfaceC5263v
    /* JADX INFO: renamed from: e */
    public final void mo11227e(int i11, int i12, byte[] bArr) {
        int i13 = this.f28436d;
        if (i13 > 32 - i12) {
            throw new IllegalArgumentException("total input cannot be more than 32 bytes");
        }
        System.arraycopy(bArr, i11, this.f28435c, i13, i12);
        this.f28436d += i12;
    }

    @Override // h00.InterfaceC5263v
    public final void reset() {
        this.f28436d = 0;
        AbstractC1064d.m2646g(this.f28435c);
    }

    public C6494k(C6494k c6494k) {
        this.f28437e = c6494k.f28437e;
        this.f28435c = AbstractC1064d.m2647h(c6494k.f28435c);
        this.f28436d = c6494k.f28436d;
        AbstractC6503o0.m14460a(this);
        AbstractC5254o.m12721a();
    }
}
