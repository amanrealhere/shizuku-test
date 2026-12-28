package mw;

import kotlin.enums.EnumEntries;
import p545x9.AbstractC11664aa;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: mw.q */
/* JADX INFO: loaded from: classes2.dex */
public final class EnumC7389q {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ EnumC7389q[] $VALUES;
    public static final EnumC7389q FLEXIBLE_LOWER;
    public static final EnumC7389q FLEXIBLE_UPPER;
    public static final EnumC7389q INFLEXIBLE;

    static {
        EnumC7389q enumC7389q = new EnumC7389q("FLEXIBLE_LOWER", 0);
        FLEXIBLE_LOWER = enumC7389q;
        EnumC7389q enumC7389q2 = new EnumC7389q("FLEXIBLE_UPPER", 1);
        FLEXIBLE_UPPER = enumC7389q2;
        EnumC7389q enumC7389q3 = new EnumC7389q("INFLEXIBLE", 2);
        INFLEXIBLE = enumC7389q3;
        EnumC7389q[] enumC7389qArr = {enumC7389q, enumC7389q2, enumC7389q3};
        $VALUES = enumC7389qArr;
        $ENTRIES = AbstractC11664aa.m20951a(enumC7389qArr);
    }

    public static EnumC7389q valueOf(String str) {
        return (EnumC7389q) Enum.valueOf(EnumC7389q.class, str);
    }

    public static EnumC7389q[] values() {
        return (EnumC7389q[]) $VALUES.clone();
    }
}
