package p406qv;

import kotlin.enums.EnumEntries;
import p545x9.AbstractC11664aa;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: qv.h */
/* JADX INFO: loaded from: classes2.dex */
public final class EnumC8712h {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ EnumC8712h[] $VALUES;
    public static final EnumC8712h FALLBACK;
    public static final EnumC8712h FROM_CLASS_LOADER;
    public static final EnumC8712h FROM_DEPENDENCIES;

    static {
        EnumC8712h enumC8712h = new EnumC8712h("FROM_DEPENDENCIES", 0);
        FROM_DEPENDENCIES = enumC8712h;
        EnumC8712h enumC8712h2 = new EnumC8712h("FROM_CLASS_LOADER", 1);
        FROM_CLASS_LOADER = enumC8712h2;
        EnumC8712h enumC8712h3 = new EnumC8712h("FALLBACK", 2);
        FALLBACK = enumC8712h3;
        EnumC8712h[] enumC8712hArr = {enumC8712h, enumC8712h2, enumC8712h3};
        $VALUES = enumC8712hArr;
        $ENTRIES = AbstractC11664aa.m20951a(enumC8712hArr);
    }

    public static EnumC8712h valueOf(String str) {
        return (EnumC8712h) Enum.valueOf(EnumC8712h.class, str);
    }

    public static EnumC8712h[] values() {
        return (EnumC8712h[]) $VALUES.clone();
    }
}
