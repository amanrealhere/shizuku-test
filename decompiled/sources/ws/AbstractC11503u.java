package ws;

/* JADX INFO: renamed from: ws.u */
/* JADX INFO: loaded from: classes2.dex */
public abstract /* synthetic */ class AbstractC11503u {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int[] f44501a;

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ int[] f44502b;

    static {
        int[] iArr = new int[EnumC11489n.values().length];
        try {
            iArr[EnumC11489n.ECDHE.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[EnumC11489n.RSA.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        f44501a = iArr;
        int[] iArr2 = new int[EnumC11490n0.values().length];
        try {
            iArr2[EnumC11490n0.Certificate.ordinal()] = 1;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr2[EnumC11490n0.CertificateRequest.ordinal()] = 2;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr2[EnumC11490n0.ServerKeyExchange.ordinal()] = 3;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr2[EnumC11490n0.ServerDone.ordinal()] = 4;
        } catch (NoSuchFieldError unused6) {
        }
        f44502b = iArr2;
    }
}
