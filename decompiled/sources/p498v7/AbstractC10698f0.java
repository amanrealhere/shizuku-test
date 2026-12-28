package p498v7;

/* JADX INFO: renamed from: v7.f0 */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class AbstractC10698f0 {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int[] f42694a;

    static {
        int[] iArr = new int[EnumC10700g0.values().length];
        f42694a = iArr;
        try {
            iArr[EnumC10700g0.HARDWARE.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f42694a[EnumC10700g0.SOFTWARE.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            f42694a[EnumC10700g0.AUTOMATIC.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
    }
}
