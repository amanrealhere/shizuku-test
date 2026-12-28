package aw;

import kotlin.enums.EnumEntries;
import p545x9.AbstractC11664aa;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: aw.u0 */
/* JADX INFO: loaded from: classes2.dex */
public final class EnumC0853u0 {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ EnumC0853u0[] $VALUES;
    public static final EnumC0853u0 CALLS;
    public static final EnumC0853u0 RETURNS_CONSTANT;
    public static final EnumC0853u0 RETURNS_NOT_NULL;

    static {
        EnumC0853u0 enumC0853u0 = new EnumC0853u0("RETURNS_CONSTANT", 0);
        RETURNS_CONSTANT = enumC0853u0;
        EnumC0853u0 enumC0853u1 = new EnumC0853u0("CALLS", 1);
        CALLS = enumC0853u1;
        EnumC0853u0 enumC0853u2 = new EnumC0853u0("RETURNS_NOT_NULL", 2);
        RETURNS_NOT_NULL = enumC0853u2;
        EnumC0853u0[] enumC0853u0Arr = {enumC0853u0, enumC0853u1, enumC0853u2};
        $VALUES = enumC0853u0Arr;
        $ENTRIES = AbstractC11664aa.m20951a(enumC0853u0Arr);
    }

    public static EnumC0853u0 valueOf(String str) {
        return (EnumC0853u0) Enum.valueOf(EnumC0853u0.class, str);
    }

    public static EnumC0853u0[] values() {
        return (EnumC0853u0[]) $VALUES.clone();
    }
}
