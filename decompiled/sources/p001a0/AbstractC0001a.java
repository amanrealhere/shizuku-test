package p001a0;

import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: a0.a */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0001a {

    /* JADX INFO: renamed from: a */
    public static final int[] f0a = new int[0];

    /* JADX INFO: renamed from: b */
    public static final long[] f1b = new long[0];

    /* JADX INFO: renamed from: c */
    public static final Object[] f2c = new Object[0];

    /* JADX INFO: renamed from: a */
    public static final int m3a(int i11, int i12, int[] array) {
        AbstractC6405j.m14278f(array, "array");
        int i13 = i11 - 1;
        int i14 = 0;
        while (i14 <= i13) {
            int i15 = (i14 + i13) >>> 1;
            int i16 = array[i15];
            if (i16 < i12) {
                i14 = i15 + 1;
            } else {
                if (i16 <= i12) {
                    return i15;
                }
                i13 = i15 - 1;
            }
        }
        return ~i14;
    }

    /* JADX INFO: renamed from: b */
    public static final int m4b(int i11, long j11, long[] array) {
        AbstractC6405j.m14278f(array, "array");
        int i12 = i11 - 1;
        int i13 = 0;
        while (i13 <= i12) {
            int i14 = (i13 + i12) >>> 1;
            long j12 = array[i14];
            if (j12 < j11) {
                i13 = i14 + 1;
            } else {
                if (j12 <= j11) {
                    return i14;
                }
                i12 = i14 - 1;
            }
        }
        return ~i13;
    }

    /* JADX INFO: renamed from: c */
    public static final void m5c(String message) {
        AbstractC6405j.m14278f(message, "message");
        throw new IllegalArgumentException(message);
    }
}
