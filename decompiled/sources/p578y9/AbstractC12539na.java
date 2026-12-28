package p578y9;

import q00.AbstractC8471a;

/* JADX INFO: renamed from: y9.na */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC12539na {
    /* JADX INFO: renamed from: a */
    public static void m22057a(int i11, int i12) {
        String strM22079a;
        if (i11 < 0 || i11 >= i12) {
            if (i11 < 0) {
                strM22079a = AbstractC12557oa.m22079a("%s (%s) must not be negative", "index", Integer.valueOf(i11));
            } else {
                if (i12 < 0) {
                    throw new IllegalArgumentException(AbstractC8471a.m17545f(i12, "negative size: "));
                }
                strM22079a = AbstractC12557oa.m22079a("%s (%s) must be less than size (%s)", "index", Integer.valueOf(i11), Integer.valueOf(i12));
            }
            throw new IndexOutOfBoundsException(strM22079a);
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m22058b(int i11, int i12, int i13) {
        String strM22059c;
        if (i11 < 0 || i12 < i11 || i12 > i13) {
            if (i11 < 0 || i11 > i13) {
                strM22059c = m22059c(i11, i13, "start index");
            } else {
                strM22059c = (i12 < 0 || i12 > i13) ? m22059c(i12, i13, "end index") : AbstractC12557oa.m22079a("end index (%s) must not be less than start index (%s)", Integer.valueOf(i12), Integer.valueOf(i11));
            }
            throw new IndexOutOfBoundsException(strM22059c);
        }
    }

    /* JADX INFO: renamed from: c */
    public static String m22059c(int i11, int i12, String str) {
        if (i11 < 0) {
            return AbstractC12557oa.m22079a("%s (%s) must not be negative", str, Integer.valueOf(i11));
        }
        if (i12 >= 0) {
            return AbstractC12557oa.m22079a("%s (%s) must not be greater than size (%s)", str, Integer.valueOf(i11), Integer.valueOf(i12));
        }
        throw new IllegalArgumentException(AbstractC8471a.m17545f(i12, "negative size: "));
    }
}
