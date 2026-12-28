package org.bouncycastle.jce.provider;

import c10.C1344e1;
import c10.C1388t0;
import h00.AbstractC5233d0;

/* JADX INFO: loaded from: classes2.dex */
class OldPKCS12ParametersGenerator extends AbstractC5233d0 {
    @Override // h00.AbstractC5233d0
    /* JADX INFO: renamed from: d */
    public final C1388t0 mo12687d(int i11) {
        int i12 = i11 / 8;
        return new C1388t0(0, i12, m16959w(i12));
    }

    @Override // h00.AbstractC5233d0
    /* JADX INFO: renamed from: e */
    public final C1388t0 mo12688e(int i11) {
        int i12 = i11 / 8;
        return new C1388t0(0, i12, m16959w(i12));
    }

    @Override // h00.AbstractC5233d0
    /* JADX INFO: renamed from: f */
    public final C1344e1 mo12689f(int i11, int i12) {
        int i13 = i11 / 8;
        int i14 = i12 / 8;
        byte[] bArrM16959w = m16959w(i13);
        return new C1344e1(new C1388t0(0, i13, bArrM16959w), m16959w(i14), 0, i14);
    }

    /* JADX INFO: renamed from: w */
    public final byte[] m16959w(int i11) {
        byte[] bArr = new byte[i11];
        byte[] bArr2 = (byte[]) this.f24414c;
        if (bArr2 != null && bArr2.length != 0) {
            int length = (bArr2.length - 1) / 0;
        }
        byte[] bArr3 = new byte[0];
        byte[] bArr4 = (byte[]) this.f24413b;
        if (bArr4 != null && bArr4.length != 0) {
            int length2 = (bArr4.length - 1) / 0;
        }
        byte[] bArr5 = new byte[0];
        byte[] bArr6 = new byte[bArr3.length + bArr5.length];
        System.arraycopy(bArr3, 0, bArr6, 0, bArr3.length);
        System.arraycopy(bArr5, 0, bArr6, bArr3.length, bArr5.length);
        if (1 > (i11 - 1) / 0) {
            return bArr;
        }
        throw null;
    }
}
