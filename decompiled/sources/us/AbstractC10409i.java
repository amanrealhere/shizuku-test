package us;

/* JADX INFO: renamed from: us.i */
/* JADX INFO: loaded from: classes2.dex */
public abstract /* synthetic */ class AbstractC10409i {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int[] f41664a;

    static {
        int[] iArr = new int[EnumC10415o.values().length];
        try {
            iArr[EnumC10415o.READ.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[EnumC10415o.WRITE.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[EnumC10415o.ACCEPT.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[EnumC10415o.CONNECT.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        f41664a = iArr;
    }
}
