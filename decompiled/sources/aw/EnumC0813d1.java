package aw;

import kotlin.enums.EnumEntries;
import p545x9.AbstractC11664aa;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: aw.d1 */
/* JADX INFO: loaded from: classes2.dex */
public final class EnumC0813d1 {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ EnumC0813d1[] $VALUES;

    /* JADX INFO: renamed from: IN */
    public static final EnumC0813d1 f3796IN;
    public static final EnumC0813d1 INVARIANT;
    public static final EnumC0813d1 OUT;

    static {
        EnumC0813d1 enumC0813d1 = new EnumC0813d1("INVARIANT", 0);
        INVARIANT = enumC0813d1;
        EnumC0813d1 enumC0813d2 = new EnumC0813d1("IN", 1);
        f3796IN = enumC0813d2;
        EnumC0813d1 enumC0813d3 = new EnumC0813d1("OUT", 2);
        OUT = enumC0813d3;
        EnumC0813d1[] enumC0813d1Arr = {enumC0813d1, enumC0813d2, enumC0813d3};
        $VALUES = enumC0813d1Arr;
        $ENTRIES = AbstractC11664aa.m20951a(enumC0813d1Arr);
    }

    public static EnumC0813d1 valueOf(String str) {
        return (EnumC0813d1) Enum.valueOf(EnumC0813d1.class, str);
    }

    public static EnumC0813d1[] values() {
        return (EnumC0813d1[]) $VALUES.clone();
    }
}
