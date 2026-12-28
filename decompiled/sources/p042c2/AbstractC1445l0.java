package p042c2;

/* JADX INFO: renamed from: c2.l0 */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class AbstractC1445l0 {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int[] f5833a;

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ int[] f5834b;

    static {
        int[] iArr = new int[EnumC1421d0.values().length];
        try {
            iArr[EnumC1421d0.LookaheadMeasuring.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[EnumC1421d0.Measuring.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[EnumC1421d0.LayingOut.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[EnumC1421d0.LookaheadLayingOut.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        f5833a = iArr;
        int[] iArr2 = new int[EnumC1427f0.values().length];
        try {
            iArr2[EnumC1427f0.InMeasureBlock.ordinal()] = 1;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr2[EnumC1427f0.InLayoutBlock.ordinal()] = 2;
        } catch (NoSuchFieldError unused6) {
        }
        f5834b = iArr2;
    }
}
