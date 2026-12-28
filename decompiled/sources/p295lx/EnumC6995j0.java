package p295lx;

import kotlin.enums.EnumEntries;
import p545x9.AbstractC11664aa;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: lx.j0 */
/* JADX INFO: loaded from: classes2.dex */
public final class EnumC6995j0 {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ EnumC6995j0[] $VALUES;
    public static final EnumC6995j0 CHECK_ONLY_LOWER;
    public static final EnumC6995j0 CHECK_SUBTYPE_AND_LOWER;
    public static final EnumC6995j0 SKIP_LOWER;

    static {
        EnumC6995j0 enumC6995j0 = new EnumC6995j0("CHECK_ONLY_LOWER", 0);
        CHECK_ONLY_LOWER = enumC6995j0;
        EnumC6995j0 enumC6995j1 = new EnumC6995j0("CHECK_SUBTYPE_AND_LOWER", 1);
        CHECK_SUBTYPE_AND_LOWER = enumC6995j1;
        EnumC6995j0 enumC6995j2 = new EnumC6995j0("SKIP_LOWER", 2);
        SKIP_LOWER = enumC6995j2;
        EnumC6995j0[] enumC6995j0Arr = {enumC6995j0, enumC6995j1, enumC6995j2};
        $VALUES = enumC6995j0Arr;
        $ENTRIES = AbstractC11664aa.m20951a(enumC6995j0Arr);
    }

    public static EnumC6995j0 valueOf(String str) {
        return (EnumC6995j0) Enum.valueOf(EnumC6995j0.class, str);
    }

    public static EnumC6995j0[] values() {
        return (EnumC6995j0[]) $VALUES.clone();
    }
}
