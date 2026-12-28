package p545x9;

/* JADX INFO: renamed from: x9.p6 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC11840p6 {
    /* JADX INFO: renamed from: a */
    public static int m21151a(int i11) {
        int i12 = i11 >> 7;
        int i13 = 0;
        while (i12 != 0) {
            i12 >>= 7;
            i13++;
        }
        return i13 + 1;
    }
}
