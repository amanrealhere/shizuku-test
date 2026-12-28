package p533ww;

import kotlin.enums.EnumEntries;
import p545x9.AbstractC11664aa;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: ww.u */
/* JADX INFO: loaded from: classes2.dex */
public final class EnumC11549u {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ EnumC11549u[] $VALUES;
    public static final EnumC11549u DEBUG;
    public static final EnumC11549u NONE;
    public static final EnumC11549u PRETTY;

    static {
        EnumC11549u enumC11549u = new EnumC11549u("PRETTY", 0);
        PRETTY = enumC11549u;
        EnumC11549u enumC11549u2 = new EnumC11549u("DEBUG", 1);
        DEBUG = enumC11549u2;
        EnumC11549u enumC11549u3 = new EnumC11549u("NONE", 2);
        NONE = enumC11549u3;
        EnumC11549u[] enumC11549uArr = {enumC11549u, enumC11549u2, enumC11549u3};
        $VALUES = enumC11549uArr;
        $ENTRIES = AbstractC11664aa.m20951a(enumC11549uArr);
    }

    public static EnumC11549u valueOf(String str) {
        return (EnumC11549u) Enum.valueOf(EnumC11549u.class, str);
    }

    public static EnumC11549u[] values() {
        return (EnumC11549u[]) $VALUES.clone();
    }
}
