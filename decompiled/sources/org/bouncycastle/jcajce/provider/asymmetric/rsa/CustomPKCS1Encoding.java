package org.bouncycastle.jcajce.provider.asymmetric.rsa;

import b50.AbstractC1068h;
import c10.AbstractC1333b;
import c10.C1347f1;
import com.samsung.android.sdk.cover.ScoverState;
import h00.AbstractC5254o;
import h00.InterfaceC5226a;
import h00.InterfaceC5238g;
import java.security.SecureRandom;
import java.util.Arrays;
import o00.C7756u;
import o00.C7761z;

/* JADX INFO: loaded from: classes2.dex */
class CustomPKCS1Encoding implements InterfaceC5226a {

    /* JADX INFO: renamed from: a */
    public SecureRandom f33241a;

    /* JADX INFO: renamed from: b */
    public final C7761z f33242b;

    /* JADX INFO: renamed from: c */
    public boolean f33243c;

    /* JADX INFO: renamed from: d */
    public boolean f33244d;

    /* JADX INFO: renamed from: e */
    public final boolean f33245e;

    /* JADX INFO: renamed from: f */
    public byte[] f33246f;

    public CustomPKCS1Encoding(C7761z c7761z) {
        this.f33242b = c7761z;
        this.f33245e = AbstractC1068h.m2670d("org.bouncycastle.pkcs1.not_strict", true) ? false : !AbstractC1068h.m2670d("org.bouncycastle.pkcs1.strict", false);
    }

    @Override // h00.InterfaceC5226a
    /* JADX INFO: renamed from: a */
    public final void mo3107a(boolean z9, InterfaceC5238g interfaceC5238g) {
        AbstractC1333b abstractC1333b;
        if (interfaceC5238g instanceof C1347f1) {
            C1347f1 c1347f1 = (C1347f1) interfaceC5238g;
            this.f33241a = c1347f1.f5521a;
            abstractC1333b = (AbstractC1333b) c1347f1.f5522b;
        } else {
            abstractC1333b = (AbstractC1333b) interfaceC5238g;
            if (!abstractC1333b.f5474a && z9) {
                this.f33241a = AbstractC5254o.m12722b();
            }
        }
        C7761z c7761z = this.f33242b;
        c7761z.mo3107a(z9, interfaceC5238g);
        this.f33244d = abstractC1333b.f5474a;
        this.f33243c = z9;
        this.f33246f = new byte[c7761z.f32507a.m16439l()];
    }

    @Override // h00.InterfaceC5226a
    /* JADX INFO: renamed from: d */
    public final int mo3110d() {
        int iM16438k = this.f33242b.f32507a.m16438k();
        return this.f33243c ? iM16438k - 10 : iM16438k;
    }

    @Override // h00.InterfaceC5226a
    /* JADX INFO: renamed from: e */
    public final byte[] mo3111e(int i11, int i12, byte[] bArr) {
        int i13;
        int i14;
        int length;
        C7761z c7761z = this.f33242b;
        C7756u c7756u = c7761z.f32507a;
        if (this.f33243c) {
            if (i12 > mo3110d()) {
                throw new IllegalArgumentException("input data too large");
            }
            int iM16438k = c7756u.m16438k();
            byte[] bArr2 = new byte[iM16438k];
            if (this.f33244d) {
                bArr2[0] = 1;
                for (int i15 = 1; i15 != (iM16438k - i12) - 1; i15++) {
                    bArr2[i15] = -1;
                }
            } else {
                this.f33241a.nextBytes(bArr2);
                bArr2[0] = 2;
                for (int i16 = 1; i16 != (iM16438k - i12) - 1; i16++) {
                    while (bArr2[i16] == 0) {
                        bArr2[i16] = (byte) this.f33241a.nextInt();
                    }
                }
            }
            int i17 = iM16438k - i12;
            bArr2[i17 - 1] = 0;
            System.arraycopy(bArr, i11, bArr2, i17, i12);
            return c7761z.mo3111e(0, iM16438k, bArr2);
        }
        int iM16439l = c7756u.m16439l();
        byte[] bArrMo3111e = c7761z.mo3111e(i11, i12, bArr);
        boolean z9 = (bArrMo3111e.length != iM16439l) & this.f33245e;
        byte[] bArr3 = bArrMo3111e.length < iM16439l ? this.f33246f : bArrMo3111e;
        if (this.f33244d) {
            int i18 = -((bArr3[0] & ScoverState.TYPE_NFC_SMART_COVER) ^ 2);
            i13 = 0;
            int i19 = 0;
            for (int i21 = 1; i21 < bArr3.length; i21++) {
                int i22 = ((bArr3[i21] & ScoverState.TYPE_NFC_SMART_COVER) - 1) >> 31;
                i13 ^= ((~i19) & i21) & i22;
                i19 |= i22;
            }
            i14 = i18 | (i13 - 9);
            length = bArr3.length;
        } else {
            int i23 = -((bArr3[0] & ScoverState.TYPE_NFC_SMART_COVER) ^ 1);
            i13 = 0;
            int i24 = 0;
            for (int i25 = 1; i25 < bArr3.length; i25++) {
                int i26 = bArr3[i25] & ScoverState.TYPE_NFC_SMART_COVER;
                int i27 = (i26 - 1) >> 31;
                int i28 = ((i26 ^ ScoverState.TYPE_NFC_SMART_COVER) - 1) >> 31;
                i13 ^= ((~i24) & i25) & i27;
                i24 |= i27;
                i23 |= ~(i28 | i24);
            }
            i14 = i23 | (i13 - 9);
            length = bArr3.length;
        }
        int i29 = (i14 >> 31) | ((length - 1) - i13);
        if (z9 || (i29 < 0)) {
            Arrays.fill(bArrMo3111e, (byte) 0);
            byte[] bArr4 = this.f33246f;
            Arrays.fill(bArr4, 0, Math.max(0, bArr4.length - bArrMo3111e.length), (byte) 0);
            return null;
        }
        try {
            byte[] bArr5 = new byte[i29];
            System.arraycopy(bArr3, bArr3.length - i29, bArr5, 0, i29);
            return bArr5;
        } finally {
            Arrays.fill(bArrMo3111e, (byte) 0);
            byte[] bArr6 = this.f33246f;
            Arrays.fill(bArr6, 0, Math.max(0, bArr6.length - bArrMo3111e.length), (byte) 0);
        }
    }

    @Override // h00.InterfaceC5226a
    /* JADX INFO: renamed from: f */
    public final int mo3112f() {
        int iM16439l = this.f33242b.f32507a.m16439l();
        return this.f33243c ? iM16439l : iM16439l - 10;
    }
}
