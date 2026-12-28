package com.google.protobuf;

import com.samsung.android.sdk.routines.p070v3.data.parameter.type.ParameterTypeConst;
import java.lang.reflect.Type;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'DOUBLE' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:422)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:351)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:153)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: renamed from: com.google.protobuf.q5 */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC1951q5 {
    private static final /* synthetic */ EnumC1951q5[] $VALUES;
    public static final EnumC1951q5 BOOL;
    public static final EnumC1951q5 BOOL_LIST;
    public static final EnumC1951q5 BOOL_LIST_PACKED;
    public static final EnumC1951q5 BYTES;
    public static final EnumC1951q5 BYTES_LIST;
    public static final EnumC1951q5 DOUBLE;
    public static final EnumC1951q5 DOUBLE_LIST;
    public static final EnumC1951q5 DOUBLE_LIST_PACKED;
    private static final Type[] EMPTY_TYPES;
    public static final EnumC1951q5 ENUM;
    public static final EnumC1951q5 ENUM_LIST;
    public static final EnumC1951q5 ENUM_LIST_PACKED;
    public static final EnumC1951q5 FIXED32;
    public static final EnumC1951q5 FIXED32_LIST;
    public static final EnumC1951q5 FIXED32_LIST_PACKED;
    public static final EnumC1951q5 FIXED64;
    public static final EnumC1951q5 FIXED64_LIST;
    public static final EnumC1951q5 FIXED64_LIST_PACKED;
    public static final EnumC1951q5 FLOAT;
    public static final EnumC1951q5 FLOAT_LIST;
    public static final EnumC1951q5 FLOAT_LIST_PACKED;
    public static final EnumC1951q5 GROUP;
    public static final EnumC1951q5 GROUP_LIST;
    public static final EnumC1951q5 INT32;
    public static final EnumC1951q5 INT32_LIST;
    public static final EnumC1951q5 INT32_LIST_PACKED;
    public static final EnumC1951q5 INT64;
    public static final EnumC1951q5 INT64_LIST;
    public static final EnumC1951q5 INT64_LIST_PACKED;
    public static final EnumC1951q5 MAP;
    public static final EnumC1951q5 MESSAGE;
    public static final EnumC1951q5 MESSAGE_LIST;
    public static final EnumC1951q5 SFIXED32;
    public static final EnumC1951q5 SFIXED32_LIST;
    public static final EnumC1951q5 SFIXED32_LIST_PACKED;
    public static final EnumC1951q5 SFIXED64;
    public static final EnumC1951q5 SFIXED64_LIST;
    public static final EnumC1951q5 SFIXED64_LIST_PACKED;
    public static final EnumC1951q5 SINT32;
    public static final EnumC1951q5 SINT32_LIST;
    public static final EnumC1951q5 SINT32_LIST_PACKED;
    public static final EnumC1951q5 SINT64;
    public static final EnumC1951q5 SINT64_LIST;
    public static final EnumC1951q5 SINT64_LIST_PACKED;
    public static final EnumC1951q5 STRING;
    public static final EnumC1951q5 STRING_LIST;
    public static final EnumC1951q5 UINT32;
    public static final EnumC1951q5 UINT32_LIST;
    public static final EnumC1951q5 UINT32_LIST_PACKED;
    public static final EnumC1951q5 UINT64;
    public static final EnumC1951q5 UINT64_LIST;
    public static final EnumC1951q5 UINT64_LIST_PACKED;
    private static final EnumC1951q5[] VALUES;
    private final EnumC1939p5 collection;
    private final Class<?> elementType;

    /* JADX INFO: renamed from: id */
    private final int f7998id;
    private final EnumC1845h7 javaType;
    private final boolean primitiveScalar;

    static {
        EnumC1939p5 enumC1939p5 = EnumC1939p5.SCALAR;
        EnumC1845h7 enumC1845h7 = EnumC1845h7.DOUBLE;
        EnumC1951q5 enumC1951q5 = new EnumC1951q5("DOUBLE", 0, 0, enumC1939p5, enumC1845h7);
        DOUBLE = enumC1951q5;
        EnumC1845h7 enumC1845h8 = EnumC1845h7.FLOAT;
        EnumC1951q5 enumC1951q6 = new EnumC1951q5("FLOAT", 1, 1, enumC1939p5, enumC1845h8);
        FLOAT = enumC1951q6;
        EnumC1845h7 enumC1845h9 = EnumC1845h7.LONG;
        EnumC1951q5 enumC1951q7 = new EnumC1951q5("INT64", 2, 2, enumC1939p5, enumC1845h9);
        INT64 = enumC1951q7;
        EnumC1951q5 enumC1951q8 = new EnumC1951q5("UINT64", 3, 3, enumC1939p5, enumC1845h9);
        UINT64 = enumC1951q8;
        EnumC1845h7 enumC1845h10 = EnumC1845h7.INT;
        EnumC1951q5 enumC1951q9 = new EnumC1951q5("INT32", 4, 4, enumC1939p5, enumC1845h10);
        INT32 = enumC1951q9;
        EnumC1951q5 enumC1951q10 = new EnumC1951q5("FIXED64", 5, 5, enumC1939p5, enumC1845h9);
        FIXED64 = enumC1951q10;
        EnumC1951q5 enumC1951q11 = new EnumC1951q5("FIXED32", 6, 6, enumC1939p5, enumC1845h10);
        FIXED32 = enumC1951q11;
        EnumC1845h7 enumC1845h11 = EnumC1845h7.BOOLEAN;
        EnumC1951q5 enumC1951q12 = new EnumC1951q5("BOOL", 7, 7, enumC1939p5, enumC1845h11);
        BOOL = enumC1951q12;
        EnumC1845h7 enumC1845h12 = EnumC1845h7.STRING;
        EnumC1951q5 enumC1951q13 = new EnumC1951q5(ParameterTypeConst.TYPE_STRING, 8, 8, enumC1939p5, enumC1845h12);
        STRING = enumC1951q13;
        EnumC1845h7 enumC1845h13 = EnumC1845h7.MESSAGE;
        EnumC1951q5 enumC1951q14 = new EnumC1951q5("MESSAGE", 9, 9, enumC1939p5, enumC1845h13);
        MESSAGE = enumC1951q14;
        EnumC1845h7 enumC1845h14 = EnumC1845h7.BYTE_STRING;
        EnumC1951q5 enumC1951q15 = new EnumC1951q5("BYTES", 10, 10, enumC1939p5, enumC1845h14);
        BYTES = enumC1951q15;
        EnumC1951q5 enumC1951q16 = new EnumC1951q5("UINT32", 11, 11, enumC1939p5, enumC1845h10);
        UINT32 = enumC1951q16;
        EnumC1845h7 enumC1845h15 = EnumC1845h7.ENUM;
        EnumC1951q5 enumC1951q17 = new EnumC1951q5(ParameterTypeConst.TYPE_ENUM, 12, 12, enumC1939p5, enumC1845h15);
        ENUM = enumC1951q17;
        EnumC1951q5 enumC1951q18 = new EnumC1951q5("SFIXED32", 13, 13, enumC1939p5, enumC1845h10);
        SFIXED32 = enumC1951q18;
        EnumC1951q5 enumC1951q19 = new EnumC1951q5("SFIXED64", 14, 14, enumC1939p5, enumC1845h9);
        SFIXED64 = enumC1951q19;
        EnumC1951q5 enumC1951q20 = new EnumC1951q5("SINT32", 15, 15, enumC1939p5, enumC1845h10);
        SINT32 = enumC1951q20;
        EnumC1951q5 enumC1951q21 = new EnumC1951q5("SINT64", 16, 16, enumC1939p5, enumC1845h9);
        SINT64 = enumC1951q21;
        EnumC1951q5 enumC1951q22 = new EnumC1951q5("GROUP", 17, 17, enumC1939p5, enumC1845h13);
        GROUP = enumC1951q22;
        EnumC1939p5 enumC1939p6 = EnumC1939p5.VECTOR;
        EnumC1951q5 enumC1951q23 = new EnumC1951q5("DOUBLE_LIST", 18, 18, enumC1939p6, enumC1845h7);
        DOUBLE_LIST = enumC1951q23;
        EnumC1951q5 enumC1951q24 = new EnumC1951q5("FLOAT_LIST", 19, 19, enumC1939p6, enumC1845h8);
        FLOAT_LIST = enumC1951q24;
        EnumC1951q5 enumC1951q25 = new EnumC1951q5("INT64_LIST", 20, 20, enumC1939p6, enumC1845h9);
        INT64_LIST = enumC1951q25;
        EnumC1951q5 enumC1951q26 = new EnumC1951q5("UINT64_LIST", 21, 21, enumC1939p6, enumC1845h9);
        UINT64_LIST = enumC1951q26;
        EnumC1951q5 enumC1951q27 = new EnumC1951q5("INT32_LIST", 22, 22, enumC1939p6, enumC1845h10);
        INT32_LIST = enumC1951q27;
        EnumC1951q5 enumC1951q28 = new EnumC1951q5("FIXED64_LIST", 23, 23, enumC1939p6, enumC1845h9);
        FIXED64_LIST = enumC1951q28;
        EnumC1951q5 enumC1951q29 = new EnumC1951q5("FIXED32_LIST", 24, 24, enumC1939p6, enumC1845h10);
        FIXED32_LIST = enumC1951q29;
        EnumC1951q5 enumC1951q30 = new EnumC1951q5("BOOL_LIST", 25, 25, enumC1939p6, enumC1845h11);
        BOOL_LIST = enumC1951q30;
        EnumC1951q5 enumC1951q31 = new EnumC1951q5("STRING_LIST", 26, 26, enumC1939p6, enumC1845h12);
        STRING_LIST = enumC1951q31;
        EnumC1951q5 enumC1951q32 = new EnumC1951q5("MESSAGE_LIST", 27, 27, enumC1939p6, enumC1845h13);
        MESSAGE_LIST = enumC1951q32;
        EnumC1951q5 enumC1951q33 = new EnumC1951q5("BYTES_LIST", 28, 28, enumC1939p6, enumC1845h14);
        BYTES_LIST = enumC1951q33;
        EnumC1951q5 enumC1951q34 = new EnumC1951q5("UINT32_LIST", 29, 29, enumC1939p6, enumC1845h10);
        UINT32_LIST = enumC1951q34;
        EnumC1951q5 enumC1951q35 = new EnumC1951q5("ENUM_LIST", 30, 30, enumC1939p6, enumC1845h15);
        ENUM_LIST = enumC1951q35;
        EnumC1951q5 enumC1951q36 = new EnumC1951q5("SFIXED32_LIST", 31, 31, enumC1939p6, enumC1845h10);
        SFIXED32_LIST = enumC1951q36;
        EnumC1951q5 enumC1951q37 = new EnumC1951q5("SFIXED64_LIST", 32, 32, enumC1939p6, enumC1845h9);
        SFIXED64_LIST = enumC1951q37;
        EnumC1951q5 enumC1951q38 = new EnumC1951q5("SINT32_LIST", 33, 33, enumC1939p6, enumC1845h10);
        SINT32_LIST = enumC1951q38;
        EnumC1951q5 enumC1951q39 = new EnumC1951q5("SINT64_LIST", 34, 34, enumC1939p6, enumC1845h9);
        SINT64_LIST = enumC1951q39;
        EnumC1939p5 enumC1939p7 = EnumC1939p5.PACKED_VECTOR;
        EnumC1951q5 enumC1951q40 = new EnumC1951q5("DOUBLE_LIST_PACKED", 35, 35, enumC1939p7, enumC1845h7);
        DOUBLE_LIST_PACKED = enumC1951q40;
        EnumC1951q5 enumC1951q41 = new EnumC1951q5("FLOAT_LIST_PACKED", 36, 36, enumC1939p7, enumC1845h8);
        FLOAT_LIST_PACKED = enumC1951q41;
        EnumC1951q5 enumC1951q42 = new EnumC1951q5("INT64_LIST_PACKED", 37, 37, enumC1939p7, enumC1845h9);
        INT64_LIST_PACKED = enumC1951q42;
        EnumC1951q5 enumC1951q43 = new EnumC1951q5("UINT64_LIST_PACKED", 38, 38, enumC1939p7, enumC1845h9);
        UINT64_LIST_PACKED = enumC1951q43;
        EnumC1951q5 enumC1951q44 = new EnumC1951q5("INT32_LIST_PACKED", 39, 39, enumC1939p7, enumC1845h10);
        INT32_LIST_PACKED = enumC1951q44;
        EnumC1951q5 enumC1951q45 = new EnumC1951q5("FIXED64_LIST_PACKED", 40, 40, enumC1939p7, enumC1845h9);
        FIXED64_LIST_PACKED = enumC1951q45;
        EnumC1951q5 enumC1951q46 = new EnumC1951q5("FIXED32_LIST_PACKED", 41, 41, enumC1939p7, enumC1845h10);
        FIXED32_LIST_PACKED = enumC1951q46;
        EnumC1951q5 enumC1951q47 = new EnumC1951q5("BOOL_LIST_PACKED", 42, 42, enumC1939p7, enumC1845h11);
        BOOL_LIST_PACKED = enumC1951q47;
        EnumC1951q5 enumC1951q48 = new EnumC1951q5("UINT32_LIST_PACKED", 43, 43, enumC1939p7, enumC1845h10);
        UINT32_LIST_PACKED = enumC1951q48;
        EnumC1951q5 enumC1951q49 = new EnumC1951q5("ENUM_LIST_PACKED", 44, 44, enumC1939p7, enumC1845h15);
        ENUM_LIST_PACKED = enumC1951q49;
        EnumC1951q5 enumC1951q50 = new EnumC1951q5("SFIXED32_LIST_PACKED", 45, 45, enumC1939p7, enumC1845h10);
        SFIXED32_LIST_PACKED = enumC1951q50;
        EnumC1951q5 enumC1951q51 = new EnumC1951q5("SFIXED64_LIST_PACKED", 46, 46, enumC1939p7, enumC1845h9);
        SFIXED64_LIST_PACKED = enumC1951q51;
        EnumC1951q5 enumC1951q52 = new EnumC1951q5("SINT32_LIST_PACKED", 47, 47, enumC1939p7, enumC1845h10);
        SINT32_LIST_PACKED = enumC1951q52;
        EnumC1951q5 enumC1951q53 = new EnumC1951q5("SINT64_LIST_PACKED", 48, 48, enumC1939p7, enumC1845h9);
        SINT64_LIST_PACKED = enumC1951q53;
        EnumC1951q5 enumC1951q54 = new EnumC1951q5("GROUP_LIST", 49, 49, enumC1939p6, enumC1845h13);
        GROUP_LIST = enumC1951q54;
        EnumC1951q5 enumC1951q55 = new EnumC1951q5("MAP", 50, 50, EnumC1939p5.MAP, EnumC1845h7.VOID);
        MAP = enumC1951q55;
        $VALUES = new EnumC1951q5[]{enumC1951q5, enumC1951q6, enumC1951q7, enumC1951q8, enumC1951q9, enumC1951q10, enumC1951q11, enumC1951q12, enumC1951q13, enumC1951q14, enumC1951q15, enumC1951q16, enumC1951q17, enumC1951q18, enumC1951q19, enumC1951q20, enumC1951q21, enumC1951q22, enumC1951q23, enumC1951q24, enumC1951q25, enumC1951q26, enumC1951q27, enumC1951q28, enumC1951q29, enumC1951q30, enumC1951q31, enumC1951q32, enumC1951q33, enumC1951q34, enumC1951q35, enumC1951q36, enumC1951q37, enumC1951q38, enumC1951q39, enumC1951q40, enumC1951q41, enumC1951q42, enumC1951q43, enumC1951q44, enumC1951q45, enumC1951q46, enumC1951q47, enumC1951q48, enumC1951q49, enumC1951q50, enumC1951q51, enumC1951q52, enumC1951q53, enumC1951q54, enumC1951q55};
        EMPTY_TYPES = new Type[0];
        EnumC1951q5[] enumC1951q5ArrValues = values();
        VALUES = new EnumC1951q5[enumC1951q5ArrValues.length];
        for (EnumC1951q5 enumC1951q56 : enumC1951q5ArrValues) {
            VALUES[enumC1951q56.f7998id] = enumC1951q56;
        }
    }

    public EnumC1951q5(String str, int i11, int i12, EnumC1939p5 enumC1939p5, EnumC1845h7 enumC1845h7) {
        int i13;
        super(str, i11);
        this.f7998id = i12;
        this.collection = enumC1939p5;
        this.javaType = enumC1845h7;
        int i14 = AbstractC1927o5.f7899a[enumC1939p5.ordinal()];
        if (i14 == 1 || i14 == 2) {
            this.elementType = enumC1845h7.m4075a();
        } else {
            this.elementType = null;
        }
        this.primitiveScalar = (enumC1939p5 != EnumC1939p5.SCALAR || (i13 = AbstractC1927o5.f7900b[enumC1845h7.ordinal()]) == 1 || i13 == 2 || i13 == 3) ? false : true;
    }

    public static EnumC1951q5 valueOf(String name) {
        return (EnumC1951q5) Enum.valueOf(EnumC1951q5.class, name);
    }

    public static EnumC1951q5[] values() {
        return (EnumC1951q5[]) $VALUES.clone();
    }

    /* JADX INFO: renamed from: a */
    public final int m4489a() {
        return this.f7998id;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m4490b() {
        return this.collection.m4456a();
    }

    /* JADX INFO: renamed from: c */
    public final boolean m4491c() {
        return this.collection == EnumC1939p5.MAP;
    }
}
