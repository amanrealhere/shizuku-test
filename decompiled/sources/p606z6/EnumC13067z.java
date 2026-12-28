package p606z6;

import kotlin.enums.EnumEntries;
import p545x9.AbstractC11664aa;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: z6.z */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC13067z {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ EnumC13067z[] $VALUES;
    public static final EnumC13067z CONNECTED;
    public static final EnumC13067z METERED;
    public static final EnumC13067z NOT_REQUIRED;
    public static final EnumC13067z NOT_ROAMING;
    public static final EnumC13067z TEMPORARILY_UNMETERED;
    public static final EnumC13067z UNMETERED;

    static {
        EnumC13067z enumC13067z = new EnumC13067z("NOT_REQUIRED", 0);
        NOT_REQUIRED = enumC13067z;
        EnumC13067z enumC13067z2 = new EnumC13067z("CONNECTED", 1);
        CONNECTED = enumC13067z2;
        EnumC13067z enumC13067z3 = new EnumC13067z("UNMETERED", 2);
        UNMETERED = enumC13067z3;
        EnumC13067z enumC13067z4 = new EnumC13067z("NOT_ROAMING", 3);
        NOT_ROAMING = enumC13067z4;
        EnumC13067z enumC13067z5 = new EnumC13067z("METERED", 4);
        METERED = enumC13067z5;
        EnumC13067z enumC13067z6 = new EnumC13067z("TEMPORARILY_UNMETERED", 5);
        TEMPORARILY_UNMETERED = enumC13067z6;
        EnumC13067z[] enumC13067zArr = {enumC13067z, enumC13067z2, enumC13067z3, enumC13067z4, enumC13067z5, enumC13067z6};
        $VALUES = enumC13067zArr;
        $ENTRIES = AbstractC11664aa.m20951a(enumC13067zArr);
    }

    public static EnumC13067z valueOf(String str) {
        return (EnumC13067z) Enum.valueOf(EnumC13067z.class, str);
    }

    public static EnumC13067z[] values() {
        return (EnumC13067z[]) $VALUES.clone();
    }
}
