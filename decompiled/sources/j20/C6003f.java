package j20;

import java.math.BigInteger;

/* JADX INFO: renamed from: j20.f */
/* JADX INFO: loaded from: classes2.dex */
public final class C6003f extends AbstractC5999c {

    /* JADX INFO: renamed from: j */
    public int f26880j;

    /* JADX INFO: renamed from: k */
    public int f26881k;

    /* JADX INFO: renamed from: l */
    public int f26882l;

    /* JADX INFO: renamed from: m */
    public int f26883m;

    /* JADX INFO: renamed from: n */
    public C6011n f26884n;

    public C6003f(int i11, int i12, int i13, int i14, BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, BigInteger bigInteger4) {
        super(i11, i12, i13, i14);
        this.f26880j = i11;
        this.f26881k = i12;
        this.f26882l = i13;
        this.f26883m = i14;
        this.f26893d = bigInteger3;
        this.f26894e = bigInteger4;
        AbstractC5996a0 abstractC5996a0 = null;
        this.f26884n = new C6011n(this, abstractC5996a0, abstractC5996a0, 0);
        this.f26891b = mo13760j(bigInteger);
        this.f26892c = mo13760j(bigInteger2);
        this.f26895f = 6;
    }

    @Override // j20.AbstractC6005h
    /* JADX INFO: renamed from: a */
    public final AbstractC6005h mo13755a() {
        int i11 = this.f26880j;
        int i12 = this.f26881k;
        int i13 = this.f26882l;
        int i14 = this.f26883m;
        AbstractC5996a0 abstractC5996a0 = this.f26891b;
        AbstractC5996a0 abstractC5996a1 = this.f26892c;
        BigInteger bigInteger = this.f26893d;
        BigInteger bigInteger2 = this.f26894e;
        C6003f c6003f = new C6003f(i11, i12, i13, i14);
        c6003f.f26880j = i11;
        c6003f.f26881k = i12;
        c6003f.f26882l = i13;
        c6003f.f26883m = i14;
        c6003f.f26893d = bigInteger;
        c6003f.f26894e = bigInteger2;
        AbstractC5996a0 abstractC5996a2 = null;
        c6003f.f26884n = new C6011n(c6003f, abstractC5996a2, abstractC5996a2, 0);
        c6003f.f26891b = abstractC5996a0;
        c6003f.f26892c = abstractC5996a1;
        c6003f.f26895f = 6;
        return c6003f;
    }

    @Override // j20.AbstractC6005h
    /* JADX INFO: renamed from: b */
    public final AbstractC5996a0 mo13756b(AbstractC6013p[] abstractC6013pArr, int i11) {
        int i12 = this.f26881k;
        int i13 = this.f26883m;
        int i14 = (this.f26880j + 63) >>> 6;
        int i15 = this.f26882l;
        int[] iArr = (i15 == 0 && i13 == 0) ? new int[]{i12} : new int[]{i12, i15, i13};
        long[] jArr = new long[i11 * i14 * 2];
        int i16 = 0;
        for (int i17 = 0; i17 < i11; i17++) {
            AbstractC6013p abstractC6013p = abstractC6013pArr[i17];
            long[] jArr2 = ((C6008k) abstractC6013p.f26912b).f26899L.f26923a;
            System.arraycopy(jArr2, 0, jArr, i16, jArr2.length);
            int i18 = i16 + i14;
            long[] jArr3 = ((C6008k) abstractC6013p.f26913c).f26899L.f26923a;
            System.arraycopy(jArr3, 0, jArr, i18, jArr3.length);
            i16 = i18 + i14;
        }
        return new C6002e(this, i11, i14, jArr, iArr);
    }

    @Override // j20.AbstractC6005h
    /* JADX INFO: renamed from: c */
    public final AbstractC5996a0 mo13757c() {
        return mo13751u() ? new C6014q(2) : super.mo13757c();
    }

    @Override // j20.AbstractC6005h
    /* JADX INFO: renamed from: e */
    public final AbstractC6013p mo13758e(AbstractC5996a0 abstractC5996a0, AbstractC5996a0 abstractC5996a1) {
        return new C6011n(this, abstractC5996a0, abstractC5996a1, 0);
    }

    @Override // j20.AbstractC6005h
    /* JADX INFO: renamed from: f */
    public final AbstractC6013p mo13759f(AbstractC5996a0 abstractC5996a0, AbstractC5996a0 abstractC5996a1, AbstractC5996a0[] abstractC5996a0Arr) {
        return new C6011n(this, abstractC5996a0, abstractC5996a1, abstractC5996a0Arr, 0);
    }

    @Override // j20.AbstractC6005h
    /* JADX INFO: renamed from: j */
    public final AbstractC5996a0 mo13760j(BigInteger bigInteger) {
        int i11 = this.f26881k;
        if (bigInteger != null && bigInteger.signum() >= 0) {
            int iBitLength = bigInteger.bitLength();
            int i12 = this.f26880j;
            if (iBitLength <= i12) {
                int i13 = this.f26882l;
                int i14 = this.f26883m;
                char c11 = 2;
                int i15 = 1;
                int[] iArr = (i13 | i14) == 0 ? new int[]{i11} : new int[]{i11, i13, i14};
                C6017t c6017t = new C6017t();
                if (bigInteger.signum() < 0) {
                    throw new IllegalArgumentException("invalid F2m field value");
                }
                if (bigInteger.signum() == 0) {
                    c6017t.f26923a = new long[]{0};
                } else {
                    byte[] byteArray = bigInteger.toByteArray();
                    int length = byteArray.length;
                    if (byteArray[0] == 0) {
                        length--;
                    } else {
                        i15 = 0;
                    }
                    int i16 = (length + 7) / 8;
                    c6017t.f26923a = new long[i16];
                    int i17 = i16 - 1;
                    int i18 = (length % 8) + i15;
                    if (i15 < i18) {
                        long j11 = 0;
                        while (i15 < i18) {
                            j11 = (j11 << 8) | ((long) (byteArray[i15] & 255));
                            i15++;
                            c11 = c11;
                        }
                        c6017t.f26923a[i17] = j11;
                        i17 = i16 - 2;
                    }
                    while (i17 >= 0) {
                        long j12 = 0;
                        int i19 = 0;
                        while (i19 < 8) {
                            j12 = (j12 << 8) | ((long) (byteArray[i15] & 255));
                            i19++;
                            i15++;
                        }
                        c6017t.f26923a[i17] = j12;
                        i17--;
                    }
                }
                return new C6008k(i12, iArr, c6017t);
            }
        }
        throw new IllegalArgumentException("x value invalid in F2m field element");
    }

    @Override // j20.AbstractC6005h
    /* JADX INFO: renamed from: l */
    public final int mo13761l() {
        return this.f26880j;
    }

    @Override // j20.AbstractC6005h
    /* JADX INFO: renamed from: m */
    public final AbstractC6013p mo13762m() {
        return this.f26884n;
    }

    @Override // j20.AbstractC6005h
    /* JADX INFO: renamed from: s */
    public final boolean mo13763s(int i11) {
        return i11 == 0 || i11 == 1 || i11 == 6;
    }

    public C6003f(int i11, int i12, BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, BigInteger bigInteger4) {
        this(i11, i12, 0, 0, bigInteger, bigInteger2, bigInteger3, bigInteger4);
    }
}
