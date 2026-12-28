package sy;

import kotlin.enums.EnumEntries;
import p545x9.AbstractC11664aa;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: sy.a */
/* JADX INFO: loaded from: classes2.dex */
public final class EnumC9560a {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ EnumC9560a[] $VALUES;
    public static final EnumC9560a ALL_JSON_OBJECTS;
    public static final EnumC9560a NONE;
    public static final EnumC9560a POLYMORPHIC;

    static {
        EnumC9560a enumC9560a = new EnumC9560a("NONE", 0);
        NONE = enumC9560a;
        EnumC9560a enumC9560a2 = new EnumC9560a("ALL_JSON_OBJECTS", 1);
        ALL_JSON_OBJECTS = enumC9560a2;
        EnumC9560a enumC9560a3 = new EnumC9560a("POLYMORPHIC", 2);
        POLYMORPHIC = enumC9560a3;
        EnumC9560a[] enumC9560aArr = {enumC9560a, enumC9560a2, enumC9560a3};
        $VALUES = enumC9560aArr;
        $ENTRIES = AbstractC11664aa.m20951a(enumC9560aArr);
    }

    public static EnumC9560a valueOf(String str) {
        return (EnumC9560a) Enum.valueOf(EnumC9560a.class, str);
    }

    public static EnumC9560a[] values() {
        return (EnumC9560a[]) $VALUES.clone();
    }
}
