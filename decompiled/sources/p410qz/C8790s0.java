package p410qz;

import b50.AbstractC1071k;
import java.io.IOException;
import p334o2.C7783n;

/* JADX INFO: renamed from: qz.s0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C8790s0 extends C8762j {
    @Override // p410qz.AbstractC8792t
    /* JADX INFO: renamed from: A */
    public final AbstractC8792t mo17944A() {
        return this;
    }

    /* JADX INFO: renamed from: M */
    public final byte[] m18028M() {
        byte[] bArr = this.f36660a;
        if (bArr[bArr.length - 1] == 90) {
            if (!m17984I()) {
                byte[] bArr2 = new byte[bArr.length + 4];
                System.arraycopy(bArr, 0, bArr2, 0, bArr.length - 1);
                System.arraycopy(AbstractC1071k.m2676d("0000Z"), 0, bArr2, bArr.length - 1, 5);
                return bArr2;
            }
            if (!m17985J()) {
                byte[] bArr3 = new byte[bArr.length + 2];
                System.arraycopy(bArr, 0, bArr3, 0, bArr.length - 1);
                System.arraycopy(AbstractC1071k.m2676d("00Z"), 0, bArr3, bArr.length - 1, 3);
                return bArr3;
            }
            if (m17983H()) {
                int length = bArr.length - 2;
                while (length > 0 && bArr[length] == 48) {
                    length--;
                }
                if (bArr[length] == 46) {
                    byte[] bArr4 = new byte[length + 1];
                    System.arraycopy(bArr, 0, bArr4, 0, length);
                    bArr4[length] = 90;
                    return bArr4;
                }
                byte[] bArr5 = new byte[length + 2];
                int i11 = length + 1;
                System.arraycopy(bArr, 0, bArr5, 0, i11);
                bArr5[i11] = 90;
                return bArr5;
            }
        }
        return bArr;
    }

    @Override // p410qz.C8762j, p410qz.AbstractC8792t
    /* JADX INFO: renamed from: r */
    public final void mo17940r(C7783n c7783n, boolean z9) throws IOException {
        c7783n.m16465H(24, z9, m18028M());
    }

    @Override // p410qz.C8762j, p410qz.AbstractC8792t
    /* JADX INFO: renamed from: v */
    public final int mo17942v(boolean z9) {
        return C7783n.m16457t(m18028M().length, z9);
    }

    @Override // p410qz.C8762j, p410qz.AbstractC8792t
    /* JADX INFO: renamed from: z */
    public final AbstractC8792t mo17943z() {
        return this;
    }
}
