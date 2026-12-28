package com.google.protobuf;

/* JADX INFO: renamed from: com.google.protobuf.h1 */
/* JADX INFO: loaded from: classes.dex */
public enum EnumC1839h1 implements InterfaceC1762a9 {
    MESSAGE_ENCODING_UNKNOWN(0),
    LENGTH_PREFIXED(1),
    DELIMITED(2);

    public static final int DELIMITED_VALUE = 2;
    public static final int LENGTH_PREFIXED_VALUE = 1;
    public static final int MESSAGE_ENCODING_UNKNOWN_VALUE = 0;
    private static final EnumC1839h1[] VALUES;
    private static final InterfaceC2000u6 internalValueMap;
    private final int value;

    static {
        AbstractC1823f9.m4037a(EnumC1811e9.PUBLIC, EnumC1839h1.class.getName());
        internalValueMap = new C2035x5(9);
        VALUES = values();
    }

    EnumC1839h1(int i11) {
        this.value = i11;
    }

    /* JADX INFO: renamed from: b */
    public static EnumC1839h1 m4070b(int i11) {
        if (i11 == 0) {
            return MESSAGE_ENCODING_UNKNOWN;
        }
        if (i11 == 1) {
            return LENGTH_PREFIXED;
        }
        if (i11 != 2) {
            return null;
        }
        return DELIMITED;
    }

    @Override // com.google.protobuf.InterfaceC1988t6
    /* JADX INFO: renamed from: a */
    public final int mo3888a() {
        return this.value;
    }
}
