package p251jx;

import kotlin.enums.EnumEntries;
import p545x9.AbstractC11664aa;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: jx.j */
/* JADX INFO: loaded from: classes2.dex */
public final class EnumC6217j {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ EnumC6217j[] $VALUES;
    public static final EnumC6217j STABLE;
    public static final EnumC6217j UNSTABLE;

    static {
        EnumC6217j enumC6217j = new EnumC6217j("STABLE", 0);
        STABLE = enumC6217j;
        EnumC6217j enumC6217j2 = new EnumC6217j("UNSTABLE", 1);
        UNSTABLE = enumC6217j2;
        EnumC6217j[] enumC6217jArr = {enumC6217j, enumC6217j2};
        $VALUES = enumC6217jArr;
        $ENTRIES = AbstractC11664aa.m20951a(enumC6217jArr);
    }

    public static EnumC6217j valueOf(String str) {
        return (EnumC6217j) Enum.valueOf(EnumC6217j.class, str);
    }

    public static EnumC6217j[] values() {
        return (EnumC6217j[]) $VALUES.clone();
    }
}
