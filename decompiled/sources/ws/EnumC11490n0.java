package ws;

/* JADX INFO: renamed from: ws.n0 */
/* JADX INFO: loaded from: classes2.dex */
public enum EnumC11490n0 {
    HelloRequest(0),
    ClientHello(1),
    ServerHello(2),
    Certificate(11),
    ServerKeyExchange(12),
    CertificateRequest(13),
    ServerDone(14),
    CertificateVerify(15),
    ClientKeyExchange(16),
    Finished(20);

    public static final C11488m0 Companion = new C11488m0();
    private static final EnumC11490n0[] byCode;
    private final int code;

    static {
        EnumC11490n0 enumC11490n0;
        EnumC11490n0[] enumC11490n0Arr = new EnumC11490n0[256];
        for (int i11 = 0; i11 < 256; i11++) {
            EnumC11490n0[] enumC11490n0ArrValues = values();
            int length = enumC11490n0ArrValues.length;
            int i12 = 0;
            while (true) {
                if (i12 >= length) {
                    enumC11490n0 = null;
                    break;
                }
                enumC11490n0 = enumC11490n0ArrValues[i12];
                if (enumC11490n0.code == i11) {
                    break;
                } else {
                    i12++;
                }
            }
            enumC11490n0Arr[i11] = enumC11490n0;
        }
        byCode = enumC11490n0Arr;
    }

    EnumC11490n0(int i11) {
        this.code = i11;
    }

    /* JADX INFO: renamed from: b */
    public final int m20718b() {
        return this.code;
    }
}
