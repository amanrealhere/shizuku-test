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
/* JADX INFO: renamed from: com.google.protobuf.ua */
/* JADX INFO: loaded from: classes.dex */
public class EnumC2004ua {
    private static final /* synthetic */ EnumC2004ua[] $VALUES;
    public static final EnumC2004ua BOOL;
    public static final EnumC2004ua BYTES;
    public static final EnumC2004ua DOUBLE;
    public static final EnumC2004ua ENUM;
    public static final EnumC2004ua FIXED32;
    public static final EnumC2004ua FIXED64;
    public static final EnumC2004ua FLOAT;
    public static final EnumC2004ua GROUP;
    public static final EnumC2004ua INT32;
    public static final EnumC2004ua INT64;
    public static final EnumC2004ua MESSAGE;
    public static final EnumC2004ua SFIXED32;
    public static final EnumC2004ua SFIXED64;
    public static final EnumC2004ua SINT32;
    public static final EnumC2004ua SINT64;
    public static final EnumC2004ua STRING;
    public static final EnumC2004ua UINT32;
    public static final EnumC2004ua UINT64;
    private final EnumC2016va javaType;
    private final int wireType;

    static {
        EnumC2004ua enumC2004ua = new EnumC2004ua("DOUBLE", 0, EnumC2016va.DOUBLE, 1);
        DOUBLE = enumC2004ua;
        EnumC2004ua enumC2004ua2 = new EnumC2004ua("FLOAT", 1, EnumC2016va.FLOAT, 5);
        FLOAT = enumC2004ua2;
        EnumC2016va enumC2016va = EnumC2016va.LONG;
        EnumC2004ua enumC2004ua3 = new EnumC2004ua("INT64", 2, enumC2016va, 0);
        INT64 = enumC2004ua3;
        EnumC2004ua enumC2004ua4 = new EnumC2004ua("UINT64", 3, enumC2016va, 0);
        UINT64 = enumC2004ua4;
        EnumC2016va enumC2016va2 = EnumC2016va.INT;
        EnumC2004ua enumC2004ua5 = new EnumC2004ua("INT32", 4, enumC2016va2, 0);
        INT32 = enumC2004ua5;
        EnumC2004ua enumC2004ua6 = new EnumC2004ua("FIXED64", 5, enumC2016va, 1);
        FIXED64 = enumC2004ua6;
        EnumC2004ua enumC2004ua7 = new EnumC2004ua("FIXED32", 6, enumC2016va2, 5);
        FIXED32 = enumC2004ua7;
        EnumC2004ua enumC2004ua8 = new EnumC2004ua("BOOL", 7, EnumC2016va.BOOLEAN, 0);
        BOOL = enumC2004ua8;
        C1956qa c1956qa = new C1956qa(ParameterTypeConst.TYPE_STRING, 8, EnumC2016va.STRING, 2);
        STRING = c1956qa;
        EnumC2016va enumC2016va3 = EnumC2016va.MESSAGE;
        C1968ra c1968ra = new C1968ra("GROUP", 9, enumC2016va3, 3);
        GROUP = c1968ra;
        C1980sa c1980sa = new C1980sa("MESSAGE", 10, enumC2016va3, 2);
        MESSAGE = c1980sa;
        C1992ta c1992ta = new C1992ta("BYTES", 11, EnumC2016va.BYTE_STRING, 2);
        BYTES = c1992ta;
        EnumC2004ua enumC2004ua9 = new EnumC2004ua("UINT32", 12, enumC2016va2, 0);
        UINT32 = enumC2004ua9;
        EnumC2004ua enumC2004ua10 = new EnumC2004ua(ParameterTypeConst.TYPE_ENUM, 13, EnumC2016va.ENUM, 0);
        ENUM = enumC2004ua10;
        EnumC2004ua enumC2004ua11 = new EnumC2004ua("SFIXED32", 14, enumC2016va2, 5);
        SFIXED32 = enumC2004ua11;
        EnumC2004ua enumC2004ua12 = new EnumC2004ua("SFIXED64", 15, enumC2016va, 1);
        SFIXED64 = enumC2004ua12;
        EnumC2004ua enumC2004ua13 = new EnumC2004ua("SINT32", 16, enumC2016va2, 0);
        SINT32 = enumC2004ua13;
        EnumC2004ua enumC2004ua14 = new EnumC2004ua("SINT64", 17, enumC2016va, 0);
        SINT64 = enumC2004ua14;
        $VALUES = new EnumC2004ua[]{enumC2004ua, enumC2004ua2, enumC2004ua3, enumC2004ua4, enumC2004ua5, enumC2004ua6, enumC2004ua7, enumC2004ua8, c1956qa, c1968ra, c1980sa, c1992ta, enumC2004ua9, enumC2004ua10, enumC2004ua11, enumC2004ua12, enumC2004ua13, enumC2004ua14};
    }

    public EnumC2004ua(String str, int i11, EnumC2016va enumC2016va, int i12) {
        super(str, i11);
        this.javaType = enumC2016va;
        this.wireType = i12;
    }

    public static EnumC2004ua valueOf(String name) {
        return (EnumC2004ua) Enum.valueOf(EnumC2004ua.class, name);
    }

    public static EnumC2004ua[] values() {
        return (EnumC2004ua[]) $VALUES.clone();
    }

    /* JADX INFO: renamed from: a */
    public final EnumC2016va m4678a() {
        return this.javaType;
    }

    /* JADX INFO: renamed from: b */
    public final int m4679b() {
        return this.wireType;
    }

    /* JADX INFO: renamed from: c */
    public boolean mo4569c() {
        return !(this instanceof C1956qa);
    }
}
