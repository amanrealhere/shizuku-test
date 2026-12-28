package p578y9;

import q00.AbstractC8471a;

/* JADX INFO: renamed from: y9.pb */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC12576pb {
    /* JADX INFO: renamed from: a */
    public static void m22089a(int i11, int i12) {
        String strM22123a;
        if (i11 < 0 || i11 >= i12) {
            if (i11 < 0) {
                strM22123a = AbstractC12594qb.m22123a("%s (%s) must not be negative", "index", Integer.valueOf(i11));
            } else {
                if (i12 < 0) {
                    throw new IllegalArgumentException(AbstractC8471a.m17545f(i12, "negative size: "));
                }
                strM22123a = AbstractC12594qb.m22123a("%s (%s) must be less than size (%s)", "index", Integer.valueOf(i11), Integer.valueOf(i12));
            }
            throw new IndexOutOfBoundsException(strM22123a);
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m22090b(int i11, int i12, int i13) {
        String strM22092d;
        if (i11 < 0 || i12 < i11 || i12 > i13) {
            if (i11 < 0 || i11 > i13) {
                strM22092d = m22092d(i11, i13, "start index");
            } else {
                strM22092d = (i12 < 0 || i12 > i13) ? m22092d(i12, i13, "end index") : AbstractC12594qb.m22123a("end index (%s) must not be less than start index (%s)", Integer.valueOf(i12), Integer.valueOf(i11));
            }
            throw new IndexOutOfBoundsException(strM22092d);
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m22091c(String str, boolean z9) {
        if (!z9) {
            throw new IllegalStateException(str);
        }
    }

    /* JADX INFO: renamed from: d */
    public static String m22092d(int i11, int i12, String str) {
        if (i11 < 0) {
            return AbstractC12594qb.m22123a("%s (%s) must not be negative", str, Integer.valueOf(i11));
        }
        if (i12 >= 0) {
            return AbstractC12594qb.m22123a("%s (%s) must not be greater than size (%s)", str, Integer.valueOf(i11), Integer.valueOf(i12));
        }
        throw new IllegalArgumentException(AbstractC8471a.m17545f(i12, "negative size: "));
    }
}
