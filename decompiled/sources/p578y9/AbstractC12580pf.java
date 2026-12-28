package p578y9;

import java.io.Serializable;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: y9.pf */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC12580pf {
    /* JADX INFO: renamed from: a */
    public static String m22104a(int i11, int i12, String str) {
        if (i11 < 0) {
            return AbstractC12598qf.m22132a("%s (%s) must not be negative", str, Integer.valueOf(i11));
        }
        if (i12 >= 0) {
            return AbstractC12598qf.m22132a("%s (%s) must not be greater than size (%s)", str, Integer.valueOf(i11), Integer.valueOf(i12));
        }
        throw new IllegalArgumentException(AbstractC8471a.m17545f(i12, "negative size: "));
    }

    /* JADX INFO: renamed from: b */
    public static void m22105b(int i11, String str, boolean z9) {
        if (!z9) {
            throw new IllegalArgumentException(AbstractC12598qf.m22132a(str, Integer.valueOf(i11)));
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m22106c(String str, Object obj, boolean z9) {
        if (!z9) {
            throw new IllegalArgumentException(AbstractC12598qf.m22132a(str, obj));
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m22107d(boolean z9) {
        if (!z9) {
            throw new IllegalArgumentException();
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m22108e(boolean z9, Object obj) {
        if (!z9) {
            throw new IllegalArgumentException(String.valueOf(obj));
        }
    }

    /* JADX INFO: renamed from: f */
    public static void m22109f(boolean z9, String str, long j11) {
        if (!z9) {
            throw new IllegalArgumentException(AbstractC12598qf.m22132a(str, Long.valueOf(j11)));
        }
    }

    /* JADX INFO: renamed from: g */
    public static void m22110g(boolean z9, String str, Object obj, Serializable serializable) {
        if (!z9) {
            throw new IllegalArgumentException(AbstractC12598qf.m22132a(str, obj, serializable));
        }
    }

    /* JADX INFO: renamed from: h */
    public static void m22111h(int i11, int i12) {
        String strM22132a;
        if (i11 < 0 || i11 >= i12) {
            if (i11 < 0) {
                strM22132a = AbstractC12598qf.m22132a("%s (%s) must not be negative", "index", Integer.valueOf(i11));
            } else {
                if (i12 < 0) {
                    throw new IllegalArgumentException(AbstractC8471a.m17545f(i12, "negative size: "));
                }
                strM22132a = AbstractC12598qf.m22132a("%s (%s) must be less than size (%s)", "index", Integer.valueOf(i11), Integer.valueOf(i12));
            }
            throw new IndexOutOfBoundsException(strM22132a);
        }
    }

    /* JADX INFO: renamed from: i */
    public static void m22112i(Object obj, String str) {
        if (obj == null) {
            throw new NullPointerException(String.valueOf(str));
        }
    }

    /* JADX INFO: renamed from: j */
    public static void m22113j(int i11, int i12) {
        if (i11 < 0 || i11 > i12) {
            throw new IndexOutOfBoundsException(m22104a(i11, i12, "index"));
        }
    }

    /* JADX INFO: renamed from: k */
    public static void m22114k(int i11, int i12, int i13) {
        String strM22104a;
        if (i11 < 0 || i12 < i11 || i12 > i13) {
            if (i11 < 0 || i11 > i13) {
                strM22104a = m22104a(i11, i13, "start index");
            } else {
                strM22104a = (i12 < 0 || i12 > i13) ? m22104a(i12, i13, "end index") : AbstractC12598qf.m22132a("end index (%s) must not be less than start index (%s)", Integer.valueOf(i12), Integer.valueOf(i11));
            }
            throw new IndexOutOfBoundsException(strM22104a);
        }
    }

    /* JADX INFO: renamed from: l */
    public static void m22115l(int i11, String str, boolean z9) {
        if (!z9) {
            throw new IllegalStateException(AbstractC12598qf.m22132a(str, Integer.valueOf(i11)));
        }
    }

    /* JADX INFO: renamed from: m */
    public static void m22116m(String str, Object obj, boolean z9) {
        if (!z9) {
            throw new IllegalStateException(AbstractC12598qf.m22132a(str, obj));
        }
    }

    /* JADX INFO: renamed from: n */
    public static void m22117n(String str, boolean z9) {
        if (!z9) {
            throw new IllegalStateException(String.valueOf(str));
        }
    }

    /* JADX INFO: renamed from: o */
    public static void m22118o(boolean z9) {
        if (!z9) {
            throw new IllegalStateException();
        }
    }
}
