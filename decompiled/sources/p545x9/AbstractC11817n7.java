package p545x9;

/* JADX INFO: renamed from: x9.n7 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC11817n7 {
    /* JADX INFO: renamed from: a */
    public static int m21118a(int i11) {
        int i12 = i11 & 65535;
        int i13 = (i12 | (i12 << 8)) & 16711935;
        int i14 = (i13 | (i13 << 4)) & 252645135;
        int i15 = (i14 | (i14 << 2)) & 858993459;
        return (i15 | (i15 << 1)) & 1431655765;
    }

    /* JADX INFO: renamed from: b */
    public static long m21119b(int i11) {
        int iM21110a = AbstractC11805m7.m21110a(AbstractC11805m7.m21110a(AbstractC11805m7.m21110a(AbstractC11805m7.m21110a(i11, 65280, 8), 15728880, 4), 202116108, 2), 572662306, 1);
        return ((((long) (iM21110a >>> 1)) & 1431655765) << 32) | (1431655765 & ((long) iM21110a));
    }

    /* JADX INFO: renamed from: c */
    public static void m21120c(int i11, long[] jArr, long[] jArr2) {
        int i12 = 0;
        for (int i13 = 0; i13 < i11; i13++) {
            long jM21111b = AbstractC11805m7.m21111b(1, AbstractC11805m7.m21111b(2, AbstractC11805m7.m21111b(4, AbstractC11805m7.m21111b(8, AbstractC11805m7.m21111b(16, jArr[i13], 4294901760L), 280375465148160L), 67555025218437360L), 868082074056920076L), 2459565876494606882L);
            jArr2[i12] = jM21111b & 6148914691236517205L;
            jArr2[i12 + 1] = (jM21111b >>> 1) & 6148914691236517205L;
            i12 += 2;
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m21121d(int i11, long j11, long[] jArr) {
        long jM21111b = AbstractC11805m7.m21111b(1, AbstractC11805m7.m21111b(2, AbstractC11805m7.m21111b(4, AbstractC11805m7.m21111b(8, AbstractC11805m7.m21111b(16, j11, 4294901760L), 280375465148160L), 67555025218437360L), 868082074056920076L), 2459565876494606882L);
        jArr[i11] = jM21111b & (-6148914691236517206L);
        jArr[i11 + 1] = (jM21111b << 1) & (-6148914691236517206L);
    }

    /* JADX INFO: renamed from: e */
    public static long m21122e(long j11) {
        return AbstractC11805m7.m21111b(16, AbstractC11805m7.m21111b(8, AbstractC11805m7.m21111b(4, AbstractC11805m7.m21111b(2, AbstractC11805m7.m21111b(1, j11, 2459565876494606882L), 868082074056920076L), 67555025218437360L), 280375465148160L), 4294901760L);
    }
}
