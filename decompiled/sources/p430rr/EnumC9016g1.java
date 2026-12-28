package p430rr;

import com.samsung.android.ocr.AbstractC2834b;
import p004a3.AbstractC0073a;
import p403qr.C8668t1;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'NO_ERROR' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:422)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:351)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:153)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: renamed from: rr.g1 */
/* JADX INFO: loaded from: classes2.dex */
public final class EnumC9016g1 {
    private static final /* synthetic */ EnumC9016g1[] $VALUES;
    public static final EnumC9016g1 CANCEL;
    public static final EnumC9016g1 COMPRESSION_ERROR;
    public static final EnumC9016g1 CONNECT_ERROR;
    public static final EnumC9016g1 ENHANCE_YOUR_CALM;
    public static final EnumC9016g1 FLOW_CONTROL_ERROR;
    public static final EnumC9016g1 FRAME_SIZE_ERROR;
    public static final EnumC9016g1 HTTP_1_1_REQUIRED;
    public static final EnumC9016g1 INADEQUATE_SECURITY;
    public static final EnumC9016g1 INTERNAL_ERROR;
    public static final EnumC9016g1 NO_ERROR;
    public static final EnumC9016g1 PROTOCOL_ERROR;
    public static final EnumC9016g1 REFUSED_STREAM;
    public static final EnumC9016g1 SETTINGS_TIMEOUT;
    public static final EnumC9016g1 STREAM_CLOSED;
    private static final EnumC9016g1[] codeMap;
    private final int code;
    private final C8668t1 status;

    static {
        C8668t1 c8668t1 = C8668t1.f36457m;
        EnumC9016g1 enumC9016g1 = new EnumC9016g1("NO_ERROR", 0, 0, c8668t1);
        NO_ERROR = enumC9016g1;
        C8668t1 c8668t2 = C8668t1.f36456l;
        EnumC9016g1 enumC9016g2 = new EnumC9016g1("PROTOCOL_ERROR", 1, 1, c8668t2);
        PROTOCOL_ERROR = enumC9016g2;
        EnumC9016g1 enumC9016g3 = new EnumC9016g1("INTERNAL_ERROR", 2, 2, c8668t2);
        INTERNAL_ERROR = enumC9016g3;
        EnumC9016g1 enumC9016g4 = new EnumC9016g1("FLOW_CONTROL_ERROR", 3, 3, c8668t2);
        FLOW_CONTROL_ERROR = enumC9016g4;
        EnumC9016g1 enumC9016g5 = new EnumC9016g1("SETTINGS_TIMEOUT", 4, 4, c8668t2);
        SETTINGS_TIMEOUT = enumC9016g5;
        EnumC9016g1 enumC9016g6 = new EnumC9016g1("STREAM_CLOSED", 5, 5, c8668t2);
        STREAM_CLOSED = enumC9016g6;
        EnumC9016g1 enumC9016g7 = new EnumC9016g1("FRAME_SIZE_ERROR", 6, 6, c8668t2);
        FRAME_SIZE_ERROR = enumC9016g7;
        EnumC9016g1 enumC9016g8 = new EnumC9016g1("REFUSED_STREAM", 7, 7, c8668t1);
        REFUSED_STREAM = enumC9016g8;
        EnumC9016g1 enumC9016g9 = new EnumC9016g1("CANCEL", 8, 8, C8668t1.f36450f);
        CANCEL = enumC9016g9;
        EnumC9016g1 enumC9016g10 = new EnumC9016g1("COMPRESSION_ERROR", 9, 9, c8668t2);
        COMPRESSION_ERROR = enumC9016g10;
        EnumC9016g1 enumC9016g11 = new EnumC9016g1("CONNECT_ERROR", 10, 10, c8668t2);
        CONNECT_ERROR = enumC9016g11;
        EnumC9016g1 enumC9016g12 = new EnumC9016g1("ENHANCE_YOUR_CALM", 11, 11, C8668t1.f36454j.m17841h("Bandwidth exhausted"));
        ENHANCE_YOUR_CALM = enumC9016g12;
        EnumC9016g1 enumC9016g13 = new EnumC9016g1("INADEQUATE_SECURITY", 12, 12, C8668t1.f36453i.m17841h("Permission denied as protocol is not secure enough to call"));
        INADEQUATE_SECURITY = enumC9016g13;
        EnumC9016g1 enumC9016g14 = new EnumC9016g1("HTTP_1_1_REQUIRED", 13, 13, C8668t1.f36451g);
        HTTP_1_1_REQUIRED = enumC9016g14;
        $VALUES = new EnumC9016g1[]{enumC9016g1, enumC9016g2, enumC9016g3, enumC9016g4, enumC9016g5, enumC9016g6, enumC9016g7, enumC9016g8, enumC9016g9, enumC9016g10, enumC9016g11, enumC9016g12, enumC9016g13, enumC9016g14};
        EnumC9016g1[] enumC9016g1ArrValues = values();
        EnumC9016g1[] enumC9016g1Arr = new EnumC9016g1[enumC9016g1ArrValues[enumC9016g1ArrValues.length - 1].code + 1];
        for (EnumC9016g1 enumC9016g15 : enumC9016g1ArrValues) {
            enumC9016g1Arr[enumC9016g15.code] = enumC9016g15;
        }
        codeMap = enumC9016g1Arr;
    }

    public EnumC9016g1(String str, int i11, int i12, C8668t1 c8668t1) {
        super(str, i11);
        this.code = i12;
        String str2 = "HTTP/2 error code: " + name();
        this.status = c8668t1.m17841h(c8668t1.f36461b != null ? AbstractC0073a.m167s(AbstractC2834b.m8500q(str2, " ("), c8668t1.f36461b, ")") : str2);
    }

    /* JADX INFO: renamed from: a */
    public static EnumC9016g1 m18312a(long j11) {
        EnumC9016g1[] enumC9016g1Arr = codeMap;
        if (j11 >= enumC9016g1Arr.length || j11 < 0) {
            return null;
        }
        return enumC9016g1Arr[(int) j11];
    }

    /* JADX INFO: renamed from: b */
    public static C8668t1 m18313b(long j11) {
        EnumC9016g1 enumC9016g1M18312a = m18312a(j11);
        if (enumC9016g1M18312a != null) {
            return enumC9016g1M18312a.status;
        }
        return C8668t1.m17835d(INTERNAL_ERROR.status.f36460a.m17832c()).m17841h("Unrecognized HTTP/2 error code: " + j11);
    }

    public static EnumC9016g1 valueOf(String str) {
        return (EnumC9016g1) Enum.valueOf(EnumC9016g1.class, str);
    }

    public static EnumC9016g1[] values() {
        return (EnumC9016g1[]) $VALUES.clone();
    }
}
