package p131ey;

/* JADX INFO: renamed from: ey.r0 */
/* JADX INFO: loaded from: classes2.dex */
public abstract /* synthetic */ class AbstractC4412r0 {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int[] f21895a;

    static {
        int[] iArr = new int[EnumC4380g1.values().length];
        try {
            iArr[EnumC4380g1.START.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[EnumC4380g1.STOP.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[EnumC4380g1.STOP_AND_RESET_REPLAY_CACHE.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        f21895a = iArr;
    }
}
