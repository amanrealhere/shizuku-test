package p252jy;

/* JADX INFO: renamed from: jy.a */
/* JADX INFO: loaded from: classes2.dex */
public abstract /* synthetic */ class AbstractC6232a {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int[] f27647a;

    static {
        int[] iArr = new int[EnumC6234c.values().length];
        try {
            iArr[EnumC6234c.PARKING.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[EnumC6234c.BLOCKING.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[EnumC6234c.CPU_ACQUIRED.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[EnumC6234c.DORMANT.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr[EnumC6234c.TERMINATED.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        f27647a = iArr;
    }
}
