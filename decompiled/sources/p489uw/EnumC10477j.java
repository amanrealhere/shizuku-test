package p489uw;

import kotlin.enums.EnumEntries;
import p545x9.AbstractC11664aa;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: uw.j */
/* JADX INFO: loaded from: classes2.dex */
public final class EnumC10477j {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ EnumC10477j[] $VALUES;
    public static final EnumC10477j AFTER_DOT;
    public static final EnumC10477j BEGINNING;
    public static final EnumC10477j MIDDLE;

    static {
        EnumC10477j enumC10477j = new EnumC10477j("BEGINNING", 0);
        BEGINNING = enumC10477j;
        EnumC10477j enumC10477j2 = new EnumC10477j("MIDDLE", 1);
        MIDDLE = enumC10477j2;
        EnumC10477j enumC10477j3 = new EnumC10477j("AFTER_DOT", 2);
        AFTER_DOT = enumC10477j3;
        EnumC10477j[] enumC10477jArr = {enumC10477j, enumC10477j2, enumC10477j3};
        $VALUES = enumC10477jArr;
        $ENTRIES = AbstractC11664aa.m20951a(enumC10477jArr);
    }

    public static EnumC10477j valueOf(String str) {
        return (EnumC10477j) Enum.valueOf(EnumC10477j.class, str);
    }

    public static EnumC10477j[] values() {
        return (EnumC10477j[]) $VALUES.clone();
    }
}
