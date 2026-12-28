package p600z;

import com.arcsoft.libarccommon.utils.ArcCommonLog;
import java.util.Arrays;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7329l;
import p200hv.C5479h;
import p522w9.AbstractC11346v1;

/* JADX INFO: renamed from: z.o */
/* JADX INFO: loaded from: classes.dex */
public final class C12948o {

    /* JADX INFO: renamed from: a */
    public int[] f47877a;

    /* JADX INFO: renamed from: b */
    public int f47878b;

    public C12948o(int i11) {
        this.f47877a = i11 == 0 ? AbstractC12944k.f47866a : new int[i11];
    }

    /* JADX INFO: renamed from: a */
    public final void m22447a(int i11) {
        int i12 = this.f47878b + 1;
        int[] iArr = this.f47877a;
        if (iArr.length < i12) {
            int[] iArrCopyOf = Arrays.copyOf(iArr, Math.max(i12, (iArr.length * 3) / 2));
            AbstractC6405j.m14277e(iArrCopyOf, "copyOf(...)");
            this.f47877a = iArrCopyOf;
        }
        int[] iArr2 = this.f47877a;
        int i13 = this.f47878b;
        iArr2[i13] = i11;
        this.f47878b = i13 + 1;
    }

    /* JADX INFO: renamed from: b */
    public final int m22448b(int i11) {
        if (i11 < 0 || i11 >= this.f47878b) {
            throw new IndexOutOfBoundsException("Index must be between 0 and size");
        }
        return this.f47877a[i11];
    }

    /* JADX INFO: renamed from: c */
    public final int m22449c(int i11) {
        int i12;
        if (i11 < 0 || i11 >= (i12 = this.f47878b)) {
            throw new IndexOutOfBoundsException("Index must be between 0 and size");
        }
        int[] iArr = this.f47877a;
        int i13 = iArr[i11];
        if (i11 != i12 - 1) {
            AbstractC7329l.m15692i(i11, i11 + 1, iArr, iArr, i12);
        }
        this.f47878b--;
        return i13;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C12948o) {
            C12948o c12948o = (C12948o) obj;
            int i11 = c12948o.f47878b;
            int i12 = this.f47878b;
            if (i11 == i12) {
                int[] iArr = this.f47877a;
                int[] iArr2 = c12948o.f47877a;
                C5479h c5479hM20600g = AbstractC11346v1.m20600g(0, i12);
                int i13 = c5479hM20600g.f25222a;
                int i14 = c5479hM20600g.f25223b;
                if (i13 > i14) {
                    return true;
                }
                while (iArr[i13] == iArr2[i13]) {
                    if (i13 == i14) {
                        return true;
                    }
                    i13++;
                }
                return false;
            }
        }
        return false;
    }

    public final int hashCode() {
        int[] iArr = this.f47877a;
        int i11 = this.f47878b;
        int iHashCode = 0;
        for (int i12 = 0; i12 < i11; i12++) {
            iHashCode += Integer.hashCode(iArr[i12]) * 31;
        }
        return iHashCode;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append((CharSequence) "[");
        int[] iArr = this.f47877a;
        int i11 = this.f47878b;
        for (int i12 = 0; i12 < i11; i12++) {
            int i13 = iArr[i12];
            if (i12 == -1) {
                sb2.append((CharSequence) "...");
                String string = sb2.toString();
                AbstractC6405j.m14277e(string, "toString(...)");
                return string;
            }
            if (i12 != 0) {
                sb2.append((CharSequence) ArcCommonLog.TAG_COMMA);
            }
            sb2.append(i13);
        }
        sb2.append((CharSequence) "]");
        String string2 = sb2.toString();
        AbstractC6405j.m14277e(string2, "toString(...)");
        return string2;
    }

    public /* synthetic */ C12948o() {
        this(16);
    }
}
