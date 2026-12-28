package p255k1;

/* JADX INFO: renamed from: k1.z */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class AbstractC6279z {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int[] f27747a;

    static {
        int[] iArr = new int[EnumC6272s.values().length];
        try {
            iArr[EnumC6272s.ActiveParent.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[EnumC6272s.Active.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[EnumC6272s.Captured.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[EnumC6272s.Inactive.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        f27747a = iArr;
    }
}
