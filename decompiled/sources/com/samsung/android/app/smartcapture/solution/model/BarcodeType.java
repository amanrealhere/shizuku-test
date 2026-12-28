package com.samsung.android.app.smartcapture.solution.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import p545x9.AbstractC11664aa;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 com.samsung.android.app.smartcapture.solution.model.BarcodeType[], still in use, count: 1, list:
  (r0v1 com.samsung.android.app.smartcapture.solution.model.BarcodeType[]) from 0x00aa: INVOKE (r0v1 com.samsung.android.app.smartcapture.solution.model.BarcodeType[]) STATIC call: x9.aa.a(java.lang.Enum[]):tu.a A[MD:(java.lang.Enum[]):tu.a (m), WRAPPED]
	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:257)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:187)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0013\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014¨\u0006\u0015"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/model/BarcodeType;", "", "", "type", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "QR_CODE", "CODE_128", "CODE_39", "CODE_93", "EAN_13", "EAN_8", "UPC_E", "UPC_A", "DATA_MATRIX", "PDF_417", "ITF", "AZTEC", "CODABAR", "UNKNOWN", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class BarcodeType {
    QR_CODE("QR"),
    CODE_128("CODE128"),
    CODE_39("CODE39"),
    CODE_93("CODE93"),
    EAN_13("EAN13"),
    EAN_8("EAN8"),
    UPC_E("UPCE"),
    UPC_A("UPCA"),
    DATA_MATRIX("DM"),
    PDF_417("PDF_417"),
    ITF("ITF"),
    AZTEC("AZTEC"),
    CODABAR("CODABAR"),
    UNKNOWN("UNKNOWN");

    private static final /* synthetic */ EnumEntries $ENTRIES;
    private final String type;

    static {
        $ENTRIES = AbstractC11664aa.m20951a(barcodeTypeArr);
    }

    public BarcodeType(String str) {
        super(str, i);
        this.type = str;
    }

    /* JADX INFO: renamed from: a */
    public static EnumEntries m7869a() {
        return $ENTRIES;
    }

    public static BarcodeType valueOf(String str) {
        return (BarcodeType) Enum.valueOf(BarcodeType.class, str);
    }

    public static BarcodeType[] values() {
        return (BarcodeType[]) $VALUES.clone();
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getType() {
        return this.type;
    }
}
