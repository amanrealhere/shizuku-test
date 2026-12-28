package p048c8;

import java.util.Arrays;
import p522w9.AbstractC11140k1;

/* JADX INFO: renamed from: c8.c */
/* JADX INFO: loaded from: classes.dex */
public final class C1579c {

    /* JADX INFO: renamed from: a */
    public final float[] f6453a;

    /* JADX INFO: renamed from: b */
    public final int[] f6454b;

    public C1579c(int[] iArr, float[] fArr) {
        this.f6453a = fArr;
        this.f6454b = iArr;
    }

    /* JADX INFO: renamed from: a */
    public final void m3448a(C1579c c1579c) {
        int i11 = 0;
        while (true) {
            int[] iArr = c1579c.f6454b;
            if (i11 >= iArr.length) {
                return;
            }
            this.f6453a[i11] = c1579c.f6453a[i11];
            this.f6454b[i11] = iArr[i11];
            i11++;
        }
    }

    /* JADX INFO: renamed from: b */
    public final C1579c m3449b(float[] fArr) {
        int iM20438c;
        int[] iArr = new int[fArr.length];
        for (int i11 = 0; i11 < fArr.length; i11++) {
            float f11 = fArr[i11];
            float[] fArr2 = this.f6453a;
            int iBinarySearch = Arrays.binarySearch(fArr2, f11);
            int[] iArr2 = this.f6454b;
            if (iBinarySearch >= 0) {
                iM20438c = iArr2[iBinarySearch];
            } else {
                int i12 = -(iBinarySearch + 1);
                if (i12 == 0) {
                    iM20438c = iArr2[0];
                } else if (i12 == iArr2.length - 1) {
                    iM20438c = iArr2[iArr2.length - 1];
                } else {
                    int i13 = i12 - 1;
                    float f12 = fArr2[i13];
                    iM20438c = AbstractC11140k1.m20438c((f11 - f12) / (fArr2[i12] - f12), iArr2[i13], iArr2[i12]);
                }
            }
            iArr[i11] = iM20438c;
        }
        return new C1579c(iArr, fArr);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C1579c.class == obj.getClass()) {
            C1579c c1579c = (C1579c) obj;
            if (Arrays.equals(this.f6453a, c1579c.f6453a) && Arrays.equals(this.f6454b, c1579c.f6454b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f6454b) + (Arrays.hashCode(this.f6453a) * 31);
    }
}
