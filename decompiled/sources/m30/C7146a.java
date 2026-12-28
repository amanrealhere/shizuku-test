package m30;

import com.samsung.android.ocr.MOCRLang;
import com.samsung.android.sesl.token.SeslTokenTypography;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: m30.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C7146a {

    /* JADX INFO: renamed from: f */
    public static final C7146a f30410f = new C7146a(1, 127, 3, 156, 54, "qruov1q127L3v156m54-shake");

    /* JADX INFO: renamed from: g */
    public static final C7146a f30411g = new C7146a(1, 31, 3, 165, 60, "qruov1q31L3v165m60-shake");

    /* JADX INFO: renamed from: h */
    public static final C7146a f30412h = new C7146a(1, 31, 10, SeslTokenTypography.FontWeight.basic_token_sys_font_weight_600_semibold, 70, "qruov1q31L10v600m70-shake");

    /* JADX INFO: renamed from: i */
    public static final C7146a f30413i = new C7146a(1, 7, 10, 740, 100, "qruov1q7L10v740m100-shake");

    /* JADX INFO: renamed from: j */
    public static final C7146a f30414j = new C7146a(3, 127, 3, 228, 78, "qruov3q127L3v228m78-shake");

    /* JADX INFO: renamed from: k */
    public static final C7146a f30415k = new C7146a(3, 31, 3, 246, 87, "qruov3q31L3v246m87-shake");

    /* JADX INFO: renamed from: l */
    public static final C7146a f30416l = new C7146a(3, 31, 10, 890, 100, "qruov3q31L10v890m100-shake");

    /* JADX INFO: renamed from: m */
    public static final C7146a f30417m = new C7146a(3, 7, 10, 1100, MOCRLang.BENGALI, "qruov3q7L10v1100m140-shake");

    /* JADX INFO: renamed from: n */
    public static final C7146a f30418n = new C7146a(5, 127, 3, 306, 105, "qruov5q127L3v306m105-shake");

    /* JADX INFO: renamed from: o */
    public static final C7146a f30419o = new C7146a(5, 31, 3, 324, 114, "qruov5q31L3v324m114-shake");

    /* JADX INFO: renamed from: p */
    public static final C7146a f30420p = new C7146a(5, 31, 10, 1120, MOCRLang.KANNADA, "qruov5q31L10v1120m120-shake");

    /* JADX INFO: renamed from: q */
    public static final C7146a f30421q = new C7146a(5, 7, 10, 1490, MOCRLang.GREEK, "qruov5q7L10v1490m190-shake");

    /* JADX INFO: renamed from: a */
    public final String f30422a;

    /* JADX INFO: renamed from: b */
    public final int f30423b;

    /* JADX INFO: renamed from: c */
    public final int f30424c;

    /* JADX INFO: renamed from: d */
    public final int f30425d;

    /* JADX INFO: renamed from: e */
    public final int f30426e;

    static {
        new C7146a(1, 127, 3, 156, 54, "qruov1q127L3v156m54-aes");
        new C7146a(1, 31, 3, 165, 60, "qruov1q31L3v165m60-aes");
        new C7146a(1, 31, 10, SeslTokenTypography.FontWeight.basic_token_sys_font_weight_600_semibold, 70, "qruov1q31L10v600m70-aes");
        new C7146a(1, 7, 10, 740, 100, "qruov1q7L10v740m100-aes");
        new C7146a(3, 127, 3, 228, 78, "qruov3q127L3v228m78-aes");
        new C7146a(3, 31, 3, 246, 87, "qruov3q31L3v246m87-aes");
        new C7146a(3, 31, 10, 890, 100, "qruov3q31L10v890m100-aes");
        new C7146a(3, 7, 10, 1100, MOCRLang.BENGALI, "qruov3q7L10v1100m140-aes");
        new C7146a(5, 127, 3, 306, 105, "qruov5q127L3v306m105-aes");
        new C7146a(5, 31, 3, 324, 114, "qruov5q31L3v324m114-aes");
        new C7146a(5, 31, 10, 1120, MOCRLang.KANNADA, "qruov5q31L10v1120m120-aes");
        new C7146a(5, 7, 10, 1490, MOCRLang.GREEK, "qruov5q7L10v1490m190-aes");
    }

    public C7146a(int i11, int i12, int i13, int i14, int i15, String str) {
        int i16;
        this.f30422a = str;
        if (i12 == 7) {
            this.f30423b = 3;
        } else if (i12 == 31) {
            this.f30423b = 5;
        } else {
            if (i12 != 127) {
                throw new IllegalArgumentException(AbstractC8471a.m17545f(i12, "unsupported q="));
            }
            this.f30423b = 7;
        }
        if (i11 == 1) {
            i16 = 16;
        } else if (i11 == 3) {
            i16 = 24;
        } else {
            if (i11 != 5) {
                throw new IllegalArgumentException(AbstractC8471a.m17545f(i11, "unsupported security cat="));
            }
            i16 = 32;
        }
        this.f30424c = i16;
        int i17 = this.f30424c;
        int i18 = i14 / i13;
        int i19 = i15 / i13;
        int i21 = (i14 + i15) / i13;
        this.f30425d = ((((((((i19 + 1) * i19) / 2) * i15) * i13) * this.f30423b) + 7) >>> 3) + i17;
        this.f30426e = i17 * 2;
    }
}
