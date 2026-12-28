package com.google.protobuf;

/* JADX INFO: renamed from: com.google.protobuf.e7 */
/* JADX INFO: loaded from: classes.dex */
public enum EnumC1809e7 implements InterfaceC1762a9 {
    UTF8_VALIDATION_UNKNOWN(0),
    DEFAULT(1),
    VERIFY(2);

    public static final int DEFAULT_VALUE = 1;
    public static final int UTF8_VALIDATION_UNKNOWN_VALUE = 0;
    private static final EnumC1809e7[] VALUES;
    public static final int VERIFY_VALUE = 2;
    private static final InterfaceC2000u6 internalValueMap;
    private final int value;

    static {
        AbstractC1823f9.m4037a(EnumC1811e9.PUBLIC, EnumC1809e7.class.getName());
        internalValueMap = new C2035x5(22);
        VALUES = values();
    }

    EnumC1809e7(int i11) {
        this.value = i11;
    }

    /* JADX INFO: renamed from: b */
    public static EnumC1809e7 m4020b(int i11) {
        if (i11 == 0) {
            return UTF8_VALIDATION_UNKNOWN;
        }
        if (i11 == 1) {
            return DEFAULT;
        }
        if (i11 != 2) {
            return null;
        }
        return VERIFY;
    }

    @Override // com.google.protobuf.InterfaceC1988t6
    /* JADX INFO: renamed from: a */
    public final int mo3888a() {
        return this.value;
    }
}
