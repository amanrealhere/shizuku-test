package p578y9;

import q00.AbstractC8471a;

/* JADX INFO: renamed from: y9.xc */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC12721xc {
    /* JADX INFO: renamed from: a */
    public static void m22237a(int i11, int i12) {
        String strM22246a;
        if (i11 < 0 || i11 >= i12) {
            if (i11 < 0) {
                strM22246a = AbstractC12739yc.m22246a("%s (%s) must not be negative", "index", Integer.valueOf(i11));
            } else {
                if (i12 < 0) {
                    throw new IllegalArgumentException(AbstractC8471a.m17545f(i12, "negative size: "));
                }
                strM22246a = AbstractC12739yc.m22246a("%s (%s) must be less than size (%s)", "index", Integer.valueOf(i11), Integer.valueOf(i12));
            }
            throw new IndexOutOfBoundsException(strM22246a);
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m22238b(int i11, int i12, int i13) {
        String strM22239c;
        if (i11 < 0 || i12 < i11 || i12 > i13) {
            if (i11 < 0 || i11 > i13) {
                strM22239c = m22239c(i11, i13, "start index");
            } else {
                strM22239c = (i12 < 0 || i12 > i13) ? m22239c(i12, i13, "end index") : AbstractC12739yc.m22246a("end index (%s) must not be less than start index (%s)", Integer.valueOf(i12), Integer.valueOf(i11));
            }
            throw new IndexOutOfBoundsException(strM22239c);
        }
    }

    /* JADX INFO: renamed from: c */
    public static String m22239c(int i11, int i12, String str) {
        if (i11 < 0) {
            return AbstractC12739yc.m22246a("%s (%s) must not be negative", str, Integer.valueOf(i11));
        }
        if (i12 >= 0) {
            return AbstractC12739yc.m22246a("%s (%s) must not be greater than size (%s)", str, Integer.valueOf(i11), Integer.valueOf(i12));
        }
        throw new IllegalArgumentException(AbstractC8471a.m17545f(i12, "negative size: "));
    }
}
