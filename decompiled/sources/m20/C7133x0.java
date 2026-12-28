package m20;

import j20.AbstractC5996a0;
import j20.AbstractC5999c;
import j20.AbstractC6013p;
import j20.C6011n;

/* JADX INFO: renamed from: m20.x0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C7133x0 extends AbstractC5996a0 {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ long[] f30384H;

    /* JADX INFO: renamed from: L */
    public final /* synthetic */ AbstractC5999c f30385L;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ int f30386f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ int f30387s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C7133x0(AbstractC5999c abstractC5999c, int i11, long[] jArr, int i12) {
        super(1);
        this.f30386f = i12;
        this.f30387s = i11;
        this.f30384H = jArr;
        this.f30385L = abstractC5999c;
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: m */
    public final int mo13737m() {
        switch (this.f30386f) {
            case 0:
                break;
        }
        return this.f30387s;
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: u */
    public final AbstractC6013p mo13741u(int i11) {
        switch (this.f30386f) {
            case 0:
                long[] jArr = new long[9];
                long[] jArr2 = new long[9];
                int i12 = 0;
                for (int i13 = 0; i13 < this.f30387s; i13++) {
                    long j11 = ((i13 ^ i11) - 1) >> 31;
                    for (int i14 = 0; i14 < 9; i14++) {
                        long j12 = jArr[i14];
                        long[] jArr3 = this.f30384H;
                        jArr[i14] = j12 ^ (jArr3[i12 + i14] & j11);
                        jArr2[i14] = jArr2[i14] ^ (jArr3[(i12 + 9) + i14] & j11);
                    }
                    i12 += 18;
                }
                return new C6011n((C7135y0) this.f30385L, new C7131w0(jArr), new C7131w0(jArr2), C7135y0.f30389k, 17);
            default:
                long[] jArr4 = new long[9];
                long[] jArr5 = new long[9];
                int i15 = 0;
                for (int i16 = 0; i16 < this.f30387s; i16++) {
                    long j13 = ((i16 ^ i11) - 1) >> 31;
                    for (int i17 = 0; i17 < 9; i17++) {
                        long j14 = jArr4[i17];
                        long[] jArr6 = this.f30384H;
                        jArr4[i17] = j14 ^ (jArr6[i15 + i17] & j13);
                        jArr5[i17] = jArr5[i17] ^ (jArr6[(i15 + 9) + i17] & j13);
                    }
                    i15 += 18;
                }
                return new C6011n((C7137z0) this.f30385L, new C7131w0(jArr4), new C7131w0(jArr5), C7137z0.f30393k, 18);
        }
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: v */
    public final AbstractC6013p mo13742v(int i11) {
        switch (this.f30386f) {
            case 0:
                long[] jArr = new long[9];
                long[] jArr2 = new long[9];
                int i12 = i11 * 18;
                for (int i13 = 0; i13 < 9; i13++) {
                    long[] jArr3 = this.f30384H;
                    jArr[i13] = jArr3[i12 + i13];
                    jArr2[i13] = jArr3[i12 + 9 + i13];
                }
                return new C6011n((C7135y0) this.f30385L, new C7131w0(jArr), new C7131w0(jArr2), C7135y0.f30389k, 17);
            default:
                long[] jArr4 = new long[9];
                long[] jArr5 = new long[9];
                int i14 = i11 * 18;
                for (int i15 = 0; i15 < 9; i15++) {
                    long[] jArr6 = this.f30384H;
                    jArr4[i15] = jArr6[i14 + i15];
                    jArr5[i15] = jArr6[i14 + 9 + i15];
                }
                return new C6011n((C7137z0) this.f30385L, new C7131w0(jArr4), new C7131w0(jArr5), C7137z0.f30393k, 18);
        }
    }
}
