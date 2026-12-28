package com.google.protobuf;

/* JADX INFO: renamed from: com.google.protobuf.g1 */
/* JADX INFO: loaded from: classes.dex */
public enum EnumC1827g1 implements InterfaceC1762a9 {
    JSON_FORMAT_UNKNOWN(0),
    ALLOW(1),
    LEGACY_BEST_EFFORT(2);

    public static final int ALLOW_VALUE = 1;
    public static final int JSON_FORMAT_UNKNOWN_VALUE = 0;
    public static final int LEGACY_BEST_EFFORT_VALUE = 2;
    private static final EnumC1827g1[] VALUES;
    private static final InterfaceC2000u6 internalValueMap;
    private final int value;

    static {
        AbstractC1823f9.m4037a(EnumC1811e9.PUBLIC, EnumC1827g1.class.getName());
        internalValueMap = new C2035x5(8);
        VALUES = values();
    }

    EnumC1827g1(int i11) {
        this.value = i11;
    }

    /* JADX INFO: renamed from: b */
    public static EnumC1827g1 m4040b(int i11) {
        if (i11 == 0) {
            return JSON_FORMAT_UNKNOWN;
        }
        if (i11 == 1) {
            return ALLOW;
        }
        if (i11 != 2) {
            return null;
        }
        return LEGACY_BEST_EFFORT;
    }

    @Override // com.google.protobuf.InterfaceC1988t6
    /* JADX INFO: renamed from: a */
    public final int mo3888a() {
        return this.value;
    }
}
