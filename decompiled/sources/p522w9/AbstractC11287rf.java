package p522w9;

import com.samsung.android.ocr.AbstractC2834b;
import p257k3.AbstractC6317a;

/* JADX INFO: renamed from: w9.rf */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC11287rf {
    /* JADX INFO: renamed from: a */
    public static void m20550a(int i11, int i12, int i13) {
        if (i11 < 0 || i12 > i13) {
            StringBuilder sbM8502s = AbstractC2834b.m8502s("startIndex: ", ", endIndex: ", ", size: ", i11, i12);
            sbM8502s.append(i13);
            throw new IndexOutOfBoundsException(sbM8502s.toString());
        }
        if (i11 > i12) {
            throw new IllegalArgumentException(AbstractC6317a.m14163g(i11, i12, "startIndex: ", " > endIndex: "));
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m20551b(int i11, int i12, int i13) {
        if (i11 < 0 || i12 > i13) {
            StringBuilder sbM8502s = AbstractC2834b.m8502s("fromIndex: ", ", toIndex: ", ", size: ", i11, i12);
            sbM8502s.append(i13);
            throw new IndexOutOfBoundsException(sbM8502s.toString());
        }
        if (i11 > i12) {
            throw new IllegalArgumentException(AbstractC6317a.m14163g(i11, i12, "fromIndex: ", " > toIndex: "));
        }
    }
}
