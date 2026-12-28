package p042c2;

import java.util.Arrays;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: c2.v */
/* JADX INFO: loaded from: classes.dex */
public final class C1474v {

    /* JADX INFO: renamed from: a */
    public int[] f5947a;

    /* JADX INFO: renamed from: b */
    public int f5948b;

    public C1474v(int i11, boolean z9) {
        switch (i11) {
            case 2:
                this.f5947a = new int[10];
                break;
            default:
                this.f5947a = new int[10];
                break;
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m3305a(int i11) {
        return (this.f5948b & (1 << i11)) != 0;
    }

    /* JADX INFO: renamed from: b */
    public int m3306b() {
        int[] iArr = this.f5947a;
        int i11 = this.f5948b - 1;
        this.f5948b = i11;
        return iArr[i11];
    }

    /* JADX INFO: renamed from: c */
    public void m3307c(int i11) {
        int i12 = this.f5948b;
        int[] iArr = this.f5947a;
        if (i12 >= iArr.length) {
            int[] iArrCopyOf = Arrays.copyOf(iArr, iArr.length * 2);
            AbstractC6405j.m14277e(iArrCopyOf, "copyOf(this, newSize)");
            this.f5947a = iArrCopyOf;
        }
        int[] iArr2 = this.f5947a;
        int i13 = this.f5948b;
        this.f5948b = i13 + 1;
        iArr2[i13] = i11;
    }

    /* JADX INFO: renamed from: d */
    public void m3308d(int i11, int i12, int i13) {
        int i14 = this.f5948b;
        int i15 = i14 + 3;
        int[] iArr = this.f5947a;
        if (i15 >= iArr.length) {
            int[] iArrCopyOf = Arrays.copyOf(iArr, iArr.length * 2);
            AbstractC6405j.m14277e(iArrCopyOf, "copyOf(this, newSize)");
            this.f5947a = iArrCopyOf;
        }
        int[] iArr2 = this.f5947a;
        iArr2[i14] = i11 + i13;
        iArr2[i14 + 1] = i12 + i13;
        iArr2[i14 + 2] = i13;
        this.f5948b = i15;
    }

    /* JADX INFO: renamed from: e */
    public void m3309e(int i11, int i12, int i13, int i14) {
        int i15 = this.f5948b;
        int i16 = i15 + 4;
        int[] iArr = this.f5947a;
        if (i16 >= iArr.length) {
            int[] iArrCopyOf = Arrays.copyOf(iArr, iArr.length * 2);
            AbstractC6405j.m14277e(iArrCopyOf, "copyOf(this, newSize)");
            this.f5947a = iArrCopyOf;
        }
        int[] iArr2 = this.f5947a;
        iArr2[i15] = i11;
        iArr2[i15 + 1] = i12;
        iArr2[i15 + 2] = i13;
        iArr2[i15 + 3] = i14;
        this.f5948b = i16;
    }

    /* JADX INFO: renamed from: f */
    public void m3310f(int i11, int i12) {
        if (i11 < i12) {
            int i13 = i11 - 3;
            for (int i14 = i11; i14 < i12; i14 += 3) {
                int[] iArr = this.f5947a;
                int i15 = iArr[i14];
                int i16 = iArr[i12];
                if (i15 < i16 || (i15 == i16 && iArr[i14 + 1] <= iArr[i12 + 1])) {
                    i13 += 3;
                    m3312h(i13, i14);
                }
            }
            m3312h(i13 + 3, i12);
            m3310f(i11, i13);
            m3310f(i13 + 6, i12);
        }
    }

    /* JADX INFO: renamed from: g */
    public void m3311g(int i11, int i12) {
        int[] iArr = this.f5947a;
        if (i11 >= iArr.length) {
            return;
        }
        this.f5948b = (1 << i11) | this.f5948b;
        iArr[i11] = i12;
    }

    /* JADX INFO: renamed from: h */
    public void m3312h(int i11, int i12) {
        int[] iArr = this.f5947a;
        int i13 = iArr[i11];
        iArr[i11] = iArr[i12];
        iArr[i12] = i13;
        int i14 = i11 + 1;
        int i15 = i12 + 1;
        int i16 = iArr[i14];
        iArr[i14] = iArr[i15];
        iArr[i15] = i16;
        int i17 = i11 + 2;
        int i18 = i12 + 2;
        int i19 = iArr[i17];
        iArr[i17] = iArr[i18];
        iArr[i18] = i19;
    }

    public C1474v(int i11) {
        this.f5947a = new int[i11];
    }
}
