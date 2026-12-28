package p511vw;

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
/* JADX INFO: renamed from: vw.l0 */
/* JADX INFO: loaded from: classes2.dex */
public class EnumC10834l0 {
    private static final /* synthetic */ EnumC10834l0[] $VALUES;
    public static final EnumC10834l0 BOOL;
    public static final EnumC10834l0 BYTES;
    public static final EnumC10834l0 DOUBLE;
    public static final EnumC10834l0 ENUM;
    public static final EnumC10834l0 FIXED32;
    public static final EnumC10834l0 FIXED64;
    public static final EnumC10834l0 FLOAT;
    public static final EnumC10834l0 GROUP;
    public static final EnumC10834l0 INT32;
    public static final EnumC10834l0 INT64;
    public static final EnumC10834l0 MESSAGE;
    public static final EnumC10834l0 SFIXED32;
    public static final EnumC10834l0 SFIXED64;
    public static final EnumC10834l0 SINT32;
    public static final EnumC10834l0 SINT64;
    public static final EnumC10834l0 STRING;
    public static final EnumC10834l0 UINT32;
    public static final EnumC10834l0 UINT64;
    private final EnumC10836m0 javaType;
    private final int wireType;

    static {
        EnumC10834l0 enumC10834l0 = new EnumC10834l0("DOUBLE", 0, EnumC10836m0.DOUBLE, 1);
        DOUBLE = enumC10834l0;
        EnumC10834l0 enumC10834l1 = new EnumC10834l0("FLOAT", 1, EnumC10836m0.FLOAT, 5);
        FLOAT = enumC10834l1;
        EnumC10836m0 enumC10836m0 = EnumC10836m0.LONG;
        EnumC10834l0 enumC10834l2 = new EnumC10834l0("INT64", 2, enumC10836m0, 0);
        INT64 = enumC10834l2;
        EnumC10834l0 enumC10834l3 = new EnumC10834l0("UINT64", 3, enumC10836m0, 0);
        UINT64 = enumC10834l3;
        EnumC10836m0 enumC10836m1 = EnumC10836m0.INT;
        EnumC10834l0 enumC10834l4 = new EnumC10834l0("INT32", 4, enumC10836m1, 0);
        INT32 = enumC10834l4;
        EnumC10834l0 enumC10834l5 = new EnumC10834l0("FIXED64", 5, enumC10836m0, 1);
        FIXED64 = enumC10834l5;
        EnumC10834l0 enumC10834l6 = new EnumC10834l0("FIXED32", 6, enumC10836m1, 5);
        FIXED32 = enumC10834l6;
        EnumC10834l0 enumC10834l7 = new EnumC10834l0("BOOL", 7, EnumC10836m0.BOOLEAN, 0);
        BOOL = enumC10834l7;
        C10826h0 c10826h0 = new C10826h0(ParameterTypeConst.TYPE_STRING, 8, EnumC10836m0.STRING, 2);
        STRING = c10826h0;
        EnumC10836m0 enumC10836m2 = EnumC10836m0.MESSAGE;
        C10828i0 c10828i0 = new C10828i0("GROUP", 9, enumC10836m2, 3);
        GROUP = c10828i0;
        C10830j0 c10830j0 = new C10830j0("MESSAGE", 10, enumC10836m2, 2);
        MESSAGE = c10830j0;
        C10832k0 c10832k0 = new C10832k0("BYTES", 11, EnumC10836m0.BYTE_STRING, 2);
        BYTES = c10832k0;
        EnumC10834l0 enumC10834l8 = new EnumC10834l0("UINT32", 12, enumC10836m1, 0);
        UINT32 = enumC10834l8;
        EnumC10834l0 enumC10834l9 = new EnumC10834l0(ParameterTypeConst.TYPE_ENUM, 13, EnumC10836m0.ENUM, 0);
        ENUM = enumC10834l9;
        EnumC10834l0 enumC10834l10 = new EnumC10834l0("SFIXED32", 14, enumC10836m1, 5);
        SFIXED32 = enumC10834l10;
        EnumC10834l0 enumC10834l11 = new EnumC10834l0("SFIXED64", 15, enumC10836m0, 1);
        SFIXED64 = enumC10834l11;
        EnumC10834l0 enumC10834l12 = new EnumC10834l0("SINT32", 16, enumC10836m1, 0);
        SINT32 = enumC10834l12;
        EnumC10834l0 enumC10834l13 = new EnumC10834l0("SINT64", 17, enumC10836m0, 0);
        SINT64 = enumC10834l13;
        $VALUES = new EnumC10834l0[]{enumC10834l0, enumC10834l1, enumC10834l2, enumC10834l3, enumC10834l4, enumC10834l5, enumC10834l6, enumC10834l7, c10826h0, c10828i0, c10830j0, c10832k0, enumC10834l8, enumC10834l9, enumC10834l10, enumC10834l11, enumC10834l12, enumC10834l13};
    }

    public EnumC10834l0(String str, int i11, EnumC10836m0 enumC10836m0, int i12) {
        super(str, i11);
        this.javaType = enumC10836m0;
        this.wireType = i12;
    }

    public static EnumC10834l0 valueOf(String str) {
        return (EnumC10834l0) Enum.valueOf(EnumC10834l0.class, str);
    }

    public static EnumC10834l0[] values() {
        return (EnumC10834l0[]) $VALUES.clone();
    }

    /* JADX INFO: renamed from: a */
    public final EnumC10836m0 m20209a() {
        return this.javaType;
    }

    /* JADX INFO: renamed from: b */
    public final int m20210b() {
        return this.wireType;
    }

    /* JADX INFO: renamed from: c */
    public boolean mo20207c() {
        return !(this instanceof C10826h0);
    }
}
