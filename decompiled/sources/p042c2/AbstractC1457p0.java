package p042c2;

/* JADX INFO: renamed from: c2.p0 */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class AbstractC1457p0 {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int[] f5864a;

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ int[] f5865b;

    static {
        int[] iArr = new int[EnumC1421d0.values().length];
        try {
            iArr[EnumC1421d0.Measuring.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[EnumC1421d0.LayingOut.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        f5864a = iArr;
        int[] iArr2 = new int[EnumC1427f0.values().length];
        try {
            iArr2[EnumC1427f0.InMeasureBlock.ordinal()] = 1;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr2[EnumC1427f0.InLayoutBlock.ordinal()] = 2;
        } catch (NoSuchFieldError unused4) {
        }
        f5865b = iArr2;
    }
}
