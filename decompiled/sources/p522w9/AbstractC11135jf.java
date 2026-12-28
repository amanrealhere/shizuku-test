package p522w9;

/* JADX INFO: renamed from: w9.jf */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC11135jf {
    /* JADX INFO: renamed from: a */
    public static void m20432a(String str, boolean z9) {
        if (!z9) {
            throw new IllegalArgumentException(String.valueOf(str));
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m20433b(Object obj, String str) {
        if (obj == null) {
            throw new NullPointerException(str);
        }
    }
}
