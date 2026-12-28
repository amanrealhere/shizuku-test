package androidx.datastore.preferences.protobuf;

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
/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.v */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC0404v {
    private static final /* synthetic */ EnumC0404v[] $VALUES;
    public static final EnumC0404v BOOL;
    public static final EnumC0404v BOOL_LIST;
    public static final EnumC0404v BOOL_LIST_PACKED;
    public static final EnumC0404v BYTES;
    public static final EnumC0404v BYTES_LIST;
    public static final EnumC0404v DOUBLE;
    public static final EnumC0404v DOUBLE_LIST;
    public static final EnumC0404v DOUBLE_LIST_PACKED;
    private static final Type[] EMPTY_TYPES;
    public static final EnumC0404v ENUM;
    public static final EnumC0404v ENUM_LIST;
    public static final EnumC0404v ENUM_LIST_PACKED;
    public static final EnumC0404v FIXED32;
    public static final EnumC0404v FIXED32_LIST;
    public static final EnumC0404v FIXED32_LIST_PACKED;
    public static final EnumC0404v FIXED64;
    public static final EnumC0404v FIXED64_LIST;
    public static final EnumC0404v FIXED64_LIST_PACKED;
    public static final EnumC0404v FLOAT;
    public static final EnumC0404v FLOAT_LIST;
    public static final EnumC0404v FLOAT_LIST_PACKED;
    public static final EnumC0404v GROUP;
    public static final EnumC0404v GROUP_LIST;
    public static final EnumC0404v INT32;
    public static final EnumC0404v INT32_LIST;
    public static final EnumC0404v INT32_LIST_PACKED;
    public static final EnumC0404v INT64;
    public static final EnumC0404v INT64_LIST;
    public static final EnumC0404v INT64_LIST_PACKED;
    public static final EnumC0404v MAP;
    public static final EnumC0404v MESSAGE;
    public static final EnumC0404v MESSAGE_LIST;
    public static final EnumC0404v SFIXED32;
    public static final EnumC0404v SFIXED32_LIST;
    public static final EnumC0404v SFIXED32_LIST_PACKED;
    public static final EnumC0404v SFIXED64;
    public static final EnumC0404v SFIXED64_LIST;
    public static final EnumC0404v SFIXED64_LIST_PACKED;
    public static final EnumC0404v SINT32;
    public static final EnumC0404v SINT32_LIST;
    public static final EnumC0404v SINT32_LIST_PACKED;
    public static final EnumC0404v SINT64;
    public static final EnumC0404v SINT64_LIST;
    public static final EnumC0404v SINT64_LIST_PACKED;
    public static final EnumC0404v STRING;
    public static final EnumC0404v STRING_LIST;
    public static final EnumC0404v UINT32;
    public static final EnumC0404v UINT32_LIST;
    public static final EnumC0404v UINT32_LIST_PACKED;
    public static final EnumC0404v UINT64;
    public static final EnumC0404v UINT64_LIST;
    public static final EnumC0404v UINT64_LIST_PACKED;
    private static final EnumC0404v[] VALUES;
    private final EnumC0401u collection;
    private final Class<?> elementType;

    /* JADX INFO: renamed from: id */
    private final int f1747id;
    private final EnumC0357f0 javaType;
    private final boolean primitiveScalar;

    static {
        EnumC0401u enumC0401u = EnumC0401u.SCALAR;
        EnumC0357f0 enumC0357f0 = EnumC0357f0.DOUBLE;
        EnumC0404v enumC0404v = new EnumC0404v("DOUBLE", 0, 0, enumC0401u, enumC0357f0);
        DOUBLE = enumC0404v;
        EnumC0357f0 enumC0357f1 = EnumC0357f0.FLOAT;
        EnumC0404v enumC0404v2 = new EnumC0404v("FLOAT", 1, 1, enumC0401u, enumC0357f1);
        FLOAT = enumC0404v2;
        EnumC0357f0 enumC0357f2 = EnumC0357f0.LONG;
        EnumC0404v enumC0404v3 = new EnumC0404v("INT64", 2, 2, enumC0401u, enumC0357f2);
        INT64 = enumC0404v3;
        EnumC0404v enumC0404v4 = new EnumC0404v("UINT64", 3, 3, enumC0401u, enumC0357f2);
        UINT64 = enumC0404v4;
        EnumC0357f0 enumC0357f3 = EnumC0357f0.INT;
        EnumC0404v enumC0404v5 = new EnumC0404v("INT32", 4, 4, enumC0401u, enumC0357f3);
        INT32 = enumC0404v5;
        EnumC0404v enumC0404v6 = new EnumC0404v("FIXED64", 5, 5, enumC0401u, enumC0357f2);
        FIXED64 = enumC0404v6;
        EnumC0404v enumC0404v7 = new EnumC0404v("FIXED32", 6, 6, enumC0401u, enumC0357f3);
        FIXED32 = enumC0404v7;
        EnumC0357f0 enumC0357f4 = EnumC0357f0.BOOLEAN;
        EnumC0404v enumC0404v8 = new EnumC0404v("BOOL", 7, 7, enumC0401u, enumC0357f4);
        BOOL = enumC0404v8;
        EnumC0357f0 enumC0357f5 = EnumC0357f0.STRING;
        EnumC0404v enumC0404v9 = new EnumC0404v(ParameterTypeConst.TYPE_STRING, 8, 8, enumC0401u, enumC0357f5);
        STRING = enumC0404v9;
        EnumC0357f0 enumC0357f6 = EnumC0357f0.MESSAGE;
        EnumC0404v enumC0404v10 = new EnumC0404v("MESSAGE", 9, 9, enumC0401u, enumC0357f6);
        MESSAGE = enumC0404v10;
        EnumC0357f0 enumC0357f7 = EnumC0357f0.BYTE_STRING;
        EnumC0404v enumC0404v11 = new EnumC0404v("BYTES", 10, 10, enumC0401u, enumC0357f7);
        BYTES = enumC0404v11;
        EnumC0404v enumC0404v12 = new EnumC0404v("UINT32", 11, 11, enumC0401u, enumC0357f3);
        UINT32 = enumC0404v12;
        EnumC0357f0 enumC0357f8 = EnumC0357f0.ENUM;
        EnumC0404v enumC0404v13 = new EnumC0404v(ParameterTypeConst.TYPE_ENUM, 12, 12, enumC0401u, enumC0357f8);
        ENUM = enumC0404v13;
        EnumC0404v enumC0404v14 = new EnumC0404v("SFIXED32", 13, 13, enumC0401u, enumC0357f3);
        SFIXED32 = enumC0404v14;
        EnumC0404v enumC0404v15 = new EnumC0404v("SFIXED64", 14, 14, enumC0401u, enumC0357f2);
        SFIXED64 = enumC0404v15;
        EnumC0404v enumC0404v16 = new EnumC0404v("SINT32", 15, 15, enumC0401u, enumC0357f3);
        SINT32 = enumC0404v16;
        EnumC0404v enumC0404v17 = new EnumC0404v("SINT64", 16, 16, enumC0401u, enumC0357f2);
        SINT64 = enumC0404v17;
        EnumC0404v enumC0404v18 = new EnumC0404v("GROUP", 17, 17, enumC0401u, enumC0357f6);
        GROUP = enumC0404v18;
        EnumC0401u enumC0401u2 = EnumC0401u.VECTOR;
        EnumC0404v enumC0404v19 = new EnumC0404v("DOUBLE_LIST", 18, 18, enumC0401u2, enumC0357f0);
        DOUBLE_LIST = enumC0404v19;
        EnumC0404v enumC0404v20 = new EnumC0404v("FLOAT_LIST", 19, 19, enumC0401u2, enumC0357f1);
        FLOAT_LIST = enumC0404v20;
        EnumC0404v enumC0404v21 = new EnumC0404v("INT64_LIST", 20, 20, enumC0401u2, enumC0357f2);
        INT64_LIST = enumC0404v21;
        EnumC0404v enumC0404v22 = new EnumC0404v("UINT64_LIST", 21, 21, enumC0401u2, enumC0357f2);
        UINT64_LIST = enumC0404v22;
        EnumC0404v enumC0404v23 = new EnumC0404v("INT32_LIST", 22, 22, enumC0401u2, enumC0357f3);
        INT32_LIST = enumC0404v23;
        EnumC0404v enumC0404v24 = new EnumC0404v("FIXED64_LIST", 23, 23, enumC0401u2, enumC0357f2);
        FIXED64_LIST = enumC0404v24;
        EnumC0404v enumC0404v25 = new EnumC0404v("FIXED32_LIST", 24, 24, enumC0401u2, enumC0357f3);
        FIXED32_LIST = enumC0404v25;
        EnumC0404v enumC0404v26 = new EnumC0404v("BOOL_LIST", 25, 25, enumC0401u2, enumC0357f4);
        BOOL_LIST = enumC0404v26;
        EnumC0404v enumC0404v27 = new EnumC0404v("STRING_LIST", 26, 26, enumC0401u2, enumC0357f5);
        STRING_LIST = enumC0404v27;
        EnumC0404v enumC0404v28 = new EnumC0404v("MESSAGE_LIST", 27, 27, enumC0401u2, enumC0357f6);
        MESSAGE_LIST = enumC0404v28;
        EnumC0404v enumC0404v29 = new EnumC0404v("BYTES_LIST", 28, 28, enumC0401u2, enumC0357f7);
        BYTES_LIST = enumC0404v29;
        EnumC0404v enumC0404v30 = new EnumC0404v("UINT32_LIST", 29, 29, enumC0401u2, enumC0357f3);
        UINT32_LIST = enumC0404v30;
        EnumC0404v enumC0404v31 = new EnumC0404v("ENUM_LIST", 30, 30, enumC0401u2, enumC0357f8);
        ENUM_LIST = enumC0404v31;
        EnumC0404v enumC0404v32 = new EnumC0404v("SFIXED32_LIST", 31, 31, enumC0401u2, enumC0357f3);
        SFIXED32_LIST = enumC0404v32;
        EnumC0404v enumC0404v33 = new EnumC0404v("SFIXED64_LIST", 32, 32, enumC0401u2, enumC0357f2);
        SFIXED64_LIST = enumC0404v33;
        EnumC0404v enumC0404v34 = new EnumC0404v("SINT32_LIST", 33, 33, enumC0401u2, enumC0357f3);
        SINT32_LIST = enumC0404v34;
        EnumC0404v enumC0404v35 = new EnumC0404v("SINT64_LIST", 34, 34, enumC0401u2, enumC0357f2);
        SINT64_LIST = enumC0404v35;
        EnumC0401u enumC0401u3 = EnumC0401u.PACKED_VECTOR;
        EnumC0404v enumC0404v36 = new EnumC0404v("DOUBLE_LIST_PACKED", 35, 35, enumC0401u3, enumC0357f0);
        DOUBLE_LIST_PACKED = enumC0404v36;
        EnumC0404v enumC0404v37 = new EnumC0404v("FLOAT_LIST_PACKED", 36, 36, enumC0401u3, enumC0357f1);
        FLOAT_LIST_PACKED = enumC0404v37;
        EnumC0404v enumC0404v38 = new EnumC0404v("INT64_LIST_PACKED", 37, 37, enumC0401u3, enumC0357f2);
        INT64_LIST_PACKED = enumC0404v38;
        EnumC0404v enumC0404v39 = new EnumC0404v("UINT64_LIST_PACKED", 38, 38, enumC0401u3, enumC0357f2);
        UINT64_LIST_PACKED = enumC0404v39;
        EnumC0404v enumC0404v40 = new EnumC0404v("INT32_LIST_PACKED", 39, 39, enumC0401u3, enumC0357f3);
        INT32_LIST_PACKED = enumC0404v40;
        EnumC0404v enumC0404v41 = new EnumC0404v("FIXED64_LIST_PACKED", 40, 40, enumC0401u3, enumC0357f2);
        FIXED64_LIST_PACKED = enumC0404v41;
        EnumC0404v enumC0404v42 = new EnumC0404v("FIXED32_LIST_PACKED", 41, 41, enumC0401u3, enumC0357f3);
        FIXED32_LIST_PACKED = enumC0404v42;
        EnumC0404v enumC0404v43 = new EnumC0404v("BOOL_LIST_PACKED", 42, 42, enumC0401u3, enumC0357f4);
        BOOL_LIST_PACKED = enumC0404v43;
        EnumC0404v enumC0404v44 = new EnumC0404v("UINT32_LIST_PACKED", 43, 43, enumC0401u3, enumC0357f3);
        UINT32_LIST_PACKED = enumC0404v44;
        EnumC0404v enumC0404v45 = new EnumC0404v("ENUM_LIST_PACKED", 44, 44, enumC0401u3, enumC0357f8);
        ENUM_LIST_PACKED = enumC0404v45;
        EnumC0404v enumC0404v46 = new EnumC0404v("SFIXED32_LIST_PACKED", 45, 45, enumC0401u3, enumC0357f3);
        SFIXED32_LIST_PACKED = enumC0404v46;
        EnumC0404v enumC0404v47 = new EnumC0404v("SFIXED64_LIST_PACKED", 46, 46, enumC0401u3, enumC0357f2);
        SFIXED64_LIST_PACKED = enumC0404v47;
        EnumC0404v enumC0404v48 = new EnumC0404v("SINT32_LIST_PACKED", 47, 47, enumC0401u3, enumC0357f3);
        SINT32_LIST_PACKED = enumC0404v48;
        EnumC0404v enumC0404v49 = new EnumC0404v("SINT64_LIST_PACKED", 48, 48, enumC0401u3, enumC0357f2);
        SINT64_LIST_PACKED = enumC0404v49;
        EnumC0404v enumC0404v50 = new EnumC0404v("GROUP_LIST", 49, 49, enumC0401u2, enumC0357f6);
        GROUP_LIST = enumC0404v50;
        EnumC0404v enumC0404v51 = new EnumC0404v("MAP", 50, 50, EnumC0401u.MAP, EnumC0357f0.VOID);
        MAP = enumC0404v51;
        $VALUES = new EnumC0404v[]{enumC0404v, enumC0404v2, enumC0404v3, enumC0404v4, enumC0404v5, enumC0404v6, enumC0404v7, enumC0404v8, enumC0404v9, enumC0404v10, enumC0404v11, enumC0404v12, enumC0404v13, enumC0404v14, enumC0404v15, enumC0404v16, enumC0404v17, enumC0404v18, enumC0404v19, enumC0404v20, enumC0404v21, enumC0404v22, enumC0404v23, enumC0404v24, enumC0404v25, enumC0404v26, enumC0404v27, enumC0404v28, enumC0404v29, enumC0404v30, enumC0404v31, enumC0404v32, enumC0404v33, enumC0404v34, enumC0404v35, enumC0404v36, enumC0404v37, enumC0404v38, enumC0404v39, enumC0404v40, enumC0404v41, enumC0404v42, enumC0404v43, enumC0404v44, enumC0404v45, enumC0404v46, enumC0404v47, enumC0404v48, enumC0404v49, enumC0404v50, enumC0404v51};
        EMPTY_TYPES = new Type[0];
        EnumC0404v[] enumC0404vArrValues = values();
        VALUES = new EnumC0404v[enumC0404vArrValues.length];
        for (EnumC0404v enumC0404v52 : enumC0404vArrValues) {
            VALUES[enumC0404v52.f1747id] = enumC0404v52;
        }
    }

    public EnumC0404v(String str, int i11, int i12, EnumC0401u enumC0401u, EnumC0357f0 enumC0357f0) {
        int i13;
        super(str, i11);
        this.f1747id = i12;
        this.collection = enumC0401u;
        this.javaType = enumC0357f0;
        int i14 = AbstractC0398t.f1726a[enumC0401u.ordinal()];
        if (i14 == 1 || i14 == 2) {
            this.elementType = enumC0357f0.m955a();
        } else {
            this.elementType = null;
        }
        this.primitiveScalar = (enumC0401u != EnumC0401u.SCALAR || (i13 = AbstractC0398t.f1727b[enumC0357f0.ordinal()]) == 1 || i13 == 2 || i13 == 3) ? false : true;
    }

    public static EnumC0404v valueOf(String name) {
        return (EnumC0404v) Enum.valueOf(EnumC0404v.class, name);
    }

    public static EnumC0404v[] values() {
        return (EnumC0404v[]) $VALUES.clone();
    }

    /* JADX INFO: renamed from: a */
    public final int m1227a() {
        return this.f1747id;
    }
}
