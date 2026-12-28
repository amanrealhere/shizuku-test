package com.google.protobuf;

/* JADX INFO: renamed from: com.google.protobuf.a1 */
/* JADX INFO: loaded from: classes.dex */
public enum EnumC1754a1 implements InterfaceC1762a9 {
    DECLARATION(0),
    UNVERIFIED(1);

    public static final int DECLARATION_VALUE = 0;
    public static final int UNVERIFIED_VALUE = 1;
    private static final EnumC1754a1[] VALUES;
    private static final InterfaceC2000u6 internalValueMap;
    private final int value;

    static {
        AbstractC1823f9.m4037a(EnumC1811e9.PUBLIC, EnumC1754a1.class.getName());
        internalValueMap = new C2035x5(5);
        VALUES = values();
    }

    EnumC1754a1(int i11) {
        this.value = i11;
    }

    @Override // com.google.protobuf.InterfaceC1988t6
    /* JADX INFO: renamed from: a */
    public final int mo3888a() {
        return this.value;
    }
}
