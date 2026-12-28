package com.samsung.android.app.sdk.deepsky.textextraction.action;

import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import mu.AbstractC7313b0;
import mu.AbstractC7329l;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\"\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R#\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001d\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00050\u00108\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/textextraction/action/ActionConstants;", "", "<init>", "()V", "", "", "", "BARCODE_LOOKUP_TABLE", "Ljava/util/Map;", "getBARCODE_LOOKUP_TABLE", "()Ljava/util/Map;", "", "SUPPORTED_BARCODE_FORMATS_IN_CN", "Ljava/util/Set;", "getSUPPORTED_BARCODE_FORMATS_IN_CN", "()Ljava/util/Set;", "", "ACTION_CATEGORY_LIST", "[Ljava/lang/String;", "getACTION_CATEGORY_LIST", "()[Ljava/lang/String;", "deepsky-sdk-textextraction-9.5.40_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class ActionConstants {
    public static final ActionConstants INSTANCE = new ActionConstants();
    private static final Map<String, Integer> BARCODE_LOOKUP_TABLE = AbstractC7313b0.m15640g(new Pair("UNKNOWN", -1), new Pair("ALL_FORMATS", 0), new Pair("CODE_128", 1), new Pair("CODE_39", 2), new Pair("CODE_93", 4), new Pair("CODABAR", 8), new Pair("DATA_MATRIX", 16), new Pair("EAN_13", 32), new Pair("EAN_8", 64), new Pair("ITF", 128), new Pair("QR_CODE", 256), new Pair("UPC_A", 512), new Pair("UPC_E", Integer.valueOf(SpenSettingSelectionInfo.FIND_TYPE_FORMULA)), new Pair("PDF_417", Integer.valueOf(SpenSettingSelectionInfo.FIND_TYPE_TABLE)), new Pair("AZTEC", Integer.valueOf(SpenSettingSelectionInfo.FIND_TYPE_WEB)));
    private static final Set<String> SUPPORTED_BARCODE_FORMATS_IN_CN = AbstractC7329l.m15683Q(new String[]{"DATA_MATRIX", "QR_CODE", "PDF_417", "AZTEC"});
    private static final String[] ACTION_CATEGORY_LIST = {"Coupon", "Location", "Schedule", "Book", "Food", "Boardingpass", "Membership", "Shopping"};

    private ActionConstants() {
    }

    public final String[] getACTION_CATEGORY_LIST() {
        return ACTION_CATEGORY_LIST;
    }

    public final Map<String, Integer> getBARCODE_LOOKUP_TABLE() {
        return BARCODE_LOOKUP_TABLE;
    }

    public final Set<String> getSUPPORTED_BARCODE_FORMATS_IN_CN() {
        return SUPPORTED_BARCODE_FORMATS_IN_CN;
    }
}
