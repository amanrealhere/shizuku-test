package p106dy;

import kotlin.enums.EnumEntries;
import p545x9.AbstractC11664aa;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: dy.c */
/* JADX INFO: loaded from: classes2.dex */
public final class EnumC4052c {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ EnumC4052c[] $VALUES;
    public static final EnumC4052c DROP_LATEST;
    public static final EnumC4052c DROP_OLDEST;
    public static final EnumC4052c SUSPEND;

    static {
        EnumC4052c enumC4052c = new EnumC4052c("SUSPEND", 0);
        SUSPEND = enumC4052c;
        EnumC4052c enumC4052c2 = new EnumC4052c("DROP_OLDEST", 1);
        DROP_OLDEST = enumC4052c2;
        EnumC4052c enumC4052c3 = new EnumC4052c("DROP_LATEST", 2);
        DROP_LATEST = enumC4052c3;
        EnumC4052c[] enumC4052cArr = {enumC4052c, enumC4052c2, enumC4052c3};
        $VALUES = enumC4052cArr;
        $ENTRIES = AbstractC11664aa.m20951a(enumC4052cArr);
    }

    public static EnumC4052c valueOf(String str) {
        return (EnumC4052c) Enum.valueOf(EnumC4052c.class, str);
    }

    public static EnumC4052c[] values() {
        return (EnumC4052c[]) $VALUES.clone();
    }
}
