package ee;

import com.samsung.android.scs.p069ai.sdkcommon.text.TextConst;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: ee.s */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC4252s {
    private static final /* synthetic */ EnumC4252s[] $VALUES;
    public static final EnumC4252s ADDRESSBOOK;
    public static final EnumC4252s CALENDAR;
    public static final EnumC4252s EMAIL_ADDRESS;
    public static final EnumC4252s GEO;
    public static final EnumC4252s IOT;
    public static final EnumC4252s ISBN;
    public static final EnumC4252s PASSKEY;
    public static final EnumC4252s PAYMENT;
    public static final EnumC4252s PRODUCT;
    public static final EnumC4252s SMS;
    public static final EnumC4252s TEL;
    public static final EnumC4252s TEXT;
    public static final EnumC4252s URI;
    public static final EnumC4252s VIN;
    public static final EnumC4252s WIFI;

    static {
        EnumC4252s enumC4252s = new EnumC4252s("ADDRESSBOOK", 0);
        ADDRESSBOOK = enumC4252s;
        EnumC4252s enumC4252s2 = new EnumC4252s(TextConst.ENTITY_TYPE_EMAIL_ADDRESS, 1);
        EMAIL_ADDRESS = enumC4252s2;
        EnumC4252s enumC4252s3 = new EnumC4252s("PRODUCT", 2);
        PRODUCT = enumC4252s3;
        EnumC4252s enumC4252s4 = new EnumC4252s("URI", 3);
        URI = enumC4252s4;
        EnumC4252s enumC4252s5 = new EnumC4252s("TEXT", 4);
        TEXT = enumC4252s5;
        EnumC4252s enumC4252s6 = new EnumC4252s("GEO", 5);
        GEO = enumC4252s6;
        EnumC4252s enumC4252s7 = new EnumC4252s("TEL", 6);
        TEL = enumC4252s7;
        EnumC4252s enumC4252s8 = new EnumC4252s("SMS", 7);
        SMS = enumC4252s8;
        EnumC4252s enumC4252s9 = new EnumC4252s("CALENDAR", 8);
        CALENDAR = enumC4252s9;
        EnumC4252s enumC4252s10 = new EnumC4252s("WIFI", 9);
        WIFI = enumC4252s10;
        EnumC4252s enumC4252s11 = new EnumC4252s("ISBN", 10);
        ISBN = enumC4252s11;
        EnumC4252s enumC4252s12 = new EnumC4252s("VIN", 11);
        VIN = enumC4252s12;
        EnumC4252s enumC4252s13 = new EnumC4252s("IOT", 12);
        IOT = enumC4252s13;
        EnumC4252s enumC4252s14 = new EnumC4252s("PAYMENT", 13);
        PAYMENT = enumC4252s14;
        EnumC4252s enumC4252s15 = new EnumC4252s("PASSKEY", 14);
        PASSKEY = enumC4252s15;
        $VALUES = new EnumC4252s[]{enumC4252s, enumC4252s2, enumC4252s3, enumC4252s4, enumC4252s5, enumC4252s6, enumC4252s7, enumC4252s8, enumC4252s9, enumC4252s10, enumC4252s11, enumC4252s12, enumC4252s13, enumC4252s14, enumC4252s15};
    }

    public static EnumC4252s valueOf(String str) {
        return (EnumC4252s) Enum.valueOf(EnumC4252s.class, str);
    }

    public static EnumC4252s[] values() {
        return (EnumC4252s[]) $VALUES.clone();
    }
}
