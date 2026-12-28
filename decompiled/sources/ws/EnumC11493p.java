package ws;

/* JADX INFO: renamed from: ws.p */
/* JADX INFO: loaded from: classes2.dex */
public enum EnumC11493p {
    ExplicitPrime(1),
    ExplicitChar(2),
    NamedCurve(3);

    public static final C11491o Companion = new C11491o();
    private static final EnumC11493p[] byCode;
    private final int code;

    static {
        EnumC11493p enumC11493p;
        EnumC11493p[] enumC11493pArr = new EnumC11493p[256];
        for (int i11 = 0; i11 < 256; i11++) {
            EnumC11493p[] enumC11493pArrValues = values();
            int length = enumC11493pArrValues.length;
            int i12 = 0;
            while (true) {
                if (i12 >= length) {
                    enumC11493p = null;
                    break;
                }
                enumC11493p = enumC11493pArrValues[i12];
                if (enumC11493p.code == i11) {
                    break;
                } else {
                    i12++;
                }
            }
            enumC11493pArr[i11] = enumC11493p;
        }
        byCode = enumC11493pArr;
    }

    EnumC11493p(int i11) {
        this.code = i11;
    }

    /* JADX INFO: renamed from: b */
    public final int m20720b() {
        return this.code;
    }
}
