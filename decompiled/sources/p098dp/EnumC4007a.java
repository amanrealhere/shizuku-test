package p098dp;

import kotlin.enums.EnumEntries;
import p545x9.AbstractC11664aa;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: dp.a */
/* JADX INFO: loaded from: classes2.dex */
public final class EnumC4007a {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ EnumC4007a[] $VALUES;
    public static final EnumC4007a DISPROVED;
    public static final EnumC4007a PENDING;
    public static final EnumC4007a UNKNOWN;
    public static final EnumC4007a VERIFIED;

    static {
        EnumC4007a enumC4007a = new EnumC4007a("VERIFIED", 0);
        VERIFIED = enumC4007a;
        EnumC4007a enumC4007a2 = new EnumC4007a("PENDING", 1);
        PENDING = enumC4007a2;
        EnumC4007a enumC4007a3 = new EnumC4007a("DISPROVED", 2);
        DISPROVED = enumC4007a3;
        EnumC4007a enumC4007a4 = new EnumC4007a("UNKNOWN", 3);
        UNKNOWN = enumC4007a4;
        EnumC4007a[] enumC4007aArr = {enumC4007a, enumC4007a2, enumC4007a3, enumC4007a4};
        $VALUES = enumC4007aArr;
        $ENTRIES = AbstractC11664aa.m20951a(enumC4007aArr);
    }

    public static EnumC4007a valueOf(String str) {
        return (EnumC4007a) Enum.valueOf(EnumC4007a.class, str);
    }

    public static EnumC4007a[] values() {
        return (EnumC4007a[]) $VALUES.clone();
    }
}
