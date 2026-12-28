package ax;

import kotlin.enums.EnumEntries;
import p545x9.AbstractC11664aa;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: ax.a */
/* JADX INFO: loaded from: classes2.dex */
public final class EnumC0864a {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ EnumC0864a[] $VALUES;
    public static final EnumC0864a ERROR;
    public static final EnumC0864a HIDDEN;
    public static final EnumC0864a WARNING;

    static {
        EnumC0864a enumC0864a = new EnumC0864a("WARNING", 0);
        WARNING = enumC0864a;
        EnumC0864a enumC0864a2 = new EnumC0864a("ERROR", 1);
        ERROR = enumC0864a2;
        EnumC0864a enumC0864a3 = new EnumC0864a("HIDDEN", 2);
        HIDDEN = enumC0864a3;
        EnumC0864a[] enumC0864aArr = {enumC0864a, enumC0864a2, enumC0864a3};
        $VALUES = enumC0864aArr;
        $ENTRIES = AbstractC11664aa.m20951a(enumC0864aArr);
    }

    public static EnumC0864a valueOf(String str) {
        return (EnumC0864a) Enum.valueOf(EnumC0864a.class, str);
    }

    public static EnumC0864a[] values() {
        return (EnumC0864a[]) $VALUES.clone();
    }
}
