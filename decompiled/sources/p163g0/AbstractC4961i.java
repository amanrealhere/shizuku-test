package p163g0;

/* JADX INFO: renamed from: g0.i */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4961i {

    /* JADX INFO: renamed from: a */
    public static final C4949d f23486a = new C4949d(1);

    /* JADX INFO: renamed from: b */
    public static final C4949d f23487b = new C4949d(0);

    /* JADX INFO: renamed from: c */
    public static final C4943b f23488c = new C4943b(1);

    /* JADX INFO: renamed from: d */
    public static final C4943b f23489d = new C4943b(0);

    /* JADX INFO: renamed from: e */
    public static final C4946c f23490e = new C4946c(0);

    static {
        new C4946c(3);
        new C4946c(2);
        new C4946c(1);
    }

    /* JADX INFO: renamed from: a */
    public static void m12389a(int i11, int[] iArr, int[] iArr2, boolean z9) {
        int i12 = 0;
        int i13 = 0;
        for (int i14 : iArr) {
            i13 += i14;
        }
        float f11 = (i11 - i13) / 2;
        if (!z9) {
            int length = iArr.length;
            int i15 = 0;
            while (i12 < length) {
                int i16 = iArr[i12];
                iArr2[i15] = Math.round(f11);
                f11 += i16;
                i12++;
                i15++;
            }
            return;
        }
        int length2 = iArr.length;
        while (true) {
            length2--;
            if (-1 >= length2) {
                return;
            }
            int i17 = iArr[length2];
            iArr2[length2] = Math.round(f11);
            f11 += i17;
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m12390b(int[] iArr, int[] iArr2, boolean z9) {
        int i11 = 0;
        if (!z9) {
            int length = iArr.length;
            int i12 = 0;
            int i13 = 0;
            while (i11 < length) {
                int i14 = iArr[i11];
                iArr2[i12] = i13;
                i13 += i14;
                i11++;
                i12++;
            }
            return;
        }
        int length2 = iArr.length;
        while (true) {
            length2--;
            if (-1 >= length2) {
                return;
            }
            int i15 = iArr[length2];
            iArr2[length2] = i11;
            i11 += i15;
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m12391c(int i11, int[] iArr, int[] iArr2, boolean z9) {
        int i12 = 0;
        int i13 = 0;
        for (int i14 : iArr) {
            i13 += i14;
        }
        int i15 = i11 - i13;
        if (!z9) {
            int length = iArr.length;
            int i16 = 0;
            while (i12 < length) {
                int i17 = iArr[i12];
                iArr2[i16] = i15;
                i15 += i17;
                i12++;
                i16++;
            }
            return;
        }
        int length2 = iArr.length;
        while (true) {
            length2--;
            if (-1 >= length2) {
                return;
            }
            int i18 = iArr[length2];
            iArr2[length2] = i15;
            i15 += i18;
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m12392d(int i11, int[] iArr, int[] iArr2, boolean z9) {
        int i12 = 0;
        int i13 = 0;
        for (int i14 : iArr) {
            i13 += i14;
        }
        float length = iArr.length == 0 ? 0.0f : (i11 - i13) / iArr.length;
        float f11 = length / 2;
        if (!z9) {
            int length2 = iArr.length;
            int i15 = 0;
            while (i12 < length2) {
                int i16 = iArr[i12];
                iArr2[i15] = Math.round(f11);
                f11 += i16 + length;
                i12++;
                i15++;
            }
            return;
        }
        int length3 = iArr.length;
        while (true) {
            length3--;
            if (-1 >= length3) {
                return;
            }
            int i17 = iArr[length3];
            iArr2[length3] = Math.round(f11);
            f11 += i17 + length;
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m12393e(int i11, int[] iArr, int[] iArr2, boolean z9) {
        if (iArr.length == 0) {
            return;
        }
        int i12 = 0;
        int i13 = 0;
        for (int i14 : iArr) {
            i13 += i14;
        }
        float fMax = (i11 - i13) / Math.max(iArr.length - 1, 1);
        float f11 = (z9 && iArr.length == 1) ? fMax : 0.0f;
        if (z9) {
            for (int length = iArr.length - 1; -1 < length; length--) {
                int i15 = iArr[length];
                iArr2[length] = Math.round(f11);
                f11 += i15 + fMax;
            }
            return;
        }
        int length2 = iArr.length;
        int i16 = 0;
        while (i12 < length2) {
            int i17 = iArr[i12];
            iArr2[i16] = Math.round(f11);
            f11 += i17 + fMax;
            i12++;
            i16++;
        }
    }

    /* JADX INFO: renamed from: f */
    public static void m12394f(int i11, int[] iArr, int[] iArr2, boolean z9) {
        int i12 = 0;
        int i13 = 0;
        for (int i14 : iArr) {
            i13 += i14;
        }
        float length = (i11 - i13) / (iArr.length + 1);
        if (z9) {
            float f11 = length;
            for (int length2 = iArr.length - 1; -1 < length2; length2--) {
                int i15 = iArr[length2];
                iArr2[length2] = Math.round(f11);
                f11 += i15 + length;
            }
            return;
        }
        int length3 = iArr.length;
        float f12 = length;
        int i16 = 0;
        while (i12 < length3) {
            int i17 = iArr[i12];
            iArr2[i16] = Math.round(f12);
            f12 += i17 + length;
            i12++;
            i16++;
        }
    }
}
