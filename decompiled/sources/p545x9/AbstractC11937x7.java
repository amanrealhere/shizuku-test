package p545x9;

/* JADX INFO: renamed from: x9.x7 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC11937x7 {
    /* JADX INFO: renamed from: a */
    public static void m21323a(int i11, long[] jArr, long[] jArr2) {
        jArr2[i11] = jArr[0];
        jArr2[i11 + 1] = jArr[1];
        jArr2[i11 + 2] = jArr[2];
        jArr2[i11 + 3] = jArr[3];
        jArr2[i11 + 4] = jArr[4];
        jArr2[i11 + 5] = jArr[5];
        jArr2[i11 + 6] = jArr[6];
        jArr2[i11 + 7] = jArr[7];
        jArr2[i11 + 8] = jArr[8];
    }

    /* JADX INFO: renamed from: b */
    public static boolean m21324b(long[] jArr) {
        for (int i11 = 0; i11 < 9; i11++) {
            if (jArr[i11] != 0) {
                return false;
            }
        }
        return true;
    }
}
