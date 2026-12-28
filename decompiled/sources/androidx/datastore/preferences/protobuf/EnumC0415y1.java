package androidx.datastore.preferences.protobuf;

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
/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.y1 */
/* JADX INFO: loaded from: classes.dex */
public class EnumC0415y1 {
    private static final /* synthetic */ EnumC0415y1[] $VALUES;
    public static final EnumC0415y1 BOOL;
    public static final EnumC0415y1 BYTES;
    public static final EnumC0415y1 DOUBLE;
    public static final EnumC0415y1 ENUM;
    public static final EnumC0415y1 FIXED32;
    public static final EnumC0415y1 FIXED64;
    public static final EnumC0415y1 FLOAT;
    public static final EnumC0415y1 GROUP;
    public static final EnumC0415y1 INT32;
    public static final EnumC0415y1 INT64;
    public static final EnumC0415y1 MESSAGE;
    public static final EnumC0415y1 SFIXED32;
    public static final EnumC0415y1 SFIXED64;
    public static final EnumC0415y1 SINT32;
    public static final EnumC0415y1 SINT64;
    public static final EnumC0415y1 STRING;
    public static final EnumC0415y1 UINT32;
    public static final EnumC0415y1 UINT64;
    private final EnumC0418z1 javaType;
    private final int wireType;

    static {
        EnumC0415y1 enumC0415y1 = new EnumC0415y1("DOUBLE", 0, EnumC0418z1.DOUBLE, 1);
        DOUBLE = enumC0415y1;
        EnumC0415y1 enumC0415y2 = new EnumC0415y1("FLOAT", 1, EnumC0418z1.FLOAT, 5);
        FLOAT = enumC0415y2;
        EnumC0418z1 enumC0418z1 = EnumC0418z1.LONG;
        EnumC0415y1 enumC0415y3 = new EnumC0415y1("INT64", 2, enumC0418z1, 0);
        INT64 = enumC0415y3;
        EnumC0415y1 enumC0415y4 = new EnumC0415y1("UINT64", 3, enumC0418z1, 0);
        UINT64 = enumC0415y4;
        EnumC0418z1 enumC0418z2 = EnumC0418z1.INT;
        EnumC0415y1 enumC0415y5 = new EnumC0415y1("INT32", 4, enumC0418z2, 0);
        INT32 = enumC0415y5;
        EnumC0415y1 enumC0415y6 = new EnumC0415y1("FIXED64", 5, enumC0418z1, 1);
        FIXED64 = enumC0415y6;
        EnumC0415y1 enumC0415y7 = new EnumC0415y1("FIXED32", 6, enumC0418z2, 5);
        FIXED32 = enumC0415y7;
        EnumC0415y1 enumC0415y8 = new EnumC0415y1("BOOL", 7, EnumC0418z1.BOOLEAN, 0);
        BOOL = enumC0415y8;
        C0403u1 c0403u1 = new C0403u1(ParameterTypeConst.TYPE_STRING, 8, EnumC0418z1.STRING, 2);
        STRING = c0403u1;
        EnumC0418z1 enumC0418z3 = EnumC0418z1.MESSAGE;
        C0406v1 c0406v1 = new C0406v1("GROUP", 9, enumC0418z3, 3);
        GROUP = c0406v1;
        C0409w1 c0409w1 = new C0409w1("MESSAGE", 10, enumC0418z3, 2);
        MESSAGE = c0409w1;
        C0412x1 c0412x1 = new C0412x1("BYTES", 11, EnumC0418z1.BYTE_STRING, 2);
        BYTES = c0412x1;
        EnumC0415y1 enumC0415y9 = new EnumC0415y1("UINT32", 12, enumC0418z2, 0);
        UINT32 = enumC0415y9;
        EnumC0415y1 enumC0415y10 = new EnumC0415y1(ParameterTypeConst.TYPE_ENUM, 13, EnumC0418z1.ENUM, 0);
        ENUM = enumC0415y10;
        EnumC0415y1 enumC0415y11 = new EnumC0415y1("SFIXED32", 14, enumC0418z2, 5);
        SFIXED32 = enumC0415y11;
        EnumC0415y1 enumC0415y12 = new EnumC0415y1("SFIXED64", 15, enumC0418z1, 1);
        SFIXED64 = enumC0415y12;
        EnumC0415y1 enumC0415y13 = new EnumC0415y1("SINT32", 16, enumC0418z2, 0);
        SINT32 = enumC0415y13;
        EnumC0415y1 enumC0415y14 = new EnumC0415y1("SINT64", 17, enumC0418z1, 0);
        SINT64 = enumC0415y14;
        $VALUES = new EnumC0415y1[]{enumC0415y1, enumC0415y2, enumC0415y3, enumC0415y4, enumC0415y5, enumC0415y6, enumC0415y7, enumC0415y8, c0403u1, c0406v1, c0409w1, c0412x1, enumC0415y9, enumC0415y10, enumC0415y11, enumC0415y12, enumC0415y13, enumC0415y14};
    }

    public EnumC0415y1(String str, int i11, EnumC0418z1 enumC0418z1, int i12) {
        super(str, i11);
        this.javaType = enumC0418z1;
        this.wireType = i12;
    }

    public static EnumC0415y1 valueOf(String name) {
        return (EnumC0415y1) Enum.valueOf(EnumC0415y1.class, name);
    }

    public static EnumC0415y1[] values() {
        return (EnumC0415y1[]) $VALUES.clone();
    }

    /* JADX INFO: renamed from: a */
    public final EnumC0418z1 m1231a() {
        return this.javaType;
    }

    /* JADX INFO: renamed from: b */
    public final int m1232b() {
        return this.wireType;
    }
}
