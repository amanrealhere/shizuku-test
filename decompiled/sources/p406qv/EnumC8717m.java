package p406qv;

import kotlin.enums.EnumEntries;
import p545x9.AbstractC11664aa;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: qv.m */
/* JADX INFO: loaded from: classes2.dex */
public final class EnumC8717m {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ EnumC8717m[] $VALUES;
    public static final EnumC8717m DEPRECATED_LIST_METHODS;
    public static final EnumC8717m DROP;
    public static final EnumC8717m HIDDEN;
    public static final EnumC8717m NOT_CONSIDERED;
    public static final EnumC8717m VISIBLE;

    static {
        EnumC8717m enumC8717m = new EnumC8717m("HIDDEN", 0);
        HIDDEN = enumC8717m;
        EnumC8717m enumC8717m2 = new EnumC8717m("VISIBLE", 1);
        VISIBLE = enumC8717m2;
        EnumC8717m enumC8717m3 = new EnumC8717m("DEPRECATED_LIST_METHODS", 2);
        DEPRECATED_LIST_METHODS = enumC8717m3;
        EnumC8717m enumC8717m4 = new EnumC8717m("NOT_CONSIDERED", 3);
        NOT_CONSIDERED = enumC8717m4;
        EnumC8717m enumC8717m5 = new EnumC8717m("DROP", 4);
        DROP = enumC8717m5;
        EnumC8717m[] enumC8717mArr = {enumC8717m, enumC8717m2, enumC8717m3, enumC8717m4, enumC8717m5};
        $VALUES = enumC8717mArr;
        $ENTRIES = AbstractC11664aa.m20951a(enumC8717mArr);
    }

    public static EnumC8717m valueOf(String str) {
        return (EnumC8717m) Enum.valueOf(EnumC8717m.class, str);
    }

    public static EnumC8717m[] values() {
        return (EnumC8717m[]) $VALUES.clone();
    }
}
