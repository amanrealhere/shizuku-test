package p255k1;

/* JADX INFO: renamed from: k1.v */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class AbstractC6275v {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int[] f27740a;

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ int[] f27741b;

    static {
        int[] iArr = new int[EnumC6253a.values().length];
        try {
            iArr[EnumC6253a.None.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[EnumC6253a.Redirected.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[EnumC6253a.Cancelled.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[EnumC6253a.RedirectCancelled.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        f27740a = iArr;
        int[] iArr2 = new int[EnumC6272s.values().length];
        try {
            iArr2[EnumC6272s.Active.ordinal()] = 1;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr2[EnumC6272s.Captured.ordinal()] = 2;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            iArr2[EnumC6272s.ActiveParent.ordinal()] = 3;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            iArr2[EnumC6272s.Inactive.ordinal()] = 4;
        } catch (NoSuchFieldError unused8) {
        }
        f27741b = iArr2;
    }
}
