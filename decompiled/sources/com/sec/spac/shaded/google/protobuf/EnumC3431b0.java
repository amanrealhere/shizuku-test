package com.sec.spac.shaded.google.protobuf;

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
/* JADX INFO: renamed from: com.sec.spac.shaded.google.protobuf.b0 */
/* JADX INFO: loaded from: classes2.dex */
public final class EnumC3431b0 {
    private static final /* synthetic */ EnumC3431b0[] $VALUES;
    public static final EnumC3431b0 BOOL;
    public static final EnumC3431b0 BOOL_LIST;
    public static final EnumC3431b0 BOOL_LIST_PACKED;
    public static final EnumC3431b0 BYTES;
    public static final EnumC3431b0 BYTES_LIST;
    public static final EnumC3431b0 DOUBLE;
    public static final EnumC3431b0 DOUBLE_LIST;
    public static final EnumC3431b0 DOUBLE_LIST_PACKED;
    private static final Type[] EMPTY_TYPES;
    public static final EnumC3431b0 ENUM;
    public static final EnumC3431b0 ENUM_LIST;
    public static final EnumC3431b0 ENUM_LIST_PACKED;
    public static final EnumC3431b0 FIXED32;
    public static final EnumC3431b0 FIXED32_LIST;
    public static final EnumC3431b0 FIXED32_LIST_PACKED;
    public static final EnumC3431b0 FIXED64;
    public static final EnumC3431b0 FIXED64_LIST;
    public static final EnumC3431b0 FIXED64_LIST_PACKED;
    public static final EnumC3431b0 FLOAT;
    public static final EnumC3431b0 FLOAT_LIST;
    public static final EnumC3431b0 FLOAT_LIST_PACKED;
    public static final EnumC3431b0 GROUP;
    public static final EnumC3431b0 GROUP_LIST;
    public static final EnumC3431b0 INT32;
    public static final EnumC3431b0 INT32_LIST;
    public static final EnumC3431b0 INT32_LIST_PACKED;
    public static final EnumC3431b0 INT64;
    public static final EnumC3431b0 INT64_LIST;
    public static final EnumC3431b0 INT64_LIST_PACKED;
    public static final EnumC3431b0 MAP;
    public static final EnumC3431b0 MESSAGE;
    public static final EnumC3431b0 MESSAGE_LIST;
    public static final EnumC3431b0 SFIXED32;
    public static final EnumC3431b0 SFIXED32_LIST;
    public static final EnumC3431b0 SFIXED32_LIST_PACKED;
    public static final EnumC3431b0 SFIXED64;
    public static final EnumC3431b0 SFIXED64_LIST;
    public static final EnumC3431b0 SFIXED64_LIST_PACKED;
    public static final EnumC3431b0 SINT32;
    public static final EnumC3431b0 SINT32_LIST;
    public static final EnumC3431b0 SINT32_LIST_PACKED;
    public static final EnumC3431b0 SINT64;
    public static final EnumC3431b0 SINT64_LIST;
    public static final EnumC3431b0 SINT64_LIST_PACKED;
    public static final EnumC3431b0 STRING;
    public static final EnumC3431b0 STRING_LIST;
    public static final EnumC3431b0 UINT32;
    public static final EnumC3431b0 UINT32_LIST;
    public static final EnumC3431b0 UINT32_LIST_PACKED;
    public static final EnumC3431b0 UINT64;
    public static final EnumC3431b0 UINT64_LIST;
    public static final EnumC3431b0 UINT64_LIST_PACKED;
    private static final EnumC3431b0[] VALUES;
    private final EnumC3427a0 collection;
    private final Class<?> elementType;

    /* JADX INFO: renamed from: id */
    private final int f19165id;
    private final EnumC3503t0 javaType;
    private final boolean primitiveScalar;

