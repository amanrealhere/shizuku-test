package cz;

import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: cz.f0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C3596f0 {

    /* JADX INFO: renamed from: a */
    public int f19468a;

    /* JADX INFO: renamed from: b */
    public final int[] f19469b = new int[10];

    /* JADX INFO: renamed from: a */
    public final int m10834a() {
        if ((this.f19468a & 128) != 0) {
            return this.f19469b[7];
        }
        return 65535;
    }

    /* JADX INFO: renamed from: b */
    public final void m10835b(C3596f0 other) {
        AbstractC6405j.m14278f(other, "other");
        for (int i11 = 0; i11 < 10; i11++) {
            if (((1 << i11) & other.f19468a) != 0) {
                m10836c(i11, other.f19469b[i11]);
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m10836c(int i11, int i12) {
        if (i11 >= 0) {
            int[] iArr = this.f19469b;
            if (i11 >= iArr.length) {
                return;
            }
            this.f19468a = (1 << i11) | this.f19468a;
            iArr[i11] = i12;
        }
    }
}
