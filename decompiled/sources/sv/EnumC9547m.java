package sv;

import kotlin.enums.EnumEntries;
import p545x9.AbstractC11664aa;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: sv.m */
/* JADX INFO: loaded from: classes2.dex */
public final class EnumC9547m {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ EnumC9547m[] $VALUES;
    public static final EnumC9547m BINARY;
    public static final EnumC9547m RUNTIME;
    public static final EnumC9547m SOURCE;

    static {
        EnumC9547m enumC9547m = new EnumC9547m("RUNTIME", 0);
        RUNTIME = enumC9547m;
        EnumC9547m enumC9547m2 = new EnumC9547m("BINARY", 1);
        BINARY = enumC9547m2;
        EnumC9547m enumC9547m3 = new EnumC9547m("SOURCE", 2);
        SOURCE = enumC9547m3;
        EnumC9547m[] enumC9547mArr = {enumC9547m, enumC9547m2, enumC9547m3};
        $VALUES = enumC9547mArr;
        $ENTRIES = AbstractC11664aa.m20951a(enumC9547mArr);
    }

    public static EnumC9547m valueOf(String str) {
        return (EnumC9547m) Enum.valueOf(EnumC9547m.class, str);
    }

    public static EnumC9547m[] values() {
        return (EnumC9547m[]) $VALUES.clone();
    }
}
