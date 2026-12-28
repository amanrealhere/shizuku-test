package ws;

import com.samsung.android.ocr.MOCRLang;

/* JADX INFO: renamed from: ws.t */
/* JADX INFO: loaded from: classes2.dex */
public enum EnumC11501t {
    DecryptionFailed_RESERVED(21),
    CloseNotify(0),
    UnexpectedMessage(10),
    BadRecordMac(20),
    RecordOverflow(22),
    DecompressionFailure(30),
    HandshakeFailure(40),
    NoCertificate_RESERVED(41),
    BadCertificate(42),
    UnsupportedCertificate(43),
    CertificateRevoked(44),
    CertificateExpired(45),
    CertificateUnknown(46),
    IllegalParameter(47),
    UnknownCa(48),
    AccessDenied(49),
    DecodeError(50),
    DecryptError(51),
    ExportRestriction_RESERVED(60),
    ProtocolVersion(70),
    InsufficientSecurity(71),
    InternalError(80),
    UserCanceled(90),
    NoRenegotiation(100),
    UnsupportedExtension(MOCRLang.TELUGU);

    public static final C11499s Companion = new C11499s();
    private static final EnumC11501t[] byCode;
    private final int code;

    static {
        EnumC11501t enumC11501t;
        EnumC11501t[] enumC11501tArr = new EnumC11501t[256];
        for (int i11 = 0; i11 < 256; i11++) {
            EnumC11501t[] enumC11501tArrValues = values();
            int length = enumC11501tArrValues.length;
            int i12 = 0;
            while (true) {
                if (i12 >= length) {
                    enumC11501t = null;
                    break;
                }
                enumC11501t = enumC11501tArrValues[i12];
                if (enumC11501t.code == i11) {
                    break;
                } else {
                    i12++;
                }
            }
            enumC11501tArr[i11] = enumC11501t;
        }
        byCode = enumC11501tArr;
    }

    EnumC11501t(int i11) {
        this.code = i11;
    }

    /* JADX INFO: renamed from: b */
    public final int m20726b() {
        return this.code;
    }
}
