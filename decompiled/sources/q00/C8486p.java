package q00;

import c10.C1344e1;
import c10.C1388t0;
import h00.AbstractC5233d0;
import h00.InterfaceC5263v;
import h00.InterfaceC5264w;
import x00.C11592b;

/* JADX INFO: renamed from: q00.p */
/* JADX INFO: loaded from: classes2.dex */
public final class C8486p extends AbstractC5233d0 {

    /* JADX INFO: renamed from: d */
    public final C11592b f35986d;

    /* JADX INFO: renamed from: e */
    public final byte[] f35987e;

    public C8486p(InterfaceC5263v interfaceC5263v) {
        C11592b c11592b = new C11592b((InterfaceC5264w) interfaceC5263v);
        this.f35986d = c11592b;
        this.f35987e = new byte[c11592b.f44851b];
    }

    @Override // h00.AbstractC5233d0
    /* JADX INFO: renamed from: d */
    public final C1388t0 mo12687d(int i11) {
        return mo12688e(i11);
    }

    @Override // h00.AbstractC5233d0
    /* JADX INFO: renamed from: e */
    public final C1388t0 mo12688e(int i11) {
        int i12 = i11 / 8;
        return new C1388t0(0, i12, m17603w(i12));
    }

    @Override // h00.AbstractC5233d0
    /* JADX INFO: renamed from: f */
    public final C1344e1 mo12689f(int i11, int i12) {
        int i13 = i11 / 8;
        int i14 = i12 / 8;
        byte[] bArrM17603w = m17603w(i13 + i14);
        return new C1344e1(new C1388t0(0, i13, bArrM17603w), bArrM17603w, i13, i14);
    }

    /* JADX INFO: renamed from: w */
    public final byte[] m17603w(int i11) {
        C11592b c11592b = this.f35986d;
        int i12 = c11592b.f44851b;
        byte b9 = 1;
        int i13 = ((i11 + i12) - 1) / i12;
        byte[] bArr = new byte[4];
        byte[] bArr2 = new byte[i13 * i12];
        c11592b.mo307a(new C1388t0((byte[]) this.f24413b));
        int i14 = 1;
        int i15 = 0;
        while (i14 <= i13) {
            int i16 = 3;
            while (true) {
                byte b11 = (byte) (bArr[i16] + b9);
                bArr[i16] = b11;
                if (b11 != 0) {
                    break;
                }
                i16--;
            }
            byte[] bArr3 = (byte[]) this.f24414c;
            int i17 = this.f24412a;
            if (i17 == 0) {
                throw new IllegalArgumentException("iteration count must be at least 1.");
            }
            if (bArr3 != null) {
                c11592b.mo311e(0, bArr3.length, bArr3);
            }
            c11592b.mo311e(0, 4, bArr);
            byte[] bArr4 = this.f35987e;
            c11592b.mo309c(0, bArr4);
            System.arraycopy(bArr4, 0, bArr2, i15, bArr4.length);
            for (int i18 = b9; i18 < i17; i18++) {
                c11592b.mo311e(0, bArr4.length, bArr4);
                c11592b.mo309c(0, bArr4);
                for (int i19 = 0; i19 != bArr4.length; i19++) {
                    int i21 = i15 + i19;
                    bArr2[i21] = (byte) (bArr2[i21] ^ bArr4[i19]);
                }
            }
            i15 += i12;
            i14++;
            b9 = 1;
        }
        return bArr2;
    }
}
