package p600z;

import p474u9.AbstractC10177l0;

/* JADX INFO: renamed from: z.d0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC12934d0 {

    /* JADX INFO: renamed from: a */
    public static final long[] f47848a = {-9187201950435737345L, -1};

    static {
        new C12957x(0);
    }

    /* JADX INFO: renamed from: a */
    public static final int m22419a(int i11) {
        if (i11 == 7) {
            return 6;
        }
        return i11 - (i11 / 8);
    }

    /* JADX INFO: renamed from: b */
    public static final int m22420b(int i11) {
        if (i11 == 0) {
            return 6;
        }
        return (i11 * 2) + 1;
    }

    /* JADX INFO: renamed from: c */
    public static final int m22421c(int i11) {
        if (i11 > 0) {
            return (-1) >>> Integer.numberOfLeadingZeros(i11);
        }
        return 0;
    }

    /* JADX INFO: renamed from: d */
    public static final int m22422d(int i11) {
        if (i11 == 7) {
            return 8;
        }
        return AbstractC10177l0.m19435a(i11, 1, 7, i11);
    }
}
