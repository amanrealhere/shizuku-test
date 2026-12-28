package zw;

import kotlin.enums.EnumEntries;
import p545x9.AbstractC11664aa;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: zw.n */
/* JADX INFO: loaded from: classes2.dex */
public final class EnumC13202n {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ EnumC13202n[] $VALUES;
    public static final EnumC13202n COMMON_SUPER_TYPE;
    public static final EnumC13202n INTERSECTION_TYPE;

    static {
        EnumC13202n enumC13202n = new EnumC13202n("COMMON_SUPER_TYPE", 0);
        COMMON_SUPER_TYPE = enumC13202n;
        EnumC13202n enumC13202n2 = new EnumC13202n("INTERSECTION_TYPE", 1);
        INTERSECTION_TYPE = enumC13202n2;
        EnumC13202n[] enumC13202nArr = {enumC13202n, enumC13202n2};
        $VALUES = enumC13202nArr;
        $ENTRIES = AbstractC11664aa.m20951a(enumC13202nArr);
    }

    public static EnumC13202n valueOf(String str) {
        return (EnumC13202n) Enum.valueOf(EnumC13202n.class, str);
    }

    public static EnumC13202n[] values() {
        return (EnumC13202n[]) $VALUES.clone();
    }
}
