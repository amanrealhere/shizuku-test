package o00;

import b50.AbstractC1064d;
import c10.C1388t0;
import h00.AbstractC5254o;
import h00.C5248l;
import h00.C5258q;
import h00.EnumC5244j;
import h00.InterfaceC5232d;
import h00.InterfaceC5238g;
import java.lang.reflect.Array;
import p257k3.AbstractC6317a;

/* JADX INFO: renamed from: o00.s */
/* JADX INFO: loaded from: classes2.dex */
public final class C7752s implements InterfaceC5232d {

    /* JADX INFO: renamed from: e */
    public static final int[] f32455e = {-1007687205, 1147300610, 2044886154, 2027892972, 1902027934, -947529206, -531697110, -440137385};

    /* JADX INFO: renamed from: a */
    public final int[] f32456a = new int[4];

    /* JADX INFO: renamed from: b */
    public int f32457b;

    /* JADX INFO: renamed from: c */
    public int[][] f32458c;

    /* JADX INFO: renamed from: d */
    public boolean f32459d;

    /* JADX INFO: renamed from: c */
    public static void m16419c(int i11, boolean z9, byte[] bArr) {
        int length = bArr == null ? 0 : bArr.length;
        int i12 = i11 + 16;
        if (i11 < 0 || i12 < 0 || i12 > length) {
            if (!z9) {
                throw new C5258q("Input buffer too short.");
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public static int m16420d(int i11, int i12) {
        return (i11 >>> (32 - i12)) | (i11 << i12);
    }

    @Override // h00.InterfaceC5232d
    /* JADX INFO: renamed from: a */
    public final void mo11668a(boolean z9, InterfaceC5238g interfaceC5238g) {
        if (!(interfaceC5238g instanceof C1388t0)) {
            throw new IllegalArgumentException(AbstractC6317a.m14166j(interfaceC5238g, "Invalid parameter passed to LEA init - "));
        }
        byte[] bArr = ((C1388t0) interfaceC5238g).f5653a;
        int length = bArr.length;
        if ((length << 1) % 16 != 0 || length < 16 || length > 32) {
            throw new IllegalArgumentException("KeyBitSize must be 128, 192 or 256");
        }
        this.f32459d = z9;
        if (interfaceC5238g instanceof EnumC5244j) {
            throw new IllegalArgumentException("params should not be CryptoServicePurpose");
        }
        ((C5248l) AbstractC5254o.f24436e.get()).getClass();
        int i11 = 1;
        int length2 = (bArr.length >> 1) + 16;
        this.f32457b = length2;
        char c11 = 0;
        this.f32458c = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, length2, 6);
        int length3 = bArr.length / 4;
        int[] iArr = new int[length3];
        AbstractC1064d.m2623K(bArr, 0, iArr, 0, length3);
        int[] iArr2 = f32455e;
        if (length3 == 4) {
            for (int i12 = 0; i12 < this.f32457b; i12++) {
                int iM16420d = m16420d(iArr2[i12 & 3], i12);
                iArr[0] = m16420d(iArr[0] + iM16420d, 1);
                iArr[1] = m16420d(m16420d(iM16420d, 1) + iArr[1], 3);
                iArr[2] = m16420d(m16420d(iM16420d, 2) + iArr[2], 6);
                iArr[3] = m16420d(m16420d(iM16420d, 3) + iArr[3], 11);
                int[] iArr3 = this.f32458c[i12];
                iArr3[0] = iArr[0];
                iArr3[1] = iArr[1];
                iArr3[2] = iArr[2];
                int i13 = iArr[1];
                iArr3[3] = i13;
                iArr3[4] = iArr[3];
                iArr3[5] = i13;
            }
            return;
        }
        if (length3 == 6) {
            int i14 = 1;
            int i15 = 0;
            int i16 = 0;
            while (i16 < this.f32457b) {
                int iM16420d2 = m16420d(iArr2[i16 % 6], i16);
                int i17 = i15;
                int i18 = i14;
                iArr[i17] = m16420d(m16420d(iM16420d2, i17) + iArr[i15], i18);
                iArr[i18] = m16420d(m16420d(iM16420d2, i18) + iArr[i18], 3);
                iArr[2] = m16420d(m16420d(iM16420d2, 2) + iArr[2], 6);
                iArr[3] = m16420d(m16420d(iM16420d2, 3) + iArr[3], 11);
                iArr[4] = m16420d(m16420d(iM16420d2, 4) + iArr[4], 13);
                iArr[5] = m16420d(m16420d(iM16420d2, 5) + iArr[5], 17);
                System.arraycopy(iArr, 0, this.f32458c[i16], 0, 6);
                i16++;
                i15 = 0;
                i14 = 1;
            }
            return;
        }
        int i19 = 0;
        int i21 = 0;
        while (i19 < this.f32457b) {
            int iM16420d3 = m16420d(iArr2[i19 & 7], i19);
            char c12 = c11;
            int[] iArr4 = this.f32458c[i19];
            int i22 = i21 & 7;
            int iM16420d4 = m16420d(iArr[i22] + iM16420d3, i11);
            iArr4[c12] = iM16420d4;
            iArr[i22] = iM16420d4;
            int i23 = (i21 + 1) & 7;
            int i24 = i11;
            int iM16420d5 = m16420d(m16420d(iM16420d3, i11) + iArr[i23], 3);
            iArr4[i24] = iM16420d5;
            iArr[i23] = iM16420d5;
            int i25 = (i21 + 2) & 7;
            int iM16420d6 = m16420d(m16420d(iM16420d3, 2) + iArr[i25], 6);
            iArr4[2] = iM16420d6;
            iArr[i25] = iM16420d6;
            int i26 = (i21 + 3) & 7;
            int iM16420d7 = m16420d(m16420d(iM16420d3, 3) + iArr[i26], 11);
            iArr4[3] = iM16420d7;
            iArr[i26] = iM16420d7;
            int i27 = (i21 + 4) & 7;
            int iM16420d8 = m16420d(m16420d(iM16420d3, 4) + iArr[i27], 13);
            iArr4[4] = iM16420d8;
            iArr[i27] = iM16420d8;
            int i28 = (i21 + 5) & 7;
            int iM16420d9 = m16420d(m16420d(iM16420d3, 5) + iArr[i28], 17);
            iArr4[5] = iM16420d9;
            i21 += 6;
            iArr[i28] = iM16420d9;
            i19++;
            c11 = c12;
            i11 = i24;
        }
    }

    @Override // h00.InterfaceC5232d
    /* JADX INFO: renamed from: b */
    public final String mo11669b() {
        return "LEA";
    }

    @Override // h00.InterfaceC5232d
    /* JADX INFO: renamed from: p */
    public final int mo11673p() {
        return 16;
    }

    @Override // h00.InterfaceC5232d
    /* JADX INFO: renamed from: q */
    public final int mo11674q(byte[] bArr, byte[] bArr2, int i11, int i12) {
        m16419c(i11, false, bArr);
        m16419c(i12, true, bArr2);
        boolean z9 = this.f32459d;
        int[] iArr = this.f32456a;
        if (z9) {
            AbstractC1064d.m2623K(bArr, i11, iArr, 0, 4);
            for (int i13 = 0; i13 < this.f32457b; i13++) {
                int[] iArr2 = this.f32458c[i13];
                int i14 = (i13 + 3) % 4;
                int i15 = i14 == 0 ? 3 : i14 - 1;
                int i16 = (iArr[i15] ^ iArr2[4]) + (iArr[i14] ^ iArr2[5]);
                iArr[i14] = (i16 << 29) | (i16 >>> 3);
                int i17 = i15 == 0 ? 3 : i15 - 1;
                int i18 = (iArr[i17] ^ iArr2[2]) + (iArr[i15] ^ iArr2[3]);
                iArr[i15] = (i18 << 27) | (i18 >>> 5);
                iArr[i17] = m16420d((iArr[i17 == 0 ? 3 : i17 - 1] ^ iArr2[0]) + (iArr2[1] ^ iArr[i17]), 9);
            }
            AbstractC1064d.m2619G(i12, bArr2, iArr);
            return 16;
        }
        AbstractC1064d.m2623K(bArr, i11, iArr, 0, 4);
        for (int i19 = this.f32457b - 1; i19 >= 0; i19--) {
            int[] iArr3 = this.f32458c[i19];
            int i21 = i19 % 4;
            int i22 = i21 == 3 ? 0 : i21 + 1;
            int i23 = iArr[i22];
            iArr[i22] = iArr3[1] ^ (((i23 << 23) | (i23 >>> 9)) - (iArr[i21] ^ iArr3[0]));
            int i24 = i22 == 3 ? 0 : i22 + 1;
            iArr[i24] = iArr3[3] ^ (m16420d(iArr[i24], 5) - (iArr[i22] ^ iArr3[2]));
            int i25 = i24 == 3 ? 0 : i24 + 1;
            iArr[i25] = iArr3[5] ^ (m16420d(iArr[i25], 3) - (iArr[i24] ^ iArr3[4]));
        }
        AbstractC1064d.m2619G(i12, bArr2, iArr);
        return 16;
    }

    @Override // h00.InterfaceC5232d
    public final void reset() {
    }
}
