package p224iv;

import kotlin.enums.EnumEntries;
import p545x9.AbstractC11664aa;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: iv.m */
/* JADX INFO: loaded from: classes2.dex */
public final class EnumC5849m {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ EnumC5849m[] $VALUES;
    public static final EnumC5849m CONTEXT;
    public static final EnumC5849m EXTENSION_RECEIVER;
    public static final EnumC5849m INSTANCE;
    public static final EnumC5849m VALUE;

    static {
        EnumC5849m enumC5849m = new EnumC5849m("INSTANCE", 0);
        INSTANCE = enumC5849m;
        EnumC5849m enumC5849m2 = new EnumC5849m("CONTEXT", 1);
        CONTEXT = enumC5849m2;
        EnumC5849m enumC5849m3 = new EnumC5849m("EXTENSION_RECEIVER", 2);
        EXTENSION_RECEIVER = enumC5849m3;
        EnumC5849m enumC5849m4 = new EnumC5849m("VALUE", 3);
        VALUE = enumC5849m4;
        EnumC5849m[] enumC5849mArr = {enumC5849m, enumC5849m2, enumC5849m3, enumC5849m4};
        $VALUES = enumC5849mArr;
        $ENTRIES = AbstractC11664aa.m20951a(enumC5849mArr);
    }

    public static EnumC5849m valueOf(String str) {
        return (EnumC5849m) Enum.valueOf(EnumC5849m.class, str);
    }

    public static EnumC5849m[] values() {
        return (EnumC5849m[]) $VALUES.clone();
    }
}
