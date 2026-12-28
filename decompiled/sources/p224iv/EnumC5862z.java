package p224iv;

import kotlin.enums.EnumEntries;
import p545x9.AbstractC11664aa;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: iv.z */
/* JADX INFO: loaded from: classes2.dex */
public final class EnumC5862z {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ EnumC5862z[] $VALUES;
    public static final EnumC5862z INTERNAL;
    public static final EnumC5862z PRIVATE;
    public static final EnumC5862z PROTECTED;
    public static final EnumC5862z PUBLIC;

    static {
        EnumC5862z enumC5862z = new EnumC5862z("PUBLIC", 0);
        PUBLIC = enumC5862z;
        EnumC5862z enumC5862z2 = new EnumC5862z("PROTECTED", 1);
        PROTECTED = enumC5862z2;
        EnumC5862z enumC5862z3 = new EnumC5862z("INTERNAL", 2);
        INTERNAL = enumC5862z3;
        EnumC5862z enumC5862z4 = new EnumC5862z("PRIVATE", 3);
        PRIVATE = enumC5862z4;
        EnumC5862z[] enumC5862zArr = {enumC5862z, enumC5862z2, enumC5862z3, enumC5862z4};
        $VALUES = enumC5862zArr;
        $ENTRIES = AbstractC11664aa.m20951a(enumC5862zArr);
    }

    public static EnumC5862z valueOf(String str) {
        return (EnumC5862z) Enum.valueOf(EnumC5862z.class, str);
    }

    public static EnumC5862z[] values() {
        return (EnumC5862z[]) $VALUES.clone();
    }
}
