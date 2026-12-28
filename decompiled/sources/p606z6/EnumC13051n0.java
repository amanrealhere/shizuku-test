package p606z6;

import kotlin.enums.EnumEntries;
import p545x9.AbstractC11664aa;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: z6.n0 */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC13051n0 {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ EnumC13051n0[] $VALUES;
    public static final EnumC13051n0 APPLIED_FOR_NEXT_RUN;
    public static final EnumC13051n0 APPLIED_IMMEDIATELY;
    public static final EnumC13051n0 NOT_APPLIED;

    static {
        EnumC13051n0 enumC13051n0 = new EnumC13051n0("NOT_APPLIED", 0);
        NOT_APPLIED = enumC13051n0;
        EnumC13051n0 enumC13051n1 = new EnumC13051n0("APPLIED_IMMEDIATELY", 1);
        APPLIED_IMMEDIATELY = enumC13051n1;
        EnumC13051n0 enumC13051n2 = new EnumC13051n0("APPLIED_FOR_NEXT_RUN", 2);
        APPLIED_FOR_NEXT_RUN = enumC13051n2;
        EnumC13051n0[] enumC13051n0Arr = {enumC13051n0, enumC13051n1, enumC13051n2};
        $VALUES = enumC13051n0Arr;
        $ENTRIES = AbstractC11664aa.m20951a(enumC13051n0Arr);
    }

    public static EnumC13051n0 valueOf(String str) {
        return (EnumC13051n0) Enum.valueOf(EnumC13051n0.class, str);
    }

    public static EnumC13051n0[] values() {
        return (EnumC13051n0[]) $VALUES.clone();
    }
}
