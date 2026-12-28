package com.google.protobuf;

/* JADX INFO: renamed from: com.google.protobuf.i1 */
/* JADX INFO: loaded from: classes.dex */
public enum EnumC1851i1 implements InterfaceC1762a9 {
    REPEATED_FIELD_ENCODING_UNKNOWN(0),
    PACKED(1),
    EXPANDED(2);

    public static final int EXPANDED_VALUE = 2;
    public static final int PACKED_VALUE = 1;
    public static final int REPEATED_FIELD_ENCODING_UNKNOWN_VALUE = 0;
    private static final EnumC1851i1[] VALUES;
    private static final InterfaceC2000u6 internalValueMap;
    private final int value;

    static {
        AbstractC1823f9.m4037a(EnumC1811e9.PUBLIC, EnumC1851i1.class.getName());
        internalValueMap = new C2035x5(10);
        VALUES = values();
    }

    EnumC1851i1(int i11) {
        this.value = i11;
    }

    /* JADX INFO: renamed from: b */
    public static EnumC1851i1 m4111b(int i11) {
        if (i11 == 0) {
            return REPEATED_FIELD_ENCODING_UNKNOWN;
        }
        if (i11 == 1) {
            return PACKED;
        }
        if (i11 != 2) {
            return null;
        }
        return EXPANDED;
    }

    @Override // com.google.protobuf.InterfaceC1988t6
    /* JADX INFO: renamed from: a */
    public final int mo3888a() {
        return this.value;
    }
}
