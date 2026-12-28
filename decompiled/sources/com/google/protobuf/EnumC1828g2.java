package com.google.protobuf;

/* JADX INFO: renamed from: com.google.protobuf.g2 */
/* JADX INFO: loaded from: classes.dex */
public enum EnumC1828g2 implements InterfaceC1762a9 {
    RETENTION_UNKNOWN(0),
    RETENTION_RUNTIME(1),
    RETENTION_SOURCE(2);

    public static final int RETENTION_RUNTIME_VALUE = 1;
    public static final int RETENTION_SOURCE_VALUE = 2;
    public static final int RETENTION_UNKNOWN_VALUE = 0;
    private static final EnumC1828g2[] VALUES;
    private static final InterfaceC2000u6 internalValueMap;
    private final int value;

    static {
        AbstractC1823f9.m4037a(EnumC1811e9.PUBLIC, EnumC1828g2.class.getName());
        internalValueMap = new C2035x5(16);
        VALUES = values();
    }

    EnumC1828g2(int i11) {
        this.value = i11;
    }

    /* JADX INFO: renamed from: b */
    public static EnumC1828g2 m4041b(int i11) {
        if (i11 == 0) {
            return RETENTION_UNKNOWN;
        }
        if (i11 == 1) {
            return RETENTION_RUNTIME;
        }
        if (i11 != 2) {
            return null;
        }
        return RETENTION_SOURCE;
    }

    @Override // com.google.protobuf.InterfaceC1988t6
    /* JADX INFO: renamed from: a */
    public final int mo3888a() {
        return this.value;
    }
}
