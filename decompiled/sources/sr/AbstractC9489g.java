package sr;

/* JADX INFO: renamed from: sr.g */
/* JADX INFO: loaded from: classes2.dex */
public abstract /* synthetic */ class AbstractC9489g {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int[] f38966a;

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ int[] f38967b;

    static {
        int[] iArr = new int[EnumC9490h.values().length];
        f38967b = iArr;
        try {
            iArr[EnumC9490h.PLAINTEXT.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f38967b[EnumC9490h.TLS.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        int[] iArr2 = new int[EnumC9488f.values().length];
        f38966a = iArr2;
        try {
            iArr2[EnumC9488f.TLS.ordinal()] = 1;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            f38966a[EnumC9488f.PLAINTEXT.ordinal()] = 2;
        } catch (NoSuchFieldError unused4) {
        }
    }
}
