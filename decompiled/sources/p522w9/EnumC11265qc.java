package p522w9;

import com.samsung.android.spen.pen.SpenSettingSelectionInfo;

/* JADX INFO: renamed from: w9.qc */
/* JADX INFO: loaded from: classes.dex */
public enum EnumC11265qc implements InterfaceC11177m0 {
    FORMAT_UNKNOWN(0),
    FORMAT_CODE_128(1),
    FORMAT_CODE_39(2),
    FORMAT_CODE_93(4),
    FORMAT_CODABAR(8),
    FORMAT_DATA_MATRIX(16),
    FORMAT_EAN_13(32),
    FORMAT_EAN_8(64),
    FORMAT_ITF(128),
    FORMAT_QR_CODE(256),
    FORMAT_UPC_A(512),
    FORMAT_UPC_E(SpenSettingSelectionInfo.FIND_TYPE_FORMULA),
    FORMAT_PDF417(SpenSettingSelectionInfo.FIND_TYPE_TABLE),
    FORMAT_AZTEC(SpenSettingSelectionInfo.FIND_TYPE_WEB);

    private final int zzp;

    EnumC11265qc(int i11) {
        this.zzp = i11;
    }

    @Override // p522w9.InterfaceC11177m0
    /* JADX INFO: renamed from: a */
    public final int mo20381a() {
        return this.zzp;
    }
}
