package p171g8;

import com.samsung.android.sdk.routines.p070v3.data.parameter.type.ParameterTypeConst;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: g8.a */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC5091a {
    private static final /* synthetic */ EnumC5091a[] $VALUES;
    public static final EnumC5091a BEGIN_ARRAY;
    public static final EnumC5091a BEGIN_OBJECT;
    public static final EnumC5091a BOOLEAN;
    public static final EnumC5091a END_ARRAY;
    public static final EnumC5091a END_DOCUMENT;
    public static final EnumC5091a END_OBJECT;
    public static final EnumC5091a NAME;
    public static final EnumC5091a NULL;
    public static final EnumC5091a NUMBER;
    public static final EnumC5091a STRING;

    static {
        EnumC5091a enumC5091a = new EnumC5091a("BEGIN_ARRAY", 0);
        BEGIN_ARRAY = enumC5091a;
        EnumC5091a enumC5091a2 = new EnumC5091a("END_ARRAY", 1);
        END_ARRAY = enumC5091a2;
        EnumC5091a enumC5091a3 = new EnumC5091a("BEGIN_OBJECT", 2);
        BEGIN_OBJECT = enumC5091a3;
        EnumC5091a enumC5091a4 = new EnumC5091a("END_OBJECT", 3);
        END_OBJECT = enumC5091a4;
        EnumC5091a enumC5091a5 = new EnumC5091a("NAME", 4);
        NAME = enumC5091a5;
        EnumC5091a enumC5091a6 = new EnumC5091a(ParameterTypeConst.TYPE_STRING, 5);
        STRING = enumC5091a6;
        EnumC5091a enumC5091a7 = new EnumC5091a(ParameterTypeConst.TYPE_NUMBER, 6);
        NUMBER = enumC5091a7;
        EnumC5091a enumC5091a8 = new EnumC5091a(ParameterTypeConst.TYPE_BOOLEAN, 7);
        BOOLEAN = enumC5091a8;
        EnumC5091a enumC5091a9 = new EnumC5091a("NULL", 8);
        NULL = enumC5091a9;
        EnumC5091a enumC5091a10 = new EnumC5091a("END_DOCUMENT", 9);
        END_DOCUMENT = enumC5091a10;
        $VALUES = new EnumC5091a[]{enumC5091a, enumC5091a2, enumC5091a3, enumC5091a4, enumC5091a5, enumC5091a6, enumC5091a7, enumC5091a8, enumC5091a9, enumC5091a10};
    }

    public static EnumC5091a valueOf(String str) {
        return (EnumC5091a) Enum.valueOf(EnumC5091a.class, str);
    }

    public static EnumC5091a[] values() {
        return (EnumC5091a[]) $VALUES.clone();
    }
}
