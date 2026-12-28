package com.google.protobuf;

import com.samsung.android.sdk.routines.p070v3.data.parameter.type.ParameterTypeConst;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'INT64' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:422)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:351)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:153)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: renamed from: com.google.protobuf.j4 */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC1866j4 {
    private static final /* synthetic */ EnumC1866j4[] $VALUES;
    public static final EnumC1866j4 BOOL;
    public static final EnumC1866j4 BYTES;
    public static final EnumC1866j4 DOUBLE;
    public static final EnumC1866j4 ENUM;
    public static final EnumC1866j4 FIXED32;
    public static final EnumC1866j4 FIXED64;
    public static final EnumC1866j4 FLOAT;
    public static final EnumC1866j4 GROUP;
    public static final EnumC1866j4 INT32;
    public static final EnumC1866j4 INT64;
    public static final EnumC1866j4 MESSAGE;
    public static final EnumC1866j4 SFIXED32;
    public static final EnumC1866j4 SFIXED64;
    public static final EnumC1866j4 SINT32;
    public static final EnumC1866j4 SINT64;
    public static final EnumC1866j4 STRING;
    public static final EnumC1866j4 UINT32;
    public static final EnumC1866j4 UINT64;
    private static final EnumC1866j4[] types;
    private final EnumC1854i4 javaType;

    static {
        EnumC1866j4 enumC1866j4 = new EnumC1866j4("DOUBLE", 0, EnumC1854i4.DOUBLE);
        DOUBLE = enumC1866j4;
        EnumC1866j4 enumC1866j5 = new EnumC1866j4("FLOAT", 1, EnumC1854i4.FLOAT);
        FLOAT = enumC1866j5;
        EnumC1854i4 enumC1854i4 = EnumC1854i4.LONG;
        EnumC1866j4 enumC1866j6 = new EnumC1866j4("INT64", 2, enumC1854i4);
        INT64 = enumC1866j6;
        EnumC1866j4 enumC1866j7 = new EnumC1866j4("UINT64", 3, enumC1854i4);
        UINT64 = enumC1866j7;
        EnumC1854i4 enumC1854i5 = EnumC1854i4.INT;
        EnumC1866j4 enumC1866j8 = new EnumC1866j4("INT32", 4, enumC1854i5);
        INT32 = enumC1866j8;
        EnumC1866j4 enumC1866j9 = new EnumC1866j4("FIXED64", 5, enumC1854i4);
        FIXED64 = enumC1866j9;
        EnumC1866j4 enumC1866j10 = new EnumC1866j4("FIXED32", 6, enumC1854i5);
        FIXED32 = enumC1866j10;
        EnumC1866j4 enumC1866j11 = new EnumC1866j4("BOOL", 7, EnumC1854i4.BOOLEAN);
        BOOL = enumC1866j11;
        EnumC1866j4 enumC1866j12 = new EnumC1866j4(ParameterTypeConst.TYPE_STRING, 8, EnumC1854i4.STRING);
        STRING = enumC1866j12;
        EnumC1854i4 enumC1854i6 = EnumC1854i4.MESSAGE;
        EnumC1866j4 enumC1866j13 = new EnumC1866j4("GROUP", 9, enumC1854i6);
        GROUP = enumC1866j13;
        EnumC1866j4 enumC1866j14 = new EnumC1866j4("MESSAGE", 10, enumC1854i6);
        MESSAGE = enumC1866j14;
        EnumC1866j4 enumC1866j15 = new EnumC1866j4("BYTES", 11, EnumC1854i4.BYTE_STRING);
        BYTES = enumC1866j15;
        EnumC1866j4 enumC1866j16 = new EnumC1866j4("UINT32", 12, enumC1854i5);
        UINT32 = enumC1866j16;
        EnumC1866j4 enumC1866j17 = new EnumC1866j4(ParameterTypeConst.TYPE_ENUM, 13, EnumC1854i4.ENUM);
        ENUM = enumC1866j17;
        EnumC1866j4 enumC1866j18 = new EnumC1866j4("SFIXED32", 14, enumC1854i5);
        SFIXED32 = enumC1866j18;
        EnumC1866j4 enumC1866j19 = new EnumC1866j4("SFIXED64", 15, enumC1854i4);
        SFIXED64 = enumC1866j19;
        EnumC1866j4 enumC1866j20 = new EnumC1866j4("SINT32", 16, enumC1854i5);
        SINT32 = enumC1866j20;
        EnumC1866j4 enumC1866j21 = new EnumC1866j4("SINT64", 17, enumC1854i4);
        SINT64 = enumC1866j21;
        $VALUES = new EnumC1866j4[]{enumC1866j4, enumC1866j5, enumC1866j6, enumC1866j7, enumC1866j8, enumC1866j9, enumC1866j10, enumC1866j11, enumC1866j12, enumC1866j13, enumC1866j14, enumC1866j15, enumC1866j16, enumC1866j17, enumC1866j18, enumC1866j19, enumC1866j20, enumC1866j21};
        types = values();
    }

    public EnumC1866j4(String str, int i11, EnumC1854i4 enumC1854i4) {
        super(str, i11);
        this.javaType = enumC1854i4;
    }

    /* JADX INFO: renamed from: c */
    public static EnumC1866j4 m4161c(EnumC1995u1 enumC1995u1) {
        return types[enumC1995u1.mo3888a() - 1];
    }

    public static EnumC1866j4 valueOf(String name) {
        return (EnumC1866j4) Enum.valueOf(EnumC1866j4.class, name);
    }

    public static EnumC1866j4[] values() {
        return (EnumC1866j4[]) $VALUES.clone();
    }

    /* JADX INFO: renamed from: b */
    public final EnumC1854i4 m4162b() {
        return this.javaType;
    }
}