    static {
        EnumC3427a0 enumC3427a0 = EnumC3427a0.SCALAR;
        EnumC3503t0 enumC3503t0 = EnumC3503t0.DOUBLE;
        EnumC3431b0 enumC3431b0 = new EnumC3431b0("DOUBLE", 0, 0, enumC3427a0, enumC3503t0);
        DOUBLE = enumC3431b0;
        EnumC3503t0 enumC3503t1 = EnumC3503t0.FLOAT;
        EnumC3431b0 enumC3431b1 = new EnumC3431b0("FLOAT", 1, 1, enumC3427a0, enumC3503t1);
        FLOAT = enumC3431b1;
        EnumC3503t0 enumC3503t2 = EnumC3503t0.LONG;
        EnumC3431b0 enumC3431b2 = new EnumC3431b0("INT64", 2, 2, enumC3427a0, enumC3503t2);
        INT64 = enumC3431b2;
        EnumC3431b0 enumC3431b3 = new EnumC3431b0("UINT64", 3, 3, enumC3427a0, enumC3503t2);
        UINT64 = enumC3431b3;
        EnumC3503t0 enumC3503t3 = EnumC3503t0.INT;
        EnumC3431b0 enumC3431b4 = new EnumC3431b0("INT32", 4, 4, enumC3427a0, enumC3503t3);
        INT32 = enumC3431b4;
        EnumC3431b0 enumC3431b5 = new EnumC3431b0("FIXED64", 5, 5, enumC3427a0, enumC3503t2);
        FIXED64 = enumC3431b5;
        EnumC3431b0 enumC3431b6 = new EnumC3431b0("FIXED32", 6, 6, enumC3427a0, enumC3503t3);
        FIXED32 = enumC3431b6;
        EnumC3503t0 enumC3503t4 = EnumC3503t0.BOOLEAN;
        EnumC3431b0 enumC3431b7 = new EnumC3431b0("BOOL", 7, 7, enumC3427a0, enumC3503t4);
        BOOL = enumC3431b7;
        EnumC3503t0 enumC3503t5 = EnumC3503t0.STRING;
        EnumC3431b0 enumC3431b8 = new EnumC3431b0(ParameterTypeConst.TYPE_STRING, 8, 8, enumC3427a0, enumC3503t5);
        STRING = enumC3431b8;
        EnumC3503t0 enumC3503t6 = EnumC3503t0.MESSAGE;
        EnumC3431b0 enumC3431b9 = new EnumC3431b0("MESSAGE", 9, 9, enumC3427a0, enumC3503t6);
        MESSAGE = enumC3431b9;
        EnumC3503t0 enumC3503t7 = EnumC3503t0.BYTE_STRING;
        EnumC3431b0 enumC3431b10 = new EnumC3431b0("BYTES", 10, 10, enumC3427a0, enumC3503t7);
        BYTES = enumC3431b10;
        EnumC3431b0 enumC3431b11 = new EnumC3431b0("UINT32", 11, 11, enumC3427a0, enumC3503t3);
        UINT32 = enumC3431b11;
        EnumC3503t0 enumC3503t8 = EnumC3503t0.ENUM;
        EnumC3431b0 enumC3431b12 = new EnumC3431b0(ParameterTypeConst.TYPE_ENUM, 12, 12, enumC3427a0, enumC3503t8);
        ENUM = enumC3431b12;
        EnumC3431b0 enumC3431b13 = new EnumC3431b0("SFIXED32", 13, 13, enumC3427a0, enumC3503t3);
        SFIXED32 = enumC3431b13;
        EnumC3431b0 enumC3431b14 = new EnumC3431b0("SFIXED64", 14, 14, enumC3427a0, enumC3503t2);
        SFIXED64 = enumC3431b14;
        EnumC3431b0 enumC3431b15 = new EnumC3431b0("SINT32", 15, 15, enumC3427a0, enumC3503t3);
        SINT32 = enumC3431b15;
        EnumC3431b0 enumC3431b16 = new EnumC3431b0("SINT64", 16, 16, enumC3427a0, enumC3503t2);
        SINT64 = enumC3431b16;
        EnumC3431b0 enumC3431b17 = new EnumC3431b0("GROUP", 17, 17, enumC3427a0, enumC3503t6);
        GROUP = enumC3431b17;
        EnumC3427a0 enumC3427a1 = EnumC3427a0.VECTOR;
        EnumC3431b0 enumC3431b18 = new EnumC3431b0("DOUBLE_LIST", 18, 18, enumC3427a1, enumC3503t0);
        DOUBLE_LIST = enumC3431b18;
        EnumC3431b0 enumC3431b19 = new EnumC3431b0("FLOAT_LIST", 19, 19, enumC3427a1, enumC3503t1);
        FLOAT_LIST = enumC3431b19;
        EnumC3431b0 enumC3431b20 = new EnumC3431b0("INT64_LIST", 20, 20, enumC3427a1, enumC3503t2);
        INT64_LIST = enumC3431b20;
        EnumC3431b0 enumC3431b21 = new EnumC3431b0("UINT64_LIST", 21, 21, enumC3427a1, enumC3503t2);
        UINT64_LIST = enumC3431b21;
        EnumC3431b0 enumC3431b22 = new EnumC3431b0("INT32_LIST", 22, 22, enumC3427a1, enumC3503t3);
        INT32_LIST = enumC3431b22;
        EnumC3431b0 enumC3431b23 = new EnumC3431b0("FIXED64_LIST", 23, 23, enumC3427a1, enumC3503t2);
        FIXED64_LIST = enumC3431b23;
        EnumC3431b0 enumC3431b24 = new EnumC3431b0("FIXED32_LIST", 24, 24, enumC3427a1, enumC3503t3);
        FIXED32_LIST = enumC3431b24;
        EnumC3431b0 enumC3431b25 = new EnumC3431b0("BOOL_LIST", 25, 25, enumC3427a1, enumC3503t4);
        BOOL_LIST = enumC3431b25;
        EnumC3431b0 enumC3431b26 = new EnumC3431b0("STRING_LIST", 26, 26, enumC3427a1, enumC3503t5);
        STRING_LIST = enumC3431b26;
        EnumC3431b0 enumC3431b27 = new EnumC3431b0("MESSAGE_LIST", 27, 27, enumC3427a1, enumC3503t6);
        MESSAGE_LIST = enumC3431b27;
        EnumC3431b0 enumC3431b28 = new EnumC3431b0("BYTES_LIST", 28, 28, enumC3427a1, enumC3503t7);
        BYTES_LIST = enumC3431b28;
        EnumC3431b0 enumC3431b29 = new EnumC3431b0("UINT32_LIST", 29, 29, enumC3427a1, enumC3503t3);
        UINT32_LIST = enumC3431b29;
        EnumC3431b0 enumC3431b30 = new EnumC3431b0("ENUM_LIST", 30, 30, enumC3427a1, enumC3503t8);
        ENUM_LIST = enumC3431b30;
        EnumC3431b0 enumC3431b31 = new EnumC3431b0("SFIXED32_LIST", 31, 31, enumC3427a1, enumC3503t3);
        SFIXED32_LIST = enumC3431b31;
        EnumC3431b0 enumC3431b32 = new EnumC3431b0("SFIXED64_LIST", 32, 32, enumC3427a1, enumC3503t2);
        SFIXED64_LIST = enumC3431b32;
        EnumC3431b0 enumC3431b33 = new EnumC3431b0("SINT32_LIST", 33, 33, enumC3427a1, enumC3503t3);
        SINT32_LIST = enumC3431b33;
        EnumC3431b0 enumC3431b34 = new EnumC3431b0("SINT64_LIST", 34, 34, enumC3427a1, enumC3503t2);
        SINT64_LIST = enumC3431b34;
        EnumC3427a0 enumC3427a2 = EnumC3427a0.PACKED_VECTOR;
        EnumC3431b0 enumC3431b35 = new EnumC3431b0("DOUBLE_LIST_PACKED", 35, 35, enumC3427a2, enumC3503t0);
        DOUBLE_LIST_PACKED = enumC3431b35;
        EnumC3431b0 enumC3431b36 = new EnumC3431b0("FLOAT_LIST_PACKED", 36, 36, enumC3427a2, enumC3503t1);
        FLOAT_LIST_PACKED = enumC3431b36;
        EnumC3431b0 enumC3431b37 = new EnumC3431b0("INT64_LIST_PACKED", 37, 37, enumC3427a2, enumC3503t2);
        INT64_LIST_PACKED = enumC3431b37;
        EnumC3431b0 enumC3431b38 = new EnumC3431b0("UINT64_LIST_PACKED", 38, 38, enumC3427a2, enumC3503t2);
        UINT64_LIST_PACKED = enumC3431b38;
        EnumC3431b0 enumC3431b39 = new EnumC3431b0("INT32_LIST_PACKED", 39, 39, enumC3427a2, enumC3503t3);
        INT32_LIST_PACKED = enumC3431b39;
        EnumC3431b0 enumC3431b40 = new EnumC3431b0("FIXED64_LIST_PACKED", 40, 40, enumC3427a2, enumC3503t2);
        FIXED64_LIST_PACKED = enumC3431b40;
        EnumC3431b0 enumC3431b41 = new EnumC3431b0("FIXED32_LIST_PACKED", 41, 41, enumC3427a2, enumC3503t3);
        FIXED32_LIST_PACKED = enumC3431b41;
        EnumC3431b0 enumC3431b42 = new EnumC3431b0("BOOL_LIST_PACKED", 42, 42, enumC3427a2, enumC3503t4);
        BOOL_LIST_PACKED = enumC3431b42;
        EnumC3431b0 enumC3431b43 = new EnumC3431b0("UINT32_LIST_PACKED", 43, 43, enumC3427a2, enumC3503t3);
        UINT32_LIST_PACKED = enumC3431b43;
        EnumC3431b0 enumC3431b44 = new EnumC3431b0("ENUM_LIST_PACKED", 44, 44, enumC3427a2, enumC3503t8);
        ENUM_LIST_PACKED = enumC3431b44;
        EnumC3431b0 enumC3431b45 = new EnumC3431b0("SFIXED32_LIST_PACKED", 45, 45, enumC3427a2, enumC3503t3);
        SFIXED32_LIST_PACKED = enumC3431b45;
        EnumC3431b0 enumC3431b46 = new EnumC3431b0("SFIXED64_LIST_PACKED", 46, 46, enumC3427a2, enumC3503t2);
        SFIXED64_LIST_PACKED = enumC3431b46;
        EnumC3431b0 enumC3431b47 = new EnumC3431b0("SINT32_LIST_PACKED", 47, 47, enumC3427a2, enumC3503t3);
        SINT32_LIST_PACKED = enumC3431b47;
        EnumC3431b0 enumC3431b48 = new EnumC3431b0("SINT64_LIST_PACKED", 48, 48, enumC3427a2, enumC3503t2);
        SINT64_LIST_PACKED = enumC3431b48;
        EnumC3431b0 enumC3431b49 = new EnumC3431b0("GROUP_LIST", 49, 49, enumC3427a1, enumC3503t6);
        GROUP_LIST = enumC3431b49;
        EnumC3431b0 enumC3431b50 = new EnumC3431b0("MAP", 50, 50, EnumC3427a0.MAP, EnumC3503t0.VOID);
        MAP = enumC3431b50;
        $VALUES = new EnumC3431b0[]{enumC3431b0, enumC3431b1, enumC3431b2, enumC3431b3, enumC3431b4, enumC3431b5, enumC3431b6, enumC3431b7, enumC3431b8, enumC3431b9, enumC3431b10, enumC3431b11, enumC3431b12, enumC3431b13, enumC3431b14, enumC3431b15, enumC3431b16, enumC3431b17, enumC3431b18, enumC3431b19, enumC3431b20, enumC3431b21, enumC3431b22, enumC3431b23, enumC3431b24, enumC3431b25, enumC3431b26, enumC3431b27, enumC3431b28, enumC3431b29, enumC3431b30, enumC3431b31, enumC3431b32, enumC3431b33, enumC3431b34, enumC3431b35, enumC3431b36, enumC3431b37, enumC3431b38, enumC3431b39, enumC3431b40, enumC3431b41, enumC3431b42, enumC3431b43, enumC3431b44, enumC3431b45, enumC3431b46, enumC3431b47, enumC3431b48, enumC3431b49, enumC3431b50};
        EMPTY_TYPES = new Type[0];
        EnumC3431b0[] enumC3431b0ArrValues = values();
        VALUES = new EnumC3431b0[enumC3431b0ArrValues.length];
        for (EnumC3431b0 enumC3431b51 : enumC3431b0ArrValues) {
            VALUES[enumC3431b51.f19165id] = enumC3431b51;
        }
    }

    public EnumC3431b0(String str, int i11, int i12, EnumC3427a0 enumC3427a0, EnumC3503t0 enumC3503t0) {
        int i13;
        super(str, i11);
        this.f19165id = i12;
        this.collection = enumC3427a0;
        this.javaType = enumC3503t0;
        int iOrdinal = enumC3427a0.ordinal();
        if (iOrdinal == 1 || iOrdinal == 3) {
            this.elementType = enumC3503t0.m10742a();
        } else {
            this.elementType = null;
        }
        this.primitiveScalar = (enumC3427a0 != EnumC3427a0.SCALAR || (i13 = AbstractC3521z.f19289a[enumC3503t0.ordinal()]) == 1 || i13 == 2 || i13 == 3) ? false : true;
    }

    public static EnumC3431b0 valueOf(String name) {
        return (EnumC3431b0) Enum.valueOf(EnumC3431b0.class, name);
    }

    public static EnumC3431b0[] values() {
        return (EnumC3431b0[]) $VALUES.clone();
    }

    /* JADX INFO: renamed from: a */
    public final int m10441a() {
        return this.f19165id;
    }
}
