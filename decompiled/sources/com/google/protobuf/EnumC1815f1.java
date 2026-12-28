package com.google.protobuf;

/* JADX INFO: renamed from: com.google.protobuf.f1 */
/* JADX INFO: loaded from: classes.dex */
public enum EnumC1815f1 implements InterfaceC1762a9 {
    FIELD_PRESENCE_UNKNOWN(0),
    EXPLICIT(1),
    IMPLICIT(2),
    LEGACY_REQUIRED(3);

    public static final int EXPLICIT_VALUE = 1;
    public static final int FIELD_PRESENCE_UNKNOWN_VALUE = 0;
    public static final int IMPLICIT_VALUE = 2;
    public static final int LEGACY_REQUIRED_VALUE = 3;
    private static final EnumC1815f1[] VALUES;
    private static final InterfaceC2000u6 internalValueMap;
    private final int value;

    static {
        AbstractC1823f9.m4037a(EnumC1811e9.PUBLIC, EnumC1815f1.class.getName());
        internalValueMap = new C2035x5(7);
        VALUES = values();
    }

    EnumC1815f1(int i11) {
        this.value = i11;
    }

    /* JADX INFO: renamed from: b */
    public static EnumC1815f1 m4027b(int i11) {
        if (i11 == 0) {
            return FIELD_PRESENCE_UNKNOWN;
        }
        if (i11 == 1) {
            return EXPLICIT;
        }
        if (i11 == 2) {
            return IMPLICIT;
        }
        if (i11 != 3) {
            return null;
        }
        return LEGACY_REQUIRED;
    }

    @Override // com.google.protobuf.InterfaceC1988t6
    /* JADX INFO: renamed from: a */
    public final int mo3888a() {
        return this.value;
    }
}
