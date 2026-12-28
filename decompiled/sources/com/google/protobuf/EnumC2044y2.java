package com.google.protobuf;

/* JADX INFO: renamed from: com.google.protobuf.y2 */
/* JADX INFO: loaded from: classes.dex */
public enum EnumC2044y2 implements InterfaceC1762a9 {
    IDEMPOTENCY_UNKNOWN(0),
    NO_SIDE_EFFECTS(1),
    IDEMPOTENT(2);

    public static final int IDEMPOTENCY_UNKNOWN_VALUE = 0;
    public static final int IDEMPOTENT_VALUE = 2;
    public static final int NO_SIDE_EFFECTS_VALUE = 1;
    private static final EnumC2044y2[] VALUES;
    private static final InterfaceC2000u6 internalValueMap;
    private final int value;

    static {
        AbstractC1823f9.m4037a(EnumC1811e9.PUBLIC, EnumC2044y2.class.getName());
        internalValueMap = new C2035x5(19);
        VALUES = values();
    }

    EnumC2044y2(int i11) {
        this.value = i11;
    }

    /* JADX INFO: renamed from: b */
    public static EnumC2044y2 m4757b(int i11) {
        if (i11 == 0) {
            return IDEMPOTENCY_UNKNOWN;
        }
        if (i11 == 1) {
            return NO_SIDE_EFFECTS;
        }
        if (i11 != 2) {
            return null;
        }
        return IDEMPOTENT;
    }

    @Override // com.google.protobuf.InterfaceC1988t6
    /* JADX INFO: renamed from: a */
    public final int mo3888a() {
        return this.value;
    }
}
