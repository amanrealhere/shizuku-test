package p533ww;

import kotlin.enums.EnumEntries;
import p545x9.AbstractC11664aa;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: ww.s */
/* JADX INFO: loaded from: classes2.dex */
public final class EnumC11547s {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ EnumC11547s[] $VALUES;
    public static final EnumC11547s RENDER_OPEN;
    public static final EnumC11547s RENDER_OPEN_OVERRIDE;
    public static final EnumC11547s RENDER_OVERRIDE;

    static {
        EnumC11547s enumC11547s = new EnumC11547s("RENDER_OVERRIDE", 0);
        RENDER_OVERRIDE = enumC11547s;
        EnumC11547s enumC11547s2 = new EnumC11547s("RENDER_OPEN", 1);
        RENDER_OPEN = enumC11547s2;
        EnumC11547s enumC11547s3 = new EnumC11547s("RENDER_OPEN_OVERRIDE", 2);
        RENDER_OPEN_OVERRIDE = enumC11547s3;
        EnumC11547s[] enumC11547sArr = {enumC11547s, enumC11547s2, enumC11547s3};
        $VALUES = enumC11547sArr;
        $ENTRIES = AbstractC11664aa.m20951a(enumC11547sArr);
    }

    public static EnumC11547s valueOf(String str) {
        return (EnumC11547s) Enum.valueOf(EnumC11547s.class, str);
    }

    public static EnumC11547s[] values() {
        return (EnumC11547s[]) $VALUES.clone();
    }
}
