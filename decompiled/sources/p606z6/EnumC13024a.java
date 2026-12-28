package p606z6;

import kotlin.enums.EnumEntries;
import p545x9.AbstractC11664aa;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: z6.a */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC13024a {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ EnumC13024a[] $VALUES;
    public static final EnumC13024a EXPONENTIAL;
    public static final EnumC13024a LINEAR;

    static {
        EnumC13024a enumC13024a = new EnumC13024a("EXPONENTIAL", 0);
        EXPONENTIAL = enumC13024a;
        EnumC13024a enumC13024a2 = new EnumC13024a("LINEAR", 1);
        LINEAR = enumC13024a2;
        EnumC13024a[] enumC13024aArr = {enumC13024a, enumC13024a2};
        $VALUES = enumC13024aArr;
        $ENTRIES = AbstractC11664aa.m20951a(enumC13024aArr);
    }

    public static EnumC13024a valueOf(String str) {
        return (EnumC13024a) Enum.valueOf(EnumC13024a.class, str);
    }

    public static EnumC13024a[] values() {
        return (EnumC13024a[]) $VALUES.clone();
    }
}
