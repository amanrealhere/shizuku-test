package androidx.fragment.app;

import kotlin.enums.EnumEntries;
import p545x9.AbstractC11664aa;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: androidx.fragment.app.n2 */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC0474n2 {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ EnumC0474n2[] $VALUES;
    public static final EnumC0474n2 ADDING;
    public static final EnumC0474n2 NONE;
    public static final EnumC0474n2 REMOVING;

    static {
        EnumC0474n2 enumC0474n2 = new EnumC0474n2("NONE", 0);
        NONE = enumC0474n2;
        EnumC0474n2 enumC0474n3 = new EnumC0474n2("ADDING", 1);
        ADDING = enumC0474n3;
        EnumC0474n2 enumC0474n4 = new EnumC0474n2("REMOVING", 2);
        REMOVING = enumC0474n4;
        EnumC0474n2[] enumC0474n2Arr = {enumC0474n2, enumC0474n3, enumC0474n4};
        $VALUES = enumC0474n2Arr;
        $ENTRIES = AbstractC11664aa.m20951a(enumC0474n2Arr);
    }

    public static EnumC0474n2 valueOf(String str) {
        return (EnumC0474n2) Enum.valueOf(EnumC0474n2.class, str);
    }

    public static EnumC0474n2[] values() {
        return (EnumC0474n2[]) $VALUES.clone();
    }
}
