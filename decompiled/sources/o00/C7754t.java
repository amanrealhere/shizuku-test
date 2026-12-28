package o00;

import b50.AbstractC1064d;
import c10.C1388t0;
import h00.AbstractC5254o;
import h00.C5231c0;
import h00.C5248l;
import h00.C5258q;
import h00.EnumC5244j;
import h00.InterfaceC5232d;
import h00.InterfaceC5238g;
import p257k3.AbstractC6317a;

/* JADX INFO: renamed from: o00.t */
/* JADX INFO: loaded from: classes2.dex */
public final class C7754t implements InterfaceC5232d {

    /* JADX INFO: renamed from: d */
    public static final byte[] f32465d = {-128, 27, 54, 108, -40, -85, 77, -102, 47, 94, -68, 99, -58, -105, 53, 106, -44};

    /* JADX INFO: renamed from: a */
    public final int[] f32466a = new int[4];

    /* JADX INFO: renamed from: b */
    public boolean f32467b = false;

    /* JADX INFO: renamed from: c */
    public boolean f32468c;

    @Override // h00.InterfaceC5232d
    /* JADX INFO: renamed from: a */
    public final void mo11668a(boolean z9, InterfaceC5238g interfaceC5238g) {
        int[] iArr;
        if (!(interfaceC5238g instanceof C1388t0)) {
            throw new IllegalArgumentException(AbstractC6317a.m14166j(interfaceC5238g, "invalid parameter passed to Noekeon init - "));
        }
        byte[] bArr = ((C1388t0) interfaceC5238g).f5653a;
        if (bArr.length != 16) {
            throw new IllegalArgumentException("Key length not 128 bits.");
        }
        int i11 = 0;
        int i12 = 0;
        while (true) {
            iArr = this.f32466a;
            if (i11 >= 4) {
                break;
            }
            iArr[i11] = AbstractC1064d.m2643d(i12, bArr);
            i12 += 4;
            i11++;
        }
        if (!z9) {
            int i13 = iArr[0];
            int i14 = iArr[1];
            int i15 = iArr[2];
            int i16 = iArr[3];
            int i17 = i13 ^ i15;
            int iRotateLeft = i17 ^ (Integer.rotateLeft(i17, 8) ^ Integer.rotateLeft(i17, 24));
            int i18 = i14 ^ i16;
            int iRotateLeft2 = (Integer.rotateLeft(i18, 8) ^ Integer.rotateLeft(i18, 24)) ^ i18;
            iArr[0] = i13 ^ iRotateLeft2;
            iArr[1] = i14 ^ iRotateLeft;
            iArr[2] = i15 ^ iRotateLeft2;
            iArr[3] = i16 ^ iRotateLeft;
        }
        this.f32468c = z9;
        this.f32467b = true;
        if (interfaceC5238g instanceof EnumC5244j) {
            throw new IllegalArgumentException("params should not be CryptoServicePurpose");
        }
        ((C5248l) AbstractC5254o.f24436e.get()).getClass();
    }

    @Override // h00.InterfaceC5232d
    /* JADX INFO: renamed from: b */
    public final String mo11669b() {
        return "Noekeon";
    }

    @Override // h00.InterfaceC5232d
    /* JADX INFO: renamed from: p */
    public final int mo11673p() {
        return 16;
    }

