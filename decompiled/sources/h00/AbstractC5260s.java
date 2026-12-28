package h00;

/* JADX INFO: renamed from: h00.s */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC5260s implements InterfaceC5232d {
    /* JADX INFO: renamed from: c */
    public final int m12731c(byte[] bArr, int i11, int i12, byte[] bArr2, int i13) {
        int iMo11673p = mo11673p();
        int i14 = i12 * iMo11673p;
        if (bArr == bArr2) {
            bArr = new byte[i14];
            System.arraycopy(bArr2, i11, bArr, 0, i14);
            i11 = 0;
        }
        int iMo11674q = 0;
        for (int i15 = 0; i15 != i12; i15++) {
            iMo11674q += mo11674q(bArr, bArr2, i11, i13 + iMo11674q);
            i11 += iMo11673p;
        }
        return iMo11674q;
    }
}
