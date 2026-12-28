package com.google.protobuf;

/* JADX INFO: renamed from: com.google.protobuf.j1 */
/* JADX INFO: loaded from: classes.dex */
public enum EnumC1863j1 implements InterfaceC1762a9 {
    UTF8_VALIDATION_UNKNOWN(0),
    VERIFY(2),
    NONE(3);

    public static final int NONE_VALUE = 3;
    public static final int UTF8_VALIDATION_UNKNOWN_VALUE = 0;
    private static final EnumC1863j1[] VALUES;
    public static final int VERIFY_VALUE = 2;
    private static final InterfaceC2000u6 internalValueMap;
    private final int value;

    static {
        AbstractC1823f9.m4037a(EnumC1811e9.PUBLIC, EnumC1863j1.class.getName());
        internalValueMap = new C2035x5(11);
        VALUES = values();
    }

    EnumC1863j1(int i11) {
        this.value = i11;
    }

    /* JADX INFO: renamed from: b */
    public static EnumC1863j1 m4159b(int i11) {
        if (i11 == 0) {
            return UTF8_VALIDATION_UNKNOWN;
        }
        if (i11 == 2) {
            return VERIFY;
        }
        if (i11 != 3) {
            return null;
        }
        return NONE;
    }

    @Override // com.google.protobuf.InterfaceC1988t6
    /* JADX INFO: renamed from: a */
    public final int mo3888a() {
        return this.value;
    }
}
