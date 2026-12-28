package p000a;

import com.samsung.android.ocr.AbstractC2834b;
import p257k3.AbstractC6317a;

/* JADX INFO: renamed from: a.a */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0000a {
    /* JADX INFO: renamed from: a */
    public static final void m0a(int i11, int i12) {
        if (i11 < 0 || i11 >= i12) {
            throw new IndexOutOfBoundsException(AbstractC6317a.m14163g(i11, i12, "index: ", ", size: "));
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m1b(int i11, int i12) {
        if (i11 < 0 || i11 > i12) {
            throw new IndexOutOfBoundsException(AbstractC6317a.m14163g(i11, i12, "index: ", ", size: "));
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m2c(int i11, int i12, int i13) {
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
