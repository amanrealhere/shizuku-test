package com.google.protobuf;

/* JADX INFO: renamed from: com.google.protobuf.f0 */
/* JADX INFO: loaded from: classes.dex */
public enum EnumC1814f0 implements InterfaceC1762a9 {
    EDITION_UNKNOWN(0),
    EDITION_LEGACY(900),
    EDITION_PROTO2(EDITION_PROTO2_VALUE),
    EDITION_PROTO3(999),
    EDITION_2023(1000),
    EDITION_2024(1001),
    EDITION_1_TEST_ONLY(1),
    EDITION_2_TEST_ONLY(2),
    EDITION_99997_TEST_ONLY(EDITION_99997_TEST_ONLY_VALUE),
    EDITION_99998_TEST_ONLY(EDITION_99998_TEST_ONLY_VALUE),
    EDITION_99999_TEST_ONLY(EDITION_99999_TEST_ONLY_VALUE),
    EDITION_MAX(EDITION_MAX_VALUE);

    public static final int EDITION_1_TEST_ONLY_VALUE = 1;
    public static final int EDITION_2023_VALUE = 1000;
    public static final int EDITION_2024_VALUE = 1001;
    public static final int EDITION_2_TEST_ONLY_VALUE = 2;
    public static final int EDITION_99997_TEST_ONLY_VALUE = 99997;
    public static final int EDITION_99998_TEST_ONLY_VALUE = 99998;
    public static final int EDITION_99999_TEST_ONLY_VALUE = 99999;
    public static final int EDITION_LEGACY_VALUE = 900;
    public static final int EDITION_MAX_VALUE = Integer.MAX_VALUE;
    public static final int EDITION_PROTO2_VALUE = 998;
    public static final int EDITION_PROTO3_VALUE = 999;
    public static final int EDITION_UNKNOWN_VALUE = 0;
    private static final EnumC1814f0[] VALUES;
    private static final InterfaceC2000u6 internalValueMap;
    private final int value;

    static {
        AbstractC1823f9.m4037a(EnumC1811e9.PUBLIC, EnumC1814f0.class.getName());
        internalValueMap = new C2035x5(4);
        VALUES = values();
    }

    EnumC1814f0(int i11) {
        this.value = i11;
    }

    /* JADX INFO: renamed from: b */
    public static EnumC1814f0 m4026b(int i11) {
        if (i11 == 0) {
            return EDITION_UNKNOWN;
        }
        if (i11 == 1) {
            return EDITION_1_TEST_ONLY;
        }
        if (i11 == 2) {
            return EDITION_2_TEST_ONLY;
        }
        if (i11 == 900) {
            return EDITION_LEGACY;
        }
        if (i11 == Integer.MAX_VALUE) {
            return EDITION_MAX;
        }
        switch (i11) {
            case EDITION_PROTO2_VALUE:
                return EDITION_PROTO2;
            case 999:
                return EDITION_PROTO3;
            case 1000:
                return EDITION_2023;
            case 1001:
                return EDITION_2024;
            default:
                switch (i11) {
                    case EDITION_99997_TEST_ONLY_VALUE:
                        return EDITION_99997_TEST_ONLY;
                    case EDITION_99998_TEST_ONLY_VALUE:
                        return EDITION_99998_TEST_ONLY;
                    case EDITION_99999_TEST_ONLY_VALUE:
                        return EDITION_99999_TEST_ONLY;
                    default:
                        return null;
                }
        }
    }

    @Override // com.google.protobuf.InterfaceC1988t6
    /* JADX INFO: renamed from: a */
    public final int mo3888a() {
        return this.value;
    }
}
