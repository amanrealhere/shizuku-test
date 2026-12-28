package aw;

import kotlin.enums.EnumEntries;
import p545x9.AbstractC11664aa;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: aw.f1 */
/* JADX INFO: loaded from: classes2.dex */
public final class EnumC0819f1 {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ EnumC0819f1[] $VALUES;
    public static final EnumC0819f1 ERROR;
    public static final EnumC0819f1 HIDDEN;
    public static final EnumC0819f1 WARNING;

    static {
        EnumC0819f1 enumC0819f1 = new EnumC0819f1("WARNING", 0);
        WARNING = enumC0819f1;
        EnumC0819f1 enumC0819f2 = new EnumC0819f1("ERROR", 1);
        ERROR = enumC0819f2;
        EnumC0819f1 enumC0819f3 = new EnumC0819f1("HIDDEN", 2);
        HIDDEN = enumC0819f3;
        EnumC0819f1[] enumC0819f1Arr = {enumC0819f1, enumC0819f2, enumC0819f3};
        $VALUES = enumC0819f1Arr;
        $ENTRIES = AbstractC11664aa.m20951a(enumC0819f1Arr);
    }

    public static EnumC0819f1 valueOf(String str) {
        return (EnumC0819f1) Enum.valueOf(EnumC0819f1.class, str);
    }

    public static EnumC0819f1[] values() {
        return (EnumC0819f1[]) $VALUES.clone();
    }
}
