package y40;

import b50.AbstractC1064d;
import java.lang.reflect.Array;

/* JADX INFO: renamed from: y40.a */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC12269a {

    /* JADX INFO: renamed from: a */
    public static final byte[][] f46493a = (byte[][]) Array.newInstance((Class<?>) Byte.TYPE, 256, 256);

    /* JADX INFO: renamed from: b */
    public static final byte[] f46494b = new byte[256];

    static {
        long j11;
        int i11 = 1;
        long j12 = 72340172838076673L;
        while (true) {
            j11 = 506097522914230528L;
            if (i11 > 255) {
                break;
            }
            for (int i12 = 0; i12 < 256; i12 += 8) {
                AbstractC1064d.m2631S(m21804b(j12, j11), i12, f46493a[i11]);
                j11 += 578721382704613384L;
            }
            j12 += 72340172838076673L;
            i11++;
        }
        for (int i13 = 0; i13 < 256; i13 += 8) {
            long jM21805c = m21805c(j11);
            long jM21805c2 = m21805c(jM21805c);
            long jM21804b = m21804b(m21804b(jM21805c2, jM21805c), m21805c(jM21805c2));
            AbstractC1064d.m2631S(m21804b(jM21805c, m21805c(m21804b(m21805c(m21805c(m21805c(jM21804b))), jM21804b))), i13, f46494b);
            j11 += 578721382704613384L;
        }
    }

    /* JADX INFO: renamed from: a */
    public static long m21803a(long j11, long j12) {
        long j13 = j11 & j12;
        long j14 = (((((j11 << 1) & j12) ^ ((j12 << 1) & j11)) & (-6148914691236517206L)) ^ j13) ^ ((j13 & (-6148914691236517206L)) >>> 1);
        long j15 = 3689348814741910323L & j14;
        long j16 = ((j11 ^ (j11 << 2)) & (-3689348814741910324L)) ^ ((j14 & (-3689348814741910324L)) >>> 2);
        long j17 = ((j12 ^ (j12 << 2)) & (-3689348814741910324L)) ^ 2459565876494606882L;
        long j18 = (((j16 << 1) & j17) ^ ((j17 << 1) & j16)) & (-6148914691236517206L);
        long j19 = j16 & j17;
        return ((((j19 & (-6148914691236517206L)) >>> 1) ^ (j19 ^ j18)) ^ (j15 << 2)) ^ j15;
    }

    /* JADX INFO: renamed from: b */
    public static long m21804b(long j11, long j12) {
        long jM21803a = m21803a(j11, j12);
        long j13 = 1085102592571150095L & jM21803a;
        return (m21803a(((j11 ^ (j11 << 4)) & (-1085102592571150096L)) ^ ((jM21803a & (-1085102592571150096L)) >>> 4), ((j12 ^ (j12 << 4)) & (-1085102592571150096L)) ^ 578721382704613384L) ^ (j13 << 4)) ^ j13;
    }

    /* JADX INFO: renamed from: c */
    public static long m21805c(long j11) {
        long j12 = j11 ^ ((j11 & (-6148914691236517206L)) >>> 1);
        long j13 = (-8608480567731124088L) & j12;
        long j14 = j12 ^ (((((4919131752989213764L & j12) << 1) ^ j13) ^ (j13 >>> 1)) >>> 2);
        long j15 = (-4557430888798830400L) & j14;
        long j16 = j15 >>> 2;
        long j17 = (((3472328296227680304L & j14) << 2) ^ j15) ^ j16;
        long j18 = (-6148914691236517206L) & j17;
        return j14 ^ ((((j18 >>> 1) ^ (((6148914691236517205L & j17) << 1) ^ j18)) ^ j16) >>> 4);
    }
}
