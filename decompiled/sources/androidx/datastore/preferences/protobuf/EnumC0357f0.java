package androidx.datastore.preferences.protobuf;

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
/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.f0 */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC0357f0 {
    private static final /* synthetic */ EnumC0357f0[] $VALUES;
    public static final EnumC0357f0 BOOLEAN;
    public static final EnumC0357f0 BYTE_STRING;
    public static final EnumC0357f0 DOUBLE;
    public static final EnumC0357f0 ENUM;
    public static final EnumC0357f0 FLOAT;
    public static final EnumC0357f0 INT;
    public static final EnumC0357f0 LONG;
    public static final EnumC0357f0 MESSAGE;
    public static final EnumC0357f0 STRING;
    public static final EnumC0357f0 VOID;
    private final Class<?> boxedType;
    private final Object defaultDefault;
    private final Class<?> type;

    static {
        EnumC0357f0 enumC0357f0 = new EnumC0357f0("VOID", 0, Void.class, Void.class, null);
        VOID = enumC0357f0;
        Class cls = Integer.TYPE;
        EnumC0357f0 enumC0357f1 = new EnumC0357f0("INT", 1, cls, Integer.class, 0);
        INT = enumC0357f1;
        EnumC0357f0 enumC0357f2 = new EnumC0357f0("LONG", 2, Long.TYPE, Long.class, 0L);
        LONG = enumC0357f2;
        EnumC0357f0 enumC0357f3 = new EnumC0357f0("FLOAT", 3, Float.TYPE, Float.class, Float.valueOf(0.0f));
        FLOAT = enumC0357f3;
        EnumC0357f0 enumC0357f4 = new EnumC0357f0("DOUBLE", 4, Double.TYPE, Double.class, Double.valueOf(0.0d));
        DOUBLE = enumC0357f4;
        EnumC0357f0 enumC0357f5 = new EnumC0357f0(ParameterTypeConst.TYPE_BOOLEAN, 5, Boolean.TYPE, Boolean.class, Boolean.FALSE);
        BOOLEAN = enumC0357f5;
        EnumC0357f0 enumC0357f6 = new EnumC0357f0(ParameterTypeConst.TYPE_STRING, 6, String.class, String.class, "");
        STRING = enumC0357f6;
        EnumC0357f0 enumC0357f7 = new EnumC0357f0("BYTE_STRING", 7, C0356f.class, C0356f.class, C0356f.f1633c);
        BYTE_STRING = enumC0357f7;
        EnumC0357f0 enumC0357f8 = new EnumC0357f0(ParameterTypeConst.TYPE_ENUM, 8, cls, Integer.class, null);
        ENUM = enumC0357f8;
        EnumC0357f0 enumC0357f9 = new EnumC0357f0("MESSAGE", 9, Object.class, Object.class, null);
        MESSAGE = enumC0357f9;
        $VALUES = new EnumC0357f0[]{enumC0357f0, enumC0357f1, enumC0357f2, enumC0357f3, enumC0357f4, enumC0357f5, enumC0357f6, enumC0357f7, enumC0357f8, enumC0357f9};
    }

    public EnumC0357f0(String str, int i11, Class cls, Class cls2, Serializable serializable) {
        super(str, i11);
        this.type = cls;
        this.boxedType = cls2;
        this.defaultDefault = serializable;
    }

    public static EnumC0357f0 valueOf(String name) {
        return (EnumC0357f0) Enum.valueOf(EnumC0357f0.class, name);
    }

    public static EnumC0357f0[] values() {
        return (EnumC0357f0[]) $VALUES.clone();
    }

    /* JADX INFO: renamed from: a */
    public final Class m955a() {
        return this.boxedType;
    }
}
