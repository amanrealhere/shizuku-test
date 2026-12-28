package p255k1;

/* JADX INFO: renamed from: k1.i */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class AbstractC6262i {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int[] f27714a;

    static {
        int[] iArr = new int[EnumC6253a.values().length];
        try {
            iArr[EnumC6253a.Redirected.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[EnumC6253a.Cancelled.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[EnumC6253a.RedirectCancelled.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[EnumC6253a.None.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        f27714a = iArr;
    }
}
