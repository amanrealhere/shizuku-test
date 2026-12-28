package lu;

import kotlin.enums.EnumEntries;
import p545x9.AbstractC11664aa;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: lu.d */
/* JADX INFO: loaded from: classes2.dex */
public final class EnumC6855d {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ EnumC6855d[] $VALUES;
    public static final EnumC6855d ERROR;
    public static final EnumC6855d HIDDEN;
    public static final EnumC6855d WARNING;

    static {
        EnumC6855d enumC6855d = new EnumC6855d("WARNING", 0);
        WARNING = enumC6855d;
        EnumC6855d enumC6855d2 = new EnumC6855d("ERROR", 1);
        ERROR = enumC6855d2;
        EnumC6855d enumC6855d3 = new EnumC6855d("HIDDEN", 2);
        HIDDEN = enumC6855d3;
        EnumC6855d[] enumC6855dArr = {enumC6855d, enumC6855d2, enumC6855d3};
        $VALUES = enumC6855dArr;
        $ENTRIES = AbstractC11664aa.m20951a(enumC6855dArr);
    }

    public static EnumC6855d valueOf(String str) {
        return (EnumC6855d) Enum.valueOf(EnumC6855d.class, str);
    }

    public static EnumC6855d[] values() {
        return (EnumC6855d[]) $VALUES.clone();
    }
}
