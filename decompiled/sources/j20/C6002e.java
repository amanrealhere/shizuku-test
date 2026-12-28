package j20;

/* JADX INFO: renamed from: j20.e */
/* JADX INFO: loaded from: classes2.dex */
public final class C6002e extends AbstractC5996a0 {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ long[] f26875H;

    /* JADX INFO: renamed from: L */
    public final /* synthetic */ int[] f26876L;

    /* JADX INFO: renamed from: M */
    public final /* synthetic */ C6003f f26877M;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ int f26878f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ int f26879s;

    public C6002e(C6003f c6003f, int i11, int i12, long[] jArr, int[] iArr) {
        super(1);
        this.f26878f = i11;
        this.f26879s = i12;
        this.f26875H = jArr;
        this.f26876L = iArr;
        this.f26877M = c6003f;
    }

    /* JADX INFO: renamed from: M */
    public final C6011n m13754M(long[] jArr, long[] jArr2) {
        C6003f c6003f = this.f26877M;
        int i11 = c6003f.f26880j;
        C6017t c6017t = new C6017t(jArr);
        int[] iArr = this.f26876L;
        return new C6011n(c6003f, new C6008k(i11, iArr, c6017t), new C6008k(i11, iArr, new C6017t(jArr2)), 0);
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: m */
    public final int mo13737m() {
        return this.f26878f;
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: u */
    public final AbstractC6013p mo13741u(int i11) {
        int i12 = this.f26879s;
        long[] jArr = new long[i12];
        long[] jArr2 = new long[i12];
        int i13 = 0;
        for (int i14 = 0; i14 < this.f26878f; i14++) {
            long j11 = ((i14 ^ i11) - 1) >> 31;
            for (int i15 = 0; i15 < i12; i15++) {
                long j12 = jArr[i15];
                long[] jArr3 = this.f26875H;
                jArr[i15] = j12 ^ (jArr3[i13 + i15] & j11);
                jArr2[i15] = jArr2[i15] ^ (jArr3[(i13 + i12) + i15] & j11);
            }
            i13 += i12 * 2;
        }
        return m13754M(jArr, jArr2);
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: v */
    public final AbstractC6013p mo13742v(int i11) {
        int i12 = this.f26879s;
        long[] jArr = new long[i12];
        long[] jArr2 = new long[i12];
        int i13 = i11 * i12 * 2;
        for (int i14 = 0; i14 < i12; i14++) {
            long[] jArr3 = this.f26875H;
            jArr[i14] = jArr3[i13 + i14];
            jArr2[i14] = jArr3[i13 + i12 + i14];
        }
        return m13754M(jArr, jArr2);
    }
}
