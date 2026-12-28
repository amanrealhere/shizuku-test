package p595ys;

import com.samsung.android.ocr.MOCRLang;

/* JADX INFO: renamed from: ys.e */
/* JADX INFO: loaded from: classes2.dex */
public enum EnumC12880e {
    sect163k1(1, 163),
    sect163r1(2, 163),
    sect163r2(3, 163),
    sect193r1(4, 193),
    sect193r2(5, 193),
    sect233k1(6, 233),
    sect233r1(7, 233),
    sect239k1(8, 239),
    sect283k1(9, 283),
    sect283r1(10, 283),
    sect409k1(11, 409),
    sect409r1(12, 409),
    sect571k1(13, 571),
    sect571r1(14, 571),
    secp160k1(15, MOCRLang.GURMUKHI),
    secp160r1(16, MOCRLang.GURMUKHI),
    secp160r2(17, MOCRLang.GURMUKHI),
    secp192k1(18, 192),
    secp192r1(19, 192),
    secp224k1(20, 224),
    secp224r1(21, 224),
    secp256k1(22, 256),
    secp256r1(23, 256),
    secp384r1(24, 384),
    secp521r1(25, 521);

    public static final C12879d Companion = new C12879d();
    private final short code;
    private final int fieldSize;

    EnumC12880e(short s5, int i11) {
        this.code = s5;
        this.fieldSize = i11;
    }

    /* JADX INFO: renamed from: a */
    public final short m22371a() {
        return this.code;
    }

    /* JADX INFO: renamed from: b */
    public final int m22372b() {
        return this.fieldSize;
    }
}
