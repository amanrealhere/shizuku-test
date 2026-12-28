package p606z6;

import kotlin.enums.EnumEntries;
import p545x9.AbstractC11664aa;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: z6.m */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC13048m {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ EnumC13048m[] $VALUES;
    public static final EnumC13048m APPEND;
    public static final EnumC13048m APPEND_OR_REPLACE;
    public static final EnumC13048m KEEP;
    public static final EnumC13048m REPLACE;

    static {
        EnumC13048m enumC13048m = new EnumC13048m("REPLACE", 0);
        REPLACE = enumC13048m;
        EnumC13048m enumC13048m2 = new EnumC13048m("KEEP", 1);
        KEEP = enumC13048m2;
        EnumC13048m enumC13048m3 = new EnumC13048m("APPEND", 2);
        APPEND = enumC13048m3;
        EnumC13048m enumC13048m4 = new EnumC13048m("APPEND_OR_REPLACE", 3);
        APPEND_OR_REPLACE = enumC13048m4;
        EnumC13048m[] enumC13048mArr = {enumC13048m, enumC13048m2, enumC13048m3, enumC13048m4};
        $VALUES = enumC13048mArr;
        $ENTRIES = AbstractC11664aa.m20951a(enumC13048mArr);
    }

    public static EnumC13048m valueOf(String str) {
        return (EnumC13048m) Enum.valueOf(EnumC13048m.class, str);
    }

    public static EnumC13048m[] values() {
        return (EnumC13048m[]) $VALUES.clone();
    }
}
