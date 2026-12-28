package v20;

import p545x9.AbstractC11817n7;

/* JADX INFO: renamed from: v20.e */
/* JADX INFO: loaded from: classes2.dex */
public final class C10658e {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f42560a;

    /* JADX INFO: renamed from: a */
    public final short m19995a(short s5, short s6) {
        switch (this.f42560a) {
            case 0:
                int i11 = (s6 & 1) * s5;
                for (int i12 = 1; i12 < 12; i12++) {
                    i11 ^= ((1 << i12) & s6) * s5;
                }
                return m19996b(i11);
            default:
                int i13 = (s6 & 1) * s5;
                for (int i14 = 1; i14 < 13; i14++) {
                    i13 ^= ((1 << i14) & s6) * s5;
                }
                return m19996b(i13);
        }
    }

    /* JADX INFO: renamed from: b */
    public final short m19996b(int i11) {
        int i12;
        switch (this.f42560a) {
            case 0:
                int i13 = (2093056 & i11) >>> 9;
                int i14 = (14680064 & i11) >>> 18;
                i12 = ((((i11 & 4095) ^ (i11 >>> 12)) ^ i13) ^ i14) ^ (i11 >>> 21);
                break;
            default:
                int i15 = i11 & 8191;
                int i16 = i11 >>> 13;
                int i17 = ((i16 << 4) ^ (i16 << 3)) ^ (i16 << 1);
                int i18 = i17 >>> 13;
                i12 = (((i15 ^ i16) ^ i18) ^ (i17 & 8191)) ^ (((i18 << 4) ^ (i18 << 3)) ^ (i18 << 1));
                break;
        }
        return (short) i12;
    }

    /* JADX INFO: renamed from: c */
    public short m19997c(short s5) {
        return m19996b(AbstractC11817n7.m21118a(s5));
    }

    /* JADX INFO: renamed from: d */
    public short m19998d(short s5, short s6) {
        long j11 = s5;
        long j12 = s6;
        long j13 = (j12 << 18) * (64 & j11);
        long j14 = j11 ^ (j11 << 21);
        long j15 = ((j12 << 15) * (j14 & 8589934624L)) ^ (((((j13 ^ ((268435457 & j14) * j12)) ^ ((j12 << 3) * (536870914 & j14))) ^ ((j12 << 6) * (1073741828 & j14))) ^ ((j12 << 9) * (2147483656L & j14))) ^ ((j12 << 12) * (4294967312L & j14)));
        long j16 = 2305834213120671744L & j15;
        long j17 = j15 ^ ((j16 >>> 26) ^ (((j16 >>> 18) ^ (j16 >>> 20)) ^ (j16 >>> 24)));
        long j18 = 8796025913344L & j17;
        return m19996b(((int) (j17 ^ ((j18 >>> 26) ^ (((j18 >>> 18) ^ (j18 >>> 20)) ^ (j18 >>> 24))))) & 67108863);
    }

    /* JADX INFO: renamed from: e */
    public short m19999e(short s5, short s6) {
        long j11 = s5;
        long j12 = s6;
        long j13 = (j12 << 6) * (64 & j11);
        long j14 = j11 ^ (j11 << 7);
        long j15 = ((j12 << 5) * (j14 & 524320)) ^ (((((j13 ^ ((16385 & j14) * j12)) ^ ((j12 << 1) * (32770 & j14))) ^ ((j12 << 2) * (65540 & j14))) ^ ((j12 << 3) * (131080 & j14))) ^ ((j12 << 4) * (262160 & j14)));
        long j16 = 137371844608L & j15;
        return m19996b(((int) (j15 ^ ((j16 >>> 26) ^ (((j16 >>> 18) ^ (j16 >>> 20)) ^ (j16 >>> 24))))) & 67108863);
    }
}
