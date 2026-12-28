package p546xa;

import kotlin.enums.EnumEntries;
import p545x9.AbstractC11664aa;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: xa.j0 */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC11983j0 {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ EnumC11983j0[] $VALUES;
    public static final EnumC11983j0 BOTTOM;
    public static final EnumC11983j0 CENTER;
    public static final EnumC11983j0 TOP;

    static {
        EnumC11983j0 enumC11983j0 = new EnumC11983j0("TOP", 0);
        TOP = enumC11983j0;
        EnumC11983j0 enumC11983j1 = new EnumC11983j0("CENTER", 1);
        CENTER = enumC11983j1;
        EnumC11983j0 enumC11983j2 = new EnumC11983j0("BOTTOM", 2);
        BOTTOM = enumC11983j2;
        EnumC11983j0[] enumC11983j0Arr = {enumC11983j0, enumC11983j1, enumC11983j2};
        $VALUES = enumC11983j0Arr;
        $ENTRIES = AbstractC11664aa.m20951a(enumC11983j0Arr);
    }

    public static EnumC11983j0 valueOf(String str) {
        return (EnumC11983j0) Enum.valueOf(EnumC11983j0.class, str);
    }

    public static EnumC11983j0[] values() {
        return (EnumC11983j0[]) $VALUES.clone();
    }
}
