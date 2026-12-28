package ws;

/* JADX INFO: renamed from: ws.q0 */
/* JADX INFO: loaded from: classes2.dex */
public enum EnumC11496q0 {
    ChangeCipherSpec(20),
    Alert(21),
    Handshake(22),
    ApplicationData(23);

    public static final C11494p0 Companion = new C11494p0();
    private static final EnumC11496q0[] byCode;
    private final int code;

    static {
        EnumC11496q0 enumC11496q0;
        EnumC11496q0[] enumC11496q0Arr = new EnumC11496q0[256];
        for (int i11 = 0; i11 < 256; i11++) {
            EnumC11496q0[] enumC11496q0ArrValues = values();
            int length = enumC11496q0ArrValues.length;
            int i12 = 0;
            while (true) {
                if (i12 >= length) {
                    enumC11496q0 = null;
                    break;
                }
                enumC11496q0 = enumC11496q0ArrValues[i12];
                if (enumC11496q0.code == i11) {
                    break;
                } else {
                    i12++;
                }
            }
            enumC11496q0Arr[i11] = enumC11496q0;
        }
        byCode = enumC11496q0Arr;
    }

    EnumC11496q0(int i11) {
        this.code = i11;
    }

    /* JADX INFO: renamed from: b */
    public final int m20722b() {
        return this.code;
    }
}
