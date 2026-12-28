package p148fe;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: fe.c */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC4736c {
    private static final /* synthetic */ EnumC4736c[] $VALUES;
    public static final EnumC4736c APP_LINK_QR;
    public static final EnumC4736c MATTER_QR;
    public static final EnumC4736c ON_BOARDING_STANDARD_QR;
    public static final EnumC4736c SAMJIN_HUB_V3;
    public static final EnumC4736c SAMJIN_SENSOR;
    public static final EnumC4736c SMART_TAG_QR;
    public static final EnumC4736c ST_Camera;
    public static final EnumC4736c ZIGBEE_V3;
    public static final EnumC4736c ZWAVE_V2_SPEC_NEW;
    public static final EnumC4736c ZWAVE_V2_SPEC_OLD;

    static {
        EnumC4736c enumC4736c = new EnumC4736c("ON_BOARDING_STANDARD_QR", 0);
        ON_BOARDING_STANDARD_QR = enumC4736c;
        EnumC4736c enumC4736c2 = new EnumC4736c("SAMJIN_SENSOR", 1);
        SAMJIN_SENSOR = enumC4736c2;
        EnumC4736c enumC4736c3 = new EnumC4736c("SAMJIN_HUB_V3", 2);
        SAMJIN_HUB_V3 = enumC4736c3;
        EnumC4736c enumC4736c4 = new EnumC4736c("ZIGBEE_V3", 3);
        ZIGBEE_V3 = enumC4736c4;
        EnumC4736c enumC4736c5 = new EnumC4736c("ZWAVE_V2_SPEC_OLD", 4);
        ZWAVE_V2_SPEC_OLD = enumC4736c5;
        EnumC4736c enumC4736c6 = new EnumC4736c("ZWAVE_V2_SPEC_NEW", 5);
        ZWAVE_V2_SPEC_NEW = enumC4736c6;
        EnumC4736c enumC4736c7 = new EnumC4736c("ST_Camera", 6);
        ST_Camera = enumC4736c7;
        EnumC4736c enumC4736c8 = new EnumC4736c("SMART_TAG_QR", 7);
        SMART_TAG_QR = enumC4736c8;
        EnumC4736c enumC4736c9 = new EnumC4736c("APP_LINK_QR", 8);
        APP_LINK_QR = enumC4736c9;
        EnumC4736c enumC4736c10 = new EnumC4736c("MATTER_QR", 9);
        MATTER_QR = enumC4736c10;
        $VALUES = new EnumC4736c[]{enumC4736c, enumC4736c2, enumC4736c3, enumC4736c4, enumC4736c5, enumC4736c6, enumC4736c7, enumC4736c8, enumC4736c9, enumC4736c10};
    }

    public static EnumC4736c valueOf(String str) {
        return (EnumC4736c) Enum.valueOf(EnumC4736c.class, str);
    }

    public static EnumC4736c[] values() {
        return (EnumC4736c[]) $VALUES.clone();
    }
}
