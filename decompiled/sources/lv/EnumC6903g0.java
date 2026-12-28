package lv;

import kotlin.enums.EnumEntries;
import p545x9.AbstractC11664aa;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: lv.g0 */
/* JADX INFO: loaded from: classes2.dex */
public final class EnumC6903g0 {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ EnumC6903g0[] $VALUES;
    public static final EnumC6903g0 DECLARED;
    public static final EnumC6903g0 INHERITED;

    static {
        EnumC6903g0 enumC6903g0 = new EnumC6903g0("DECLARED", 0);
        DECLARED = enumC6903g0;
        EnumC6903g0 enumC6903g1 = new EnumC6903g0("INHERITED", 1);
        INHERITED = enumC6903g1;
        EnumC6903g0[] enumC6903g0Arr = {enumC6903g0, enumC6903g1};
        $VALUES = enumC6903g0Arr;
        $ENTRIES = AbstractC11664aa.m20951a(enumC6903g0Arr);
    }

    public static EnumC6903g0 valueOf(String str) {
        return (EnumC6903g0) Enum.valueOf(EnumC6903g0.class, str);
    }

    public static EnumC6903g0[] values() {
        return (EnumC6903g0[]) $VALUES.clone();
    }
}
