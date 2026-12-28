package j20;

import java.math.BigInteger;

/* JADX INFO: renamed from: j20.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C5997b extends AbstractC5996a0 {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ byte[] f26867H;

    /* JADX INFO: renamed from: L */
    public final /* synthetic */ AbstractC6005h f26868L;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ int f26869f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ int f26870s;

    public C5997b(AbstractC6005h abstractC6005h, int i11, int i12, byte[] bArr) {
        super(1);
        this.f26869f = i11;
        this.f26870s = i12;
        this.f26867H = bArr;
        this.f26868L = abstractC6005h;
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: m */
    public final int mo13737m() {
        return this.f26869f;
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: u */
    public final AbstractC6013p mo13741u(int i11) {
        int i12 = this.f26870s;
        byte[] bArr = new byte[i12];
        byte[] bArr2 = new byte[i12];
        int i13 = 0;
        for (int i14 = 0; i14 < this.f26869f; i14++) {
            int i15 = ((i14 ^ i11) - 1) >> 31;
            for (int i16 = 0; i16 < i12; i16++) {
                byte b9 = bArr[i16];
                byte[] bArr3 = this.f26867H;
                bArr[i16] = (byte) (b9 ^ (bArr3[i13 + i16] & i15));
                bArr2[i16] = (byte) (bArr2[i16] ^ (bArr3[(i13 + i12) + i16] & i15));
            }
            i13 += i12 * 2;
        }
        BigInteger bigInteger = new BigInteger(1, bArr);
        AbstractC6005h abstractC6005h = this.f26868L;
        return abstractC6005h.mo13758e(abstractC6005h.mo13760j(bigInteger), abstractC6005h.mo13760j(new BigInteger(1, bArr2)));
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: v */
    public final AbstractC6013p mo13742v(int i11) {
        int i12 = this.f26870s;
        byte[] bArr = new byte[i12];
        byte[] bArr2 = new byte[i12];
        int i13 = i11 * i12 * 2;
        for (int i14 = 0; i14 < i12; i14++) {
            byte[] bArr3 = this.f26867H;
            bArr[i14] = bArr3[i13 + i14];
            bArr2[i14] = bArr3[i13 + i12 + i14];
        }
        BigInteger bigInteger = new BigInteger(1, bArr);
        AbstractC6005h abstractC6005h = this.f26868L;
        return abstractC6005h.mo13758e(abstractC6005h.mo13760j(bigInteger), abstractC6005h.mo13760j(new BigInteger(1, bArr2)));
    }
}
