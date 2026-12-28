package ws;

/* JADX INFO: renamed from: ws.r */
/* JADX INFO: loaded from: classes2.dex */
public enum EnumC11497r {
    WARNING(1),
    FATAL(2);

    public static final C11495q Companion = new C11495q();
    private static final EnumC11497r[] byCode;
    private final int code;

    static {
        EnumC11497r enumC11497r;
        EnumC11497r[] enumC11497rArr = new EnumC11497r[256];
        for (int i11 = 0; i11 < 256; i11++) {
            EnumC11497r[] enumC11497rArrValues = values();
            int length = enumC11497rArrValues.length;
            int i12 = 0;
            while (true) {
                if (i12 >= length) {
                    enumC11497r = null;
                    break;
                }
                enumC11497r = enumC11497rArrValues[i12];
                if (enumC11497r.code == i11) {
                    break;
                } else {
                    i12++;
                }
            }
            enumC11497rArr[i11] = enumC11497r;
        }
        byCode = enumC11497rArr;
    }

    EnumC11497r(int i11) {
        this.code = i11;
    }

    /* JADX INFO: renamed from: b */
    public final int m20724b() {
        return this.code;
    }
}
