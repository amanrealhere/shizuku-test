package q20;

import b50.AbstractC1064d;
import java.util.Arrays;

/* JADX INFO: renamed from: q20.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C8497c {

    /* JADX INFO: renamed from: a */
    public final int[] f36013a;

    public C8497c(int[] iArr) {
        this.f36013a = AbstractC1064d.m2648i(iArr);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C8497c) {
            return Arrays.equals(this.f36013a, ((C8497c) obj).f36013a);
        }
        return false;
    }

    public final int hashCode() {
        int[] iArr = this.f36013a;
        if (iArr == null) {
            return 0;
        }
        int length = iArr.length;
        int i11 = length + 1;
        while (true) {
            length--;
            if (length < 0) {
                return i11;
            }
            i11 = (i11 * 257) ^ iArr[length];
        }
    }
}
