package p193hd;

import com.samsung.android.sdk.routines.p070v3.data.parameter.type.ParameterTypeConst;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: hd.b */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC5413b {
    private static final /* synthetic */ EnumC5413b[] $VALUES;
    public static final EnumC5413b BEGIN_ARRAY;
    public static final EnumC5413b BEGIN_OBJECT;
    public static final EnumC5413b BOOLEAN;
    public static final EnumC5413b END_ARRAY;
    public static final EnumC5413b END_DOCUMENT;
    public static final EnumC5413b END_OBJECT;
    public static final EnumC5413b NAME;
    public static final EnumC5413b NULL;
    public static final EnumC5413b NUMBER;
    public static final EnumC5413b STRING;

    static {
        EnumC5413b enumC5413b = new EnumC5413b("BEGIN_ARRAY", 0);
        BEGIN_ARRAY = enumC5413b;
        EnumC5413b enumC5413b2 = new EnumC5413b("END_ARRAY", 1);
        END_ARRAY = enumC5413b2;
        EnumC5413b enumC5413b3 = new EnumC5413b("BEGIN_OBJECT", 2);
        BEGIN_OBJECT = enumC5413b3;
        EnumC5413b enumC5413b4 = new EnumC5413b("END_OBJECT", 3);
        END_OBJECT = enumC5413b4;
        EnumC5413b enumC5413b5 = new EnumC5413b("NAME", 4);
        NAME = enumC5413b5;
        EnumC5413b enumC5413b6 = new EnumC5413b(ParameterTypeConst.TYPE_STRING, 5);
        STRING = enumC5413b6;
        EnumC5413b enumC5413b7 = new EnumC5413b(ParameterTypeConst.TYPE_NUMBER, 6);
        NUMBER = enumC5413b7;
        EnumC5413b enumC5413b8 = new EnumC5413b(ParameterTypeConst.TYPE_BOOLEAN, 7);
        BOOLEAN = enumC5413b8;
        EnumC5413b enumC5413b9 = new EnumC5413b("NULL", 8);
        NULL = enumC5413b9;
        EnumC5413b enumC5413b10 = new EnumC5413b("END_DOCUMENT", 9);
        END_DOCUMENT = enumC5413b10;
        $VALUES = new EnumC5413b[]{enumC5413b, enumC5413b2, enumC5413b3, enumC5413b4, enumC5413b5, enumC5413b6, enumC5413b7, enumC5413b8, enumC5413b9, enumC5413b10};
    }

    public static EnumC5413b valueOf(String str) {
        return (EnumC5413b) Enum.valueOf(EnumC5413b.class, str);
    }

    public static EnumC5413b[] values() {
        return (EnumC5413b[]) $VALUES.clone();
    }
}
