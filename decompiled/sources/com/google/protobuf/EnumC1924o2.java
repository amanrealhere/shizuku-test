package com.google.protobuf;

/* JADX INFO: renamed from: com.google.protobuf.o2 */
/* JADX INFO: loaded from: classes.dex */
public enum EnumC1924o2 implements InterfaceC1762a9 {
    SPEED(1),
    CODE_SIZE(2),
    LITE_RUNTIME(3);

    public static final int CODE_SIZE_VALUE = 2;
    public static final int LITE_RUNTIME_VALUE = 3;
    public static final int SPEED_VALUE = 1;
    private static final EnumC1924o2[] VALUES;
    private static final InterfaceC2000u6 internalValueMap;
    private final int value;

    static {
        AbstractC1823f9.m4037a(EnumC1811e9.PUBLIC, EnumC1924o2.class.getName());
        internalValueMap = new C2035x5(18);
        VALUES = values();
    }

    EnumC1924o2(int i11) {
        this.value = i11;
    }

    /* JADX INFO: renamed from: b */
    public static EnumC1924o2 m4398b(int i11) {
        if (i11 == 1) {
            return SPEED;
        }
        if (i11 == 2) {
            return CODE_SIZE;
        }
        if (i11 != 3) {
            return null;
        }
        return LITE_RUNTIME;
    }

    @Override // com.google.protobuf.InterfaceC1988t6
    /* JADX INFO: renamed from: a */
    public final int mo3888a() {
        return this.value;
    }
}
