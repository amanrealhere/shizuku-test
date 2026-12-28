package androidx.fragment.app;

/* JADX INFO: renamed from: androidx.fragment.app.p2 */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class AbstractC0482p2 {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int[] f2042a;

    static {
        int[] iArr = new int[EnumC0486q2.values().length];
        try {
            iArr[EnumC0486q2.REMOVED.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[EnumC0486q2.VISIBLE.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[EnumC0486q2.GONE.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[EnumC0486q2.INVISIBLE.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        f2042a = iArr;
    }
}
