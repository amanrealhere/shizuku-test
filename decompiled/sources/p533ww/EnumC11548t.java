package p533ww;

import kotlin.enums.EnumEntries;
import p545x9.AbstractC11664aa;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: ww.t */
/* JADX INFO: loaded from: classes2.dex */
public final class EnumC11548t {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ EnumC11548t[] $VALUES;
    public static final EnumC11548t ALL;
    public static final EnumC11548t NONE;
    public static final EnumC11548t ONLY_NON_SYNTHESIZED;

    static {
        EnumC11548t enumC11548t = new EnumC11548t("ALL", 0);
        ALL = enumC11548t;
        EnumC11548t enumC11548t2 = new EnumC11548t("ONLY_NON_SYNTHESIZED", 1);
        ONLY_NON_SYNTHESIZED = enumC11548t2;
        EnumC11548t enumC11548t3 = new EnumC11548t("NONE", 2);
        NONE = enumC11548t3;
        EnumC11548t[] enumC11548tArr = {enumC11548t, enumC11548t2, enumC11548t3};
        $VALUES = enumC11548tArr;
        $ENTRIES = AbstractC11664aa.m20951a(enumC11548tArr);
    }

    public static EnumC11548t valueOf(String str) {
        return (EnumC11548t) Enum.valueOf(EnumC11548t.class, str);
    }

    public static EnumC11548t[] values() {
        return (EnumC11548t[]) $VALUES.clone();
    }
}
