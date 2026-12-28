package p545x9;

import q00.AbstractC8471a;

/* JADX INFO: renamed from: x9.u9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC11903u9 {
    /* JADX INFO: renamed from: a */
    public static void m21298a(int i11, int i12) {
        String strM21307a;
        if (i11 < 0 || i11 >= i12) {
            if (i11 < 0) {
                strM21307a = AbstractC11915v9.m21307a("%s (%s) must not be negative", "index", Integer.valueOf(i11));
            } else {
                if (i12 < 0) {
                    throw new IllegalArgumentException(AbstractC8471a.m17545f(i12, "negative size: "));
                }
                strM21307a = AbstractC11915v9.m21307a("%s (%s) must be less than size (%s)", "index", Integer.valueOf(i11), Integer.valueOf(i12));
            }
            throw new IndexOutOfBoundsException(strM21307a);
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m21299b(int i11, int i12) {
        if (i11 < 0 || i11 > i12) {
            throw new IndexOutOfBoundsException(m21301d(i11, i12, "index"));
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m21300c(int i11, int i12, int i13) {
        String strM21301d;
        if (i11 < 0 || i12 < i11 || i12 > i13) {
            if (i11 < 0 || i11 > i13) {
                strM21301d = m21301d(i11, i13, "start index");
            } else {
                strM21301d = (i12 < 0 || i12 > i13) ? m21301d(i12, i13, "end index") : AbstractC11915v9.m21307a("end index (%s) must not be less than start index (%s)", Integer.valueOf(i12), Integer.valueOf(i11));
            }
            throw new IndexOutOfBoundsException(strM21301d);
        }
    }

    /* JADX INFO: renamed from: d */
    public static String m21301d(int i11, int i12, String str) {
        if (i11 < 0) {
            return AbstractC11915v9.m21307a("%s (%s) must not be negative", str, Integer.valueOf(i11));
        }
        if (i12 >= 0) {
            return AbstractC11915v9.m21307a("%s (%s) must not be greater than size (%s)", str, Integer.valueOf(i11), Integer.valueOf(i12));
        }
        throw new IllegalArgumentException(AbstractC8471a.m17545f(i12, "negative size: "));
    }
}
