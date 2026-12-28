package p169g6;

import kotlin.enums.EnumEntries;
import p545x9.AbstractC11664aa;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: g6.f */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC5083f {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ EnumC5083f[] $VALUES;
    public static final EnumC5083f ON_CONFIGURE;
    public static final EnumC5083f ON_CREATE;
    public static final EnumC5083f ON_DOWNGRADE;
    public static final EnumC5083f ON_OPEN;
    public static final EnumC5083f ON_UPGRADE;

    static {
        EnumC5083f enumC5083f = new EnumC5083f("ON_CONFIGURE", 0);
        ON_CONFIGURE = enumC5083f;
        EnumC5083f enumC5083f2 = new EnumC5083f("ON_CREATE", 1);
        ON_CREATE = enumC5083f2;
        EnumC5083f enumC5083f3 = new EnumC5083f("ON_UPGRADE", 2);
        ON_UPGRADE = enumC5083f3;
        EnumC5083f enumC5083f4 = new EnumC5083f("ON_DOWNGRADE", 3);
        ON_DOWNGRADE = enumC5083f4;
        EnumC5083f enumC5083f5 = new EnumC5083f("ON_OPEN", 4);
        ON_OPEN = enumC5083f5;
        EnumC5083f[] enumC5083fArr = {enumC5083f, enumC5083f2, enumC5083f3, enumC5083f4, enumC5083f5};
        $VALUES = enumC5083fArr;
        $ENTRIES = AbstractC11664aa.m20951a(enumC5083fArr);
    }

    public static EnumC5083f valueOf(String str) {
        return (EnumC5083f) Enum.valueOf(EnumC5083f.class, str);
    }

    public static EnumC5083f[] values() {
        return (EnumC5083f[]) $VALUES.clone();
    }
}
