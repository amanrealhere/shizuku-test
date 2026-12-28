package p048c8;

/* JADX INFO: renamed from: c8.u */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class AbstractC1597u {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int[] f6517a;

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ int[] f6518b;

    static {
        int[] iArr = new int[EnumC1599w.values().length];
        f6518b = iArr;
        try {
            iArr[EnumC1599w.BEVEL.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f6518b[EnumC1599w.MITER.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            f6518b[EnumC1599w.ROUND.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        int[] iArr2 = new int[EnumC1598v.values().length];
        f6517a = iArr2;
        try {
            iArr2[EnumC1598v.BUTT.ordinal()] = 1;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            f6517a[EnumC1598v.ROUND.ordinal()] = 2;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            f6517a[EnumC1598v.UNKNOWN.ordinal()] = 3;
        } catch (NoSuchFieldError unused6) {
        }
    }
}
