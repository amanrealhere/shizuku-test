package p250jw;

/* JADX INFO: renamed from: jw.e */
/* JADX INFO: loaded from: classes2.dex */
public abstract /* synthetic */ class AbstractC6203e {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int[] f27554a;

    static {
        int[] iArr = new int[EnumC6200b.values().length];
        try {
            iArr[EnumC6200b.FLEXIBLE_LOWER_BOUND.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[EnumC6200b.FLEXIBLE_UPPER_BOUND.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[EnumC6200b.INFLEXIBLE.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        f27554a = iArr;
    }
}
