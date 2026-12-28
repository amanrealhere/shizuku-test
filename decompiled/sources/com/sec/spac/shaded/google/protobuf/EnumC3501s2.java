package com.sec.spac.shaded.google.protobuf;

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
/* JADX INFO: renamed from: com.sec.spac.shaded.google.protobuf.s2 */
/* JADX INFO: loaded from: classes2.dex */
public class EnumC3501s2 {
    private static final /* synthetic */ EnumC3501s2[] $VALUES;
    public static final EnumC3501s2 BOOL;
    public static final EnumC3501s2 BYTES;
    public static final EnumC3501s2 DOUBLE;
    public static final EnumC3501s2 ENUM;
    public static final EnumC3501s2 FIXED32;
    public static final EnumC3501s2 FIXED64;
    public static final EnumC3501s2 FLOAT;
    public static final EnumC3501s2 GROUP;
    public static final EnumC3501s2 INT32;
    public static final EnumC3501s2 INT64;
    public static final EnumC3501s2 MESSAGE;
    public static final EnumC3501s2 SFIXED32;
    public static final EnumC3501s2 SFIXED64;
    public static final EnumC3501s2 SINT32;
    public static final EnumC3501s2 SINT64;
    public static final EnumC3501s2 STRING;
    public static final EnumC3501s2 UINT32;
    public static final EnumC3501s2 UINT64;
    private final EnumC3505t2 javaType;
    private final int wireType;

    static {
        EnumC3501s2 enumC3501s2 = new EnumC3501s2("DOUBLE", 0, EnumC3505t2.DOUBLE, 1);
        DOUBLE = enumC3501s2;
        EnumC3501s2 enumC3501s3 = new EnumC3501s2("FLOAT", 1, EnumC3505t2.FLOAT, 5);
        FLOAT = enumC3501s3;
        EnumC3505t2 enumC3505t2 = EnumC3505t2.LONG;
        EnumC3501s2 enumC3501s4 = new EnumC3501s2("INT64", 2, enumC3505t2, 0);
        INT64 = enumC3501s4;
        EnumC3501s2 enumC3501s5 = new EnumC3501s2("UINT64", 3, enumC3505t2, 0);
        UINT64 = enumC3501s5;
        EnumC3505t2 enumC3505t3 = EnumC3505t2.INT;
        EnumC3501s2 enumC3501s6 = new EnumC3501s2("INT32", 4, enumC3505t3, 0);
        INT32 = enumC3501s6;
        EnumC3501s2 enumC3501s7 = new EnumC3501s2("FIXED64", 5, enumC3505t2, 1);
        FIXED64 = enumC3501s7;
        EnumC3501s2 enumC3501s8 = new EnumC3501s2("FIXED32", 6, enumC3505t3, 5);
        FIXED32 = enumC3501s8;
        EnumC3501s2 enumC3501s9 = new EnumC3501s2("BOOL", 7, EnumC3505t2.BOOLEAN, 0);
        BOOL = enumC3501s9;
        C3485o2 c3485o2 = new C3485o2(ParameterTypeConst.TYPE_STRING, 8, EnumC3505t2.STRING, 2);
        STRING = c3485o2;
        EnumC3505t2 enumC3505t4 = EnumC3505t2.MESSAGE;
        C3489p2 c3489p2 = new C3489p2("GROUP", 9, enumC3505t4, 3);
        GROUP = c3489p2;
        C3493q2 c3493q2 = new C3493q2("MESSAGE", 10, enumC3505t4, 2);
        MESSAGE = c3493q2;
        C3497r2 c3497r2 = new C3497r2("BYTES", 11, EnumC3505t2.BYTE_STRING, 2);
        BYTES = c3497r2;
        EnumC3501s2 enumC3501s10 = new EnumC3501s2("UINT32", 12, enumC3505t3, 0);
        UINT32 = enumC3501s10;
        EnumC3501s2 enumC3501s11 = new EnumC3501s2(ParameterTypeConst.TYPE_ENUM, 13, EnumC3505t2.ENUM, 0);
        ENUM = enumC3501s11;
        EnumC3501s2 enumC3501s12 = new EnumC3501s2("SFIXED32", 14, enumC3505t3, 5);
        SFIXED32 = enumC3501s12;
        EnumC3501s2 enumC3501s13 = new EnumC3501s2("SFIXED64", 15, enumC3505t2, 1);
        SFIXED64 = enumC3501s13;
        EnumC3501s2 enumC3501s14 = new EnumC3501s2("SINT32", 16, enumC3505t3, 0);
        SINT32 = enumC3501s14;
        EnumC3501s2 enumC3501s15 = new EnumC3501s2("SINT64", 17, enumC3505t2, 0);
        SINT64 = enumC3501s15;
        $VALUES = new EnumC3501s2[]{enumC3501s2, enumC3501s3, enumC3501s4, enumC3501s5, enumC3501s6, enumC3501s7, enumC3501s8, enumC3501s9, c3485o2, c3489p2, c3493q2, c3497r2, enumC3501s10, enumC3501s11, enumC3501s12, enumC3501s13, enumC3501s14, enumC3501s15};
    }

    public EnumC3501s2(String str, int i11, EnumC3505t2 enumC3505t2, int i12) {
        super(str, i11);
        this.javaType = enumC3505t2;
        this.wireType = i12;
    }

    public static EnumC3501s2 valueOf(String name) {
        return (EnumC3501s2) Enum.valueOf(EnumC3501s2.class, name);
    }

    public static EnumC3501s2[] values() {
        return (EnumC3501s2[]) $VALUES.clone();
    }

    /* JADX INFO: renamed from: a */
    public final EnumC3505t2 m10738a() {
        return this.javaType;
    }

    /* JADX INFO: renamed from: b */
    public final int m10739b() {
        return this.wireType;
    }
}
