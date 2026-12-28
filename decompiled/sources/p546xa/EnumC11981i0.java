package p546xa;

import kotlin.enums.EnumEntries;
import p545x9.AbstractC11664aa;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: xa.i0 */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC11981i0 {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ EnumC11981i0[] $VALUES;
    public static final EnumC11981i0 CENTER;
    public static final EnumC11981i0 END;
    public static final EnumC11981i0 START;

    static {
        EnumC11981i0 enumC11981i0 = new EnumC11981i0("START", 0);
        START = enumC11981i0;
        EnumC11981i0 enumC11981i1 = new EnumC11981i0("CENTER", 1);
        CENTER = enumC11981i1;
        EnumC11981i0 enumC11981i2 = new EnumC11981i0("END", 2);
        END = enumC11981i2;
        EnumC11981i0[] enumC11981i0Arr = {enumC11981i0, enumC11981i1, enumC11981i2};
        $VALUES = enumC11981i0Arr;
        $ENTRIES = AbstractC11664aa.m20951a(enumC11981i0Arr);
    }

    public static EnumC11981i0 valueOf(String str) {
        return (EnumC11981i0) Enum.valueOf(EnumC11981i0.class, str);
    }

    public static EnumC11981i0[] values() {
        return (EnumC11981i0[]) $VALUES.clone();
    }
}
