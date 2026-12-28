package p474u9;

import q00.AbstractC8471a;

/* JADX INFO: renamed from: u9.r6 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC10246r6 {
    /* JADX INFO: renamed from: a */
    public static int m19516a(int i11) {
        if (i11 == 1) {
            return 0;
        }
        if (i11 == 2) {
            return 1;
        }
        if (i11 == 4) {
            return 2;
        }
        if (i11 == 8) {
            return 3;
        }
        if (i11 == 16) {
            return 4;
        }
        if (i11 == 32) {
            return 5;
        }
        if (i11 == 64) {
            return 6;
        }
        if (i11 == 128) {
            return 7;
        }
        if (i11 == 256) {
            return 8;
        }
        if (i11 == 512) {
            return 9;
        }
        throw new IllegalArgumentException(AbstractC8471a.m17545f(i11, "type needs to be >= FIRST and <= LAST, type="));
    }
}
