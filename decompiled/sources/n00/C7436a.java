package n00;

import c10.C1347f1;
import c10.C1368m1;
import com.samsung.android.sdk.cover.ScoverState;
import h00.C5265x;
import h00.InterfaceC5226a;
import h00.InterfaceC5238g;
import java.math.BigInteger;
import p474u9.AbstractC10177l0;

/* JADX INFO: renamed from: n00.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C7436a implements InterfaceC5226a {

    /* JADX INFO: renamed from: a */
    public final InterfaceC5226a f31120a;

    /* JADX INFO: renamed from: b */
    public boolean f31121b;

    /* JADX INFO: renamed from: c */
    public int f31122c;

    /* JADX INFO: renamed from: d */
    public int f31123d = 0;

    /* JADX INFO: renamed from: e */
    public BigInteger f31124e;

    /* JADX INFO: renamed from: f */
    public static final BigInteger f31118f = BigInteger.valueOf(16);

    /* JADX INFO: renamed from: s */
    public static final BigInteger f31119s = BigInteger.valueOf(6);

    /* JADX INFO: renamed from: H */
    public static final byte[] f31116H = {14, 3, 5, 8, 9, 4, 2, 15, 0, 13, 11, 6, 7, 10, 12, 1};

    /* JADX INFO: renamed from: L */
    public static final byte[] f31117L = {8, 15, 6, 1, 5, 2, 11, 12, 3, 4, 13, 10, 14, 9, 0, 7};

    public C7436a(InterfaceC5226a interfaceC5226a) {
        this.f31120a = interfaceC5226a;
    }

    @Override // h00.InterfaceC5226a
    /* JADX INFO: renamed from: a */
    public final void mo3107a(boolean z9, InterfaceC5238g interfaceC5238g) {
        C1368m1 c1368m1 = interfaceC5238g instanceof C1347f1 ? (C1368m1) ((C1347f1) interfaceC5238g).f5522b : (C1368m1) interfaceC5238g;
        this.f31120a.mo3107a(z9, interfaceC5238g);
        BigInteger bigInteger = c1368m1.f5571b;
        this.f31124e = bigInteger;
        this.f31122c = bigInteger.bitLength();
        this.f31121b = z9;
    }

    @Override // h00.InterfaceC5226a
    /* JADX INFO: renamed from: d */
    public final int mo3110d() {
        int iMo3110d = this.f31120a.mo3110d();
        return this.f31121b ? (iMo3110d + 1) / 2 : iMo3110d;
    }

    @Override // h00.InterfaceC5226a
    /* JADX INFO: renamed from: e */
    public final byte[] mo3111e(int i11, int i12, byte[] bArr) throws C5265x {
        int i13;
        boolean z9 = this.f31121b;
        InterfaceC5226a interfaceC5226a = this.f31120a;
        byte[] bArr2 = f31116H;
        if (z9) {
            int i14 = this.f31122c;
            int i15 = (i14 + 7) / 8;
            byte[] bArr3 = new byte[i15];
            int i16 = this.f31123d + 1;
            int i17 = (i14 + 13) / 16;
            int i18 = 0;
            while (i18 < i17) {
                if (i18 > i17 - i12) {
                    int i19 = i17 - i18;
                    System.arraycopy(bArr, (i11 + i12) - i19, bArr3, i15 - i17, i19);
                } else {
                    System.arraycopy(bArr, i11, bArr3, i15 - (i18 + i12), i12);
                }
                i18 += i12;
            }
            for (int i21 = i15 - (i17 * 2); i21 != i15; i21 += 2) {
                byte b9 = bArr3[(i21 / 2) + (i15 - i17)];
                bArr3[i21] = (byte) ((bArr2[(b9 & 255) >>> 4] << 4) | bArr2[b9 & 15]);
                bArr3[i21 + 1] = b9;
            }
            int i22 = i15 - (i12 * 2);
            bArr3[i22] = (byte) (bArr3[i22] ^ i16);
            int i23 = i15 - 1;
            bArr3[i23] = (byte) ((bArr3[i23] << 4) | 6);
            int i24 = 8 - ((this.f31122c - 1) % 8);
            if (i24 != 8) {
                byte b11 = (byte) (bArr3[0] & (ScoverState.TYPE_NFC_SMART_COVER >>> i24));
                bArr3[0] = b11;
                bArr3[0] = (byte) ((128 >>> i24) | b11);
                i13 = 0;
            } else {
                bArr3[0] = 0;
                bArr3[1] = (byte) (bArr3[1] | 128);
                i13 = 1;
            }
            return interfaceC5226a.mo3111e(i13, i15 - i13, bArr3);
        }
        byte[] bArrMo3111e = interfaceC5226a.mo3111e(i11, i12, bArr);
        int i25 = (this.f31122c + 13) / 16;
        BigInteger bigInteger = new BigInteger(1, bArrMo3111e);
        BigInteger bigInteger2 = f31118f;
        BigInteger bigIntegerMod = bigInteger.mod(bigInteger2);
        BigInteger bigInteger3 = f31119s;
        if (!bigIntegerMod.equals(bigInteger3)) {
            if (!this.f31124e.subtract(bigInteger).mod(bigInteger2).equals(bigInteger3)) {
                throw new C5265x("resulting integer iS or (modulus - iS) is not congruent to 6 mod 16");
            }
            bigInteger = this.f31124e.subtract(bigInteger);
        }
        byte[] byteArray = bigInteger.toByteArray();
        if (byteArray[0] == 0) {
            int length = byteArray.length - 1;
            byte[] bArr4 = new byte[length];
            System.arraycopy(byteArray, 1, bArr4, 0, length);
            byteArray = bArr4;
        }
        if ((byteArray[byteArray.length - 1] & 15) != 6) {
            throw new C5265x("invalid forcing byte in block");
        }
        byteArray[byteArray.length - 1] = (byte) (((byteArray[byteArray.length - 1] & 255) >>> 4) | (f31117L[(byteArray[byteArray.length - 2] & 255) >> 4] << 4));
        byte b12 = byteArray[1];
        byteArray[0] = (byte) (bArr2[b12 & 15] | (bArr2[(b12 & 255) >>> 4] << 4));
        int i26 = 1;
        boolean z11 = false;
        int i27 = 0;
        for (int length2 = byteArray.length - 1; length2 >= byteArray.length - (i25 * 2); length2 -= 2) {
            byte b13 = byteArray[length2];
            int i28 = length2 - 1;
            int i29 = ((bArr2[b13 & 15] | (bArr2[(b13 & 255) >>> 4] << 4)) ^ byteArray[i28]) & ScoverState.TYPE_NFC_SMART_COVER;
            if (i29 != 0) {
                if (z11) {
                    throw new C5265x("invalid tsums in block");
                }
                i26 = i29;
                z11 = true;
                i27 = i28;
            }
        }
        byteArray[i27] = 0;
        int length3 = (byteArray.length - i27) / 2;
        byte[] bArr5 = new byte[length3];
        for (int i31 = 0; i31 < length3; i31++) {
            bArr5[i31] = byteArray[AbstractC10177l0.m19434B(i31, 2, i27, 1)];
        }
        this.f31123d = i26 - 1;
        return bArr5;
    }

    @Override // h00.InterfaceC5226a
    /* JADX INFO: renamed from: f */
    public final int mo3112f() {
        int iMo3112f = this.f31120a.mo3112f();
        return this.f31121b ? iMo3112f : (iMo3112f + 1) / 2;
    }
}
