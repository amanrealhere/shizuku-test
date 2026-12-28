package aw;

import kotlin.enums.EnumEntries;
import p545x9.AbstractC11664aa;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: aw.t0 */
/* JADX INFO: loaded from: classes2.dex */
public final class EnumC0851t0 {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ EnumC0851t0[] $VALUES;
    public static final EnumC0851t0 AT_LEAST_ONCE;
    public static final EnumC0851t0 AT_MOST_ONCE;
    public static final EnumC0851t0 EXACTLY_ONCE;

    static {
        EnumC0851t0 enumC0851t0 = new EnumC0851t0("AT_MOST_ONCE", 0);
        AT_MOST_ONCE = enumC0851t0;
        EnumC0851t0 enumC0851t1 = new EnumC0851t0("EXACTLY_ONCE", 1);
        EXACTLY_ONCE = enumC0851t1;
        EnumC0851t0 enumC0851t2 = new EnumC0851t0("AT_LEAST_ONCE", 2);
        AT_LEAST_ONCE = enumC0851t2;
        EnumC0851t0[] enumC0851t0Arr = {enumC0851t0, enumC0851t1, enumC0851t2};
        $VALUES = enumC0851t0Arr;
        $ENTRIES = AbstractC11664aa.m20951a(enumC0851t0Arr);
    }

    public static EnumC0851t0 valueOf(String str) {
        return (EnumC0851t0) Enum.valueOf(EnumC0851t0.class, str);
    }

    public static EnumC0851t0[] values() {
        return (EnumC0851t0[]) $VALUES.clone();
    }
}
