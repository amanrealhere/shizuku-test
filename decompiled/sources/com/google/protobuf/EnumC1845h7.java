package com.google.protobuf;

import com.samsung.android.sdk.routines.p070v3.data.parameter.type.ParameterTypeConst;
import java.io.Serializable;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'INT' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:422)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:351)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:153)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: renamed from: com.google.protobuf.h7 */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC1845h7 {
    private static final /* synthetic */ EnumC1845h7[] $VALUES;
    public static final EnumC1845h7 BOOLEAN;
    public static final EnumC1845h7 BYTE_STRING;
    public static final EnumC1845h7 DOUBLE;
    public static final EnumC1845h7 ENUM;
    public static final EnumC1845h7 FLOAT;
    public static final EnumC1845h7 INT;
    public static final EnumC1845h7 LONG;
    public static final EnumC1845h7 MESSAGE;
    public static final EnumC1845h7 STRING;
    public static final EnumC1845h7 VOID;
    private final Class<?> boxedType;
    private final Object defaultDefault;
    private final Class<?> type;

    static {
        EnumC1845h7 enumC1845h7 = new EnumC1845h7("VOID", 0, Void.class, Void.class, null);
        VOID = enumC1845h7;
        Class cls = Integer.TYPE;
        EnumC1845h7 enumC1845h8 = new EnumC1845h7("INT", 1, cls, Integer.class, 0);
        INT = enumC1845h8;
        EnumC1845h7 enumC1845h9 = new EnumC1845h7("LONG", 2, Long.TYPE, Long.class, 0L);
        LONG = enumC1845h9;
        EnumC1845h7 enumC1845h10 = new EnumC1845h7("FLOAT", 3, Float.TYPE, Float.class, Float.valueOf(0.0f));
        FLOAT = enumC1845h10;
        EnumC1845h7 enumC1845h11 = new EnumC1845h7("DOUBLE", 4, Double.TYPE, Double.class, Double.valueOf(0.0d));
        DOUBLE = enumC1845h11;
        EnumC1845h7 enumC1845h12 = new EnumC1845h7(ParameterTypeConst.TYPE_BOOLEAN, 5, Boolean.TYPE, Boolean.class, Boolean.FALSE);
        BOOLEAN = enumC1845h12;
        EnumC1845h7 enumC1845h13 = new EnumC1845h7(ParameterTypeConst.TYPE_STRING, 6, String.class, String.class, "");
        STRING = enumC1845h13;
        EnumC1845h7 enumC1845h14 = new EnumC1845h7("BYTE_STRING", 7, ByteString.class, ByteString.class, ByteString.f7388b);
        BYTE_STRING = enumC1845h14;
        EnumC1845h7 enumC1845h15 = new EnumC1845h7(ParameterTypeConst.TYPE_ENUM, 8, cls, Integer.class, null);
        ENUM = enumC1845h15;
        EnumC1845h7 enumC1845h16 = new EnumC1845h7("MESSAGE", 9, Object.class, Object.class, null);
        MESSAGE = enumC1845h16;
        $VALUES = new EnumC1845h7[]{enumC1845h7, enumC1845h8, enumC1845h9, enumC1845h10, enumC1845h11, enumC1845h12, enumC1845h13, enumC1845h14, enumC1845h15, enumC1845h16};
    }

    public EnumC1845h7(String str, int i11, Class cls, Class cls2, Serializable serializable) {
        super(str, i11);
        this.type = cls;
        this.boxedType = cls2;
        this.defaultDefault = serializable;
    }

    public static EnumC1845h7 valueOf(String name) {
        return (EnumC1845h7) Enum.valueOf(EnumC1845h7.class, name);
    }

    public static EnumC1845h7[] values() {
        return (EnumC1845h7[]) $VALUES.clone();
    }

    /* JADX INFO: renamed from: a */
    public final Class m4075a() {
        return this.boxedType;
    }
}
