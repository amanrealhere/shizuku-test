package p522w9;

/* JADX INFO: renamed from: w9.ng */
/* JADX INFO: loaded from: classes.dex */
public enum EnumC11212ng implements InterfaceC11177m0 {
    UNRECOGNIZED(0),
    CODE_128(1),
    CODE_39(2),
    CODE_93(3),
    CODABAR(4),
    DATA_MATRIX(5),
    EAN_13(6),
    EAN_8(7),
    ITF(8),
    QR_CODE(9),
    UPC_A(10),
    UPC_E(11),
    PDF417(12),
    AZTEC(13),
    DATABAR(14),
    TEZ_CODE(16);

    private final int zzr;

    EnumC11212ng(int i11) {
        this.zzr = i11;
    }

    @Override // p522w9.InterfaceC11177m0
    /* JADX INFO: renamed from: a */
    public final int mo20381a() {
        return this.zzr;
    }
}
