package p186h6;

/* JADX INFO: renamed from: h6.f */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class AbstractC5330f {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int[] f24714a;

    static {
        int[] iArr = new int[EnumC5327c.values().length];
        try {
            iArr[EnumC5327c.END.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[EnumC5327c.ROLLBACK.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[EnumC5327c.BEGIN_EXCLUSIVE.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[EnumC5327c.BEGIN_IMMEDIATE.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr[EnumC5327c.BEGIN_DEFERRED.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        f24714a = iArr;
    }
}
