package androidx.room;

/* JADX INFO: renamed from: androidx.room.a */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class AbstractC0623a {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int[] f3123a;

    static {
        int[] iArr = new int[EnumC0642g0.values().length];
        try {
            iArr[EnumC0642g0.TRUNCATE.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[EnumC0642g0.WRITE_AHEAD_LOGGING.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        f3123a = iArr;
    }
}