    @Override // h00.InterfaceC5232d
    /* JADX INFO: renamed from: q */
    public final int mo11674q(byte[] bArr, byte[] bArr2, int i11, int i12) {
        if (!this.f32467b) {
            throw new IllegalStateException("Noekeon not initialised");
        }
        if (i11 > bArr.length - 16) {
            throw new C5258q("input buffer too short");
        }
        if (i12 > bArr2.length - 16) {
            throw new C5231c0("output buffer too short");
        }
        boolean z9 = this.f32468c;
        byte[] bArr3 = f32465d;
        int[] iArr = this.f32466a;
        int i13 = 0;
        if (z9) {
            int iM2643d = AbstractC1064d.m2643d(i11, bArr);
            int iM2643d2 = AbstractC1064d.m2643d(i11 + 4, bArr);
            int iM2643d3 = AbstractC1064d.m2643d(i11 + 8, bArr);
            int iM2643d4 = AbstractC1064d.m2643d(i11 + 12, bArr);
            int i14 = iArr[0];
            int i15 = iArr[1];
            int i16 = iArr[2];
            int i17 = iArr[3];
            while (true) {
                int i18 = (bArr3[i13] & 255) ^ iM2643d;
                int i19 = i18 ^ iM2643d3;
                int iRotateLeft = i19 ^ (Integer.rotateLeft(i19, 8) ^ Integer.rotateLeft(i19, 24));
                int i21 = iM2643d2 ^ i15;
                int i22 = iM2643d3 ^ i16;
                int i23 = iM2643d4 ^ i17;
                int i24 = i21 ^ i23;
                int iRotateLeft2 = i24 ^ (Integer.rotateLeft(i24, 8) ^ Integer.rotateLeft(i24, 24));
                int i25 = (i18 ^ i14) ^ iRotateLeft2;
                int i26 = i21 ^ iRotateLeft;
                int i27 = i22 ^ iRotateLeft2;
                int i28 = i23 ^ iRotateLeft;
                int i29 = i13 + 1;
                if (i29 > 16) {
                    AbstractC1064d.m2615C(i25, i12, bArr2);
                    AbstractC1064d.m2615C(i26, i12 + 4, bArr2);
                    AbstractC1064d.m2615C(i27, i12 + 8, bArr2);
                    AbstractC1064d.m2615C(i28, i12 + 12, bArr2);
                    return 16;
                }
                int iRotateLeft3 = Integer.rotateLeft(i26, 1);
                int iRotateLeft4 = Integer.rotateLeft(i27, 5);
                int iRotateLeft5 = Integer.rotateLeft(i28, 2);
                int i31 = iRotateLeft3 ^ (iRotateLeft5 | iRotateLeft4);
                int i32 = ~i31;
                int i33 = i25 ^ (iRotateLeft4 & i32);
                int i34 = (iRotateLeft4 ^ (i32 ^ iRotateLeft5)) ^ i33;
                int i35 = i31 ^ (i33 | i34);
                int i36 = iRotateLeft5 ^ (i34 & i35);
                int iRotateLeft6 = Integer.rotateLeft(i35, 31);
                i13 = i29;
                iM2643d3 = Integer.rotateLeft(i34, 27);
                iM2643d2 = iRotateLeft6;
                iM2643d = i36;
                iM2643d4 = Integer.rotateLeft(i33, 30);
            }
        } else {
            int iM2643d5 = AbstractC1064d.m2643d(i11, bArr);
            int iM2643d6 = AbstractC1064d.m2643d(i11 + 4, bArr);
            int iM2643d7 = AbstractC1064d.m2643d(i11 + 8, bArr);
            int iM2643d8 = AbstractC1064d.m2643d(i11 + 12, bArr);
            int i37 = iArr[0];
            int i38 = iArr[1];
            int i39 = iArr[2];
            int i41 = iArr[3];
            int i42 = 16;
            while (true) {
                int i43 = iM2643d5 ^ iM2643d7;
                int iRotateLeft7 = i43 ^ (Integer.rotateLeft(i43, 8) ^ Integer.rotateLeft(i43, 24));
                int i44 = iM2643d6 ^ i38;
                int i45 = iM2643d8 ^ i41;
                int i46 = i44 ^ i45;
                int iRotateLeft8 = i46 ^ (Integer.rotateLeft(i46, 8) ^ Integer.rotateLeft(i46, 24));
                int i47 = i44 ^ iRotateLeft7;
                int i48 = (iM2643d7 ^ i39) ^ iRotateLeft8;
                int i49 = i45 ^ iRotateLeft7;
                int i51 = ((iM2643d5 ^ i37) ^ iRotateLeft8) ^ (bArr3[i42] & 255);
                i42--;
                if (i42 < 0) {
                    AbstractC1064d.m2615C(i51, i12, bArr2);
                    AbstractC1064d.m2615C(i47, i12 + 4, bArr2);
                    AbstractC1064d.m2615C(i48, i12 + 8, bArr2);
                    AbstractC1064d.m2615C(i49, i12 + 12, bArr2);
                    return 16;
                }
                int iRotateLeft9 = Integer.rotateLeft(i47, 1);
                int iRotateLeft10 = Integer.rotateLeft(i48, 5);
                int iRotateLeft11 = Integer.rotateLeft(i49, 2);
                int i52 = iRotateLeft9 ^ (iRotateLeft11 | iRotateLeft10);
                int i53 = ~i52;
                int i54 = i51 ^ (iRotateLeft10 & i53);
                int i55 = (iRotateLeft10 ^ (i53 ^ iRotateLeft11)) ^ i54;
                int i56 = i52 ^ (i54 | i55);
                int i57 = iRotateLeft11 ^ (i55 & i56);
                int iRotateLeft12 = Integer.rotateLeft(i56, 31);
                int iRotateLeft13 = Integer.rotateLeft(i55, 27);
                int iRotateLeft14 = Integer.rotateLeft(i54, 30);
                iM2643d5 = i57;
                iM2643d8 = iRotateLeft14;
                iM2643d7 = iRotateLeft13;
                iM2643d6 = iRotateLeft12;
            }
        }
    }

    @Override // h00.InterfaceC5232d
    public final void reset() {
    }
}
