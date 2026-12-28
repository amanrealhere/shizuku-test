package p250jw;

import kotlin.enums.EnumEntries;
import p545x9.AbstractC11664aa;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: jw.b */
/* JADX INFO: loaded from: classes2.dex */
public final class EnumC6200b {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ EnumC6200b[] $VALUES;
    public static final EnumC6200b FLEXIBLE_LOWER_BOUND;
    public static final EnumC6200b FLEXIBLE_UPPER_BOUND;
    public static final EnumC6200b INFLEXIBLE;

    static {
        EnumC6200b enumC6200b = new EnumC6200b("INFLEXIBLE", 0);
        INFLEXIBLE = enumC6200b;
        EnumC6200b enumC6200b2 = new EnumC6200b("FLEXIBLE_UPPER_BOUND", 1);
        FLEXIBLE_UPPER_BOUND = enumC6200b2;
        EnumC6200b enumC6200b3 = new EnumC6200b("FLEXIBLE_LOWER_BOUND", 2);
        FLEXIBLE_LOWER_BOUND = enumC6200b3;
        EnumC6200b[] enumC6200bArr = {enumC6200b, enumC6200b2, enumC6200b3};
        $VALUES = enumC6200bArr;
        $ENTRIES = AbstractC11664aa.m20951a(enumC6200bArr);
    }

    public static EnumC6200b valueOf(String str) {
        return (EnumC6200b) Enum.valueOf(EnumC6200b.class, str);
    }

    public static EnumC6200b[] values() {
        return (EnumC6200b[]) $VALUES.clone();
    }
}
