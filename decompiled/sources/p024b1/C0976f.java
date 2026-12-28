package p024b1;

/* JADX INFO: renamed from: b1.f */
/* JADX INFO: loaded from: classes.dex */
public final class C0976f {

    /* JADX INFO: renamed from: a */
    public final int f4109a;

    /* JADX INFO: renamed from: b */
    public final long[] f4110b;

    /* JADX INFO: renamed from: c */
    public final Object[] f4111c;

    public C0976f(int i11, long[] jArr, Object[] objArr) {
        this.f4109a = i11;
        this.f4110b = jArr;
        this.f4111c = objArr;
    }

    /* JADX INFO: renamed from: a */
    public final int m2517a(long j11) {
        int i11 = this.f4109a - 1;
        if (i11 != -1) {
            long[] jArr = this.f4110b;
            int i12 = 0;
            if (i11 != 0) {
                while (i12 <= i11) {
                    int i13 = (i12 + i11) >>> 1;
                    long j12 = jArr[i13] - j11;
                    if (j12 < 0) {
                        i12 = i13 + 1;
                    } else {
                        if (j12 <= 0) {
                            return i13;
                        }
                        i11 = i13 - 1;
                    }
                }
                return -(i12 + 1);
            }
            long j13 = jArr[0];
            if (j13 == j11) {
                return 0;
            }
            if (j13 > j11) {
                return -2;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: b */
    public final C0976f m2518b(long j11, Object obj) {
        long[] jArr;
        int i11;
        Object[] objArr = this.f4111c;
        int i12 = 0;
        int i13 = 0;
        for (Object obj2 : objArr) {
            if (obj2 != null) {
                i13++;
            }
        }
        int i14 = i13 + 1;
        long[] jArr2 = new long[i14];
        Object[] objArr2 = new Object[i14];
        if (i14 > 1) {
            int i15 = 0;
            while (true) {
                jArr = this.f4110b;
                i11 = this.f4109a;
                if (i12 >= i14 || i15 >= i11) {
                    break;
                }
                long j12 = jArr[i15];
                Object obj3 = objArr[i15];
                if (j12 > j11) {
                    jArr2[i12] = j11;
                    objArr2[i12] = obj;
                    i12++;
                    break;
                }
                if (obj3 != null) {
                    jArr2[i12] = j12;
                    objArr2[i12] = obj3;
                    i12++;
                }
                i15++;
            }
            if (i15 == i11) {
                jArr2[i13] = j11;
                objArr2[i13] = obj;
            } else {
                while (i12 < i14) {
                    long j13 = jArr[i15];
                    Object obj4 = objArr[i15];
                    if (obj4 != null) {
                        jArr2[i12] = j13;
                        objArr2[i12] = obj4;
                        i12++;
                    }
                    i15++;
                }
            }
        } else {
            jArr2[0] = j11;
            objArr2[0] = obj;
        }
        return new C0976f(i14, jArr2, objArr2);
    }
}
