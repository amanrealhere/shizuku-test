package p563xu;

import kotlin.enums.EnumEntries;
import p545x9.AbstractC11664aa;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: xu.i */
/* JADX INFO: loaded from: classes2.dex */
public final class EnumC12101i {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ EnumC12101i[] $VALUES;
    public static final EnumC12101i BOTTOM_UP;
    public static final EnumC12101i TOP_DOWN;

    static {
        EnumC12101i enumC12101i = new EnumC12101i("TOP_DOWN", 0);
        TOP_DOWN = enumC12101i;
        EnumC12101i enumC12101i2 = new EnumC12101i("BOTTOM_UP", 1);
        BOTTOM_UP = enumC12101i2;
        EnumC12101i[] enumC12101iArr = {enumC12101i, enumC12101i2};
        $VALUES = enumC12101iArr;
        $ENTRIES = AbstractC11664aa.m20951a(enumC12101iArr);
    }

    public static EnumC12101i valueOf(String str) {
        return (EnumC12101i) Enum.valueOf(EnumC12101i.class, str);
    }

    public static EnumC12101i[] values() {
        return (EnumC12101i[]) $VALUES.clone();
    }
}
