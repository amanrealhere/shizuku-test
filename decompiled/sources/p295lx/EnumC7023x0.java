package p295lx;

import kotlin.enums.EnumEntries;
import p545x9.AbstractC11664aa;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: lx.x0 */
/* JADX INFO: loaded from: classes2.dex */
public final class EnumC7023x0 {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ EnumC7023x0[] $VALUES;
    public static final EnumC7023x0 COMMON;
    public static final EnumC7023x0 SUPERTYPE;

    static {
        EnumC7023x0 enumC7023x0 = new EnumC7023x0("SUPERTYPE", 0);
        SUPERTYPE = enumC7023x0;
        EnumC7023x0 enumC7023x1 = new EnumC7023x0("COMMON", 1);
        COMMON = enumC7023x1;
        EnumC7023x0[] enumC7023x0Arr = {enumC7023x0, enumC7023x1};
        $VALUES = enumC7023x0Arr;
        $ENTRIES = AbstractC11664aa.m20951a(enumC7023x0Arr);
    }

    public static EnumC7023x0 valueOf(String str) {
        return (EnumC7023x0) Enum.valueOf(EnumC7023x0.class, str);
    }

    public static EnumC7023x0[] values() {
        return (EnumC7023x0[]) $VALUES.clone();
    }
}
