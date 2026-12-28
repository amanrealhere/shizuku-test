package mw;

import kotlin.enums.EnumEntries;
import p545x9.AbstractC11664aa;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: mw.h */
/* JADX INFO: loaded from: classes2.dex */
public final class EnumC7380h {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ EnumC7380h[] $VALUES;
    public static final EnumC7380h FORCE_FLEXIBILITY;
    public static final EnumC7380h NOT_NULL;
    public static final EnumC7380h NULLABLE;

    static {
        EnumC7380h enumC7380h = new EnumC7380h("FORCE_FLEXIBILITY", 0);
        FORCE_FLEXIBILITY = enumC7380h;
        EnumC7380h enumC7380h2 = new EnumC7380h("NULLABLE", 1);
        NULLABLE = enumC7380h2;
        EnumC7380h enumC7380h3 = new EnumC7380h("NOT_NULL", 2);
        NOT_NULL = enumC7380h3;
        EnumC7380h[] enumC7380hArr = {enumC7380h, enumC7380h2, enumC7380h3};
        $VALUES = enumC7380hArr;
        $ENTRIES = AbstractC11664aa.m20951a(enumC7380hArr);
    }

    public static EnumC7380h valueOf(String str) {
        return (EnumC7380h) Enum.valueOf(EnumC7380h.class, str);
    }

    public static EnumC7380h[] values() {
        return (EnumC7380h[]) $VALUES.clone();
    }
}
