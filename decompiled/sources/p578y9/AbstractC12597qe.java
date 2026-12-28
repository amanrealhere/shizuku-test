package p578y9;

/* JADX INFO: renamed from: y9.qe */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC12597qe {
    /* JADX INFO: renamed from: a */
    public static long m22128a(long j11, long j12) {
        long j13 = j11 & 1229782938247303441L;
        long j14 = j11 & 2459565876494606882L;
        long j15 = j11 & 4919131752989213764L;
        long j16 = j11 & (-8608480567731124088L);
        long j17 = j12 & 1229782938247303441L;
        long j18 = j12 & 2459565876494606882L;
        long j19 = j12 & 4919131752989213764L;
        long j21 = j12 & (-8608480567731124088L);
        long j22 = (((j13 * j17) ^ (j14 * j21)) ^ (j15 * j19)) ^ (j16 * j18);
        long j23 = (((j13 * j18) ^ (j14 * j17)) ^ (j15 * j21)) ^ (j16 * j19);
        long j24 = (((j13 * j19) ^ (j14 * j18)) ^ (j15 * j17)) ^ (j16 * j21);
        return (j22 & 1229782938247303441L) | (j23 & 2459565876494606882L) | (j24 & 4919131752989213764L) | (((((j13 * j21) ^ (j14 * j19)) ^ (j15 * j18)) ^ (j16 * j17)) & (-8608480567731124088L));
    }

    /* JADX INFO: renamed from: b */
    public static void m22129b(long[] jArr, long[] jArr2) {
        long j11 = jArr[0];
        long j12 = jArr[1];
        long j13 = jArr2[0];
        long j14 = jArr2[1];
        long jReverse = Long.reverse(j11);
        long jReverse2 = Long.reverse(j12);
        long jReverse3 = Long.reverse(j13);
        long jReverse4 = Long.reverse(j14);
        long jReverse5 = Long.reverse(m22128a(jReverse, jReverse3));
        long jM22128a = m22128a(j11, j13) << 1;
        long jReverse6 = Long.reverse(m22128a(jReverse2, jReverse4));
        long jM22128a2 = m22128a(j12, j14);
        long j15 = jM22128a2 << 1;
        long jReverse7 = Long.reverse(m22128a(jReverse ^ jReverse2, jReverse3 ^ jReverse4));
        long jM22128a3 = ((m22128a(j11 ^ j12, j13 ^ j14) << 1) ^ ((jReverse6 ^ jM22128a) ^ j15)) ^ ((jM22128a2 << 63) ^ (jM22128a2 << 58));
        jArr[0] = jReverse5 ^ ((jM22128a3 >>> 7) ^ (((jM22128a3 >>> 1) ^ jM22128a3) ^ (jM22128a3 >>> 2)));
        jArr[1] = ((jM22128a3 << 57) ^ ((jM22128a3 << 63) ^ (jM22128a3 << 62))) ^ ((jReverse7 ^ ((jM22128a ^ jReverse5) ^ jReverse6)) ^ (((j15 ^ (j15 >>> 1)) ^ (j15 >>> 2)) ^ (j15 >>> 7)));
    }

    /* JADX INFO: renamed from: c */
    public static void m22130c(int i11, byte[] bArr, byte[] bArr2) {
        int i12 = 0;
        do {
            bArr[i12] = (byte) (bArr[i12] ^ bArr2[i11 + i12]);
            int i13 = i12 + 1;
            bArr[i13] = (byte) (bArr[i13] ^ bArr2[i11 + i13]);
            int i14 = i12 + 2;
            bArr[i14] = (byte) (bArr[i14] ^ bArr2[i11 + i14]);
            int i15 = i12 + 3;
            bArr[i15] = (byte) (bArr[i15] ^ bArr2[i11 + i15]);
            i12 += 4;
        } while (i12 < 16);
    }

    /* JADX INFO: renamed from: d */
    public static void m22131d(byte[] bArr, byte[] bArr2) {
        int i11 = 0;
        do {
            bArr[i11] = (byte) (bArr[i11] ^ bArr2[i11]);
            int i12 = i11 + 1;
            bArr[i12] = (byte) (bArr[i12] ^ bArr2[i12]);
            int i13 = i11 + 2;
            bArr[i13] = (byte) (bArr[i13] ^ bArr2[i13]);
            int i14 = i11 + 3;
            bArr[i14] = (byte) (bArr[i14] ^ bArr2[i14]);
            i11 += 4;
        } while (i11 < 16);
    }
}
