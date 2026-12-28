package com.samsung.android.app.sdk.deepsky.barcode.parser.common;

import de.EnumC3990a;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import p545x9.AbstractC11664aa;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012¨\u0006\u0013"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/barcode/parser/common/BarcodeFormat;", "", "Lde/a;", "zxingBarcodeFormat", "<init>", "(Ljava/lang/String;ILde/a;)V", "Lde/a;", "getZxingBarcodeFormat", "()Lde/a;", "QR", "EAN8", "EAN13", "UPCA", "UPCE", "CODE39", "CODE128", "DM", "PDF_417", "AZTEC", "deepsky-sdk-barcode-9.5.3_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public enum BarcodeFormat {
    QR(EnumC3990a.QR_CODE),
    EAN8(EnumC3990a.EAN_8),
    EAN13(EnumC3990a.EAN_13),
    UPCA(EnumC3990a.UPC_A),
    UPCE(EnumC3990a.UPC_E),
    CODE39(EnumC3990a.CODE_39),
    CODE128(EnumC3990a.CODE_128),
    DM(EnumC3990a.DATA_MATRIX),
    PDF_417(EnumC3990a.PDF_417),
    AZTEC(EnumC3990a.AZTEC);

    private static final /* synthetic */ EnumEntries $ENTRIES = AbstractC11664aa.m20951a(values());
    private final EnumC3990a zxingBarcodeFormat;

    BarcodeFormat(EnumC3990a enumC3990a) {
        this.zxingBarcodeFormat = enumC3990a;
    }

    public final EnumC3990a getZxingBarcodeFormat() {
        return this.zxingBarcodeFormat;
    }
}
