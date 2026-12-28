package p087d8;

import com.samsung.android.sdk.routines.p070v3.data.parameter.type.ParameterTypeConst;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: d8.g */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC3961g {
    private static final /* synthetic */ EnumC3961g[] $VALUES;
    public static final EnumC3961g IMAGE;
    public static final EnumC3961g NULL;
    public static final EnumC3961g PRE_COMP;
    public static final EnumC3961g SHAPE;
    public static final EnumC3961g SOLID;
    public static final EnumC3961g TEXT;
    public static final EnumC3961g UNKNOWN;

    static {
        EnumC3961g enumC3961g = new EnumC3961g("PRE_COMP", 0);
        PRE_COMP = enumC3961g;
        EnumC3961g enumC3961g2 = new EnumC3961g("SOLID", 1);
        SOLID = enumC3961g2;
        EnumC3961g enumC3961g3 = new EnumC3961g(ParameterTypeConst.TYPE_IMAGE, 2);
        IMAGE = enumC3961g3;
        EnumC3961g enumC3961g4 = new EnumC3961g("NULL", 3);
        NULL = enumC3961g4;
        EnumC3961g enumC3961g5 = new EnumC3961g("SHAPE", 4);
        SHAPE = enumC3961g5;
        EnumC3961g enumC3961g6 = new EnumC3961g("TEXT", 5);
        TEXT = enumC3961g6;
        EnumC3961g enumC3961g7 = new EnumC3961g("UNKNOWN", 6);
        UNKNOWN = enumC3961g7;
        $VALUES = new EnumC3961g[]{enumC3961g, enumC3961g2, enumC3961g3, enumC3961g4, enumC3961g5, enumC3961g6, enumC3961g7};
    }

    public static EnumC3961g valueOf(String str) {
        return (EnumC3961g) Enum.valueOf(EnumC3961g.class, str);
    }

    public static EnumC3961g[] values() {
        return (EnumC3961g[]) $VALUES.clone();
    }
}
