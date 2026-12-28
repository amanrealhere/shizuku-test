package lu;

import kotlin.enums.EnumEntries;
import p545x9.AbstractC11664aa;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: lu.j */
/* JADX INFO: loaded from: classes2.dex */
public final class EnumC6861j {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ EnumC6861j[] $VALUES;
    public static final EnumC6861j NONE;
    public static final EnumC6861j PUBLICATION;
    public static final EnumC6861j SYNCHRONIZED;

    static {
        EnumC6861j enumC6861j = new EnumC6861j("SYNCHRONIZED", 0);
        SYNCHRONIZED = enumC6861j;
        EnumC6861j enumC6861j2 = new EnumC6861j("PUBLICATION", 1);
        PUBLICATION = enumC6861j2;
        EnumC6861j enumC6861j3 = new EnumC6861j("NONE", 2);
        NONE = enumC6861j3;
        EnumC6861j[] enumC6861jArr = {enumC6861j, enumC6861j2, enumC6861j3};
        $VALUES = enumC6861jArr;
        $ENTRIES = AbstractC11664aa.m20951a(enumC6861jArr);
    }

    public static EnumC6861j valueOf(String str) {
        return (EnumC6861j) Enum.valueOf(EnumC6861j.class, str);
    }

    public static EnumC6861j[] values() {
        return (EnumC6861j[]) $VALUES.clone();
    }
}
