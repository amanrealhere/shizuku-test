package p356ot;

/* JADX INFO: renamed from: ot.f */
/* JADX INFO: loaded from: classes2.dex */
public abstract /* synthetic */ class AbstractC8009f {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int[] f33936a;

    static {
        int[] iArr = new int[EnumC8019p.values().length];
        try {
            iArr[EnumC8019p.BINARY.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[EnumC8019p.TEXT.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[EnumC8019p.CLOSE.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[EnumC8019p.PING.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr[EnumC8019p.PONG.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        f33936a = iArr;
    }
}
