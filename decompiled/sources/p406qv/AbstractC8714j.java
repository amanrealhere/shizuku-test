package p406qv;

/* JADX INFO: renamed from: qv.j */
/* JADX INFO: loaded from: classes2.dex */
public abstract /* synthetic */ class AbstractC8714j {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int[] f36564a;

    static {
        int[] iArr = new int[EnumC8712h.values().length];
        try {
            iArr[EnumC8712h.FROM_DEPENDENCIES.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[EnumC8712h.FROM_CLASS_LOADER.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[EnumC8712h.FALLBACK.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        f36564a = iArr;
    }
}
