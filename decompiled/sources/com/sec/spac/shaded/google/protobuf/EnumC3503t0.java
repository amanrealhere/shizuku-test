package com.sec.spac.shaded.google.protobuf;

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
/* JADX INFO: renamed from: com.sec.spac.shaded.google.protobuf.t0 */
/* JADX INFO: loaded from: classes2.dex */
public final class EnumC3503t0 {
    private static final /* synthetic */ EnumC3503t0[] $VALUES;
    public static final EnumC3503t0 BOOLEAN;
    public static final EnumC3503t0 BYTE_STRING;
    public static final EnumC3503t0 DOUBLE;
    public static final EnumC3503t0 ENUM;
    public static final EnumC3503t0 FLOAT;
    public static final EnumC3503t0 INT;
    public static final EnumC3503t0 LONG;
    public static final EnumC3503t0 MESSAGE;
    public static final EnumC3503t0 STRING;
    public static final EnumC3503t0 VOID;
    private final Class<?> boxedType;
    private final Object defaultDefault;
    private final Class<?> type;

    static {
        EnumC3503t0 enumC3503t0 = new EnumC3503t0("VOID", 0, Void.class, Void.class, null);
        VOID = enumC3503t0;
        Class cls = Integer.TYPE;
        EnumC3503t0 enumC3503t1 = new EnumC3503t0("INT", 1, cls, Integer.class, 0);
        INT = enumC3503t1;
        EnumC3503t0 enumC3503t2 = new EnumC3503t0("LONG", 2, Long.TYPE, Long.class, 0L);
        LONG = enumC3503t2;
        EnumC3503t0 enumC3503t3 = new EnumC3503t0("FLOAT", 3, Float.TYPE, Float.class, Float.valueOf(0.0f));
        FLOAT = enumC3503t3;
        EnumC3503t0 enumC3503t4 = new EnumC3503t0("DOUBLE", 4, Double.TYPE, Double.class, Double.valueOf(0.0d));
        DOUBLE = enumC3503t4;
        EnumC3503t0 enumC3503t5 = new EnumC3503t0(ParameterTypeConst.TYPE_BOOLEAN, 5, Boolean.TYPE, Boolean.class, Boolean.FALSE);
        BOOLEAN = enumC3503t5;
        EnumC3503t0 enumC3503t6 = new EnumC3503t0(ParameterTypeConst.TYPE_STRING, 6, String.class, String.class, "");
        STRING = enumC3503t6;
        EnumC3503t0 enumC3503t7 = new EnumC3503t0("BYTE_STRING", 7, AbstractC3458i.class, AbstractC3458i.class, AbstractC3458i.f19210b);
        BYTE_STRING = enumC3503t7;
        EnumC3503t0 enumC3503t8 = new EnumC3503t0(ParameterTypeConst.TYPE_ENUM, 8, cls, Integer.class, null);
        ENUM = enumC3503t8;
        EnumC3503t0 enumC3503t9 = new EnumC3503t0("MESSAGE", 9, Object.class, Object.class, null);
        MESSAGE = enumC3503t9;
        $VALUES = new EnumC3503t0[]{enumC3503t0, enumC3503t1, enumC3503t2, enumC3503t3, enumC3503t4, enumC3503t5, enumC3503t6, enumC3503t7, enumC3503t8, enumC3503t9};
    }

    public EnumC3503t0(String str, int i11, Class cls, Class cls2, Serializable serializable) {
        super(str, i11);
        this.type = cls;
        this.boxedType = cls2;
        this.defaultDefault = serializable;
    }

    public static EnumC3503t0 valueOf(String name) {
        return (EnumC3503t0) Enum.valueOf(EnumC3503t0.class, name);
    }

    public static EnumC3503t0[] values() {
        return (EnumC3503t0[]) $VALUES.clone();
    }

    /* JADX INFO: renamed from: a */
    public final Class m10742a() {
        return this.boxedType;
    }
}
