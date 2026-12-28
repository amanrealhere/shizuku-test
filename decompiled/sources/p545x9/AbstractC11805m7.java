package p545x9;

/* JADX INFO: renamed from: x9.m7 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC11805m7 {
    /* JADX INFO: renamed from: a */
    public static int m21110a(int i11, int i12, int i13) {
        int i14 = i12 & ((i11 >>> i13) ^ i11);
        return i11 ^ (i14 ^ (i14 << i13));
    }

    /* JADX INFO: renamed from: b */
    public static long m21111b(int i11, long j11, long j12) {
        long j13 = j12 & ((j11 >>> i11) ^ j11);
        return (j13 ^ (j13 << i11)) ^ j11;
    }
}
