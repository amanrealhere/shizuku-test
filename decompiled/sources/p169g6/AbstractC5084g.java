package p169g6;

/* JADX INFO: renamed from: g6.g */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class AbstractC5084g {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int[] f23909a;

    static {
        int[] iArr = new int[EnumC5083f.values().length];
        try {
            iArr[EnumC5083f.ON_CONFIGURE.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[EnumC5083f.ON_CREATE.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[EnumC5083f.ON_UPGRADE.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[EnumC5083f.ON_DOWNGRADE.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr[EnumC5083f.ON_OPEN.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        f23909a = iArr;
    }
}
